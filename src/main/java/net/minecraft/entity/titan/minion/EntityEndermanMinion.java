// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.minion;

import net.minecraft.entity.projectile.EntityBlazeMinionFireball;
import net.minecraft.entity.projectile.EntityPotion;
import net.minecraft.entity.projectile.EntityHarcadiumArrow;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.util.EntityDamageSourceIndirect;
import net.minecraft.theTitans.common.api.DamageSourceExtra;
import net.minecraft.init.Items;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.living.EnderTeleportEvent;
import net.minecraft.entity.misc.EntityXPBomb;
import java.util.List;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import java.util.UUID;
import net.minecraft.util.MathHelper;
import net.minecraft.theTitans.client.ClientProxy;
import net.minecraft.entity.monster.EntityGolem;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.boss.EntityDragonPart;
import net.minecraft.entity.IEntityMultiPart;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Vec3;
import net.minecraft.item.Item;
import net.minecraft.init.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.titan.EntityTitan;
import net.minecraft.util.StatCollector;
import net.minecraft.entity.titan.ai.EntityAINearestTargetTitan;
import net.minecraft.entity.deity.IDeity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.titan.ai.EntityAIHurtByTargetTitan;
import net.minecraft.entity.titan.EntityEnderColossus;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIAttackOnCollide;
import net.minecraft.entity.ai.EntityAIMoveTowardsRestriction;
import net.minecraft.entity.titan.ai.EntityAIBreakDoorMinion;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.world.World;
import net.minecraft.entity.ai.EntityAIArrowAttack;
import net.minecraft.block.Block;
import java.util.IdentityHashMap;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.IRangedAttackMob;
import net.minecraft.entity.monster.EntityEnderman;

public class EntityEndermanMinion extends EntityEnderman implements IRangedAttackMob, ITemplar
{
    @Deprecated
    private static boolean[] carriableBlocks;
    public EntityLiving master;
    public int randomSoundDelay;
    private static IdentityHashMap<Block, Boolean> carriable;
    public EntityLiving entityToHeal;
    private int attackPattern;
    private final EntityAIArrowAttack aiArrowAttack;
    public int deathTicks;
    
