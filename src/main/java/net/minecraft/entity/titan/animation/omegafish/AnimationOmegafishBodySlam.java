// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.omegafish;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EntitySilverfishTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationOmegafishBodySlam extends AIAnimation
{
    private final EntitySilverfishTitan entity;
    
    public AnimationOmegafishBodySlam(final EntitySilverfishTitan test) {
        super(test);
        this.entity = test;
    }
    
    @Override
    public int getAnimID() {
        return 9;
    }
    
    @Override
    public boolean isAutomatic() {
        return true;
    }
    
    @Override
    public int getDuration() {
        return 410;
    }
    
    @Override
    public boolean continueExecuting() {
        return this.entity.getAnimTick() <= this.getDuration() && !this.entity.isStunned && super.continueExecuting();
    }
    
    public void updateTask() {
        if (this.entity.getAnimTick() < 80 && this.entity.getAttackTarget() != null) {
            this.entity.getLookHelper().setLookPositionWithEntity(this.entity.getAttackTarget(), 5.0f, 40.0f);
        }
        if (this.entity.getAnimTick() == 80) {
            this.entity.motionY = 9.0;
            if (this.entity.getAttackTarget() != null) {
                final double d01 = this.entity.getAttackTarget().posX - this.entity.posX;
                final double d2 = this.entity.getAttackTarget().posZ - this.entity.posZ;
                final float f21 = MathHelper.sqrt_double(d01 * d01 + d2 * d2);
                final double hor = f21 / 16.0f;
                this.entity.motionX = d01 / f21 * hor * hor + this.entity.motionX * hor;
                this.entity.motionZ = d2 / f21 * hor * hor + this.entity.motionZ * hor;
            }
        }
        if (this.entity.getAnimTick() == 240) {
            this.entity.playSound("thetitans:titanSlam", 20.0f, 1.0f);
            this.entity.playSound("thetitans:groundSmash", 20.0f, 1.5f);
            this.entity.playSound("thetitans:titanland", 10000.0f, 1.0f);
            this.entity.doAreaAttack(this.entity, this.entity.body, 30.0, 6.0f + this.entity.getRNG().nextFloat(), 20.0f, this.entity.getKnockbackAmount(), 0.0f, 6.0f, 2.0f, false);
        }
        if (this.entity.getAnimTick() == 380) {
            this.entity.playSound("thetitans:titanPress", this.entity.getTitanSizeMultiplier(), 1.0f);
            this.entity.shakeNearbyPlayerCameras(4.0);
        }
    }
}
