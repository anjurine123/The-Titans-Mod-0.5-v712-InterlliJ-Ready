// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.spidertitan;

import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EntitySpiderTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationSpiderTitanAttack2 extends AIAnimation
{
    private final EntitySpiderTitan entity;
    
    public AnimationSpiderTitanAttack2(final EntitySpiderTitan test) {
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
        return 50;
    }
    
    @Override
    public boolean continueExecuting() {
        return this.entity.getAnimTick() <= this.getDuration() && !this.entity.isStunned && super.continueExecuting();
    }
    
    public void updateTask() {
        if (this.entity.getAnimTick() < 20 && this.entity.getAttackTarget() != null) {
            this.entity.faceEntity(this.entity.getAttackTarget(), 180.0f, 180.0f);
        }
        if (this.entity.getAnimTick() == 18) {
            this.entity.playSound("thetitans:titanSwing", 10.0f, 1.1f);
        }
        if (this.entity.getAnimTick() == 20 && this.entity.getAttackTarget() != null) {
            this.entity.doAreaAttack(this.entity.getAttackTarget(), this.entity.head, 0.0, 1.0f + this.entity.getRNG().nextFloat(), 2.0f, 4, 0.0f, 0.25f, 0.25f, false);
        }
    }
}
