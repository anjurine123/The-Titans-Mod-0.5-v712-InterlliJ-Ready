// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.gargoyletitan;

import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EntityGargoyleTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationGargoyleTitanWaterSpout extends AIAnimation
{
    private final EntityGargoyleTitan entity;
    
    public AnimationGargoyleTitanWaterSpout(final EntityGargoyleTitan test) {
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
        return 60;
    }
    
    @Override
    public boolean continueExecuting() {
        return this.entity.getAnimTick() <= 60 && super.continueExecuting();
    }
    
    public void updateTask() {
        if (this.entity.getAttackTarget() != null) {
            this.entity.getLookHelper().setLookPositionWithEntity(this.entity.getAttackTarget(), 40.0f, 40.0f);
        }
    }
}
