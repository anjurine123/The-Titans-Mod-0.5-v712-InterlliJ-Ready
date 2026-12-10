// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.pigzombietitan;

import net.minecraft.entity.titan.EntityPigZombieTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationPigZombieTitanDeath extends AIAnimation
{
    private final EntityPigZombieTitan entity;
    
    public AnimationPigZombieTitanDeath(final EntityPigZombieTitan test) {
        super(test);
        this.entity = test;
    }
    
    @Override
    public int getAnimID() {
        return 10;
    }
    
    @Override
    public boolean isAutomatic() {
        return true;
    }
    
    @Override
    public int getDuration() {
        return 2000;
    }
    
    @Override
    public boolean shouldExecute() {
        return this.entity.deathTicks > 0 && !this.entity.isEntityAlive() && super.shouldExecute();
    }
    
    @Override
    public boolean continueExecuting() {
        return this.entity.deathTicks > 0 && !this.entity.isEntityAlive() && super.continueExecuting();
    }
}
