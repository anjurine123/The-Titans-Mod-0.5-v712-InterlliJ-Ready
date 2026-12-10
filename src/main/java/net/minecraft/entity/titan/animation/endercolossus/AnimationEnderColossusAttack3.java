// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.endercolossus;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.titan.EntityEnderColossus;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationEnderColossusAttack3 extends AIAnimation
{
    private final EntityEnderColossus entity;
    
    public AnimationEnderColossusAttack3(final EntityEnderColossus test) {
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
        return 70;
    }
    
    @Override
    public boolean continueExecuting() {
        return !this.entity.isStunned && super.continueExecuting();
    }
    
    public void updateTask() {
        if (this.entity.getAnimTick() > 70) {
            this.entity.setAttackTarget(null);
        }
        if (this.entity.getAnimTick() < 30 && this.entity.getAttackTarget() != null) {
            this.entity.getLookHelper().setLookPositionWithEntity(this.entity.getAttackTarget(), 5.0f, 40.0f);
        }
        if (this.entity.getAnimTick() == 10) {
            this.entity.playSound("thetitans:titanEnderColossusScream", 100.0f, (this.entity.getRNG().nextFloat() - this.entity.getRNG().nextFloat()) * 0.2f + 1.1f);
        }
        if (this.entity.getAnimTick() == 32) {
            this.entity.playSound("thetitans:titanSwing", 10.0f, 1.0f);
        }
        if (this.entity.getAnimTick() == 36) {
            this.entity.doAreaAttack(this.entity, this.entity.body, 20.0, 3.0f + this.entity.getRNG().nextFloat(), 20.0f, this.entity.getKnockbackAmount(), 1.5f, 2.0f, 1.5f, false);
            this.entity.playSound("thetitans:titanStrike", 20.0f, 1.0f);
            this.entity.playSound("thetitans:titanSlam", 20.0f, 1.0f);
        }
    }
}
