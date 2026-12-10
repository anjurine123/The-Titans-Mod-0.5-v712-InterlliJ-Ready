// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.omegafish;

import net.minecraft.entity.titan.EntitySilverfishTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationOmegafishStunned extends AIAnimation
{
    private final EntitySilverfishTitan entity;
    
    public AnimationOmegafishStunned(final EntitySilverfishTitan test) {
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
        return 500;
    }
    
    @Override
    public boolean continueExecuting() {
        return (this.entity.isStunned || this.entity.getAnimTick() <= 500) && super.continueExecuting();
    }
    
    public void updateTask() {
        if (this.entity.getAnimTick() == 500) {
            this.entity.setAnimID(0);
            this.entity.setAnimTick(0);
        }
        if (this.entity.getAnimTick() == 380) {
            this.entity.isStunned = false;
        }
        else {
            this.entity.setAttackTarget(null);
        }
    }
}
