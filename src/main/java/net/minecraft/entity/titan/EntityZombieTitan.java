// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan;

import net.minecraft.util.EntityDamageSourceIndirect;
import java.util.ArrayList;
import com.google.common.collect.Lists;
import net.minecraft.util.DamageSource;
import java.util.Calendar;
import net.minecraftforge.common.ForgeModContainer;
import net.minecraft.world.WorldProviderEnd;
import net.minecraft.theTitans.world.WorldProviderVoid;
import net.minecraft.theTitans.world.WorldProviderNowhere;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.entity.misc.EntityXPBomb;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import net.minecraft.entity.misc.EntityItemBomb;
import net.minecraft.entity.EntityList;
import net.minecraft.util.StatCollector;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import java.util.List;
import net.minecraft.init.Blocks;
import net.minecraft.stats.StatBase;
import net.minecraft.theTitans.init.TitansAchievments;
import net.minecraft.theTitans.common.events.EventData;
import net.minecraft.util.Vec3;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.projectile.EntityProtoBall;
import net.minecraft.entity.Entity;
import thehippomaster.AnimationAPI.AnimationAPI;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.entity.titan.minion.EntityGiantZombieBetter;
import net.minecraft.entity.titan.minion.EntityZombieMinion;
import net.minecraft.entity.deity.IDeity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.titan.ai.EntityAITitanLookIdle;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.titan.ai.EntityAITitanWatchClosest;
import net.minecraft.entity.titan.ai.EntityAITitanWander;
import net.minecraft.entity.titan.animation.zombietitan.AnimationZombieTitan4Kick;
import net.minecraft.entity.titan.animation.zombietitan.AnimationZombieTitan2RebuildSword;
import net.minecraft.entity.titan.animation.zombietitan.AnimationZombieTitan3Slam;
import net.minecraft.entity.titan.animation.zombietitan.AnimationZombieTitan1AntiTitanAttack;
import net.minecraft.entity.titan.animation.zombietitan.AnimationZombieTitan11Roar;
import net.minecraft.entity.titan.animation.zombietitan.AnimationZombieTitan5LightningAttack;
import net.minecraft.entity.titan.animation.zombietitan.AnimationZombieTitan12Protoballs;
import net.minecraft.entity.titan.animation.zombietitan.AnimationZombieTitan6Stomp;
import net.minecraft.entity.titan.animation.zombietitan.AnimationZombieTitan7DownwardSlash;
import net.minecraft.entity.titan.animation.zombietitan.AnimationZombieTitan8Stun;
import net.minecraft.entity.titan.animation.zombietitan.AnimationZombieTitan9SidewaysSlash;
import net.minecraft.entity.titan.animation.zombietitan.AnimationZombieTitan10Death;
import net.minecraft.entity.titan.animation.zombietitan.AnimationZombieTitan13Creation;
import net.minecraft.entity.titan.ai.EntityAINearestTargetTitan;
import net.minecraft.world.World;
import thehippomaster.AnimationAPI.IAnimatedEntity;

public class EntityZombieTitan extends EntityTitan implements IAnimatedEntity, ITitanHitbox
{
    public final EntityTitanPart head;
    public final EntityTitanPart body;
    public final EntityTitanPart rightArm;
    public final EntityTitanPart leftArm;
    public final EntityTitanPart rightLeg;
    public final EntityTitanPart leftLeg;
    
