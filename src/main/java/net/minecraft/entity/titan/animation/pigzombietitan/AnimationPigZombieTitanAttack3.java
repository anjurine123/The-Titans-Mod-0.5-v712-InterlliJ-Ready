// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.pigzombietitan;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EntityPigZombieTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationPigZombieTitanAttack3 extends AIAnimation
{
    private final EntityPigZombieTitan entity;
    
    public AnimationPigZombieTitanAttack3(final EntityPigZombieTitan test) {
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
        return this.entity.getAnimTick() <= this.getDuration() && !this.entity.isStunned && this.entity.worldObj.getBlock((int)this.entity.posX, (int)this.entity.posY - 1, (int)this.entity.posZ).getExplosionResistance(this.entity) > 1.5f && super.continueExecuting();
    }
    
    public void updateTask() {
        final EntityPigZombieTitan entity = this.entity;
        final EntityPigZombieTitan entity2 = this.entity;
        final float rotationYawHead = this.entity.rotationYawHead;
        entity2.rotationYaw = rotationYawHead;
        entity.renderYawOffset = rotationYawHead;
        if (this.entity.getAnimTick() == 120) {
            this.entity.shakeNearbyPlayerCameras(10.0);
            this.entity.playSound("thetitans:titanSlam", 100.0f, 1.0f);
            this.entity.playSound("thetitans:titanPress", 100.0f, 1.0f);
            for (int r = 0; r <= 10; ++r) {
                this.entity.doAreaAttack(this.entity, this.entity.body, (r == 10) ? 50.0 : 0.0, 2.0f + this.entity.getRNG().nextFloat(), 9.0f, 0, 2.25f, 1.25f, 0.1f, false);
            }
        }
    }
}