    public EntityEndermanMinion(final World worldIn) {
        super(worldIn);
        this.aiArrowAttack = new EntityAIArrowAttack(this, 1.0, 5, 64.0f);
        this.setSize(0.5f, 2.88f);
        this.stepHeight = 1.0f;
        this.getNavigator().setBreakDoors(true);
        this.getNavigator().setEnterDoors(true);
        this.getNavigator().setCanSwim(true);
        this.getNavigator().setAvoidsWater(true);
        this.tasks.addTask(1, new EntityAISwimming(this));
        this.tasks.addTask(0, new EntityAIBreakDoorMinion(this));
        this.tasks.addTask(1, new EntityAIMoveTowardsRestriction(this, 1.2));
        this.tasks.addTask(2, new EntityAIAttackOnCollide(this, 1.0, true));
        this.tasks.addTask(7, new EntityAIWander(this, 0.5));
        this.tasks.addTask(8, new EntityAIWatchClosest(this, EntityPlayer.class, 16.0f));
        this.tasks.addTask(8, new EntityAILookIdle(this));
        this.tasks.addTask(0, new EntityAIFindEntityNearestInjuredAlly(this));
        this.targetTasks.addTask(0, new EntityAIHurtByTargetTitan(this, true, new Class[] { EntityEndermanMinion.class, EntityEnderColossus.class, EntityDragonMinion.class }));
        if (TheTitans.TitansFFAMode) {
            this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IDeity.EnderColossusSorter));
        }
        else {
            this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLiving.class, 0, false, false, IDeity.SearchForAThingToKill));
        }
    }
    
    public String getCommandSenderName() {
        if (this.getMinionType() == EnumMinionType.LORD) {
            return "Trojan, Lord of Deception";
        }
        return StatCollector.translateToLocal("entity.Enderman.name") + " " + StatCollector.translateToLocal("invertrank." + this.getMinionType().getKey());
    }
    
    public void setDead() {
        if (this.getMinionType() == EnumMinionType.LORD) {
            if (this.worldObj.isRemote && !this.worldObj.blockExists((int)this.posX, (int)this.posY, (int)this.posZ)) {
                super.setDead();
            }
            if (this.deathTicks > 0 || this.getHealth() <= 0.0f) {
                super.setDead();
                if (this.master != null && this.master instanceof EntityTitan) {
                    ((EntityTitan)this.master).retractMinionNumFromType(this.getMinionType());
                }
            }
        }
        else {
            super.setDead();
            if (this.master != null && this.master instanceof EntityTitan) {
                ((EntityTitan)this.master).retractMinionNumFromType(this.getMinionType());
            }
        }
    }
    
    public boolean isAIEnabled() {
        return true;
    }
    
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.setMinionType(this.getMinionTypeInt());
    }
    
    public boolean canAttackClass(final Class p_70686_1_) {
        return p_70686_1_ != EntityEnderman.class && p_70686_1_ != EntityEndermanMinion.class && p_70686_1_ != EntityEnderColossus.class && p_70686_1_ != EntityDragon.class && p_70686_1_ != EntityDragonMinion.class && p_70686_1_ != EntityEnderColossusCrystal.class;
    }
    
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(19, 0);
        this.dataWatcher.addObject(20, (byte) 0);
    }
    
    public boolean isScreaming() {
        return this.dataWatcher.getWatchableObjectByte(20) > 0;
    }
    
    public void setScreaming(final boolean p_70819_1_) {
        this.dataWatcher.updateObject(20, (byte)(p_70819_1_ ? 1 : 0));
    }
    
    public String getSummonName() {
        return "EndermanMinion";
    }
    
    public void setCombatTask() {
        this.tasks.removeTask(this.aiArrowAttack);
        if (this.attackPattern == 0 && TheTitans.isHeraldLevel(this.getMinionType())) {
            this.tasks.addTask(0, this.aiArrowAttack);
        }
    }
    
    protected String getLivingSound() {
        if (this.getAttackTarget() != null || this.isScreaming()) {
            return TheTitans.isHeraldLevel(this.getMinionType()) ? "thetitans:titanEnderColossusScreamLong" : "mob.endermen.scream";
        }
        return TheTitans.isHeraldLevel(this.getMinionType()) ? "thetitans:titanEnderColossusLiving" : "mob.endermen.idle";
    }
    
    protected String getHurtSound() {
        return TheTitans.isHeraldLevel(this.getMinionType()) ? "thetitans:titanEnderColossusGrunt" : "mob.endermen.hit";
    }
    
    protected String getDeathSound() {
        return TheTitans.isHeraldLevel(this.getMinionType()) ? "thetitans:titanEnderColossusDeath" : "mob.endermen.death";
    }
    
    protected float getSoundPitch() {
        return TheTitans.isHeraldLevel(this.getMinionType()) ? (super.getSoundPitch() + (0.8f - this.getMinionTypeInt() * 0.1f)) : super.getSoundPitch();
    }
    
    protected float applyPotionDamageCalculations(final DamageSource p_70672_1_, float p_70672_2_) {
        if (TheTitans.isHeraldLevel(this.getMinionType())) {
            p_70672_2_ = super.applyPotionDamageCalculations(p_70672_1_, p_70672_2_);
            if (p_70672_1_.getEntity() == this) {
                p_70672_2_ = 0.0f;
            }
            if (p_70672_1_.isMagicDamage()) {
                p_70672_2_ *= (float)0.15;
            }
            return p_70672_2_;
        }
        return super.applyPotionDamageCalculations(p_70672_1_, p_70672_2_);
    }
    
    public int getTotalArmorValue() {
        switch (this.getMinionTypeInt()) {
            case 1: {
                return 2;
            }
            case 2: {
                return 5;
            }
            case 3: {
                return 10;
            }
            case 4: {
                return 20;
            }
            case 5: {
                return 15;
            }
            case 6: {
                return 22;
            }
            case 7: {
                return 23;
            }
            case 8: {
                return 24;
            }
            default: {
                return 0;
            }
        }
    }
    
    public int getMinionTypeInt() {
        return this.dataWatcher.getWatchableObjectInt(19);
    }
    
    public EnumMinionType getMinionType() {
        return IMinion.minionTypes(this.getMinionTypeInt());
    }
    
    public void setMinionType(final int miniontype) {
        this.dataWatcher.updateObject(19, miniontype);
        this.isImmuneToFire = (miniontype >= 3);
        this.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue((miniontype >= 3) ? 1.0 : 0.0);
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(IMinion.getMinionHealthMultiplier(40.0, miniontype, 2));
        this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(IMinion.getMinionAttackMultiplier(7.0, miniontype, 2));
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(IMinion.getMinionSpeedMultiplier(0.325, miniontype, 2));
        this.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(64.0 + miniontype * 8);
        this.experienceValue = IMinion.getMinionExpMultiplier(15, miniontype);
        this.setHealth(this.getMaxHealth());
    }
    
    public void writeEntityToNBT(final NBTTagCompound tagCompound) {
        super.writeEntityToNBT(tagCompound);
        tagCompound.setInteger("MinionType", this.getMinionTypeInt());
        tagCompound.setBoolean("Screaming", this.isScreaming());
    }
    
    public void readEntityFromNBT(final NBTTagCompound tagCompund) {
        super.readEntityFromNBT(tagCompund);
        this.setMinionType(tagCompund.getInteger("MinionType"));
        this.setScreaming(tagCompund.getBoolean("Screaming"));
    }
    
    protected Entity findPlayerToLookAt() {
        final EntityPlayer entityplayer = this.worldObj.getClosestPlayerToEntity(this, 64.0);
        if (entityplayer != null && this.isPlayerRegistered(entityplayer) && !entityplayer.capabilities.disableDamage && this.getAttackTarget() == null) {
            this.playSound("mob.endermen.stare", 10.0f, 1.0f);
            this.setScreaming(true);
            this.setAttackTarget(entityplayer);
            this.faceEntity(entityplayer, 180.0f, 180.0f);
        }
        return null;
    }
    
    protected boolean isPlayerRegistered(final EntityPlayer p_70821_1_) {
        final ItemStack itemstack = p_70821_1_.inventory.armorInventory[3];
        if (itemstack != null && itemstack.getItem() == Item.getItemFromBlock(Blocks.pumpkin)) {
            return false;
        }
        final Vec3 vec3 = p_70821_1_.getLook(1.0f).normalize();
        Vec3 vec4 = Vec3.createVectorHelper(this.posX - p_70821_1_.posX, this.boundingBox.minY + this.getEyeHeight() - (p_70821_1_.posY + p_70821_1_.getEyeHeight()), this.posZ - p_70821_1_.posZ);
        final double d0 = vec4.lengthVector();
        vec4 = vec4.normalize();
        final double d2 = vec3.dotProduct(vec4);
        return d2 > 1.0 - 0.025 / d0 && p_70821_1_.canEntityBeSeen(this);
    }
    
    public float getEyeHeight() {
        return 2.55f;
    }
    
    public boolean attackEntityAsMob(final Entity p_70652_1_) {
        final float f = (float)this.getEntityAttribute(SharedMonsterAttributes.attackDamage).getAttributeValue();
        boolean flag = super.attackEntityAsMob(p_70652_1_);
        if (p_70652_1_ instanceof IEntityMultiPart && p_70652_1_.getParts() != null) {
            final Entity[] parts = p_70652_1_.getParts();
            if (parts != null) {
                for (int j = 0; j < this.rand.nextInt(parts.length); ++j) {
                    flag = ((IEntityMultiPart)p_70652_1_).attackEntityFromPart((EntityDragonPart)parts[j], DamageSource.setExplosionSource(null), f);
                }
            }
        }
        if (flag) {
            if (p_70652_1_ instanceof EntityMob || p_70652_1_ instanceof EntityGolem || p_70652_1_ instanceof EntityPlayer) {
                this.teleportRandomly();
            }
            if (p_70652_1_ instanceof EntityLivingBase && this.getMinionTypeInt() >= 3) {
                TheTitans.inflictPotionEffect((EntityLivingBase)p_70652_1_, this.worldObj, ClientProxy.electricJudgment.id, 6, 0);
            }
        }
        return flag;
    }
    
    public void onUpdate() {
        if (this.isDead && this.getMinionType() == EnumMinionType.LORD && this.getHealth() > 0.0f && !this.worldObj.isRemote) {
            this.isDead = false;
        }
        super.onUpdate();
    }
    
    public void onLivingUpdate() {
        this.entityToAttack = this.getAttackTarget();
        if (this.entityToAttack != null) {
            this.setScreaming(true);
        }
        if (this.getAttackTarget() != null) {
            if (this.getAITarget() != this.getAttackTarget()) {
                this.setRevengeTarget(this.getAttackTarget());
            }
            if (!this.getAttackTarget().isEntityAlive()) {
                this.setAttackTarget(null);
            }
        }
        if (this.getMinionTypeInt() >= 1) {
            IMinion.healAlly(this, this.entityToHeal, 32.0);
        }
        if (this.getMinionTypeInt() >= 2) {
            IMinion.superJump(this, this.getAttackTarget());
        }
        if (this.getMinionTypeInt() >= 3 && this.master == null && this.getHealth() > 0.0f) {
            final double i1 = this.posX + (this.rand.nextDouble() * 60.0 - 30.0);
            final double k1 = this.posZ + (this.rand.nextDouble() * 60.0 - 30.0);
            final double j1 = this.worldObj.getTopSolidOrLiquidBlock((int)i1, (int)k1);
            if (World.doesBlockHaveSolidTopSurface(this.worldObj, (int)i1, (int)j1 - 1, (int)k1)) {
                TheTitans.conjureMinion(this.getSummonName(), this.worldObj, i1, j1, k1, this.rand.nextInt(this.getMinionTypeInt() - 1), 120, this.rand);
            }
        }
        this.findPlayerToLookAt();
        if (this.getAttackTarget() != null && this.getAttackTarget().getDistanceSqToEntity(this) > 256.0 && this.ticksExisted % 30 == 0 && !this.worldObj.isRemote) {
            this.teleportToEntity(this.getAttackTarget());
        }
        if (this.worldObj.isDaytime() && !this.worldObj.isRemote) {
            final float f = this.getBrightness(1.0f);
            if (f > 0.5f && this.worldObj.canBlockSeeTheSky(MathHelper.floor_double(this.posX), MathHelper.floor_double(this.posY), MathHelper.floor_double(this.posZ)) && this.rand.nextFloat() * 30.0f < (f - 0.4f) * 2.0f) {
                this.entityToAttack = null;
                this.setScreaming(false);
                this.teleportRandomly();
            }
        }
        if ((this.isWet() || this.isBurning()) && !TheTitans.isHeraldLevel(this.getMinionType())) {
            this.setAttackTarget(null);
            this.setScreaming(true);
            this.teleportRandomly();
        }
        if (this.isWet() && !TheTitans.isHeraldLevel(this.getMinionType())) {
            this.setScreaming(true);
            this.attackEntityFrom(DamageSource.onFire, 4.0f);
            this.hurtResistantTime = 0;
            this.hurtTime = 1;
            this.limbSwingAmount = 1.5f;
            if (this.worldObj.isRemote) {
                for (int l = 0; l < 15; ++l) {
                    if (this.getHealth() <= 20.0f) {
                        this.worldObj.spawnParticle("lava", this.posX + (this.rand.nextDouble() - 0.5) * this.width, this.posY + this.rand.nextDouble() * this.height, this.posZ + (this.rand.nextDouble() - 0.5) * this.width, 0.0, 0.0, 0.0);
                    }
                    else {
                        this.worldObj.spawnParticle("flame", this.posX + (this.rand.nextDouble() - 0.5) * this.width, this.posY + this.rand.nextDouble() * this.height, this.posZ + (this.rand.nextDouble() - 0.5) * this.width, 0.0, 0.0, 0.0);
                    }
                    this.worldObj.spawnParticle("largesmoke", this.posX + (this.rand.nextDouble() - 0.5) * this.width, this.posY + this.rand.nextDouble() * this.height, this.posZ + (this.rand.nextDouble() - 0.5) * this.width, 0.0, 0.0, 0.0);
                }
            }
            if (this.rand.nextInt(10) == 0) {
                this.setFire(1);
            }
            if ((this.rand.nextInt(60) == 0 || (this.rand.nextInt(10) == 0 && this.getHealth() <= 15.0f)) && !this.worldObj.isRemote) {
                this.worldObj.newExplosion(this, this.posX + (this.rand.nextDouble() - 0.5), this.posY + this.rand.nextDouble() * 3.0, this.posZ + (this.rand.nextDouble() - 0.5), 0.0f, true, true);
            }
            if ((this.rand.nextInt(1000) == 0 || this.getHealth() <= 1.0f) && !this.worldObj.isRemote) {
                this.playSound(this.getDeathSound(), this.getSoundVolume(), this.getSoundPitch());
                this.worldObj.newExplosion(this, this.posX, this.posY + 1.0, this.posZ, 2.0f, true, true);
                this.motionY += 3.0;
                this.attackEntityFrom(DamageSource.onFire, Float.MAX_VALUE);
                this.attackEntityFrom(DamageSource.outOfWorld, this.getMaxHealth());
            }
        }
        if (this.worldObj.isRemote) {
            for (int l = 0; l < 2; ++l) {
                this.worldObj.spawnParticle("portal", this.posX + (this.rand.nextDouble() - 0.5) * this.width, this.posY + this.rand.nextDouble() * this.height - 0.25, this.posZ + (this.rand.nextDouble() - 0.5) * this.width, (this.rand.nextDouble() - 0.5) * 2.0, -this.rand.nextDouble(), (this.rand.nextDouble() - 0.5) * 2.0);
            }
        }
        this.isJumping = false;
        if (this.getAttackTarget() != null && this.getRNG().nextInt(20) == 0 && this.getAttackTarget().getDistanceSqToEntity(this) < 2.0 && !this.worldObj.isRemote && !TheTitans.isHeraldLevel(this.getMinionType())) {
            this.teleportRandomly();
        }
        if (this.master != null && this.getDistanceSqToEntity(this.master) > 1024.0 && !this.worldObj.isRemote) {
            this.teleportToEntity(this.master);
        }
        if (this.isEntityAlive() || !TheTitans.isHeraldLevel(this.getMinionType())) {
            super.onLivingUpdate();
        }
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).removeModifier(new AttributeModifier(UUID.fromString("020E0DFB-87AE-4653-9556-831010E291A0"), "Attacking speed boost", 6.199999809265137, 0).setSaved(false));
    }
    
    protected void updateAITasks() {
        if (this.randomSoundDelay > 0 && --this.randomSoundDelay == 0) {
            this.playSound("mob.endermen.scream", this.getSoundVolume(), this.getSoundPitch() + 0.25f);
        }
        if (this.isCollidedHorizontally && this.master != null) {
            this.motionY = 0.2;
        }
        if (this.getAttackTarget() != null && !this.getAttackTarget().isEntityAlive()) {
            this.setAttackTarget(null);
        }
        if (this.master != null) {
            if (this.master.getAttackTarget() != null) {
                if (this.master.getAttackTarget().height < 6.0f) {
                    this.setAttackTarget(this.master.getAttackTarget());
                }
                else {
                    this.getLookHelper().setLookPositionWithEntity(this.master.getAttackTarget(), 10.0f, 40.0f);
                }
            }
        }
        else {
            final List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(256.0, 256.0, 256.0));
            if (list != null && !list.isEmpty()) {
                for (Object o : list) {
                    final Entity entity = (Entity) o;
                    if (entity != null && entity instanceof EntityEnderColossus) {
                        this.master = (EntityLiving) entity;
                    }
                }
            }
        }
        super.updateAITasks();
    }
    
    public void moveEntity(final double p_70091_1_, final double p_70091_3_, final double p_70091_5_) {
        if (this.deathTicks > 0) {
            super.moveEntity(0.0, 0.10000000149011612, 0.0);
        }
        else {
            super.moveEntity(p_70091_1_, p_70091_3_, p_70091_5_);
        }
    }
    
    protected void onDeathUpdate() {
        if (TheTitans.isHeraldLevel(this.getMinionType())) {
            --this.ticksExisted;
            ++this.deathTicks;
            if (this.master != null) {
                final double mx = this.posX - this.master.posX;
                final double my = this.posY + this.getEyeHeight() - (this.master.posY + this.master.getEyeHeight());
                final double mz = this.posZ - this.master.posZ;
                final short short1 = (short)(this.getDistanceToEntity(this.master) * 2.0f);
                for (int f = 0; f < short1; ++f) {
                    final double d9 = f / (short1 - 1.0);
                    final double d10 = this.posX + mx * -d9;
                    final double d11 = this.posY + this.getEyeHeight() + my * -d9;
                    final double d12 = this.posZ + mz * -d9;
                    this.worldObj.spawnParticle("fireworksSpark", d10, d11, d12, this.master.motionX, this.master.motionY + 0.2, this.master.motionZ);
                }
            }
            if (this.deathTicks >= 180 && this.deathTicks <= 200) {
                final float f2 = (this.rand.nextFloat() - 0.5f) * this.width;
                final float f3 = (this.rand.nextFloat() - 0.5f) * this.height;
                final float f4 = (this.rand.nextFloat() - 0.5f) * this.width;
                this.worldObj.spawnParticle("hugeexplosion", this.posX + f2, this.posY + this.getEyeHeight() + f3, this.posZ + f4, 0.0, 0.0, 0.0);
            }
            this.moveEntity(0.0, 0.10000000149011612, 0.0);
            final float f2 = (this.rand.nextFloat() - 0.5f) * this.width;
            final float f3 = (this.rand.nextFloat() - 0.5f) * this.height;
            final float f4 = (this.rand.nextFloat() - 0.5f) * this.width;
            this.worldObj.spawnParticle("largeexplode", this.posX + f2, this.posY + this.getEyeHeight() + f3, this.posZ + f4, 0.0, 0.0, 0.0);
            this.worldObj.spawnParticle("lava", this.posX + f2, this.posY + this.getEyeHeight() + f3, this.posZ + f4, this.rand.nextGaussian(), this.rand.nextGaussian(), this.rand.nextGaussian());
            if (!this.worldObj.isRemote) {
                if (this.deathTicks == 1) {
                    this.worldObj.playBroadcastSound(1018, (int)this.posX, (int)this.posY, (int)this.posZ, 0);
                }
                if (this.worldObj.getGameRules().getGameRuleBooleanValue("doMobLoot") && this.deathTicks > 150 && this.deathTicks % 5 == 0) {
                    this.dropFewItems(true, 0);
                }
                if (this.deathTicks == 200) {
                    if (this.master != null && this.master instanceof EntityTitan) {
                        final EntityTitan titan = (EntityTitan)this.master;
                        int containedpower = 1;
                        if (this.getMinionType() == EnumMinionType.ARBITRATOR) {
                            containedpower = 10;
                        }
                        if (this.getMinionType() == EnumMinionType.GRANDMASTER) {
                            containedpower = 100;
                        }
                        if (this.getMinionType() == EnumMinionType.LORD) {
                            containedpower = 1000;
                        }
                        if (titan.getTitanHealthD() >= titan.getTitanMaxHealthD()) {
                            titan.setExtraPower(titan.getExtraPower() + containedpower);
                        }
                        else {
                            titan.heal(titan.getTitanMaxHealthD() / (10000.0f / containedpower));
                        }
                        for (int i1 = 0; i1 < 100; ++i1) {
                            final double d13 = this.rand.nextGaussian() * 0.02;
                            final double d14 = this.rand.nextGaussian() * 0.02;
                            final double d15 = this.rand.nextGaussian() * 0.02;
                            this.worldObj.spawnParticle("largeexplode", this.master.posX + this.rand.nextFloat() * this.master.width * 2.0f - this.master.width, this.master.posY + this.rand.nextFloat() * this.master.height, this.master.posZ + this.rand.nextFloat() * this.master.width * 2.0f - this.master.width, d13, d14, d15);
                        }
                    }
                    for (int x = 1; x < this.getMinionTypeInt() - 3; ++x) {
                        final EntityXPBomb entitylargefireball = new EntityXPBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                        entitylargefireball.setPosition(this.posX, this.posY + 6.0, this.posZ);
                        ++entitylargefireball.motionY;
                        entitylargefireball.setXPCount(this.experienceValue / (this.getMinionTypeInt() - 3));
                        this.worldObj.spawnEntityInWorld(entitylargefireball);
                    }
                    this.setDead();
                }
            }
        }
        else {
            super.onDeathUpdate();
        }
    }
    
    protected boolean teleportRandomly() {
        final double d0 = this.posX + (this.rand.nextDouble() - 0.5) * 64.0;
        final double d2 = this.posY + (this.rand.nextInt(64) - 32);
        final double d3 = this.posZ + (this.rand.nextDouble() - 0.5) * 64.0;
        return this.isEntityAlive() && (!TheTitans.isHeraldLevel(this.getMinionType()) || this.isInWeb) && this.teleportTo(d0, d2, d3);
    }
    
    protected boolean teleportToEntity(final Entity p_70816_1_) {
        Vec3 vec3 = Vec3.createVectorHelper(this.posX - p_70816_1_.posX, this.boundingBox.minY + this.height / 2.0f - p_70816_1_.posY + p_70816_1_.getEyeHeight(), this.posZ - p_70816_1_.posZ);
        vec3 = vec3.normalize();
        final double d0 = 16.0;
        final double d2 = this.posX + (this.rand.nextDouble() - 0.5) * 8.0 - vec3.xCoord * d0;
        final double d3 = this.posY + (this.rand.nextInt(16) - 8) - vec3.yCoord * d0;
        final double d4 = this.posZ + (this.rand.nextDouble() - 0.5) * 8.0 - vec3.zCoord * d0;
        return this.isEntityAlive() && (!TheTitans.isHeraldLevel(this.getMinionType()) || this.isInWeb) && this.teleportTo(d2, d3, d4);
    }
    
    protected boolean teleportTo(final double p_70825_1_, final double p_70825_3_, final double p_70825_5_) {
        final EnderTeleportEvent event = new EnderTeleportEvent(this, p_70825_1_, p_70825_3_, p_70825_5_, 0.0f);
        if (MinecraftForge.EVENT_BUS.post(event)) {
            return false;
        }
        final double d3 = this.posX;
        final double d4 = this.posY;
        final double d5 = this.posZ;
        this.posX = event.targetX;
        this.posY = event.targetY;
        this.posZ = event.targetZ;
        boolean flag = false;
        final int i = MathHelper.floor_double(this.posX);
        int j = MathHelper.floor_double(this.posY);
        final int k = MathHelper.floor_double(this.posZ);
        if (this.worldObj.blockExists(i, j, k)) {
            boolean flag2 = false;
            while (!flag2 && j > 0) {
                final Block block = this.worldObj.getBlock(i, j - 1, k);
                if (block.getMaterial().blocksMovement()) {
                    flag2 = true;
                }
                else {
                    --this.posY;
                    --j;
                }
            }
            if (flag2) {
                this.setPosition(this.posX, this.posY, this.posZ);
                if (this.worldObj.getCollidingBoundingBoxes(this, this.boundingBox).isEmpty() && !this.worldObj.isAnyLiquid(this.boundingBox)) {
                    flag = true;
                }
            }
        }
        if (!flag) {
            this.setPosition(d3, d4, d5);
            return false;
        }
        final short short1 = 128;
        for (int l = 0; l < short1; ++l) {
            final double d6 = l / (short1 - 1.0);
            final float f = (this.rand.nextFloat() - 0.5f) * 0.2f;
            final float f2 = (this.rand.nextFloat() - 0.5f) * 0.2f;
            final float f3 = (this.rand.nextFloat() - 0.5f) * 0.2f;
            final double d7 = d3 + (this.posX - d3) * d6 + (this.rand.nextDouble() - 0.5) * this.width * 2.0;
            final double d8 = d4 + (this.posY - d4) * d6 + this.rand.nextDouble() * this.height;
            final double d9 = d5 + (this.posZ - d5) * d6 + (this.rand.nextDouble() - 0.5) * this.width * 2.0;
            this.worldObj.spawnParticle("portal", d7, d8, d9, f, f2, f3);
            if (this.isWet()) {
                if (this.getHealth() <= 20.0f) {
                    this.worldObj.spawnParticle("lava", d7, d8, d9, f, f2, f3);
                }
                else {
                    this.worldObj.spawnParticle("flame", d7, d8, d9, f, f2, f3);
                }
                this.worldObj.spawnParticle("largesmoke", d7, d8, d9, f, f2, f3);
            }
        }
        this.worldObj.playSoundEffect(d3, d4, d5, "mob.endermen.portal", 1.0f, 1.0f);
        this.playSound("mob.endermen.portal", 1.0f, 1.0f);
        return true;
    }
    
    protected Item getDropItem() {
        return Items.ender_pearl;
    }
    
    protected void dropFewItems(final boolean p_70628_1_, final int p_70628_2_) {
        super.dropFewItems(p_70628_1_, p_70628_2_);
        for (int j = this.rand.nextInt(2 + p_70628_2_), k = 0; k < j; ++k) {
            this.dropItem(Items.ender_eye, 1);
        }
        for (int j = this.rand.nextInt(3 + p_70628_2_), k = 0; k < j; ++k) {
            this.dropItem(Items.coal, 1);
        }
        if (this.rand.nextInt(5) == 0 || this.rand.nextInt(1 + p_70628_2_) > 0) {
            this.entityDropItem(new ItemStack(Blocks.end_stone), 0.0f);
        }
        if (this.rand.nextInt(20) == 0 || this.rand.nextInt(1 + p_70628_2_) > 0) {
            this.entityDropItem(new ItemStack(Blocks.obsidian), 0.0f);
        }
        IMinion.minionLoot(this, this, this.worldObj, this.rand, p_70628_2_);
    }
    
    protected void fall(final float p_70069_1_) {
        if (!TheTitans.isHeraldLevel(this.getMinionType())) {
            super.fall(p_70069_1_);
        }
        this.moveForward = 0.0f;
        this.moveStrafing = 0.0f;
    }
    
    public boolean attackEntityFrom(final DamageSource source, final float amount) {
        if (this.isEntityInvulnerable() || this.isFriendly(source.getEntity()) || (TheTitans.isHeraldLevel(this.getMinionType()) && source == DamageSourceExtra.radiation)) {
            return false;
        }
        if (source instanceof EntityDamageSourceIndirect) {
            if (!this.worldObj.isRemote && !TheTitans.isHeraldLevel(this.getMinionType())) {
                for (int i = 0; i < 64; ++i) {
                    this.teleportRandomly();
                }
            }
            return false;
        }
        if (source.getEntity() != null) {
            if (IMinion.dodge(this, this.worldObj, this.rand)) {
                return false;
            }
            this.setScreaming(true);
            final Entity entity = source.getEntity();
            if (entity instanceof EntityLivingBase) {
                IMinion.callAllies(this, (EntityLivingBase)entity, this.getEntityAttribute(SharedMonsterAttributes.followRange).getBaseValue());
            }
        }
        return super.attackEntityFrom(source, amount);
    }
    
    public void setAttackTarget(final EntityLivingBase target) {
        if (target != null && this.getAttackTarget() == null) {
            this.randomSoundDelay = this.rand.nextInt(40);
        }
        super.setAttackTarget(target);
    }
    
    public IEntityLivingData onSpawnWithEgg(final IEntityLivingData p_180482_2_) {
        final IEntityLivingData p_180482_2_2 = super.onSpawnWithEgg(p_180482_2_);
        IMinion.minionRandomizer(this, this.worldObj, this.rand, this.worldObj.getClosestPlayerToEntity(this, -1.0), "EndermanMinion", this.posX, this.posY, this.posZ);
        return p_180482_2_2;
    }
    
    public static void setCarriable(final Block block, final boolean canCarry) {
        if (EntityEndermanMinion.carriable == null) {
            EntityEndermanMinion.carriable = new IdentityHashMap<>(4096);
        }
        EntityEndermanMinion.carriable.put(block, canCarry);
    }
    
    public static boolean getCarriable(final Block block) {
        final Boolean ret = EntityEndermanMinion.carriable.get(block);
        return ret != null && ret;
    }
    
    public void TransformEntity(final Entity entity) {
        entity.worldObj.newExplosion(entity, entity.posX, entity.posY, entity.posZ, 45.0f, true, entity.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing"));
        final EntityEnderColossus entitytitan = new EntityEnderColossus(entity.worldObj);
        entitytitan.setLocationAndAngles(entity.posX, entity.posY, entity.posZ, entity.rotationYaw, 0.0f);
        entity.setDead();
        entity.worldObj.spawnEntityInWorld(entitytitan);
        entitytitan.playSound("thetitans:titanEnderColossusRoar", 100.0f, 0.5f);
        entitytitan.setRoarCooldownTimer(1310);
        entitytitan.setScreaming(true);
    }
    
    public void attackEntityWithRangedAttack(final EntityLivingBase p_82196_1_, final float p_82196_2_) {
        this.swingItem();
        if (this.getDistanceSqToEntity(p_82196_1_) < this.width * this.width + p_82196_1_.width * p_82196_1_.width + 45.0) {
            this.attackEntityAsMob(p_82196_1_);
        }
        else {
            switch (this.rand.nextInt(5)) {
                case 0: {
                    this.worldObj.newExplosion(this, p_82196_1_.posX, p_82196_1_.posY, p_82196_1_.posZ, p_82196_1_.width, false, false);
                    p_82196_1_.attackEntityFrom(DamageSourceExtra.lightningBolt, 49.0f);
                    this.worldObj.addWeatherEffect(new EntityLightningBolt(this.worldObj, p_82196_1_.posX, p_82196_1_.posY, p_82196_1_.posZ));
                    break;
                }
                case 1: {
                    for (int i = 0; i < 100; ++i) {
                        final EntityHarcadiumArrow entityarrow = new EntityHarcadiumArrow(this.worldObj, this, p_82196_1_, 4.0f, 45.0f);
                        entityarrow.setIsCritical(true);
                        entityarrow.setDamage(p_82196_2_ * 2.0f + this.rand.nextGaussian() * 0.25 + this.worldObj.difficultySetting.getDifficultyId() * 0.11f);
                        this.worldObj.spawnEntityInWorld(entityarrow);
                        final double d8 = 4.0;
                        final Vec3 vec3 = this.getLook(1.0f);
                        entityarrow.posX = this.posX + vec3.xCoord * d8;
                        entityarrow.posY = this.posY + this.getEyeHeight() + vec3.yCoord * d8 + 1.0;
                        entityarrow.posZ = this.posZ + vec3.zCoord * d8;
                    }
                    break;
                }
                case 2: {
                    for (int i = 0; i < 200; ++i) {
                        final EntityPotion entitypotion = new EntityPotion(this.worldObj, this, 32732);
                        if (p_82196_1_.isEntityUndead()) {
                            entitypotion.setPotionDamage(32725);
                        }
                        final double d9 = p_82196_1_.posY + 0.5;
                        entitypotion.rotationPitch += 20.0f;
                        final double d10 = p_82196_1_.posX + p_82196_1_.motionX - this.posX;
                        final double d11 = d9 - (this.posY + this.getEyeHeight());
                        final double d12 = p_82196_1_.posZ + p_82196_1_.motionZ - this.posZ;
                        final float f1 = MathHelper.sqrt_double(d10 * d10 + d12 * d12);
                        entitypotion.setThrowableHeading(d10, d11 + f1 * 0.2f, d12, 2.0f, 25.0f);
                        this.worldObj.spawnEntityInWorld(entitypotion);
                    }
                    break;
                }
                case 3: {
                    for (int i = 0; i < 50; ++i) {
                        final double d13 = this.getDistanceSqToEntity(p_82196_1_);
                        final double d14 = p_82196_1_.posX - this.posX;
                        final double d15 = p_82196_1_.boundingBox.minY + p_82196_1_.height / 2.0f - (this.posY + p_82196_1_.height / 2.0f);
                        final double d16 = p_82196_1_.posZ - this.posZ;
                        final float f2 = MathHelper.sqrt_float(MathHelper.sqrt_double(d13)) * 0.1f;
                        this.worldObj.playAuxSFXAtEntity(null, 1009, (int)this.posX, (int)this.posY, (int)this.posZ, 0);
                        final EntityBlazeMinionFireball entitysmallfireball = new EntityBlazeMinionFireball(this.worldObj, this, d14 + this.getRNG().nextGaussian() * f2, d15, d16 + this.getRNG().nextGaussian() * f2);
                        entitysmallfireball.posY = this.posY + 1.6;
                        this.worldObj.spawnEntityInWorld(entitysmallfireball);
                    }
                    break;
                }
                case 4: {
                    this.worldObj.newExplosion(this, p_82196_1_.posX, p_82196_1_.posY + 1.0, p_82196_1_.posZ, 2.0f, false, false);
                    p_82196_1_.attackEntityFrom(DamageSourceExtra.lightningBolt, 100.0f);
                    this.worldObj.addWeatherEffect(new EntityLightningBolt(this.worldObj, p_82196_1_.posX, p_82196_1_.posY, p_82196_1_.posZ));
                    this.worldObj.addWeatherEffect(new EntityLightningBolt(this.worldObj, p_82196_1_.posX, p_82196_1_.posY, p_82196_1_.posZ));
                    this.worldObj.addWeatherEffect(new EntityLightningBolt(this.worldObj, p_82196_1_.posX, p_82196_1_.posY, p_82196_1_.posZ));
                    this.worldObj.addWeatherEffect(new EntityLightningBolt(this.worldObj, p_82196_1_.posX, p_82196_1_.posY, p_82196_1_.posZ));
                    break;
                }
            }
        }
    }
    
    public EntityLiving getMaster() {
        return this.master;
    }
    
    public void setMaster(final EntityLiving entity) {
        this.master = entity;
    }
    
    public String getSummonSound() {
        return "mob.endermen.portal";
    }
    
    public float getSummonVolume() {
        return 10.0f;
    }
    
    public float getSummonPitch() {
        return 0.5f;
    }
    
    public boolean startGrounded() {
        return false;
    }
    
    public boolean isFriendly(final Entity entity) {
        return !TheTitans.isApril1st(this.worldObj) && entity != null && TheTitans.isSameFaction(this, entity);
    }
    
    static {
        (EntityEndermanMinion.carriableBlocks = new boolean[256])[Block.getIdFromBlock(Blocks.grass)] = true;
        EntityEndermanMinion.carriableBlocks[Block.getIdFromBlock(Blocks.dirt)] = true;
        EntityEndermanMinion.carriableBlocks[Block.getIdFromBlock(Blocks.sand)] = true;
        EntityEndermanMinion.carriableBlocks[Block.getIdFromBlock(Blocks.gravel)] = true;
        EntityEndermanMinion.carriableBlocks[Block.getIdFromBlock(Blocks.yellow_flower)] = true;
        EntityEndermanMinion.carriableBlocks[Block.getIdFromBlock(Blocks.red_flower)] = true;
        EntityEndermanMinion.carriableBlocks[Block.getIdFromBlock(Blocks.brown_mushroom)] = true;
        EntityEndermanMinion.carriableBlocks[Block.getIdFromBlock(Blocks.red_mushroom)] = true;
        EntityEndermanMinion.carriableBlocks[Block.getIdFromBlock(Blocks.tnt)] = true;
        EntityEndermanMinion.carriableBlocks[Block.getIdFromBlock(Blocks.cactus)] = true;
        EntityEndermanMinion.carriableBlocks[Block.getIdFromBlock(Blocks.clay)] = true;
        EntityEndermanMinion.carriableBlocks[Block.getIdFromBlock(Blocks.pumpkin)] = true;
        EntityEndermanMinion.carriableBlocks[Block.getIdFromBlock(Blocks.melon_block)] = true;
        EntityEndermanMinion.carriableBlocks[Block.getIdFromBlock(Blocks.mycelium)] = true;
        EntityEndermanMinion.carriableBlocks[Block.getIdFromBlock(Blocks.crafting_table)] = true;
        EntityEndermanMinion.carriableBlocks[Block.getIdFromBlock(Blocks.diamond_block)] = true;
        EntityEndermanMinion.carriableBlocks[Block.getIdFromBlock(Blocks.furnace)] = true;
        EntityEndermanMinion.carriableBlocks[Block.getIdFromBlock(Blocks.lit_furnace)] = true;
        EntityEndermanMinion.carriableBlocks[Block.getIdFromBlock(Blocks.chest)] = true;
        EntityEndermanMinion.carriableBlocks[Block.getIdFromBlock(Blocks.gold_block)] = true;
        EntityEndermanMinion.carriableBlocks[Block.getIdFromBlock(Blocks.log)] = true;
        EntityEndermanMinion.carriableBlocks[Block.getIdFromBlock(Blocks.log2)] = true;
        EntityEndermanMinion.carriableBlocks[Block.getIdFromBlock(Blocks.leaves)] = true;
        EntityEndermanMinion.carriableBlocks[Block.getIdFromBlock(Blocks.leaves2)] = true;
        EntityEndermanMinion.carriableBlocks[Block.getIdFromBlock(Blocks.iron_block)] = true;
        EntityEndermanMinion.carriableBlocks[Block.getIdFromBlock(Blocks.planks)] = true;
        EntityEndermanMinion.carriableBlocks[Block.getIdFromBlock(Blocks.torch)] = true;
        EntityEndermanMinion.carriableBlocks[Block.getIdFromBlock(Blocks.anvil)] = true;
        EntityEndermanMinion.carriableBlocks[Block.getIdFromBlock(Blocks.brewing_stand)] = true;
        EntityEndermanMinion.carriableBlocks[Block.getIdFromBlock(Blocks.bookshelf)] = true;
        for (int x = 0; x < EntityEndermanMinion.carriableBlocks.length; ++x) {
            if (EntityEndermanMinion.carriableBlocks[x]) {
                setCarriable(Block.getBlockById(x), true);
            }
        }
    }
    
    public static class EntityAIFindEntityNearestInjuredAlly extends EntityAIBase
    {
        private final EntityEndermanMinion field_179434_b;
        private EntityLivingBase field_179433_e;
        
        public EntityAIFindEntityNearestInjuredAlly(final EntityEndermanMinion entityCaveSpiderPriest) {
            this.field_179434_b = entityCaveSpiderPriest;
        }
        
        public boolean shouldExecute() {
            if (!this.field_179434_b.isEntityAlive()) {
                return false;
            }
            if (this.field_179434_b.getMinionType() == EnumMinionType.LOYALIST) {
                return false;
            }
            if (this.field_179433_e != null) {
                return false;
            }
            final double d0 = this.func_179431_f();
            final List<?> list = this.field_179434_b.worldObj.getEntitiesWithinAABB(EntityEndermanMinion.class, this.field_179434_b.boundingBox.expand(d0, d0, d0));
            if (list.isEmpty()) {
                return false;
            }
            for (Object o : list) {
                final EntityEndermanMinion entity = (EntityEndermanMinion) o;
                if (entity.getHealth() < entity.getMaxHealth() && entity.isEntityAlive()) {
                    this.field_179433_e = entity;
                }
            }
            return true;
        }
        
        public boolean continueExecuting() {
            final EntityLivingBase entitylivingbase = this.field_179434_b.entityToHeal;
            if (entitylivingbase == null) {
                return false;
            }
            if (!entitylivingbase.isEntityAlive()) {
                this.field_179433_e = null;
                return false;
            }
            if (entitylivingbase.getHealth() >= entitylivingbase.getMaxHealth()) {
                this.field_179433_e = null;
                return false;
            }
            final double d0 = this.func_179431_f();
            return this.field_179434_b.getDistanceSqToEntity(entitylivingbase) <= d0 * d0;
        }
        
        public void startExecuting() {
            this.field_179434_b.entityToHeal = (EntityLiving)this.field_179433_e;
            super.startExecuting();
        }
        
        public void resetTask() {
            this.field_179434_b.entityToHeal = null;
            this.field_179433_e = null;
            super.resetTask();
        }
        
        public void updateTask() {
            if (this.field_179434_b.entityToHeal != null && this.field_179434_b.getDistanceToEntity(this.field_179434_b.entityToHeal) > 16.0) {
                this.field_179434_b.getNavigator().tryMoveToEntityLiving(this.field_179434_b.entityToHeal, 1.0);
                this.field_179434_b.getLookHelper().setLookPositionWithEntity(this.field_179434_b.entityToHeal, 10.0f, (float)this.field_179434_b.getVerticalFaceSpeed());
            }
        }
        
        protected double func_179431_f() {
            return 48.0;
        }
    }
}
