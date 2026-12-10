// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.zombietitan;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.Vec3;
import net.minecraft.entity.misc.EntityGammaLightning;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EntityZombieTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationZombieTitan5LightningAttack extends AIAnimation
{
    private final EntityZombieTitan entity;
    
    public AnimationZombieTitan5LightningAttack(final EntityZombieTitan test) {
        super(test);
        this.entity = test;
    }
    
    @Override
    public int getAnimID() {
        return 5;
    }
    
    @Override
    public boolean isAutomatic() {
        return true;
    }
    
    @Override
    public int getDuration() {
        return 110;
    }
    
    @Override
    public boolean continueExecuting() {
        return !this.entity.isStunned && super.continueExecuting();
    }
    
    public void updateTask() {
        if (this.entity.getAttackTarget() != null) {
            this.entity.getLookHelper().setLookPositionWithEntity(this.entity.getAttackTarget(), 5.0f, 0.0f);
        }
        if (this.entity.getAnimTick() == 34) {
            this.entity.playSound("thetitans:lightningCharge", 100.0f, 1.0f);
        }
        if (this.entity.getAnimTick() <= 46 && this.entity.getAnimTick() >= 26) {
            final float ex = 1.1875f * this.entity.width;
            final float fl = this.entity.renderYawOffset * 3.1415927f / 180.0f;
            final float fl2 = MathHelper.sin(fl);
            final float fl3 = MathHelper.cos(fl);
            final EntityGammaLightning lightning1 = new EntityGammaLightning(this.entity.worldObj, this.entity.posX - fl3 * ex, this.entity.posY + 0.8125 * this.entity.height, this.entity.posZ - fl2 * ex, 0.0f, 0.56f, 0.0f);
            lightning1.setRed(0.0f);
            lightning1.setGreen(0.56f);
            lightning1.setBlue(0.0f);
            lightning1.setPosition(this.entity.posX - fl3 * ex, this.entity.posY + 0.8125 * this.entity.height, this.entity.posZ - fl2 * ex);
            final EntityGammaLightning lightning2 = new EntityGammaLightning(this.entity.worldObj, this.entity.posX + fl3 * ex, this.entity.posY + 0.8125 * this.entity.height, this.entity.posZ + fl2 * ex, 0.0f, 0.56f, 0.0f);
            lightning2.setRed(0.0f);
            lightning2.setGreen(0.56f);
            lightning2.setBlue(0.0f);
            lightning2.setPosition(this.entity.posX + fl3 * ex, this.entity.posY + 0.8125 * this.entity.height, this.entity.posZ + fl2 * ex);
            this.entity.worldObj.addWeatherEffect(lightning1);
            this.entity.worldObj.addWeatherEffect(lightning2);
            if (this.entity.getAttackTarget() == null) {
                this.entity.heal(50.0f);
            }
        }
        if (this.entity.getAnimTick() == 64) {
            this.entity.playSound("thetitans:lightningThrow", 100.0f, 1.0f);
            final double d8 = 1.25f * this.entity.width;
            final Vec3 vec3 = this.entity.getLook(1.0f);
            final double dx = vec3.xCoord * d8;
            final double dz = vec3.zCoord * d8;
            this.entity.worldObj.newExplosion(this.entity, this.entity.posX + dx, this.entity.posY + 0.8125 * this.entity.height, this.entity.posZ + dz, 1.0f, false, false);
            for (int i = 0; i <= 4; ++i) {
                final EntityGammaLightning lightning3 = new EntityGammaLightning(this.entity.worldObj, this.entity.posX + dx, this.entity.posY + (this.entity.isChild() ? 18.0 : 36.0), this.entity.posZ + dz, 0.0f, 0.56f, 0.0f);
                lightning3.setRed(0.0f);
                lightning3.setGreen(0.56f);
                lightning3.setBlue(0.0f);
                lightning3.setPosition(this.entity.posX + dx, this.entity.posY + 0.5625f * this.entity.height, this.entity.posZ + dz);
                this.entity.worldObj.addWeatherEffect(lightning3);
            }
            if (this.entity.getAttackTarget() != null) {
                final EntityGammaLightning lightning4 = new EntityGammaLightning(this.entity.worldObj, this.entity.getAttackTarget().posX, this.entity.getAttackTarget().posY, this.entity.getAttackTarget().posZ, 0.0f, 0.56f, 0.0f);
                lightning4.setRed(0.0f);
                lightning4.setGreen(0.56f);
                lightning4.setBlue(0.0f);
                lightning4.setPosition(this.entity.getAttackTarget().posX, this.entity.getAttackTarget().posY, this.entity.getAttackTarget().posZ);
                this.entity.worldObj.addWeatherEffect(lightning4);
                final float da = (float)this.entity.getAttackValue(3.0);
                final int j = this.entity.getKnockbackAmount();
                this.entity.attackChoosenEntity(this.entity.getAttackTarget(), da, j);
                final EntityLivingBase attackTarget = this.entity.getAttackTarget();
                attackTarget.motionY += 1.0f + this.entity.getRNG().nextFloat();
            }
        }
    }
}
