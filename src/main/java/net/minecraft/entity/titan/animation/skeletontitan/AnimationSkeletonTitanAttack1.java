// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.skeletontitan;

import net.minecraft.util.MathHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EntitySkeletonTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationSkeletonTitanAttack1 extends AIAnimation
{
    private final EntitySkeletonTitan entity;
    
    public AnimationSkeletonTitanAttack1(final EntitySkeletonTitan test) {
        super(test);
        this.entity = test;
    }
    
    @Override
    public int getAnimID() {
        return 3;
    }
    
    @Override
    public boolean isAutomatic() {
        return true;
    }
    
    @Override
    public int getDuration() {
        return 100;
    }
    
    @Override
    public boolean continueExecuting() {
        return this.entity.getAnimTick() <= this.getDuration() && !this.entity.isStunned && super.continueExecuting();
    }
    
    public void updateTask() {
        if (this.entity.getAnimTick() < 20 && this.entity.getAttackTarget() != null) {
            this.entity.getLookHelper().setLookPositionWithEntity(this.entity.getAttackTarget(), 5.0f, 40.0f);
        }
        if (this.entity.getAnimTick() == 58) {
            this.entity.doAreaAttack(this.entity, this.entity.pelvis, 10.0, 1.0f + this.entity.getRNG().nextFloat(), (this.entity.getSkeletonType() == 1) ? 8.0f : 2.0f, 4, 0.5f, 1.0f, 0.5f, false);
            final float d0 = 0.5f * this.entity.getTitanSizeMultiplier();
            final float f3 = this.entity.renderYawOffset * 3.1415927f / 180.0f;
            final float f4 = MathHelper.sin(f3);
            final float f5 = MathHelper.cos(f3);
            this.entity.worldObj.newExplosion(this.entity, this.entity.posX - f4 * d0, this.entity.posY, this.entity.posZ + f5 * d0, 5.0f, false, false);
            if (this.entity.getSkeletonType() == 1) {
                this.entity.playSound("thetitans:titanStrike", 20.0f, 0.9f);
            }
            else {
                this.entity.playSound("thetitans:titanStrike", 20.0f, 1.0f);
            }
        }
    }
}
