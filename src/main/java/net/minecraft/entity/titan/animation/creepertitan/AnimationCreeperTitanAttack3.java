// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.creepertitan;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EntityCreeperTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationCreeperTitanAttack3 extends AIAnimation
{
    private final EntityCreeperTitan entity;
    
    public AnimationCreeperTitanAttack3(final EntityCreeperTitan test) {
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
        return 70;
    }
    
    @Override
    public boolean continueExecuting() {
        return !this.entity.isStunned && super.continueExecuting();
    }
    
    public void updateTask() {
        if (this.entity.getAnimTick() < 32 && this.entity.getAttackTarget() != null) {
            this.entity.getLookHelper().setLookPositionWithEntity(this.entity.getAttackTarget(), 5.0f, 40.0f);
        }
        if (this.entity.getAnimTick() == 32) {
            if (this.entity.getAttackTarget() != null) {
                this.entity.doLightningAttackToEntity(this.entity.getAttackTarget());
            }
            this.entity.doAreaAttack(this.entity, this.entity.body, 10.0, 1.0f + this.entity.getRNG().nextFloat(), 2.0f, 4, 0.5f, 1.5f, 0.5f, false);
            this.entity.playSound("thetitans:titanStrike", 20.0f, 1.0f);
        }
    }
}