    public EntityZombieTitan(final World worldIn) {
        super(worldIn);
        this.head = new EntityTitanPart(worldIn, this, "head", 0.5f * this.getTitanSizeMultiplier(), 0.5f * this.getTitanSizeMultiplier());
        this.body = new EntityTitanPart(worldIn, this, "body", 0.5f * this.getTitanSizeMultiplier(), 0.75f * this.getTitanSizeMultiplier());
        this.rightArm = new EntityTitanPart(worldIn, this, "rightarm", 0.25f * this.getTitanSizeMultiplier(), 0.25f * this.getTitanSizeMultiplier());
        this.leftArm = new EntityTitanPart(worldIn, this, "leftarm", 0.25f * this.getTitanSizeMultiplier(), 0.25f * this.getTitanSizeMultiplier());
        this.rightLeg = new EntityTitanPart(worldIn, this, "rightleg", 0.25f * this.getTitanSizeMultiplier(), 0.75f * this.getTitanSizeMultiplier());
        this.leftLeg = new EntityTitanPart(worldIn, this, "leftleg", 0.25f * this.getTitanSizeMultiplier(), 0.75f * this.getTitanSizeMultiplier());
        this.partArray.add(this.head);
        this.partArray.add(this.body);
        this.partArray.add(this.rightArm);
        this.partArray.add(this.leftArm);
        this.partArray.add(this.rightLeg);
        this.partArray.add(this.leftLeg);
        this.setSize(this.getAreaMP(0.5f), this.getAreaMP(2.0f));
        this.experienceValue = 10000;
        this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityIronGolemTitan.class, 0, false));
        this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntitySnowGolemTitan.class, 0, false));
    }
    
    @Override
    protected void applyEntityAI() {
        this.footID = 1;
        this.tasks.addTask(1, new AnimationZombieTitan13Creation(this));
        this.tasks.addTask(1, new AnimationZombieTitan10Death(this));
        this.tasks.addTask(1, new AnimationZombieTitan9SidewaysSlash(this));
        this.tasks.addTask(1, new AnimationZombieTitan8Stun(this));
        this.tasks.addTask(1, new AnimationZombieTitan7DownwardSlash(this));
        this.tasks.addTask(1, new AnimationZombieTitan6Stomp(this));
        this.tasks.addTask(1, new AnimationZombieTitan12Protoballs(this));
        this.tasks.addTask(1, new AnimationZombieTitan5LightningAttack(this));
        this.tasks.addTask(1, new AnimationZombieTitan11Roar(this));
        this.tasks.addTask(1, new AnimationZombieTitan1AntiTitanAttack(this));
        this.tasks.addTask(1, new AnimationZombieTitan3Slam(this));
        this.tasks.addTask(1, new AnimationZombieTitan2RebuildSword(this));
        this.tasks.addTask(1, new AnimationZombieTitan4Kick(this));
        this.tasks.addTask(6, new EntityAITitanWander(this, 300));
        this.tasks.addTask(7, new EntityAITitanWatchClosest(this, EntityTitanSpirit.class, 128.0f));
        this.tasks.addTask(8, new EntityAITitanWatchClosest(this, EntityTitan.class, 128.0f));
        this.tasks.addTask(9, new EntityAITitanWatchClosest(this, EntityPlayer.class, 64.0f));
        this.tasks.addTask(10, new EntityAITitanLookIdle(this));
        this.targetTasks.addTask(1, new EntityAIHurtByTarget(this, true));
        if (TheTitans.TitansFFAMode) {
            this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IDeity.ZombieTitanSorter));
        }
        else {
            this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IDeity.SearchForAThingToKill));
        }
    }
    
    @Override
    public double getHealthValue() {
        switch (this.getTitanVariant()) {
            case 1: {
                return super.getHealthValue() * 20.0;
            }
            case 2: {
                return super.getHealthValue() * 20.0;
            }
            case 3: {
                return super.getHealthValue() * 20.0;
            }
            case 4: {
                return super.getHealthValue() * 20.0;
            }
            case 5: {
                return super.getHealthValue() * 40.0;
            }
            default: {
                return super.getHealthValue() * 20.0;
            }
        }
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
    public int getNameColor() {
        return 12632256;
    }
    
    @Override
    public boolean isArmored() {
        return this.getTitanHealthD() <= this.getTitanMaxHealthD() / 8.0;
    }
    
    public boolean canAttackClass(final Class p_70686_1_) {
        return p_70686_1_ != this.head.getClass() && p_70686_1_ != this.body.getClass() && p_70686_1_ != this.rightArm.getClass() && p_70686_1_ != this.leftArm.getClass() && p_70686_1_ != this.rightLeg.getClass() && p_70686_1_ != this.leftLeg.getClass() && p_70686_1_ != EntityZombieMinion.class && p_70686_1_ != EntityGiantZombieBetter.class && p_70686_1_ != EntityZombieTitan.class;
    }
    
    @Override
    public boolean getCanSpawnHere() {
        return this.rand.nextInt(50) == 0 && this.worldObj.difficultySetting != EnumDifficulty.PEACEFUL && this.isValidLightLevel();
    }
    
    @Override
    public int getMinionSpawnRate() {
        return TheTitans.ZombieTitanMinionSpawnrate;
    }
    
    @Override
    public int getMinionCap() {
        return (this.getAnimID() == 11 && this.getAnimTick() > 80) ? (super.getMinionCap() * 4) : (super.getMinionCap() * 2);
    }
    
    @Override
    public int getPriestCap() {
        return (this.getAnimID() == 11 && this.getAnimTick() > 80) ? (super.getPriestCap() * 4) : (super.getPriestCap() * 2);
    }
    
    @Override
    public int getZealotCap() {
        return (this.getAnimID() == 11 && this.getAnimTick() > 80) ? (super.getZealotCap() * 4) : (super.getZealotCap() * 2);
    }
    
    @Override
    public int getBishopCap() {
        return (this.getAnimID() == 11 && this.getAnimTick() > 80) ? (super.getBishopCap() * 4) : (super.getBishopCap() * 2);
    }
    
    @Override
    public int getTemplarCap() {
        return (this.getAnimID() == 11 && this.getAnimTick() > 80) ? (super.getTemplarCap() * 4) : (super.getTemplarCap() * 2);
    }
    
    @Override
    public int getGuardianCap() {
        return (this.getAnimID() == 11 && this.getAnimTick() > 80) ? (super.getGuardianCap() * 4) : (super.getGuardianCap() * 2);
    }
    
    @Override
    public EnumTitanStatus getTitanStatus() {
        return EnumTitanStatus.AVERAGE;
    }
    
    @Override
    protected void entityInit() {
        super.entityInit();
        this.getDataWatcher().addObject(12, (byte)0);
        this.getDataWatcher().addObject(13, (byte)0);
        this.getDataWatcher().addObject(14, (byte)0);
        this.getDataWatcher().addObject(15, (byte)0);
        this.getDataWatcher().addObject(16, (byte)0);
    }
    
    @Override
    public int getFootStepModifer() {
        return this.isChild() ? 1 : super.getFootStepModifer();
    }
    
    public boolean isEntityUndead() {
        return true;
    }
    
    public boolean isChild() {
        return this.getDataWatcher().getWatchableObjectByte(12) == 1;
    }
    
    protected int getExperiencePoints(final EntityPlayer player) {
        if (this.isChild()) {
            this.experienceValue *= (int)2.5f;
        }
        return super.getExperiencePoints(player);
    }
    
    public void setChild(final boolean childZombie) {
        this.getDataWatcher().updateObject(12, (byte)(childZombie ? 1 : 0));
        if (!childZombie) {
            AnimationAPI.sendAnimPacket(this, 2);
            AnimationAPI.sendAnimPacket(this, 0);
            this.setAnimTick(0);
        }
    }
    
    public boolean isVillager() {
        return this.getDataWatcher().getWatchableObjectByte(13) == 1;
    }
    
    public void setVillager(final boolean villager) {
        this.getDataWatcher().updateObject(13, (byte)(villager ? 1 : 0));
    }
    
    public boolean isArmed() {
        return this.getDataWatcher().getWatchableObjectByte(15) == 1;
    }
    
    public void setArmed(final boolean armed) {
        this.getDataWatcher().updateObject(15, (byte)(armed ? 1 : 0));
    }
    
    public boolean isSwordSoft() {
        return this.getDataWatcher().getWatchableObjectByte(16) == 1;
    }
    
    public void setSwordSoft(final boolean armed) {
        this.getDataWatcher().updateObject(16, (byte)(armed ? 1 : 0));
    }
    
    @Override
    public double getSpeed() {
        return (this.isChild() ? 0.46 : 0.23) / 4.0;
    }
    
    @Override
    public boolean canBeHurtByPlayer() {
        return !this.isArmed() && !this.isEntityInvulnerable();
    }
    
    @Override
    public boolean shouldMove() {
        return !this.isStunned && super.shouldMove();
    }
    
    @Override
    public boolean attackEntityAsMob(final Entity p_70652_1_) {
        return false;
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
        entityarrow.setThrowableHeading(d9, d10 + f1, d11, 0.95f, 45.0f * (p_82196_2_ + 0.1f) - this.worldObj.difficultySetting.getDifficultyId() * 5);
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
    public void onLivingUpdate() {
        if (this.motionY > 3.0) {
            this.motionY *= 0.8;
        }
        if (this.ticksExisted % 80 == 0 && !this.worldObj.loadedEntityList.isEmpty()) {
            for (int l1 = 0; l1 < this.worldObj.loadedEntityList.size(); ++l1) {
                final Entity entity = (Entity) this.worldObj.loadedEntityList.get(l1);
                if (entity != null && entity instanceof EntityTitan && !entity.isEntityAlive() && this.getDistanceToEntity(entity) < 150.0 && this.getAnimTick() <= 0 && this.getAnimID() != 11) {
                    AnimationAPI.sendAnimPacket(this, 11);
                    this.setAnimID(11);
                }
            }
        }
        if (this.getAnimID() == 11 && this.getAnimTick() > 80) {
            this.onMinionUpdate();
        }
        if (!this.isRiding() && !this.getWaiting() && !this.isStunned && this.getAnimID() == 0) {
            this.titanFly(0.625f * this.getTitanSizeMultiplier(), 0.125f * this.getTitanSizeMultiplier(), 0.25 * this.getTitanSizeMultiplier());
        }
        if (this.getWaiting()) {
            AnimationAPI.sendAnimPacket(this, 13);
            final EntityPlayer player = this.worldObj.getClosestPlayerToEntity(this, 16.0);
            if (player != null && EventData.isTitanMode(this.worldObj)) {
                this.setWaiting(false);
                AnimationAPI.sendAnimPacket(this, 13);
                player.triggerAchievement(TitansAchievments.locateTitan);
            }
        }
        else if (this.getAnimID() == 13 && (this.getAnimTick() == 80 || this.getAnimTick() == 150 || this.getAnimTick() == 370 || this.getAnimTick() == 410 || this.getAnimTick() == 450 || this.getAnimTick() == 470 || this.getAnimTick() == 490)) {
            this.func_145780_a(0, 0, 0, Blocks.stone);
            this.playSound("thetitans:titanPress", this.getSoundVolume(), 1.0f);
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
        if (this.getAnimID() == 8) {
            this.isStunned = this.getAnimTick() <= 138;
        }
        if (this.getAnimID() == 8 && this.getAnimTick() == 4 && !this.worldObj.isRemote) {
            this.dropSword();
        }
        if (this.getAnimID() == 8 && this.getAnimTick() >= 80 && this.getAnimTick() <= 100) {
            this.playSound(this.getLivingSound(), this.getSoundVolume(), 1.1f);
        }
        if (this.getAnimID() == 7 && this.getAnimTick() == 122) {
            final double d8 = 2.0 * this.getTitanSizeMultiplier();
            final Vec3 vec3 = this.getLook(1.0f);
            final double dx = vec3.xCoord * d8;
            final double dz = vec3.zCoord * d8;
            final int y = MathHelper.floor_double(this.posY);
            final int x = MathHelper.floor_double(this.posX + dx);
            final int z = MathHelper.floor_double(this.posZ + dz);
            if (this.worldObj.getBlock(x, y - 1, z).getMaterial() != Material.air) {
                this.playSound("thetitans:titanStrike", 20.0f, 1.0f);
                this.playSound("thetitans:titanSlam", 20.0f, 1.0f);
                this.playSound("thetitans:titanPress", 100.0f, 1.0f);
            }
            for (int l2 = -4; l2 <= 4; ++l2) {
                for (int i2 = -4; i2 <= 4; ++i2) {
                    for (int j = -2; j <= 2; ++j) {
                        final int j2 = x + l2;
                        final int k = y + j;
                        final int m = z + i2;
                        final Block block = this.worldObj.getBlock(j2, k, m);
                        if (!block.isAir(this.worldObj, j2, k, m)) {
                            this.worldObj.playAuxSFX(2001, j2, k, m, Block.getIdFromBlock(block));
                            if (block == Blocks.grass) {
                                this.worldObj.setBlock(j2, k, m, Blocks.dirt);
                            }
                        }
                        if (block == Blocks.netherrack && block == Blocks.gravel && block == Blocks.ice && block == Blocks.glass && block == Blocks.glass_pane) {
                            this.worldObj.setBlock(j2, k, m, Blocks.air);
                        }
                        if (block.getExplosionResistance(this) > 500.0f && block.isOpaqueCube() && !this.isSwordSoft()) {
                            this.setAnimTick(0);
                            AnimationAPI.sendAnimPacket(this, 8);
                            this.setAnimID(8);
                            this.playSound("random.anvil_land", 20.0f, 0.5f);
                            this.isStunned = true;
                        }
                        else if (block.getExplosionResistance(this) <= 1.5f && block.isOpaqueCube() && this.isSwordSoft() && block != Blocks.air && block != Blocks.netherrack && block != Blocks.dirt && block != Blocks.grass && block != Blocks.glass && block != Blocks.glass_pane) {
                            this.setAnimTick(0);
                            AnimationAPI.sendAnimPacket(this, 8);
                            this.setAnimID(8);
                            this.playSound("random.anvil_land", 20.0f, 0.5f);
                            this.isStunned = true;
                        }
                    }
                }
            }
        }
        if (this.getAnimID() == 2 && this.getAnimTick() == 160) {
            final double d8 = 0.75 * this.getTitanSizeMultiplier();
            final Vec3 vec3 = this.getLook(1.0f);
            final double dx = vec3.xCoord * d8;
            final double dz = vec3.zCoord * d8;
            final int y = MathHelper.floor_double(this.posY);
            final int x = MathHelper.floor_double(this.posX + dx);
            final int z = MathHelper.floor_double(this.posZ + dz);
            for (int l2 = -2; l2 <= 2; ++l2) {
                for (int i2 = -2; i2 <= 2; ++i2) {
                    for (int j = -1; j <= 1; ++j) {
                        final int j2 = x + l2;
                        final int k = y + j;
                        final int m = z + i2;
                        final Block block = this.worldObj.getBlock(j2, k, m);
                        if (!block.isAir(this.worldObj, j2, k, m)) {
//                            this.worldObj.playAuxSFX(2001, j2, k, m, Block.getIdFromBlock(block));
                            if (block == Blocks.grass) {
                                this.worldObj.setBlock(j2, k, m, Blocks.dirt);
                            }
                        }
                        if (block.getExplosionResistance(this) > 500.0f) {
                            this.setSwordSoft(false);
                        }
                        else if (block.getExplosionResistance(this) <= 500.0f) {
                            this.setSwordSoft(true);
                        }
                    }
                }
            }
        }
        this.meleeTitan = true;
        if (this.getAnimID() == 12 && this.getAttackTarget() != null && this.getAnimTick() == 55) {
            this.attackEntityWithRangedAttack(this.getAttackTarget(), 0.0f);
            for (int i3 = 0; i3 < 4 + 2 * this.worldObj.difficultySetting.getDifficultyId(); ++i3) {
                this.attackEntityWithRangedAttack(this.getAttackTarget(), 1.0f);
            }
        }
        if (this.isStunned || this.deathTicks > 0) {
            this.motionX *= 0.0;
            this.motionZ *= 0.0;
        }
        if (!AnimationAPI.isEffectiveClient() && this.getAttackTarget() != null && !this.isStunned && this.getAnimID() == 0 && this.ticksExisted > 5) {
            final double d9 = this.getDistanceToEntity(this.getAttackTarget());
            if (d9 < this.getMeleeRange()) {
                switch (this.rand.nextInt(7)) {
                    case 0: {
                        AnimationAPI.sendAnimPacket(this, 6);
                        this.setAnimID(6);
                        break;
                    }
                    case 1: {
                        if (this.isArmed()) {
                            AnimationAPI.sendAnimPacket(this, 7);
                            this.setAnimID(7);
                            break;
                        }
                        if (this.getRNG().nextInt(4) == 0) {
                            AnimationAPI.sendAnimPacket(this, 2);
                            this.setAnimID(2);
                            break;
                        }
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
                switch (this.rand.nextInt(4)) {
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
                    case 3: {
                        if (this.isArmed()) {
                            AnimationAPI.sendAnimPacket(this, 5);
                            this.setAnimID(5);
                            break;
                        }
                        if (this.getRNG().nextInt(5) == 0) {
                            AnimationAPI.sendAnimPacket(this, 2);
                            this.setAnimID(2);
                            break;
                        }
                        AnimationAPI.sendAnimPacket(this, 5);
                        this.setAnimID(5);
                        break;
                    }
                }
            }
        }
        if (this.getAnimID() == 2 && this.motionY > 0.0) {
            this.motionY = 0.0;
        }
        if (!this.isArmed() && this.getAttackTarget() != null && this.getAttackTarget() instanceof EntityTitan && this.getAnimID() == 0) {
            AnimationAPI.sendAnimPacket(this, 2);
        }
        super.onLivingUpdate();
    }
    
    @Override
    protected void onHitboxUpdate() {
        if (this.ticksExisted > 5) {
            final float f = this.renderYawOffset * 3.1415927f / 180.0f;
            final float f2 = MathHelper.sin(f);
            final float f3 = MathHelper.cos(f);
            this.getTitanSizeMultiplier();
            MathHelper.sin(this.limbSwing + f2);
            MathHelper.cos(this.limbSwing + f3);
            if (this.isChild()) {
                this.setSize(this.getAreaMP(0.325f), this.getAreaMP(1.0f));
                final EntityTitanPart head = this.head;
                final EntityTitanPart head2 = this.head;
                final float areaMP = this.getAreaMP(0.375f);
                head2.width = areaMP;
                head.height = areaMP;
                this.body.height = this.getAreaMP(0.375f);
                this.body.width = this.getAreaMP(0.25f);
                final EntityTitanPart leftLeg = this.leftLeg;
                final EntityTitanPart rightLeg = this.rightLeg;
                final float areaMP2 = this.getAreaMP(0.375f);
                rightLeg.height = areaMP2;
                leftLeg.height = areaMP2;
                final EntityTitanPart leftLeg2 = this.leftLeg;
                final EntityTitanPart rightLeg2 = this.rightLeg;
                final float areaMP3 = this.getAreaMP(0.125f);
                rightLeg2.width = areaMP3;
                leftLeg2.width = areaMP3;
                final EntityTitanPart rightArm = this.rightArm;
                final EntityTitanPart leftArm = this.leftArm;
                final EntityTitanPart rightArm2 = this.rightArm;
                final EntityTitanPart leftArm2 = this.leftArm;
                final float areaMP4 = this.getAreaMP(0.125f);
                leftArm2.height = areaMP4;
                rightArm2.height = areaMP4;
                leftArm.width = areaMP4;
                rightArm.width = areaMP4;
            }
            else {
                this.setSize(this.getAreaMP(0.5f), this.getAreaMP(2.0f));
                final EntityTitanPart head3 = this.head;
                final EntityTitanPart head4 = this.head;
                final float areaMP5 = this.getAreaMP(0.5f);
                head4.width = areaMP5;
                head3.height = areaMP5;
                this.body.height = this.getAreaMP(0.75f);
                this.body.width = this.getAreaMP(0.5f);
                final EntityTitanPart leftLeg3 = this.leftLeg;
                final EntityTitanPart rightLeg3 = this.rightLeg;
                final float areaMP6 = this.getAreaMP(0.75f);
                rightLeg3.height = areaMP6;
                leftLeg3.height = areaMP6;
                final EntityTitanPart leftLeg4 = this.leftLeg;
                final EntityTitanPart rightLeg4 = this.rightLeg;
                final float areaMP7 = this.getAreaMP(0.25f);
                rightLeg4.width = areaMP7;
                leftLeg4.width = areaMP7;
                final EntityTitanPart rightArm3 = this.rightArm;
                final EntityTitanPart leftArm3 = this.leftArm;
                final EntityTitanPart rightArm4 = this.rightArm;
                final EntityTitanPart leftArm4 = this.leftArm;
                final float areaMP8 = this.getAreaMP(0.25f);
                leftArm4.height = areaMP8;
                rightArm4.height = areaMP8;
                leftArm3.width = areaMP8;
                rightArm3.width = areaMP8;
            }
            this.head.setLocationAndAngles(this.posX, this.posY + 0.75 * this.height, this.posZ, 0.0f, 0.0f);
            this.body.setLocationAndAngles(this.posX, this.posY + 0.375 * this.height, this.posZ, 0.0f, 0.0f);
            this.rightArm.setLocationAndAngles(this.posX + f3 * (0.75 * this.width), this.posY + 0.625 * this.height, this.posZ + f2 * (0.75 * this.width), 0.0f, 0.0f);
            this.leftArm.setLocationAndAngles(this.posX - f3 * (0.75 * this.width), this.posY + 0.625 * this.height, this.posZ - f2 * (0.75 * this.width), 0.0f, 0.0f);
            this.rightLeg.setLocationAndAngles(this.posX + f3 * (0.25 * this.width), this.posY, this.posZ + f2 * (0.25 * this.width), 0.0f, 0.0f);
            this.leftLeg.setLocationAndAngles(this.posX - f3 * (0.25 * this.width), this.posY, this.posZ - f2 * (0.25 * this.width), 0.0f, 0.0f);
        }
        super.onHitboxUpdate();
    }
    
    public String getCommandSenderName() {
        return (this.isChild() ? (StatCollector.translateToLocal("acro.baby") + " ") : "") + StatCollector.translateToLocal("entity." + EntityList.getEntityString(this) + "." + this.getTitanVariant() + ".name");
    }
    
    @Override
    protected void updateAITasks() {
        super.updateAITasks();
    }
    
    protected String getLivingSound() {
        if (!this.getWaiting() && this.getAnimID() != 13) {
            this.playSound("mob.zombie.say", this.getSoundVolume(), this.getSoundPitch() - 0.6f);
        }
        return (this.getWaiting() || this.getAnimID() == 13) ? null : "thetitans:titanZombieLiving";
    }
    
    @Override
    protected String getHurtSound() {
        this.playSound("mob.zombie.hurt", this.getSoundVolume(), this.getSoundPitch() - 0.6f);
        return "thetitans:titanZombieGrunt";
    }
    
    @Override
    protected String getDeathSound() {
        this.playSound("mob.zombie.death", this.getSoundVolume(), this.getSoundPitch() - 0.6f);
        return "thetitans:titanZombieDeath";
    }
    
    protected void func_145780_a(final int p_145780_1_, final int p_145780_2_, final int p_145780_3_, final Block p_145780_4_) {
        this.playSound((this.getTitanSizeMultiplier() <= 3.0f) ? "mob.zombie.step" : "thetitans:titanStep", this.getTitanSizeMultiplier(), this.isChild() ? 1.5f : 1.0f);
        this.shakeNearbyPlayerCameras(this.isChild() ? 2.0 : 4.0);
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
    
    protected void dropSword() {
        if (this.isArmed() && !this.worldObj.isRemote) {
            for (int x = 0; x < 1; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Items.stick));
                itembomb.setItemCount(16);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 2; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Items.iron_ingot));
                itembomb.setItemCount(16);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            this.setArmed(false);
        }
    }
    
    protected Item getDropItem() {
        return Items.rotten_flesh;
    }
    
    protected void dropFewItems(final boolean p_70628_1_, final int p_70628_2_) {
        if (this.deathTicks > 0) {
            for (int x = 0; x < 16; ++x) {
                final EntityXPBomb entitylargefireball = new EntityXPBomb(this.worldObj, this.posX, this.posY + 4.0, this.posZ);
                entitylargefireball.setPosition(this.posX, this.posY + 4.0, this.posZ);
                ++entitylargefireball.motionY;
                entitylargefireball.setXPCount(12000);
                this.worldObj.spawnEntityInWorld(entitylargefireball);
            }
            if (this.isArmed()) {
                for (int x = 0; x < 1; ++x) {
                    final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                    itembomb.setEntityItemStack(new ItemStack(Items.stick));
                    itembomb.setItemCount(16);
                    this.worldObj.spawnEntityInWorld(itembomb);
                }
                for (int x = 0; x < 2; ++x) {
                    final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                    itembomb.setEntityItemStack(new ItemStack(Items.iron_ingot));
                    itembomb.setItemCount(16);
                    this.worldObj.spawnEntityInWorld(itembomb);
                }
            }
            for (int x = 0; x < 8; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Items.rotten_flesh));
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
            if (this.rand.nextInt(10) == 0) {
                for (int x = 0; x < 1; ++x) {
                    final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                    itembomb.setEntityItemStack(new ItemStack(Blocks.bedrock));
                    itembomb.setItemCount(1);
                    this.worldObj.spawnEntityInWorld(itembomb);
                }
            }
        }
    }
    
    protected void dropRareDrop(final int p_70600_1_) {
        switch (this.rand.nextInt(3)) {
            case 0: {
                this.dropItem(Items.iron_ingot, 64);
                break;
            }
            case 1: {
                this.dropItem(Items.carrot, 64);
                break;
            }
            case 2: {
                this.dropItem(Items.potato, 64);
                break;
            }
        }
    }
    
    @Override
    public void writeEntityToNBT(final NBTTagCompound tagCompound) {
        super.writeEntityToNBT(tagCompound);
        tagCompound.setBoolean("IsBaby", this.isChild());
        tagCompound.setBoolean("IsVillager", this.isVillager());
        tagCompound.setBoolean("IsArmed", this.isArmed());
        tagCompound.setBoolean("Stunned", this.isStunned);
    }
    
    @Override
    public void readEntityFromNBT(final NBTTagCompound tagCompund) {
        super.readEntityFromNBT(tagCompund);
        this.setChild(tagCompund.getBoolean("IsBaby"));
        this.setVillager(tagCompund.getBoolean("IsVillager"));
        this.setArmed(tagCompund.getBoolean("IsArmed"));
        this.isStunned = tagCompund.getBoolean("Stunned");
    }
    
    public void onKillEntity(final EntityLivingBase entityLivingIn) {
        super.onKillEntity(entityLivingIn);
        if (entityLivingIn instanceof EntityVillager) {
            final EntityZombieMinion entityzombie = new EntityZombieMinion(this.worldObj);
            entityzombie.copyLocationAndAnglesFrom(entityLivingIn);
            this.worldObj.removeEntity(entityLivingIn);
            entityzombie.onSpawnWithEgg(null);
            entityzombie.setVillager(true);
            if (entityLivingIn.isChild()) {
                entityzombie.setChild(true);
            }
            this.worldObj.spawnEntityInWorld(entityzombie);
            this.worldObj.playAuxSFXAtEntity(null, 1016, (int)this.posX, (int)this.posY, (int)this.posZ, 0);
        }
    }
    
    public float getEyeHeight() {
        return 0.8625f * this.height;
    }
    
    @Override
    public IEntityLivingData onSpawnWithEgg(final IEntityLivingData p_180482_2_) {
        IEntityLivingData p_180482_2_2 = super.onSpawnWithEgg(p_180482_2_);
        this.setCanPickUpLoot(true);
        this.setArmed(false);
        if (this.worldObj.provider instanceof WorldProviderNowhere || this.worldObj.provider instanceof WorldProviderVoid || this.worldObj.provider instanceof WorldProviderEnd) {
            this.setTitanVariant(4);
        }
        this.setWaiting(true);
        if (p_180482_2_2 == null) {
            p_180482_2_2 = new GroupData(this.worldObj.rand.nextFloat() < ForgeModContainer.zombieBabyChance, this.worldObj.rand.nextFloat() < 0.05f);
        }
        if (p_180482_2_2 instanceof GroupData) {
            final GroupData groupdata = (GroupData)p_180482_2_2;
            if (groupdata.field_142046_b) {
                this.setVillager(true);
            }
            if (groupdata.field_142048_a) {
                this.setChild(true);
            }
        }
        if (this.getEquipmentInSlot(4) == null) {
            final Calendar calendar = this.worldObj.getCurrentDate();
            if (calendar.get(Calendar.MONTH) + 1 == 10 && calendar.get(Calendar.DATE) == 31 && this.rand.nextFloat() < 0.25f) {
                this.setCurrentItemOrArmor(4, new ItemStack((this.rand.nextFloat() < 0.1f) ? Blocks.lit_pumpkin : Blocks.pumpkin));
                this.equipmentDropChances[4] = 0.0f;
            }
        }
        return p_180482_2_2;
    }
    
    public double getYOffset() {
        return super.getYOffset() - 8.0;
    }
    
    @Override
    public StatBase getAchievement() {
        return TitansAchievments.zombietitan;
    }
    
    @Override
    protected void inactDeathAction() {
        if (!this.worldObj.isRemote) {
            this.playSound("mob.zombie.death", this.getSoundVolume(), this.getSoundPitch());
            if (this.worldObj.getGameRules().getGameRuleBooleanValue("doMobLoot")) {
                this.dropFewItems(true, 0);
                this.dropEquipment(true, 0);
                this.dropRareDrop(1);
            }
            final EntityTitanSpirit entitytitan = new EntityTitanSpirit(this.worldObj);
            entitytitan.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, 0.0f);
            this.worldObj.spawnEntityInWorld(entitytitan);
            entitytitan.setVesselHunting(false);
            entitytitan.setSpiritType(6);
            entitytitan.setSubType(this.getTitanVariant());
        }
    }
    
    @Override
    protected void onTitanDeathUpdate() {
        this.dataWatcher.updateObject(6, MathHelper.clamp_float(this.getTitanHealth(), 0.0f, this.getTitanMaxHealth()));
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
        if (this.deathTicks >= 80 && this.isArmed()) {
            this.dropSword();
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
    
    public boolean attackZombieFrom(final DamageSource source, final float amount) {
        if (this.isEntityInvulnerable()) {
            return false;
        }
        if (this.isArmored() && source instanceof EntityDamageSourceIndirect) {
            return false;
        }
        if (source.getEntity() instanceof EntityZombieMinion || source.getEntity() instanceof EntityZombieTitan || source.getEntity() instanceof EntityGiantZombieBetter) {
            return false;
        }
        final Entity entity = source.getEntity();
        if (entity instanceof EntityLivingBase && !this.isEntityInvulnerable() && amount > 25.0f) {
            final List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(100.0, 100.0, 100.0));
            for (Object o : list) {
                final Entity entity2 = (Entity) o;
                if (entity2 instanceof EntityZombieTitan) {
                    final EntityZombieTitan entitypigzombie = (EntityZombieTitan) entity2;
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
    protected String getMinion() {
        return "thetitans.ZombieMinion";
    }
    
    @Override
    protected String getSpecialMinion() {
        return "thetitans.GiantMinion";
    }
    
    @Override
    protected double cap() {
        return super.cap();
    }
    
    @Override
    protected double getRegen() {
        return this.worldObj.isDaytime() ? (super.getRegen() / 3.0) : super.getRegen();
    }
    
    static class GroupData implements IEntityLivingData
    {
        public boolean field_142048_a;
        public boolean field_142046_b;
        
        private GroupData(final boolean p_i2348_2_, final boolean p_i2348_3_) {
            this.field_142048_a = false;
            this.field_142046_b = false;
            this.field_142048_a = p_i2348_2_;
            this.field_142046_b = p_i2348_3_;
        }
        
        GroupData(final EntityZombieTitan this$0, final boolean p_i2349_2_, final boolean p_i2349_3_, final Object p_i2349_4_) {
            this(p_i2349_2_, p_i2349_3_);
        }
    }
}
