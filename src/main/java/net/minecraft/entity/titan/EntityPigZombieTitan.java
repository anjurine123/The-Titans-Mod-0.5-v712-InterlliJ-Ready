// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan;

import java.util.ArrayList;
import com.google.common.collect.Lists;
import java.util.Calendar;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.entity.misc.EntityItemBomb;
import net.minecraft.entity.misc.EntityXPBomb;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.entity.projectile.EntityProtoBall;
import net.minecraft.entity.EntityList;
import net.minecraft.util.StatCollector;
import net.minecraft.util.Vec3;
import net.minecraft.entity.projectile.EntitySmallFireball;
import net.minecraft.entity.projectile.EntityTitanFireball;
import net.minecraft.entity.projectile.EntityGhastGuardFireball;
import net.minecraft.entity.misc.EntityGammaLightning;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.util.DamageSource;
import net.minecraft.init.Blocks;
import net.minecraft.stats.StatBase;
import net.minecraft.theTitans.init.TitansAchievments;
import thehippomaster.AnimationAPI.AnimationAPI;
import net.minecraft.theTitans.common.events.EventData;
import net.minecraft.entity.titan.minion.EntityGhastGuard;
import net.minecraft.entity.titan.minion.EntityPigZombieMinion;
import net.minecraft.nbt.NBTTagCompound;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.deity.IDeity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.titan.ai.EntityAITitanLookIdle;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.titan.ai.EntityAITitanWatchClosest;
import net.minecraft.entity.titan.ai.EntityAITitanWander;
import net.minecraft.entity.titan.animation.pigzombietitan.AnimationPigZombieTitanAttack5;
import net.minecraft.entity.titan.animation.pigzombietitan.AnimationPigZombieTitanAttack6;
import net.minecraft.entity.titan.animation.pigzombietitan.AnimationPigZombieTitanAttack1;
import net.minecraft.entity.titan.animation.pigzombietitan.AnimationPigZombieTitanAntiTitanAttack;
import net.minecraft.entity.titan.animation.pigzombietitan.AnimationPigZombieTitanLightningAttack;
import net.minecraft.entity.titan.animation.pigzombietitan.AnimationPigZombieTitanAttack2;
import net.minecraft.entity.titan.animation.pigzombietitan.AnimationPigZombieTitanAttack3;
import net.minecraft.entity.titan.animation.pigzombietitan.AnimationPigZombieTitanStun;
import net.minecraft.entity.titan.animation.pigzombietitan.AnimationPigZombieTitanAttack4;
import net.minecraft.entity.titan.animation.pigzombietitan.AnimationPigZombieTitanDeath;
import net.minecraft.entity.titan.animation.pigzombietitan.AnimationPigZombieTitanRoar;
import net.minecraft.entity.titan.animation.pigzombietitan.AnimationPigZombieTitanRangedAttack;
import net.minecraft.entity.titan.animation.pigzombietitan.AnimationPigZombieTitanCreation;
import net.minecraft.entity.titan.ai.EntityAINearestTargetTitan;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import net.minecraft.world.World;
import thehippomaster.AnimationAPI.IAnimatedEntity;

public class EntityPigZombieTitan extends EntityTitan implements IAnimatedEntity, ITitanHitbox
{
    public boolean isStunned;
    public final EntityTitanPart head;
    public final EntityTitanPart body;
    public final EntityTitanPart rightArm;
    public final EntityTitanPart leftArm;
    public final EntityTitanPart rightLeg;
    public final EntityTitanPart leftLeg;
    
