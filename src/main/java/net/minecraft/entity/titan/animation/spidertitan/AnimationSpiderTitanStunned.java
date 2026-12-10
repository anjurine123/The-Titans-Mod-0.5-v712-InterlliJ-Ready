// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.spidertitan;

import net.minecraft.entity.titan.EntitySpiderTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationSpiderTitanStunned extends AIAnimation
{
    private final EntitySpiderTitan entity;
    
    public AnimationSpiderTitanStunned(final EntitySpiderTitan test) {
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
        return 660;
    }
    
    @Override
    public boolean continueExecuting() {
        return (this.entity.isStunned || this.entity.getAnimTick() <= 660) && super.continueExecuting();
    }
    
    public void updateTask() {
        if (this.entity.getAnimTick() == 660) {
            this.entity.setAnimID(0);
            this.entity.setAnimTick(0);
        }
        if (this.entity.getAnimTick() == 420) {
            this.entity.isStunned = false;
        }
        else {
            this.entity.setAttackTarget(null);
        }
    }
}
