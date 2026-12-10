// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.omegafish;

import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EntitySilverfishTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationOmegafishAttack1 extends AIAnimation
{
    private final EntitySilverfishTitan entity;
    
    public AnimationOmegafishAttack1(final EntitySilverfishTitan test) {
        super(test);
        this.entity = test;
    }
    
    @Override
    public int getAnimID() {
        return 4;
    }
    
    @Override
    public boolean isAutomatic() {
        return true;
    }
    
    @Override
    public int getDuration() {
        return 30;
    }
    
    @Override
    public boolean continueExecuting() {
        return this.entity.getAnimTick() <= this.getDuration() && !this.entity.isStunned && super.continueExecuting();
    }
    
    public void updateTask() {
        if (this.entity.getAnimTick() < 12 && this.entity.getAttackTarget() != null) {
            this.entity.getLookHelper().setLookPositionWithEntity(this.entity.getAttackTarget(), 5.0f, 40.0f);
        }
        if (this.entity.getAnimTick() == 12 && this.entity.getAttackTarget() != null) {
            this.entity.playSound("thetitans:titanSwing", 10.0f, 1.75f);
            this.entity.doAreaAttack(this.entity.getAttackTarget(), this.entity.head, 0.0, 1.0f + this.entity.getRNG().nextFloat(), 1.0f, 1, 0.0f, 0.5f, 0.5f, false);
        }
    }
}
