// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.projectile;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.world.Explosion;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.boss.EntityDragonPart;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;

public class EntityBlazeMinionFireball extends EntitySmallFireball
{
    public EntityBlazeMinionFireball(final World p_i1770_1_) {
        super(p_i1770_1_);
    }
    
    public EntityBlazeMinionFireball(final World p_i1771_1_, final EntityLivingBase p_i1771_2_, final double p_i1771_3_, final double p_i1771_5_, final double p_i1771_7_) {
        super(p_i1771_1_, p_i1771_2_, p_i1771_3_, p_i1771_5_, p_i1771_7_);
    }
    
    public EntityBlazeMinionFireball(final World p_i1772_1_, final double p_i1772_2_, final double p_i1772_4_, final double p_i1772_6_, final double p_i1772_8_, final double p_i1772_10_, final double p_i1772_12_) {
        super(p_i1772_1_, p_i1772_2_, p_i1772_4_, p_i1772_6_, p_i1772_8_, p_i1772_10_, p_i1772_12_);
    }
    
    protected void onImpact(final MovingObjectPosition p_70227_1_) {
        if (!this.worldObj.isRemote) {
            if (p_70227_1_.entityHit != null) {
                if (this.shootingEntity != null && this.shootingEntity instanceof EntityLiving && ((EntityLiving)this.shootingEntity).canAttackClass(p_70227_1_.entityHit.getClass())) {
                    p_70227_1_.entityHit.hurtResistantTime = 0;
                    this.shootingEntity.attackEntityAsMob(p_70227_1_.entityHit);
                    if (p_70227_1_.entityHit instanceof EntityDragonPart) {
                        p_70227_1_.entityHit.attackEntityFrom(DamageSource.setExplosionSource(null), (float) this.shootingEntity.getEntityAttribute(SharedMonsterAttributes.attackDamage).getAttributeValue());
                    }
                    p_70227_1_.entityHit.setFire((int) this.shootingEntity.getEntityAttribute(SharedMonsterAttributes.attackDamage).getBaseValue());
                    this.setDead();
                }
            }
            else {
                int i = p_70227_1_.blockX;
                int j = p_70227_1_.blockY;
                int k = p_70227_1_.blockZ;
                switch (p_70227_1_.sideHit) {
                    case 0: {
                        --j;
                        break;
                    }
                    case 1: {
                        ++j;
                        break;
                    }
                    case 2: {
                        --k;
                        break;
                    }
                    case 3: {
                        ++k;
                        break;
                    }
                    case 4: {
                        --i;
                        break;
                    }
                    case 5: {
                        ++i;
                        break;
                    }
                }
                if (this.worldObj.isAirBlock(i, j, k)) {
                    this.worldObj.setBlock(i, j, k, Blocks.fire);
                    this.setDead();
                }
            }
        }
    }
}
