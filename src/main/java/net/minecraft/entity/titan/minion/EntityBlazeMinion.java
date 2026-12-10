// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.minion;

import net.minecraft.entity.misc.EntityXPBomb;
import java.util.List;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.util.StatCollector;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.projectile.EntityBlazeMinionFireball;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.projectile.EntityPotion;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.theTitans.common.api.DamageSourceExtra;
import net.minecraft.theTitans.client.ClientProxy;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.boss.EntityDragonPart;
import net.minecraft.entity.IEntityMultiPart;
import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.titan.EntityTitan;
import net.minecraft.entity.titan.ai.EntityAINearestTargetTitan;
import net.minecraft.entity.deity.IDeity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.titan.ai.EntityAIHurtByTargetTitan;
import net.minecraft.entity.titan.EntityBlazeTitan;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIAttackOnCollide;
import net.minecraft.entity.ai.EntityAIMoveTowardsRestriction;
import net.minecraft.entity.titan.ai.EntityAIBreakDoorMinion;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.world.World;
import net.minecraft.entity.ai.EntityAIArrowAttack;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.IRangedAttackMob;
import net.minecraft.entity.monster.EntityBlaze;

public class EntityBlazeMinion extends EntityBlaze implements IRangedAttackMob, ITemplar
{
    public int randomSoundDelay;
    public EntityLiving master;
    private int shootTimer;
    public EntityLiving entityToHeal;
    private int attackPattern;
    private final float heightOffset;
    private final EntityAIArrowAttack aiArrowAttack;
    public int deathTicks;
    
