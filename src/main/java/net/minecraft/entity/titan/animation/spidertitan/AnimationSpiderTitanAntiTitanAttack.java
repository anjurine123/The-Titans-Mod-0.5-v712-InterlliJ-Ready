// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.spidertitan;

import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EntitySpiderTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationSpiderTitanAntiTitanAttack extends AIAnimation
{
    private final EntitySpiderTitan entity;
    
    public AnimationSpiderTitanAntiTitanAttack(final EntitySpiderTitan test) {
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
        return 60;
    }
    
    @Override
    public void startExecuting() {
        super.startExecuting();
        this.entity.setATAAID(this.entity.getRNG().nextInt(4));
    }
    
    @Override
    public boolean continueExecuting() {
        return this.entity.getAnimTick() <= 60 && !this.entity.isStunned && super.continueExecuting();
    }
    
    public void updateTask() {
        if (this.entity.getAttackTarget() != null) {
            this.entity.getLookHelper().setLookPositionWithEntity(this.entity.getAttackTarget(), 5.0f, 40.0f);
        }
        if (this.entity.getAnimTick() == 24 && this.entity.getAttackTarget() != null) {
            this.entity.doAreaAttack(this.entity.getAttackTarget(), this.entity.head, 10.0, 1.0f + this.entity.getRNG().nextFloat(), 2.0f, 1, 0.0f, 1.0f, 0.5f, false);
        }
    }
}
