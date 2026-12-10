// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.projectile;

import java.util.List;
import net.minecraft.theTitans.common.api.DamageSourceExtra;
import net.minecraft.entity.titan.minion.EntityEnderColossusCrystal;
import net.minecraft.entity.titan.minion.EntityDragonMinion;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.titan.minion.EntityEndermanMinion;
import net.minecraft.entity.titan.EntityEnderColossus;
import net.minecraft.entity.misc.EntityGammaLightning;
import net.minecraft.entity.Entity;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;

public class EntityLightningBall extends EntityFireball
{
    public EntityLightningBall(final World worldIn) {
        super(worldIn);
        this.setSize(4.0f, 4.0f);
    }
    
    public EntityLightningBall(final World worldIn, final EntityLivingBase p_i1771_2_, final double p_i1771_3_, final double p_i1771_5_, final double p_i1771_7_) {
        super(worldIn, p_i1771_2_, p_i1771_3_, p_i1771_5_, p_i1771_7_);
        this.setSize(4.0f, 4.0f);
    }
    
    public EntityLightningBall(final World worldIn, final double p_i1772_2_, final double p_i1772_4_, final double p_i1772_6_, final double p_i1772_8_, final double p_i1772_10_, final double p_i1772_12_) {
        super(worldIn, p_i1772_2_, p_i1772_4_, p_i1772_6_, p_i1772_8_, p_i1772_10_, p_i1772_12_);
        this.setSize(4.0f, 4.0f);
    }
    
    protected void onImpact(final MovingObjectPosition movingObject) {
        if (!this.worldObj.isRemote) {
            final float f = 2000.0f;
            if (movingObject.entityHit != null) {
                movingObject.entityHit.attackEntityFrom(DamageSource.causeFireballDamage(this, this.shootingEntity), f);
                final boolean flag = this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing");
                this.worldObj.newExplosion(null, this.posX, this.posY, this.posZ, 7.0f, true, flag);
            }
            else {
                this.playSound("random.explode", 4.0f, (1.0f + (this.worldObj.rand.nextFloat() - this.worldObj.rand.nextFloat()) * 0.2f) * 0.7f);
            }
            this.setDead();
        }
    }
    
    public void onUpdate() {
        super.onUpdate();
        this.setFire(4);
        if (this.ticksExisted % 600 == 0) {
            final boolean flag = this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing");
            this.worldObj.newExplosion(null, this.posX, this.posY, this.posZ, 7.0f, true, flag);
            this.setDead();
        }
        if (this.rand.nextInt(30) == 0) {
            this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, this.posX, this.posY, this.posZ, 1.0f, 0.0f, 1.0f));
        }
        final List<?> list11 = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(8.0, 8.0, 8.0));
        if (list11 != null && !list11.isEmpty() && this.shootingEntity != null) {
            for (Object o : list11) {
                final Entity entity = (Entity) o;
                if (entity != null && entity.isEntityAlive() && entity instanceof EntityLivingBase && this.shootingEntity instanceof EntityEnderColossus && !(entity instanceof EntityEndermanMinion) && !(entity instanceof EntityEnderColossus) && !(entity instanceof EntityDragon) && !(entity instanceof EntityDragonMinion) && !(entity instanceof EntityEnderColossusCrystal)) {
                    entity.setFire(15);
                    entity.attackEntityFrom(DamageSourceExtra.lightningBolt, 100.0f);
                    this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, this.posX, this.posY, this.posZ, 1.0f, 0.0f, 1.0f));
                    this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, entity.posX, entity.posY, entity.posZ, 1.0f, 0.0f, 1.0f));
                    ((EntityEnderColossus) this.shootingEntity).attackChoosenEntity(entity, 5.0f, 1);
                }
            }
        }
    }
    
    public boolean canBeCollidedWith() {
        return false;
    }
    
    public boolean isBurning() {
        return false;
    }
    
    protected float getMotionFactor() {
        return 0.75f;
    }
    
    public boolean attackEntityFrom(final DamageSource source, final float amount) {
        return false;
    }
}
