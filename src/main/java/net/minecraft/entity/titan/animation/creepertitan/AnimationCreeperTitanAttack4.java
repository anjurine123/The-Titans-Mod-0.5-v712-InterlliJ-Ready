// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.creepertitan;

import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EntityCreeperTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationCreeperTitanAttack4 extends AIAnimation
{
    private final EntityCreeperTitan entity;
    
    public AnimationCreeperTitanAttack4(final EntityCreeperTitan test) {
        super(test);
        this.entity = test;
    }
    
    @Override
    public int getAnimID() {
        return 5;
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
        if (this.entity.getAnimTick() < 30 && this.entity.getAttackTarget() != null) {
            this.entity.getLookHelper().setLookPositionWithEntity(this.entity.getAttackTarget(), 5.0f, 40.0f);
        }
        if (this.entity.getAnimTick() == 30 && this.entity.getAttackTarget() != null && this.entity.getDistanceToEntity(this.entity.getAttackTarget()) <= this.entity.getAreaMP(1.0f)) {
            this.entity.doAreaAttack(this.entity.getAttackTarget(), null, 0.0, 2.0f + this.entity.getRNG().nextFloat(), 1.0f, this.entity.getKnockbackAmount(), 0.125f, 0.125f, 0.0f, false);
        }
    }
}
