// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.minion;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.util.DamageSource;
import net.minecraft.util.AxisAlignedBB;
import java.util.List;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.world.World;
import net.minecraft.entity.titan.EntityEnderColossus;
import net.minecraft.entity.EntityFlying;

public class EntityEnderColossusCrystal extends EntityFlying implements IMinion
{
    public int courseChangeCooldown;
    public double waypointX;
    public double waypointY;
    public double waypointZ;
    public int innerRotation;
    public EntityEnderColossus owner;
    
    public EntityEnderColossusCrystal(final World p_i1735_1_) {
        super(p_i1735_1_);
        this.func_110163_bv();
        this.setSize(2.0f, 2.0f);
        this.innerRotation = this.rand.nextInt(100000);
        this.experienceValue = 10;
        this.isAirBorne = true;
        this.onGround = false;
    }
    
    public String getSummonName() {
        return "EnderColossusCrystal";
    }
    
    protected boolean canTriggerWalking() {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public int getBrightnessForRender(final float p_70070_1_) {
        return 15728880;
    }
    
    public float getBrightness(final float p_70013_1_) {
        return 1.0f;
    }
    
    public void setDead() {
        super.setDead();
        if (this.owner != null) {
            final EntityEnderColossus owner = this.owner;
            --owner.numOfCrystals;
        }
    }
    
    protected void onDeathUpdate() {
        this.moveEntity(this.motionX, this.motionY, this.motionZ);
        this.motionX *= 0.99;
        this.motionY *= 0.99;
        this.motionZ *= 0.99;
        this.motionY -= 0.1;
        if (this.isBurning()) {
            this.onGround = true;
        }
        if (!this.worldObj.isRemote && (this.isEntityInsideOpaqueBlock() || !this.worldObj.blockExists((int)this.posX, (int)this.posY, (int)this.posZ) || this.onGround || this.worldObj.getBlock((int)this.posX, (int)this.posY - 1, (int)this.posZ).getMaterial().isSolid())) {
            if (!this.worldObj.isRemote && this.worldObj.getGameRules().getGameRuleBooleanValue("doMobLoot")) {
                this.entityDropItem(new ItemStack(Blocks.glass, 1), 20.0f);
                this.entityDropItem(new ItemStack(Blocks.glass, 1), 28.0f);
                int i = 50;
                while (i > 0) {
                    final int j = EntityXPOrb.getXPSplit(i);
                    i -= j;
                    this.worldObj.spawnEntityInWorld(new EntityXPOrb(this.worldObj, this.posX, this.posY + 20.0, this.posZ, j));
                }
            }
            for (int i = 0; i < 200; ++i) {
                final double d2 = this.rand.nextGaussian() * 0.02;
                final double d3 = this.rand.nextGaussian() * 0.02;
                final double d4 = this.rand.nextGaussian() * 0.02;
                this.worldObj.spawnParticle("hugeexplosion", this.posX + this.rand.nextFloat() * this.width * 2.0f - this.width, this.posY + this.rand.nextFloat() * this.height, this.posZ + this.rand.nextFloat() * this.width * 2.0f - this.width, d2, d3, d4);
            }
            this.setDead();
            if (!this.worldObj.isRemote) {
                this.worldObj.createExplosion(null, this.posX, this.posY, this.posZ, 6.0f * this.rand.nextInt(9) + 6.0f, true);
            }
        }
    }
    
    public void onLivingUpdate() {
        super.onLivingUpdate();
        this.updateEnderColossusEnderCrystal();
        this.ignoreFrustumCheck = true;
        this.renderDistanceWeight = 100.0;
        ++this.innerRotation;
    }
    
    protected void updateEntityActionState() {
        final double d0 = this.waypointX - this.posX;
        final double d2 = this.waypointY - this.posY;
        final double d3 = this.waypointZ - this.posZ;
        double d4 = d0 * d0 + d2 * d2 + d3 * d3;
        if (this.getDistanceSq(this.waypointX, this.waypointY, this.waypointZ) > 10000.0) {
            final double d5 = MathHelper.sqrt_double(d4);
            this.motionX += d0 / d5 * 0.8 - this.motionX;
            this.motionY += d2 / d5 * 0.8 - this.motionY;
            this.motionZ += d3 / d5 * 0.8 - this.motionZ;
        }
        if (d4 < 1.0 || d4 > 20000.0) {
            if (this.owner != null) {
                this.waypointX = this.owner.posX + (this.rand.nextFloat() * 4.0f - 2.0f) * (this.owner.width * 2.0f);
                this.waypointY = this.owner.posY + this.owner.height + 48.0 + (this.rand.nextFloat() * 2.0f - 1.0f) * 24.0f;
                this.waypointZ = this.owner.posZ + (this.rand.nextFloat() * 4.0f - 2.0f) * (this.owner.width * 2.0f);
            }
            else {
                this.waypointX = this.posX + (this.rand.nextFloat() * 2.0f - 1.0f) * 16.0f;
                this.waypointY = this.posY + (this.rand.nextFloat() * 2.0f - 1.0f) * 16.0f;
                this.waypointZ = this.posZ + (this.rand.nextFloat() * 2.0f - 1.0f) * 16.0f;
            }
        }
        if (this.courseChangeCooldown-- <= 0) {
            this.courseChangeCooldown += this.rand.nextInt(5) + 2;
            d4 = MathHelper.sqrt_double(d4);
            if (this.isCourseTraversable(this.waypointX, this.waypointY, this.waypointZ, d4)) {
                if (d4 > 4048.0) {
                    this.motionX += d0 / d4 * 0.2;
                    this.motionY += d2 / d4 * 0.2;
                    this.motionZ += d3 / d4 * 0.2;
                }
                else {
                    this.motionX += d0 / d4 * 0.1;
                    this.motionY += d2 / d4 * 0.1;
                    this.motionZ += d3 / d4 * 0.1;
                }
            }
            else {
                this.waypointX = this.posX;
                this.waypointY = this.posY;
                this.waypointZ = this.posZ;
            }
        }
        if (this.owner == null) {
            final List<?> list1111 = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(256.0, 256.0, 256.0));
            if (list1111 != null && !list1111.isEmpty()) {
                for (Object o : list1111) {
                    final Entity entity1 = (Entity) o;
                    if (entity1 != null && entity1 instanceof EntityEnderColossus && ((EntityEnderColossus) entity1).numOfCrystals < 20) {
                        this.owner = (EntityEnderColossus) entity1;
                        final EntityEnderColossus owner = this.owner;
                        ++owner.numOfCrystals;
                    }
                }
            }
        }
    }
    
