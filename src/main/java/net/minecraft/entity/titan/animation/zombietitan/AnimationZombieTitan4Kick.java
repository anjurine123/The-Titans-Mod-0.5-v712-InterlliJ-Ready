// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.zombietitan;

import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EntityZombieTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationZombieTitan4Kick extends AIAnimation
{
    private final EntityZombieTitan entity;
    
    public AnimationZombieTitan4Kick(final EntityZombieTitan test) {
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
        return 60;
    }
    
    @Override
    public boolean continueExecuting() {
        return this.entity.getAnimTick() <= this.getDuration() && !this.entity.isStunned && super.continueExecuting();
    }
    
    public void updateTask() {
        if (this.entity.getAnimTick() < 36 && this.entity.getAttackTarget() != null) {
            this.entity.faceEntity(this.entity.getAttackTarget(), 180.0f, 180.0f);
        }
        if (this.entity.getAnimTick() == 30 && this.entity.getAttackTarget() != null) {
            this.entity.playSound("thetitans:titanSwing", 5.0f, 1.0f);
            this.entity.doAreaAttack(this.entity.getAttackTarget(), this.entity.body, 0.0, 4.0f + this.entity.getRNG().nextFloat(), 3.0f, 40, 0.0f, 0.25f, 0.25f, false);
        }
    }
}
