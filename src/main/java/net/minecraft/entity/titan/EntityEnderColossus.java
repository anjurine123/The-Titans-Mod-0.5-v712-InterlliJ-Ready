// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan;

import java.util.ArrayList;
import com.google.common.collect.Lists;
import net.minecraft.util.ChatComponentText;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.theTitans.init.TitansAchievments;
import net.minecraft.stats.StatBase;
import net.minecraft.theTitans.init.TitanBlocks;
import net.minecraft.entity.misc.EntityItemBomb;
import net.minecraft.entity.misc.EntityXPBomb;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import net.minecraft.entity.projectile.EntitySkeletonTitanGiantArrow;
import net.minecraft.item.ItemStack;
import thehippomaster.AnimationAPI.AnimationAPI;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.projectile.EntityLightningBall;
import net.minecraft.entity.misc.EntityGammaLightning;
import net.minecraft.entity.projectile.EntityTitanFireball;
import net.minecraft.init.Blocks;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.util.StatCollector;
import net.minecraft.entity.EntityList;
import net.minecraft.util.Vec3;
import net.minecraft.theTitans.common.api.DamageSourceExtra;
import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.theTitans.world.WorldProviderVoid;
import net.minecraft.world.WorldProviderEnd;
import java.util.List;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.Entity;
import net.minecraft.potion.Potion;
import net.minecraftforge.common.ForgeHooks;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.entity.titan.minion.EntityDragonMinion;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.titan.minion.EntityEndermanMinion;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.deity.IDeity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.titan.animation.endercolossus.AnimationEnderColossusAttack1;
import net.minecraft.entity.titan.animation.endercolossus.AnimationEnderColossusAttack3;
import net.minecraft.entity.titan.animation.endercolossus.AnimationEnderColossusAttack2;
import net.minecraft.entity.titan.animation.endercolossus.AnimationEnderColossusMeteorRain;
import net.minecraft.entity.titan.animation.endercolossus.AnimationEnderColossusAntiTitanAttack;
import net.minecraft.entity.titan.animation.endercolossus.AnimationEnderColossusLightningAttack;
import net.minecraft.entity.titan.animation.endercolossus.AnimationEnderColossusLightningBall;
import net.minecraft.entity.titan.animation.endercolossus.AnimationEnderColossusChainLightning;
import net.minecraft.entity.titan.animation.endercolossus.AnimationEnderColossusDragonLightningBall;
import net.minecraft.entity.titan.animation.endercolossus.AnimationEnderColossusScream;
import net.minecraft.entity.titan.animation.endercolossus.AnimationEnderColossusStun;
import net.minecraft.entity.titan.animation.endercolossus.AnimationEnderColossusDeath;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.titan.ai.EntityAINearestTargetTitan;
import net.minecraft.entity.titan.ai.EntityAITitanLookIdle;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.titan.ai.EntityAITitanWatchClosest;
import net.minecraft.entity.titan.ai.EntityAITitanWander;
import net.minecraft.world.World;
import net.minecraft.entity.titan.minion.EntityEnderColossusCrystal;
import thehippomaster.AnimationAPI.IAnimatedEntity;

public class EntityEnderColossus extends EntityTitan implements IAnimatedEntity, ITitanHitbox
{
    private int roarcooldownTimer;
    public boolean isRevealed;
    public EntityEnderColossusCrystal healingEnderCrystal;
    public int numOfCrystals;
    public int maxNumOfCrystals;
    public final EntityTitanPart head;
    public final EntityTitanPart body;
    public final EntityTitanPart rightEye;
    public final EntityTitanPart leftEye;
    public final EntityTitanPart rightArm;
    public final EntityTitanPart leftArm;
    public final EntityTitanPart rightLeg;
    public final EntityTitanPart leftLeg;
    public boolean isStunned;
    public int destroyedCrystals;
    
