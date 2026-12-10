// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.orespawnaddon;

import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.entity.Entity;
import net.minecraft.util.DamageSource;
import danger.orespawn.Kraken;
import danger.orespawn.EmperorScorpion;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import danger.orespawn.ThunderBolt;

public class EntityThunderboltShot extends ThunderBolt
{
    public EntityThunderboltShot(final World par1World) {
        super(par1World);
    }
    
    public EntityThunderboltShot(final World par1World, final EntityLivingBase par3EntityPlayer) {
        super(par1World, par3EntityPlayer);
    }
    
    public EntityThunderboltShot(final World par1World, final EntityLivingBase par2EntityLiving, final int par3) {
        super(par1World, par2EntityLiving);
    }
    
    public EntityThunderboltShot(final World par1World, final double par2, final double par4, final double par6) {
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
        if (!this.worldObj.isRemote && par1MovingObjectPosition.entityHit != null && this.getThrower() != null && par1MovingObjectPosition.entityHit != this.getThrower()) {
            par1MovingObjectPosition.entityHit.attackEntityFrom(DamageSource.causeThrownDamage(this, this.getThrower()), 50.0f);
            par1MovingObjectPosition.entityHit.attackEntityFrom(DamageSource.causeMobDamage(this.getThrower()), 50.0f);
            par1MovingObjectPosition.entityHit.setFire(15);
            final Entity entityHit = par1MovingObjectPosition.entityHit;
            ++entityHit.motionY;
        }
        this.playSound("random.explode", 0.5f, 1.0f + (this.rand.nextFloat() - this.rand.nextFloat()) * 0.5f);
        if (!this.worldObj.isRemote) {
            this.worldObj.createExplosion((this.getThrower() != null) ? this.getThrower() : this, this.posX, this.posY, this.posZ, 3.0f, this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing"));
        }
        this.worldObj.addWeatherEffect(new EntityLightningBolt(this.worldObj, this.posX, this.posY + 1.0, this.posZ));
        this.setDead();
    }
    
    public void onUpdate() {
        super.onUpdate();
        for (int mx = 4, i = 0; i < mx; ++i) {
            this.worldObj.spawnParticle("fireworksSpark", this.posX, this.posY, this.posZ, this.worldObj.rand.nextGaussian() / 10.0, this.worldObj.rand.nextGaussian() / 10.0, this.worldObj.rand.nextGaussian() / 10.0);
        }
    }
}
