// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.zombietitan;

import net.minecraft.util.DamageSource;
import java.util.List;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.Potion;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EntityZombieTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationZombieTitan11Roar extends AIAnimation
{
    private final EntityZombieTitan entity;
    
    public AnimationZombieTitan11Roar(final EntityZombieTitan test) {
        super(test);
        this.entity = test;
    }
    
    @Override
    public int getAnimID() {
        return 11;
    }
    
    @Override
    public boolean isAutomatic() {
        return true;
    }
    
    @Override
    public int getDuration() {
        return 200;
    }
    
    @Override
    public boolean continueExecuting() {
        return this.entity.getAnimTick() <= this.getDuration() && !this.entity.isStunned && super.continueExecuting();
    }
    
    public void updateTask() {
        if (this.entity.getAnimTick() < 20 && this.entity.getAttackTarget() != null) {
            this.entity.getLookHelper().setLookPositionWithEntity(this.entity.getAttackTarget(), 5.0f, 40.0f);
        }
        if (this.entity.getAnimTick() >= 20) {
            final List<?> list11 = this.entity.worldObj.getEntitiesWithinAABBExcludingEntity(this.entity, this.entity.boundingBox.expand(64.0, 64.0, 64.0));
            if (list11 != null && !list11.isEmpty()) {
                for (Object o : list11) {
                    final Entity entity1 = (Entity) o;
                    if (this.entity.canAttackClass(entity1.getClass())) {
                        entity1.hurtResistantTime = 0;
                    }
                    if (!this.entity.worldObj.isRemote && entity1 instanceof EntityLivingBase && !this.entity.canAttackClass(entity1.getClass())) {
                        ((EntityLivingBase) entity1).addPotionEffect(new PotionEffect(Potion.moveSlowdown.id, 20, 4));
                    }
                }
            }
        }
        if (this.entity.getAnimTick() == 20) {
            this.entity.playSound("thetitans:titanZombieRoar", 1000.0f, 1.0f);
            this.entity.collideWithEntities(this.entity.head, this.entity.worldObj.getEntitiesWithinAABBExcludingEntity(this.entity, this.entity.head.boundingBox.expand(64.0, 64.0, 64.0)));
            final List<?> list11 = this.entity.worldObj.getEntitiesWithinAABBExcludingEntity(this.entity, this.entity.boundingBox.expand(64.0, 64.0, 64.0));
            if (list11 != null && !list11.isEmpty()) {
                for (Object o : list11) {
                    final Entity entity1 = (Entity) o;
                    if (entity1 instanceof EntityLivingBase && this.entity.canAttackClass(entity1.getClass())) {
                        entity1.attackEntityFrom(DamageSource.causeThornsDamage(this.entity), 40.0f);
                        ++entity1.motionY;
                    }
                }
            }
        }
    }
}
