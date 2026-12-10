// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.projectile;

import java.util.ArrayList;
import com.google.common.collect.Lists;
import net.minecraft.entity.titan.EntityEnderColossus;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.titan.EntityTitanPart;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.titan.EntityTitan;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;

public class EntitySkeletonTitanGiantArrow extends Entity
{
    public EntityLivingBase shootingEntity;
    public double accelerationX;
    public double accelerationY;
    public double accelerationZ;
    
    @SideOnly(Side.CLIENT)
    public boolean isInRangeToRenderDist(final double p_70112_1_) {
        double d1 = this.boundingBox.getAverageEdgeLength() * 8.0;
        d1 *= 64.0;
        return p_70112_1_ < d1 * d1;
    }
    
    protected void entityInit() {
        this.dataWatcher.addObject(19, 0);
    }
    
    public int getArrowType() {
        return this.dataWatcher.getWatchableObjectInt(19);
    }
    
    public void setArrowType(final int type) {
        this.dataWatcher.updateObject(19, type);
    }
    
    public EntitySkeletonTitanGiantArrow(final World worldIn) {
        super(worldIn);
        this.setSize(8.0f, 8.0f);
    }
    
    public EntitySkeletonTitanGiantArrow(final World p_i1761_1_, final EntityLivingBase p_i1761_2_, double p_i1761_3_, double p_i1761_5_, double p_i1761_7_) {
        this(p_i1761_1_);
        this.shootingEntity = p_i1761_2_;
        this.setLocationAndAngles(p_i1761_2_.posX, p_i1761_2_.posY, p_i1761_2_.posZ, p_i1761_2_.rotationYaw, p_i1761_2_.rotationPitch);
        this.setPosition(this.posX, this.posY, this.posZ);
        this.yOffset = 0.0f;
        final double motionX = 0.0;
        this.motionZ = motionX;
        this.motionY = motionX;
        this.motionX = motionX;
        p_i1761_3_ += this.rand.nextGaussian() * 0.4;
        p_i1761_5_ += this.rand.nextGaussian() * 0.4;
        p_i1761_7_ += this.rand.nextGaussian() * 0.4;
        final double d3 = MathHelper.sqrt_double(p_i1761_3_ * p_i1761_3_ + p_i1761_5_ * p_i1761_5_ + p_i1761_7_ * p_i1761_7_);
        this.accelerationX = p_i1761_3_ / d3 * 0.15;
        this.accelerationY = p_i1761_5_ / d3 * 0.15;
        this.accelerationZ = p_i1761_7_ / d3 * 0.15;
        this.motionX += this.accelerationX;
        this.motionY += this.accelerationY;
        this.motionZ += this.accelerationZ;
        this.rotationYaw = p_i1761_2_.rotationYawHead;
    }
    
    public EntitySkeletonTitanGiantArrow(final World p_i1760_1_, final double p_i1760_2_, final double p_i1760_4_, final double p_i1760_6_, final double p_i1760_8_, final double p_i1760_10_, final double p_i1760_12_) {
        this(p_i1760_1_);
        this.setLocationAndAngles(p_i1760_2_, p_i1760_4_, p_i1760_6_, this.rotationYaw, this.rotationPitch);
        this.setPosition(p_i1760_2_, p_i1760_4_, p_i1760_6_);
        final double d6 = MathHelper.sqrt_double(p_i1760_8_ * p_i1760_8_ + p_i1760_10_ * p_i1760_10_ + p_i1760_12_ * p_i1760_12_);
        this.accelerationX = p_i1760_8_ / d6 * 0.15;
        this.accelerationY = p_i1760_10_ / d6 * 0.15;
        this.accelerationZ = p_i1760_12_ / d6 * 0.15;
    }
    
    public void onImpact(final MovingObjectPosition movingObject) {
        if (!this.worldObj.isRemote) {
            float f = 900.0f;
            if (movingObject.entityHit != null && this.shootingEntity != null && this.shootingEntity instanceof EntityLiving && movingObject.entityHit instanceof EntityLivingBase && ((EntityLiving)this.shootingEntity).canAttackClass(movingObject.entityHit.getClass())) {
                if (this.shootingEntity instanceof EntityTitan) {
                    if (this.getArrowType() == 0) {
                        f = (float)((EntityTitan)this.shootingEntity).getAttackValue(1.0);
                    }
                    if (this.getArrowType() == 1) {
                        f = (float)((EntityTitan)this.shootingEntity).getAttackValue(10.0);
                    }
                    if (this.getArrowType() == 2) {
                        f = (float)((EntityTitan)this.shootingEntity).getAttackValue(100.0);
                    }
                    ((EntityTitan)this.shootingEntity).attackChoosenEntity(movingObject.entityHit, f, 10);
                }
                else {
                    movingObject.entityHit.attackEntityFrom(DamageSource.causeThrownDamage(this, this.shootingEntity), f);
                }
                this.playSound("thetitans:slashFlesh", 3.0f, 1.5f);
                if ((movingObject.entityHit instanceof EntityTitan || movingObject.entityHit instanceof EntityTitanPart) && !this.isInvisible()) {
                    this.worldObj.createExplosion(this, this.posX, this.posY, this.posZ, 3.0f, false);
                    this.setDead();
                }
            }
        }
    }
    
