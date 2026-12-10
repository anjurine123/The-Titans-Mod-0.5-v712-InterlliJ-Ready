// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.skeletontitan;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EntitySkeletonTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationSkeletonTitanAttack2 extends AIAnimation
{
    private final EntitySkeletonTitan entity;
    
    public AnimationSkeletonTitanAttack2(final EntitySkeletonTitan test) {
        super(test);
        this.entity = test;
    }
    
    @Override
    public int getAnimID() {
        return 6;
    }
    
    @Override
    public boolean isAutomatic() {
        return true;
    }
    
    @Override
    public int getDuration() {
        return 150;
    }
    
    @Override
    public boolean continueExecuting() {
        return this.entity.getAnimTick() <= this.getDuration() && !this.entity.isStunned && super.continueExecuting();
    }
    
    public void updateTask() {
        if (this.entity.getAnimTick() < 60 && this.entity.getAttackTarget() != null) {
            this.entity.getLookHelper().setLookPositionWithEntity(this.entity.getAttackTarget(), 5.0f, 40.0f);
        }
        if (this.entity.getAnimTick() == 60 || this.entity.getAnimTick() == 104) {
            this.entity.doAreaAttack(this.entity, this.entity.pelvis, 10.0, 2.0f + this.entity.getRNG().nextFloat(), (this.entity.getSkeletonType() == 1) ? 16.0f : 4.0f, 4, 0.0f, 2.0f, 0.5f, false);
            this.entity.playSound("thetitans:titanSlam", 100.0f, 1.0f);
            this.entity.playSound("thetitans:titanPress", 100.0f, 1.0f);
        }
    }
}
