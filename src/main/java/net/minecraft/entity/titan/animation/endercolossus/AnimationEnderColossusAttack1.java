// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.endercolossus;

import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EntityEnderColossus;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationEnderColossusAttack1 extends AIAnimation
{
    private final EntityEnderColossus entity;
    
    public AnimationEnderColossusAttack1(final EntityEnderColossus test) {
        super(test);
        this.entity = test;
    }
    
    @Override
    public int getAnimID() {
        return 9;
    }
    
    @Override
    public boolean isAutomatic() {
        return true;
    }
    
    @Override
    public int getDuration() {
        return 60;
    }
    
    @Override
    public boolean continueExecuting() {
        return !this.entity.isStunned && super.continueExecuting();
    }
    
    public void updateTask() {
        if (this.entity.getAnimTick() > 60) {
            this.entity.setAttackTarget(null);
        }
        if (this.entity.getAnimTick() < 30 && this.entity.getAttackTarget() != null) {
            this.entity.faceEntity(this.entity.getAttackTarget(), 180.0f, 180.0f);
        }
        if (this.entity.getAnimTick() == 26) {
            this.entity.playSound("thetitans:titanSwing", 10.0f, 1.0f);
        }
        if (this.entity.getAnimTick() == 28 && this.entity.getAttackTarget() != null) {
            this.entity.playSound("thetitans:titanSwing", 10.0f, 1.0f);
            this.entity.doAreaAttack(this.entity.getAttackTarget(), this.entity.body, 0.0, 2.0f + this.entity.getRNG().nextFloat(), 10.0f, 1, 0.0f, 0.25f, 0.25f, false);
        }
    }
}
