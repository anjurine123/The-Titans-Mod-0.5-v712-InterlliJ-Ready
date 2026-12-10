// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.ultimairongolemtitan;

import java.util.List;
import net.minecraft.util.Vec3;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EntityIronGolemTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationIronGolemTitanAttack4 extends AIAnimation
{
    private final EntityIronGolemTitan entity;
    
    public AnimationIronGolemTitanAttack4(final EntityIronGolemTitan test) {
        super(test);
        this.entity = test;
    }
    
    @Override
    public int getAnimID() {
        return 9;
    }
    
    @Override
    public boolean isAutomatic() {
        return true;
    }
    
    @Override
    public int getDuration() {
        return 90;
    }
    
    @Override
    public boolean continueExecuting() {
        return this.entity.getAnimTick() <= 90 && super.continueExecuting();
    }
    
    public void updateTask() {
        if (this.entity.getAnimTick() < 40 && this.entity.getAttackTarget() != null) {
            this.entity.getLookHelper().setLookPositionWithEntity(this.entity.getAttackTarget(), 5.0f, 40.0f);
        }
        if (this.entity.getAnimTick() == 44) {
            this.entity.playSound("thetitans:titanSwing", 100.0f, 1.0f);
            this.entity.playSound("mob.irongolem.throw", 100.0f, 0.5f);
        }
        if (this.entity.getAnimTick() == 48) {
            this.entity.shakeNearbyPlayerCameras(10.0);
            final double d8 = this.entity.getTitanSizeMultiplier();
            final Vec3 vec3 = this.entity.getLook(1.0f);
            final double dx = vec3.xCoord * d8;
            final double dz = vec3.zCoord * d8;
            this.entity.getEntityAttribute(SharedMonsterAttributes.attackDamage).getAttributeValue();
            this.entity.getKnockbackAmount();
            final List<?> list11 = this.entity.worldObj.getEntitiesWithinAABBExcludingEntity(this.entity, this.entity.boundingBox.expand(32.0, 4.0, 32.0).offset(dx, -2.0, dz));
            if (list11 != null && !list11.isEmpty()) {
                for (Object o : list11) {
                    final Entity entity1 = (Entity) o;
                    if (this.entity.canAttackClass(entity1.getClass())) {
                        this.entity.attackEntityAsMob(entity1);
                        entity1.addVelocity(-MathHelper.sin(this.entity.rotationYawHead * 3.1415927f / 180.0f) * 3.0f, 0.0, MathHelper.cos(this.entity.rotationYawHead * 3.1415927f / 180.0f) * 3.0f);
                    }
                }
            }
            this.entity.playSound("thetitans:titanSlam", 20.0f, 1.0f);
            this.entity.playSound("thetitans:titanStep", 20.0f, 1.0f);
            this.entity.playSound("thetitans:titanStep", 20.0f, 1.0f);
            this.entity.playSound("thetitans:titanStep", 20.0f, 1.0f);
            this.entity.playSound("thetitans:titanStep", 20.0f, 1.0f);
        }
    }
}
