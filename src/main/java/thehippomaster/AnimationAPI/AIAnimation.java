// 
// Decompiled by Procyon v0.6.0
// 

package thehippomaster.AnimationAPI;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAIBase;

public abstract class AIAnimation extends EntityAIBase
{
    private final IAnimatedEntity animatedEntity;
    
    public AIAnimation(final IAnimatedEntity entity) {
        this.animatedEntity = entity;
        this.setMutexBits(7);
    }
    
    public abstract int getAnimID();
    
    public EntityLiving getEntity() {
        return (EntityLiving)this.animatedEntity;
    }
    
    public abstract boolean isAutomatic();
    
    public abstract int getDuration();
    
    public boolean shouldAnimate() {
        return false;
    }
    
    public boolean shouldExecute() {
        if (this.isAutomatic()) {
            return this.animatedEntity.getAnimID() == this.getAnimID();
        }
        return this.shouldAnimate();
    }
    
    public void startExecuting() {
        if (!this.isAutomatic()) {
            AnimationAPI.sendAnimPacket(this.animatedEntity, this.getAnimID());
        }
        this.animatedEntity.setAnimTick(0);
    }
    
    public boolean continueExecuting() {
        return this.animatedEntity.getAnimTick() < this.getDuration() && this.getEntity().ticksExisted > 0;
    }
    
    public void resetTask() {
        AnimationAPI.sendAnimPacket(this.animatedEntity, 0);
        this.animatedEntity.setAnimTick(0);
    }
}
