// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.ai;

import net.minecraft.entity.titan.EntityTitan;
import net.minecraft.entity.ai.EntityAIBase;

public class EntityAITitanLookIdle extends EntityAIBase
{
    private final EntityTitan idleEntity;
    private double lookX;
    private double lookZ;
    private int idleTime;
    
    public EntityAITitanLookIdle(final EntityTitan p_i1647_1_) {
        this.idleEntity = p_i1647_1_;
        this.setMutexBits(3);
    }
    
    public boolean shouldExecute() {
        return !this.idleEntity.getWaiting() && this.idleEntity.getAnimID() == 0 && this.idleEntity.getAttackTarget() == null && this.idleEntity.getRNG().nextFloat() < 0.1f;
    }
    
    public boolean continueExecuting() {
        return this.idleTime >= 0;
    }
    
    public void startExecuting() {
        final double d0 = 24.0 * this.idleEntity.getRNG().nextDouble();
        this.lookX = Math.cos(d0);
        this.lookZ = Math.sin(d0);
        this.idleTime = 80 + this.idleEntity.getRNG().nextInt(40);
    }
    
    public void updateTask() {
        --this.idleTime;
        if (this.idleEntity.getAttackTarget() != null) {
            this.idleEntity.getLookHelper().setLookPosition(this.idleEntity.getAttackTarget().posX, this.idleEntity.getAttackTarget().posY + this.idleEntity.getAttackTarget().getEyeHeight(), this.idleEntity.getAttackTarget().posZ, 64.0f / this.idleEntity.getTitanSizeMultiplier(), (float)this.idleEntity.getVerticalFaceSpeed());
        }
        else {
            this.idleEntity.getLookHelper().setLookPosition(this.idleEntity.posX + this.lookX, this.idleEntity.posY + this.idleEntity.getEyeHeight(), this.idleEntity.posZ + this.lookZ, 64.0f / this.idleEntity.getTitanSizeMultiplier(), (float)this.idleEntity.getVerticalFaceSpeed());
        }
    }
}
