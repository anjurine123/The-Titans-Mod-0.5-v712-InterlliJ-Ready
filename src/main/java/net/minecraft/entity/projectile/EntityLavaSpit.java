// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.projectile;

import net.minecraft.util.DamageSource;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.material.Material;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.titan.EntityTitan;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;

public class EntityLavaSpit extends EntityFireball
{
    public EntityLavaSpit(final World worldIn) {
        super(worldIn);
        this.setSize(3.0f, 3.0f);
    }
    
    public EntityLavaSpit(final World worldIn, final EntityLivingBase p_i1771_2_, final double p_i1771_3_, final double p_i1771_5_, final double p_i1771_7_) {
        super(worldIn, p_i1771_2_, p_i1771_3_, p_i1771_5_, p_i1771_7_);
        this.setSize(3.0f, 3.0f);
    }
    
    public EntityLavaSpit(final World worldIn, final double p_i1772_2_, final double p_i1772_4_, final double p_i1772_6_, final double p_i1772_8_, final double p_i1772_10_, final double p_i1772_12_) {
        super(worldIn, p_i1772_2_, p_i1772_4_, p_i1772_6_, p_i1772_8_, p_i1772_10_, p_i1772_12_);
        this.setSize(3.0f, 3.0f);
    }
    
    protected void onImpact(final MovingObjectPosition movingObject) {
        if (!this.worldObj.isRemote) {
            final float f = 1000.0f;
            if (movingObject.entityHit != null) {
                if (this.shootingEntity instanceof EntityTitan) {
                    ((EntityTitan)this.shootingEntity).attackChoosenEntity(movingObject.entityHit, f, 3);
                }
                this.playSound("random.explode", 4.0f, (1.0f + (this.worldObj.rand.nextFloat() - this.worldObj.rand.nextFloat()) * 0.2f) * 0.7f);
            }
            else {
                this.playSound("random.explode", 4.0f, (1.0f + (this.worldObj.rand.nextFloat() - this.worldObj.rand.nextFloat()) * 0.2f) * 0.7f);
            }
            final int i1 = MathHelper.floor_double(this.posX);
            int j = MathHelper.floor_double(this.posY);
            final int j2 = MathHelper.floor_double(this.posZ);
            for (int l1 = -2; l1 <= 2; ++l1) {
                for (int i2 = -2; i2 <= 2; ++i2) {
                    for (int k = 0; k < 1; ++k) {
                        final int j3 = i1 + l1;
                        final int m = j2 + i2;
                        for (int y = 0; y <= 256 && this.worldObj.getBlock(j3, j - 1, m).getMaterial() == Material.air; --j, ++y) {}
                        final Block block = this.worldObj.getBlock(j3, j, m);
                        if (block.isAir(this.worldObj, j3, j, m)) {
                            this.worldObj.setBlock(j3, j, m, Blocks.flowing_lava, 3, 3);
                        }
                    }
                }
            }
            this.setDead();
        }
    }
    
    public boolean canBeCollidedWith() {
        return false;
    }
    
    public boolean isBurning() {
        return false;
    }
    
    public boolean attackEntityFrom(final DamageSource source, final float amount) {
        return false;
    }
    
    public boolean isInWater() {
        return false;
    }
    
    protected float getMotionFactor() {
        return 0.975f;
    }
}
