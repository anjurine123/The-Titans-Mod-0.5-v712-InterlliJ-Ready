// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.misc;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EntityTitan;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.entity.projectile.EntityFireball;

public class EntityCustomFireball extends EntityFireball
{
    public float explosionRadius;
    public float impactDamage;
    public boolean canCauseFires;
    
    public EntityCustomFireball(final World worldIn) {
        super(worldIn);
    }
    
    public EntityCustomFireball(final World worldIn, final EntityLivingBase p_i1771_2_, final double p_i1771_3_, final double p_i1771_5_, final double p_i1771_7_) {
        super(worldIn, p_i1771_2_, p_i1771_3_, p_i1771_5_, p_i1771_7_);
    }
    
    public EntityCustomFireball(final World worldIn, final double p_i1772_2_, final double p_i1772_4_, final double p_i1772_6_, final double p_i1772_8_, final double p_i1772_10_, final double p_i1772_12_) {
        super(worldIn, p_i1772_2_, p_i1772_4_, p_i1772_6_, p_i1772_8_, p_i1772_10_, p_i1772_12_);
    }
    
    public EntityCustomFireball(final World worldIn, final EntityLivingBase p_i1771_2_, final double p_i1771_3_, final double p_i1771_5_, final double p_i1771_7_, final int id) {
        this(worldIn, p_i1771_2_, p_i1771_3_, p_i1771_5_, p_i1771_7_);
        this.setFireballID(id);
    }
    
    public void onImpactPublic(final EntityLivingBase movingObject) {
        if (movingObject != null && this.shootingEntity != null && this.shootingEntity instanceof EntityLiving && ((EntityLiving)this.shootingEntity).canAttackClass(movingObject.getClass())) {
            if (this.shootingEntity instanceof EntityTitan) {
                ((EntityTitan)this.shootingEntity).attackChoosenEntity(movingObject, this.impactDamage, (int)this.explosionRadius);
            }
            else {
                this.shootingEntity.attackEntityAsMob(movingObject);
            }
            this.playSound("random.explode", 4.0f, (1.0f + (this.worldObj.rand.nextFloat() - this.worldObj.rand.nextFloat()) * 0.2f) * 0.7f);
            this.setDead();
        }
    }
    
    protected void onImpact(final MovingObjectPosition movingObject) {
        if (!this.worldObj.isRemote) {
            if (movingObject.entityHit != null && movingObject.entityHit instanceof EntityFireball) {
                return;
            }
            if (movingObject.entityHit != null && movingObject.entityHit instanceof EntityLivingBase) {
                if (this.shootingEntity != null && this.shootingEntity instanceof EntityLiving && ((EntityLiving)this.shootingEntity).canAttackClass(movingObject.entityHit.getClass())) {
                    this.onImpactPublic((EntityLivingBase)movingObject.entityHit);
                }
            }
            else {
                this.setDead();
            }
        }
    }
    
    public boolean canBeCollidedWith() {
        return false;
    }
    
    public boolean attackEntityFrom(final DamageSource source, final float amount) {
        return false;
    }
    
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(21, 0);
    }
    
    public int getFireballID() {
        return this.dataWatcher.getWatchableObjectInt(21);
    }
    
    public void setFireballID(final int p_82215_1_) {
        this.dataWatcher.updateObject(21, p_82215_1_);
    }
    
    public void writeEntityToNBT(final NBTTagCompound p_70014_1_) {
        super.writeEntityToNBT(p_70014_1_);
        p_70014_1_.setInteger("FireballID", this.getFireballID());
    }
    
    public void readEntityFromNBT(final NBTTagCompound p_70037_1_) {
        super.readEntityFromNBT(p_70037_1_);
        if (p_70037_1_.hasKey("FireballID", 99)) {
            this.setFireballID(p_70037_1_.getInteger("FireballID"));
        }
    }
    
    public boolean isBurning() {
        return this.canCauseFires;
    }
    
    public void setFire(final int p_70015_1_) {
        if (this.canCauseFires) {
            super.setFire(p_70015_1_);
        }
    }
    
    public void onUpdate() {
        if (this.shootingEntity != null) {
            if (this.shootingEntity instanceof EntityMagicUser) {
                this.setFireballID(0);
            }
        }
        else if (!this.worldObj.isRemote) {
            this.setDead();
        }
        switch (this.getFireballID()) {
            case 1: {
                this.setSize(1.5f, 1.5f);
                this.impactDamage = 200.0f;
                this.canCauseFires = false;
                this.explosionRadius = 3.0f;
                break;
            }
            case 2: {
                this.setSize(2.0f, 2.0f);
                this.impactDamage = 600.0f;
                this.canCauseFires = true;
                this.explosionRadius = 3.0f;
                break;
            }
            case 3: {
                this.setSize(1.5f, 1.5f);
                this.impactDamage = 300.0f;
                this.canCauseFires = true;
                this.explosionRadius = 4.0f;
                break;
            }
            case 4: {
                this.setSize(4.0f, 4.0f);
                this.impactDamage = 1500.0f;
                this.canCauseFires = false;
                this.explosionRadius = 8.0f;
                break;
            }
            case 5: {
                this.setSize(6.0f, 6.0f);
                this.impactDamage = 10000.0f;
                this.canCauseFires = false;
                this.explosionRadius = 12.0f;
                break;
            }
            case 6: {
                this.setSize(2.0f, 2.0f);
                this.impactDamage = 60.0f;
                this.canCauseFires = false;
                this.explosionRadius = 1.0f;
                break;
            }
            default: {
                this.setSize(6.0f, 6.0f);
                this.impactDamage = 10000.0f;
                this.canCauseFires = true;
                this.explosionRadius = 12.0f;
                break;
            }
        }
        super.onUpdate();
    }
}
