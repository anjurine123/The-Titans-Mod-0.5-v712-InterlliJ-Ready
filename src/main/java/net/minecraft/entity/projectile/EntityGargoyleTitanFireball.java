// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.projectile;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.Entity;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.titan.EntityGargoyleTitan;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;

public class EntityGargoyleTitanFireball extends EntityFireball
{
    public EntityGargoyleTitanFireball(final World worldIn) {
        super(worldIn);
        this.setSize(3.0f, 3.0f);
        this.setModelVarient(this.rand.nextInt(6));
        final int i = this.rand.nextInt(100);
        if (i >= 40) {
            this.setBlockType(0);
        }
        else if (i >= 20) {
            this.setBlockType(1);
        }
        else if (i >= 10) {
            this.setBlockType(2);
        }
        else if (i >= 5) {
            this.setBlockType(3);
        }
        else if (i >= 2) {
            this.setBlockType(4);
        }
        else if (i == 1) {
            this.setBlockType(5);
        }
        else {
            this.setBlockType(6);
        }
    }
    
    public EntityGargoyleTitanFireball(final World worldIn, final EntityLivingBase p_i1771_2_, final double p_i1771_3_, final double p_i1771_5_, final double p_i1771_7_) {
        super(worldIn, p_i1771_2_, p_i1771_3_, p_i1771_5_, p_i1771_7_);
        this.setSize(3.0f, 3.0f);
        this.setModelVarient(this.rand.nextInt(6));
        final int i = this.rand.nextInt(100);
        if (i >= 40) {
            this.setBlockType(0);
        }
        else if (i >= 20) {
            this.setBlockType(1);
        }
        else if (i >= 10) {
            this.setBlockType(2);
        }
        else if (i >= 5) {
            this.setBlockType(3);
        }
        else if (i >= 2) {
            this.setBlockType(4);
        }
        else if (i == 1) {
            this.setBlockType(5);
        }
        else {
            this.setBlockType(6);
        }
    }
    
    public EntityGargoyleTitanFireball(final World worldIn, final double p_i1772_2_, final double p_i1772_4_, final double p_i1772_6_, final double p_i1772_8_, final double p_i1772_10_, final double p_i1772_12_) {
        super(worldIn, p_i1772_2_, p_i1772_4_, p_i1772_6_, p_i1772_8_, p_i1772_10_, p_i1772_12_);
        this.setSize(3.0f, 3.0f);
        this.setModelVarient(this.rand.nextInt(6));
        final int i = this.rand.nextInt(100);
        if (i >= 40) {
            this.setBlockType(0);
        }
        else if (i >= 20) {
            this.setBlockType(1);
        }
        else if (i >= 10) {
            this.setBlockType(2);
        }
        else if (i >= 5) {
            this.setBlockType(3);
        }
        else if (i >= 2) {
            this.setBlockType(4);
        }
        else if (i == 1) {
            this.setBlockType(5);
        }
        else {
            this.setBlockType(6);
        }
    }
    
    public boolean isBurning() {
        return false;
    }
    
    protected void onImpact(final MovingObjectPosition movingObject) {
        if (!this.worldObj.isRemote) {
            final float f = 3000.0f;
            if (movingObject.entityHit != null && !(movingObject.entityHit instanceof EntityGargoyleTitan)) {
                if (this.shootingEntity != null && this.shootingEntity instanceof EntityGargoyleTitan) {
                    ((EntityGargoyleTitan)this.shootingEntity).attackChoosenEntity(movingObject.entityHit, (float)((EntityGargoyleTitan)this.shootingEntity).getAttackValue(1.0), 0);
                }
                this.attackEntityFrom(DamageSource.causeFireballDamage(this, (this.shootingEntity != null) ? this.shootingEntity : this), f);
            }
            if (movingObject.entityHit == null) {
                final int i = MathHelper.floor_double(this.posY);
                final int i2 = MathHelper.floor_double(this.posX);
                final int j1 = MathHelper.floor_double(this.posZ);
                for (int l1 = -1; l1 <= 1; ++l1) {
                    for (int i3 = -1; i3 <= 1; ++i3) {
                        for (int k = 0; k <= 2; ++k) {
                            final int j2 = i2 + l1;
                            final int m = i + k;
                            final int l2 = j1 + i3;
                            final Block block = this.worldObj.getBlock(j2, m, l2);
                            if (!block.isOpaqueCube()) {
                                switch (this.getBlockType()) {
                                    case 0: {
                                        this.worldObj.setBlock(j2, m, l2, Blocks.stone, 0, 3);
                                        break;
                                    }
                                    case 1: {
                                        this.worldObj.setBlock(j2, m, l2, Blocks.coal_ore, 0, 3);
                                        break;
                                    }
                                    case 2: {
                                        this.worldObj.setBlock(j2, m, l2, Blocks.iron_ore, 0, 3);
                                        break;
                                    }
                                    case 3: {
                                        this.worldObj.setBlock(j2, m, l2, Blocks.redstone_ore, 0, 3);
                                        break;
                                    }
                                    case 4: {
                                        this.worldObj.setBlock(j2, m, l2, Blocks.gold_ore, 0, 3);
                                        break;
                                    }
                                    case 5: {
                                        this.worldObj.setBlock(j2, m, l2, Blocks.diamond_ore, 0, 3);
                                        break;
                                    }
                                    case 6: {
                                        this.worldObj.setBlock(j2, m, l2, Blocks.emerald_ore, 0, 3);
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
                this.worldObj.newExplosion((this.shootingEntity != null) ? this.shootingEntity : this, this.posX, this.posY + 3.0, this.posZ, 2.0f, true, false);
            }
            this.setDead();
        }
    }
    
    public boolean canBeCollidedWith() {
        return false;
    }
    
    public boolean attackEntityFrom(final DamageSource source, final float amount) {
        return false;
    }
    
    protected void entityInit() {
        this.dataWatcher.addObject(10, (byte)0);
        this.dataWatcher.addObject(11, (byte)0);
    }
    
    public int getBlockType() {
        return this.dataWatcher.getWatchableObjectByte(10);
    }
    
    public void setBlockType(final int p_82201_1_) {
        this.dataWatcher.updateObject(10, (byte)p_82201_1_);
    }
    
    public int getModelVarient() {
        return this.dataWatcher.getWatchableObjectByte(11);
    }
    
    public void setModelVarient(final int p_82201_1_) {
        this.dataWatcher.updateObject(11, (byte)p_82201_1_);
    }
}
