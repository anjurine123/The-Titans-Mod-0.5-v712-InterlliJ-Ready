// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.omegafish;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.titan.EntitySilverfishTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationOmegafishBurrow extends AIAnimation
{
    private final EntitySilverfishTitan entity;
    
    public AnimationOmegafishBurrow(final EntitySilverfishTitan test) {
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
        return 100;
    }
    
    @Override
    public boolean continueExecuting() {
        return this.entity.getAnimTick() <= this.getDuration() && !this.entity.isStunned && super.continueExecuting();
    }
    
    public void updateTask() {
        if (this.entity.getAnimTick() == 50) {
            this.entity.playSound("thetitans:groundSmash", 20.0f, 1.25f);
            this.entity.doAreaAttack(this.entity, this.entity.body, 5.0, 6.0f, (float)this.entity.getAttackValue(1.0), this.entity.getKnockbackAmount() * 3, 0.0f, 4.0f, 0.5f, false);
        }
    }
}
