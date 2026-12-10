// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.zombietitan;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EntityZombieTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationZombieTitan6Stomp extends AIAnimation
{
    private final EntityZombieTitan entity;
    
    public AnimationZombieTitan6Stomp(final EntityZombieTitan test) {
        super(test);
        this.entity = test;
    }
    
    @Override
    public int getAnimID() {
        return 6;
    }
    
    @Override
    public boolean isAutomatic() {
        return true;
    }
    
    @Override
    public int getDuration() {
        return 150;
    }
    
    @Override
    public boolean continueExecuting() {
        return this.entity.getAnimTick() <= this.getDuration() && !this.entity.isStunned && super.continueExecuting();
    }
    
    public void updateTask() {
        if (this.entity.getAnimTick() < 60 && this.entity.getAttackTarget() != null) {
            this.entity.getLookHelper().setLookPositionWithEntity(this.entity.getAttackTarget(), 5.0f, 40.0f);
        }
        if (this.entity.getAnimTick() == 60 || this.entity.getAnimTick() == 104) {
            this.entity.doAreaAttack(this.entity, this.entity.body, 10.0, 2.0f + this.entity.getRNG().nextFloat(), 6.0f, 3, 0.0f, 3.0f, 0.5f, false);
            this.entity.playSound("thetitans:titanSlam", 100.0f, 1.0f);
            this.entity.playSound("thetitans:titanPress", 100.0f, 1.0f);
        }
    }
}
