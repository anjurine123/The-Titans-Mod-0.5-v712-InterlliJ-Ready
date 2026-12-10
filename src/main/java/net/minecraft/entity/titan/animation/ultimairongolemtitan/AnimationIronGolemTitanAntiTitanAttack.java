// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.ultimairongolemtitan;

import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EntityIronGolemTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationIronGolemTitanAntiTitanAttack extends AIAnimation
{
    private final EntityIronGolemTitan entity;
    
    public AnimationIronGolemTitanAntiTitanAttack(final EntityIronGolemTitan test) {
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
        return 30;
    }
    
    @Override
    public boolean continueExecuting() {
        return this.entity.getAnimTick() <= 30 && super.continueExecuting();
    }
    
    public void updateTask() {
        if (this.entity.getAttackTarget() != null) {
            this.entity.getLookHelper().setLookPositionWithEntity(this.entity.getAttackTarget(), 5.0f, 40.0f);
        }
        if (this.entity.getAnimTick() == 12 && this.entity.getAttackTarget() != null) {
            this.entity.shakeNearbyPlayerCameras(10.0);
            final float f = (float)this.entity.getAttackValue(1.0);
            final int i = this.entity.getKnockbackAmount();
            this.entity.attackEntityAsMob(this.entity.getAttackTarget());
            this.entity.attackEntityAsMob(this.entity.getAttackTarget());
            final List<?> list11 = this.entity.worldObj.getEntitiesWithinAABBExcludingEntity(this.entity.getAttackTarget(), this.entity.getAttackTarget().boundingBox.expand(8.0, 8.0, 8.0));
            if (list11 != null && !list11.isEmpty()) {
                for (Object o : list11) {
                    final Entity entity1 = (Entity) o;
                    if (this.entity.canAttackClass(entity1.getClass())) {
                        this.entity.attackChoosenEntity(entity1, f, i);
                        this.entity.attackChoosenEntity(entity1, f, i);
                        this.entity.attackChoosenEntity(entity1, f, i);
                        this.entity.attackChoosenEntity(entity1, f, i);
                    }
                }
            }
        }
    }
}
