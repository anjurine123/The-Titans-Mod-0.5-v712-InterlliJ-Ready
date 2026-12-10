// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.spidertitan;

import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EntitySpiderTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationSpiderTitanAttack4 extends AIAnimation
{
    private final EntitySpiderTitan entity;
    
    public AnimationSpiderTitanAttack4(final EntitySpiderTitan test) {
        super(test);
        this.entity = test;
    }
    
    @Override
    public int getAnimID() {
        return 4;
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
        return this.entity.getAnimTick() <= this.getDuration() && !this.entity.isStunned && super.continueExecuting();
    }
    
    public void updateTask() {
        if (this.entity.getAnimTick() < 20 && this.entity.getAttackTarget() != null) {
            this.entity.getLookHelper().setLookPositionWithEntity(this.entity.getAttackTarget(), 180.0f, 40.0f);
            final EntitySpiderTitan entity = this.entity;
            final EntitySpiderTitan entity2 = this.entity;
            final float rotationYawHead = this.entity.rotationYawHead;
            entity2.rotationYaw = rotationYawHead;
            entity.renderYawOffset = rotationYawHead;
        }
        if (this.entity.getAnimTick() == 20) {
            this.entity.playSound("thetitans:titanEnderColossusChomp", 10.0f, 1.1f);
        }
        if (this.entity.getAnimTick() == 26 && this.entity.getAttackTarget() != null) {
            this.entity.doAreaAttack(this.entity.getAttackTarget(), this.entity.head, 0.0, 2.0f + this.entity.getRNG().nextFloat(), 4.0f, 10, 0.0f, 0.25f, 0.25f, false);
        }
    }
}
