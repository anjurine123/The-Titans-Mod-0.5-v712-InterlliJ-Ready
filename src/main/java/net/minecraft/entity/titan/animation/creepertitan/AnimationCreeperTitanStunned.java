// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.creepertitan;

import net.minecraft.entity.titan.EntityCreeperTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationCreeperTitanStunned extends AIAnimation
{
    private final EntityCreeperTitan entity;
    
    public AnimationCreeperTitanStunned(final EntityCreeperTitan test) {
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
        return 520;
    }
    
    @Override
    public boolean continueExecuting() {
        return super.continueExecuting();
    }
    
    public void updateTask() {
        if (this.entity.getAnimTick() == 520) {
            this.entity.setAnimID(0);
            this.entity.setAnimTick(0);
        }
        if (this.entity.getAnimTick() == 460) {
            this.entity.isStunned = false;
        }
        else {
            this.entity.setAttackTarget(null);
        }
    }
}
