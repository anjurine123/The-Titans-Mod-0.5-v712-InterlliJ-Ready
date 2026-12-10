// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.gargoyletitan;

import java.util.List;
import net.minecraft.util.Vec3;
import net.minecraft.entity.titan.EntityTitan;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EntityGargoyleTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationGargoyleTitanWingBuffet extends AIAnimation
{
    private final EntityGargoyleTitan entity;
    
    public AnimationGargoyleTitanWingBuffet(final EntityGargoyleTitan test) {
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
        return 140;
    }
    
    @Override
    public boolean continueExecuting() {
        return this.entity.getAnimTick() <= 140 && super.continueExecuting();
    }
    
    public void updateTask() {
        if (this.entity.getAttackTarget() != null) {
            this.entity.getLookHelper().setLookPositionWithEntity(this.entity.getAttackTarget(), 5.0f, 40.0f);
        }
        if (this.entity.getAnimTick() == 16) {
            this.entity.addTitanVelocity(-MathHelper.sin(this.entity.renderYawOffset * 3.1415927f / 180.0f) * -5.0f, 1.0, MathHelper.cos(this.entity.renderYawOffset * 3.1415927f / 180.0f) * -5.0f);
            final double d8 = 24.0;
            final Vec3 vec3 = this.entity.getLook(1.0f);
            final double dx = vec3.xCoord * d8;
            final double dz = vec3.zCoord * d8;
            this.entity.getEntityAttribute(SharedMonsterAttributes.attackDamage).getAttributeValue();
            this.entity.getKnockbackAmount();
            final List<?> list11 = this.entity.worldObj.getEntitiesWithinAABBExcludingEntity(this.entity, this.entity.boundingBox.expand(64.0, 16.0, 64.0).offset(dx, 0.0, dz));
            if (list11 != null && !list11.isEmpty()) {
                for (Object o : list11) {
                    final Entity entity1 = (Entity) o;
                    if (this.entity.canAttackClass(entity1.getClass())) {
                        entity1.motionY += this.entity.getRNG().nextDouble();
                        if (entity1 instanceof EntityTitan) {
                            ((EntityTitan) entity1).addTitanVelocity(-MathHelper.sin(this.entity.renderYawOffset * 3.1415927f / 180.0f) * 15.0f, 2.0, MathHelper.cos(this.entity.renderYawOffset * 3.1415927f / 180.0f) * 15.0f);
                        }
                        entity1.addVelocity(-MathHelper.sin(this.entity.renderYawOffset * 3.1415927f / 180.0f) * 15.0f, 2.0, MathHelper.cos(this.entity.renderYawOffset * 3.1415927f / 180.0f) * 15.0f);
                    }
                }
            }
        }
    }
}
