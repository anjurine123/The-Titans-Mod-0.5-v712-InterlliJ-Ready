// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.endercolossus;

import net.minecraft.entity.titan.EntityEnderColossus;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationEnderColossusStun extends AIAnimation
{
    private final EntityEnderColossus entity;
    
    public AnimationEnderColossusStun(final EntityEnderColossus test) {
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
        return 400;
    }
    
    @Override
    public boolean continueExecuting() {
        return this.entity.getAnimTick() <= 400 && super.continueExecuting();
    }
}
