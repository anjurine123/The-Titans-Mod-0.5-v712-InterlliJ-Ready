// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.projectile;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.world.Explosion;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.boss.EntityDragonPart;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.entity.EntityLivingBase;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.world.World;

public class EntityGhastMinionFireball extends EntityLargeFireball
{
    public EntityGhastMinionFireball(final World worldIn) {
        super(worldIn);
    }
    
    @SideOnly(Side.CLIENT)
    public EntityGhastMinionFireball(final World worldIn, final double p_i1768_2_, final double p_i1768_4_, final double p_i1768_6_, final double p_i1768_8_, final double p_i1768_10_, final double p_i1768_12_) {
        super(worldIn, p_i1768_2_, p_i1768_4_, p_i1768_6_, p_i1768_8_, p_i1768_10_, p_i1768_12_);
    }
    
    public EntityGhastMinionFireball(final World worldIn, final EntityLivingBase p_i1769_2_, final double p_i1769_3_, final double p_i1769_5_, final double p_i1769_7_) {
        super(worldIn, p_i1769_2_, p_i1769_3_, p_i1769_5_, p_i1769_7_);
    }
    
    public boolean canBeCollidedWith() {
        return false;
    }
    
    protected void onImpact(final MovingObjectPosition movingObject) {
        if (!this.worldObj.isRemote) {
            final boolean flag = this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing");
            if (movingObject.entityHit != null) {
                if (this.shootingEntity != null && this.shootingEntity instanceof EntityLiving && ((EntityLiving)this.shootingEntity).canAttackClass(movingObject.entityHit.getClass())) {
                    movingObject.entityHit.hurtResistantTime = 0;
                    this.shootingEntity.attackEntityAsMob(movingObject.entityHit);
                    if (movingObject.entityHit instanceof EntityDragonPart) {
                        movingObject.entityHit.attackEntityFrom(DamageSource.setExplosionSource(null), (float) this.shootingEntity.getEntityAttribute(SharedMonsterAttributes.attackDamage).getAttributeValue());
                    }
                    movingObject.entityHit.setFire(10);
                    this.worldObj.newExplosion(this.shootingEntity, this.posX, this.posY, this.posZ, (float)this.field_92057_e, flag, flag);
                    this.setDead();
                }
            }
            else {
                int i = movingObject.blockX;
                int j = movingObject.blockY;
                int k = movingObject.blockZ;
                switch (movingObject.sideHit) {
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
                    this.worldObj.newExplosion((this.shootingEntity != null) ? this.shootingEntity : this, i, j, k, (float)this.field_92057_e, flag, flag);
                    this.setDead();
                }
            }
        }
    }
}
