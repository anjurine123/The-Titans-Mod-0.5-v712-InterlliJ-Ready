// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.minion;

import java.util.Random;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.theTitans.client.ClientProxy;
import net.minecraft.entity.boss.EntityDragonPart;
import net.minecraft.entity.IEntityMultiPart;
import net.minecraft.entity.misc.EntityXPBomb;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.living.EnderTeleportEvent;
import net.minecraft.util.Vec3;

import java.util.List;
import net.minecraft.entity.projectile.EntitySmallFireball;
import net.minecraft.entity.projectile.EntityPotion;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.Entity;
import net.minecraft.theTitans.common.api.DamageSourceExtra;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.entity.titan.EntityTitan;
import net.minecraft.block.Block;
import net.minecraft.potion.PotionEffect;
import net.minecraft.block.material.Material;
import net.minecraft.util.MathHelper;
import net.minecraft.potion.Potion;
import net.minecraftforge.common.ForgeHooks;
import net.minecraft.nbt.NBTTagCompound;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.util.StatCollector;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.titan.ai.EntityAINearestTargetTitan;
import net.minecraft.entity.deity.IDeity;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.titan.ai.EntityAIHurtByTargetTitan;
import net.minecraft.entity.titan.EntityCaveSpiderTitan;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIAttackOnCollide;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIMoveTowardsRestriction;
import net.minecraft.entity.titan.ai.EntityAIBreakDoorMinion;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.world.World;
import net.minecraft.entity.ai.EntityAIArrowAttack;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.IRangedAttackMob;
import net.minecraft.entity.monster.EntityCaveSpider;

public class EntityCaveSpiderMinion extends EntityCaveSpider implements IRangedAttackMob, ITemplar
{
    public EntityLiving entityToHeal;
    public int randomSoundDelay;
    public EntityLiving master;
    public boolean isSpeedy;
    public boolean isStrong;
    public boolean isPredator;
    public boolean isWolverine;
    public boolean isSuperSwimmer;
    public boolean isLavaSwimmer;
    public boolean isJumper;
    public boolean isHealthy;
    public boolean isShielded;
    public boolean isTough;
    private int attackPattern;
    private float heightOffset;
    private int heightOffsetUpdateTime;
    private final EntityAIArrowAttack aiArrowAttack;
    public int deathTicks;
    
