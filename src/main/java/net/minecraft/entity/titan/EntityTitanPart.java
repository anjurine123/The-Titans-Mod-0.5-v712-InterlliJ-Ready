// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan;

import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.DamageSource;
import net.minecraft.nbt.NBTTagCompound;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;

public class EntityTitanPart extends Entity
{
    private ITitanHitbox entity;
    private String partName;
    private boolean shouldCrush;
    
    public EntityTitanPart(final World world) {
        super(world);
        this.preventEntitySpawning = true;
        this.noClip = true;
    }
    
    public EntityTitanPart(final World world, final ITitanHitbox entity, final String partName, final float width, final float height) {
        this(world);
        this.setSize(width, height);
        this.entity = entity;
        this.partName = partName;
        if (entity instanceof Entity) {
            this.setPosition(((Entity)entity).posX, ((Entity)entity).posY, ((Entity)entity).posZ);
        }
    }
    
    public EntityTitanPart(final World world, final ITitanHitbox entity, final String partName, final float width, final float height, final boolean shouldCrush) {
        this(world, entity, partName, width, height);
        this.shouldCrush = shouldCrush;
    }
    
    public ITitanHitbox getParent() {
        return this.entity;
    }
    
    public boolean shouldCrush() {
        return this.shouldCrush;
    }
    
    public String getCommandSenderName() {
        return this.partName;
    }
    
    protected boolean canTriggerWalking() {
        return false;
    }
    
    public float getRenderSizeModifier() {
        return this.width;
    }
    
    @SideOnly(Side.CLIENT)
    public float getShadowSize() {
        return (this.entity != null && this.entity instanceof EntityLivingBase && this.posY > ((EntityLivingBase)this.entity).posY) ? ((float)(((EntityLivingBase)this.entity).posY - this.posY)) : 0.0f;
    }
    
    public boolean isBurning() {
        return this.entity != null && this.entity instanceof EntityLivingBase && ((EntityLivingBase)this.entity).isBurning();
    }
    
    protected void entityInit() {
    }
    
    protected void readEntityFromNBT(final NBTTagCompound p_70037_1_) {
    }
    
    protected void writeEntityToNBT(final NBTTagCompound p_70014_1_) {
    }
    
    public boolean canBeCollidedWith() {
        return this.getBoundingBox() != null;
    }
    
    public boolean isEntityInvulnerable() {
        return this.isInvisible() || super.isEntityInvulnerable();
    }
    
    public boolean attackEntityFrom(final DamageSource source, final float damage) {
        return !this.isEntityInvulnerable() && this.entity != null && this.entity.attackEntityFromPart(this, source, damage);
    }
    
    public AxisAlignedBB getCollisionBox(final Entity entityIn) {
        return this.getBoundingBox();
    }
    
    public AxisAlignedBB getBoundingBox() {
        return (this.isInvisible() || this.entity == null) ? null : this.boundingBox;
    }
    
    public void setLocationAndAngles(double p_70012_1_, final double p_70012_3_, double p_70012_5_, final float p_70012_7_, final float p_70012_8_) {
        if (this.entity != null && this.entity instanceof EntityLivingBase) {
            p_70012_1_ += ((EntityLivingBase)this.entity).motionX;
            p_70012_5_ += ((EntityLivingBase)this.entity).motionZ;
        }
        super.setLocationAndAngles(p_70012_1_, p_70012_3_, p_70012_5_, p_70012_7_, p_70012_8_);
    }
    
    public void onUpdate() {
        if (this.entity != null && this.entity instanceof EntityLivingBase) {
            this.rotationYaw = ((EntityLivingBase)this.entity).renderYawOffset;
            if (this.entity instanceof EntityTitan) {
                this.setInvisible(((EntityTitan)this.entity).getWaiting() || ((EntityTitan)this.entity).getAnimID() == 13);
            }
            else {
                this.setInvisible(((EntityLivingBase)this.entity).isInvisible());
            }
        }
        if (this.entity == null || this.worldObj == null || (this.entity instanceof EntityLivingBase && !((EntityLivingBase)this.entity).isEntityAlive()) || ((EntityLivingBase)this.entity).isDead) {
            this.setDead();
        }
        super.onUpdate();
    }
}
