// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.spidertitan;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EntitySpiderTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationSpiderTitanAttack1 extends AIAnimation
{
    private final EntitySpiderTitan entity;
    
    public AnimationSpiderTitanAttack1(final EntitySpiderTitan test) {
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
        return 80;
    }
    
    @Override
    public boolean continueExecuting() {
        return !this.entity.isStunned && super.continueExecuting();
    }
    
    public void updateTask() {
        if (this.entity.getAnimTick() < 40 && this.entity.getAttackTarget() != null) {
            this.entity.getLookHelper().setLookPositionWithEntity(this.entity.getAttackTarget(), 5.0f, 40.0f);
        }
        if (this.entity.getAnimTick() == 54) {
            this.entity.playSound("thetitans:titanStrike", 20.0f, 1.0f);
            this.entity.playSound("thetitans:titanSlam", 20.0f, 1.0f);
            this.entity.doAreaAttack(this.entity, this.entity.head, 20.0, 1.0f + this.entity.getRNG().nextFloat(), 10.0f, this.entity.getKnockbackAmount(), 0.75f, 1.5f, 0.5f, false);
        }
    }
}
