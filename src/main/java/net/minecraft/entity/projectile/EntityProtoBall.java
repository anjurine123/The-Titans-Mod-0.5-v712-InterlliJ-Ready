// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.projectile;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.titan.minion.EntityZombieMinion;
import net.minecraft.entity.titan.minion.EntityGiantZombieBetter;
import net.minecraft.entity.titan.EntityZombieTitan;
import net.minecraft.entity.titan.minion.EntityPigZombieMinion;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.minion.EntityGhastGuard;
import net.minecraft.entity.titan.EntityPigZombieTitan;
import net.minecraft.entity.titan.EntityTitan;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;

public class EntityProtoBall extends EntityThrowable
{
    public EntityProtoBall(final World worldIn) {
        super(worldIn);
        this.setSize(3.0f, 3.0f);
        this.motionY += 0.25;
    }
    
    public EntityProtoBall(final World worldIn, final EntityLivingBase p_i1780_2_) {
        super(worldIn, p_i1780_2_);
        this.setSize(3.0f, 3.0f);
        this.motionY += 0.25;
    }
    
    public EntityProtoBall(final World worldIn, final double p_i1781_2_, final double p_i1781_4_, final double p_i1781_6_) {
        super(worldIn, p_i1781_2_, p_i1781_4_, p_i1781_6_);
        this.setSize(3.0f, 3.0f);
        this.motionY += 0.25;
    }
    
    public void onUpdate() {
        super.onUpdate();
        for (int i = 0; i < 15; ++i) {
            final float f = (this.rand.nextFloat() - 0.5f) * this.width;
            final float f2 = (this.rand.nextFloat() - 0.5f) * this.height;
            final float f3 = (this.rand.nextFloat() - 0.5f) * this.width;
            this.worldObj.spawnParticle("largeexplode", this.posX + f, this.posY + f2, this.posZ + f3, 0.0, 0.0, 0.0);
            this.worldObj.spawnParticle("explode", this.posX + f, this.posY + f2, this.posZ + f3, 0.0, 0.0, 0.0);
            this.worldObj.spawnParticle("fire", this.posX + f, this.posY + f2, this.posZ + f3, 0.0, 0.0, 0.0);
            this.worldObj.spawnParticle("smoke", this.posX + f, this.posY + f2, this.posZ + f3, 0.0, 0.0, 0.0);
            this.worldObj.spawnParticle("lava", this.posX + f, this.posY + f2, this.posZ + f3, 0.0, 0.0, 0.0);
        }
    }
    
