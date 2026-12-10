// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.zombietitan;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EntityZombieTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationZombieTitan3Slam extends AIAnimation
{
    private final EntityZombieTitan entity;
    
    public AnimationZombieTitan3Slam(final EntityZombieTitan test) {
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
        return 70;
    }
    
    @Override
    public boolean continueExecuting() {
        return this.entity.getAnimTick() <= this.getDuration() && !this.entity.isStunned && super.continueExecuting();
    }
    
    public void updateTask() {
        if (this.entity.getAnimTick() < 10 && this.entity.getAttackTarget() != null) {
            this.entity.getLookHelper().setLookPositionWithEntity(this.entity.getAttackTarget(), 10.0f, 40.0f);
        }
        if (this.entity.getAnimTick() == 27) {
            this.entity.playSound("thetitans:titanSwing", 10.0f, 1.0f);
        }
        if (this.entity.getAnimTick() == 30) {
            this.entity.doAreaAttack(this.entity, this.entity.body, 10.0, 1.0f + this.entity.getRNG().nextFloat(), 3.0f, 6, 0.75f, 1.0f, 0.25f, false);
            this.entity.playSound("thetitans:titanStrike", 20.0f, 1.0f);
        }
    }
}
