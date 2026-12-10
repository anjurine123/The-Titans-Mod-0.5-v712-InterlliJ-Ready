// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.omegafish;

import net.minecraft.entity.titan.EntitySilverfishTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationOmegafishCreation extends AIAnimation
{
    private final EntitySilverfishTitan entity;
    
    public AnimationOmegafishCreation(final EntitySilverfishTitan test) {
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
        return 260;
    }
    
    @Override
    public boolean continueExecuting() {
        return this.entity.getAnimTick() <= 260 && super.continueExecuting();
    }
}
