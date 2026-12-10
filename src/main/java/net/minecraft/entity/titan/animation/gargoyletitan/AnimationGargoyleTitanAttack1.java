// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.gargoyletitan;

import java.util.List;
import net.minecraft.util.Vec3;
import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EntityGargoyleTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationGargoyleTitanAttack1 extends AIAnimation
{
    private final EntityGargoyleTitan entity;
    
    public AnimationGargoyleTitanAttack1(final EntityGargoyleTitan test) {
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
        return 70;
    }
    
    @Override
    public boolean continueExecuting() {
        return this.entity.getAnimTick() <= 70 && super.continueExecuting();
    }
    
    public void updateTask() {
        if (this.entity.getAnimTick() < 30 && this.entity.getAttackTarget() != null) {
            this.entity.getLookHelper().setLookPositionWithEntity(this.entity.getAttackTarget(), 5.0f, 40.0f);
        }
        if (this.entity.getAnimTick() == 28) {
            this.entity.playSound("thetitans:titanSwing", 10.0f, 1.0f);
        }
        if (this.entity.getAnimTick() == 32) {
            final double d8 = 12.0;
            final Vec3 vec3 = this.entity.getLook(1.0f);
            final double dx = vec3.xCoord * d8;
            final double dz = vec3.zCoord * d8;
            final float f = (float)this.entity.getAttackValue(1.0);
            final int i = this.entity.getKnockbackAmount();
            this.entity.shakeNearbyPlayerCameras(10.0);
            final List<?> list11 = this.entity.worldObj.getEntitiesWithinAABBExcludingEntity(this.entity, this.entity.boundingBox.expand(32.0, 32.0, 32.0).offset(dx, -16.0, dz));
            if (list11 != null && !list11.isEmpty()) {
                for (Object o : list11) {
                    final Entity entity1 = (Entity) o;
                    if (this.entity.canAttackClass(entity1.getClass())) {
                        this.entity.attackChoosenEntity(entity1, f, i);
                    }
                }
            }
            this.entity.playSound("thetitans:titanStrike", 20.0f, 1.0f);
        }
    }
}
