// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan;

import net.minecraft.entity.titan.minion.EntityCaveSpiderMinion;
import java.util.ArrayList;
import com.google.common.collect.Lists;
import net.minecraft.util.DamageSource;
import net.minecraft.world.WorldProviderEnd;
import net.minecraft.theTitans.world.WorldProviderVoid;
import net.minecraft.theTitans.world.WorldProviderNowhere;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.misc.EntityItemBomb;
import net.minecraft.entity.misc.EntityXPBomb;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.StatCollector;
import net.minecraft.entity.EntityList;
import net.minecraft.util.Vec3;
import java.util.Calendar;
import net.minecraft.block.material.Material;
import java.util.List;
import net.minecraft.entity.projectile.EntityPotion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.Potion;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.entity.misc.EntityGammaLightning;
import net.minecraft.theTitans.common.api.DamageSourceExtra;
import net.minecraft.util.MathHelper;
import net.minecraft.init.Blocks;
import net.minecraft.stats.StatBase;
import net.minecraft.theTitans.init.TitansAchievments;
import net.minecraft.theTitans.common.events.EventData;
import thehippomaster.AnimationAPI.AnimationAPI;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.entity.titan.minion.EntitySpiderMinion;
import net.minecraft.entity.projectile.EntityWebShot;
import net.minecraft.entity.deity.IDeity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.titan.ai.EntityAITitanLookIdle;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.titan.ai.EntityAITitanWatchClosest;
import net.minecraft.entity.titan.ai.EntityAITitanWander;
import net.minecraft.entity.titan.animation.spidertitan.AnimationSpiderTitanAttack4;
import net.minecraft.entity.titan.animation.spidertitan.AnimationSpiderTitanSpit;
import net.minecraft.entity.titan.animation.spidertitan.AnimationSpiderTitanAttack1;
import net.minecraft.entity.titan.animation.spidertitan.AnimationSpiderTitanAttack2;
import net.minecraft.entity.titan.animation.spidertitan.AnimationSpiderTitanAntiTitanAttack;
import net.minecraft.entity.titan.animation.spidertitan.AnimationSpiderTitanShootLightning;
import net.minecraft.entity.titan.animation.spidertitan.AnimationSpiderTitanShootWeb;
import net.minecraft.entity.titan.animation.spidertitan.AnimationSpiderTitanStunned;
import net.minecraft.entity.titan.animation.spidertitan.AnimationSpiderTitanAttack3;
import net.minecraft.entity.titan.animation.spidertitan.AnimationSpiderTitanDeath;
import net.minecraft.entity.titan.animation.spidertitan.AnimationSpiderTitanCreation;
import net.minecraft.entity.titan.ai.EntityAINearestTargetTitan;
import net.minecraft.world.World;
import thehippomaster.AnimationAPI.IAnimatedEntity;

public class EntitySpiderTitan extends EntityTitan implements IAnimatedEntity, ITitanHitbox
{
    public int damageToLegs;
    public final EntityTitanPart head;
    public final EntityTitanPart thorax;
    public final EntityTitanPart abdomen;
    public final EntityTitanPart rightlegs;
    public final EntityTitanPart leftlegs;
    
