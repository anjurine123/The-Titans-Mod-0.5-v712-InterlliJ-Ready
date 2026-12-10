// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.zombietitan;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EntityZombieTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationZombieTitan7DownwardSlash extends AIAnimation
{
    private final EntityZombieTitan entity;
    
    public AnimationZombieTitan7DownwardSlash(final EntityZombieTitan test) {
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
        return 230;
    }
    
    @Override
    public boolean continueExecuting() {
        return this.entity.getAnimTick() <= this.getDuration() && !this.entity.isStunned && this.entity.isArmed() && super.continueExecuting();
    }
    
    public void updateTask() {
        final EntityZombieTitan entity = this.entity;
        final EntityZombieTitan entity2 = this.entity;
        final float rotationYawHead = this.entity.rotationYawHead;
        entity2.rotationYaw = rotationYawHead;
        entity.renderYawOffset = rotationYawHead;
        if (this.entity.getAnimTick() < 10 && this.entity.getAttackTarget() != null) {
            this.entity.getLookHelper().setLookPositionWithEntity(this.entity.getAttackTarget(), 180.0f, 40.0f);
        }
        if (this.entity.getAnimTick() == 120) {
            this.entity.shakeNearbyPlayerCameras(10.0);
            for (int r = 0; r <= 10; ++r) {
                this.entity.doAreaAttack(this.entity, this.entity.body, (r == 10) ? 50.0 : 0.0, 2.0f + this.entity.getRNG().nextFloat(), 7.0f, 0, 2.25f, 1.25f, 0.1f, false);
            }
            this.entity.playSound("thetitans:titanSlam", 100.0f, 1.0f);
            this.entity.playSound("thetitans:titanPress", 100.0f, 1.0f);
        }
    }
}
