// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.minion;

import java.util.Calendar;
import net.minecraft.init.Blocks;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.Potion;
import net.minecraft.entity.projectile.EntityLargeFireball;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.projectile.EntityPotion;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.misc.EntityXPBomb;
import java.util.List;
import net.minecraft.theTitans.common.api.DamageSourceExtra;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import java.util.UUID;

import net.minecraft.init.Items;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.StatCollector;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemArmor;
import net.minecraft.theTitans.client.ClientProxy;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.boss.EntityDragonPart;
import net.minecraft.entity.IEntityMultiPart;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.Entity;
import net.minecraft.block.Block;
import net.minecraft.entity.titan.EntityTitan;
import net.minecraft.entity.titan.ai.EntityAINearestTargetTitan;
import net.minecraft.entity.deity.IDeity;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.titan.ai.EntityAIHurtByTargetTitan;
import net.minecraft.entity.titan.EntityPigZombieTitan;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIMoveThroughVillage;
import net.minecraft.entity.ai.EntityAIAttackOnCollide;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIMoveTowardsRestriction;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.titan.ai.EntityAIBreakDoorMinion;
import net.minecraft.world.World;
import net.minecraft.entity.ai.EntityAIArrowAttack;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.IRangedAttackMob;
import net.minecraft.entity.monster.EntityPigZombie;

public class EntityPigZombieMinion extends EntityPigZombie implements IRangedAttackMob, ITemplar
{
    public EntityLiving master;
    public int angerLevel;
    public int randomSoundDelay;
    public EntityLiving entityToHeal;
    private int attackPattern;
    private final EntityAIArrowAttack aiArrowAttack;
    private float heightOffset;
    private int heightOffsetUpdateTime;
    public int deathTicks;
    
