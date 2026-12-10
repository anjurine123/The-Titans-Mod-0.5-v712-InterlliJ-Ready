// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.endercolossus;

import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EntityEnderColossus;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationEnderColossusAntiTitanAttack extends AIAnimation
{
    private final EntityEnderColossus entity;
    
    public AnimationEnderColossusAntiTitanAttack(final EntityEnderColossus test) {
        super(test);
        this.entity = test;
    }
    
    @Override
    public int getAnimID() {
        return 1;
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
        return !this.entity.isStunned && super.continueExecuting();
    }
    
    @Override
    public void startExecuting() {
        super.startExecuting();
        this.entity.setATAAID(this.entity.getRNG().nextInt(4));
    }
    
    public void updateTask() {
        if (this.entity.getAnimTick() == 4 && this.entity.getATAAID() == 0) {
            this.entity.playSound("thetitans:titanEnderColossusChomp", 100.0f, 1.0f);
        }
        if (this.entity.getAttackTarget() != null) {
            this.entity.getLookHelper().setLookPositionWithEntity(this.entity.getAttackTarget(), 5.0f, 40.0f);
        }
        if (this.entity.getAnimTick() == 12 && this.entity.getAttackTarget() != null) {
            this.entity.doAreaAttack(this.entity.getAttackTarget(), this.entity.body, 10.0, 2.0f + this.entity.getRNG().nextFloat(), 10.0f, 1, 0.0f, 1.0f, 0.5f, false);
        }
    }
}
