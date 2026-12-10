// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.orespawnaddon;

import java.util.List;
import net.minecraft.entity.deity.EntityDeity;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.entity.Entity;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.SharedMonsterAttributes;
import danger.orespawn.Kraken;
import danger.orespawn.EmperorScorpion;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import danger.orespawn.IceBall;

public class EntityIceBall extends IceBall
{
    public EntityIceBall(final World par1World) {
        super(par1World);
    }
    
    public EntityIceBall(final World par1World, final EntityLivingBase par3EntityPlayer) {
        super(par1World, par3EntityPlayer);
    }
    
    public EntityIceBall(final World par1World, final EntityLivingBase par2EntityLiving, final int par3) {
        super(par1World, par2EntityLiving);
    }
    
    public EntityIceBall(final World par1World, final double par2, final double par4, final double par6) {
        super(par1World, par2, par4, par6);
    }
    
    protected void onImpact(final MovingObjectPosition par1MovingObjectPosition) {
        if (par1MovingObjectPosition.entityHit != null && this.getThrower() != null && par1MovingObjectPosition.entityHit == this.getThrower()) {
            return;
        }
        if (par1MovingObjectPosition.entityHit != null && this.getThrower() != null && this.getThrower() instanceof EntityOverlordScorpion && par1MovingObjectPosition.entityHit instanceof EmperorScorpion) {
            return;
        }
        if (par1MovingObjectPosition.entityHit != null && this.getThrower() != null && this.getThrower() instanceof EntityMethuselahKraken && par1MovingObjectPosition.entityHit instanceof Kraken) {
            return;
        }
        if (par1MovingObjectPosition.entityHit != null && this.getThrower() != null) {
            float damage = 50.0f;
            if (this.getThrower().getEntityAttribute(SharedMonsterAttributes.attackDamage) != null) {
                damage = (float)this.getThrower().getEntityAttribute(SharedMonsterAttributes.attackDamage).getBaseValue();
            }
            if (par1MovingObjectPosition.entityHit.attackEntityFrom(DamageSource.causeThrownDamage(this, this.getThrower()), damage)) {
                final Entity entityHit = par1MovingObjectPosition.entityHit;
                ++entityHit.motionY;
            }
        }
        if (!this.worldObj.isRemote) {
            this.playSound("random.explode", 0.5f, 1.0f + (this.rand.nextFloat() - this.rand.nextFloat()) * 0.5f);
            this.worldObj.createExplosion((this.getThrower() != null) ? this.getThrower() : this, this.posX, this.posY, this.posZ, 2.0f, this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing"));
            if (par1MovingObjectPosition.entityHit != null && this.getThrower() != null && this.getThrower() instanceof EntityMethuselahKraken) {
                this.worldObj.addWeatherEffect(new EntityLightningBolt(this.worldObj, this.posX, this.posY + 1.0, this.posZ));
            }
            this.playSound("thetitans:funnyExplosion", 5.0f, 1.0f);
            this.setDead();
        }
    }
    
    public void onUpdate() {
        super.onUpdate();
        for (int mx = 4, i = 0; i < mx; ++i) {
            this.worldObj.spawnParticle("fireworksSpark", this.posX, this.posY, this.posZ, this.worldObj.rand.nextGaussian() / 10.0, this.worldObj.rand.nextGaussian() / 10.0, this.worldObj.rand.nextGaussian() / 10.0);
        }
        final List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(5.0, 5.0, 5.0));
        if (this.getThrower() != null && !list.isEmpty()) {
            for (Object o : list) {
                final Entity entity = (Entity) o;
                if (entity.isEntityAlive() && entity instanceof EntityLivingBase && entity.getClass() != this.getThrower().getClass() && !(entity instanceof EntityDeity)) {
                    this.onImpact(new MovingObjectPosition(entity));
                }
            }
        }
        if (this.posY <= -20.0 || (this.getThrower() != null && this.getDistanceToEntity(this.getThrower()) >= 100.0)) {
            if (this.getThrower() != null && this.getThrower() instanceof EntityMethuselahKraken) {
                this.worldObj.addWeatherEffect(new EntityLightningBolt(this.worldObj, this.posX, this.posY + 1.0, this.posZ));
            }
            this.playSound("thetitans:funnyExplosion", 5.0f, 1.0f);
            this.setDead();
        }
    }
}
