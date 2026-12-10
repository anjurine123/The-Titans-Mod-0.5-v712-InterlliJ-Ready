// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.omegafish;

import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EntitySilverfishTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationOmegafishAntiTitanAttack extends AIAnimation
{
    private final EntitySilverfishTitan entity;
    
    public AnimationOmegafishAntiTitanAttack(final EntitySilverfishTitan test) {
        super(test);
        this.entity = test;
    }
    
    @Override
    public int getAnimID() {
        return 11;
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
        if (this.entity.getAnimTick() == 24 && this.entity.getAttackTarget() != null) {
            this.entity.doAreaAttack(this.entity.getAttackTarget(), this.entity.head, 10.0, 1.0f + this.entity.getRNG().nextFloat(), 1.0f, 1, 0.0f, 1.0f, 0.5f, false);
        }
    }
}
