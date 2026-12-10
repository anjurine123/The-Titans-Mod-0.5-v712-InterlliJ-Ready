// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.creepertitan;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EntityCreeperTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationCreeperTitanAttack2 extends AIAnimation
{
    private final EntityCreeperTitan entity;
    
    public AnimationCreeperTitanAttack2(final EntityCreeperTitan test) {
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
        return 170;
    }
    
    @Override
    public boolean continueExecuting() {
        return !this.entity.isStunned && super.continueExecuting();
    }
    
    public void updateTask() {
        if (this.entity.getAnimTick() < 60 && this.entity.getAttackTarget() != null) {
            this.entity.getLookHelper().setLookPositionWithEntity(this.entity.getAttackTarget(), 5.0f, 40.0f);
        }
        if (this.entity.getAnimTick() == 90) {
            this.entity.doAreaAttack(this.entity, this.entity.body, 10.0, 1.0f + this.entity.getRNG().nextFloat(), 8.0f, 1, 0.75f, 2.0f, 0.1f, false);
            this.entity.playSound("thetitans:titanSlam", 20.0f, 1.0f);
            this.entity.playSound("thetitans:groundSmash", 20.0f, 1.0f);
        }
    }
}
