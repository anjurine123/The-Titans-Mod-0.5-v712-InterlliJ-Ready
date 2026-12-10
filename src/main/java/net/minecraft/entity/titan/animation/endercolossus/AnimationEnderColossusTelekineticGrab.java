// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.endercolossus;

import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EntityEnderColossus;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationEnderColossusTelekineticGrab extends AIAnimation
{
    private final EntityEnderColossus entity;
    
    public AnimationEnderColossusTelekineticGrab(final EntityEnderColossus test) {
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
        return 150;
    }
    
    @Override
    public boolean continueExecuting() {
        return this.entity.getAnimTick() <= this.getDuration() && !this.entity.isStunned && super.continueExecuting();
    }
    
    public void updateTask() {
        if (this.entity.getAnimTick() > 150) {
            this.entity.setAttackTarget(null);
        }
        if (this.entity.getAttackTarget() != null) {
            this.entity.getLookHelper().setLookPositionWithEntity(this.entity.getAttackTarget(), 5.0f, 40.0f);
        }
        if (this.entity.getAnimTick() == 60) {
            final float f = (float)this.entity.getAttackValue(1.0);
            final int i = 0;
            this.entity.collideWithEntities(this.entity.body, this.entity.worldObj.getEntitiesWithinAABBExcludingEntity(this.entity, this.entity.body.boundingBox.expand(16.0, 8.0, 16.0)));
            final List<?> list11 = this.entity.worldObj.getEntitiesWithinAABBExcludingEntity(this.entity, this.entity.boundingBox.expand(32.0, 8.0, 32.0));
            if (list11 != null && !list11.isEmpty()) {
                for (Object o : list11) {
                    final Entity entity1 = (Entity) o;
                    if (this.entity.canAttackClass(entity1.getClass())) {
                        entity1.motionY += 2.0f + this.entity.getRNG().nextFloat() + this.entity.getRNG().nextFloat();
                        this.entity.attackChoosenEntity(entity1, f, i);
                    }
                }
            }
            this.entity.playSound("thetitans:titanSlam", 20.0f, 1.0f);
        }
    }
}
