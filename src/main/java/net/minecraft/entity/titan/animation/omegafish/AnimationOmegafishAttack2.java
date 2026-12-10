// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.omegafish;

import java.util.List;
import net.minecraft.util.Vec3;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EntitySilverfishTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationOmegafishAttack2 extends AIAnimation
{
    private final EntitySilverfishTitan entity;
    
    public AnimationOmegafishAttack2(final EntitySilverfishTitan test) {
        super(test);
        this.entity = test;
    }
    
    @Override
    public int getAnimID() {
        return 5;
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
        if (this.entity.getAttackTarget() != null) {
            this.entity.getLookHelper().setLookPositionWithEntity(this.entity.getAttackTarget(), 5.0f, 40.0f);
        }
        final float f = (float)this.entity.getAttackValue(2.0);
        final int i = this.entity.getKnockbackAmount() * 4;
        if (this.entity.getAnimTick() == 24) {
            this.entity.playSound("thetitans:titanSwing", 10.0f, 1.75f);
            final double d8 = this.entity.getAreaMP(0.5f);
            final Vec3 vec3 = this.entity.getLook(1.0f);
            final double dx = vec3.xCoord * d8;
            final double dy = vec3.yCoord * d8;
            final double dz = vec3.zCoord * d8;
            final List<?> list11 = this.entity.worldObj.getEntitiesWithinAABBExcludingEntity(this.entity, this.entity.boundingBox.expand(1.0, 1.0, 1.0).offset(dx, dy, dz));
            if (list11 != null && !list11.isEmpty()) {
                for (Object o : list11) {
                    final Entity entity1 = (Entity) o;
                    if (this.entity.canAttackClass(entity1.getClass())) {
                        entity1.worldObj.playSoundEffect(this.entity.posX + dx, this.entity.posY + dy, this.entity.posZ + dz, "random.explode", 4.0f, (1.0f + (this.entity.worldObj.rand.nextFloat() - this.entity.worldObj.rand.nextFloat()) * 0.2f) * 0.7f);
                        this.entity.attackChoosenEntity(entity1, f * 2.0f, i);
                        entity1.addVelocity(-MathHelper.sin(this.entity.rotationYawHead * 3.1415927f / 180.0f) * i, i * 0.5, MathHelper.cos(this.entity.rotationYawHead * 3.1415927f / 180.0f) * i);
                    }
                }
            }
        }
        if (this.entity.getAnimTick() == 26) {
            final double d8 = this.entity.getAreaMP(1.0f);
            final Vec3 vec3 = this.entity.getLook(1.0f);
            final double dx = vec3.xCoord * d8;
            final double dy = vec3.yCoord * d8;
            final double dz = vec3.zCoord * d8;
            final List<?> list11 = this.entity.worldObj.getEntitiesWithinAABBExcludingEntity(this.entity, this.entity.boundingBox.expand(1.0, 1.0, 1.0).offset(dx, dy, dz));
            if (list11 != null && !list11.isEmpty()) {
                for (Object o : list11) {
                    final Entity entity1 = (Entity) o;
                    if (this.entity.canAttackClass(entity1.getClass())) {
                        entity1.worldObj.playSoundEffect(this.entity.posX + dx, this.entity.posY + dy, this.entity.posZ + dz, "random.explode", 4.0f, (1.0f + (this.entity.worldObj.rand.nextFloat() - this.entity.worldObj.rand.nextFloat()) * 0.2f) * 0.7f);
                        this.entity.attackChoosenEntity(entity1, f * 2.0f, i);
                        entity1.addVelocity(-MathHelper.sin(this.entity.rotationYawHead * 3.1415927f / 180.0f) * i, i * 0.5, MathHelper.cos(this.entity.rotationYawHead * 3.1415927f / 180.0f) * i);
                    }
                }
            }
        }
        if (this.entity.getAnimTick() == 28) {
            final double d8 = this.entity.getAreaMP(1.5f);
            final Vec3 vec3 = this.entity.getLook(1.0f);
            final double dx = vec3.xCoord * d8;
            final double dy = vec3.yCoord * d8;
            final double dz = vec3.zCoord * d8;
            final List<?> list11 = this.entity.worldObj.getEntitiesWithinAABBExcludingEntity(this.entity, this.entity.boundingBox.expand(1.0, 1.0, 1.0).offset(dx, dy, dz));
            if (list11 != null && !list11.isEmpty()) {
                for (Object o : list11) {
                    final Entity entity1 = (Entity) o;
                    if (this.entity.canAttackClass(entity1.getClass())) {
                        entity1.worldObj.playSoundEffect(this.entity.posX + dx, this.entity.posY + dy, this.entity.posZ + dz, "random.explode", 4.0f, (1.0f + (this.entity.worldObj.rand.nextFloat() - this.entity.worldObj.rand.nextFloat()) * 0.2f) * 0.7f);
                        this.entity.attackChoosenEntity(entity1, f * 2.0f, i);
                        entity1.addVelocity(-MathHelper.sin(this.entity.rotationYawHead * 3.1415927f / 180.0f) * i, i * 0.5, MathHelper.cos(this.entity.rotationYawHead * 3.1415927f / 180.0f) * i);
                    }
                }
            }
        }
        if (this.entity.getAnimTick() == 30) {
            final double d8 = this.entity.getAreaMP(2.0f);
            final Vec3 vec3 = this.entity.getLook(1.0f);
            final double dx = vec3.xCoord * d8;
            final double dy = vec3.yCoord * d8;
            final double dz = vec3.zCoord * d8;
            final List<?> list11 = this.entity.worldObj.getEntitiesWithinAABBExcludingEntity(this.entity, this.entity.boundingBox.expand(1.0, 1.0, 1.0).offset(dx, dy, dz));
            if (list11 != null && !list11.isEmpty()) {
                for (Object o : list11) {
                    final Entity entity1 = (Entity) o;
                    if (this.entity.canAttackClass(entity1.getClass())) {
                        entity1.worldObj.playSoundEffect(this.entity.posX + dx, this.entity.posY + dy, this.entity.posZ + dz, "random.explode", 4.0f, (1.0f + (this.entity.worldObj.rand.nextFloat() - this.entity.worldObj.rand.nextFloat()) * 0.2f) * 0.7f);
                        this.entity.attackChoosenEntity(entity1, f * 2.0f, i);
                        entity1.setFire(20);
                        entity1.addVelocity(-MathHelper.sin(this.entity.rotationYawHead * 3.1415927f / 180.0f) * i, i * 0.5, MathHelper.cos(this.entity.rotationYawHead * 3.1415927f / 180.0f) * i);
                    }
                }
            }
        }
    }
}
