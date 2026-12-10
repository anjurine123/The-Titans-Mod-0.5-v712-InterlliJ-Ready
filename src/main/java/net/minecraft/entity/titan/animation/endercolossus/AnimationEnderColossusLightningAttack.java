// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.endercolossus;

import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EntityEnderColossus;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationEnderColossusLightningAttack extends AIAnimation
{
    private final EntityEnderColossus entity;
    
    public AnimationEnderColossusLightningAttack(final EntityEnderColossus test) {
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
        return 80;
    }
    
    @Override
    public boolean continueExecuting() {
        return this.entity.getAnimTick() <= this.getDuration() && !this.entity.isStunned && super.continueExecuting();
    }
    
    public void updateTask() {
        if (this.entity.getAnimTick() < 40 && this.entity.getAttackTarget() != null) {
            this.entity.getLookHelper().setLookPositionWithEntity(this.entity.getAttackTarget(), 5.0f, 40.0f);
        }
    }
}
