// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.endercolossus;

import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EntityEnderColossus;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationEnderColossusChainLightning extends AIAnimation
{
    private final EntityEnderColossus entity;
    
    public AnimationEnderColossusChainLightning(final EntityEnderColossus test) {
        super(test);
        this.entity = test;
    }
    
    @Override
    public int getAnimID() {
        return 3;
    }
    
    @Override
    public boolean isAutomatic() {
        return true;
    }
    
    @Override
    public int getDuration() {
        return 110;
    }
    
    @Override
    public boolean continueExecuting() {
        return !this.entity.isStunned && super.continueExecuting();
    }
    
    public void updateTask() {
        if (this.entity.getAnimTick() == 110) {
            this.entity.setAnimTick(0);
            this.entity.setAnimID(0);
            this.entity.setAttackTarget(null);
        }
        if (this.entity.getAnimTick() < 40 && this.entity.getAttackTarget() != null) {
            this.entity.getLookHelper().setLookPositionWithEntity(this.entity.getAttackTarget(), 5.0f, 40.0f);
        }
    }
}
