// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.minion;

import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.Vec3;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.Potion;
import net.minecraft.entity.projectile.EntitySmallFireball;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityBlazeMinionFireball;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.projectile.EntityPotion;
import net.minecraft.entity.projectile.EntityHarcadiumArrow;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.theTitans.common.api.DamageSourceExtra;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Calendar;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.init.Blocks;
import net.minecraft.world.WorldProviderHell;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.util.StatCollector;
import net.minecraft.entity.misc.EntityXPBomb;
import java.util.List;

import net.minecraft.item.Item;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.titan.EntitySkeletonTitan;
import net.minecraft.theTitans.client.ClientProxy;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.boss.EntityDragonPart;
import net.minecraft.entity.IEntityMultiPart;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EntityTitan;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.titan.ai.EntityAINearestTargetTitan;
import net.minecraft.entity.deity.IDeity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAIFleeSun;
import net.minecraft.entity.ai.EntityAIRestrictSun;
import net.minecraft.entity.ai.EntityAIMoveTowardsRestriction;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.titan.ai.EntityAIBreakDoorMinion;
import net.minecraft.world.World;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAIAttackOnCollide;
import net.minecraft.entity.ai.EntityAIArrowAttack;
import net.minecraft.entity.IRangedAttackMob;
import net.minecraft.entity.monster.EntitySkeleton;

public class EntitySkeletonMinion extends EntitySkeleton implements IRangedAttackMob, ITemplar
{
    public final EntityAIArrowAttack aiArrowAttack;
    public final EntityAIAttackOnCollide aiAttackOnCollide;
    public EntityLiving master;
    public boolean isReadyToAttack;
    public int randomSoundDelay;
    private int attackPattern;
    private float heightOffset;
    private int heightOffsetUpdateTime;
    public EntityLiving entityToHeal;
    public int deathTicks;
    
