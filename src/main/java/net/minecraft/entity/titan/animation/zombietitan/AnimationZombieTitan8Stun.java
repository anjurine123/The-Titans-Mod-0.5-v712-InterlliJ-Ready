// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.zombietitan;

import net.minecraft.entity.titan.EntityZombieTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationZombieTitan8Stun extends AIAnimation
{
    private final EntityZombieTitan entity;
    
    public AnimationZombieTitan8Stun(final EntityZombieTitan test) {
        super(test);
        this.entity = test;
    }
    
    @Override
    public int getAnimID() {
        return 8;
    }
    
    @Override
    public boolean isAutomatic() {
        return true;
    }
    
    @Override
    public int getDuration() {
        return 180;
    }
    
    @Override
    public boolean continueExecuting() {
        return this.entity.getAnimTick() <= 180 && super.continueExecuting();
    }
}