    public EntitySpiderTitan(final World worldIn) {
        super(worldIn);
        this.head = new EntityTitanPart(worldIn, this, "head", 8.0f, 8.0f);
        this.thorax = new EntityTitanPart(worldIn, this, "thorax", 6.0f, 6.0f);
        this.abdomen = new EntityTitanPart(worldIn, this, "abdomen", 12.0f, 8.0f);
        this.rightlegs = new EntityTitanPart(worldIn, this, "rightleg", 12.0f, 8.0f);
        this.leftlegs = new EntityTitanPart(worldIn, this, "leftleg", 12.0f, 8.0f);
        this.partArray.add(this.head);
        this.partArray.add(this.thorax);
        this.partArray.add(this.abdomen);
        this.partArray.add(this.rightlegs);
        this.partArray.add(this.leftlegs);
        this.setSize(1.5f * this.getTitanSizeMultiplier(), 0.85f * this.getTitanSizeMultiplier());
        this.experienceValue = 12000 + this.getExtraPower() * 500;
        this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityIronGolemTitan.class, 0, false));
        this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntitySnowGolemTitan.class, 0, false));
        this.tasks.addTask(1, new AnimationSpiderTitanCreation(this));
        this.tasks.addTask(1, new AnimationSpiderTitanDeath(this));
        this.tasks.addTask(1, new AnimationSpiderTitanAttack3(this));
        this.tasks.addTask(1, new AnimationSpiderTitanStunned(this));
        this.tasks.addTask(1, new AnimationSpiderTitanShootWeb(this));
        this.tasks.addTask(1, new AnimationSpiderTitanShootLightning(this));
        this.tasks.addTask(1, new AnimationSpiderTitanAntiTitanAttack(this));
        this.tasks.addTask(1, new AnimationSpiderTitanAttack2(this));
        this.tasks.addTask(1, new AnimationSpiderTitanAttack1(this));
        this.tasks.addTask(1, new AnimationSpiderTitanSpit(this));
        this.tasks.addTask(1, new AnimationSpiderTitanAttack4(this));
        this.tasks.addTask(6, new EntityAITitanWander(this, 300));
        this.tasks.addTask(7, new EntityAITitanWatchClosest(this, EntityTitanSpirit.class, 128.0f));
        this.tasks.addTask(8, new EntityAITitanWatchClosest(this, EntityTitan.class, 128.0f));
        this.tasks.addTask(9, new EntityAITitanWatchClosest(this, EntityPlayer.class, 64.0f));
        this.tasks.addTask(10, new EntityAITitanLookIdle(this));
    }
    
    @Override
    protected void applyEntityAI() {
        this.targetTasks.addTask(1, new EntityAIHurtByTarget(this, true));
        if (TheTitans.TitansFFAMode) {
            this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IDeity.SpiderTitanSorter));
        }
        else {
            this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IDeity.SearchForAThingToKill));
        }
    }
    
    @Override
    public double getHealthValue() {
        if (this instanceof EntityCaveSpiderTitan) {
            switch (this.getTitanVariant()) {
                case 1: {
                    return super.getHealthValue() * 14.0;
                }
                case 2: {
                    return super.getHealthValue() * 18.0;
                }
                case 3: {
                    return super.getHealthValue() * 16.0;
                }
                case 4: {
                    return super.getHealthValue() * 18.0;
                }
                case 5: {
                    return super.getHealthValue() * 24.0;
                }
                default: {
                    return super.getHealthValue() * 12.0;
                }
            }
        }
        else {
            switch (this.getTitanVariant()) {
                case 1: {
                    return super.getHealthValue() * 18.0;
                }
                case 2: {
                    return super.getHealthValue() * 14.0;
                }
                case 3: {
                    return super.getHealthValue() * 24.0;
                }
                case 4: {
                    return super.getHealthValue() * 32.0;
                }
                default: {
                    return super.getHealthValue() * 16.0;
                }
            }
        }
    }
    
    @Override
    public double getAttackValue(final double baseDamage) {
        if (this instanceof EntityCaveSpiderTitan) {
            switch (this.getTitanVariant()) {
                case 1: {
                    return super.getAttackValue(baseDamage);
                }
                case 2: {
                    return super.getAttackValue(baseDamage);
                }
                case 3: {
                    return super.getAttackValue(baseDamage);
                }
                case 4: {
                    return super.getAttackValue(baseDamage);
                }
                case 5: {
                    return super.getAttackValue(baseDamage);
                }
                default: {
                    return super.getAttackValue(baseDamage);
                }
            }
        }
        else {
            switch (this.getTitanVariant()) {
                case 1: {
                    return super.getAttackValue(baseDamage);
                }
                case 2: {
                    return super.getAttackValue(baseDamage);
                }
                case 3: {
                    return super.getAttackValue(baseDamage);
                }
                case 4: {
                    return super.getAttackValue(baseDamage);
                }
                default: {
                    return super.getAttackValue(baseDamage);
                }
            }
        }
    }
    
    @Override
    public int getNameColor() {
        return 12632256;
    }
    
    @Override
    public boolean isArmored() {
        return this.getTitanHealthD() <= this.getTitanMaxHealthD() / 3.0;
    }
    
    public boolean canAttackClass(final Class p_70686_1_) {
        return p_70686_1_ != this.head.getClass() && p_70686_1_ != this.thorax.getClass() && p_70686_1_ != this.abdomen.getClass() && p_70686_1_ != this.rightlegs.getClass() && p_70686_1_ != this.leftlegs.getClass() && p_70686_1_ != EntityWebShot.class && p_70686_1_ != EntitySpiderMinion.class && (p_70686_1_ == EntityCaveSpiderTitan.class || p_70686_1_ != EntitySpiderTitan.class);
    }
    
    @Override
    public boolean getCanSpawnHere() {
        return this.rand.nextInt(25) == 0 && this.worldObj.difficultySetting != EnumDifficulty.PEACEFUL && this.isValidLightLevel();
    }
    
    @Override
    public int getMinionSpawnRate() {
        return TheTitans.SpiderTitanMinionSpawnrate;
    }
    
    @Override
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(16, (byte) 0);
        this.dataWatcher.addObject(17, (byte)0);
    }
    
    public int getBonusID() {
        return this.dataWatcher.getWatchableObjectByte(17);
    }
    
    public void setBonusID(final int p_70829_1_) {
        this.dataWatcher.updateObject(17, (byte)p_70829_1_);
    }
    
    @Override
    public void readEntityFromNBT(final NBTTagCompound tagCompund) {
        super.readEntityFromNBT(tagCompund);
        if (tagCompund.hasKey("DamageToLegs", 99)) {
            this.damageToLegs = tagCompund.getInteger("DamageToLegs");
        }
        if (tagCompund.hasKey("SpawnedBonusID", 99)) {
            this.setBonusID(tagCompund.getInteger("SpawnedBonusID"));
        }
        this.isStunned = tagCompund.getBoolean("Stunned");
    }
    
    @Override
    public void writeEntityToNBT(final NBTTagCompound tagCompound) {
        super.writeEntityToNBT(tagCompound);
        tagCompound.setInteger("DamageToLegs", this.damageToLegs);
        tagCompound.setInteger("SpawnedBonusID", this.getBonusID());
        tagCompound.setBoolean("Stunned", this.isStunned);
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (!this.worldObj.isRemote) {
            this.setBesideClimbableBlock(this.isCollidedHorizontally);
        }
    }
    
    @Override
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.25);
    }
    
    @Override
    public boolean canBeHurtByPlayer() {
        return this.isStunned && !this.isEntityInvulnerable();
    }
    
    @Override
    public boolean canAttack() {
        return false;
    }
    
    @Override
    public double getMeleeRange() {
        return this.width + 0.25 * this.getTitanSizeMultiplier();
    }
    
    protected String getLivingSound() {
        return (this.isStunned || this.getWaiting() || this.getAnimID() == 13) ? null : "thetitans:titanSpiderLiving";
    }
    
    @Override
    protected String getHurtSound() {
        return "thetitans:titanSpiderGrunt";
    }
    
    @Override
    protected String getDeathSound() {
        return "thetitans:titanSpiderDeath";
    }
    
    @Override
    public boolean attackEntityAsMob(final Entity p_70652_1_) {
        return false;
    }
    
    protected void func_145780_a(final int p_145780_1_, final int p_145780_2_, final int p_145780_3_, final Block p_145780_4_) {
        this.playSound("thetitans:titanStep", 10.0f, 1.5f);
        this.playSound("thetitans:titanStep", 10.0f, 1.5f);
        this.shakeNearbyPlayerCameras(4.0);
        this.shakeNearbyPlayerCameras(4.0);
    }
    
    @Override
    public boolean shouldMove() {
        return !this.isStunned && super.shouldMove();
    }
    
    @Override
    public double getSpeed() {
        switch (this.getTitanVariant()) {
            case 1: {
                return ((this.getBonusID() == 1) ? 0.625 : 0.575) / 4.0;
            }
            case 2: {
                return ((this.getBonusID() == 1) ? 0.55 : 0.525) / 4.0;
            }
            case 3: {
                return ((this.getBonusID() == 1) ? 0.6 : 0.575) / 4.0;
            }
            case 4: {
                return ((this.getBonusID() == 1) ? 0.75 : 0.6) / 4.0;
            }
            default: {
                return ((this.getBonusID() == 1) ? 0.6 : 0.55) / 4.0;
            }
        }
    }
    
    public boolean isInvisible() {
        return this.getBonusID() == 4 || super.isInvisible();
    }
    
    @Override
    public void addAdditionAttackEffects(final Entity damagedEntity) {
        super.addAdditionAttackEffects(damagedEntity);
        if (this.getBonusID() == 2) {
            damagedEntity.playSound("thetitans:titanpunch", 10.0f, 1.0f);
        }
    }
    
    @Override
    public void onLivingUpdate() {
        final Calendar calendar = this.worldObj.getCurrentDate();
        if (!(this instanceof EntityCaveSpiderTitan) && !this.isDead && this.getTitanVariant() != 4 && this.getTitanVariant() != 3 && this.dimension == 0 && ((!this.worldObj.isDaytime() && this.worldObj.getCurrentMoonPhaseFactor() != 1.0f) || (calendar.get(Calendar.MONTH) + 1 == 12 && calendar.get(Calendar.DATE) >= 16 && calendar.get(Calendar.DATE) <= 26))) {
            this.setTitanVariant(3);
        }
        if (!this.isRiding() && !this.getWaiting() && !this.isStunned && this.getAnimID() == 0) {
            this.titanFly(10.0f, 2.0f, 4.0);
        }
        if (this.getWaiting()) {
            AnimationAPI.sendAnimPacket(this, 13);
            final EntityPlayer player = this.worldObj.getClosestPlayerToEntity(this, 24.0);
            if (player != null && EventData.isTitanMode(this.worldObj)) {
                this.setWaiting(false);
                AnimationAPI.sendAnimPacket(this, 13);
                player.triggerAchievement(TitansAchievments.locateTitan);
            }
        }
        else if (this.getAnimID() == 13) {
            this.motionX = 0.0;
            this.motionZ = 0.0;
            if (this.motionY > 0.0) {
                this.motionY = 0.0;
            }
            if (this.getAnimTick() == 1) {
                this.playSound("thetitans:titanBirth", 100.0f, 1.25f);
            }
            if (this.getAnimTick() == 40) {
                this.playSound("thetitans:titanRumble", 10.0f, 1.0f);
            }
            if (this.getAnimTick() == 30) {
                this.playSound("thetitans:titanSpiderLiving", this.getSoundVolume(), 0.8f);
            }
            if (this.getAnimTick() == 130) {
                this.playSound("thetitans:titanFall", this.getSoundVolume(), 1.0f);
            }
            if (this.getAnimTick() == 135 || this.getAnimTick() == 155) {
                this.func_145780_a(0, 0, 0, Blocks.stone);
                this.playSound("thetitans:titanPress", this.getSoundVolume(), 1.0f);
            }
        }
        if (this.getAnimID() == 6 && this.getAnimTick() <= 100 && this.getAnimTick() >= 30 && this.getAnimTick() % 5 == 0 && this.getAttackTarget() != null) {
            this.playSound("mob.wither.shoot", 5.0f, 1.0f);
            final double d8 = 2.0;
            final float xfac = MathHelper.sin(this.renderYawOffset * 3.1415927f / 180.0f);
            final float zfac = MathHelper.cos(this.renderYawOffset * 3.1415927f / 180.0f);
            final double d9 = this.getAttackTarget().posX - (this.posX - xfac * d8);
            final double d10 = this.getAttackTarget().posY - 1.0 - (this.posY + 1.0);
            final double d11 = this.getAttackTarget().posZ - (this.posZ + zfac * d8);
            MathHelper.sqrt_double(d9 * d9 + d11 * d11);
            final EntityWebShot entitysnowball = new EntityWebShot(this.worldObj, this, d9, d10, d11);
            entitysnowball.posX = this.posX - xfac * d8;
            entitysnowball.posY = this.posY + 1.0;
            entitysnowball.posZ = this.posZ + zfac * d8;
            this.worldObj.spawnEntityInWorld(entitysnowball);
        }
        if (this.getAnimID() == 7 && this.getAnimTick() == 68 && this.getAttackTarget() != null) {
            final double d8 = -2.0;
            final Vec3 vec3 = this.getLook(1.0f);
            final double dx = vec3.xCoord * d8;
            final double dz = vec3.zCoord * d8;
            final float f = (float)this.getAttackValue(2.0);
            final int i = this.getKnockbackAmount();
            this.attackChoosenEntity(this.getAttackTarget(), f, i);
            final EntityLivingBase attackTarget = this.getAttackTarget();
            attackTarget.motionY += 2.0;
            this.worldObj.newExplosion(this, this.getAttackTarget().posX, this.getAttackTarget().posY, this.getAttackTarget().posZ, 2.0f, false, false);
            this.worldObj.newExplosion(this, this.posX + dx, this.posY + 8.0, this.posZ + dz, 1.0f, false, false);
            this.getAttackTarget().attackEntityFrom(DamageSourceExtra.lightningBolt, f);
            this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, this.posX + dx, this.posY + 3.0, this.posZ + dz, 0.6f, 0.1f, 0.2f));
            this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, this.getAttackTarget().posX, this.getAttackTarget().posY, this.getAttackTarget().posZ, 0.6f, 0.1f, 0.2f));
            final List<?> list1 = this.worldObj.getEntitiesWithinAABBExcludingEntity(this.getAttackTarget(), this.getAttackTarget().boundingBox.expand(6.0, 3.0, 6.0));
            if (list1 != null && !list1.isEmpty()) {
                for (Object o : list1) {
                    final Entity entity1 = (Entity) o;
                    if (this.canAttackClass(entity1.getClass())) {
                        this.worldObj.newExplosion(this, entity1.posX, entity1.posY, entity1.posZ, 2.0f, false, false);
                        this.attackChoosenEntity(entity1, f, i);
                        entity1.attackEntityFrom(DamageSourceExtra.lightningBolt, f);
                        this.worldObj.addWeatherEffect(new EntityLightningBolt(this.worldObj, entity1.posX, entity1.posY, entity1.posZ));
                    }
                }
            }
        }
        if (!this.worldObj.isRemote && this.getAnimID() == 2 && this.getAttackTarget() != null) {
            final List<?> list2 = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(64.0, 64.0, 64.0));
            if (list2 != null && !list2.isEmpty()) {
                for (Object o : list2) {
                    final Entity entity2 = (Entity) o;
                    if (entity2 instanceof EntityLivingBase && this.canAttackClass(entity2.getClass())) {
                        entity2.hurtResistantTime = 0;
                        ((EntityLivingBase) entity2).addPotionEffect(new PotionEffect(Potion.weakness.id, 100, 1));
                    }
                }
            }
        }
        if (!this.worldObj.isRemote && this.getAnimID() == 2 && this.getAnimTick() <= 70 && this.getAnimTick() >= 60 && this.getAttackTarget() != null) {
            this.playSound("mob.wither.shoot", 5.0f, 1.0f);
            this.attackChoosenEntity(this.getAttackTarget(), 25.0f, 0);
            for (int j = 0; j < 300; ++j) {
                final EntityPotion entitypotion = new EntityPotion(this.worldObj, this, (this instanceof EntityCaveSpiderTitan) ? 16484 : ((this.rand.nextInt(10) == 0) ? 16452 : 16490));
                final double d12 = 5.0;
                final float xfac2 = MathHelper.sin(this.renderYawOffset * 3.1415927f / 180.0f);
                final float zfac2 = MathHelper.cos(this.renderYawOffset * 3.1415927f / 180.0f);
                final double d13 = this.getAttackTarget().posX - (this.head.posX - xfac2 * d12);
                final double d14 = this.getAttackTarget().posY - (this.head.posY + 4.0);
                final double d15 = this.getAttackTarget().posZ - (this.head.posZ + zfac2 * d12);
                final float f2 = MathHelper.sqrt_double(d13 * d13 + d15 * d15);
                entitypotion.setThrowableHeading(d13, d14 + f2 * 0.2f, d15, 1.6f, 1.0f + (this.getAnimTick() * 2 - 60));
                entitypotion.posX = this.head.posX - xfac2 * d12;
                entitypotion.posY = this.head.posY + 4.0;
                entitypotion.posZ = this.head.posZ + zfac2 * d12;
                this.worldObj.spawnEntityInWorld(entitypotion);
            }
        }
        if (this.getAnimID() == 7 && this.getAnimTick() == 68) {
            this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, this.posX, this.posY + 3.0, this.posZ, 0.6f, 0.1f, 0.2f));
        }
        final EntityPlayer player = this.worldObj.getClosestPlayerToEntity(this.head, 9.0);
        if (player != null && this.head.posY < player.posY - 7.0) {
            this.rotationYawHead += MathHelper.sin((float)this.ticksExisted) * 40.0f;
            this.rotationPitch -= MathHelper.cos((float)this.ticksExisted) * 40.0f;
        }
        this.meleeTitan = true;
        if (this.getAnimID() == 10) {
            if (this.getAnimTick() == 80 || this.getAnimTick() == 210 || this.getAnimTick() == 250 || this.getAnimTick() == 260) {
                this.shakeNearbyPlayerCameras(10000.0);
                this.playSound("thetitans:titanFall", 20.0f, 1.0f);
                this.playSound("thetitans:distantLargeFall", 10000.0f, 1.0f);
                this.collideWithEntities(this.leftlegs, this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.leftlegs.boundingBox.expand(24.0, 1.0, 24.0)));
                this.collideWithEntities(this.rightlegs, this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.rightlegs.boundingBox.expand(24.0, 1.0, 24.0)));
            }
            if (this.getAnimTick() == 420) {
                this.isStunned = false;
                System.out.print("Done \n");
                this.setStamina(this.getMaxStamina());
            }
            else {
                this.setAttackTarget(null);
            }
        }
        if (this.getAnimID() == 8) {
            if (this.getAnimTick() == 58) {
                this.playSound("thetitans:largeFall", 8.0f, 0.9f);
                this.playSound("thetitans:titanFall", 10.0f, 1.0f);
            }
            if (this.getAnimTick() == 60) {
                this.playSound("thetitans:distantLargeFall", 10000.0f, 1.0f);
            }
            if (this.getAnimTick() == 420) {
                this.isStunned = false;
            }
            else {
                this.setAttackTarget(null);
            }
        }
        if (this.isStunned) {
            this.setAttackTarget(null);
            AnimationAPI.sendAnimPacket(this, 8);
        }
        if (this.ticksExisted > 5) {
            for (final EntityTitanPart part : this.partArray) {
                if (this.getBonusID() > 0) {
                    double red = 0.4862745098039216;
                    double green = 0.6862745098039216;
                    double blue = 0.7764705882352941;
                    if (this.getBonusID() == 2) {
                        red = 0.5764705882352941;
                        green = 0.1411764705882353;
                        blue = 0.1372549019607843;
                    }
                    if (this.getBonusID() == 3) {
                        red = 0.803921568627451;
                        green = 0.3607843137254902;
                        blue = 0.6705882352941176;
                    }
                    if (this.getBonusID() == 4) {
                        red = 0.4980392156862745;
                        green = 0.5137254901960784;
                        blue = 0.5764705882352941;
                    }
                    for (int i4 = 0; i4 < 50; ++i4) {
                        this.worldObj.spawnParticle("mobSpell", part.posX + (this.rand.nextDouble() - 0.5) * part.width, part.posY + this.rand.nextDouble() * part.height, part.posZ + (this.rand.nextDouble() - 0.5) * part.width, red, green, blue);
                    }
                }
            }
        }
        if (this.isStunned || this.deathTicks > 0) {
            this.motionX *= 0.0;
            this.motionZ *= 0.0;
        }
        if (!AnimationAPI.isEffectiveClient() && this.getAttackTarget() != null && !this.isStunned && this.getAnimID() == 0) {
            final double d16 = this.getDistanceToEntity(this.getAttackTarget());
            if (d16 < this.getMeleeRange()) {
                if (this.getAnimID() == 0) {
                    switch (this.rand.nextInt(4)) {
                        case 0: {
                            AnimationAPI.sendAnimPacket(this, 3);
                            this.setAnimID(3);
                            break;
                        }
                        case 1: {
                            if (this.getAttackTarget().height >= this.height + 2.0f || this.posY + this.getEyeHeight() < this.getAttackTarget().posY + this.getAttackTarget().getEyeHeight()) {
                                AnimationAPI.sendAnimPacket(this, 1);
                                this.setAnimID(1);
                                break;
                            }
                            AnimationAPI.sendAnimPacket(this, 9);
                            this.setAnimID(9);
                            break;
                        }
                        case 3: {
                            AnimationAPI.sendAnimPacket(this, 4);
                            this.setAnimID(4);
                            break;
                        }
                        default: {
                            if (this.getAttackTarget().height >= this.height + 2.0f || this.posY + this.getEyeHeight() < this.getAttackTarget().posY + this.getAttackTarget().getEyeHeight()) {
                                AnimationAPI.sendAnimPacket(this, 1);
                                this.setAnimID(1);
                                break;
                            }
                            AnimationAPI.sendAnimPacket(this, 5);
                            this.setAnimID(5);
                            break;
                        }
                    }
                }
            }
            else if (this.getAnimID() == 0 && this.getRNG().nextInt(100) == 0) {
                switch (this.rand.nextInt(3)) {
                    case 0: {
                        AnimationAPI.sendAnimPacket(this, 2);
                        this.setAnimID(2);
                        break;
                    }
                    case 1: {
                        AnimationAPI.sendAnimPacket(this, 7);
                        this.setAnimID(7);
                        break;
                    }
                    case 2: {
                        AnimationAPI.sendAnimPacket(this, 6);
                        this.setAnimID(6);
                        break;
                    }
                }
            }
        }
        if (this.rand.nextInt(100) == 0 && this.getAttackTarget() != null && !this.isStunned && this.onGround && this.getAnimID() == 0) {
            this.faceEntity(this.getAttackTarget(), 180.0f, 180.0f);
            final double d17 = this.getAttackTarget().posX - this.posX;
            final double d18 = this.getAttackTarget().posZ - this.posZ;
            final float f3 = MathHelper.sqrt_double(d17 * d17 + d18 * d18);
            final double hor = 2.0;
            final double ver = 2.0;
            this.motionX = d17 / f3 * hor * hor + this.motionX * hor;
            this.motionZ = d18 / f3 * hor * hor + this.motionZ * hor;
            this.motionY = ver;
            this.collideWithEntities(this.rightlegs, this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.rightlegs.boundingBox.expand(6.0, 6.0, 6.0)));
            this.collideWithEntities(this.leftlegs, this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.leftlegs.boundingBox.expand(6.0, 6.0, 6.0)));
            if (this.getDistanceToEntity(this.getAttackTarget()) < 50.0) {
                final float f4 = (float)this.getAttackValue(2.0);
                final int k = this.getKnockbackAmount() * 2;
                this.attackChoosenEntity(this.getAttackTarget(), f4, k);
            }
        }
        if (this.getAttackTarget() != null && this.rand.nextInt(60) == 0 && this.canEntityBeSeen(this.getAttackTarget())) {
            final int l = MathHelper.floor_double(this.getAttackTarget().posX + this.rand.nextDouble() * 2.0);
            final int m = MathHelper.floor_double(this.getAttackTarget().posY + this.rand.nextDouble() * 2.0);
            final int k2 = MathHelper.floor_double(this.getAttackTarget().posZ + this.rand.nextDouble() * 2.0);
            final Block block1 = this.worldObj.getBlock(l, m, k2);
            if (block1.getMaterial() == Material.air && this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing")) {
                this.worldObj.setBlock(l, m, k2, Blocks.web);
            }
            else {
                this.getAttackTarget().addPotionEffect(new PotionEffect(Potion.moveSlowdown.id, 100, 2));
            }
        }
        if (this.getBonusID() > 4) {
            this.setBonusID(4);
        }
        if (this.getBonusID() < 0 || this instanceof EntityCaveSpiderTitan) {
            this.setBonusID(0);
        }
        super.onLivingUpdate();
    }
    
    @Override
    protected void onHitboxUpdate() {
        if (this.ticksExisted > 5) {
            this.setSize(1.5f * this.getTitanSizeMultiplier(), 0.85f * this.getTitanSizeMultiplier());
            final EntityTitanPart abdomen = this.abdomen;
            final EntityTitanPart rightlegs = this.rightlegs;
            final EntityTitanPart leftlegs = this.leftlegs;
            final float width = 0.75f * this.getTitanSizeMultiplier();
            leftlegs.width = width;
            rightlegs.width = width;
            abdomen.width = width;
            final EntityTitanPart abdomen2 = this.abdomen;
            final EntityTitanPart rightlegs2 = this.rightlegs;
            final EntityTitanPart leftlegs2 = this.leftlegs;
            final EntityTitanPart head = this.head;
            final EntityTitanPart head2 = this.head;
            final float height = 0.5f * this.getTitanSizeMultiplier();
            head2.width = height;
            head.height = height;
            leftlegs2.height = height;
            rightlegs2.height = height;
            abdomen2.height = height;
            final EntityTitanPart thorax = this.thorax;
            final EntityTitanPart thorax2 = this.thorax;
            final float n = 0.375f * this.getTitanSizeMultiplier();
            thorax2.width = n;
            thorax.height = n;
            final float f = this.renderYawOffset * 3.1415927f / 180.0f;
            final float f2 = MathHelper.sin(f);
            final float f3 = MathHelper.cos(f);
            this.head.setLocationAndAngles(this.posX - MathHelper.sin(this.rotationYawHead * 3.1415927f / 180.0f) * (0.25f * this.width), this.posY + 0.35714287f * this.height - MathHelper.sin(this.rotationPitch * 3.1415927f / 180.0f) * (0.2857143f * this.height), this.posZ + MathHelper.cos(this.rotationYawHead * 3.1415927f / 180.0f) * (0.25f * this.width), 0.0f, 0.0f);
            this.thorax.setLocationAndAngles(this.posX, this.posY + 0.44642857f * this.height, this.posZ, 0.0f, 0.0f);
            this.abdomen.setLocationAndAngles(this.posX + f2 * (0.32142857f * this.width), this.posY + 0.35714287f * this.height, this.posZ - f3 * (0.32142857f * this.width), 0.0f, 0.0f);
            this.rightlegs.setLocationAndAngles(this.posX + f3 * (0.35714287f * this.width), this.posY, this.posZ + f2 * (0.35714287f * this.width), 0.0f, 0.0f);
            this.leftlegs.setLocationAndAngles(this.posX - f3 * (0.35714287f * this.width), this.posY, this.posZ - f2 * (0.35714287f * this.width), 0.0f, 0.0f);
        }
        super.onHitboxUpdate();
    }
    
    public String getCommandSenderName() {
        return StatCollector.translateToLocal("entity." + EntityList.getEntityString(this) + "." + this.getTitanVariant() + ".name");
    }
    
    protected Item getDropItem() {
        return Items.string;
    }
    
    protected void dropFewItems(final boolean p_70628_1_, final int p_70628_2_) {
        if (this.deathTicks > 0) {
            for (int x = 0; x < 8; ++x) {
                final EntityXPBomb entitylargefireball = new EntityXPBomb(this.worldObj, this.posX, this.posY + 4.0, this.posZ);
                entitylargefireball.setPosition(this.posX, this.posY + 4.0, this.posZ);
                ++entitylargefireball.motionY;
                entitylargefireball.setXPCount((this instanceof EntityCaveSpiderTitan) ? 3000 : 4000);
                this.worldObj.spawnEntityInWorld(entitylargefireball);
            }
            for (int x = 0; x < 8; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Items.string));
                itembomb.setItemCount(32 + this.rand.nextInt(32 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 2; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Items.coal));
                itembomb.setItemCount(32 + this.rand.nextInt(32 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 1; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Items.emerald));
                itembomb.setItemCount(8 + this.rand.nextInt(8 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 1; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Items.diamond));
                itembomb.setItemCount(8 + this.rand.nextInt(8 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 2; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Items.iron_ingot));
                itembomb.setItemCount(24 + this.rand.nextInt(24 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 2; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Blocks.web));
                itembomb.setItemCount(12 + this.rand.nextInt(12 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 2; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Blocks.mossy_cobblestone));
                itembomb.setItemCount(12 + this.rand.nextInt(12 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 3; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Items.leather));
                itembomb.setItemCount(12 + this.rand.nextInt(12 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 2; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Items.spider_eye));
                itembomb.setItemCount(32 + this.rand.nextInt(32 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 2; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Items.fermented_spider_eye));
                itembomb.setItemCount(12 + this.rand.nextInt(12 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            if (this.rand.nextInt(2) == 0 || this.rand.nextInt(1 + p_70628_2_) > 0) {
                for (int x = 0; x < 1; ++x) {
                    final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                    itembomb.setEntityItemStack(new ItemStack(TitanItems.harcadiumNugget));
                    itembomb.setItemCount(1 + this.rand.nextInt(3 + p_70628_2_) + p_70628_2_);
                    this.worldObj.spawnEntityInWorld(itembomb);
                }
            }
        }
    }
    
    public boolean isOnLadder() {
        return this.isBesideClimbableBlock();
    }
    
    @Override
    public void setInWeb() {
    }
    
    @Override
    public boolean isPotionApplicable(final PotionEffect p_70687_1_) {
        return p_70687_1_.getPotionID() != Potion.poison.id && super.isPotionApplicable(p_70687_1_);
    }
    
    public boolean isBesideClimbableBlock() {
        return (this.dataWatcher.getWatchableObjectByte(16) & 0x1) != 0x0;
    }
    
    public void setBesideClimbableBlock(final boolean p_70839_1_) {
        byte b0 = this.dataWatcher.getWatchableObjectByte(16);
        if (p_70839_1_) {
            b0 |= 0x1;
        }
        else {
            b0 &= 0xFFFFFFFE;
        }
        this.dataWatcher.updateObject(16, b0);
    }
    
    @Override
    public IEntityLivingData onSpawnWithEgg(final IEntityLivingData p_180482_2_) {
        final IEntityLivingData p_180482_2_2 = super.onSpawnWithEgg(p_180482_2_);
        this.setWaiting(true);
        if (this.worldObj.rand.nextInt(10) == 0) {
            this.setBonusID(this.rand.nextInt(5));
        }
        if (this.worldObj.provider instanceof WorldProviderNowhere || this.worldObj.provider instanceof WorldProviderVoid || this.worldObj.provider instanceof WorldProviderEnd) {
            this.setTitanVariant((this instanceof EntityCaveSpiderTitan) ? 5 : 4);
        }
        return p_180482_2_2;
    }
    
    public float getEyeHeight() {
        return 0.74285716f * this.height;
    }
    
    @Override
    protected void updateAITasks() {
        if (this.getBonusID() == 3) {
            this.heal(2.0f);
            for (int u = 0; u < 1 + this.rand.nextInt(10); ++u) {
                this.heal(2.0f);
            }
        }
        super.updateAITasks();
    }
    
    @Override
    public StatBase getAchievement() {
        if (this instanceof EntityCaveSpiderTitan) {
            return TitansAchievments.cavespidertitan;
        }
        if (this.riddenByEntity != null && this.riddenByEntity instanceof EntitySkeletonTitan) {
            return TitansAchievments.spiderjockeytitan;
        }
        return TitansAchievments.spidertitan;
    }
    
    @Override
    protected void onTitanDeathUpdate() {
        this.dataWatcher.updateObject(6, MathHelper.clamp_float(this.getTitanHealth(), 0.0f, this.getMaxHealth()));
        if (this.getTitanHealth() <= 0.0f) {
            ++this.deathTicks;
            AnimationAPI.sendAnimPacket(this, 10);
            this.setAnimID(10);
            this.setTitanHealth(0.0);
        }
        else {
            this.attackEntityFrom(DamageSource.outOfWorld, 25.0f);
            this.setTitanHealth(this.getTitanHealth());
            this.setHealth(this.getTitanHealth());
            this.deathTicks = 0;
            if (this.getAnimID() == 10) {
                this.setAnimID(0);
            }
        }
        this.motionX *= 0.0;
        this.motionZ *= 0.0;
        this.setAttackTarget(null);
        this.setTitanHealth(0.0);
        this.setHealth(0.0f);
        if (this.deathTicks == 1 && !this.worldObj.isRemote) {
            this.playSound(this.getDeathSound(), this.getSoundVolume(), this.getSoundPitch());
            final ArrayList<?> listp = Lists.newArrayList(this.worldObj.playerEntities);
            if (!listp.isEmpty()) {
                for (Object o : listp) {
                    final Entity entity = (Entity) o;
                    if (entity != null && entity instanceof EntityPlayer) {
                        ((EntityPlayer) entity).triggerAchievement(this.getAchievement());
                    }
                }
            }
        }
        if (this.deathTicks == 1) {
            this.setAnimTick(1);
        }
        if (this.deathTicks >= 800) {
            final float f = (this.rand.nextFloat() - 0.5f) * this.getAreaMP(2.25f);
            final float f2 = (this.rand.nextFloat() - 0.5f) * this.getAreaMP(0.5f);
            final float f3 = (this.rand.nextFloat() - 0.5f) * this.getAreaMP(2.25f);
            this.worldObj.spawnParticle("hugeexplosion", this.posX + f, this.posY + 2.0 + f2, this.posZ + f3, 0.0, 0.0, 0.0);
            if (this.getTitanSizeMultiplier() <= 1.0f) {
                this.setDead();
            }
        }
    }
    
    @Override
    protected void inactDeathAction() {
        if (!this.worldObj.isRemote) {
            this.playSound("mob.spider.death", this.getSoundVolume(), this.getSoundPitch());
            if (this.worldObj.getGameRules().getGameRuleBooleanValue("doMobLoot")) {
                this.dropFewItems(true, 0);
                this.dropEquipment(true, 0);
                this.dropRareDrop(1);
            }
            final EntityTitanSpirit entitytitan = new EntityTitanSpirit(this.worldObj);
            entitytitan.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, 0.0f);
            this.worldObj.spawnEntityInWorld(entitytitan);
            entitytitan.setVesselHunting(false);
            entitytitan.setSpiritType((this instanceof EntityCaveSpiderTitan) ? 2 : 3);
            entitytitan.setSubType(this.getTitanVariant());
        }
    }
    
    public boolean canBeCollidedWith() {
        return false;
    }
    
    @Override
    public boolean attackEntityFrom(final DamageSource source, final float amount) {
        if (this.isEntityInvulnerable()) {
            return false;
        }
        Label_0071: {
            if (this instanceof EntityCaveSpiderTitan) {
                if (!(source.getEntity() instanceof EntityCaveSpiderMinion)) {
                    if (!(source.getEntity() instanceof EntityCaveSpiderTitan)) {
                        break Label_0071;
                    }
                }
            }
            else if (!(source.getEntity() instanceof EntitySpiderMinion) && (!(source.getEntity() instanceof EntitySpiderTitan) || source.getEntity() instanceof EntityCaveSpiderTitan)) {
                break Label_0071;
            }
            return false;
        }
        final Entity entity = source.getEntity();
        if (entity instanceof EntityLivingBase && !this.isEntityInvulnerable() && amount > 25.0f) {
            final List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(256.0, 256.0, 256.0));
            for (Object o : list) {
                final Entity entity2 = (Entity) o;
                if (entity2.getClass() == EntitySpiderTitan.class) {
                    final EntitySpiderTitan entitypigzombie = (EntitySpiderTitan) entity2;
                    entitypigzombie.setAttackTarget((EntityLivingBase) entity);
                    entitypigzombie.setRevengeTarget((EntityLivingBase) entity);
                }
                this.setAttackTarget((EntityLivingBase) entity);
                this.setRevengeTarget((EntityLivingBase) entity);
            }
        }
        return super.attackEntityFrom(source, amount);
    }
    
    @Override
    public boolean attackEntityFromPart(final EntityTitanPart p_70965_1_, final DamageSource source, float amount) {
        if (p_70965_1_ == this.head) {
            amount *= 2.0f;
        }
        if (source.getEntity() != null && source.getEntity() instanceof EntityPlayer && source.canHarmInCreative() && this.damageToLegs < 8 && !this.isStunned && (p_70965_1_ == this.leftlegs || p_70965_1_ == this.rightlegs)) {
            this.attackEntityFrom(new DamageSource("other").setDamageBypassesArmor().setDamageIsAbsolute(), 100.0f);
            this.setAttackTarget((EntityLivingBase)source.getEntity());
            this.setRevengeTarget((EntityLivingBase)source.getEntity());
            this.setStamina(this.getStamina() - this.getMaxStamina() / 100.0f);
            if (this.getStamina() <= 0.0) {
                this.playSound(this.getDeathSound(), this.getSoundVolume(), this.getSoundPitch());
            }
        }
        this.func_82195_e(source, amount);
        return true;
    }
    
    protected boolean func_82195_e(final DamageSource p_82195_1_, final float p_82195_2_) {
        return this.attackEntityFrom(p_82195_1_, p_82195_2_);
    }
    
    public World func_82194_d() {
        return this.worldObj;
    }
    
    @Override
    protected String getMinion() {
        return (this instanceof EntityCaveSpiderTitan) ? "thetitans.CaveSpiderMinion" : "thetitans.SpiderMinion";
    }
    
    @Override
    protected double cap() {
        return super.cap();
    }
    
    @Override
    protected int recoveryTime() {
        return 660;
    }
}
