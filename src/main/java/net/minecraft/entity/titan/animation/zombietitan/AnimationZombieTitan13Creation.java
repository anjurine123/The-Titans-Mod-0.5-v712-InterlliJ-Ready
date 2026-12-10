// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.zombietitan;

import net.minecraft.entity.titan.EntityZombieTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationZombieTitan13Creation extends AIAnimation
{
    private final EntityZombieTitan entity;
    
    public AnimationZombieTitan13Creation(final EntityZombieTitan test) {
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
        return 560;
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
            this.entity.playSound("thetitans:titanBirth", 1000.0f, 1.0f);
        }
        if (this.entity.getAnimTick() == 10) {
            this.entity.playSound("thetitans:titanRumble", this.entity.getTitanSizeMultiplier(), 1.0f);
        }
        if (this.entity.getAnimTick() == 160) {
            this.entity.playSound("thetitans:titanZombieCreation", this.entity.getTitanSizeMultiplier(), this.entity.isChild() ? 1.5f : 1.0f);
        }
        if (this.entity.getAnimTick() == 300) {
            this.entity.playSound("thetitans:titanQuake", this.entity.getTitanSizeMultiplier(), 1.0f);
        }
        if (this.entity.getAnimTick() == 420) {
            this.entity.playSound("thetitans:titanSkeletonGetUp", this.entity.getTitanSizeMultiplier(), 1.0f);
        }
    }
}
