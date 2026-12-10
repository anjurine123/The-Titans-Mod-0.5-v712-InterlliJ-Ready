// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.skeletontitan;

import net.minecraft.entity.titan.EntitySkeletonTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationSkeletonTitanCreation extends AIAnimation
{
    private final EntitySkeletonTitan entity;
    
    public AnimationSkeletonTitanCreation(final EntitySkeletonTitan test) {
        super(test);
        this.entity = test;
    }
    
    @Override
    public int getAnimID() {
        return 13;
    }
    
    @Override
    public boolean isAutomatic() {
        return true;
    }
    
    @Override
    public int getDuration() {
        return 540;
    }
    
    @Override
    public void startExecuting() {
        super.startExecuting();
    }
    
    public void updateTask() {
        this.entity.motionX = 0.0;
        this.entity.motionZ = 0.0;
        if (this.entity.motionY > 0.0) {
            this.entity.motionY = 0.0;
        }
        if (this.entity.getAnimTick() == 1) {
            this.entity.playSound("thetitans:titanBirth", 1000.0f, (this.entity.getSkeletonType() == 1) ? 0.875f : 1.0f);
        }
        if (this.entity.getAnimTick() == 10) {
            this.entity.playSound("thetitans:titanSkeletonAwaken", this.entity.getTitanSizeMultiplier(), 1.0f);
        }
        if (this.entity.getAnimTick() == 40) {
            this.entity.playSound("thetitans:titanRumble", this.entity.getTitanSizeMultiplier(), 1.0f);
        }
        if (this.entity.getAnimTick() == 60) {
            this.entity.playSound("thetitans:titanSkeletonBeginMove", this.entity.getTitanSizeMultiplier(), 1.0f);
        }
        if (this.entity.getAnimTick() == 180) {
            this.entity.playSound("thetitans:titanQuake", this.entity.getTitanSizeMultiplier(), 1.0f);
        }
        if (this.entity.getAnimTick() == 200) {
            this.entity.playSound("thetitans:titanRumble", this.entity.getTitanSizeMultiplier(), 1.0f);
        }
        if (this.entity.getAnimTick() == 360) {
            this.entity.playSound("thetitans:titanSkeletonGetUp", this.entity.getTitanSizeMultiplier(), 1.0f);
        }
    }
}