    protected void onImpact(final MovingObjectPosition p_70184_1_) {
        if (!this.worldObj.isRemote) {
            if (this.getThrower() != null && this.getThrower() instanceof EntityTitan && p_70184_1_.entityHit != null && p_70184_1_.entityHit instanceof EntityLivingBase) {
                ((EntityTitan)this.getThrower()).attackChoosenEntity(p_70184_1_.entityHit, 75.0f, 2);
            }
            if (this.getThrower() != null && this.getThrower() instanceof EntityPigZombieTitan) {
                if (this.rand.nextInt(5) == 0) {
                    final EntityGhastGuard entitychicken = new EntityGhastGuard(this.worldObj);
                    entitychicken.setLocationAndAngles(this.posX, this.posY, this.posZ, -this.rotationYaw, -this.rotationPitch);
                    this.worldObj.spawnEntityInWorld(entitychicken);
                    entitychicken.onSpawnWithEgg(null);
                    ++entitychicken.motionY;
                    final boolean flag = this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing");
                    this.worldObj.newExplosion(entitychicken, entitychicken.posX, entitychicken.posY + 6.0, entitychicken.posZ, 12.0f, false, flag);
                    entitychicken.master = (EntityLiving)this.getThrower();
                }
                else {
                    switch (this.rand.nextInt(4)) {
                        case 0: {
                            for (int l1 = 0; l1 <= 5; ++l1) {
                                final EntityPigZombieMinion entitychicken2 = new EntityPigZombieMinion(this.worldObj);
                                entitychicken2.setLocationAndAngles(this.posX, this.posY, this.posZ, -this.rotationYaw, -this.rotationPitch);
                                this.worldObj.spawnEntityInWorld(entitychicken2);
                                entitychicken2.onSpawnWithEgg(null);
                                entitychicken2.setMinionType(3);
                                final boolean flag2 = this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing");
                                this.worldObj.newExplosion(entitychicken2, entitychicken2.posX, entitychicken2.posY + 2.0, entitychicken2.posZ, 6.0f, false, flag2);
                                entitychicken2.master = (EntityLiving)this.getThrower();
                            }
                            break;
                        }
                        case 1: {
                            for (int l1 = 0; l1 <= 10; ++l1) {
                                final EntityPigZombieMinion entitychicken2 = new EntityPigZombieMinion(this.worldObj);
                                entitychicken2.setLocationAndAngles(this.posX, this.posY, this.posZ, -this.rotationYaw, -this.rotationPitch);
                                this.worldObj.spawnEntityInWorld(entitychicken2);
                                entitychicken2.onSpawnWithEgg(null);
                                entitychicken2.setMinionType(2);
                                final boolean flag2 = this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing");
                                this.worldObj.newExplosion(entitychicken2, entitychicken2.posX, entitychicken2.posY + 2.0, entitychicken2.posZ, 4.0f, false, flag2);
                                entitychicken2.master = (EntityLiving)this.getThrower();
                            }
                            break;
                        }
                        case 2: {
                            for (int l1 = 0; l1 <= 20; ++l1) {
                                final EntityPigZombieMinion entitychicken2 = new EntityPigZombieMinion(this.worldObj);
                                entitychicken2.setLocationAndAngles(this.posX, this.posY, this.posZ, -this.rotationYaw, -this.rotationPitch);
                                this.worldObj.spawnEntityInWorld(entitychicken2);
                                entitychicken2.onSpawnWithEgg(null);
                                entitychicken2.setMinionType(1);
                                final boolean flag2 = this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing");
                                this.worldObj.newExplosion(entitychicken2, entitychicken2.posX, entitychicken2.posY + 2.0, entitychicken2.posZ, 3.0f, false, flag2);
                                entitychicken2.master = (EntityLiving)this.getThrower();
                            }
                            break;
                        }
                        case 3: {
                            for (int l1 = 0; l1 <= 40; ++l1) {
                                final EntityPigZombieMinion entitychicken2 = new EntityPigZombieMinion(this.worldObj);
                                entitychicken2.setLocationAndAngles(this.posX, this.posY, this.posZ, -this.rotationYaw, -this.rotationPitch);
                                this.worldObj.spawnEntityInWorld(entitychicken2);
                                entitychicken2.onSpawnWithEgg(null);
                                entitychicken2.setMinionType(0);
                                final boolean flag2 = this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing");
                                this.worldObj.newExplosion(entitychicken2, entitychicken2.posX, entitychicken2.posY + 2.0, entitychicken2.posZ, 2.0f, false, flag2);
                                entitychicken2.master = (EntityLiving)this.getThrower();
                            }
                            break;
                        }
                    }
                }
            }
            if (this.getThrower() != null && this.getThrower() instanceof EntityZombieTitan) {
                if (this.rand.nextInt(5) == 0) {
                    final EntityGiantZombieBetter entitychicken3 = new EntityGiantZombieBetter(this.worldObj);
                    entitychicken3.setLocationAndAngles(this.posX, this.posY, this.posZ, -this.rotationYaw, -this.rotationPitch);
                    this.worldObj.spawnEntityInWorld(entitychicken3);
                    entitychicken3.onSpawnWithEgg(null);
                    final boolean flag = this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing");
                    this.worldObj.newExplosion(entitychicken3, entitychicken3.posX, entitychicken3.posY + 6.0, entitychicken3.posZ, 12.0f, false, flag);
                    entitychicken3.master = (EntityLiving)this.getThrower();
                }
                else {
                    switch (this.rand.nextInt(4)) {
                        case 0: {
                            for (int l1 = 0; l1 <= 5; ++l1) {
                                final EntityZombieMinion entitychicken4 = new EntityZombieMinion(this.worldObj);
                                entitychicken4.setLocationAndAngles(this.posX, this.posY, this.posZ, -this.rotationYaw, -this.rotationPitch);
                                this.worldObj.spawnEntityInWorld(entitychicken4);
                                entitychicken4.onSpawnWithEgg(null);
                                entitychicken4.setMinionType(3);
                                final boolean flag2 = this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing");
                                this.worldObj.newExplosion(entitychicken4, entitychicken4.posX, entitychicken4.posY + 2.0, entitychicken4.posZ, 6.0f, false, flag2);
                                entitychicken4.master = (EntityLiving)this.getThrower();
                            }
                            break;
                        }
                        case 1: {
                            for (int l1 = 0; l1 <= 10; ++l1) {
                                final EntityZombieMinion entitychicken4 = new EntityZombieMinion(this.worldObj);
                                entitychicken4.setLocationAndAngles(this.posX, this.posY, this.posZ, -this.rotationYaw, -this.rotationPitch);
                                this.worldObj.spawnEntityInWorld(entitychicken4);
                                entitychicken4.onSpawnWithEgg(null);
                                entitychicken4.setMinionType(2);
                                final boolean flag2 = this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing");
                                this.worldObj.newExplosion(entitychicken4, entitychicken4.posX, entitychicken4.posY + 2.0, entitychicken4.posZ, 4.0f, false, flag2);
                                entitychicken4.master = (EntityLiving)this.getThrower();
                            }
                            break;
                        }
                        case 2: {
                            for (int l1 = 0; l1 <= 20; ++l1) {
                                final EntityZombieMinion entitychicken4 = new EntityZombieMinion(this.worldObj);
                                entitychicken4.setLocationAndAngles(this.posX, this.posY, this.posZ, -this.rotationYaw, -this.rotationPitch);
                                this.worldObj.spawnEntityInWorld(entitychicken4);
                                entitychicken4.onSpawnWithEgg(null);
                                entitychicken4.setMinionType(1);
                                final boolean flag2 = this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing");
                                this.worldObj.newExplosion(entitychicken4, entitychicken4.posX, entitychicken4.posY + 2.0, entitychicken4.posZ, 3.0f, false, flag2);
                                entitychicken4.master = (EntityLiving)this.getThrower();
                            }
                            break;
                        }
                        case 3: {
                            for (int l1 = 0; l1 <= 40; ++l1) {
                                final EntityZombieMinion entitychicken4 = new EntityZombieMinion(this.worldObj);
                                entitychicken4.setLocationAndAngles(this.posX, this.posY, this.posZ, -this.rotationYaw, -this.rotationPitch);
                                this.worldObj.spawnEntityInWorld(entitychicken4);
                                entitychicken4.onSpawnWithEgg(null);
                                entitychicken4.setMinionType(0);
                                final boolean flag2 = this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing");
                                this.worldObj.newExplosion(entitychicken4, entitychicken4.posX, entitychicken4.posY + 2.0, entitychicken4.posZ, 2.0f, false, flag2);
                                entitychicken4.master = (EntityLiving)this.getThrower();
                            }
                            break;
                        }
                    }
                }
            }
        }
        this.setDead();
    }
}