    public void writeEntityToNBT(final NBTTagCompound p_70014_1_) {
        p_70014_1_.setInteger("ArrowType", this.getArrowType());
        p_70014_1_.setTag("direction", this.newDoubleNBTList(new double[] { this.motionX, this.motionY, this.motionZ }));
    }
    
    public void readEntityFromNBT(final NBTTagCompound p_70037_1_) {
        this.setArrowType(p_70037_1_.getInteger("ArrowType"));
        if (p_70037_1_.hasKey("direction", 9)) {
            final NBTTagList nbttaglist = p_70037_1_.getTagList("direction", 6);
            this.motionX = nbttaglist.func_150309_d(0);
            this.motionY = nbttaglist.func_150309_d(1);
            this.motionZ = nbttaglist.func_150309_d(2);
        }
        else {
            this.setDead();
        }
    }
    
    public boolean canBeCollidedWith() {
        return false;
    }
    
    public boolean attackEntityFrom(final DamageSource source, final float amount) {
        return false;
    }
    
    protected float getMotionFactor() {
        return 0.99f;
    }
    
    public boolean isBurning() {
        return false;
    }
    
    public void onUpdate() {
        this.onEntityUpdate();
        if (this.shootingEntity != null && this.shootingEntity instanceof EntityEnderColossus) {
            this.setInvisible(true);
        }
        if (!this.worldObj.isRemote && (this.posY <= -100.0 || this.ticksExisted > 300 || this.shootingEntity == null || !this.shootingEntity.isEntityAlive())) {
            this.setDead();
        }
        if (this.prevRotationPitch == 0.0f && this.prevRotationYaw == 0.0f) {
            final float f = MathHelper.sqrt_double(this.motionX * this.motionX + this.motionZ * this.motionZ);
            final float n = (float)(Math.atan2(this.motionX, this.motionZ) * 180.0 / 3.141592653589793);
            this.rotationYaw = n;
            this.prevRotationYaw = n;
            final float n2 = (float)(Math.atan2(this.motionY, f) * 180.0 / 3.141592653589793);
            this.rotationPitch = n2;
            this.prevRotationPitch = n2;
        }
        this.posX += this.motionX;
        this.posY += this.motionY;
        this.posZ += this.motionZ;
        final float f2 = MathHelper.sqrt_double(this.motionX * this.motionX + this.motionZ * this.motionZ);
        this.rotationYaw = (float)(Math.atan2(this.motionX, this.motionZ) * 180.0 / 3.141592653589793);
        this.rotationPitch = (float)(Math.atan2(this.motionY, f2) * 180.0 / 3.141592653589793);
        while (this.rotationPitch - this.prevRotationPitch < -180.0f) {
            this.prevRotationPitch -= 360.0f;
        }
        while (this.rotationPitch - this.prevRotationPitch >= 180.0f) {
            this.prevRotationPitch += 360.0f;
        }
        while (this.rotationYaw - this.prevRotationYaw < -180.0f) {
            this.prevRotationYaw -= 360.0f;
        }
        while (this.rotationYaw - this.prevRotationYaw >= 180.0f) {
            this.prevRotationYaw += 360.0f;
        }
        this.rotationPitch = this.prevRotationPitch + (this.rotationPitch - this.prevRotationPitch) * 0.2f;
        this.rotationYaw = this.prevRotationYaw + (this.rotationYaw - this.prevRotationYaw) * 0.2f;
        final float f3 = this.getMotionFactor();
        this.motionX += this.accelerationX * 7.0;
        this.motionY += this.accelerationY * 7.0;
        this.motionZ += this.accelerationZ * 7.0;
        this.motionX *= f3;
        this.motionY *= f3;
        this.motionZ *= f3;
        this.setPosition(this.posX, this.posY, this.posZ);
        if (this.shootingEntity != null && this.shootingEntity instanceof EntityEnderColossus) {
            this.setInvisible(true);
        }
        this.noClip = true;
        if (this.shootingEntity != null && this.shootingEntity instanceof EntityTitan) {
            ((EntityTitan)this.shootingEntity).destroyBlocksInAABB(this.boundingBox);
        }
        final ArrayList<?> list = Lists.newArrayList(this.worldObj.loadedEntityList);
        if (!list.isEmpty()) {
            for (Object o : list) {
                final Entity entity = (Entity) o;
                final float x = (float) (this.posX - entity.posX);
                final float z = (float) (this.posZ - entity.posZ);
                final float dis = MathHelper.sqrt_float(x * x + z * z);
                if (entity != this.shootingEntity && this.isEntityAlive() && dis <= this.width + entity.width + 1.0 && this.posY <= entity.posY + entity.height && this.posY > entity.posY) {
                    this.onImpact(new MovingObjectPosition(entity));
                }
            }
        }
    }
}
