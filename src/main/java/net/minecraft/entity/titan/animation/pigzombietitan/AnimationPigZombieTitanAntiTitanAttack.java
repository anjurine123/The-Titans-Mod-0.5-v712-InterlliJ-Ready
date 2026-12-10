// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.pigzombietitan;

import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EntityPigZombieTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationPigZombieTitanAntiTitanAttack extends AIAnimation
{
    private final EntityPigZombieTitan entity;
    
    public AnimationPigZombieTitanAntiTitanAttack(final EntityPigZombieTitan test) {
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
            this.entity.doAreaAttack(this.entity.getAttackTarget(), this.entity.head, 10.0, 1.0f + this.entity.getRNG().nextFloat(), 6.0f, 1, 0.0f, 1.0f, 0.5f, false);
        }
    }
}
