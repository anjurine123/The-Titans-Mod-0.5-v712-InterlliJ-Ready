// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.skeletontitan;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EntitySkeletonTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationSkeletonTitanAttack3 extends AIAnimation
{
    private final EntitySkeletonTitan entity;
    
    public AnimationSkeletonTitanAttack3(final EntitySkeletonTitan test) {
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
        return 260;
    }
    
    @Override
    public boolean continueExecuting() {
        return this.entity.getAnimTick() <= this.getDuration() && !this.entity.isStunned && this.entity.worldObj.getBlock((int)this.entity.posX, (int)this.entity.posY - 1, (int)this.entity.posZ).getExplosionResistance(this.entity) <= 500.0f && super.continueExecuting();
    }
    
    public void updateTask() {
        final EntitySkeletonTitan entity = this.entity;
        final EntitySkeletonTitan entity2 = this.entity;
        final float rotationYawHead = this.entity.rotationYawHead;
        entity2.rotationYaw = rotationYawHead;
        entity.renderYawOffset = rotationYawHead;
        if (this.entity.getAnimTick() < 10 && this.entity.getAttackTarget() != null) {
            this.entity.getLookHelper().setLookPositionWithEntity(this.entity.getAttackTarget(), 180.0f, 40.0f);
        }
        if (this.entity.getAnimTick() == 160 && this.entity.getSkeletonType() == 1) {
            this.entity.playSound("thetitans:swordDrag", 10.0f, 1.0f);
        }
        if (this.entity.getAnimTick() == 90) {
            this.entity.shakeNearbyPlayerCameras(10.0);
            this.entity.playSound("thetitans:titanSlam", 100.0f, 1.0f);
            this.entity.playSound("thetitans:titanPress", 100.0f, 1.0f);
            for (int r = 0; r <= 10; ++r) {
                this.entity.doAreaAttack(this.entity, this.entity.pelvis, (r == 10) ? 50.0 : 0.0, 2.0f + this.entity.getRNG().nextFloat(), (this.entity.getSkeletonType() == 1) ? 11.0f : 2.0f, 0, 2.25f, 1.25f, 0.1f, false);
            }
        }
    }
}
