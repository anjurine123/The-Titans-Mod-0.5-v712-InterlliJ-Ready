// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.gargoyletitan;

import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EntityGargoyleTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationGargoyleTitanAttack2 extends AIAnimation
{
    private final EntityGargoyleTitan entity;
    
    public AnimationGargoyleTitanAttack2(final EntityGargoyleTitan test) {
        super(test);
        this.entity = test;
    }
    
    @Override
    public int getAnimID() {
        return 7;
    }
    
    @Override
    public boolean isAutomatic() {
        return true;
    }
    
    @Override
    public int getDuration() {
        return 150;
    }
    
    @Override
    public boolean continueExecuting() {
        return this.entity.getAnimTick() <= 150 && super.continueExecuting();
    }
    
    public void updateTask() {
        if (this.entity.getAnimTick() < 60 && this.entity.getAttackTarget() != null) {
            this.entity.getLookHelper().setLookPositionWithEntity(this.entity.getAttackTarget(), 5.0f, 40.0f);
        }
        if (this.entity.getAnimTick() == 60 || this.entity.getAnimTick() == 104) {
            this.entity.shakeNearbyPlayerCameras(10.0);
            final float f = (float)this.entity.getAttackValue(1.0);
            final int i = 0;
            final List<?> list11 = this.entity.worldObj.getEntitiesWithinAABBExcludingEntity(this.entity, this.entity.boundingBox.expand(32.0, 8.0, 32.0));
            if (list11 != null && !list11.isEmpty()) {
                for (Object o : list11) {
                    final Entity entity1 = (Entity) o;
                    if (this.entity.canAttackClass(entity1.getClass())) {
                        entity1.motionY += 1.0f + this.entity.getRNG().nextFloat() + this.entity.getRNG().nextFloat();
                        this.entity.attackChoosenEntity(entity1, f, i);
                    }
                }
            }
            this.entity.playSound("thetitans:titanSlam", 20.0f, 1.0f);
        }
    }
}