    public EntityPigZombieMinion(final World worldIn) {
        super(worldIn);
        this.aiArrowAttack = new EntityAIArrowAttack(this, 1.0, 10, 64.0f);
        this.heightOffset = 0.5f;
        for (int i = 0; i < this.equipmentDropChances.length; ++i) {
            this.equipmentDropChances[i] = 0.2f;
        }
        this.setSize(0.5f, 1.85f);
        this.getNavigator().setBreakDoors(true);
        this.getNavigator().setEnterDoors(true);
        this.tasks.addTask(0, new EntityAIBreakDoorMinion(this));
        this.tasks.addTask(1, new EntityAIMoveTowardsRestriction(this, 1.3));
        this.tasks.addTask(0, new EntityAIFindEntityNearestInjuredAlly(this));
        this.tasks.addTask(2, new EntityAIAttackOnCollide(this, EntityLivingBase.class, 1.3, true));
        this.tasks.addTask(6, new EntityAIMoveThroughVillage(this, 1.0, false));
        this.tasks.addTask(6, new EntityAIWander(this, 1.0));
        this.targetTasks.addTask(0, new EntityAIHurtByTargetTitan(this, true, new Class[] { EntityPigZombieMinion.class, EntityPigZombieTitan.class, EntityGhastGuard.class }));
        if (TheTitans.TitansFFAMode) {
            this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IDeity.PigZombieTitanSorter));
        }
        else {
            this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IDeity.SearchForAThingToKill));
        }
    }
    
    public String getSummonName() {
        return "PigZombieMinion";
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
    
    protected void func_145780_a(final int p_145780_1_, final int p_145780_2_, final int p_145780_3_, final Block p_145780_4_) {
        this.playSound("mob.pig.step", 0.15f, 1.0f);
        this.playSound("mob.zombie.step", 0.15f, 1.0f);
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
            if (p_70652_1_ instanceof EntityLivingBase && this.getMinionTypeInt() >= 3) {
                TheTitans.inflictPotionEffect((EntityLivingBase)p_70652_1_, this.worldObj, ClientProxy.electricJudgment.id, 6, 0);
            }
            return true;
        }
        return false;
    }
    
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(19, 0);
    }
    
    public void setCombatTask() {
        this.tasks.removeTask(this.aiArrowAttack);
        if (this.attackPattern == 0 && TheTitans.isHeraldLevel(this.getMinionType())) {
            this.tasks.addTask(0, this.aiArrowAttack);
        }
    }
    
    protected String getLivingSound() {
        return TheTitans.isHeraldLevel(this.getMinionType()) ? "thetitans:titanPigZombieLiving" : "mob.zombiepig.zpig";
    }
    
    protected String getHurtSound() {
        return TheTitans.isHeraldLevel(this.getMinionType()) ? "thetitans:titanPigZombieGrunt" : "mob.zombiepig.zpighurt";
    }
    
    protected String getDeathSound() {
        return TheTitans.isHeraldLevel(this.getMinionType()) ? "thetitans:titanPigZombieDeath" : "mob.zombiepig.zpigdeath";
    }
    
    protected float getSoundPitch() {
        return TheTitans.isHeraldLevel(this.getMinionType()) ? (super.getSoundPitch() + (0.8f - this.getMinionTypeInt() * 0.1f)) : super.getSoundPitch();
    }
    
    public int getTotalArmorValue() {
        int i = 2;
        for (final ItemStack itemstack : this.getLastActiveItems()) {
            if (itemstack != null && itemstack.getItem() instanceof ItemArmor) {
                final int l = ((ItemArmor)itemstack.getItem()).damageReduceAmount;
                i += l;
            }
        }
        switch (this.getMinionTypeInt()) {
            case 1: {
                i += 2;
                break;
            }
            case 2: {
                i += 5;
                break;
            }
            case 3: {
                i += 10;
                break;
            }
            case 4: {
                i += 20;
                break;
            }
            case 5: {
                i += 16;
                break;
            }
            case 6: {
                i += 22;
                break;
            }
            case 7: {
                i += 23;
                break;
            }
            case 8: {
                i += 24;
                break;
            }
        }
        if (i > 24) {
            i = 24;
        }
        return i;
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
            return "Pork, Lord of Swine";
        }
        return StatCollector.translateToLocal("entity.PigZombie.name") + " " + StatCollector.translateToLocal("rank." + this.getMinionType().getKey());
    }
    
    public void writeEntityToNBT(final NBTTagCompound tagCompound) {
        super.writeEntityToNBT(tagCompound);
        tagCompound.setInteger("MinionType", this.getMinionTypeInt());
    }
    
    public void readEntityFromNBT(final NBTTagCompound tagCompund) {
        super.readEntityFromNBT(tagCompund);
        this.setMinionType(tagCompund.getInteger("MinionType"));
    }
    
    public int getMinionTypeInt() {
        return this.dataWatcher.getWatchableObjectInt(19);
    }
    
    public EnumMinionType getMinionType() {
        return IMinion.minionTypes(this.getMinionTypeInt());
    }
    
    public void setMinionType(final int miniontype) {
        this.dataWatcher.updateObject(19, miniontype);
        this.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue((miniontype >= 3) ? 1.0 : 0.0);
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(IMinion.getMinionHealthMultiplier(20.0, miniontype, 1));
        this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(IMinion.getMinionAttackMultiplier(5.0, miniontype, 1));
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(IMinion.getMinionSpeedMultiplier(0.25, miniontype, 1));
        this.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(16.0 + miniontype * 8);
        this.experienceValue = IMinion.getMinionExpMultiplier(12, miniontype);
        this.setHealth(this.getMaxHealth());
    }
    
    protected void dropFewItems(final boolean p_70628_1_, final int p_70628_2_) {
        for (int j = this.rand.nextInt(3 + p_70628_2_), k = 0; k < j; ++k) {
            this.dropItem(Items.rotten_flesh, 1);
        }
        for (int j = this.rand.nextInt(3 + p_70628_2_), k = 0; k < j; ++k) {
            this.dropItem(Items.gold_nugget, 1);
        }
        for (int j = this.rand.nextInt(2 + p_70628_2_), k = 0; k < j; ++k) {
            this.dropItem(Items.bone, 1);
        }
        for (int j = this.rand.nextInt(2 + p_70628_2_), k = 0; k < j; ++k) {
            this.dropItem(Items.cooked_porkchop, 1);
        }
        IMinion.minionLoot(this, this, this.worldObj, this.rand, p_70628_2_);
    }
    
    public boolean isAIEnabled() {
        return true;
    }
    
    public boolean isAngry() {
        return this.angerLevel > 0;
    }
    
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.25);
    }
    
    public boolean canAttackClass(final Class p_70686_1_) {
        return p_70686_1_ != EntityPigZombieMinion.class && p_70686_1_ != EntityGhastGuard.class && p_70686_1_ != EntityPigZombieTitan.class;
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
        if (this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).getModifier(UUID.fromString("49455A49-7EC5-45BA-B886-3B90B23A1718")) != null) {
            this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).removeModifier(new AttributeModifier(UUID.fromString("49455A49-7EC5-45BA-B886-3B90B23A1718"), "Attacking speed boost", 0.45, 0).setSaved(false));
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
    
    protected void fall(final float p_70069_1_) {
        if (!TheTitans.isHeraldLevel(this.getMinionType())) {
            super.fall(p_70069_1_);
        }
        this.moveForward = 0.0f;
        this.moveStrafing = 0.0f;
    }
    
    @SideOnly(Side.CLIENT)
    public int getBrightnessForRender(final float p_70070_1_) {
        return super.getBrightnessForRender(p_70070_1_);
    }
    
    public float getBrightness(final float p_70013_1_) {
        return super.getBrightness(p_70013_1_);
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
    
    protected void updateAITasks() {
        if (this.isCollidedHorizontally && this.master != null) {
            this.motionY = 0.2;
        }
        if (this.randomSoundDelay > 0 && --this.randomSoundDelay == 0) {
            this.playSound("mob.zombiepig.zpigangry", this.getSoundVolume() * 2.0f, this.getSoundPitch());
        }
        if (this.getAttackTarget() != null) {
            this.setRevengeTarget(this.getAttackTarget());
            if (this.onGround && this.getAttackTarget().onGround) {
                this.getNavigator().tryMoveToEntityLiving(this.getAttackTarget(), 1.2000000476837158);
            }
            if (!this.getAttackTarget().isEntityAlive()) {
                this.setAttackTarget(null);
            }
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
                    if (entity != null && entity instanceof EntityPigZombieTitan) {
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
    
    public void TransformEntity(final Entity entity) {
        entity.worldObj.newExplosion(entity, entity.posX, entity.posY, entity.posZ, 18.0f, true, entity.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing"));
        final EntityPigZombieTitan entitytitan = new EntityPigZombieTitan(entity.worldObj);
        entitytitan.setLocationAndAngles(entity.posX, entity.posY, entity.posZ, entity.rotationYaw, 0.0f);
        entity.setDead();
        entity.worldObj.spawnEntityInWorld(entitytitan);
    }
    
    public void attackEntityWithRangedAttack(final EntityLivingBase p_82196_1_, final float p_82196_2_) {
        this.swingItem();
        if (this.getDistanceSqToEntity(p_82196_1_) < p_82196_1_.width * p_82196_1_.width + 36.0) {
            this.attackEntityAsMob(p_82196_1_);
        }
        else {
            switch (this.rand.nextInt(4)) {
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
                    entitypotion.setThrowableHeading(d2, d3 + f1 * 0.2f, d4, 1.6f, f1 / 20.0f);
                    this.worldObj.spawnEntityInWorld(entitypotion);
                    break;
                }
                case 2: {
                    this.getDistanceSqToEntity(p_82196_1_);
                    final double d5 = p_82196_1_.posX - this.posX;
                    final double d6 = p_82196_1_.boundingBox.minY + p_82196_1_.height / 2.0f - (this.posY + p_82196_1_.height / 2.0f);
                    final double d7 = p_82196_1_.posZ - this.posZ;
                    this.worldObj.playAuxSFXAtEntity(null, 1009, (int)this.posX, (int)this.posY, (int)this.posZ, 0);
                    final EntityLargeFireball entitylargefireball = new EntityLargeFireball(this.worldObj, this, d5, d6, d7);
                    entitylargefireball.posY = this.posY + 1.6;
                    this.worldObj.spawnEntityInWorld(entitylargefireball);
                    break;
                }
                case 3: {
                    this.playSound("mob.zombiepig.zpighurt", 1.0f, 0.5f);
                    this.worldObj.playSoundEffect(p_82196_1_.posX, p_82196_1_.posY, p_82196_1_.posZ, "random.explode", 4.0f, (1.0f + (this.worldObj.rand.nextFloat() - this.worldObj.rand.nextFloat()) * 0.2f) * 0.7f);
                    for (int i = 0; i < 128; ++i) {
                        final EntityItem entityitem = p_82196_1_.dropItem(Items.rotten_flesh, 1);
                        entityitem.delayBeforeCanPickup = 6000;
                        entityitem.lifespan = 40 + this.rand.nextInt(20);
                        final EntityItem entityitem2 = p_82196_1_.dropItem(Items.gold_nugget, 1);
                        entityitem2.delayBeforeCanPickup = 6000;
                        entityitem2.lifespan = 40 + this.rand.nextInt(20);
                    }
                    p_82196_1_.addPotionEffect(new PotionEffect(Potion.hunger.id, 100, 2));
                    p_82196_1_.attackEntityFrom(DamageSource.starve, 10.0f);
                    p_82196_1_.hurtResistantTime = 1;
                    break;
                }
            }
        }
    }
    
    public void becomeAngryAt(final Entity p_70835_1_) {
        this.angerLevel = 400 + this.rand.nextInt(400);
        this.randomSoundDelay = this.rand.nextInt(20);
        if (p_70835_1_ instanceof EntityLivingBase) {
            this.setRevengeTarget((EntityLivingBase)p_70835_1_);
            this.setAttackTarget((EntityLivingBase)p_70835_1_);
        }
    }
    
    public IEntityLivingData onSpawnWithEgg(final IEntityLivingData p_110161_1_) {
        super.onSpawnWithEgg(p_110161_1_);
        final float f = this.worldObj.func_147462_b(this.posX, this.posY, this.posZ);
        this.setCanPickUpLoot(true);
        final Calendar calendar = this.worldObj.getCurrentDate();
        if (!this.isChild() && !this.isVillager() && calendar.get(Calendar.MONTH) + 1 == 10) {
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
        if (this.rand.nextFloat() < f * (this.getMinionTypeInt() * 0.1f + 0.1f)) {
            this.getEntityAttribute(EntityPigZombieMinion.field_110186_bp).applyModifier(new AttributeModifier("Leader zombie bonus", this.rand.nextDouble() * 0.25 + 0.5, 0));
            this.getEntityAttribute(SharedMonsterAttributes.maxHealth).applyModifier(new AttributeModifier("Leader zombie bonus", this.rand.nextDouble() * 3.0 + 4.0, 2));
        }
        this.setVillager(false);
        IMinion.minionRandomizer(this, this.worldObj, this.rand, this.worldObj.getClosestPlayerToEntity(this, -1.0), "PigZombieMinion", this.posX, this.posY, this.posZ);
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
    
    public static class EntityAIFindEntityNearestInjuredAlly extends EntityAIBase
    {
        private final EntityPigZombieMinion field_179434_b;
        private EntityLivingBase field_179433_e;
        
        public EntityAIFindEntityNearestInjuredAlly(final EntityPigZombieMinion entityPigZombieMinion) {
            this.field_179434_b = entityPigZombieMinion;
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
            final List<?> list = this.field_179434_b.worldObj.getEntitiesWithinAABB(EntityPigZombieMinion.class, this.field_179434_b.boundingBox.expand(d0, d0, d0));
            if (list.isEmpty()) {
                return false;
            }
            for (Object o : list) {
                final EntityPigZombieMinion entity = (EntityPigZombieMinion) o;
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
