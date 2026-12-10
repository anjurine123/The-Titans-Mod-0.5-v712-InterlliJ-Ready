// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.misc;

import net.minecraft.util.AxisAlignedBB;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.init.Items;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.item.ItemStack;
import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.theTitans.common.api.DamageSourceExtra;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.projectile.EntityBulletWitherSkull;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.titan.EntitySnowGolemTitan;
import net.minecraft.entity.titan.EntityIronGolemTitan;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.titan.EntityTitanSpirit;
import net.minecraft.entity.EntityLivingBase;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.world.World;
import net.minecraft.entity.IRangedAttackMob;
import net.minecraft.entity.monster.EntityGolem;

public class EntityWitherTurretGround extends EntityGolem implements IRangedAttackMob
{
    public int shootingTimer;
    public int shots;
    
    public EntityWitherTurretGround(final World worldIn) {
        super(worldIn);
        this.shots = 20;
        this.isImmuneToFire = true;
        this.preventEntitySpawning = true;
        this.setSize(0.75f, 1.375f);
    }
    
    protected float func_110146_f(final float p_110146_1_, final float p_110146_2_) {
        return super.func_110146_f(p_110146_1_, p_110146_2_);
    }
    
    public void onKillCommand() {
        this.onDeathUpdate();
    }
    
    @SideOnly(Side.CLIENT)
    public int getBrightnessForRender(final float p_70070_1_) {
        return 15728880;
    }
    
    public float getBrightness(final float p_70013_1_) {
        return 1.0f;
    }
    
    protected void despawnEntity() {
    }
    
    public boolean isAIEnabled() {
        return true;
    }
    
    protected boolean canTargetEntity(final EntityLivingBase entity) {
        if (this.isPlayerCreated()) {
            return !(entity instanceof EntityTitanSpirit) && !(entity instanceof EntityPlayer) && !(entity instanceof EntityGolem) && !(entity instanceof EntityAgeable) && !(entity instanceof EntityIronGolemTitan) && !(entity instanceof EntitySnowGolemTitan);
        }
        return !(entity instanceof EntityTitanSpirit) && entity != null && entity.getCreatureAttribute() != EnumCreatureAttribute.UNDEAD;
    }
    
    public int getTotalArmorValue() {
        int i = this.getUnbreaking() * 6;
        if (i > 20) {
            i = 20;
        }
        return i;
    }
    
