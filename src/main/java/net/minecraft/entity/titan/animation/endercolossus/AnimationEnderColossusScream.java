// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.endercolossus;

import net.minecraft.world.storage.WorldInfo;
import net.minecraft.world.WorldServer;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.Potion;
import java.util.List;
import net.minecraft.server.MinecraftServer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.titan.EntityEnderColossus;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationEnderColossusScream extends AIAnimation
{
    private final EntityEnderColossus entity;
    
    public AnimationEnderColossusScream(final EntityEnderColossus test) {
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
        return 200;
    }
    
    @Override
    public boolean continueExecuting() {
        return this.entity.getAnimTick() <= this.getDuration() && !this.entity.isStunned && super.continueExecuting();
    }
    
    public void updateTask() {
        if (this.entity.getAnimTick() > 200) {
            this.entity.setAttackTarget(null);
        }
        if (this.entity.getAnimTick() < 60 && this.entity.getAttackTarget() != null) {
            this.entity.getLookHelper().setLookPositionWithEntity(this.entity.getAttackTarget(), 5.0f, 40.0f);
        }
        if (this.entity.getAnimTick() > 80) {
            final WorldServer worldserver = MinecraftServer.getServer().worldServers[0];
            final WorldInfo worldinfo = worldserver.getWorldInfo();
            worldinfo.setRainTime(0);
            worldinfo.setThunderTime(0);
            worldinfo.setRaining(false);
            worldinfo.setThundering(false);
            this.entity.setScreaming(false);
            this.entity.collideWithEntities(this.entity.body, this.entity.worldObj.getEntitiesWithinAABBExcludingEntity(this.entity, this.entity.body.boundingBox.expand(16.0, 8.0, 16.0)));
            final List<?> list11 = this.entity.worldObj.getEntitiesWithinAABBExcludingEntity(this.entity, this.entity.boundingBox.expand(this.entity.getTitanSizeMultiplier() * 16.0, this.entity.getTitanSizeMultiplier() * 16.0, this.entity.getTitanSizeMultiplier() * 16.0));
            if (list11 != null && !list11.isEmpty()) {
                for (Object o : list11) {
                    final Entity entity1 = (Entity) o;
                    if (this.entity.canAttackClass(entity1.getClass())) {
                        this.entity.attackChoosenEntity(entity1, (float) this.entity.getAnimTick(), 0);
                        this.entity.attackChoosenEntity(entity1, (float) this.entity.getAnimTick(), 0);
                        this.entity.attackChoosenEntity(entity1, (float) this.entity.getAnimTick(), 0);
                        this.entity.attackChoosenEntity(entity1, (float) this.entity.getAttackValue(10.0), 0);
                        entity1.motionX = 0.0;
                        entity1.motionZ = 0.0;
                        ++entity1.rotationPitch;
                        if (entity1 instanceof EntityLivingBase) {
                            ((EntityLivingBase) entity1).addPotionEffect(new PotionEffect(Potion.confusion.id, 400, 1));
                            ((EntityLivingBase) entity1).addPotionEffect(new PotionEffect(Potion.moveSlowdown.id, 400, 99));
                            ((EntityLivingBase) entity1).addPotionEffect(new PotionEffect(Potion.blindness.id, 400, 1));
                        }
                    }
                }
            }
        }
        if (this.entity.getAnimTick() == 80) {
            this.entity.playSound("thetitans:titanEnderColossusScreamLong", Float.MAX_VALUE, 1.0f);
        }
    }
}
