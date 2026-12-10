// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.omegafish;

import java.util.List;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EntitySilverfishTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationOmegafishTailSmash extends AIAnimation
{
    private final EntitySilverfishTitan entity;
    
    public AnimationOmegafishTailSmash(final EntitySilverfishTitan test) {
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
        return 60;
    }
    
    @Override
    public boolean continueExecuting() {
        return this.entity.getAnimTick() <= this.getDuration() && !this.entity.isStunned && super.continueExecuting();
    }
    
    public void updateTask() {
        if (this.entity.getAnimTick() < 36 && this.entity.getAttackTarget() != null) {
            this.entity.getLookHelper().setLookPositionWithEntity(this.entity.getAttackTarget(), 5.0f, 40.0f);
        }
        if (this.entity.getAnimTick() == 36) {
            final double d8 = this.entity.getAreaMP(8.0f);
            this.entity.playSound("thetitans:groundSmash", 20.0f, 1.5f);
            this.entity.doAreaAttack(this.entity, this.entity.body, 10.0, 2.0f + this.entity.getRNG().nextFloat(), 8.0f, 4, 0.0f, 4.0f, 1.5f, false);
            final List<?> list11 = this.entity.worldObj.getEntitiesWithinAABBExcludingEntity(this.entity, this.entity.boundingBox.expand(d8, d8 / 8.0, d8).offset(0.0, -d8 / 8.0, 0.0));
            if (list11 != null && !list11.isEmpty()) {
                for (Object o : list11) {
                    final Entity entity1 = (Entity) o;
                    if (this.entity.canAttackClass(entity1.getClass())) {
                        final float f = (float) this.entity.getAttackValue(8.0);
                        final int j = this.entity.getKnockbackAmount();
                        this.entity.attackChoosenEntity(entity1, f, j);
                    }
                }
            }
        }
    }
}
