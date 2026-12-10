// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.zombietitan;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.titan.EntityZombieTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationZombieTitan2RebuildSword extends AIAnimation
{
    private final EntityZombieTitan entity;
    
    public AnimationZombieTitan2RebuildSword(final EntityZombieTitan test) {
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
        return 210;
    }
    
    @Override
    public boolean continueExecuting() {
        return this.entity.getAnimTick() <= this.getDuration() && !this.entity.isStunned && super.continueExecuting();
    }
    
    public void updateTask() {
        if (this.entity.getAnimTick() == 160) {
            this.entity.setArmed(true);
            this.entity.playSound("thetitans:titansummonminion", 10.0f, 0.5f);
        }
        if (this.entity.getAnimTick() == 50) {
            this.entity.playSound("thetitans:titanRumble", 10.0f, 1.0f);
            this.entity.playSound("thetitans:titanQuake", 10.0f, 1.0f);
            this.entity.doAreaAttack(this.entity, this.entity.body, 10.0, 1.0f + this.entity.getRNG().nextFloat(), 3.0f, 4, 0.5f, 1.0f, 0.5f, false);
            this.entity.playSound("thetitans:titanStrike", 20.0f, 1.0f);
        }
    }
}
