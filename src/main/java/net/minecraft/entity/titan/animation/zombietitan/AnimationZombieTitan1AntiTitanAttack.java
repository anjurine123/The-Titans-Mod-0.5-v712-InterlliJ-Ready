// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.zombietitan;

import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EntityZombieTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationZombieTitan1AntiTitanAttack extends AIAnimation
{
    private final EntityZombieTitan entity;
    
    public AnimationZombieTitan1AntiTitanAttack(final EntityZombieTitan test) {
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
    public void startExecuting() {
        super.startExecuting();
        this.entity.setATAAID(this.entity.getRNG().nextInt(4));
    }
    
    @Override
    public boolean continueExecuting() {
        return this.entity.getAnimTick() <= this.getDuration() && !this.entity.isStunned && super.continueExecuting();
    }
    
    public void updateTask() {
        if (this.entity.getAttackTarget() != null) {
            this.entity.getLookHelper().setLookPositionWithEntity(this.entity.getAttackTarget(), 5.0f, 40.0f);
        }
        if (this.entity.getAnimTick() == 12 && this.entity.getAttackTarget() != null) {
            this.entity.doAreaAttack(this.entity.getAttackTarget(), this.entity.body, 10.0, 1.0f + this.entity.getRNG().nextFloat(), 3.0f, 1, 0.0f, 1.0f, 0.5f, false);
        }
    }
}
