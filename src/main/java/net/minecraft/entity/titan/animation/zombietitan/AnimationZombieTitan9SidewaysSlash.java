// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.zombietitan;

import net.minecraft.util.Vec3;
import java.util.List;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EntityZombieTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationZombieTitan9SidewaysSlash extends AIAnimation
{
    private final EntityZombieTitan entity;
    
    public AnimationZombieTitan9SidewaysSlash(final EntityZombieTitan test) {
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
        return 190;
    }
    
    @Override
    public boolean continueExecuting() {
        return this.entity.getAnimTick() <= this.getDuration() && !this.entity.isStunned && super.continueExecuting();
    }
    
    public void updateTask() {
        if (this.entity.getAnimTick() < 40 && this.entity.getAttackTarget() != null) {
            this.entity.getLookHelper().setLookPositionWithEntity(this.entity.getAttackTarget(), 5.0f, 40.0f);
        }
        if (this.entity.getAnimTick() >= 100 && this.entity.getAnimTick() <= 104) {
            this.entity.doAreaAttack(this.entity, this.entity.body, 0.0, 2.0f + this.entity.getRNG().nextFloat(), this.entity.isArmed() ? 7.0f : 3.0f, 8, this.entity.isArmed() ? 1.75f : 0.375f, 1.0f, 0.125f, false);
            final double d8 = this.entity.isArmed() ? this.entity.getAreaMP(1.75f) : ((double)this.entity.getAreaMP(0.375f));
            final Vec3 vec3 = this.entity.getLook(1.0f);
            final double dx = vec3.xCoord * d8;
            final double dz = vec3.zCoord * d8;
            final float f = (float)this.entity.getAttackValue(this.entity.isArmed() ? 7.0 : 3.0);
            final int i = this.entity.getKnockbackAmount();
            this.entity.collideWithEntities(this.entity.body, this.entity.worldObj.getEntitiesWithinAABBExcludingEntity(this.entity, this.entity.body.boundingBox.expand(this.entity.getAreaMP(1.0f), this.entity.getAreaMP(0.1f), this.entity.getAreaMP(1.0f))));
            final List<?> list11 = this.entity.worldObj.getEntitiesWithinAABBExcludingEntity(this.entity, this.entity.boundingBox.expand(this.entity.getAreaMP(1.0f), this.entity.getAreaMP(0.1f), this.entity.getAreaMP(1.0f)).offset(dx, -this.entity.getAreaMP(0.5f), dz));
            if (list11 != null && !list11.isEmpty()) {
                for (Object o : list11) {
                    final Entity entity1 = (Entity) o;
                    if (this.entity.canAttackClass(entity1.getClass())) {
                        this.entity.attackChoosenEntity(entity1, f, i);
                        if (this.entity.isArmed()) {
                            entity1.playSound("thetitans:slashFlesh", entity1.height, 1.0f);
                        }
                    }
                }
            }
        }
    }
}