    public EntityEnderColossus(final World worldIn) {
        super(worldIn);
        this.maxNumOfCrystals = 32;
        this.head = new EntityTitanPart(worldIn, this, "head", 12.0f, 12.0f);
        this.body = new EntityTitanPart(worldIn, this, "body", 10.0f, 18.0f);
        this.rightEye = new EntityTitanPart(worldIn, this, "righteye", 3.0f, 2.0f);
        this.leftEye = new EntityTitanPart(worldIn, this, "lefteye", 3.0f, 2.0f);
        this.rightArm = new EntityTitanPart(worldIn, this, "rightarm", 4.0f, 4.0f);
        this.leftArm = new EntityTitanPart(worldIn, this, "leftarm", 4.0f, 4.0f);
        this.rightLeg = new EntityTitanPart(worldIn, this, "rightleg", 4.0f, 42.0f);
        this.leftLeg = new EntityTitanPart(worldIn, this, "leftleg", 4.0f, 42.0f);
        this.maxNumOfCrystals = 20;
        this.partArray.add(this.head);
        this.partArray.add(this.body);
        this.partArray.add(this.rightEye);
        this.partArray.add(this.leftEye);
        this.partArray.add(this.rightArm);
        this.partArray.add(this.leftArm);
        this.partArray.add(this.rightLeg);
        this.partArray.add(this.leftLeg);
        this.setSize(12.0f, 72.0f);
        this.experienceValue = 1000000;
        this.tasks.addTask(6, new EntityAITitanWander(this, 200));
        this.tasks.addTask(7, new EntityAITitanWatchClosest(this, EntityTitanSpirit.class, 128.0f));
        this.tasks.addTask(8, new EntityAITitanWatchClosest(this, EntityTitan.class, 128.0f));
        this.tasks.addTask(9, new EntityAITitanWatchClosest(this, EntityPlayer.class, 64.0f));
        this.tasks.addTask(10, new EntityAITitanLookIdle(this));
        this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityIronGolemTitan.class, 0, false));
        this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntitySnowGolemTitan.class, 0, false));
    }
    
    @Override
    protected void onHitboxUpdate() {
        if (this.ticksExisted > 5) {
            this.setSize(0.5f * this.getTitanSizeMultiplier(), 3.0f * this.getTitanSizeMultiplier());
            final float f = this.renderYawOffset * 3.1415927f / 180.0f;
            final float f2 = MathHelper.sin(f);
            final float f3 = MathHelper.cos(f);
            this.head.setLocationAndAngles(this.posX, this.posY + 0.8325 * this.height, this.posZ, 0.0f, 0.0f);
            this.body.setLocationAndAngles(this.posX, this.posY + 0.575 * this.height, this.posZ, 0.0f, 0.0f);
            this.rightEye.setLocationAndAngles(this.posX + MathHelper.cos(this.rotationYawHead * 3.1415927f / 180.0f) * (0.425 * this.width) - MathHelper.sin(this.rotationYawHead * 3.1415927f / 180.0f) * (0.75 * this.width), this.posY + this.getEyeHeight(), this.posZ + MathHelper.sin(this.rotationYawHead * 3.1415927f / 180.0f) * (0.425 * this.width) + MathHelper.cos(this.rotationYawHead * 3.1415927f / 180.0f) * (0.75 * this.width), 0.0f, 0.0f);
            this.leftEye.setLocationAndAngles(this.posX - MathHelper.cos(this.rotationYawHead * 3.1415927f / 180.0f) * (0.425 * this.width) - MathHelper.sin(this.rotationYawHead * 3.1415927f / 180.0f) * (0.75 * this.width), this.posY + this.getEyeHeight(), this.posZ - MathHelper.sin(this.rotationYawHead * 3.1415927f / 180.0f) * (0.425 * this.width) + MathHelper.cos(this.rotationYawHead * 3.1415927f / 180.0f) * (0.75 * this.width), 0.0f, 0.0f);
            this.rightArm.setLocationAndAngles(this.posX + f3 * (0.625 * this.width), this.posY + 0.7875 * this.height, this.posZ + f2 * (0.625 * this.width), 0.0f, 0.0f);
            this.leftArm.setLocationAndAngles(this.posX - f3 * (0.625 * this.width), this.posY + 0.7875 * this.height, this.posZ - f2 * (0.625 * this.width), 0.0f, 0.0f);
            this.rightLeg.setLocationAndAngles(this.posX + f3 * (0.25 * this.width), this.posY, this.posZ + f2 * (0.25 * this.width), 0.0f, 0.0f);
            this.leftLeg.setLocationAndAngles(this.posX - f3 * (0.25 * this.width), this.posY, this.posZ - f2 * (0.25 * this.width), 0.0f, 0.0f);
            this.head.height = (this.isScreaming() ? (0.925f * this.getTitanSizeMultiplier()) : (0.5f * this.getTitanSizeMultiplier()));
            this.head.width = 0.5f * this.getTitanSizeMultiplier();
            this.body.height = 0.75f * this.getTitanSizeMultiplier();
            this.body.width = 0.475f * this.getTitanSizeMultiplier();
            final EntityTitanPart rightEye = this.rightEye;
            final EntityTitanPart leftEye = this.leftEye;
            final float n = 0.1f * this.getTitanSizeMultiplier();
            leftEye.height = n;
            rightEye.height = n;
            final EntityTitanPart rightEye2 = this.rightEye;
            final EntityTitanPart leftEye2 = this.leftEye;
            final float n2 = 0.125f * this.getTitanSizeMultiplier();
            leftEye2.width = n2;
            rightEye2.width = n2;
            final EntityTitanPart leftLeg = this.leftLeg;
            final EntityTitanPart rightLeg = this.rightLeg;
            final float n3 = 1.75f * this.getTitanSizeMultiplier();
            rightLeg.height = n3;
            leftLeg.height = n3;
            final EntityTitanPart leftLeg2 = this.leftLeg;
            final EntityTitanPart rightLeg2 = this.rightLeg;
            final float n4 = 0.125f * this.getTitanSizeMultiplier();
            rightLeg2.width = n4;
            leftLeg2.width = n4;
            final EntityTitanPart rightArm = this.rightArm;
            final EntityTitanPart leftArm = this.leftArm;
            final EntityTitanPart rightArm2 = this.rightArm;
            final EntityTitanPart leftArm2 = this.leftArm;
            final float n5 = 0.125f * this.getTitanSizeMultiplier();
            leftArm2.height = n5;
            rightArm2.height = n5;
            leftArm.width = n5;
            rightArm.width = n5;
            this.rightEye.rotationYaw = this.rotationYawHead;
            this.leftEye.rotationYaw = this.rotationYawHead;
            this.rightEye.rotationPitch = this.rotationPitch;
            this.leftEye.rotationPitch = this.rotationPitch;
        }
        super.onHitboxUpdate();
    }
    
    @Override
    protected void applyEntityAI() {
        this.tasks.addTask(1, new AnimationEnderColossusDeath(this));
        this.tasks.addTask(1, new AnimationEnderColossusStun(this));
        this.tasks.addTask(1, new AnimationEnderColossusScream(this));
        this.tasks.addTask(1, new AnimationEnderColossusDragonLightningBall(this));
        this.tasks.addTask(1, new AnimationEnderColossusChainLightning(this));
        this.tasks.addTask(1, new AnimationEnderColossusLightningBall(this));
        this.tasks.addTask(1, new AnimationEnderColossusLightningAttack(this));
        this.tasks.addTask(1, new AnimationEnderColossusAntiTitanAttack(this));
        this.tasks.addTask(1, new AnimationEnderColossusMeteorRain(this));
        this.tasks.addTask(1, new AnimationEnderColossusAttack2(this));
        this.tasks.addTask(1, new AnimationEnderColossusAttack3(this));
        this.tasks.addTask(1, new AnimationEnderColossusAttack1(this));
        this.targetTasks.addTask(1, new EntityAIHurtByTarget(this, true));
        if (TheTitans.TitansFFAMode) {
            this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IDeity.EnderColossusSorter));
        }
        else {
            this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IDeity.SearchForAThingToKill));
        }
    }
    
    @Override
    public double getHealthValue() {
        return super.getHealthValue() * 40.0;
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
            default: {
                return super.getAttackValue(baseDamage);
            }
        }
    }
    
    @Override
    public int getNameColor() {
        return 12632256;
    }
    
    public int getEyeLaserTime() {
        return this.dataWatcher.getWatchableObjectInt(28);
    }
    
    public void setEyeLaserTime(final int p_82215_1_) {
        this.dataWatcher.updateObject(28, p_82215_1_);
    }
    
    @Override
    public boolean alreadyHasAName() {
        return this.isRevealed;
    }
    
    @Override
    public int getTalkInterval() {
        return 100;
    }
    
    @Override
    public void readEntityFromNBT(final NBTTagCompound tagCompund) {
        super.readEntityFromNBT(tagCompund);
        this.isRevealed = tagCompund.getBoolean("Musmu");
        this.setEyeLaserTime(tagCompund.getInteger("ShootTimer"));
        this.setCanCallBackUp(tagCompund.getBoolean("CallHelp"));
        if (tagCompund.hasKey("DestroyedCrystals", 99)) {
            this.destroyedCrystals = tagCompund.getInteger("DestroyedCrystals");
        }
        this.isStunned = tagCompund.getBoolean("Stunned");
    }
    
    @Override
    public void writeEntityToNBT(final NBTTagCompound tagCompound) {
        super.writeEntityToNBT(tagCompound);
        tagCompound.setInteger("ShootTimer", this.getEyeLaserTime());
        tagCompound.setBoolean("CallHelp", this.getCanCallBackUp());
        tagCompound.setBoolean("Musmu", this.isRevealed);
        tagCompound.setInteger("DestroyedCrystals", this.destroyedCrystals);
        tagCompound.setBoolean("Stunned", this.isStunned);
    }
    
    @Override
    public double getMeleeRange() {
        return this.width + 1.25 * this.getTitanSizeMultiplier();
    }
    
    public boolean canAttackClass(final Class p_70686_1_) {
        return p_70686_1_ != this.head.getClass() && p_70686_1_ != this.body.getClass() && p_70686_1_ != this.rightEye.getClass() && p_70686_1_ != this.leftEye.getClass() && p_70686_1_ != this.rightArm.getClass() && p_70686_1_ != this.leftArm.getClass() && p_70686_1_ != this.rightLeg.getClass() && p_70686_1_ != this.leftLeg.getClass() && p_70686_1_ != EntityEnderman.class && p_70686_1_ != EntityEndermanMinion.class && p_70686_1_ != EntityEnderColossus.class && p_70686_1_ != EntityDragon.class && p_70686_1_ != EntityDragonMinion.class && p_70686_1_ != EntityEnderColossusCrystal.class;
    }
    
    @Override
    public boolean getCanSpawnHere() {
        return this.rand.nextInt(500) == 0 && this.worldObj.difficultySetting != EnumDifficulty.PEACEFUL && this.isValidLightLevel();
    }
    
    @Override
    public int getMinionSpawnRate() {
        return TheTitans.EnderColossusMinionSpawnrate;
    }
    
    @Override
    public EnumTitanStatus getTitanStatus() {
        return EnumTitanStatus.GREATER;
    }
    
    @Override
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(15, (byte) 0);
        this.dataWatcher.addObject(16, (byte) 0);
        this.dataWatcher.addObject(28, 0);
    }
    
    public boolean getCanCallBackUp() {
        return this.dataWatcher.getWatchableObjectByte(16) == 1;
    }
    
    public void setCanCallBackUp(final boolean p_82201_1_) {
        this.dataWatcher.updateObject(16, (byte)(p_82201_1_ ? 1 : 0));
    }
    
    @Override
    public int getParticleCount() {
        return 60;
    }
    
    @Override
    public String getParticles() {
        return "portal";
    }
    
    @Override
    protected void fall(float p_70069_1_) {
        this.onGround = true;
        this.isAirBorne = false;
        p_70069_1_ = ForgeHooks.onLivingFall(this, p_70069_1_);
        if (p_70069_1_ <= 0.0f) {
            return;
        }
        final PotionEffect potioneffect = this.getActivePotionEffect(Potion.jump);
        final float f1 = (potioneffect != null) ? ((float)(potioneffect.getAmplifier() + 1)) : 0.0f;
        final int i = MathHelper.ceiling_float_int(p_70069_1_ - 24.0f - f1);
        if (i > 0) {
            this.shakeNearbyPlayerCameras(50.0);
            this.playSound("thetitans:groundSmash", 20.0f, 0.9f);
            this.playSound("thetitans:titanland", 10000.0f, 1.0f);
            this.destroyBlocksInAABBTopless(this.boundingBox.expand(24.0, 1.0, 24.0));
            final List<?> list11 = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(48.0, 4.0, 48.0));
            if (list11 != null && !list11.isEmpty()) {
                for (Object o : list11) {
                    final Entity entity = (Entity) o;
                    if (entity instanceof EntityLivingBase && this.canAttackClass(entity.getClass()) && !(entity instanceof EntityTitan)) {
                        float smash = 100.0f - this.getDistanceToEntity(entity);
                        if (smash <= 1.0f) {
                            smash = 1.0f;
                        }
                        entity.attackEntityFrom(DamageSource.causeMobDamage(this), smash * 4.0f);
                        final double d0 = this.boundingBox.minX + this.boundingBox.maxX;
                        final double d2 = this.boundingBox.minZ + this.boundingBox.maxZ;
                        final double d3 = entity.posX - d0;
                        final double d4 = entity.posZ - d2;
                        final double d5 = d3 * d3 + d4 * d4;
                        entity.addVelocity(d3 / d5 * 8.0, 1.0, d4 / d5 * 8.0);
                    }
                }
            }
        }
    }
    
    protected void kill() {
        this.playSound("mob.endermen.portal", 100.0f, 0.6f);
        if (this.worldObj.provider instanceof WorldProviderEnd || this.worldObj.provider instanceof WorldProviderVoid) {
            this.setPosition(0.0, 128.0, 0.0);
        }
        else {
            this.setPosition(this.posX + (this.rand.nextDouble() - 0.5) * 48.0, 128.0, this.posZ + (this.rand.nextDouble() - 0.5) * 48.0);
        }
    }
    
    @Override
    protected int decreaseAirSupply(final int p_70682_1_) {
        return p_70682_1_;
    }
    
    protected Entity findPlayerToLookAt() {
        final EntityPlayer entityplayer = this.worldObj.getClosestPlayerToEntity(this, -1.0);
        if (entityplayer != null && !this.worldObj.isRemote && entityplayer.isEntityAlive() && this.isEntityAlive() && (this.isPlayerRegistered(entityplayer, this.rightEye) || this.isPlayerRegistered(entityplayer, this.leftEye)) && entityplayer.isEntityAlive()) {
            this.getLookHelper().setLookPositionWithEntity(entityplayer, 180.0f, 30.0f);
            this.setAttackTarget(entityplayer);
            if (entityplayer.getHeldItem() != null && entityplayer.getHeldItem().getItem() == TitanItems.ultimaBlade) {
                this.attackEntityFrom(DamageSourceExtra.causeArmorPiercingMobDamage(entityplayer), 600.0f);
            }
            else {
                this.attackChoosenEntity(entityplayer, 200.0f, 100);
                entityplayer.motionY = 1.0;
                entityplayer.addPotionEffect(new PotionEffect(Potion.confusion.id, 400, 1));
                entityplayer.addPotionEffect(new PotionEffect(Potion.moveSlowdown.id, 400, 99));
                entityplayer.addPotionEffect(new PotionEffect(Potion.blindness.id, 400, 1));
                this.setAttackTarget(entityplayer);
                this.worldObj.newExplosion(this, entityplayer.posX, entityplayer.posY, entityplayer.posZ, 8.0f, true, this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing"));
                this.playSound("thetitans:titanEnderColossusStare", Float.MAX_VALUE, 1.0f);
            }
        }
        return null;
    }
    
    protected boolean isPlayerRegistered(final EntityPlayer p_70821_1_, final EntityTitanPart part) {
        final Vec3 vec3 = p_70821_1_.getLook(1.0f).normalize();
        Vec3 vec4 = Vec3.createVectorHelper(part.posX + (this.rand.nextDouble() * part.width - part.width * 0.5) - p_70821_1_.posX, part.boundingBox.minY + this.rand.nextDouble() * part.height - (p_70821_1_.posY + p_70821_1_.getEyeHeight()), part.posZ + (this.rand.nextDouble() * part.width - part.width * 0.5) - p_70821_1_.posZ);
        final double d0 = vec4.lengthVector();
        vec4 = vec4.normalize();
        final double d2 = vec3.dotProduct(vec4);
        return d2 > 1.0 - 0.025 / d0 && p_70821_1_.canEntityBeSeen(this);
    }
    
    @Override
    public boolean canBeHurtByPlayer() {
        return this.isStunned && this.getAnimID() != 5 && !this.isEntityInvulnerable();
    }
    
    @Override
    public double getSpeed() {
        return 0.4 + this.getExtraPower() * 0.001;
    }
    
    @Override
    public boolean shouldMove() {
        return !this.isStunned && super.shouldMove();
    }
    
    @Override
    public boolean attackEntityAsMob(final Entity p_70652_1_) {
        return false;
    }
    
    public int getVerticalFaceSpeed() {
        return (this.getEyeLaserTime() >= 0) ? 180 : 40;
    }
    
    public String getCommandSenderName() {
        return StatCollector.translateToLocal("entity." + EntityList.getEntityString(this) + "." + this.getTitanVariant() + ".name");
    }
    
    @Override
    public void onLivingUpdate() {
        if (this.getAnimID() == 0) {
            this.setEyeLaserTime(this.getEyeLaserTime() - 1);
        }
        if (this.getAttackTarget() != null && this.getEyeLaserTime() <= -400 && this.getAnimID() == 0 && !this.isStunned && !this.getWaiting() && this.rand.nextInt(40) == 0) {
            this.setEyeLaserTime(100);
        }
        if (this.motionY > 1.5) {
            this.motionY *= 0.8;
        }
        if (this.destroyedCrystals < 0) {
            this.destroyedCrystals = 0;
        }
        if (this.destroyedCrystals > 12) {
            this.destroyedCrystals = 0;
            this.isStunned = true;
        }
        if (!this.isRiding() && !this.getWaiting() && !this.isStunned && this.getAnimID() == 0) {
            this.titanFly(16.0f, 6.0f, 16.0);
        }
        final EntityPlayer player = this.worldObj.getClosestPlayerToEntity(this, -1.0);
        if (player != null && this.getAttackTarget() != null && player == this.getAttackTarget()) {
            if (this.rand.nextInt(200) == 0 && this.getHealth() <= this.getEntityAttribute(SharedMonsterAttributes.maxHealth).getAttributeValue() / 100.0) {
                player.attackEntityFrom(DamageSourceExtra.mindCrush, Float.MAX_VALUE);
            }
            if (player.getAbsorptionAmount() <= 0.0f && this.ticksExisted % 5 == 0) {
                player.hurtResistantTime = 0;
                player.attackEntityFrom(DamageSourceExtra.mindCrush, 12.0f);
                player.addPotionEffect(new PotionEffect(Potion.confusion.id, 400, 1));
                if (player.getHealth() <= 15.0f) {
                    player.motionY = 1.0;
                    player.addPotionEffect(new PotionEffect(Potion.moveSlowdown.id, 400, 9));
                }
                if (player.getHealth() <= 5.0f) {
                    player.addPotionEffect(new PotionEffect(Potion.blindness.id, 400, 1));
                }
            }
            else if (player.getAbsorptionAmount() >= 0.0f && this.ticksExisted % 20 == 0) {
                player.attackEntityFrom(DamageSourceExtra.mindCrush, 12.0f);
            }
        }
        if (this.getAnimID() == 10) {
            if (this.getAnimTick() == 30 || this.getAnimTick() == 70) {
                this.func_145780_a(0, 0, 0, Blocks.stone);
            }
            if (this.getAnimTick() == 150 || this.getAnimTick() == 230) {
                this.playSound("thetitans:titanFall", 20.0f, 1.0f);
                this.playSound("thetitans:groundSmash", 20.0f, 1.0f);
                this.shakeNearbyPlayerCameras(10.0);
                this.collideWithEntities(this.leftLeg, this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.leftLeg.boundingBox.expand(48.0, 48.0, 48.0)));
                this.collideWithEntities(this.rightLeg, this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.rightLeg.boundingBox.expand(48.0, 48.0, 48.0)));
                this.collideWithEntities(this.leftLeg, this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.leftLeg.boundingBox.expand(48.0, 48.0, 48.0)));
                this.collideWithEntities(this.rightLeg, this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.rightLeg.boundingBox.expand(48.0, 48.0, 48.0)));
                this.collideWithEntities(this.leftLeg, this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.leftLeg.boundingBox.expand(48.0, 48.0, 48.0)));
                this.collideWithEntities(this.rightLeg, this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.rightLeg.boundingBox.expand(48.0, 48.0, 48.0)));
                this.collideWithEntities(this.leftLeg, this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.leftLeg.boundingBox.expand(48.0, 48.0, 48.0)));
                this.collideWithEntities(this.rightLeg, this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.rightLeg.boundingBox.expand(48.0, 48.0, 48.0)));
            }
            if (this.getAnimTick() == 240) {
                this.playSound("thetitans:distantLargeFall", 10000.0f, 1.0f);
            }
        }
        if (this.ticksExisted % 120 == 0 && this.isEntityAlive()) {
            this.playSound("thetitans:titanEnderColossusLiving", this.getSoundVolume(), this.getSoundPitch());
        }
        if (this.numOfCrystals < 0) {
            this.numOfCrystals = 0;
        }
        for (int i = 0; i < this.getParticleCount() * 5; ++i) {
            this.findPlayerToLookAt();
            this.worldObj.spawnParticle(this.getParticles(), this.posX + (this.rand.nextDouble() - 0.5) * this.width * 3.0, this.posY + this.rand.nextDouble() * this.height, this.posZ + (this.rand.nextDouble() - 0.5) * this.width * 3.0, 0.0, 0.25, 0.0);
        }
        final float fl = this.getBrightness(1.0f);
        if (fl > 0.5f && !this.worldObj.provider.hasNoSky && this.worldObj.isDaytime() && !this.worldObj.isRemote) {
            this.rotationPitch = this.rotationYawHead / 6.0f;
            this.rotationYawHead = -90.0f;
        }
        this.meleeTitan = true;
        if (this.isStunned || this.deathTicks > 0) {
            this.motionX *= 0.0;
            this.motionZ *= 0.0;
        }
        for (int j = 0; j < 3; ++j) {
            if (this.getAnimID() == 2 && this.getAnimTick() >= 40 && this.getAnimTick() <= 80 && this.getAttackTarget() != null && !this.worldObj.isRemote) {
                for (int it = 0; it < 2; ++it) {
                    final double d2 = this.getAttackTarget().posX + this.getRNG().nextGaussian() * 64.0;
                    final double d3 = this.getAttackTarget().posY + 150.0 + this.getRNG().nextGaussian() * 32.0;
                    final double d4 = this.getAttackTarget().posZ + this.getRNG().nextGaussian() * 64.0;
                    final double d5 = this.getAttackTarget().posX - d2;
                    final double d6 = this.getAttackTarget().posY - d3;
                    final double d7 = this.getAttackTarget().posZ - d4;
                    final EntityTitanFireball entitylargefireball1 = new EntityTitanFireball(this.worldObj, this, d5, d6, d7, 4);
                    entitylargefireball1.posX = d2;
                    entitylargefireball1.posY = d3;
                    entitylargefireball1.posZ = d4;
                    this.worldObj.spawnEntityInWorld(entitylargefireball1);
                    entitylargefireball1.setFireballID(4);
                }
            }
        }
        if ((this.getAnimID() == 3 && this.getAnimTick() == 20) || (this.getAnimID() == 4 && this.getAnimTick() == 10) || (this.getAnimID() == 11 && this.getAnimTick() == 10)) {
            this.playSound("thetitans:lightningCharge", 100.0f, 1.0f);
        }
        if (this.getAnimID() == 3 && this.getAnimTick() == 64) {
            this.playSound("thetitans:lightningThrow", 100.0f, 1.0f);
            final double d8 = 24.0;
            final Vec3 vec3 = this.getLook(1.0f);
            final double dx = vec3.xCoord * d8;
            final double dz = vec3.zCoord * d8;
            final float da = (float)this.getAttackValue(15.0);
            final int i2 = this.getKnockbackAmount();
            this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, this.posX + dx, this.posY + (this.isChild() ? 9.0 : 18.0), this.posZ + dz, 1.0f, 0.0f, 1.0f));
            if (this.getAttackTarget() != null) {
                this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, this.getAttackTarget().posX, this.getAttackTarget().posY, this.getAttackTarget().posZ, 1.0f, 0.0f, 1.0f));
                this.attackChoosenEntity(this.getAttackTarget(), da, i2);
                final EntityLivingBase attackTarget = this.getAttackTarget();
                attackTarget.motionY += 1.0f + this.rand.nextFloat();
                this.worldObj.newExplosion(this, this.getAttackTarget().posX, this.getAttackTarget().posY, this.getAttackTarget().posZ, 2.0f, false, false);
                this.worldObj.newExplosion(this, this.posX + dx, this.posY + 26.0, this.posZ + dz, 1.0f, false, false);
                this.getAttackTarget().attackEntityFrom(DamageSourceExtra.lightningBolt, da);
                final List<?> list1 = this.worldObj.getEntitiesWithinAABBExcludingEntity(this.getAttackTarget(), this.getAttackTarget().boundingBox.expand(4.0, 4.0, 4.0));
                if (list1 != null && !list1.isEmpty()) {
                    for (Object value : list1) {
                        final Entity entity1 = (Entity) value;
                        if (entity1 instanceof EntityLivingBase && this.canAttackClass(entity1.getClass())) {
                            this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, entity1.posX, entity1.posY, entity1.posZ, 1.0f, 0.0f, 1.0f));
                            this.attackChoosenEntity(entity1, da, 0);
                            if (!(entity1 instanceof EntityTitan)) {
                                entity1.motionY += 1.0f + this.rand.nextFloat();
                            }
                            final List<?> list2 = this.worldObj.getEntitiesWithinAABBExcludingEntity(entity1, entity1.boundingBox.expand(4.0, 4.0, 4.0));
                            if (list2 != null && !list2.isEmpty()) {
                                for (Object object : list2) {
                                    final Entity entity2 = (Entity) object;
                                    if (entity2 != entity1 && entity2 instanceof EntityLivingBase && this.canAttackClass(entity2.getClass())) {
                                        this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, entity2.posX, entity2.posY, entity2.posZ, 1.0f, 0.0f, 1.0f));
                                        this.attackChoosenEntity(entity2, da, 0);
                                        if (!(entity2 instanceof EntityTitan)) {
                                            entity2.motionY += 1.0f + this.rand.nextFloat();
                                        }
                                        final List<?> list3 = this.worldObj.getEntitiesWithinAABBExcludingEntity(entity2, entity2.boundingBox.expand(4.0, 4.0, 4.0));
                                        if (list3 != null && !list3.isEmpty()) {
                                            for (Object o : list3) {
                                                final Entity entity3 = (Entity) o;
                                                if (entity3 != entity2 && entity3 instanceof EntityLivingBase && this.canAttackClass(entity3.getClass())) {
                                                    this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, entity3.posX, entity3.posY, entity3.posZ, 1.0f, 0.0f, 1.0f));
                                                    this.attackChoosenEntity(entity3, da, 0);
                                                    if (!(entity3 instanceof EntityTitan)) {
                                                        entity3.motionY += 1.0f + this.rand.nextFloat();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (this.getAnimID() == 4 && this.getAnimTick() == 50 && this.getAttackTarget() != null) {
            this.playSound("thetitans:lightningThrow", 100.0f, 1.0f);
            final double d8 = 24.0;
            final Vec3 vec3 = this.getLook(1.0f);
            final double dx = vec3.xCoord * d8;
            final double dz = vec3.zCoord * d8;
            this.worldObj.newExplosion(this, this.posX + dx, this.posY + d8, this.posZ + dz, 1.0f, false, false);
            this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, this.posX + dx, this.posY + d8, this.posZ + dz, 1.0f, 0.0f, 1.0f));
            this.worldObj.newExplosion(this, this.getAttackTarget().posX, this.getAttackTarget().posY, this.getAttackTarget().posZ, 2.0f, false, false);
            this.getAttackTarget().attackEntityFrom(DamageSourceExtra.lightningBolt, 100.0f);
            this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, this.getAttackTarget().posX, this.getAttackTarget().posY, this.getAttackTarget().posZ, 1.0f, 0.0f, 1.0f));
            final double d9 = this.getAttackTarget().posX - this.posX;
            final double d10 = this.getAttackTarget().posY - d8 - this.posY;
            final double d11 = this.getAttackTarget().posZ - this.posZ;
            final EntityLightningBall entitylargefireball2 = new EntityLightningBall(this.worldObj, this, d9, d10, d11);
            entitylargefireball2.posX = this.posX + vec3.xCoord * d8;
            entitylargefireball2.posY = this.posY + d8;
            entitylargefireball2.posZ = this.posZ + vec3.zCoord * d8;
            this.worldObj.spawnEntityInWorld(entitylargefireball2);
        }
        if (this.getAnimID() == 11 && this.getAnimTick() == 50 && this.getAttackTarget() != null && !this.worldObj.isRemote) {
            this.playSound("thetitans:lightningThrow", 100.0f, 1.0f);
            final double d8 = 24.0;
            final Vec3 vec3 = this.getLook(1.0f);
            final double dx = vec3.xCoord * d8;
            final double dz = vec3.zCoord * d8;
            this.worldObj.newExplosion(this, this.getAttackTarget().posX, this.getAttackTarget().posY, this.getAttackTarget().posZ, 2.0f, false, false);
            this.worldObj.newExplosion(this, this.posX + dx, this.posY + d8, this.posZ + dz, 1.0f, false, false);
            this.getAttackTarget().attackEntityFrom(DamageSourceExtra.lightningBolt, 100.0f);
            this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, this.posX + dx, this.posY + d8, this.posZ + dz, 1.0f, 0.0f, 1.0f));
            this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, this.posX + dx, this.posY + d8, this.posZ + dz, 1.0f, 0.0f, 1.0f));
            this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, this.posX + dx, this.posY + d8, this.posZ + dz, 1.0f, 0.0f, 1.0f));
            this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, this.posX + dx, this.posY + d8, this.posZ + dz, 1.0f, 0.0f, 1.0f));
            this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, this.getAttackTarget().posX, this.getAttackTarget().posY, this.getAttackTarget().posZ, 1.0f, 0.0f, 1.0f));
            final EntityDragonMinion entitychicken = new EntityDragonMinion(this.worldObj);
            entitychicken.forceNewTarget = false;
            entitychicken.targetX = this.getAttackTarget().posX;
            entitychicken.targetY = this.getAttackTarget().posY;
            entitychicken.targetZ = this.getAttackTarget().posZ;
            entitychicken.setLocationAndAngles(this.posX + dx, this.posY + d8, this.posZ + dz, this.rotationYaw, 0.0f);
            entitychicken.addVelocity(vec3.xCoord * 10.0, vec3.yCoord * 10.0, vec3.zCoord * 10.0);
            entitychicken.onSpawnWithEgg(null);
            entitychicken.setAttackTarget(this.getAttackTarget());
            this.worldObj.spawnEntityInWorld(entitychicken);
            entitychicken.master = this;
            entitychicken.playSound("mob.enderdragon.growl", 10.0f, 1.0f);
            entitychicken.playSound("mob.enderdragon.growl", 10.0f, 1.0f);
            entitychicken.playSound("mob.enderdragon.growl", 10.0f, 1.0f);
            entitychicken.playSound("mob.enderdragon.growl", 10.0f, 1.0f);
            entitychicken.playSound("mob.enderdragon.growl", 10.0f, 1.0f);
            entitychicken.playSound("mob.enderdragon.growl", 10.0f, 1.0f);
            entitychicken.playSound("mob.enderdragon.growl", 10.0f, 1.0f);
            entitychicken.playSound("mob.enderdragon.growl", 10.0f, 1.0f);
            ++this.numSpecialMinions;
        }
        if (this.getAnimID() == 13 && this.getAnimTick() == 50 && this.getAttackTarget() != null && !this.worldObj.isRemote) {
            final float da2 = (float)this.getAttackValue(15.0);
            final int i6 = this.getKnockbackAmount();
            this.attackChoosenEntity(this.getAttackTarget(), da2 * 3.0f, i6);
            final EntityLivingBase attackTarget2 = this.getAttackTarget();
            attackTarget2.motionY += 1.0f + this.rand.nextFloat();
            this.worldObj.newExplosion(this, this.getAttackTarget().posX, this.getAttackTarget().posY, this.getAttackTarget().posZ, 2.0f, false, false);
            this.getAttackTarget().attackEntityFrom(DamageSourceExtra.lightningBolt, da2);
            this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, this.getAttackTarget().posX, this.getAttackTarget().posY, this.getAttackTarget().posZ, 1.0f, 0.0f, 1.0f));
            final List<?> list4 = this.worldObj.getEntitiesWithinAABBExcludingEntity(this.getAttackTarget(), this.getAttackTarget().boundingBox.expand(12.0, 12.0, 12.0));
            if (list4 != null && !list4.isEmpty()) {
                for (Object o : list4) {
                    final Entity entity4 = (Entity) o;
                    if (entity4 instanceof EntityLivingBase && this.canAttackClass(entity4.getClass())) {
                        this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, entity4.posX, entity4.posY, entity4.posZ, 1.0f, 0.0f, 1.0f));
                        this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, entity4.posX, entity4.posY, entity4.posZ, 1.0f, 0.0f, 1.0f));
                        this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, entity4.posX, entity4.posY, entity4.posZ, 1.0f, 0.0f, 1.0f));
                        this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, entity4.posX, entity4.posY, entity4.posZ, 1.0f, 0.0f, 1.0f));
                        this.attackChoosenEntity(entity4, da2, 0);
                        if (!(entity4 instanceof EntityTitan)) {
                            entity4.motionY += 1.0f + this.rand.nextFloat();
                        }
                    }
                }
            }
        }
        if (!AnimationAPI.isEffectiveClient() && this.getEyeLaserTime() < 0 && this.getAttackTarget() != null && !this.isStunned && this.getAnimID() == 0) {
            final double d12 = this.getDistanceToEntity(this.getAttackTarget());
            if (d12 < this.getMeleeRange()) {
                switch (this.rand.nextInt(4)) {
                    case 0: {
                        AnimationAPI.sendAnimPacket(this, 6);
                        this.setAnimID(6);
                        break;
                    }
                    case 1: {
                        AnimationAPI.sendAnimPacket(this, 7);
                        this.setAnimID(7);
                        break;
                    }
                    case 2: {
                        AnimationAPI.sendAnimPacket(this, 9);
                        this.setAnimID(9);
                        break;
                    }
                    case 3: {
                        if (this.getAttackTarget() instanceof EntityTitan || this.getAttackTarget().height >= 6.0f || this.getAttackTarget().posY > this.posY + 6.0) {
                            AnimationAPI.sendAnimPacket(this, 1);
                            this.setAnimID(1);
                            break;
                        }
                        AnimationAPI.sendAnimPacket(this, 7);
                        this.setAnimID(7);
                        break;
                    }
                }
            }
            else if (this.getRNG().nextInt(80) == 0) {
                switch (this.rand.nextInt(6)) {
                    case 0: {
                        AnimationAPI.sendAnimPacket(this, 4);
                        this.setAnimID(4);
                        break;
                    }
                    case 1: {
                        if (this.rand.nextInt(25) == 0) {
                            AnimationAPI.sendAnimPacket(this, 5);
                            this.setAnimID(5);
                            break;
                        }
                        AnimationAPI.sendAnimPacket(this, 2);
                        this.setAnimID(2);
                        break;
                    }
                    case 2: {
                        AnimationAPI.sendAnimPacket(this, 3);
                        this.setAnimID(3);
                        break;
                    }
                    case 3: {
                        AnimationAPI.sendAnimPacket(this, 11);
                        this.setAnimID(11);
                        break;
                    }
                    case 4: {
                        AnimationAPI.sendAnimPacket(this, 13);
                        this.setAnimID(13);
                        break;
                    }
                    case 5: {
                        AnimationAPI.sendAnimPacket(this, 2);
                        this.setAnimID(2);
                        break;
                    }
                }
            }
        }
        if (this.getAnimID() == 8) {
            if (this.getAnimTick() == 15) {
                this.worldObj.playSoundEffect(this.head.posX, this.head.posY, this.head.posZ, "random.explode", 10.0f, (1.0f + (this.worldObj.rand.nextFloat() - this.worldObj.rand.nextFloat()) * 0.2f) * 0.7f);
                for (int j = 0; j < 50; ++j) {
                    this.worldObj.spawnParticle("largeexplode", this.head.posX + (this.rand.nextDouble() - 0.5) * this.head.width, this.head.posY + this.rand.nextDouble() * this.head.height, this.head.posZ + (this.rand.nextDouble() - 0.5) * this.head.width, 0.0, 0.0, 0.0);
                    this.worldObj.spawnParticle("explode", this.head.posX + (this.rand.nextDouble() - 0.5) * this.head.width, this.head.posY + this.rand.nextDouble() * this.head.height, this.head.posZ + (this.rand.nextDouble() - 0.5) * this.head.width, 0.0, 0.0, 0.0);
                }
            }
            if (this.getAnimTick() == 20) {
                this.playSound("thetitans:titanEnderColossusScream", this.getSoundVolume(), 1.25f);
            }
            if (this.getAnimTick() == 90) {
                this.playSound("thetitans:titanFall", 20.0f, 1.0f);
                this.playSound("thetitans:groundSmash", 20.0f, 1.0f);
                this.shakeNearbyPlayerCameras(10.0);
                this.collideWithEntities(this.leftLeg, this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.leftLeg.boundingBox.expand(48.0, 48.0, 48.0)));
                this.collideWithEntities(this.rightLeg, this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.rightLeg.boundingBox.expand(48.0, 48.0, 48.0)));
                this.collideWithEntities(this.leftLeg, this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.leftLeg.boundingBox.expand(48.0, 48.0, 48.0)));
                this.collideWithEntities(this.rightLeg, this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.rightLeg.boundingBox.expand(48.0, 48.0, 48.0)));
            }
            if (this.getAnimTick() >= 360) {
                this.isStunned = false;
            }
            else {
                this.setAttackTarget(null);
                this.isStunned = true;
            }
        }
        if (this.isStunned) {
            this.setAttackTarget(null);
            AnimationAPI.sendAnimPacket(this, 8);
        }
        if (this.isWet() && !this.isInWater() && this.getAnimID() != 5) {
            AnimationAPI.sendAnimPacket(this, 5);
            this.setAnimID(5);
        }
        this.setCurrentItemOrArmor(0, new ItemStack(Blocks.dragon_egg));
        if (this.ridingEntity != null && this.ridingEntity instanceof EntityDragon) {
            final float n = this.ridingEntity.rotationYaw - 180.0f;
            this.rotationYaw = n;
            this.renderYawOffset = n;
        }
        if (this.rand.nextInt(400) == 0 && this.ridingEntity == null && this.getAttackTarget() != null && this.getHealth() <= this.getMaxHealth() / 100.0f) {
            final EntityDragon entitydragon = new EntityDragon(this.worldObj);
            final int k = MathHelper.floor_double(this.posX);
            final int l = MathHelper.floor_double(this.posY);
            final int m = MathHelper.floor_double(this.posZ);
            entitydragon.setLocationAndAngles(k + 0.5, l, m + 0.5, this.rotationYaw, 0.0f);
            entitydragon.onSpawnWithEgg(null);
            this.worldObj.spawnEntityInWorld(entitydragon);
            entitydragon.playSound("mob.enderdragon.growl", 10.0f, 1.0f);
            entitydragon.playSound("mob.enderdragon.growl", 10.0f, 1.0f);
            entitydragon.playSound("mob.enderdragon.growl", 10.0f, 1.0f);
            entitydragon.playSound("mob.enderdragon.growl", 10.0f, 1.0f);
            entitydragon.playSound("mob.enderdragon.growl", 10.0f, 1.0f);
            entitydragon.playSound("mob.enderdragon.growl", 10.0f, 1.0f);
            entitydragon.playSound("mob.enderdragon.growl", 10.0f, 1.0f);
            entitydragon.playSound("mob.enderdragon.growl", 10.0f, 1.0f);
            this.mountEntity(entitydragon);
        }
        final List<?> list5 = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(256.0, 256.0, 256.0));
        if (list5 != null && !list5.isEmpty()) {
            for (Object o : list5) {
                final Entity entity5 = (Entity) o;
                if (entity5 != null && this.getAttackTarget() != null && entity5 instanceof EntityDragon) {
                    ((EntityDragon) entity5).targetX = this.getAttackTarget().posX;
                    ((EntityDragon) entity5).targetY = this.getAttackTarget().posY;
                    ((EntityDragon) entity5).targetZ = this.getAttackTarget().posZ;
                } else if (entity5 != null && this.getAttackTarget() == null && entity5 instanceof EntityDragon && entity5.riddenByEntity == null) {
                    ((EntityDragon) entity5).targetX = this.posX;
                    ((EntityDragon) entity5).targetY = this.posY + 60.0;
                    ((EntityDragon) entity5).targetZ = this.posZ;
                }
            }
        }
        if (this.isEntityAlive()) {
            ++this.roarcooldownTimer;
        }
        if (this.roarcooldownTimer == 0) {
            this.setScreaming(true);
            if (this.worldObj.isDaytime() && !this.worldObj.provider.hasNoSky && !this.worldObj.isRemote) {
                this.worldObj.setWorldTime(this.worldObj.getWorldTime() + 14000L);
            }
        }
        if (this.roarcooldownTimer >= 60 || !this.isEntityAlive()) {
            this.roarcooldownTimer = -(400 - this.rand.nextInt(200));
            this.setScreaming(false);
        }
        super.onLivingUpdate();
    }
    
    @Override
    protected void updateAITasks() {
        if (this.getEyeLaserTime() >= 0 && !this.worldObj.isRemote && this.ticksExisted % 4 == 0) {
            for (int i = 0; i < 2; ++i) {
                final Vec3 vec3 = this.getLookVec();
                final double x = (i == 1) ? this.leftEye.posX : this.rightEye.posX;
                final double y = ((i == 1) ? this.leftEye.posY : this.rightEye.posY) + 1.0;
                final double z = (i == 1) ? this.leftEye.posZ : this.rightEye.posZ;
                final double dx = x + vec3.xCoord * 300.0;
                final double dy = y + vec3.yCoord * 300.0;
                final double dz = z + vec3.zCoord * 300.0;
                double d0 = dx - x;
                double d2 = dy - y;
                double d3 = dz - z;
                if (this.getAttackTarget() != null) {
                    d0 = this.getAttackTarget().posX - x;
                    d2 = this.getAttackTarget().posY - y;
                    d3 = this.getAttackTarget().posZ - z;
                }
                final EntitySkeletonTitanGiantArrow entityarrow = new EntitySkeletonTitanGiantArrow(this.worldObj, this, d0, d2, d3);
                entityarrow.posX = x;
                entityarrow.posY = y;
                entityarrow.posZ = z;
                this.worldObj.spawnEntityInWorld(entityarrow);
                entityarrow.setInvisible(true);
            }
        }
        if (this.ticksExisted % 20 == 0 && this.numOfCrystals < this.maxNumOfCrystals && !this.worldObj.isRemote) {
            final EntityEnderColossusCrystal entitychicken = new EntityEnderColossusCrystal(this.worldObj);
            entitychicken.setLocationAndAngles(this.posX, this.posY + this.height * 2.0f, this.posZ, this.rotationYawHead, 0.0f);
            entitychicken.onSpawnWithEgg(null);
            this.worldObj.spawnEntityInWorld(entitychicken);
            ++this.numOfCrystals;
            entitychicken.owner = this;
            entitychicken.motionY = 2.0;
            this.worldObj.createExplosion(entitychicken, entitychicken.posX, entitychicken.posY, entitychicken.posZ, 6.0f, false);
        }
        super.updateAITasks();
    }
    
    protected String getRoarSound() {
        return "thetitans:titanEnderColossusRoar";
    }
    
    protected String getLivingSound() {
        return null;
    }
    
    @Override
    protected String getHurtSound() {
        return "thetitans:titanEnderColossusGrunt";
    }
    
    @Override
    protected String getDeathSound() {
        return "thetitans:titanEnderColossusDeath";
    }
    
    protected void func_145780_a(final int p_145780_1_, final int p_145780_2_, final int p_145780_3_, final Block p_145780_4_) {
        this.playSound("thetitans:titanStep", this.getTitanSizeMultiplier(), 0.85f);
        this.shakeNearbyPlayerCameras(8.0);
        final float f3 = this.rotationYaw * 3.1415927f / 180.0f;
        final float f4 = MathHelper.sin(f3);
        final float f5 = MathHelper.cos(f3);
        this.collideWithEntities(this.leftLeg, this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.leftLeg.boundingBox.expand(1.0, 1.0, 1.0).offset(f4 * 10.0f, 0.0, f5 * 10.0f)));
        this.collideWithEntities(this.rightLeg, this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.rightLeg.boundingBox.expand(1.0, 1.0, 1.0).offset(f4 * 10.0f, 0.0, f5 * 10.0f)));
    }
    
    protected Item getDropItem() {
        return Items.ender_eye;
    }
    
    protected void dropFewItems(final boolean p_70628_1_, final int p_70628_2_) {
        if (this.deathTicks > 0) {
            for (int x = 0; x < 90; ++x) {
                final EntityXPBomb entitylargefireball = new EntityXPBomb(this.worldObj, this.posX, this.posY + 4.0, this.posZ);
                entitylargefireball.setPosition(this.posX, this.posY + 4.0, this.posZ);
                ++entitylargefireball.motionY;
                entitylargefireball.setXPCount(26000);
                this.worldObj.spawnEntityInWorld(entitylargefireball);
            }
            for (int x = 0; x < 16; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Items.ender_eye));
                itembomb.setItemCount(64 + this.rand.nextInt(64 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 16; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Items.ender_pearl));
                itembomb.setItemCount(64 + this.rand.nextInt(64 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 12; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Blocks.end_stone));
                itembomb.setItemCount(64 + this.rand.nextInt(64 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 12; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Blocks.obsidian));
                itembomb.setItemCount(64 + this.rand.nextInt(64 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 8; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Blocks.coal_block));
                itembomb.setItemCount(64 + this.rand.nextInt(64 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 6; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Blocks.iron_block));
                itembomb.setItemCount(64 + this.rand.nextInt(64 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 4; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Blocks.gold_block));
                itembomb.setItemCount(64 + this.rand.nextInt(64 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 2; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Blocks.emerald_block));
                itembomb.setItemCount(64 + this.rand.nextInt(64 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 2; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Blocks.diamond_block));
                itembomb.setItemCount(64 + this.rand.nextInt(64 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 1; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(TitanBlocks.harcadium_block));
                itembomb.setItemCount(64 + this.rand.nextInt(64 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 1; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(TitanItems.voidItem));
                itembomb.setItemCount(32 + this.rand.nextInt(32 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 1; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Blocks.bedrock));
                itembomb.setItemCount(16 + this.rand.nextInt(16 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 1; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Items.golden_apple, 1, 1));
                itembomb.setItemCount(64 + this.rand.nextInt(64 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 1; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Blocks.dragon_egg));
                itembomb.setItemCount(64 + this.rand.nextInt(64 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 5; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Blocks.end_portal_frame));
                itembomb.setItemCount(12);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 1; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(TitanItems.voidSword));
                itembomb.setItemCount(1);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
        }
    }
    
    protected void dropRareDrop(final int p_70600_1_) {
        switch (this.rand.nextInt(3)) {
            case 0: {
                this.entityDropItem(new ItemStack(Items.golden_apple, 64, 1), 0.0f);
                break;
            }
            case 1: {
                this.dropItem(Items.diamond_sword, 64);
                break;
            }
            case 2: {
                this.dropItem(Items.name_tag, 64);
                break;
            }
        }
    }
    
    @Override
    public StatBase getAchievement() {
        return TitansAchievments.endercolossus;
    }
    
    public float getEyeHeight() {
        return 0.9f * this.height;
    }
    
    public boolean isScreaming() {
        return this.dataWatcher.getWatchableObjectByte(15) > 0;
    }
    
    @SideOnly(Side.CLIENT)
    public int getBrightnessForRender(final float p_70070_1_) {
        return 15728880;
    }
    
    public float getBrightness(final float p_70013_1_) {
        return 1.0f;
    }
    
    public void setScreaming(final boolean p_70819_1_) {
        if (!this.worldObj.isRemote) {
            this.dataWatcher.updateObject(15, (byte)(p_70819_1_ ? 1 : 0));
        }
        if (p_70819_1_) {
            this.playSound(this.getRoarSound(), this.getSoundVolume(), 1.0f);
        }
    }
    
    @Override
    public IEntityLivingData onSpawnWithEgg(final IEntityLivingData p_180482_2_) {
        final IEntityLivingData p_180482_2_2 = super.onSpawnWithEgg(p_180482_2_);
        this.playSound(this.getRoarSound(), this.getSoundVolume(), 1.0f);
        this.setScreaming(true);
        this.setCanCallBackUp(true);
        this.setRoarCooldownTimer(-20 - this.rand.nextInt(20));
        final List<?> list11 = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(256.0, 256.0, 256.0));
        if (list11 != null && !list11.isEmpty()) {
            for (Object object : list11) {
                final Entity entity = (Entity) object;
                if (entity != null && entity instanceof EntityWitherzilla) {
                    final List<?> list12 = this.worldObj.getEntitiesWithinAABBExcludingEntity(entity, entity.boundingBox.expand(256.0, 256.0, 256.0));
                    if (list12 != null && !list12.isEmpty()) {
                        for (Object o : list12) {
                            final Entity entity2 = (Entity) o;
                            if (entity2 != null && entity2 instanceof EntityPlayer) {
                                ((EntityPlayer) entity2).addChatMessage(new ChatComponentText(StatCollector.translateToLocal("dialog.witherzilla.endercolossus")));
                            }
                        }
                    }
                }
            }
        }
        return p_180482_2_2;
    }
    
    protected boolean canDespawn() {
        return false;
    }
    
    public double getYOffset() {
        return super.getYOffset() - 1.0;
    }
    
    @Override
    protected void inactDeathAction() {
        if (!this.worldObj.isRemote) {
            this.playSound("mob.endermen.death", this.getSoundVolume(), this.getSoundPitch());
            if (this.worldObj.getGameRules().getGameRuleBooleanValue("doMobLoot")) {
                this.dropFewItems(true, 0);
                this.dropEquipment(true, 0);
                this.dropRareDrop(1);
            }
            final EntityTitanSpirit entitytitan = new EntityTitanSpirit(this.worldObj);
            entitytitan.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, 0.0f);
            this.worldObj.spawnEntityInWorld(entitytitan);
            entitytitan.setVesselHunting(false);
            entitytitan.setSpiritType(10);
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
    
    public int getRoarCooldownTimer() {
        return this.roarcooldownTimer;
    }
    
    public void setRoarCooldownTimer(final int roarcooldownTimer) {
        this.roarcooldownTimer = roarcooldownTimer;
    }
    
    public boolean canBeCollidedWith() {
        return false;
    }
    
    @Override
    public boolean attackEntityFrom(final DamageSource source, final float amount) {
        if (source.getEntity() instanceof EntityPlayer && !this.worldObj.isRemote) {
            this.setAttackTarget((EntityLivingBase)source.getEntity());
            this.setRevengeTarget((EntityLivingBase)source.getEntity());
        }
        return !this.isEntityInvulnerable() && this.getAnimID() != 5 && !(source.getEntity() instanceof EntityEndermanMinion) && !(source.getEntity() instanceof EntityEnderColossus) && !(source.getEntity() instanceof EntityDragon) && !(source.getEntity() instanceof EntityDragonMinion) && super.attackEntityFrom(source, amount);
    }
    
    @Override
    public boolean attackEntityFromPart(final EntityTitanPart p_70965_1_, final DamageSource source, final float amount) {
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
        return "thetitans.EndermanMinion";
    }
    
    @Override
    protected String getSpecialMinion() {
        return "thetitans.EnderDragonMinion";
    }
    
    @Override
    protected double cap() {
        return super.cap();
    }
}