    public EntityBlazeMinion(final World worldIn) {
        super(worldIn);
        this.heightOffset = 0.5f;
        this.aiArrowAttack = new EntityAIArrowAttack(this, 1.0, 1, 64.0f);
        this.isImmuneToFire = true;
        this.getNavigator().setBreakDoors(true);
        this.getNavigator().setEnterDoors(true);
        this.getNavigator().setCanSwim(false);
        this.getNavigator().setAvoidsWater(true);
        this.tasks.addTask(0, new EntityAIFindEntityNearestInjuredAlly(this));
        this.tasks.addTask(0, new EntityAIBreakDoorMinion(this));
        this.tasks.addTask(1, new EntityAIMoveTowardsRestriction(this, 1.2));
        this.tasks.addTask(4, new EntityAIAttackOnCollide(this, 1.0, true));
        this.tasks.addTask(5, new EntityAIWander(this, 0.8));
        this.tasks.addTask(6, new EntityAIWatchClosest(this, EntityPlayer.class, 8.0f));
        this.tasks.addTask(6, new EntityAILookIdle(this));
        this.targetTasks.addTask(0, new EntityAIHurtByTargetTitan(this, true, new Class[] { EntityBlazeMinion.class, EntityBlazeTitan.class }));
        if (TheTitans.TitansFFAMode) {
            this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IDeity.BlazeTitanSorter));
        }
        else {
            this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IDeity.SearchForAThingToKill));
        }
    }
    
    protected void fall(final float p_70069_1_) {
        this.moveForward = 0.0f;
        this.moveStrafing = 0.0f;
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
    
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(19, 0);
    }
    
    public String getSummonName() {
        return "BlazeMinion";
    }
    
    public void setCombatTask() {
        this.tasks.removeTask(this.aiArrowAttack);
        if (this.attackPattern == 0 && TheTitans.isHeraldLevel(this.getMinionType())) {
            this.tasks.addTask(0, this.aiArrowAttack);
        }
    }
    
    protected String getLivingSound() {
        return TheTitans.isHeraldLevel(this.getMinionType()) ? "thetitans:titanBlazeBreathe" : super.getLivingSound();
    }
    
    protected String getHurtSound() {
        return TheTitans.isHeraldLevel(this.getMinionType()) ? "thetitans:titanBlazeGrunt" : super.getHurtSound();
    }
    
    protected String getDeathSound() {
        return TheTitans.isHeraldLevel(this.getMinionType()) ? "thetitans:titanBlazeDeath" : super.getDeathSound();
    }
    
    protected float getSoundPitch() {
        return TheTitans.isHeraldLevel(this.getMinionType()) ? (super.getSoundPitch() + (0.8f - this.getMinionTypeInt() * 0.1f)) : super.getSoundPitch();
    }
    
    @SideOnly(Side.CLIENT)
    public int getBrightnessForRender(final float p_70070_1_) {
        return 15728880;
    }
    
    public float getBrightness(final float p_70013_1_) {
        return 1.0f;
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
        this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(IMinion.getMinionAttackMultiplier(6.0, miniontype, 1));
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(IMinion.getMinionSpeedMultiplier(0.23, miniontype, 1));
        this.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(32.0 + miniontype * 8);
        this.experienceValue = IMinion.getMinionExpMultiplier(12, miniontype);
        this.setHealth(this.getMaxHealth());
    }
    
    public boolean attackEntityAsMob(final Entity p_70652_1_) {
        if (this.isBurning()) {
            p_70652_1_.setFire(10);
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
            return true;
        }
        return false;
    }
    
    public void onUpdate() {
        if (this.isDead && this.getMinionType() == EnumMinionType.LORD && this.getHealth() > 0.0f && !this.worldObj.isRemote) {
            this.isDead = false;
        }
        super.onUpdate();
    }
    
    public void onLivingUpdate() {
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
            IMinion.heraldOnUpdate(this, this.worldObj, this.rand, this.attackPattern == 0, this.heightOffset, 0.8);
        }
        if (this.isEntityAlive() || !TheTitans.isHeraldLevel(this.getMinionType())) {
            super.onLivingUpdate();
        }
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
    
    public boolean isAIEnabled() {
        return true;
    }
    
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.25);
    }
    
    public boolean canAttackClass(final Class p_70686_1_) {
        return p_70686_1_ != EntityBlazeMinion.class && p_70686_1_ != EntityBlazeTitan.class;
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
    
    protected void dropFewItems(final boolean p_70628_1_, final int p_70628_2_) {
        for (int j = this.rand.nextInt(2 + p_70628_2_), k = 0; k < j; ++k) {
            this.dropItem(Items.blaze_rod, 1);
        }
        for (int j = this.rand.nextInt(3 + p_70628_2_), k = 0; k < j; ++k) {
            this.dropItem(Items.glowstone_dust, 1);
        }
        if (this.isBurning()) {
            for (int j = this.rand.nextInt(2 + p_70628_2_), k = 0; k < j; ++k) {
                this.dropItem(Items.blaze_rod, 1);
            }
        }
        if (this.rand.nextInt(60) == 0 || (this.isBurning() && this.rand.nextInt(2) == 0) || this.rand.nextInt(1 + p_70628_2_) > 0) {
            this.entityDropItem(new ItemStack(Blocks.fire), 0.0f);
        }
        IMinion.minionLoot(this, this, this.worldObj, this.rand, p_70628_2_);
    }
    
    public void attackEntityWithRangedAttack(final EntityLivingBase p_82196_1_, final float p_82196_2_) {
        this.swingItem();
        if (this.getDistanceSqToEntity(p_82196_1_) < p_82196_1_.width * p_82196_1_.width + 36.0) {
            this.attackEntityAsMob(p_82196_1_);
        }
        else {
            switch (this.rand.nextInt(3)) {
                case 0: {
                    for (int i = 0; i < 20; ++i) {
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
                        entitypotion.setThrowableHeading(d2, d3 + f1 * 0.2f, d4, 2.0f, 25.0f);
                        this.worldObj.spawnEntityInWorld(entitypotion);
                    }
                    break;
                }
                case 1: {
                    for (int i = 0; i < 10; ++i) {
                        final EntityArrow entityarrow = new EntityArrow(this.worldObj, this, p_82196_1_, 1.6f, 9.0f);
                        entityarrow.setIsCritical(true);
                        entityarrow.setDamage(p_82196_2_ * 2.0f + this.rand.nextGaussian() * 0.25 + this.worldObj.difficultySetting.getDifficultyId() * 0.11f);
                        this.playSound("random.bow", 1.0f, 1.0f / (this.getRNG().nextFloat() * 0.4f + 0.8f));
                        this.worldObj.spawnEntityInWorld(entityarrow);
                    }
                    break;
                }
                case 2: {
                    for (int i = 0; i < 50; ++i) {
                        final double d5 = this.getDistanceSqToEntity(p_82196_1_);
                        final double d6 = p_82196_1_.posX - this.posX;
                        final double d7 = p_82196_1_.boundingBox.minY + p_82196_1_.height / 2.0f - (this.posY + p_82196_1_.height / 2.0f);
                        final double d8 = p_82196_1_.posZ - this.posZ;
                        final float f2 = MathHelper.sqrt_float(MathHelper.sqrt_double(d5)) * 0.1f;
                        this.worldObj.playAuxSFXAtEntity(null, 1009, (int)this.posX, (int)this.posY, (int)this.posZ, 0);
                        final EntityBlazeMinionFireball entitysmallfireball = new EntityBlazeMinionFireball(this.worldObj, this, d6 + this.getRNG().nextGaussian() * f2, d7, d8 + this.getRNG().nextGaussian() * f2);
                        entitysmallfireball.posY = this.posY + 1.6;
                        this.worldObj.spawnEntityInWorld(entitysmallfireball);
                    }
                    break;
                }
            }
        }
    }
    
    public void TransformEntity(final Entity entity) {
        entity.worldObj.newExplosion(entity, entity.posX, entity.posY, entity.posZ, 16.0f, true, entity.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing"));
        final EntityBlazeTitan entitytitan = new EntityBlazeTitan(entity.worldObj);
        entitytitan.setLocationAndAngles(entity.posX, entity.posY, entity.posZ, entity.rotationYaw, 0.0f);
        entity.setDead();
        entity.worldObj.spawnEntityInWorld(entitytitan);
        entitytitan.playSound("thetitans:titanBlazeBreathe", 100.0f, 0.8f);
    }
    
    protected float applyPotionDamageCalculations(final DamageSource p_70672_1_, float p_70672_2_) {
        if (this.getMinionTypeInt() >= 3) {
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
    
    public void writeEntityToNBT(final NBTTagCompound tagCompound) {
        super.writeEntityToNBT(tagCompound);
        tagCompound.setInteger("MinionType", this.getMinionTypeInt());
    }
    
    public void readEntityFromNBT(final NBTTagCompound tagCompund) {
        super.readEntityFromNBT(tagCompund);
        this.setMinionType(tagCompund.getInteger("MinionType"));
    }
    
    public String getCommandSenderName() {
        if (this.getMinionType() == EnumMinionType.LORD) {
            return "Igneous, The Fire Lord";
        }
        return StatCollector.translateToLocal("entity.Blaze.name") + " " + StatCollector.translateToLocal("rank." + this.getMinionType().getKey());
    }
    
    public IEntityLivingData onSpawnWithEgg(final IEntityLivingData p_110161_1_) {
        final IEntityLivingData p_110161_1_2 = super.onSpawnWithEgg(p_110161_1_);
        IMinion.minionRandomizer(this, this.worldObj, this.rand, this.worldObj.getClosestPlayerToEntity(this, -1.0), "BlazeMinion", this.posX, this.posY, this.posZ);
        return p_110161_1_2;
    }
    
    protected void updateAITasks() {
        if (this.randomSoundDelay > 0 && --this.randomSoundDelay == 0) {
            this.playSound(this.getHurtSound(), this.getSoundVolume(), this.getSoundPitch() + 0.25f);
        }
        if (this.isCollidedHorizontally && this.master != null) {
            this.motionY = 0.2;
        }
        if (this.getAttackTarget() != null && !this.getAttackTarget().isEntityAlive()) {
            this.setAttackTarget(null);
        }
        if (this.getAttackTarget() != null && this.getDistanceSqToEntity(this.getAttackTarget()) > 256.0) {
            this.getMoveHelper().setMoveTo(this.getAttackTarget().posX, this.getAttackTarget().posY, this.getAttackTarget().posZ, 1.0);
        }
        if (this.getAttackTarget() != null) {
            final float f = this.getAttackTarget().getDistanceToEntity(this);
            final double d0 = this.getAttackTarget().posX - this.posX;
            final double d2 = this.getAttackTarget().boundingBox.minY + this.getAttackTarget().height / 2.0f - (this.posY + this.getEyeHeight());
            final double d3 = this.getAttackTarget().posZ - this.posZ;
            if (f < 256.0) {
                if (this.attackTime == 0) {
                    ++this.shootTimer;
                    if (this.shootTimer == 1) {
                        this.attackTime = 60;
                        this.func_70844_e(true);
                    }
                    else if (this.shootTimer <= 4) {
                        this.attackTime = 6;
                    }
                    else {
                        this.attackTime = 100;
                        this.shootTimer = 0;
                        this.func_70844_e(false);
                    }
                    if (this.shootTimer > 1) {
                        final float f2 = MathHelper.sqrt_float(f) * 0.5f;
                        this.worldObj.playAuxSFXAtEntity(null, 1009, (int)this.posX, (int)this.posY, (int)this.posZ, 0);
                        for (int i = 0; i < 1; ++i) {
                            final EntityBlazeMinionFireball entitysmallfireball = new EntityBlazeMinionFireball(this.worldObj, this, d0 + this.rand.nextGaussian() * f2, d2, d3 + this.rand.nextGaussian() * f2);
                            entitysmallfireball.posY = this.posY + this.height / 2.0f + 0.5;
                            this.worldObj.spawnEntityInWorld(entitysmallfireball);
                        }
                    }
                }
            }
            else {
                this.getMoveHelper().setMoveTo(this.getAttackTarget().posX, this.getAttackTarget().posY, this.getAttackTarget().posZ, 1.0);
            }
            this.rotationYaw = (float)(Math.atan2(d3, d0) * 180.0 / 3.141592653589793) - 90.0f;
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
                    if (entity != null && entity instanceof EntityBlazeTitan) {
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
    
    public EntityLiving getMaster() {
        return this.master;
    }
    
    public void setMaster(final EntityLiving entity) {
        this.master = entity;
    }
    
    public String getSummonSound() {
        return "mob.blaze.breathe";
    }
    
    public double getSummonYOffset() {
        return 2.0;
    }
    
    public boolean startGrounded() {
        return false;
    }
    
    public boolean isFriendly(final Entity entity) {
        return !TheTitans.isApril1st(this.worldObj) && entity != null && TheTitans.isSameFaction(this, entity);
    }
    
    public static class EntityAIFindEntityNearestInjuredAlly extends EntityAIBase
    {
        private final EntityBlazeMinion field_179434_b;
        private EntityLivingBase field_179433_e;
        
        public EntityAIFindEntityNearestInjuredAlly(final EntityBlazeMinion entityCaveSpiderPriest) {
            this.field_179434_b = entityCaveSpiderPriest;
        }
        
        public boolean shouldExecute() {
            if (!this.field_179434_b.isEntityAlive()) {
                return false;
            }
            if (this.field_179434_b.getMinionType() == EnumMinionType.LOYALIST) {
                return false;
            }
            if (this.field_179434_b.getAttackTarget() != null || this.field_179434_b.getEntityToAttack() != null) {
                return false;
            }
            if (this.field_179433_e != null) {
                return false;
            }
            final double d0 = this.func_179431_f();
            final List<?> list = this.field_179434_b.worldObj.getEntitiesWithinAABB(EntityBlazeMinion.class, this.field_179434_b.boundingBox.expand(d0, d0, d0));
            if (list.isEmpty()) {
                return false;
            }
            for (Object o : list) {
                final EntityBlazeMinion entity = (EntityBlazeMinion) o;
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