    public EntitySkeletonMinion(final World worldIn) {
        super(worldIn);
        this.aiArrowAttack = new EntityAIArrowAttack(this, 1.0, 20, 60, 24.0f);
        this.aiAttackOnCollide = new EntityAIAttackOnCollide(this, 1.2, true);
        this.heightOffset = 0.5f;
        for (int i = 0; i < this.equipmentDropChances.length; ++i) {
            this.equipmentDropChances[i] = 0.2f;
        }
        this.setSize(0.5f, 1.95f);
        this.getNavigator().setBreakDoors(true);
        this.getNavigator().setEnterDoors(true);
        this.tasks.addTask(0, new EntityAIBreakDoorMinion(this));
        this.tasks.addTask(1, new EntityAIMoveTowardsRestriction(this, 1.2));
        this.tasks.addTask(1, new EntityAIRestrictSun(this));
        this.tasks.addTask(1, new EntityAIFleeSun(this, 1.2));
        this.tasks.addTask(0, new EntityAIFindEntityNearestInjuredAlly(this));
        this.targetTasks.addTask(1, new EntityAIHurtByTarget(this, true));
        if (TheTitans.TitansFFAMode) {
            this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IDeity.SkeletonTitanSorter));
        }
        else {
            this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IDeity.SearchForAThingToKill));
        }
        if (worldIn != null && !worldIn.isRemote) {
            this.setAttackTask();
        }
    }
    
    public String getSummonName() {
        return (this.getSkeletonType() == 1) ? "WitherSkeletonMinion" : "SkeletonMinion";
    }
    
    protected int getExperiencePoints(final EntityPlayer p_70693_1_) {
        if (this.getSkeletonType() == 1) {
            this.experienceValue *= (int)2.5f;
        }
        return super.getExperiencePoints(p_70693_1_);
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
    
    public boolean attackEntityAsMob(final Entity p_70652_1_) {
        this.swingItem();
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
            return true;
        }
        return false;
    }
    
    public boolean canAttackClass(final Class p_70686_1_) {
        return p_70686_1_ != EntitySkeletonMinion.class && p_70686_1_ != EntitySkeletonTitan.class && p_70686_1_ != EntityWitherMinion.class;
    }
    
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
    }
    
    protected void fall(final float p_70069_1_) {
        if (!TheTitans.isHeraldLevel(this.getMinionType())) {
            super.fall(p_70069_1_);
        }
        this.moveForward = 0.0f;
        this.moveStrafing = 0.0f;
    }
    
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(19, 0);
    }
    
    protected String getLivingSound() {
        return TheTitans.isHeraldLevel(this.getMinionType()) ? ((this.getSkeletonType() == 1) ? "thetitans:titanWitherSkeletonLiving" : "thetitans:titanSkeletonLiving") : "mob.skeleton.say";
    }
    
    protected String getHurtSound() {
        return TheTitans.isHeraldLevel(this.getMinionType()) ? ((this.getSkeletonType() == 1) ? "thetitans:titanWitherSkeletonGrunt" : "thetitans:titanSkeletonGrunt") : "mob.skeleton.hurt";
    }
    
    protected String getDeathSound() {
        return TheTitans.isHeraldLevel(this.getMinionType()) ? ((this.getSkeletonType() == 1) ? "thetitans:titanWitherSkeletonDeath" : "thetitans:titanSkeletonDeath") : "mob.skeleton.death";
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
        if (this.getSkeletonType() == 1) {
            this.isImmuneToFire = true;
            this.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue((miniontype >= 3) ? 1.0 : 0.0);
            this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(IMinion.getMinionHealthMultiplier(20.0, miniontype, 2));
            this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(IMinion.getMinionAttackMultiplier(4.0, miniontype, 2));
            this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(IMinion.getMinionSpeedMultiplier(0.25, miniontype, 2));
            this.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(16.0 + miniontype * 8);
            this.experienceValue = IMinion.getMinionExpMultiplier(15, miniontype);
            this.setHealth(this.getMaxHealth());
            this.setCurrentItemOrArmor(0, new ItemStack(this.getDefaultEquipment()));
        }
        else {
            this.isImmuneToFire = (miniontype >= 3);
            this.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue((miniontype >= 3) ? 1.0 : 0.0);
            this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(IMinion.getMinionHealthMultiplier(20.0, miniontype, 1));
            this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(IMinion.getMinionAttackMultiplier(2.0, miniontype, 1));
            this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(IMinion.getMinionSpeedMultiplier(0.25, miniontype, 1));
            this.experienceValue = IMinion.getMinionExpMultiplier(6, miniontype);
            this.setHealth(this.getMaxHealth());
            this.setCurrentItemOrArmor(0, new ItemStack(Items.bow));
        }
    }
    
    public void TransformEntity(final Entity entity) {
        entity.worldObj.newExplosion(entity, entity.posX, entity.posY, entity.posZ, 18.0f, true, entity.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing"));
        final EntitySkeletonTitan entitytitan = new EntitySkeletonTitan(entity.worldObj);
        entitytitan.setLocationAndAngles(entity.posX, entity.posY, entity.posZ, entity.rotationYaw, 0.0f);
        entity.setDead();
        entity.worldObj.spawnEntityInWorld(entitytitan);
        if (this.getSkeletonType() == 1) {
            entitytitan.becomeWitherSkeleton(true);
        }
        else {
            entitytitan.setSkeletonType(0);
            entitytitan.setCurrentItemOrArmor(0, new ItemStack(Items.bow));
        }
    }
    
    public void onUpdate() {
        if (this.isDead && this.getMinionType() == EnumMinionType.LORD && this.getHealth() > 0.0f && !this.worldObj.isRemote) {
            this.isDead = false;
        }
        super.onUpdate();
    }
    
    public void onLivingUpdate() {
        if (this.getHealth() > this.getMaxHealth()) {
            this.setHealth(this.getMaxHealth());
        }
        this.tasks.removeTask(new EntityAIArrowAttack(this, 1.0, 20, 60, 15.0f));
        this.tasks.removeTask(new EntityAIAttackOnCollide(this, EntityPlayer.class, 1.2, false));
        if (this.worldObj.isRemote && this.getSkeletonType() == 1) {
            this.setSize(0.6f, 2.39f);
        }
        if (this.isEntityAlive() || !TheTitans.isHeraldLevel(this.getMinionType())) {
            super.onLivingUpdate();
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
        if (TheTitans.isHeraldLevel(this.getMinionType())) {
            if (this.rand.nextInt(60) == 0 && this.getAttackTarget() != null) {
                this.setAttackTask();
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
                    if (entity != null && entity instanceof EntitySkeletonTitan && this.getSkeletonType() == ((EntitySkeletonTitan) entity).getSkeletonType()) {
                        this.master = (EntityLiving) entity;
                    }
                }
            }
        }
    }
    
    protected void updateAITasks() {
        if (this.randomSoundDelay > 0 && --this.randomSoundDelay == 0) {
            this.playSound(this.getHurtSound(), this.getSoundVolume(), this.getSoundPitch() + 0.25f);
        }
        if (this.isCollidedHorizontally && this.master != null) {
            this.motionY = 0.2;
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
    
    public void updateRidden() {
        super.updateRidden();
        if (this.ridingEntity instanceof EntitySpiderMinion) {
            final EntitySpiderMinion entitycreature = (EntitySpiderMinion)this.ridingEntity;
            entitycreature.renderYawOffset = this.renderYawOffset;
            entitycreature.rotationYaw = this.rotationYaw;
            entitycreature.rotationYawHead = this.rotationYawHead;
            if (this.getAttackTarget() != null) {
                entitycreature.setAttackTarget(this.getAttackTarget());
            }
            if (this.getAttackTarget() == entitycreature) {
                this.ridingEntity = null;
            }
        }
    }
    
    public String getCommandSenderName() {
        if (this.getSkeletonType() == 1) {
            if (this.getMinionType() == EnumMinionType.LORD) {
                return "Wane, Lord of Entropy";
            }
            return StatCollector.translateToLocal("entity.WitherSkeleton.name") + " " + StatCollector.translateToLocal("rank." + this.getMinionType().getKey());
        }
        else {
            if (this.getMinionType() == EnumMinionType.LORD) {
                return "Bulwark, The Mute Lord";
            }
            return StatCollector.translateToLocal("entity.Skeleton.name") + " " + StatCollector.translateToLocal("rank." + this.getMinionType().getKey());
        }
    }
    
    protected Item getDefaultEquipment() {
        switch (this.getMinionTypeInt()) {
            case 1: {
                return Items.iron_sword;
            }
            case 2: {
                return Items.diamond_sword;
            }
            case 3: {
                return TitanItems.platinumSword;
            }
            case 4: {
                return TitanItems.titaniumSword;
            }
            case 5: {
                return TitanItems.rubySword;
            }
            case 6: {
                return TitanItems.harcadiumSword;
            }
            case 7: {
                return TitanItems.withreniumSword;
            }
            case 8: {
                return TitanItems.voidSword;
            }
            default: {
                return Items.stone_sword;
            }
        }
    }
    
    protected Item getDropItem() {
        return Items.arrow;
    }
    
    protected void dropFewItems(final boolean p_70628_1_, final int p_70628_2_) {
        for (int j = this.rand.nextInt(3 + p_70628_2_), k = 0; k < j; ++k) {
            this.dropItem(Items.bone, 1);
        }
        for (int j = this.rand.nextInt(5 + p_70628_2_), k = 0; k < j; ++k) {
            this.entityDropItem(new ItemStack(Items.dye, 1, 15), 0.0f);
        }
        IMinion.minionLoot(this, this, this.worldObj, this.rand, p_70628_2_);
    }
    
    protected void dropRareDrop(final int p_70600_1_) {
        if (this.getSkeletonType() == 1) {
            this.entityDropItem(new ItemStack(Items.skull, 1, 1), 0.0f);
        }
        else {
            this.entityDropItem(new ItemStack(Items.skull, 1, 0), 0.0f);
        }
    }
    
    protected void addRandomArmor() {
        if (this.rand.nextFloat() < ((this.worldObj.difficultySetting == EnumDifficulty.NORMAL) ? 0.25f : ((this.worldObj.difficultySetting == EnumDifficulty.HARD) ? 0.95f : 0.05f))) {
            int i = this.rand.nextInt(2);
            final float f = (this.worldObj.difficultySetting == EnumDifficulty.HARD) ? 0.75f : 0.05f;
            if (this.rand.nextFloat() < 0.25f) {
                ++i;
            }
            if (this.rand.nextFloat() < 0.25f) {
                ++i;
            }
            if (this.rand.nextFloat() < 0.25f) {
                ++i;
            }
            for (int j = 3; j >= 0; --j) {
                final ItemStack itemstack = this.func_130225_q(j);
                if (j < 3 && this.rand.nextFloat() < f) {
                    break;
                }
                if (itemstack == null) {
                    final Item item = getArmorItemForSlot(j + 1, i);
                    if (item != null) {
                        this.setCurrentItemOrArmor(j + 1, new ItemStack(item));
                    }
                }
            }
        }
    }
    
    public IEntityLivingData onSpawnWithEgg(final IEntityLivingData p_180482_2_) {
        this.addRandomArmor();
        this.enchantEquipment();
        if ((this.worldObj.provider instanceof WorldProviderHell && this.getRNG().nextInt(5) > 0) || this.getSkeletonType() == 1) {
            this.setSkeletonType(1);
            this.setCurrentItemOrArmor(0, new ItemStack(this.getDefaultEquipment()));
        }
        else {
            this.setSkeletonType(0);
            this.setCurrentItemOrArmor(0, new ItemStack(Items.bow));
        }
        final float f = this.worldObj.func_147462_b(this.posX, this.posY, this.posZ);
        this.setCanPickUpLoot(true);
        final Calendar calendar = this.worldObj.getCurrentDate();
        if (!this.isChild() && calendar.get(Calendar.MONTH) + 1 == 10) {
            calendar.get(Calendar.DATE);
            calendar.get(Calendar.DATE);
            if (this.rand.nextFloat() < 0.5f) {
                this.setCurrentItemOrArmor(4, new ItemStack((this.rand.nextFloat() < 0.1f) ? Blocks.lit_pumpkin : Blocks.pumpkin));
                this.equipmentDropChances[4] = 0.0f;
            }
        }
        this.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).applyModifier(new AttributeModifier("Random spawn bonus", this.rand.nextDouble() * 0.1, 0));
        final double d0 = this.rand.nextDouble() * 1.5 * f;
        if (d0 > 1.0) {
            this.getEntityAttribute(SharedMonsterAttributes.followRange).applyModifier(new AttributeModifier("Random zombie-spawn bonus", d0, 2));
        }
        IMinion.minionRandomizer(this, this.worldObj, this.rand, this.worldObj.getClosestPlayerToEntity(this, -1.0), (this.getSkeletonType() == 1) ? "WitherSkeletonMinion" : "SkeletonMinion", this.posX, this.posY, this.posZ);
        this.getEntityAttribute(SharedMonsterAttributes.followRange).applyModifier(new AttributeModifier("Random spawn bonus", this.rand.nextGaussian() * 0.05, 1));
        return p_180482_2_;
    }
    
    public void setCombatTask() {
    }
    
    public void setAttackTask() {
        this.tasks.removeTask(this.aiAttackOnCollide);
        this.tasks.removeTask(this.aiArrowAttack);
        final ItemStack itemstack = this.getHeldItem();
        if ((itemstack != null && itemstack.getItem() == Items.bow) || (this.attackPattern == 0 && TheTitans.isHeraldLevel(this.getMinionType()))) {
            this.tasks.addTask(3, this.aiArrowAttack);
        }
        else {
            this.tasks.addTask(3, this.aiAttackOnCollide);
        }
    }
    
    public void writeEntityToNBT(final NBTTagCompound tagCompound) {
        super.writeEntityToNBT(tagCompound);
        tagCompound.setInteger("MinionType", this.getMinionTypeInt());
    }
    
    public void readEntityFromNBT(final NBTTagCompound tagCompund) {
        super.readEntityFromNBT(tagCompund);
        this.setMinionType(tagCompund.getInteger("MinionType"));
        this.setAttackTask();
    }
    
    public void setCurrentItemOrArmor(final int p_70062_1_, final ItemStack p_70062_2_) {
        super.setCurrentItemOrArmor(p_70062_1_, p_70062_2_);
        if (!this.worldObj.isRemote && p_70062_1_ == 0) {
            this.setAttackTask();
        }
    }
    
    public void attackEntityWithRangedAttack(final EntityLivingBase p_82196_1_, final float p_82196_2_) {
        if (TheTitans.isHeraldLevel(this.getMinionType())) {
            if (this.getDistanceSqToEntity(p_82196_1_) < p_82196_1_.width * p_82196_1_.width + 36.0) {
                this.attackEntityAsMob(p_82196_1_);
            }
            else if (this.getSkeletonType() == 1) {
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
            else {
                switch (this.rand.nextInt(5)) {
                    case 0: {
                        final EntityArrow entityarrow2 = new EntityArrow(this.worldObj, this, p_82196_1_, 1.6f, (float)(14 - this.worldObj.difficultySetting.getDifficultyId() * 4));
                        final int j = EnchantmentHelper.getEnchantmentLevel(Enchantment.power.effectId, this.getHeldItem());
                        final int k = EnchantmentHelper.getEnchantmentLevel(Enchantment.punch.effectId, this.getHeldItem());
                        entityarrow2.setDamage(p_82196_2_ * 2.0f + this.rand.nextGaussian() * 0.25 + this.worldObj.difficultySetting.getDifficultyId() * 0.11f);
                        entityarrow2.setIsCritical(true);
                        if (j > 0) {
                            entityarrow2.setDamage(entityarrow2.getDamage() + j * 0.5 + 0.5);
                        }
                        if (k > 0) {
                            entityarrow2.setKnockbackStrength(k);
                        }
                        if (EnchantmentHelper.getEnchantmentLevel(Enchantment.flame.effectId, this.getHeldItem()) > 0 || this.getSkeletonType() == 1) {
                            entityarrow2.setFire(100);
                        }
                        this.playSound("random.bow", 1.0f, 1.0f / (this.getRNG().nextFloat() * 0.4f + 0.8f));
                        this.worldObj.spawnEntityInWorld(entityarrow2);
                        break;
                    }
                    case 1: {
                        final EntityPotion entitypotion2 = new EntityPotion(this.worldObj, this, 32732);
                        if (p_82196_1_.isEntityUndead()) {
                            entitypotion2.setPotionDamage(32725);
                        }
                        final double d17 = p_82196_1_.posY + 0.5;
                        entitypotion2.rotationPitch += 20.0f;
                        final double d18 = p_82196_1_.posX + p_82196_1_.motionX - this.posX;
                        final double d19 = d17 - this.posY;
                        final double d20 = p_82196_1_.posZ + p_82196_1_.motionZ - this.posZ;
                        final float f3 = MathHelper.sqrt_double(d18 * d18 + d20 * d20);
                        entitypotion2.setThrowableHeading(d18, d19 + f3 * 0.2f, d20, 1.6f, f3 / 20.0f);
                        this.worldObj.spawnEntityInWorld(entitypotion2);
                        break;
                    }
                    case 2: {
                        final double d21 = this.getDistanceSqToEntity(p_82196_1_);
                        final double d22 = p_82196_1_.posX - this.posX;
                        final double d23 = p_82196_1_.boundingBox.minY + p_82196_1_.height / 2.0f - (this.posY + p_82196_1_.height / 2.0f);
                        final double d24 = p_82196_1_.posZ - this.posZ;
                        final float f4 = MathHelper.sqrt_float(MathHelper.sqrt_double(d21)) * 0.1f;
                        this.worldObj.playAuxSFXAtEntity(null, 1009, (int)this.posX, (int)this.posY, (int)this.posZ, 0);
                        final EntitySmallFireball entitysmallfireball2 = new EntitySmallFireball(this.worldObj, this, d22 + this.getRNG().nextGaussian() * f4, d23, d24 + this.getRNG().nextGaussian() * f4);
                        entitysmallfireball2.posY = this.posY + 1.6;
                        this.worldObj.spawnEntityInWorld(entitysmallfireball2);
                        break;
                    }
                    case 3: {
                        this.playSound("mob.skeleton.death", 1.0f, 0.5f);
                        this.worldObj.playSoundEffect(p_82196_1_.posX, p_82196_1_.posY, p_82196_1_.posZ, "random.explode", 4.0f, (1.0f + (this.worldObj.rand.nextFloat() - this.worldObj.rand.nextFloat()) * 0.2f) * 0.7f);
                        for (int i2 = 0; i2 < 256; ++i2) {
                            final EntityItem entityitem = p_82196_1_.dropItem(Items.bone, 1);
                            entityitem.motionY = 1.0;
                            entityitem.delayBeforeCanPickup = 6000;
                            entityitem.lifespan = 40 + this.rand.nextInt(20);
                        }
                        p_82196_1_.addPotionEffect(new PotionEffect(Potion.wither.id, 100, 2));
                        p_82196_1_.attackEntityFrom(DamageSource.wither, 5.0f);
                        p_82196_1_.hurtResistantTime = 1;
                        break;
                    }
                    case 4: {
                        final EntityHarcadiumArrow entityarrow3 = new EntityHarcadiumArrow(this.worldObj, this, p_82196_1_, 1.6f, 1.0f);
                        entityarrow3.setIsCritical(true);
                        this.playSound("random.bow", 1.0f, 1.0f / (this.getRNG().nextFloat() * 0.4f + 0.8f));
                        this.worldObj.spawnEntityInWorld(entityarrow3);
                        break;
                    }
                }
            }
        }
        else {
            this.swingItem();
            final EntityHarcadiumArrow entityarrow4 = new EntityHarcadiumArrow(this.worldObj, this, p_82196_1_, 1.6f, (float)(14 - this.worldObj.difficultySetting.getDifficultyId() * 4));
            final int j = EnchantmentHelper.getEnchantmentLevel(Enchantment.power.effectId, this.getHeldItem());
            final int k = EnchantmentHelper.getEnchantmentLevel(Enchantment.punch.effectId, this.getHeldItem());
            entityarrow4.setDamage(p_82196_2_ * IMinion.getMinionAttackMultiplier(1.0, this.getMinionTypeInt(), 1) + this.rand.nextGaussian() * 0.25 + this.worldObj.difficultySetting.getDifficultyId() * 0.11f + this.getMinionTypeInt() * 3 + 2.0);
            entityarrow4.setArrowType(2);
            if (j > 0) {
                entityarrow4.setDamage(entityarrow4.getDamage() + j * 0.5 + 0.5);
            }
            if (k > 0) {
                entityarrow4.setKnockbackStrength(k);
            }
            if (EnchantmentHelper.getEnchantmentLevel(Enchantment.flame.effectId, this.getHeldItem()) > 0 || this.getSkeletonType() == 1) {
                entityarrow4.setFire(100);
            }
            this.playSound("random.bow", 1.0f, 1.0f / (this.getRNG().nextFloat() * 0.4f + 0.8f));
            this.worldObj.spawnEntityInWorld(entityarrow4);
        }
    }
    
    public int getSkeletonType() {
        return this.dataWatcher.getWatchableObjectByte(13);
    }
    
    public void setSkeletonType(final int p_82201_1_) {
        this.dataWatcher.updateObject(13, (byte)p_82201_1_);
        this.isImmuneToFire = (p_82201_1_ == 1 || this.getMinionTypeInt() >= 3);
        this.setMinionType(this.getMinionTypeInt());
        if (p_82201_1_ == 1) {
            this.setSize(0.6f, 2.39f);
            this.setCurrentItemOrArmor(0, new ItemStack(this.getDefaultEquipment()));
        }
        else {
            this.setSize(0.5f, 1.95f);
            this.setCurrentItemOrArmor(0, new ItemStack(Items.bow));
        }
    }
    
    public float getEyeHeight() {
        return (this.getSkeletonType() == 1) ? 2.088f : 1.74f;
    }
    
    public double getYOffset() {
        if (this.getSkeletonType() == 1) {
            return super.getYOffset() - 0.28;
        }
        return super.getYOffset() - 0.15;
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
    
    public EntityLiving getMaster() {
        return this.master;
    }
    
    public void setMaster(final EntityLiving entity) {
        this.master = entity;
    }
    
    public boolean isFriendly(final Entity entity) {
        return !TheTitans.isApril1st(this.worldObj) && entity != null && TheTitans.isSameFaction(this, entity);
    }
    
    public static class EntityAIFindEntityNearestInjuredAlly extends EntityAIBase
    {
        private final EntitySkeletonMinion field_179434_b;
        private EntityLivingBase field_179433_e;
        
        public EntityAIFindEntityNearestInjuredAlly(final EntitySkeletonMinion entityCaveSpiderPriest) {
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
            final List<?> list = this.field_179434_b.worldObj.getEntitiesWithinAABB(EntitySkeletonMinion.class, this.field_179434_b.boundingBox.expand(d0, d0, d0));
            if (list.isEmpty()) {
                return false;
            }
            for (Object o : list) {
                final EntitySkeletonMinion entity = (EntitySkeletonMinion) o;
                if (entity.getHealth() < entity.getMaxHealth() && entity.isEntityAlive() && entity.getSkeletonType() == this.field_179434_b.getSkeletonType()) {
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