    public EntityCaveSpiderMinion(final World worldIn) {
        super(worldIn);
        this.heightOffset = 0.5f;
        this.aiArrowAttack = new EntityAIArrowAttack(this, 1.0, 10, 64.0f);
        this.getNavigator().setBreakDoors(true);
        this.getNavigator().setEnterDoors(true);
        this.getNavigator().setCanSwim(true);
        this.tasks.addTask(1, new EntityAISwimming(this));
        this.tasks.addTask(0, new EntityAIBreakDoorMinion(this));
        this.tasks.addTask(1, new EntityAIMoveTowardsRestriction(this, 1.2));
        this.tasks.addTask(4, new EntityAIAttackOnCollide(this, EntityLivingBase.class, 1.2, true));
        this.tasks.addTask(7, new EntityAIWander(this, 1.0));
        this.tasks.addTask(9, new EntityAIWatchClosest(this, EntityPlayer.class, 8.0f));
        this.tasks.addTask(9, new EntityAILookIdle(this));
        this.targetTasks.addTask(0, new EntityAIHurtByTargetTitan(this, true, new Class[] { EntityCaveSpiderMinion.class, EntityCaveSpiderTitan.class }));
        this.tasks.addTask(0, new EntityAIFindEntityNearestInjuredAlly(this));
        if (TheTitans.TitansFFAMode) {
            this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IDeity.CaveSpiderTitanSorter));
        }
        else {
            this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IDeity.SearchForAThingToKill));
        }
    }
    
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(19, 0);
    }
    
    public String getSummonName() {
        return "CaveSpiderMinion";
    }
    
    public void setCombatTask() {
        this.tasks.removeTask(this.aiArrowAttack);
        if (this.attackPattern == 0 && TheTitans.isHeraldLevel(this.getMinionType())) {
            this.tasks.addTask(0, this.aiArrowAttack);
        }
    }
    
    protected String getLivingSound() {
        return TheTitans.isHeraldLevel(this.getMinionType()) ? "thetitans:titanSpiderLiving" : (this.isPredator ? "thetitans:predatorSpider" : "mob.spider.say");
    }
    
    protected String getHurtSound() {
        return TheTitans.isHeraldLevel(this.getMinionType()) ? "thetitans:titanSpiderGrunt" : "mob.spider.say";
    }
    
    protected String getDeathSound() {
        return TheTitans.isHeraldLevel(this.getMinionType()) ? "thetitans:titanSpiderDeath" : "mob.spider.death";
    }
    
    protected float getSoundPitch() {
        return TheTitans.isHeraldLevel(this.getMinionType()) ? (super.getSoundPitch() + (0.8f - this.getMinionTypeInt() * 0.1f)) : ((this.isSpeedy || this.isJumper) ? ((this.rand.nextFloat() - this.rand.nextFloat()) * 0.2f + 1.5f) : ((this.isTough || this.isStrong) ? ((this.rand.nextFloat() - this.rand.nextFloat()) * 0.2f + 0.8f) : super.getSoundPitch()));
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
    
    public String getCommandSenderName() {
        if (this.getMinionType() == EnumMinionType.LORD) {
            return "Cobra, Lord of toxins";
        }
        return StatCollector.translateToLocal("entity.CaveSpider.name") + " " + StatCollector.translateToLocal("rank." + this.getMinionType().getKey());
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
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(IMinion.getMinionHealthMultiplier(TheTitans.adjustValueToProgressionSystem(this.worldObj, 12.0), miniontype, 0));
        this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(IMinion.getMinionAttackMultiplier(TheTitans.adjustValueToProgressionSystem(this.worldObj, 2.0), miniontype, 0));
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(IMinion.getMinionSpeedMultiplier(0.3, miniontype, 0));
        this.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(16.0 + miniontype * 8);
        this.experienceValue = IMinion.getMinionExpMultiplier(8, miniontype);
        this.setHealth(this.getMaxHealth());
    }
    
    @SideOnly(Side.CLIENT)
    public int getBrightnessForRender(final float p_70070_1_) {
        return super.getBrightnessForRender(p_70070_1_);
    }
    
    public float getBrightness(final float p_70013_1_) {
        return super.getBrightness(p_70013_1_);
    }
    
    public void readEntityFromNBT(final NBTTagCompound tagCompund) {
        super.readEntityFromNBT(tagCompund);
        this.isSpeedy = tagCompund.getBoolean("Speedy");
        this.isStrong = tagCompund.getBoolean("Strong");
        this.isPredator = tagCompund.getBoolean("Predator");
        this.isWolverine = tagCompund.getBoolean("Wolverine");
        this.isSuperSwimmer = tagCompund.getBoolean("SuperSwimmer");
        this.isLavaSwimmer = tagCompund.getBoolean("LavaSwimmer");
        this.isJumper = tagCompund.getBoolean("Jumper");
        this.isHealthy = tagCompund.getBoolean("Healthy");
        this.isShielded = tagCompund.getBoolean("Shielded");
        this.isTough = tagCompund.getBoolean("Tough");
        this.setMinionType(tagCompund.getInteger("MinionType"));
    }
    
    public void writeEntityToNBT(final NBTTagCompound tagCompound) {
        super.writeEntityToNBT(tagCompound);
        tagCompound.setBoolean("Speedy", this.isSpeedy);
        tagCompound.setBoolean("Strong", this.isStrong);
        tagCompound.setBoolean("Predator", this.isPredator);
        tagCompound.setBoolean("Wolverine", this.isWolverine);
        tagCompound.setBoolean("SuperSwimmer", this.isSuperSwimmer);
        tagCompound.setBoolean("LavaSwimmer", this.isLavaSwimmer);
        tagCompound.setBoolean("Jumper", this.isJumper);
        tagCompound.setBoolean("Healthy", this.isHealthy);
        tagCompound.setBoolean("Shielded", this.isShielded);
        tagCompound.setBoolean("Tough", this.isTough);
        tagCompound.setInteger("MinionType", this.getMinionTypeInt());
    }
    
    protected void fall(float p_70069_1_) {
        this.moveForward = 0.0f;
        this.moveStrafing = 0.0f;
        p_70069_1_ = ForgeHooks.onLivingFall(this, p_70069_1_);
        if (p_70069_1_ <= 0.0f) {
            return;
        }
        final PotionEffect potioneffect = this.getActivePotionEffect(Potion.jump);
        final float f1 = (potioneffect != null) ? ((float)(potioneffect.getAmplifier() + 1)) : 0.0f;
        final int i = MathHelper.ceiling_float_int(p_70069_1_ - 4.0f - f1);
        if (i > 0) {
            this.playSound(this.func_146067_o(i), 1.0f, 1.0f);
            final int j = MathHelper.floor_double(this.posX);
            final int k = MathHelper.floor_double(this.posY - 0.20000000298023224 - this.yOffset);
            final int l = MathHelper.floor_double(this.posZ);
            final Block block = this.worldObj.getBlock(j, k, l);
            if (block.getMaterial() != Material.air) {
                final Block.SoundType soundtype = block.stepSound;
                this.playSound(soundtype.getStepResourcePath(), soundtype.getVolume() * 0.5f, soundtype.getPitch() * 0.75f);
            }
        }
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
    
    public int getTalkInterval() {
        return this.isPredator ? 600 : 80;
    }
    
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.25);
    }
    
    protected void dropFewItems(final boolean p_70628_1_, final int p_70628_2_) {
        super.dropFewItems(p_70628_1_, p_70628_2_);
        if (p_70628_1_ && (this.rand.nextInt(3) == 0 || this.rand.nextInt(1 + p_70628_2_) > 0)) {
            this.dropItem(Items.spider_eye, 1);
        }
        for (int j = this.rand.nextInt(3 + p_70628_2_), k = 0; k < j; ++k) {
            this.dropItem(Items.melon_seeds, 1);
        }
        if (this.rand.nextInt(60) == 0 || this.rand.nextInt(1 + p_70628_2_) > 0) {
            this.entityDropItem(new ItemStack(Blocks.web), 0.0f);
        }
        IMinion.minionLoot(this, this, this.worldObj, this.rand, p_70628_2_);
    }
    
    protected void jump() {
        this.motionY += 0.75;
        if (this.isPotionActive(Potion.jump)) {
            this.motionY += (this.getActivePotionEffect(Potion.jump).getAmplifier() + 1) * 0.1f;
        }
        if (this.isJumper) {
            this.motionY += 0.6;
            final float f = this.rotationYaw * 0.017453292f;
            this.motionX -= MathHelper.sin(f) * 0.2f;
            this.motionZ += MathHelper.cos(f) * 0.2f;
        }
        this.isAirBorne = true;
        ForgeHooks.onLivingJump(this);
    }
    
    public boolean canAttackClass(final Class p_70686_1_) {
        return p_70686_1_ != EntityCaveSpiderMinion.class && p_70686_1_ != EntityCaveSpiderTitan.class;
    }
    
    public boolean attackEntityFrom(final DamageSource source, final float amount) {
        if (this.isEntityInvulnerable() || this.isFriendly(source.getEntity()) || (TheTitans.isHeraldLevel(this.getMinionType()) && source == DamageSourceExtra.radiation)) {
            return false;
        }
        if (source.getEntity() != null) {
            if (IMinion.dodge(this, this.worldObj, this.rand)) {
                return false;
            }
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
    
    public void attackEntityWithRangedAttack(final EntityLivingBase p_82196_1_, final float p_82196_2_) {
        this.swingItem();
        if (this.getDistance(p_82196_1_.posX, this.posY, p_82196_1_.posZ) <= this.width * this.width + p_82196_1_.width * p_82196_1_.width + p_82196_1_.width) {
            this.attackEntityAsMob(p_82196_1_);
        }
        else {
            switch (this.rand.nextInt(6)) {
                case 0: {
                    final EntityArrow entityarrow = new EntityArrow(this.worldObj, this, p_82196_1_, 1.6f, 1.0f);
                    entityarrow.setIsCritical(true);
                    entityarrow.setDamage(p_82196_2_ * 2.0f + this.rand.nextGaussian() * 0.25 + this.worldObj.difficultySetting.getDifficultyId() * 0.11f);
                    this.playSound("random.bow", 1.0f, 1.0f / (this.getRNG().nextFloat() * 0.4f + 0.8f));
                    this.worldObj.spawnEntityInWorld(entityarrow);
                    break;
                }
                case 1: {
                    final EntityPotion entitypotion = new EntityPotion(this.worldObj, this, 32732);
                    if (p_82196_1_.isEntityUndead()) {
                        entitypotion.setPotionDamage(32725);
                    }
                    final double d0 = p_82196_1_.posY + 0.5;
                    entitypotion.rotationPitch += 20.0f;
                    final double d2 = p_82196_1_.posX + p_82196_1_.motionX - this.posX;
                    final double d3 = d0 - this.posY;
                    final double d4 = p_82196_1_.posZ + p_82196_1_.motionZ - this.posZ;
                    final float f1 = MathHelper.sqrt_double(d2 * d2 + d4 * d4);
                    entitypotion.setThrowableHeading(d2, d3 + f1 * 0.2f, d4, 1.0f, f1 / 20.0f);
                    this.worldObj.spawnEntityInWorld(entitypotion);
                    break;
                }
                case 2: {
                    final double d5 = this.getDistanceSqToEntity(p_82196_1_);
                    final double d6 = p_82196_1_.posX - this.posX;
                    final double d7 = p_82196_1_.boundingBox.minY + p_82196_1_.height / 2.0f - (this.posY + p_82196_1_.height / 2.0f);
                    final double d8 = p_82196_1_.posZ - this.posZ;
                    final float f2 = MathHelper.sqrt_float(MathHelper.sqrt_double(d5)) * 0.1f;
                    this.worldObj.playAuxSFXAtEntity(null, 1009, (int)this.posX, (int)this.posY, (int)this.posZ, 0);
                    final EntitySmallFireball entitysmallfireball = new EntitySmallFireball(this.worldObj, this, d6 + this.getRNG().nextGaussian() * f2, d7, d8 + this.getRNG().nextGaussian() * f2);
                    entitysmallfireball.posY = this.posY + this.height + 0.4;
                    this.worldObj.spawnEntityInWorld(entitysmallfireball);
                    break;
                }
                case 3: {
                    p_82196_1_.attackEntityFrom(DamageSource.magic, 10.0f);
                    this.playSound("mob.wither.shoot", 1.0f, 3.0f);
                    final int i = MathHelper.floor_double(p_82196_1_.posX + this.rand.nextDouble() * 2.0);
                    final int j = MathHelper.floor_double(p_82196_1_.posY + this.rand.nextDouble() * 2.0);
                    final int k = MathHelper.floor_double(p_82196_1_.posZ + this.rand.nextDouble() * 2.0);
                    final Block block = this.worldObj.getBlock(i, j, k);
                    if (block.getMaterial() == Material.air && this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing")) {
                        this.worldObj.setBlock(i, j, k, Blocks.web);
                        break;
                    }
                    p_82196_1_.addPotionEffect(new PotionEffect(Potion.moveSlowdown.id, 100, 2));
                    break;
                }
                case 4: {
                    p_82196_1_.setFire(10);
                    p_82196_1_.attackEntityFrom(DamageSource.onFire, 20.0f);
                    p_82196_1_.motionY = 1.0;
                    this.worldObj.playSoundEffect(p_82196_1_.posX, p_82196_1_.posY, p_82196_1_.posZ, "random.explode", 4.0f, (1.0f + (this.worldObj.rand.nextFloat() - this.worldObj.rand.nextFloat()) * 0.2f) * 0.7f);
                    p_82196_1_.addPotionEffect(new PotionEffect(Potion.poison.id, 100, 2));
                    break;
                }
                case 5: {
                    this.worldObj.createExplosion(this, this.posX, this.posY, this.posZ, 4.0f, false);
                    this.worldObj.playSoundEffect(this.posX, this.posY, this.posZ, "ambient.weather.thunder", 10000.0f, 0.8f + this.rand.nextFloat() * 0.2f);
                    this.worldObj.playAuxSFXAtEntity(null, 1017, (int)this.posX, (int)this.posY, (int)this.posZ, 0);
                    this.addPotionEffect(new PotionEffect(Potion.invisibility.id, 200));
                    final List<?> list11 = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(64.0, 64.0, 64.0));
                    if (list11 != null && !list11.isEmpty()) {
                        for (Object o : list11) {
                            final Entity entity = (Entity) o;
                            if (entity instanceof EntityCaveSpiderMinion) {
                                ((EntityCaveSpiderMinion) entity).addPotionEffect(new PotionEffect(Potion.invisibility.id, 200));
                                this.worldObj.playAuxSFXAtEntity(null, 1017, (int) entity.posX, (int) entity.posY, (int) entity.posZ, 0);
                            }
                        }
                        break;
                    }
                    break;
                }
            }
        }
    }
    
    public void TransformEntity(final Entity entity) {
        entity.worldObj.newExplosion(entity, entity.posX, entity.posY, entity.posZ, 12.0f, true, entity.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing"));
        final EntityCaveSpiderTitan entitytitan = new EntityCaveSpiderTitan(entity.worldObj);
        entitytitan.setLocationAndAngles(entity.posX, entity.posY, entity.posZ, entity.rotationYaw, 0.0f);
        entity.setDead();
        entity.worldObj.spawnEntityInWorld(entitytitan);
        entitytitan.playSound("thetitans:titanSpiderLiving", 100.0f, 0.8f);
    }
    
    public void onUpdate() {
        if (this.isDead && this.getMinionType() == EnumMinionType.LORD && this.getHealth() > 0.0f && !this.worldObj.isRemote) {
            this.isDead = false;
        }
        super.onUpdate();
    }
    
    public void onLivingUpdate() {
        if (this.isEntityAlive() || !TheTitans.isHeraldLevel(this.getMinionType())) {
            super.onLivingUpdate();
        }
        this.jumpMovementFactor = 0.2f;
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
        if (TheTitans.isHeraldLevel(this.getMinionType())) {
            if (this.rand.nextInt(60) == 0 && this.getAttackTarget() != null) {
                this.setCombatTask();
                if (!this.onGround) {
                    this.attackPattern = 0;
                }
                else {
                    this.attackPattern = 1;
                }
            }
            --this.heightOffsetUpdateTime;
            if (this.heightOffsetUpdateTime <= 0) {
                this.heightOffsetUpdateTime = 100 + this.rand.nextInt(300);
                this.heightOffset = this.height + (float)this.rand.nextGaussian() * 3.0f;
                this.attackPattern = 0;
            }
            IMinion.heraldOnUpdate(this, this.worldObj, this.rand, this.attackPattern == 0, this.heightOffset, 0.8);
        }
    }
    
    protected void updateAITasks() {
        if (this.randomSoundDelay > 0 && --this.randomSoundDelay == 0) {
            this.playSound(this.getHurtSound(), this.getSoundVolume(), this.getSoundPitch() + 0.25f);
        }
        if (this.isPredator) {
            this.setInvisible(true);
        }
        if (this.isInWater() && this.isSuperSwimmer) {
            this.motionX *= 1.25;
            this.motionY *= 1.25;
            this.motionZ *= 1.25;
            if (this.ticksExisted % 20 == 0) {
                this.heal(1.0f);
            }
        }
        if (!this.handleLavaMovement() && this.isLavaSwimmer) {
            this.extinguish();
        }
        if (this.handleLavaMovement() && this.isLavaSwimmer) {
            this.motionX *= 2.0;
            this.motionY *= 2.0;
            this.motionZ *= 2.0;
            if (this.ticksExisted % 5 == 0) {
                this.heal(1.0f);
            }
        }
        if (this.isHealthy) {
            this.setSprinting(true);
        }
        if (this.isShielded && this.getAbsorptionAmount() > 0.0f) {
            this.lastDamage = 300.0f;
            this.maxHurtResistantTime = 30;
        }
        if (this.isWolverine && this.ticksExisted % 5 == 0) {
            this.heal(1.0f);
        }
        if (this.isTough) {
            this.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(1.0);
        }
        this.stepHeight = 1.0f;
        this.setBesideClimbableBlock(this.isCollidedHorizontally);
        if (this.getAttackTarget() != null) {
            if (this.isPredator && this.getAttackTarget().getDistanceToEntity(this) < 5.0 && this.rand.nextInt(10) == 0) {
                Vec3 vec3 = Vec3.createVectorHelper(this.posX - this.getAttackTarget().posX, this.boundingBox.minY + this.height / 2.0f - this.getAttackTarget().posY + this.getAttackTarget().getEyeHeight(), this.posZ - this.getAttackTarget().posZ);
                vec3 = vec3.normalize();
                final double d0 = 16.0;
                final double d2 = this.posX + (this.rand.nextDouble() - 0.5) * 8.0 - vec3.xCoord * d0;
                final double d3 = this.posZ + (this.rand.nextDouble() - 0.5) * 8.0 - vec3.zCoord * d0;
                final double d4 = this.worldObj.getTopSolidOrLiquidBlock((int)d2, (int)d3);
                final EnderTeleportEvent event = new EnderTeleportEvent(this, d2, d4, d3, 0.0f);
                if (!MinecraftForge.EVENT_BUS.post(event)) {
                    this.attackEntityAsMob(this.getAttackTarget());
                    this.posX = event.targetX;
                    this.posY = event.targetY;
                    this.posZ = event.targetZ;
                    this.setPosition(this.posX, this.posY, this.posZ);
                }
            }
            if (!this.worldObj.isRemote && this.getAttackTarget() != null) {
                if (this.getDistanceToEntity(this.getAttackTarget()) <= 16.0 && this.getDistanceToEntity(this.getAttackTarget()) > this.getAttackTarget().width + this.width + 3.0 && this.rand.nextInt(10) == 0 && this.onGround) {
                    final double d5 = this.getAttackTarget().posX - this.posX;
                    final double d6 = this.getAttackTarget().posZ - this.posZ;
                    final float f2 = MathHelper.sqrt_double(d5 * d5 + d6 * d6);
                    if (this.isSpeedy) {
                        this.motionX = d5 / f2 * 2.0;
                        this.motionZ = d6 / f2 * 2.0;
                    }
                    else {
                        this.motionX = d5 / f2 * 0.9;
                        this.motionZ = d6 / f2 * 0.9;
                    }
                    this.jump();
                    this.getLookHelper().setLookPositionWithEntity(this.getAttackTarget(), 180.0f, 30.0f);
                    this.getNavigator().clearPathEntity();
                }
                if (!this.canEntityBeSeen(this.getAttackTarget())) {
                    final double d5 = this.getAttackTarget().posX - this.posX;
                    final double d6 = this.getAttackTarget().posZ - this.posZ;
                    final float f2 = MathHelper.sqrt_double(d5 * d5 + d6 * d6);
                    if (this.isSpeedy) {
                        this.motionX = d5 / f2;
                        this.motionZ = d6 / f2;
                    }
                    else {
                        this.motionX = d5 / f2 * 0.35;
                        this.motionZ = d6 / f2 * 0.35;
                    }
                }
            }
        }
        if (this.getAttackTarget() != null && this.getDistanceSqToEntity(this.getAttackTarget()) > 256.0) {
            this.getMoveHelper().setMoveTo(this.getAttackTarget().posX, this.getAttackTarget().posY, this.getAttackTarget().posZ, 1.0);
        }
        if (this.master != null) {
            if (this.getDistanceSqToEntity(this.master) > 2304.0) {
                this.getMoveHelper().setMoveTo(this.master.posX, this.master.posY, this.master.posZ, 2.0);
            }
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
            final List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(100.0, 100.0, 100.0));
            if (list != null && !list.isEmpty()) {
                for (Object o : list) {
                    final Entity entity = (Entity) o;
                    if (entity != null && entity instanceof EntityCaveSpiderTitan) {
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
    
    public boolean attackEntityAsMob(final Entity p_70652_1_) {
        if (this.isPredator) {
            Vec3 vec3 = Vec3.createVectorHelper(this.posX - this.getAttackTarget().posX, this.boundingBox.minY + this.height / 2.0f - this.getAttackTarget().posY + this.getAttackTarget().getEyeHeight(), this.posZ - this.getAttackTarget().posZ);
            vec3 = vec3.normalize();
            final double d0 = 16.0;
            final double d2 = this.posX + (this.rand.nextDouble() - 0.5) * 8.0 - vec3.xCoord * d0;
            final double d3 = this.posZ + (this.rand.nextDouble() - 0.5) * 8.0 - vec3.zCoord * d0;
            final double d4 = this.worldObj.getTopSolidOrLiquidBlock((int)d2, (int)d3);
            final EnderTeleportEvent event = new EnderTeleportEvent(this, d2, d4, d3, 0.0f);
            if (!MinecraftForge.EVENT_BUS.post(event)) {
                this.posX = event.targetX;
                this.posY = event.targetY;
                this.posZ = event.targetZ;
                this.setPosition(this.posX, this.posY, this.posZ);
                this.playLivingSound();
            }
        }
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
            if (p_70652_1_ instanceof EntityLivingBase && this.getMinionTypeInt() >= 3) {
                TheTitans.inflictPotionEffect((EntityLivingBase)p_70652_1_, this.worldObj, ClientProxy.electricJudgment.id, 6, 0);
            }
            if (this.isStrong) {
                p_70652_1_.motionY += 0.6;
                this.playSound("mob.irongolem.throw", 1.0f, 1.0f);
            }
            return true;
        }
        return false;
    }
    
    public IEntityLivingData onSpawnWithEgg(final IEntityLivingData p_110161_1_) {
        if (this.worldObj.rand.nextInt(200) == 0 && !TheTitans.TitansFFAMode) {
            final EntitySkeletonMinion entityskeleton = new EntitySkeletonMinion(this.worldObj);
            entityskeleton.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, 0.0f);
            entityskeleton.onSpawnWithEgg(null);
            this.worldObj.spawnEntityInWorld(entityskeleton);
            entityskeleton.mountEntity(this);
        }
        this.isSpeedy = (this.rand.nextInt((this.worldObj.difficultySetting == EnumDifficulty.NORMAL) ? 100 : ((this.worldObj.difficultySetting == EnumDifficulty.HARD) ? 20 : 500)) == 0);
        this.isStrong = (this.rand.nextInt((this.worldObj.difficultySetting == EnumDifficulty.NORMAL) ? 100 : ((this.worldObj.difficultySetting == EnumDifficulty.HARD) ? 20 : 500)) == 0);
        this.isPredator = (this.rand.nextInt((this.worldObj.difficultySetting == EnumDifficulty.NORMAL) ? 100 : ((this.worldObj.difficultySetting == EnumDifficulty.HARD) ? 20 : 500)) == 0);
        this.isWolverine = (this.rand.nextInt((this.worldObj.difficultySetting == EnumDifficulty.NORMAL) ? 100 : ((this.worldObj.difficultySetting == EnumDifficulty.HARD) ? 20 : 500)) == 0);
        this.isSuperSwimmer = (this.rand.nextInt((this.worldObj.difficultySetting == EnumDifficulty.NORMAL) ? 100 : ((this.worldObj.difficultySetting == EnumDifficulty.HARD) ? 20 : 500)) == 0);
        this.isLavaSwimmer = (this.rand.nextInt((this.worldObj.difficultySetting == EnumDifficulty.NORMAL) ? 100 : ((this.worldObj.difficultySetting == EnumDifficulty.HARD) ? 20 : 500)) == 0);
        this.isJumper = (this.rand.nextInt((this.worldObj.difficultySetting == EnumDifficulty.NORMAL) ? 100 : ((this.worldObj.difficultySetting == EnumDifficulty.HARD) ? 20 : 500)) == 0);
        this.isHealthy = (this.rand.nextInt((this.worldObj.difficultySetting == EnumDifficulty.NORMAL) ? 100 : ((this.worldObj.difficultySetting == EnumDifficulty.HARD) ? 20 : 500)) == 0);
        this.isShielded = (this.rand.nextInt((this.worldObj.difficultySetting == EnumDifficulty.NORMAL) ? 100 : ((this.worldObj.difficultySetting == EnumDifficulty.HARD) ? 20 : 500)) == 0);
        this.isTough = (this.rand.nextInt((this.worldObj.difficultySetting == EnumDifficulty.NORMAL) ? 100 : ((this.worldObj.difficultySetting == EnumDifficulty.HARD) ? 20 : 500)) == 0);
        if (this.isSpeedy) {
            this.addPotionEffect(new PotionEffect(Potion.moveSpeed.id, Integer.MAX_VALUE, 1));
        }
        if (this.isStrong) {
            this.addPotionEffect(new PotionEffect(Potion.damageBoost.id, Integer.MAX_VALUE, 4));
        }
        if (this.isWolverine) {
            this.addPotionEffect(new PotionEffect(Potion.regeneration.id, Integer.MAX_VALUE, 9));
        }
        if (this.isSuperSwimmer) {
            this.addPotionEffect(new PotionEffect(Potion.waterBreathing.id, Integer.MAX_VALUE, 0));
        }
        if (this.isLavaSwimmer) {
            this.addPotionEffect(new PotionEffect(Potion.fireResistance.id, Integer.MAX_VALUE, 0));
        }
        if (this.isJumper) {
            this.addPotionEffect(new PotionEffect(Potion.jump.id, Integer.MAX_VALUE, 2));
        }
        if (this.isHealthy) {
            this.addPotionEffect(new PotionEffect(Potion.field_76434_w.id, Integer.MAX_VALUE, 9));
        }
        if (this.isShielded) {
            this.addPotionEffect(new PotionEffect(Potion.field_76444_x.id, Integer.MAX_VALUE, 9));
        }
        if (this.isTough) {
            this.addPotionEffect(new PotionEffect(Potion.resistance.id, Integer.MAX_VALUE, 2));
        }
        this.getEntityAttribute(SharedMonsterAttributes.followRange).applyModifier(new AttributeModifier("Random spawn bonus", this.rand.nextGaussian() * 0.05, 1));
        IMinion.minionRandomizer(this, this.worldObj, this.rand, this.worldObj.getClosestPlayerToEntity(this, -1.0), "CaveSpiderMinion", this.posX, this.posY, this.posZ);
        return p_110161_1_;
    }
    
    public EntityLiving getMaster() {
        return this.master;
    }
    
    public void setMaster(final EntityLiving entity) {
        this.master = entity;
    }
    
    public boolean isFriendly(final Entity entity) {
        return !TheTitans.isApril1st(this.worldObj) && entity != null && TheTitans.isSameFaction(this, entity);
    }
    
    public static class GroupData implements IEntityLivingData
    {
        public int field_111105_a;
        
        public void func_111104_a(final Random p_111104_1_) {
        }
    }
    
    public static class EntityAIFindEntityNearestInjuredAlly extends EntityAIBase
    {
        private final EntityCaveSpiderMinion field_179434_b;
        private EntityLivingBase field_179433_e;
        
        public EntityAIFindEntityNearestInjuredAlly(final EntityCaveSpiderMinion entityCaveSpiderPriest) {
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
            final List<?> list = this.field_179434_b.worldObj.getEntitiesWithinAABB(EntityCaveSpiderMinion.class, this.field_179434_b.boundingBox.expand(d0, d0, d0));
            if (list.isEmpty()) {
                return false;
            }
            for (Object o : list) {
                final EntityCaveSpiderMinion entity = (EntityCaveSpiderMinion) o;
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
                return false;
            }
            if (entitylivingbase.getHealth() >= entitylivingbase.getMaxHealth()) {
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
            return 32.0;
        }
    }
}
