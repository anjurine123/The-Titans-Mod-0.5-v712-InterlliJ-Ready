// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.ai;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.titan.minion.EntityCreeperMinion;
import net.minecraft.entity.ai.EntityAIBase;

public class EntityAICreeperLoyalistSwell extends EntityAIBase
{
    final EntityCreeperMinion swellingCreeper;
    EntityLivingBase creeperAttackTarget;
    
    public EntityAICreeperLoyalistSwell(final EntityCreeperMinion p_i1655_1_) {
        this.swellingCreeper = p_i1655_1_;
        this.setMutexBits(1);
    }
    
    public boolean shouldExecute() {
        final EntityLivingBase entitylivingbase = this.swellingCreeper.getAttackTarget();
        return this.swellingCreeper.getCreeperState() > 0 || (entitylivingbase != null && this.swellingCreeper.getDistanceSqToEntity(entitylivingbase) < 9.0 && !this.swellingCreeper.shouldMelee);
    }
    
    public void startExecuting() {
        this.swellingCreeper.getNavigator().clearPathEntity();
        this.creeperAttackTarget = this.swellingCreeper.getAttackTarget();
    }
    
    public void resetTask() {
        this.creeperAttackTarget = null;
    }
    
    public void updateTask() {
        if (this.creeperAttackTarget == null) {
            this.swellingCreeper.setCreeperState(-1);
        }
        else if (this.swellingCreeper.getDistanceSqToEntity(this.creeperAttackTarget) > 49.0) {
            this.swellingCreeper.setCreeperState(-1);
        }
        else if (!this.swellingCreeper.getEntitySenses().canSee(this.creeperAttackTarget)) {
            this.swellingCreeper.setCreeperState(-1);
        }
        else {
            this.swellingCreeper.setCreeperState(1);
        }
    }
}
