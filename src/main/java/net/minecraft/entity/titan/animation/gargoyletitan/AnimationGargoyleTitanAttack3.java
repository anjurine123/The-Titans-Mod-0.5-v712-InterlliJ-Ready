// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.gargoyletitan;

import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EntityGargoyleTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationGargoyleTitanAttack3 extends AIAnimation
{
    private final EntityGargoyleTitan entity;
    
    public AnimationGargoyleTitanAttack3(final EntityGargoyleTitan test) {
        super(test);
        this.entity = test;
    }
    
    @Override
    public int getAnimID() {
        return 8;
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
        return this.entity.getAnimTick() <= 60 && super.continueExecuting();
    }
    
    public void updateTask() {
        if (this.entity.getAnimTick() < 24 && this.entity.getAttackTarget() != null) {
            this.entity.faceEntity(this.entity.getAttackTarget(), 180.0f, 180.0f);
        }
        if (this.entity.getAnimTick() == 24 && this.entity.getAttackTarget() != null) {
            this.entity.playSound("thetitans:titanSwing", 5.0f, 1.0f);
        }
        if (this.entity.getAnimTick() == 26 && this.entity.getAttackTarget() != null) {
            final float f = (float)this.entity.getAttackValue(1.0);
            final int i = this.entity.getKnockbackAmount();
            this.entity.attackChoosenEntity(this.entity.getAttackTarget(), f, i);
            final List<?> list11 = this.entity.worldObj.getEntitiesWithinAABBExcludingEntity(this.entity.getAttackTarget(), this.entity.getAttackTarget().boundingBox.expand(6.0, 2.0, 6.0));
            if (list11 != null && !list11.isEmpty()) {
                for (Object o : list11) {
                    final Entity entity1 = (Entity) o;
                    if (this.entity.canAttackClass(entity1.getClass())) {
                        this.entity.attackChoosenEntity(entity1, f, i);
                    }
                }
            }
        }
    }
}
