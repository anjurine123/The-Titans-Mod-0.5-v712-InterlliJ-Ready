// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.ai;

import net.minecraft.util.Vec3;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.RandomPositionGenerator;
import net.minecraft.entity.titan.EntityTitan;
import net.minecraft.entity.ai.EntityAIBase;

public class EntityAITitanWander extends EntityAIBase
{
    private final EntityTitan entity;
    private double xPosition;
    private double zPosition;
    private final int randTimer;
    private boolean field_179482_g;
    
    public EntityAITitanWander(final EntityTitan p_i45887_1_, final int p_i45887_4_) {
        this.entity = p_i45887_1_;
        this.randTimer = p_i45887_4_;
        this.setMutexBits(1);
    }
    
    public boolean shouldExecute() {
        if (!this.field_179482_g && this.entity.getRNG().nextInt(this.randTimer) != 0) {
            return false;
        }
        if (this.entity.getAttackTarget() != null) {
            return false;
        }
        final Vec3 vec3 = RandomPositionGenerator.findRandomTarget(this.entity, (int)this.entity.getAreaMP(16.0f), 5);
        if (vec3 == null) {
            return false;
        }
        if (this.entity.getDistance(vec3.xCoord, this.entity.posY, vec3.zCoord) <= this.entity.width * 2.0f) {
            return false;
        }
        this.xPosition = vec3.xCoord;
        this.zPosition = vec3.zCoord;
        this.field_179482_g = false;
        return true;
    }
    
    public boolean continueExecuting() {
        return this.entity.getAttackTarget() == null && this.entity.getDistance(this.xPosition, this.entity.posY, this.zPosition) > 3.0;
    }
    
    public void updateTask() {
        this.entity.moveTitanToPoint(this.xPosition, this.zPosition, true);
        final EntityTitan entity = this.entity;
        final EntityTitan entity2 = this.entity;
        final float rotationYawHead = this.entity.rotationYawHead;
        entity2.rotationYaw = rotationYawHead;
        entity.renderYawOffset = rotationYawHead;
    }
}
