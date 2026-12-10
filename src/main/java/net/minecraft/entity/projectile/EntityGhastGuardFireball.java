// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.projectile;

import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.EntityLiving;
import net.minecraft.world.Explosion;
import net.minecraft.entity.boss.EntityDragonPart;
import net.minecraft.entity.Entity;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.titan.minion.EntityGhastMinion;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.entity.EntityLivingBase;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.world.World;

public class EntityGhastGuardFireball extends EntityLargeFireball
{
    public EntityGhastGuardFireball(final World worldIn) {
        super(worldIn);
    }
    
    @SideOnly(Side.CLIENT)
    public EntityGhastGuardFireball(final World worldIn, final double p_i1768_2_, final double p_i1768_4_, final double p_i1768_6_, final double p_i1768_8_, final double p_i1768_10_, final double p_i1768_12_) {
        super(worldIn, p_i1768_2_, p_i1768_4_, p_i1768_6_, p_i1768_8_, p_i1768_10_, p_i1768_12_);
    }
    
    public EntityGhastGuardFireball(final World worldIn, final EntityLivingBase p_i1769_2_, final double p_i1769_3_, final double p_i1769_5_, final double p_i1769_7_) {
        super(worldIn, p_i1769_2_, p_i1769_3_, p_i1769_5_, p_i1769_7_);
    }
    
    protected void onImpact(final MovingObjectPosition movingObject) {
        if (!this.worldObj.isRemote) {
            if (movingObject.entityHit != null) {
                if (this.shootingEntity instanceof EntityGhastMinion) {
                    this.shootingEntity.attackEntityAsMob(movingObject.entityHit);
                }
                else {
                    movingObject.entityHit.attackEntityFrom(DamageSource.causeFireballDamage(this, this.shootingEntity), 17.0f);
                }
                if (movingObject.entityHit instanceof EntityDragonPart) {
                    movingObject.entityHit.attackEntityFrom(DamageSource.setExplosionSource(null), (float) this.shootingEntity.getEntityAttribute(SharedMonsterAttributes.attackDamage).getAttributeValue());
                }
            }
            final boolean flag = this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing");
            this.worldObj.newExplosion(null, this.posX, this.posY, this.posZ, (float)this.field_92057_e, flag, flag);
            this.setDead();
        }
    }
}
