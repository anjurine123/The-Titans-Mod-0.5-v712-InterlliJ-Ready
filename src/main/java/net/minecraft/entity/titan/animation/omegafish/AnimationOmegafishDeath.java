// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.omegafish;

import net.minecraft.entity.titan.EntitySilverfishTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationOmegafishDeath extends AIAnimation
{
    private final EntitySilverfishTitan entity;
    
    public AnimationOmegafishDeath(final EntitySilverfishTitan test) {
        super(test);
        this.entity = test;
    }
    
    @Override
    public int getAnimID() {
        return 10;
    }
    
    @Override
    public boolean isAutomatic() {
        return true;
    }
    
    @Override
    public int getDuration() {
        return 2000;
    }
    
    @Override
    public boolean shouldExecute() {
        return this.entity.deathTicks > 0 && !this.entity.isEntityAlive() && super.shouldExecute();
    }
    
    @Override
    public boolean continueExecuting() {
        return this.entity.deathTicks > 0 && !this.entity.isEntityAlive() && super.continueExecuting();
    }
}
