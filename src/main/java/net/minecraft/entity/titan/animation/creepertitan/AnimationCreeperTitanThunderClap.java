// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.creepertitan;

import net.minecraft.util.Vec3;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EntityCreeperTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationCreeperTitanThunderClap extends AIAnimation
{
    private final EntityCreeperTitan entity;
    
    public AnimationCreeperTitanThunderClap(final EntityCreeperTitan test) {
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
        return !this.entity.isStunned && super.continueExecuting();
    }
    
    public void updateTask() {
        if (this.entity.getAnimTick() < 100 && this.entity.getAttackTarget() != null) {
            this.entity.getLookHelper().setLookPositionWithEntity(this.entity.getAttackTarget(), 5.0f, 40.0f);
        }
        if (this.entity.getAnimTick() == 100) {
            if (this.entity.getAttackTarget() != null) {
                this.entity.doLightningAttackToEntity(this.entity.getAttackTarget());
            }
            this.entity.doAreaAttack(this.entity, this.entity.head, 20.0, 2.0f + this.entity.getRNG().nextFloat(), 4.0f, 6, 1.5f, 1.0f, 1.0f, false);
            final double d8 = this.entity.getAreaMP(0.75f);
            final Vec3 vec3 = this.entity.getLook(1.0f);
            final double dx = vec3.xCoord * d8;
            final double dz = vec3.zCoord * d8;
            this.entity.worldObj.newExplosion(this.entity, this.entity.posX + dx, this.entity.posY + 10.0, this.entity.posZ + dz, 3.0f, false, false);
            this.entity.playSound("thetitans:titanStrike", 20.0f, 1.1f);
        }
        if (this.entity.getAnimTick() > 100 && this.entity.getAnimTick() <= 110) {
            this.entity.doAreaAttack(this.entity, this.entity.head, 0.0, 2.0f + this.entity.getRNG().nextFloat(), 4.0f - (this.entity.getAnimTick() - 100) * 0.1f, 1 + (this.entity.getAnimTick() - 100), 1.5f + (this.entity.getAnimTick() - 100) * 0.25f, 1.0f + (this.entity.getAnimTick() - 100) * 0.05f, 1.0f + (this.entity.getAnimTick() - 100) * 0.025f, false);
        }
        if (this.entity.getAnimTick() == 150) {
            this.entity.doAreaAttack(this.entity, this.entity.body, 10.0, 1.0f + this.entity.getRNG().nextFloat(), 8.0f, 1, 0.75f, 2.0f, 0.1f, false);
            this.entity.playSound("thetitans:titanSlam", 20.0f, 1.0f);
            this.entity.playSound("thetitans:groundSmash", 20.0f, 1.0f);
        }
    }
}