    private boolean isCourseTraversable(final double p_70790_1_, final double p_70790_3_, final double p_70790_5_, final double p_70790_7_) {
        final double d4 = (this.waypointX - this.posX) / p_70790_7_;
        final double d5 = (this.waypointY - this.posY) / p_70790_7_;
        final double d6 = (this.waypointZ - this.posZ) / p_70790_7_;
        final AxisAlignedBB axisalignedbb = this.boundingBox.copy();
        for (int i = 1; i < p_70790_7_; ++i) {
            axisalignedbb.offset(d4, d5, d6);
            if (!this.worldObj.getCollidingBoundingBoxes(this, axisalignedbb).isEmpty()) {
                return false;
            }
        }
        return true;
    }
    
    private void updateEnderColossusEnderCrystal() {
        if (this.owner != null) {
            if (this.isDead) {
                this.owner.attackEntityFromPart(this.owner.rightEye, new DamageSource("blindness").setDamageBypassesArmor().setDamageIsAbsolute(), 1000.0f);
                this.owner.hurtResistantTime = 0;
                this.owner.attackEntityFromPart(this.owner.leftEye, new DamageSource("blindness").setDamageBypassesArmor().setDamageIsAbsolute(), 1000.0f);
                this.owner.hurtResistantTime = 0;
                if (!this.owner.isStunned) {
                    final EntityEnderColossus owner = this.owner;
                    ++owner.destroyedCrystals;
                }
                this.owner = null;
            }
            else if (this.isEntityAlive() && !this.owner.isStunned) {
                this.owner.heal(60.0f);
            }
        }
        if (this.owner == null && this.rand.nextInt(10) == 0) {
            final float f = 256.0f;
            final List<? extends EntityEnderColossus> list = this.worldObj.getEntitiesWithinAABB(EntityEnderColossus.class, this.boundingBox.expand(f, f, f));
            EntityEnderColossus entityendercrystal = null;
            double d0 = Double.MAX_VALUE;
            for (final EntityEnderColossus entityendercrystal2 : list) {
                final double d2 = entityendercrystal2.getDistanceSqToEntity(this);
                if (d2 < d0) {
                    d0 = d2;
                    entityendercrystal = entityendercrystal2;
                }
            }
            this.owner = entityendercrystal;
        }
    }
    
    public boolean attackEntityFrom(final DamageSource source, final float amount) {
        if (this.isEntityInvulnerable()) {
            return false;
        }
        if (source.getEntity() instanceof EntityEndermanMinion || source.getEntity() instanceof EntityEnderColossus || source.getEntity() instanceof EntityDragon || source.getEntity() instanceof EntityEnderColossusCrystal || source.getEntity() instanceof EntityDragonMinion) {
            return false;
        }
        if (source.isExplosion() || source.isFireDamage()) {
            this.onGround = true;
        }
        return super.attackEntityFrom(source, amount);
    }
    
    protected String getHurtSound() {
        return "mob.irongolem.hit";
    }
    
    protected String getDeathSound() {
        return "mob.irongolem.death";
    }
    
    public EnumMinionType getMinionType() {
        return EnumMinionType.SPECIAL;
    }
    
    public void setMinionType(final int type) {
    }
    
    public EntityLiving getMaster() {
        return this.owner;
    }
    
    public void setMaster(final EntityLiving entity) {
    }
    
    public int getMinionTypeInt() {
        return 0;
    }
}
