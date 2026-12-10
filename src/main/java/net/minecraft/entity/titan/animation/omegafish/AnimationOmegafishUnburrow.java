// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.omegafish;

import net.minecraft.util.MathHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.titan.EntitySilverfishTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationOmegafishUnburrow extends AIAnimation
{
    private final EntitySilverfishTitan entity;
    
    public AnimationOmegafishUnburrow(final EntitySilverfishTitan test) {
        super(test);
        this.entity = test;
    }
    
    @Override
    public int getAnimID() {
        return 2;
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
        return this.entity.getAnimTick() <= this.getDuration() && !this.entity.isStunned && super.continueExecuting();
    }
    
    public void updateTask() {
        if (this.entity.getAnimTick() == 10) {
            this.entity.playSound("thetitans:quickApperence", 20.0f, 1.0f);
            this.entity.doAreaAttack(this.entity, this.entity.body, 0.0, 4.0f + this.entity.getRNG().nextFloat(), 1.0f, 1, 0.0f, 1.0f, 1.0f, false);
            this.entity.motionX = -MathHelper.sin(this.entity.rotationYawHead * 3.1415927f / 180.0f) * 1.5f;
            this.entity.motionY = 1.0;
            this.entity.motionZ = MathHelper.cos(this.entity.rotationYawHead * 3.1415927f / 180.0f) * 1.5f;
        }
        if (this.entity.getAnimTick() == 45) {
            this.entity.playSound("thetitans:groundSmash", 20.0f, 1.25f);
            this.entity.doAreaAttack(this.entity, this.entity.body, 10.0, 4.0f + this.entity.getRNG().nextFloat(), 1.0f, 1, 0.0f, 1.0f, 1.0f, false);
        }
    }
}