    public EnumCreatureAttribute getCreatureAttribute() {
        return EnumCreatureAttribute.UNDEAD;
    }
    
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(400000.0);
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.0);
        this.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(32.0);
        this.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(1.0);
    }
    
    protected boolean canTriggerWalking() {
        return false;
    }
    
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(16, (byte)0);
        this.dataWatcher.addObject(25, 0);
        this.dataWatcher.addObject(26, 0);
        this.dataWatcher.addObject(27, 0);
        this.dataWatcher.addObject(28, 0);
        this.dataWatcher.addObject(29, 0);
        this.dataWatcher.addObject(30, 0);
    }
    
    public int getDurability() {
        return this.dataWatcher.getWatchableObjectInt(25);
    }
    
    public void setDurability(final int p_82215_1_) {
        this.dataWatcher.updateObject(25, p_82215_1_);
    }
    
    public int getFerocity() {
        return this.dataWatcher.getWatchableObjectInt(26);
    }
    
    public void setFerocity(final int p_82215_1_) {
        this.dataWatcher.updateObject(26, p_82215_1_);
    }
    
    public int getManic() {
        return this.dataWatcher.getWatchableObjectInt(27);
    }
    
    public void setManic(final int p_82215_1_) {
        this.dataWatcher.updateObject(27, p_82215_1_);
    }
    
    public int getUnstability() {
        return this.dataWatcher.getWatchableObjectInt(28);
    }
    
    public void setUnstability(final int p_82215_1_) {
        this.dataWatcher.updateObject(28, p_82215_1_);
    }
    
    public int getShurakin() {
        return this.dataWatcher.getWatchableObjectInt(29);
    }
    
    public void setShurakin(final int p_82215_1_) {
        this.dataWatcher.updateObject(29, p_82215_1_);
    }
    
    public int getUnbreaking() {
        return this.dataWatcher.getWatchableObjectInt(30);
    }
    
    public void setUnbreaking(final int p_82215_1_) {
        this.dataWatcher.updateObject(30, p_82215_1_);
    }
    
    public void writeEntityToNBT(final NBTTagCompound tagCompound) {
        tagCompound.setBoolean("PlayerCreated", this.isPlayerCreated());
        tagCompound.setInteger("Ench1Level", this.getDurability());
        tagCompound.setInteger("Ench2Level", this.getFerocity());
        tagCompound.setInteger("Ench3Level", this.getManic());
        tagCompound.setInteger("Ench4Level", this.getUnstability());
        tagCompound.setInteger("Ench5Level", this.getShurakin());
        tagCompound.setInteger("Ench6Level", this.getUnbreaking());
    }
    
    public void readEntityFromNBT(final NBTTagCompound tagCompund) {
        this.setDurability(tagCompund.getInteger("Ench1Level"));
        this.setFerocity(tagCompund.getInteger("Ench2Level"));
        this.setManic(tagCompund.getInteger("Ench3Level"));
        this.setUnstability(tagCompund.getInteger("Ench4Level"));
        this.setShurakin(tagCompund.getInteger("Ench5Level"));
        this.setUnbreaking(tagCompund.getInteger("Ench6Level"));
        this.setPlayerCreated(tagCompund.getBoolean("PlayerCreated"));
    }
    
    public boolean canAttackClass(final Class p_70686_1_) {
        return !this.isPlayerCreated() || (p_70686_1_ != EntityPlayer.class && p_70686_1_ != EntityAgeable.class && p_70686_1_ != EntityGolem.class);
    }
    
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (this.shots <= 0 && this.shootingTimer <= 10) {
            this.shots = 20;
        }
        final float rotationYawHead = this.rotationYawHead;
        this.rotationYaw = rotationYawHead;
        this.renderYawOffset = rotationYawHead;
        this.onGround = true;
        this.isAirBorne = false;
        this.ignoreFrustumCheck = true;
        this.preventEntitySpawning = true;
        this.isImmuneToFire = true;
        this.prevPosX = this.posX;
        this.prevPosY = this.posY;
        this.prevPosZ = this.posZ;
        if (this.ticksExisted % 20 == 0) {
            this.heal(1.0f + this.getDurability());
        }
        if (!this.worldObj.isRemote) {
            final int i = MathHelper.floor_double(this.posX);
            final int j = MathHelper.floor_double(this.posY - 1.0);
            final int k = MathHelper.floor_double(this.posZ);
            if (!this.worldObj.getBlock(i, j, k).isBlockNormalCube()) {
                this.onDeathUpdate();
            }
        }
        final double d8 = this.getEntityAttribute(SharedMonsterAttributes.followRange).getBaseValue();
        final List<?> list11 = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.getBoundingBox().expand(d8, d8, d8).offset(0.0, -(d8 * 0.5), 0.0));
        if (list11 != null && !list11.isEmpty() && this.getAttackTarget() == null) {
            for (int i2 = 0; i2 < list11.size(); ++i2) {
                final Entity entity = (Entity)list11.get(i2);
                if (entity instanceof EntityLivingBase && entity.isEntityAlive() && this.getAttackTarget() == null && this.canTargetEntity((EntityLivingBase) entity) && this.canEntityBeSeen(entity) && entity.posY <= this.posY + 6.0) {
                    this.setAttackTarget((EntityLivingBase)entity);
                }
                else {
                    list11.remove(entity);
                }
            }
        }
        if (this.getAttackTarget() != null) {
            if (!this.worldObj.isRemote) {
                this.attackEntityWithRangedAttack(this.getAttackTarget(), 1.0f);
            }
            this.getLookHelper().setLookPositionWithEntity(this.getAttackTarget(), 20.0f, 180.0f);
            if (!this.getAttackTarget().isEntityAlive() || this.getAttackTarget().isDead || this.getAttackTarget().posY > this.posY + 8.0 || this.getAttackTarget().getDistanceSqToEntity(this) > 1024.0 || !this.canEntityBeSeen(this.getAttackTarget())) {
                this.setAttackTarget(null);
            }
            if (!this.canTargetEntity(this.getAttackTarget())) {
                this.setAttackTarget(null);
            }
        }
    }
    
    public void onUpdate() {
        super.onUpdate();
        for (int j = 0; j < 3; ++j) {
            final double d10 = this.func_82214_u(j);
            final double d11 = this.func_82208_v(j);
            final double d12 = this.func_82213_w(j);
            this.worldObj.spawnParticle("smoke", d10 + this.rand.nextGaussian() * 0.30000001192092896, d11 + this.rand.nextGaussian() * 0.30000001192092896, d12 + this.rand.nextGaussian() * 0.30000001192092896, 0.0, 0.0, 0.0);
        }
        this.prevPosX = this.posX;
        this.prevPosY = this.posY;
        this.prevPosZ = this.posZ;
        MathHelper.floor_double(this.posX);
        MathHelper.floor_double(this.posY);
        MathHelper.floor_double(this.posZ);
        this.motionX = 0.0;
        this.motionY = 0.0;
        this.motionZ = 0.0;
        if (this.shootingTimer >= 0) {
            --this.shootingTimer;
        }
        if (this.shootingTimer <= 0) {
            this.shootingTimer = 0;
        }
    }
    
    public void fall(final float distance, final float damageMultiplier) {
    }
    
    public boolean isPlayerCreated() {
        return (this.dataWatcher.getWatchableObjectByte(16) & 0x1) != 0x0;
    }
    
    public void setPlayerCreated(final boolean p_70849_1_) {
        final byte b0 = this.dataWatcher.getWatchableObjectByte(16);
        if (p_70849_1_) {
            this.dataWatcher.updateObject(16, (byte)(b0 | 0x1));
        }
        else {
            this.dataWatcher.updateObject(16, (byte)(b0 & 0xFFFFFFFE));
        }
    }
    
    private double func_82214_u(final int p_82214_1_) {
        if (p_82214_1_ <= 0) {
            return this.posX;
        }
        final float f = (this.renderYawOffset + 180 * (p_82214_1_ - 1)) / 180.0f * 3.1415927f;
        final float f2 = MathHelper.cos(f);
        return this.posX + f2 * 1.2;
    }
    
    private double func_82208_v(final int p_82208_1_) {
        return (p_82208_1_ <= 0) ? (this.posY + 0.5) : (this.posY + 1.15);
    }
    
    private double func_82213_w(final int p_82213_1_) {
        if (p_82213_1_ <= 0) {
            return this.posZ;
        }
        final float f = (this.renderYawOffset + 180 * (p_82213_1_ - 1)) / 180.0f * 3.1415927f;
        final float f2 = MathHelper.sin(f);
        return this.posZ + f2 * 1.2;
    }
    
    private void launchWitherSkullToEntity(final int p_82216_1_, final EntityLivingBase p_82216_2_) {
        if (p_82216_2_.getDistanceToEntity(this) > 24.0 || p_82216_2_.posY >= this.posY + 5.0) {
            this.launchWitherSkullToCoords(p_82216_1_, p_82216_2_.posX + (this.rand.nextDouble() * 2.0 - 1.0), p_82216_2_.posY + 0.5, p_82216_2_.posZ + (this.rand.nextDouble() * 2.0 - 1.0), false);
        }
        else {
            this.launchWitherSkullToCoords(p_82216_1_, p_82216_2_.posX, p_82216_2_.posY + 0.5, p_82216_2_.posZ, false);
        }
    }
    
    private void launchWitherSkullToCoords(final int p_82209_1_, final double p_82209_2_, final double p_82209_4_, final double p_82209_6_, final boolean p_82209_8_) {
        if (this.shootingTimer <= 0) {
            this.worldObj.playAuxSFXAtEntity(null, 1014, (int)this.posX, (int)this.posY, (int)this.posZ, 0);
            this.worldObj.playSoundEffect(this.posX, this.posY, this.posZ, "random.explode", 0.15f, (1.0f + (this.worldObj.rand.nextFloat() - this.worldObj.rand.nextFloat()) * 0.2f) * 1.8f);
            this.playSound("thetitans:turretShoot2", 3.0f, 1.0f);
            final double d3 = this.func_82214_u(1);
            final double d4 = this.func_82208_v(1);
            final double d5 = this.func_82213_w(1);
            final double d6 = p_82209_2_ - d3;
            final double d7 = p_82209_4_ - d4;
            final double d8 = p_82209_6_ - d5;
            final EntityBulletWitherSkull entitywitherskull = new EntityBulletWitherSkull(this.worldObj, this, d6, d7, d8);
            if (p_82209_8_) {
                entitywitherskull.setInvulnerable(true);
            }
            entitywitherskull.extraDamage = this.getFerocity() * 2;
            entitywitherskull.explosivePower = (int)(this.getUnstability() * 0.75f);
            entitywitherskull.speedFactor = this.getShurakin() * 0.1f;
            entitywitherskull.posY = d4;
            entitywitherskull.posX = d3;
            entitywitherskull.posZ = d5;
            this.worldObj.spawnEntityInWorld(entitywitherskull);
            this.playSound("thetitans:turretShoot2", 6.0f, 1.0f);
            final double d9 = this.func_82214_u(2);
            final double d10 = this.func_82208_v(2);
            final double d11 = this.func_82213_w(2);
            final double d12 = p_82209_2_ - d9;
            final double d13 = p_82209_4_ - d10;
            final double d14 = p_82209_6_ - d11;
            final EntityBulletWitherSkull entitywitherskull2 = new EntityBulletWitherSkull(this.worldObj, this, d12, d13, d14);
            if (p_82209_8_) {
                entitywitherskull2.setInvulnerable(true);
            }
            entitywitherskull2.extraDamage = this.getFerocity() * 2;
            entitywitherskull2.explosivePower = (int)(this.getUnstability() * 0.75f);
            entitywitherskull2.speedFactor = this.getShurakin() * 0.1f;
            entitywitherskull2.posY = d10;
            entitywitherskull2.posX = d9;
            entitywitherskull2.posZ = d11;
            this.worldObj.spawnEntityInWorld(entitywitherskull2);
            --this.shots;
            --this.shots;
            if (this.shots > 0) {
                this.shootingTimer = 2;
            }
            else {
                this.shootingTimer = 20 - this.getManic() * 6;
                for (int j = 0; j < 3; ++j) {
                    final double d15 = this.func_82214_u(j);
                    final double d16 = this.func_82208_v(j);
                    final double d17 = this.func_82213_w(j);
                    this.worldObj.spawnParticle("largesmoke", d15 + this.rand.nextGaussian() * 0.30000001192092896, d16 + this.rand.nextGaussian() * 0.30000001192092896, d17 + this.rand.nextGaussian() * 0.30000001192092896, 0.0, 0.0, 0.0);
                }
            }
        }
    }
    
    public boolean attackEntityFrom(final DamageSource source, final float amount) {
        if (this.isEntityInvulnerable()) {
            return false;
        }
        if (source.getEntity() instanceof EntityWitherTurretMortar || source.getEntity() instanceof EntityWitherTurretGround || source.getEntity() instanceof EntityWitherTurret) {
            return false;
        }
        if (source == DamageSource.anvil || source == DamageSource.generic || source == DamageSource.inFire || source == DamageSource.lava || source == DamageSourceExtra.lightningBolt || source == DamageSource.onFire || source == DamageSource.magic || source == DamageSource.wither || source == DamageSource.fallingBlock || source == DamageSource.drown || source == DamageSource.cactus) {
            return false;
        }
        final Entity entity = source.getEntity();
        if (entity instanceof EntityLivingBase && !this.isEntityInvulnerable()) {
            final List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(100.0, 100.0, 100.0));
            for (Object o : list) {
                final Entity entity2 = (Entity) o;
                if (entity2 instanceof EntityWitherTurretGround) {
                    final EntityWitherTurretGround entitypigzombie = (EntityWitherTurretGround) entity2;
                    entitypigzombie.setAttackTarget((EntityLivingBase) entity);
                    entitypigzombie.setRevengeTarget((EntityLivingBase) entity);
                }
                this.setAttackTarget((EntityLivingBase) entity);
                this.setRevengeTarget((EntityLivingBase) entity);
                this.shootingTimer -= 4;
            }
        }
        return super.attackEntityFrom(source, amount);
    }
    
    public void attackEntityWithRangedAttack(final EntityLivingBase p_82196_1_, final float p_82196_2_) {
        this.launchWitherSkullToEntity(1, p_82196_1_);
        this.getLookHelper().setLookPositionWithEntity(p_82196_1_, 180.0f, 180.0f);
    }
    
    protected String getLivingSound() {
        return "mob.wither.idle";
    }
    
    protected String getHurtSound() {
        return "mob.wither.hurt";
    }
    
    protected String getDeathSound() {
        return this.isPlayerCreated() ? "mob.wither.hurt" : "mob.wither.death";
    }
    
    protected void onDeathUpdate() {
        this.setDead();
        if (!this.worldObj.isRemote) {
            if (this.getHealth() <= 0.0f) {
                this.playSound("thetitans:turretDeath2", 6.0f, 1.0f);
                for (int j1 = 1; j1 < 3; ++j1) {
                    final double d10 = this.func_82214_u(j1);
                    final double d11 = this.func_82208_v(j1);
                    final double d12 = this.func_82213_w(j1);
                    this.worldObj.createExplosion((this.isPlayerCreated() && this.worldObj.getClosestPlayerToEntity(this, -1.0) != null) ? this.worldObj.getClosestPlayerToEntity(this, -1.0) : ((Entity)null), d10 + this.rand.nextGaussian() * 0.1, d11 + this.rand.nextGaussian() * 0.1, d12 + this.rand.nextGaussian() * 0.1, 3.0f, false);
                }
            }
            if (this.worldObj.getGameRules().getGameRuleBooleanValue("doMobLoot")) {
                if (this.isPlayerCreated()) {
                    final ItemStack goodTurret = new ItemStack(TitanItems.goodTurret2);
                    if (this.getDurability() > 0) {
                        goodTurret.addEnchantment(TheTitans.turretEnchant1, this.getDurability());
                    }
                    if (this.getFerocity() > 0) {
                        goodTurret.addEnchantment(TheTitans.turretEnchant2, this.getFerocity());
                    }
                    if (this.getManic() > 0) {
                        goodTurret.addEnchantment(TheTitans.turretEnchant3, this.getManic());
                    }
                    if (this.getUnstability() > 0) {
                        goodTurret.addEnchantment(TheTitans.turretEnchant4, this.getUnstability());
                    }
                    if (this.getShurakin() > 0) {
                        goodTurret.addEnchantment(TheTitans.turretEnchant5, this.getShurakin());
                    }
                    if (this.getUnbreaking() > 0) {
                        goodTurret.addEnchantment(Enchantment.unbreaking, this.getUnbreaking());
                    }
                    this.entityDropItem(goodTurret, this.getEyeHeight());
                }
                else {
                    this.entityDropItem(new ItemStack(Items.skull, 1, 1), this.getEyeHeight());
                    this.entityDropItem(new ItemStack(Items.skull, 1, 1), this.getEyeHeight() + 1.0f);
                    int i = 200;
                    while (i > 0) {
                        final int k = EntityXPOrb.getXPSplit(i);
                        i -= k;
                        this.worldObj.spawnEntityInWorld(new EntityXPOrb(this.worldObj, this.posX, this.posY + 10.0, this.posZ, k));
                    }
                }
            }
        }
    }
    
    public float getEyeHeight() {
        return 1.1f;
    }
    
    public AxisAlignedBB getCollisionBox(final Entity entityIn) {
        return entityIn.boundingBox;
    }
    
    public AxisAlignedBB getBoundingBox() {
        return this.boundingBox;
    }
    
    public boolean canBeCollidedWith() {
        return true;
    }
    
    public boolean canBePushed() {
        return false;
    }
    
    public boolean isEnchanted() {
        return this.getDurability() > 0 || this.getFerocity() > 0 || this.getManic() > 0 || this.getUnstability() > 0 || this.getShurakin() > 0 || this.getUnbreaking() > 0;
    }
    
    protected void collideWithNearbyEntities() {
    }
    
    public void knockBack(final Entity p_70653_1_, final float p_70653_2_, final double p_70653_3_, final double p_70653_5_) {
    }
    
    public void addVelocity(final double x, final double y, final double z) {
    }
    
    public void moveEntity(final double x, final double y, final double z) {
    }
    
    protected int decreaseAirSupply(final int p_70682_1_) {
        return p_70682_1_;
    }
    
    public boolean interact(final EntityPlayer p_70085_1_) {
        if (super.interact(p_70085_1_)) {
            return true;
        }
        if (!this.worldObj.isRemote && this.isPlayerCreated() && p_70085_1_.getHeldItem() == null) {
            this.onDeathUpdate();
            return true;
        }
        return false;
    }
}