    public EntityPigZombieTitan(final World worldIn) {
        super(worldIn);
        this.head = new EntityTitanPart(worldIn, this, "head", 8.0f, 8.0f);
        this.body = new EntityTitanPart(worldIn, this, "body", 8.0f, 12.0f);
        this.rightArm = new EntityTitanPart(worldIn, this, "rightarm", 4.0f, 4.0f);
        this.leftArm = new EntityTitanPart(worldIn, this, "leftarm", 4.0f, 4.0f);
        this.rightLeg = new EntityTitanPart(worldIn, this, "rightleg", 4.0f, 12.0f);
        this.leftLeg = new EntityTitanPart(worldIn, this, "leftleg", 4.0f, 12.0f);
        this.partArray.add(this.head);
        this.partArray.add(this.body);
        this.partArray.add(this.rightArm);
        this.partArray.add(this.leftArm);
        this.partArray.add(this.rightLeg);
        this.partArray.add(this.leftLeg);
        this.shouldParticlesBeUpward = true;
        this.experienceValue = 100000;
        this.setSize(8.0f, 32.0f);
        this.meleeTitan = true;
        this.setCurrentItemOrArmor(0, new ItemStack(Items.golden_sword));
        this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityIronGolemTitan.class, 0, false));
        this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntitySnowGolemTitan.class, 0, false));
    }
    
    @Override
    protected void applyEntityAI() {
        this.tasks.addTask(1, new AnimationPigZombieTitanCreation(this));
        this.tasks.addTask(1, new AnimationPigZombieTitanRangedAttack(this));
        this.tasks.addTask(1, new AnimationPigZombieTitanRoar(this));
        this.tasks.addTask(1, new AnimationPigZombieTitanDeath(this));
        this.tasks.addTask(1, new AnimationPigZombieTitanAttack4(this));
        this.tasks.addTask(1, new AnimationPigZombieTitanStun(this));
        this.tasks.addTask(1, new AnimationPigZombieTitanAttack3(this));
        this.tasks.addTask(1, new AnimationPigZombieTitanAttack2(this));
        this.tasks.addTask(1, new AnimationPigZombieTitanLightningAttack(this));
        this.tasks.addTask(1, new AnimationPigZombieTitanAntiTitanAttack(this));
        this.tasks.addTask(1, new AnimationPigZombieTitanAttack1(this));
        this.tasks.addTask(1, new AnimationPigZombieTitanAttack6(this));
        this.tasks.addTask(1, new AnimationPigZombieTitanAttack5(this));
        this.tasks.addTask(6, new EntityAITitanWander(this, 300));
        this.tasks.addTask(7, new EntityAITitanWatchClosest(this, EntityTitanSpirit.class, 128.0f));
        this.tasks.addTask(8, new EntityAITitanWatchClosest(this, EntityTitan.class, 128.0f));
        this.tasks.addTask(9, new EntityAITitanWatchClosest(this, EntityPlayer.class, 64.0f));
        this.tasks.addTask(10, new EntityAITitanLookIdle(this));
        this.targetTasks.addTask(1, new EntityAIHurtByTarget(this, true));
        if (TheTitans.TitansFFAMode) {
            this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IDeity.PigZombieTitanSorter));
        }
        else {
            this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IDeity.SearchForAThingToKill));
        }
    }
    
    @Override
    protected void entityInit() {
        super.entityInit();
        this.getDataWatcher().addObject(12, (byte)0);
    }
    
    @Override
    public double getHealthValue() {
        return super.getHealthValue() * 20.0;
    }
    
    @Override
    public int getNameColor() {
        return 12632256;
    }
    
    @Override
    public double getAttackValue(final double baseDamage) {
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
    
    @Override
    public double getSpeed() {
        return this.isChild() ? (0.9 + this.getExtraPower() * 0.001) : (0.6 + this.getExtraPower() * 0.001);
    }
    
    @Override
    public boolean isArmored() {
        return this.getTitanHealthD() <= this.getTitanMaxHealthD() / 8.0;
    }
    
    public boolean isChild() {
        return this.getDataWatcher().getWatchableObjectByte(12) == 1;
    }
    
    @Override
    public float getRenderSizeModifier() {
        return super.getRenderSizeModifier();
    }
    
    @Override
    public int getMinionCap() {
        return (this.getAnimID() == 11 && this.getAnimTick() > 80) ? (super.getMinionCap() * 6) : (super.getMinionCap() * 3);
    }
    
    @Override
    public int getPriestCap() {
        return (this.getAnimID() == 11 && this.getAnimTick() > 80) ? (super.getPriestCap() * 6) : (super.getPriestCap() * 3);
    }
    
    @Override
    public int getZealotCap() {
        return (this.getAnimID() == 11 && this.getAnimTick() > 80) ? (super.getZealotCap() * 6) : (super.getZealotCap() * 3);
    }
    
    @Override
    public int getBishopCap() {
        return (this.getAnimID() == 11 && this.getAnimTick() > 80) ? (super.getBishopCap() * 6) : (super.getBishopCap() * 3);
    }
    
    @Override
    public int getTemplarCap() {
        return (this.getAnimID() == 11 && this.getAnimTick() > 80) ? (super.getTemplarCap() * 6) : (super.getTemplarCap() * 3);
    }
    
    @Override
    public int getGuardianCap() {
        return (this.getAnimID() == 11 && this.getAnimTick() > 80) ? (super.getGuardianCap() * 6) : (super.getGuardianCap() * 3);
    }
    
    protected int getExperiencePoints(final EntityPlayer player) {
        if (this.isChild()) {
            this.experienceValue *= (int)2.5f;
        }
        return super.getExperiencePoints(player);
    }
    
    @Override
    protected void onHitboxUpdate() {
        if (this.ticksExisted > 5) {
            final float f = this.renderYawOffset * 3.1415927f / 180.0f;
            final float f2 = MathHelper.sin(f);
            final float f3 = MathHelper.cos(f);
            if (this.isChild()) {
                this.setSize(0.325f * this.getTitanSizeMultiplier(), this.getTitanSizeMultiplier());
                final EntityTitanPart head = this.head;
                final EntityTitanPart head2 = this.head;
                final float n = 0.375f * this.getTitanSizeMultiplier();
                head2.width = n;
                head.height = n;
                this.body.height = 0.375f * this.getTitanSizeMultiplier();
                this.body.width = 0.25f * this.getTitanSizeMultiplier();
                final EntityTitanPart leftLeg = this.leftLeg;
                final EntityTitanPart rightLeg = this.rightLeg;
                final float n2 = 0.375f * this.getTitanSizeMultiplier();
                rightLeg.height = n2;
                leftLeg.height = n2;
                final EntityTitanPart leftLeg2 = this.leftLeg;
                final EntityTitanPart rightLeg2 = this.rightLeg;
                final float n3 = 0.125f * this.getTitanSizeMultiplier();
                rightLeg2.width = n3;
                leftLeg2.width = n3;
                final EntityTitanPart rightArm = this.rightArm;
                final EntityTitanPart leftArm = this.leftArm;
                final EntityTitanPart rightArm2 = this.rightArm;
                final EntityTitanPart leftArm2 = this.leftArm;
                final float n4 = 0.125f * this.getTitanSizeMultiplier();
                leftArm2.height = n4;
                rightArm2.height = n4;
                leftArm.width = n4;
                rightArm.width = n4;
            }
            else {
                this.setSize(0.5f * this.getTitanSizeMultiplier(), 2.0f * this.getTitanSizeMultiplier());
                final EntityTitanPart head3 = this.head;
                final EntityTitanPart head4 = this.head;
                final float n5 = 0.5f * this.getTitanSizeMultiplier();
                head4.width = n5;
                head3.height = n5;
                this.body.height = 0.75f * this.getTitanSizeMultiplier();
                this.body.width = 0.5f * this.getTitanSizeMultiplier();
                final EntityTitanPart leftLeg3 = this.leftLeg;
                final EntityTitanPart rightLeg3 = this.rightLeg;
                final float n6 = 0.75f * this.getTitanSizeMultiplier();
                rightLeg3.height = n6;
                leftLeg3.height = n6;
                final EntityTitanPart leftLeg4 = this.leftLeg;
                final EntityTitanPart rightLeg4 = this.rightLeg;
                final float n7 = 0.25f * this.getTitanSizeMultiplier();
                rightLeg4.width = n7;
                leftLeg4.width = n7;
                final EntityTitanPart rightArm3 = this.rightArm;
                final EntityTitanPart leftArm3 = this.leftArm;
                final EntityTitanPart rightArm4 = this.rightArm;
                final EntityTitanPart leftArm4 = this.leftArm;
                final float n8 = 0.25f * this.getTitanSizeMultiplier();
                leftArm4.height = n8;
                rightArm4.height = n8;
                leftArm3.width = n8;
                rightArm3.width = n8;
            }
            this.head.setLocationAndAngles(this.posX, this.posY + 0.75 * this.height, this.posZ, 0.0f, 0.0f);
            this.body.setLocationAndAngles(this.posX, this.posY + 0.375 * this.height, this.posZ, 0.0f, 0.0f);
            this.rightArm.setLocationAndAngles(this.posX + f3 * (0.75 * this.width), this.posY + 0.625 * this.height, this.posZ + f2 * (0.75 * this.width), 0.0f, 0.0f);
            this.leftArm.setLocationAndAngles(this.posX - f3 * (0.75 * this.width), this.posY + 0.625 * this.height, this.posZ - f2 * (0.75 * this.width), 0.0f, 0.0f);
            this.rightLeg.setLocationAndAngles(this.posX + f3 * (0.25 * this.width), this.posY, this.posZ + f2 * (0.25 * this.width), 0.0f, 0.0f);
            this.leftLeg.setLocationAndAngles(this.posX - f3 * (0.25 * this.width), this.posY, this.posZ - f2 * (0.25 * this.width), 0.0f, 0.0f);
            if (this.isEntityAlive() && !this.isStunned) {
                this.collideWithEntities(this.head, this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.head.boundingBox.expand(1.0, 0.0, 1.0)));
                this.collideWithEntities(this.body, this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.body.boundingBox.expand(1.0, 0.0, 1.0)));
                this.collideWithEntities(this.rightArm, this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.rightArm.boundingBox.expand(1.0, 0.0, 1.0)));
                this.collideWithEntities(this.leftArm, this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.leftArm.boundingBox.expand(1.0, 0.0, 1.0)));
                this.collideWithEntities(this.leftLeg, this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.leftLeg.boundingBox.expand(1.0, 0.0, 1.0)));
                this.collideWithEntities(this.rightLeg, this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.rightLeg.boundingBox.expand(1.0, 0.0, 1.0)));
            }
            this.destroyBlocksInAABB(this.head.boundingBox);
            this.destroyBlocksInAABB(this.body.boundingBox);
            this.destroyBlocksInAABB(this.rightArm.boundingBox);
            this.destroyBlocksInAABB(this.leftArm.boundingBox);
            this.destroyBlocksInAABB(this.leftLeg.boundingBox.expand(1.0, 0.0, 1.0));
            this.destroyBlocksInAABB(this.rightLeg.boundingBox.expand(1.0, 0.0, 1.0));
        }
        super.onHitboxUpdate();
    }
    
    public void setChild(final boolean childZombie) {
        this.getDataWatcher().updateObject(12, (byte)(childZombie ? 1 : 0));
    }
    
    @Override
    public int getFootStepModifer() {
        return 5;
    }
    
    @Override
    public void writeEntityToNBT(final NBTTagCompound tagCompound) {
        super.writeEntityToNBT(tagCompound);
        if (this.isChild()) {
            tagCompound.setBoolean("IsBaby", true);
        }
        tagCompound.setBoolean("Stunned", this.isStunned);
    }
    
    @Override
    public void readEntityFromNBT(final NBTTagCompound tagCompund) {
        super.readEntityFromNBT(tagCompund);
        if (tagCompund.getBoolean("IsBaby")) {
            this.setChild(true);
        }
        this.isStunned = tagCompund.getBoolean("Stunned");
    }
    
    @Override
    public EnumTitanStatus getTitanStatus() {
        return EnumTitanStatus.AVERAGE;
    }
    
    public boolean canAttackClass(final Class p_70686_1_) {
        return p_70686_1_ != this.head.getClass() && p_70686_1_ != this.body.getClass() && p_70686_1_ != this.rightArm.getClass() && p_70686_1_ != this.leftArm.getClass() && p_70686_1_ != this.rightLeg.getClass() && p_70686_1_ != this.leftLeg.getClass() && p_70686_1_ != EntityPigZombieMinion.class && p_70686_1_ != EntityGhastGuard.class && p_70686_1_ != EntityPigZombieTitan.class;
    }
    
    @Override
    public void onLivingUpdate() {
        if (this.motionY > 3.0) {
            this.motionY *= 0.8;
        }
        if (!this.isRiding() && !this.getWaiting() && !this.isStunned && this.getAnimID() == 0) {
            this.titanFly(10.0f, 2.0f, 4.0);
        }
        if (this.getWaiting() && EventData.isTitanMode(this.worldObj)) {
            AnimationAPI.sendAnimPacket(this, 13);
            final EntityPlayer player = this.worldObj.getClosestPlayerToEntity(this, 24.0);
            if (player != null) {
                this.setWaiting(false);
                AnimationAPI.sendAnimPacket(this, 13);
                player.triggerAchievement(TitansAchievments.locateTitan);
            }
        }
        else {
            this.onMinionUpdate();
            if (this.getAnimID() == 13) {
                this.motionX = 0.0;
                this.motionZ = 0.0;
                if (this.motionY > 0.0) {
                    this.motionY = 0.0;
                }
            }
            if (this.getAnimID() == 13 && this.getAnimTick() == 1) {
                this.playSound("thetitans:titanBirth", 1000.0f, 1.0f);
            }
            if (this.getAnimID() == 13 && this.getAnimTick() == 10) {
                this.playSound("thetitans:titanPigZombieLiving", this.getSoundVolume(), 0.8f);
            }
            if (this.getAnimID() == 13 && this.getAnimTick() == 40) {
                this.playSound("thetitans:titanRumble", this.getSoundVolume(), 1.0f);
            }
            if (this.getAnimID() == 13 && this.getAnimTick() == 240) {
                this.playSound("thetitans:titanZombieRoar", this.getSoundVolume(), 1.0f);
            }
            if (this.getAnimID() == 13 && this.getAnimTick() == 130) {
                this.playSound("thetitans:titanSkeletonGetUp", this.getSoundVolume(), 1.0f);
            }
            if (this.getAnimID() == 13 && (this.getAnimTick() == 110 || this.getAnimTick() == 150 || this.getAnimTick() == 170)) {
                this.func_145780_a(0, 0, 0, Blocks.stone);
                this.playSound("thetitans:titanPress", this.getSoundVolume(), 1.0f);
            }
        }
        if (this.worldObj.isRemote && this.deathTicks < this.getThreashHold() && this.isWet()) {
            for (int i = 0; i < this.getParticleCount() * 50; ++i) {
                this.worldObj.spawnParticle(this.getParticles(), this.posX + (this.rand.nextDouble() - 0.5) * this.width, this.posY + this.rand.nextDouble() * this.height, this.posZ + (this.rand.nextDouble() - 0.5) * this.width, 0.0, 0.25, 0.0);
            }
        }
        if (this.rand.nextInt(40) == 0 && this.isWet()) {
            this.playSound("random.fizz", 20.0f, 1.5f);
        }
        if (this.getAnimID() == 8) {
            if (this.getAnimTick() == 140 || this.getAnimTick() == 300 || this.getAnimTick() == 330) {
                this.playSound("thetitans:slashFlesh", 20.0f, 1.0f);
                this.attackEntityFromPart(this.head, new DamageSource("other").setDamageBypassesArmor().setDamageIsAbsolute(), 1000.0f);
            }
            if (this.getAnimTick() == 400) {
                this.playSound("thetitans:titanZombieRoar", 1000.0f, 0.95f);
            }
            if (this.getAnimTick() == 530) {
                this.isStunned = false;
            }
            else {
                this.setAttackTarget(null);
            }
        }
        if (this.isStunned) {
            this.setAttackTarget(null);
            AnimationAPI.sendAnimPacket(this, 8);
            this.setAnimID(8);
        }
        if (this.getAnimID() == 10) {
            if (this.getAnimTick() == 30 || this.getAnimTick() == 70) {
                this.func_145780_a(0, 0, 0, Blocks.stone);
            }
            if (this.getAnimTick() == 190) {
                this.playSound("thetitans:titanFall", 20.0f, 1.0f);
                this.playSound("thetitans:groundSmash", 20.0f, 1.0f);
                this.shakeNearbyPlayerCameras(10.0);
                this.collideWithEntities(this.leftLeg, this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.leftLeg.boundingBox.expand(48.0, 48.0, 48.0)));
                this.collideWithEntities(this.rightLeg, this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.rightLeg.boundingBox.expand(48.0, 48.0, 48.0)));
                this.collideWithEntities(this.leftLeg, this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.leftLeg.boundingBox.expand(48.0, 48.0, 48.0)));
                this.collideWithEntities(this.rightLeg, this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.rightLeg.boundingBox.expand(48.0, 48.0, 48.0)));
            }
            if (this.getAnimTick() == 200) {
                this.playSound("thetitans:distantLargeFall", 10000.0f, 1.0f);
            }
        }
        if (this.getAnimID() == 7 && this.getAnimTick() == 122) {
            final double d8 = 32.0;
            final Vec3 vec3 = this.getLook(1.0f);
            final double dx = vec3.xCoord * d8;
            final double dz = vec3.zCoord * d8;
            final int y = MathHelper.floor_double(this.posY);
            final int x = MathHelper.floor_double(this.posX + dx);
            final int z = MathHelper.floor_double(this.posZ + dz);
            if (this.worldObj.getBlock(x, y - 1, z).getMaterial() != Material.air) {
                this.playSound("thetitans:titanStrike", 20.0f, 1.0f);
                this.playSound("thetitans:titanSlam", 20.0f, 1.0f);
            }
            for (int l1 = -4; l1 <= 4; ++l1) {
                for (int i2 = -4; i2 <= 4; ++i2) {
                    for (int j = -1; j <= 1; ++j) {
                        final int j2 = x + l1;
                        final int k = y + j;
                        final int m = z + i2;
                        final Block block = this.worldObj.getBlock(j2, k, m);
                        if (!block.isAir(this.worldObj, j2, k, m)) {
                            this.worldObj.playAuxSFX(2001, j2, k, m, Block.getIdFromBlock(block));
                            if (block == Blocks.grass) {
                                this.worldObj.setBlock(j2, k, m, Blocks.dirt);
                            }
                        }
                        if (block.getExplosionResistance(this) <= 1.5f && block.isOpaqueCube() && block != Blocks.air && block != Blocks.netherrack && block != Blocks.dirt && block != Blocks.grass && block != Blocks.glass && block != Blocks.glass_pane) {
                            AnimationAPI.sendAnimPacket(this, 8);
                            this.setAnimID(8);
                            this.setAnimTick(0);
                            this.playSound("random.anvil_land", 20.0f, 0.5f);
                            if (!this.worldObj.isRemote) {
                                this.isStunned = true;
                            }
                        }
                    }
                }
            }
        }
        final float f = this.renderYawOffset * 3.1415927f / 180.0f;
        this.meleeTitan = true;
        if (this.getAnimID() == 5) {
            if (this.getAnimTick() == 34) {
                this.playSound("thetitans:lightningCharge", 100.0f, 1.0f);
            }
            if (this.getAnimTick() <= 50 && this.getAnimTick() >= 20) {
                final float ex = 1.1875f * this.width;
                final float fl = this.renderYawOffset * 3.1415927f / 180.0f;
                final float fl2 = MathHelper.sin(fl);
                final float fl3 = MathHelper.cos(fl);
                this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, this.posX - fl3 * ex, this.posY + 0.8125 * this.height, this.posZ - fl2 * ex, 1.0f, 0.0f, 0.0f));
                this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, this.posX + fl3 * ex, this.posY + 0.8125 * this.height, this.posZ + fl2 * ex, 1.0f, 0.0f, 0.0f));
                if (this.getAttackTarget() == null && !this.worldObj.isRemote) {
                    this.heal(50.0f);
                }
            }
            if (this.getAnimTick() == 64) {
                this.playSound("thetitans:lightningThrow", 100.0f, 1.0f);
                final double d9 = 1.25f * this.width;
                final Vec3 vec4 = this.getLook(1.0f);
                final double dx2 = vec4.xCoord * d9;
                final double dz2 = vec4.zCoord * d9;
                final float da = (float)this.getAttackValue(5.0);
                final int i3 = this.getKnockbackAmount();
                this.worldObj.newExplosion(this, this.posX + dx2, this.posY + 0.8125 * this.height, this.posZ + dz2, 1.0f, false, false);
                this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, this.posX + dx2, this.posY + 0.5625f * this.height, this.posZ + dz2, 1.0f, 0.0f, 0.0f));
                if (this.getAttackTarget() != null) {
                    this.attackChoosenEntity(this.getAttackTarget(), da, i3);
                    this.attackChoosenEntity(this.getAttackTarget(), da, i3);
                    this.attackChoosenEntity(this.getAttackTarget(), da, i3);
                    final EntityLivingBase attackTarget = this.getAttackTarget();
                    attackTarget.motionY += 1.0f + this.rand.nextFloat();
                    this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, this.getAttackTarget().posX, this.getAttackTarget().posY, this.getAttackTarget().posZ, 1.0f, 0.0f, 0.0f));
                    final List<?> list1 = this.worldObj.getEntitiesWithinAABBExcludingEntity(this.getAttackTarget(), this.getAttackTarget().boundingBox.expand(12.0, 12.0, 12.0));
                    if (list1 != null && !list1.isEmpty()) {
                        for (Object o : list1) {
                            final Entity entity1 = (Entity) o;
                            if (entity1 instanceof EntityLivingBase && this.canAttackClass(entity1.getClass())) {
                                this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, entity1.posX, entity1.posY, entity1.posZ, 1.0f, 0.0f, 0.0f));
                                this.attackChoosenEntity(entity1, da, i3);
                                this.attackChoosenEntity(entity1, da, i3);
                                if (!(entity1 instanceof EntityTitan)) {
                                    entity1.motionY += 1.0f + this.rand.nextFloat();
                                }
                            }
                        }
                    }
                    for (int it = 0; it < 300; ++it) {
                        final Vec3 vec5 = this.getLook(1.0f);
                        final double d10 = this.getAttackTarget().posX + this.rand.nextGaussian() * 8.0 - (this.head.posX + vec5.xCoord * (16.0 + (this.getRNG().nextFloat() * 2.0f - 1.0f) * 16.0f));
                        final double d11 = this.getAttackTarget().posY + this.rand.nextGaussian() * 8.0 - (this.head.posY + 0.8125 * this.height + (this.getRNG().nextFloat() * 2.0f - 1.0f) * 16.0f);
                        final double d12 = this.getAttackTarget().posZ + this.rand.nextGaussian() * 8.0 - (this.head.posZ + vec5.zCoord * (16.0 + (this.getRNG().nextFloat() * 2.0f - 1.0f) * 16.0f));
                        final EntityGhastGuardFireball entitylargefireball = new EntityGhastGuardFireball(this.worldObj, this, d10, d11, d12);
                        entitylargefireball.posX = this.head.posX + vec5.xCoord * (16.0 + (this.getRNG().nextFloat() * 2.0f - 1.0f) * 16.0f);
                        entitylargefireball.posY = this.head.posY + 0.8125 * this.height + (this.getRNG().nextFloat() * 2.0f - 1.0f) * 16.0f;
                        entitylargefireball.posZ = this.head.posZ + vec5.zCoord * (16.0 + (this.getRNG().nextFloat() * 2.0f - 1.0f) * 16.0f);
                        this.worldObj.spawnEntityInWorld(entitylargefireball);
                        final EntityTitanFireball entitylargefireball2 = new EntityTitanFireball(this.worldObj, this, d10, d11, d12, 3);
                        entitylargefireball2.posX = this.head.posX + vec5.xCoord * (16.0 + (this.getRNG().nextFloat() * 2.0f - 1.0f) * 16.0f);
                        entitylargefireball2.posY = this.head.posY + 0.8125 * this.height + (this.getRNG().nextFloat() * 2.0f - 1.0f) * 16.0f;
                        entitylargefireball2.posZ = this.head.posZ + vec5.zCoord * (16.0 + (this.getRNG().nextFloat() * 2.0f - 1.0f) * 16.0f);
                        this.worldObj.spawnEntityInWorld(entitylargefireball2);
                        entitylargefireball2.setFireballID(3);
                        final EntitySmallFireball entitysmallfireball = new EntitySmallFireball(this.worldObj, this, d10, d11, d12);
                        entitysmallfireball.posX = this.head.posX + vec5.xCoord * (16.0 + (this.getRNG().nextFloat() * 2.0f - 1.0f) * 16.0f);
                        entitysmallfireball.posY = this.head.posY + 0.8125 * this.height + (this.getRNG().nextFloat() * 2.0f - 1.0f) * 16.0f;
                        entitysmallfireball.posZ = this.head.posZ + vec5.zCoord * (16.0 + (this.getRNG().nextFloat() * 2.0f - 1.0f) * 16.0f);
                        this.worldObj.spawnEntityInWorld(entitysmallfireball);
                    }
                }
            }
        }
        if (this.isStunned || this.deathTicks > 0) {
            this.motionX *= 0.0;
            this.motionZ *= 0.0;
        }
        if (!AnimationAPI.isEffectiveClient() && this.getAttackTarget() != null && !this.isStunned && this.getAnimID() == 0) {
            final double d13 = this.getDistanceToEntity(this.getAttackTarget());
            if (d13 < this.getMeleeRange()) {
                switch (this.rand.nextInt(7)) {
                    case 0: {
                        AnimationAPI.sendAnimPacket(this, 6);
                        this.setAnimID(6);
                        break;
                    }
                    case 1: {
                        AnimationAPI.sendAnimPacket(this, 4);
                        this.setAnimID(4);
                        break;
                    }
                    case 2: {
                        AnimationAPI.sendAnimPacket(this, 9);
                        this.setAnimID(9);
                        break;
                    }
                    case 3: {
                        if (this.getAttackTarget().height >= this.height - 12.0f || this.posY + this.getEyeHeight() < this.getAttackTarget().posY + this.getAttackTarget().getEyeHeight()) {
                            AnimationAPI.sendAnimPacket(this, 1);
                            this.setAnimID(1);
                            break;
                        }
                        AnimationAPI.sendAnimPacket(this, 4);
                        this.setAnimID(4);
                        break;
                    }
                    case 4: {
                        if (this.getAttackTarget().height >= this.height - 12.0f || this.posY + this.getEyeHeight() < this.getAttackTarget().posY + this.getAttackTarget().getEyeHeight()) {
                            AnimationAPI.sendAnimPacket(this, 1);
                            this.setAnimID(1);
                            break;
                        }
                        AnimationAPI.sendAnimPacket(this, 3);
                        this.setAnimID(3);
                        break;
                    }
                }
            }
            else if (this.getAnimID() == 0 && this.getRNG().nextInt(100) == 0) {
                switch (this.rand.nextInt(3)) {
                    case 0: {
                        AnimationAPI.sendAnimPacket(this, 5);
                        this.setAnimID(5);
                        break;
                    }
                    case 1: {
                        AnimationAPI.sendAnimPacket(this, 12);
                        this.setAnimID(12);
                        break;
                    }
                    case 2: {
                        if (this.getRNG().nextInt(4) == 0) {
                            AnimationAPI.sendAnimPacket(this, 11);
                            this.setAnimID(11);
                            break;
                        }
                        AnimationAPI.sendAnimPacket(this, 5);
                        this.setAnimID(5);
                        break;
                    }
                }
            }
        }
        if (this.getAnimID() == 12 && this.getAttackTarget() != null && this.getAnimTick() == 55) {
            for (int i5 = 0; i5 < 4 + 2 * this.worldObj.difficultySetting.getDifficultyId(); ++i5) {
                this.attackEntityWithRangedAttack(this.getAttackTarget(), 0.0f);
            }
        }
        if (this.rand.nextInt(20) == 0 && this.getAttackTarget() != null) {
            this.playSound("mob.zombiepig.zpigangry", 10000.0f, ((this.rand.nextFloat() - this.rand.nextFloat()) * 0.2f + 1.0f) * (0.6f + this.rand.nextFloat()));
        }
        super.onLivingUpdate();
    }
    
    public String getCommandSenderName() {
        return (this.isChild() ? (StatCollector.translateToLocal("acro.baby") + " ") : "") + StatCollector.translateToLocal("entity." + EntityList.getEntityString(this) + "." + this.getTitanVariant() + ".name");
    }
    
    public void attackEntityWithRangedAttack(final EntityLivingBase p_82196_1_, final float p_82196_2_) {
        final float rotationYawHead = this.rotationYawHead;
        this.rotationYaw = rotationYawHead;
        this.renderYawOffset = rotationYawHead;
        this.faceEntity(p_82196_1_, 180.0f, 30.0f);
        final double d8 = 12.0;
        final Vec3 vec3 = this.getLook(1.0f);
        final double dx = vec3.xCoord * d8;
        final double dz = vec3.zCoord * d8;
        final EntityProtoBall entityarrow = new EntityProtoBall(this.worldObj, this);
        final double d9 = p_82196_1_.posX + p_82196_1_.motionX - (this.head.posX + dx);
        final double d10 = p_82196_1_.posY + p_82196_1_.getEyeHeight() - 8.0 - this.head.posY;
        final double d11 = p_82196_1_.posZ + p_82196_1_.motionZ - (this.head.posZ + dz);
        final float f1 = MathHelper.sqrt_double(d9 * d9 + d11 * d11);
        entityarrow.setThrowableHeading(d9, d10 + f1, d11, 0.95f, (float)(45 - this.worldObj.difficultySetting.getDifficultyId() * 5));
        entityarrow.posX = this.head.posX + dx;
        entityarrow.posY = this.head.posY;
        entityarrow.posZ = this.head.posZ + dz;
        if (!this.worldObj.isRemote) {
            this.worldObj.spawnEntityInWorld(entityarrow);
        }
        entityarrow.motionX *= 1.5;
        entityarrow.motionZ *= 1.5;
        this.worldObj.playAuxSFXAtEntity(null, 1008, (int)this.posX, (int)this.posY, (int)this.posZ, 0);
        if (this.getDistanceToEntity(p_82196_1_) < 20.0) {
            this.attackChoosenEntity(p_82196_1_, 10.0f, 5);
        }
    }
    
    @Override
    public boolean getCanSpawnHere() {
        return this.rand.nextInt(100) == 0 && this.worldObj.difficultySetting != EnumDifficulty.PEACEFUL;
    }
    
    @Override
    public int getMinionSpawnRate() {
        return TheTitans.PigZombieTitanMinionSpawnrate;
    }
    
    @Override
    public boolean shouldMove() {
        return !this.isStunned && super.shouldMove();
    }
    
    @Override
    public boolean attackEntityAsMob(final Entity p_70652_1_) {
        return false;
    }
    
    @Override
    public boolean canBeHurtByPlayer() {
        return this.isStunned && !this.isEntityInvulnerable();
    }
    
    @Override
    public String getParticles() {
        if (this.worldObj.rand.nextFloat() < 0.25) {
            return "explode";
        }
        return "smoke";
    }
    
    public boolean isEntityUndead() {
        return true;
    }
    
    @Override
    protected void fall(final float p_70069_1_) {
        super.fall(p_70069_1_);
        if (!this.worldObj.isRemote) {
            this.addRandomArmor();
        }
    }
    
    public float getEyeHeight() {
        return 0.8625f * this.height;
    }
    
    protected String getLivingSound() {
        return (this.isStunned || this.getWaiting() || this.getAnimID() == 13) ? null : "thetitans:titanPigZombieLiving";
    }
    
    @Override
    protected String getHurtSound() {
        return "thetitans:titanPigZombieGrunt";
    }
    
    @Override
    protected String getDeathSound() {
        return "thetitans:titanPigZombieDeath";
    }
    
    protected void func_145780_a(final int p_145780_1_, final int p_145780_2_, final int p_145780_3_, final Block p_145780_4_) {
        this.playSound("thetitans:titanStep", 10.0f, 1.0f);
        this.shakeNearbyPlayerCameras(4.0);
        if (!this.getWaiting() && this.getAnimID() != 13) {
            final float f3 = this.rotationYaw * 3.1415927f / 180.0f;
            final float f4 = MathHelper.sin(f3);
            final float f5 = MathHelper.cos(f3);
            if (this.footID == 0) {
                this.destroyBlocksInAABB(this.leftLeg.boundingBox.offset(0.0, -1.0, 0.0));
                this.collideWithEntities(this.leftLeg, this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.leftLeg.boundingBox.expand(1.0, 1.0, 1.0).offset(f4 * 4.0f, 0.0, f5 * 4.0f)));
                ++this.footID;
            }
            else {
                this.destroyBlocksInAABB(this.rightLeg.boundingBox.offset(0.0, -1.0, 0.0));
                this.collideWithEntities(this.rightLeg, this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.rightLeg.boundingBox.expand(1.0, 1.0, 1.0).offset(f4 * 4.0f, 0.0, f5 * 4.0f)));
                this.footID = 0;
            }
        }
    }
    
    protected void dropFewItems(final boolean p_70628_1_, final int p_70628_2_) {
        if (this.deathTicks > 0) {
            for (int x = 0; x < 24; ++x) {
                final EntityXPBomb entitylargefireball = new EntityXPBomb(this.worldObj, this.posX, this.posY + 4.0, this.posZ);
                entitylargefireball.setPosition(this.posX, this.posY + 4.0, this.posZ);
                ++entitylargefireball.motionY;
                entitylargefireball.setXPCount(20000);
                this.worldObj.spawnEntityInWorld(entitylargefireball);
            }
            for (int x = 0; x < 1; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Items.stick));
                itembomb.setItemCount(16);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 2; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Items.gold_ingot));
                itembomb.setItemCount(16);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 8; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Items.rotten_flesh));
                itembomb.setItemCount(24 + this.rand.nextInt(24 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 8; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Items.gold_nugget));
                itembomb.setItemCount(24 + this.rand.nextInt(24 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 2; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Items.bone));
                itembomb.setItemCount(16 + this.rand.nextInt(16 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 4; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Items.coal));
                itembomb.setItemCount(32 + this.rand.nextInt(32 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 2; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Items.emerald));
                itembomb.setItemCount(8 + this.rand.nextInt(8 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 2; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Items.diamond));
                itembomb.setItemCount(8 + this.rand.nextInt(8 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 2; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Items.gold_ingot));
                itembomb.setItemCount(16 + this.rand.nextInt(16 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 2; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Items.iron_ingot));
                itembomb.setItemCount(32 + this.rand.nextInt(32 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 1; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(TitanItems.harcadium));
                itembomb.setItemCount(4 + this.rand.nextInt(4 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            if (this.rand.nextInt(5) == 0) {
                for (int x = 0; x < 1; ++x) {
                    final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                    itembomb.setEntityItemStack(new ItemStack(Blocks.bedrock));
                    itembomb.setItemCount(1);
                    this.worldObj.spawnEntityInWorld(itembomb);
                }
            }
            if (this.rand.nextInt(5) == 0) {
                for (int x = 0; x < 1; ++x) {
                    final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                    itembomb.setEntityItemStack(new ItemStack(Blocks.bedrock));
                    itembomb.setItemCount(1);
                    this.worldObj.spawnEntityInWorld(itembomb);
                }
            }
        }
    }
    
    @Override
    public StatBase getAchievement() {
        return TitansAchievments.pigzombietitan;
    }
    
    public double getYOffset() {
        return super.getYOffset() - 8.0;
    }
    
    protected void dropRareDrop(final int p_70600_1_) {
        this.entityDropItem(new ItemStack(Blocks.gold_block, 64, 1), 0.0f);
    }
    
    protected void addRandomArmor() {
        super.addRandomArmor();
        this.setCurrentItemOrArmor(0, new ItemStack(Items.golden_sword));
        for (int i = 0; i < 2; ++i) {
            final EntityGhastGuard entitychicken = new EntityGhastGuard(this.worldObj);
            entitychicken.master = this;
            entitychicken.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, 0.0f);
            entitychicken.onSpawnWithEgg(null);
            this.worldObj.spawnEntityInWorld(entitychicken);
            entitychicken.addVelocity(0.0, 1.5, 0.0);
            entitychicken.playSound("thetitans:titansummonminion", 10.0f, 0.5f);
        }
    }
    
    public boolean attackZombieFrom(final DamageSource source, final float amount) {
        if (this.isEntityInvulnerable()) {
            return false;
        }
        if (source.getEntity() instanceof EntityPigZombieMinion || source.getEntity() instanceof EntityPigZombieTitan || source.getEntity() instanceof EntityGhastGuard) {
            return false;
        }
        final Entity entity = source.getEntity();
        if (entity instanceof EntityLivingBase && !this.isEntityInvulnerable() && amount > 25.0f) {
            final List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(256.0, 256.0, 256.0));
            for (Object o : list) {
                final Entity entity2 = (Entity) o;
                if (entity2 instanceof EntityPigZombieTitan) {
                    final EntityPigZombieTitan entitypigzombie = (EntityPigZombieTitan) entity2;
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
    public boolean attackEntityFrom(final DamageSource source, final float amount) {
        return this.attackZombieFrom(source, amount);
    }
    
    public boolean canBeCollidedWith() {
        return false;
    }
    
    @Override
    public boolean attackEntityFromPart(final EntityTitanPart p_70965_1_, final DamageSource source, final float amount) {
        this.func_82195_e(source, amount);
        return true;
    }
    
    protected boolean func_82195_e(final DamageSource p_82195_1_, final float p_82195_2_) {
        return this.attackZombieFrom(p_82195_1_, p_82195_2_);
    }
    
    public World func_82194_d() {
        return this.worldObj;
    }
    
    @Override
    public IEntityLivingData onSpawnWithEgg(final IEntityLivingData p_180482_2_) {
        final IEntityLivingData p_180482_2_2 = super.onSpawnWithEgg(p_180482_2_);
        this.setCanPickUpLoot(true);
        this.setWaiting(true);
        if (this.worldObj.rand.nextFloat() < 0.05f) {
            this.setChild(true);
        }
        this.addRandomArmor();
        this.enchantEquipment();
        if (this.getEquipmentInSlot(4) == null) {
            final Calendar calendar = this.worldObj.getCurrentDate();
            if (calendar.get(Calendar.MONTH) + 1 == 10 && calendar.get(Calendar.DATE) == 31 && this.rand.nextFloat() < 0.25f) {
                this.setCurrentItemOrArmor(4, new ItemStack((this.rand.nextFloat() < 0.1f) ? Blocks.lit_pumpkin : Blocks.pumpkin));
                this.equipmentDropChances[4] = 0.0f;
            }
        }
        return p_180482_2_2;
    }
    
    @Override
    protected void inactDeathAction() {
        if (!this.worldObj.isRemote) {
            this.playSound("mob.zombiepig.zpigdeath", this.getSoundVolume(), this.getSoundPitch());
            if (this.worldObj.getGameRules().getGameRuleBooleanValue("doMobLoot")) {
                this.dropFewItems(true, 0);
                this.dropEquipment(true, 0);
                this.dropRareDrop(1);
            }
            final EntityTitanSpirit entitytitan = new EntityTitanSpirit(this.worldObj);
            entitytitan.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, 0.0f);
            this.worldObj.spawnEntityInWorld(entitytitan);
            entitytitan.setVesselHunting(false);
            entitytitan.setSpiritType(8);
            entitytitan.setSubType(this.getTitanVariant());
        }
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
                AnimationAPI.sendAnimPacket(this, 0);
            }
        }
        this.motionX *= 0.0;
        this.motionZ *= 0.0;
        this.setAttackTarget(null);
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
    protected String getMinion() {
        return "thetitans.PigZombieMinion";
    }
    
    @Override
    protected String getSpecialMinion() {
        return "thetitans.GhastGuard";
    }
    
    @Override
    protected double cap() {
        return super.cap();
    }
}
