// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan;

import net.minecraft.util.DamageSource;
import net.minecraft.util.MathHelper;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.entity.monster.EntitySlime;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.entity.monster.EntityMagmaCube;
import net.minecraft.entity.titan.ai.EntityAINearestTargetTitan;
import net.minecraft.entity.deity.IDeity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.world.World;

public class EntityMagmaCubeTitan extends EntitySlimeTitan
{
    public EntityMagmaCubeTitan(final World worldIn) {
        super(worldIn);
        this.shouldParticlesBeUpward = true;
    }
    
    @Override
    protected void applyEntityAI() {
        this.targetTasks.addTask(1, new EntityAIHurtByTarget(this, true));
        if (TheTitans.TitansFFAMode) {
            this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IDeity.MagmaCubeTitanSorter));
        }
        else {
            this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IDeity.SearchForAThingToKill));
        }
    }
    
    @Override
    public int getNameColor() {
        return 12632256;
    }
    
    @Override
    protected String getSlimeParticle() {
        return "flame";
    }
    
    @Override
    public boolean canAttackClass(final Class p_70686_1_) {
        return p_70686_1_ != EntityMagmaCube.class && p_70686_1_ != EntityMagmaCubeTitan.class;
    }
    
    @Override
    public boolean getCanSpawnHere() {
        return this.rand.nextInt(50) == 0 && this.worldObj.difficultySetting != EnumDifficulty.PEACEFUL;
    }
    
    @Override
    public int getMinionSpawnRate() {
        return TheTitans.MagmaCubeTitanMinionSpawnrate;
    }
    
    @Override
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.5);
    }
    
    @Override
    protected boolean isValidLightLevel() {
        return true;
    }
    
    @Override
    public boolean handleLavaMovement() {
        return false;
    }
    
    @Override
    protected boolean makesSoundOnLand() {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public int getBrightnessForRender(final float p_70070_1_) {
        return 15728880;
    }
    
    public float getBrightness(final float p_70013_1_) {
        return 1.0f;
    }
    
    @Override
    protected String func_180487_n() {
        return "flame";
    }
    
    @Override
    protected EntitySlime createProtoInstance() {
        return new EntityMagmaCube(this.worldObj);
    }
    
    @Override
    protected EntitySlimeTitan createInstance() {
        return new EntityMagmaCubeTitan(this.worldObj);
    }
    
    @Override
    protected Item getDropItem() {
        return Items.magma_cream;
    }
    
    public boolean isBurning() {
        return false;
    }
    
    @Override
    protected int getJumpDelay() {
        return super.getJumpDelay() * 4;
    }
    
    @Override
    protected String getDeathSound() {
        return "mob.magmacube.jump";
    }
    
    @Override
    protected void alterSquishAmount() {
        this.squishAmount *= 0.95f;
    }
    
    @Override
    protected void jump() {
        this.motionY = 4.0 + this.getSlimeSize() * 0.33f;
        this.isAirBorne = true;
        if (this.getAttackTarget() != null) {
            final double d01 = this.getAttackTarget().posX - this.posX;
            final double d2 = this.getAttackTarget().posZ - this.posZ;
            final float f21 = MathHelper.sqrt_double(d01 * d01 + d2 * d2);
            final double hor = 1.0 + this.getSlimeSize() * 0.25f;
            this.motionX = d01 / f21 * hor * hor + this.motionX * hor;
            this.motionZ = d2 / f21 * hor * hor + this.motionZ * hor;
        }
    }
    
    protected void func_180466_bG() {
        this.motionY = 2.5f + this.getSlimeSize() * 0.05f;
        this.isAirBorne = true;
        if (this.getAttackTarget() != null) {
            final double d01 = this.getAttackTarget().posX - this.posX;
            final double d2 = this.getAttackTarget().posZ - this.posZ;
            final float f21 = MathHelper.sqrt_double(d01 * d01 + d2 * d2);
            final double hor = 1.0 + this.getSlimeSize() * 0.25f;
            this.motionX = d01 / f21 * hor * hor + this.motionX * hor;
            this.motionZ = d2 / f21 * hor * hor + this.motionZ * hor;
        }
    }
    
    protected boolean canDamagePlayer() {
        return true;
    }
    
    @Override
    protected int getAttackStrength() {
        return this.getSlimeSize() * 60;
    }
    
    @Override
    protected String getJumpSound() {
        return "mob.magmacube.big";
    }
    
    @Override
    public boolean attackEntityFrom(final DamageSource source, final float amount) {
        if (this.isEntityInvulnerable()) {
            return false;
        }
        if (source.isFireDamage()) {
            this.heal(amount);
            return false;
        }
        return super.attackEntityFrom(source, amount);
    }
    
    @Override
    protected double cap() {
        return super.cap();
    }
}
