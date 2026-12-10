// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.misc;

import net.minecraft.pathfinding.PathPoint;
import net.minecraft.pathfinding.PathEntity;
import java.util.Random;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.living.EnderTeleportEvent;
import net.minecraft.util.Vec3;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.theTitans.world.WorldProviderNowhere;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.monster.EntityCaveSpider;
import net.minecraft.entity.monster.EntitySpider;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.Entity;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.util.MathHelper;
import net.minecraft.theTitans.init.TitansAchievments;
import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.init.Blocks;
import net.minecraft.theTitans.init.TitanBlocks;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.WorldProviderHell;
import net.minecraft.theTitans.common.events.EventData;
import net.minecraft.world.WorldProviderEnd;
import net.minecraft.util.EntityDamageSourceIndirect;
import net.minecraft.util.DamageSource;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.StatCollector;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.monster.EntityGolem;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIMoveTowardsTarget;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.EntityCreature;
import net.minecraft.world.World;
import net.minecraft.entity.monster.EntityMob;

public class EntityEvilGolem extends EntityMob implements IVariedMob
{
    private int attackTimer;
    private int teleportDelay;
    
    public EntityEvilGolem(final World p_i1738_1_) {
        super(p_i1738_1_);
        this.setSize(1.45f, 3.2f);
        this.getNavigator().setAvoidsWater(true);
        this.tasks.addTask(1, new EntityAIAttackOnCollideGolem(this, 1.0, true));
        this.tasks.addTask(2, new EntityAIMoveTowardsTarget(this, 0.9, 32.0f));
        this.tasks.addTask(6, new EntityAIWander(this, 0.6));
        this.tasks.addTask(8, new EntityAIWatchClosest(this, EntityPlayer.class, 8.0f));
        this.tasks.addTask(8, new EntityAILookIdle(this));
        this.targetTasks.addTask(1, new EntityAIHurtByTarget(this, false));
        this.targetTasks.addTask(2, new EntityAINearestAttackableTarget(this, EntityGolem.class, 0, false));
        this.targetTasks.addTask(2, new EntityAINearestAttackableTarget(this, EntityPlayer.class, 0, false));
        this.experienceValue = 25;
        this.func_110163_bv();
    }
    
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(16, (byte) 0);
        this.dataWatcher.addObject(31, 0);
    }
    
    public int getMobType() {
        return this.dataWatcher.getWatchableObjectInt(31);
    }
    
    public void setMobType(final int miniontype) {
        this.dataWatcher.updateObject(31, miniontype);
        this.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue((miniontype == 3) ? 64.0 : 32.0);
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(TheTitans.adjustValueToProgressionSystem(this.worldObj, this.getMobHealth()));
        this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(TheTitans.adjustValueToProgressionSystem(this.worldObj, this.getMobAttack()));
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(this.getMobSpeed());
        this.setHealth(this.getMaxHealth());
        this.experienceValue = (int)(this.getMobHealth() / 40.0);
    }
    
    public String getCommandSenderName() {
        return StatCollector.translateToLocal("entity." + this.getVarientNames() + ".name");
    }
    
    public String getVarientNames() {
        switch (this.getMobType()) {
            case 1: {
                return "GolemSkeletonWither";
            }
            case 2: {
                return "GoldenGuardian";
            }
            case 3: {
                return "GolemEnder";
            }
            case 4: {
                return "GolemSpider";
            }
            default: {
                return "GolemZombie";
            }
        }
    }
    
    public double getMobHealth() {
        switch (this.getMobType()) {
            case 1: {
                return 1500.0;
            }
            case 2: {
                return 3000.0;
            }
            case 3: {
                return 10000.0;
            }
            case 4: {
                return 750.0;
            }
            default: {
                return 1000.0;
            }
        }
    }
    
    public double getMobAttack() {
        switch (this.getMobType()) {
            case 1: {
                return 27.0;
            }
            case 2: {
                return 28.0;
            }
            case 3: {
                return 70.0;
            }
            case 4: {
                return 18.0;
            }
            default: {
                return 25.0;
            }
        }
    }
    
    public double getMobSpeed() {
        switch (this.getMobType()) {
            case 1: {
                return 0.25;
            }
            case 2: {
                return 0.3;
            }
            case 3: {
                return 0.25;
            }
            case 4: {
                return 0.325;
            }
            default: {
                return 0.275;
            }
        }
    }
    
    public void writeEntityToNBT(final NBTTagCompound tagCompound) {
        super.writeEntityToNBT(tagCompound);
        tagCompound.setInteger("Type", this.getMobType());
    }
    
    public void readEntityFromNBT(final NBTTagCompound tagCompund) {
        super.readEntityFromNBT(tagCompund);
        this.setMobType(tagCompund.getInteger("Type"));
    }
    
    @SideOnly(Side.CLIENT)
    public int getAttackTimer() {
        return this.attackTimer;
    }
    
    public float getEyeHeight() {
        return 2.9f;
    }
    
    public boolean attackEntityFrom(final DamageSource p_70097_1_, final float p_70097_2_) {
        if (this.isEntityInvulnerable()) {
            return false;
        }
        if (this.getMobType() == 3 && p_70097_1_ instanceof EntityDamageSourceIndirect) {
            for (int i = 0; i < 64; ++i) {
                if (this.teleportRandomly()) {
                    return true;
                }
            }
            return false;
        }
        return super.attackEntityFrom(p_70097_1_, p_70097_2_);
    }
    
    public boolean getCanSpawnHere() {
        if (this.worldObj.provider instanceof WorldProviderEnd) {
            return this.rand.nextInt(3) == 0 && EventData.getBool(this.worldObj, "PostDragon") && super.getCanSpawnHere();
        }
        if (this.worldObj.provider instanceof WorldProviderHell) {
            return this.rand.nextInt(3) == 0 && EventData.getBool(this.worldObj, "PostWither") && super.getCanSpawnHere();
        }
        return this.rand.nextInt(10) == 0 && super.getCanSpawnHere();
    }
    
    public void onUpdate() {
        super.onUpdate();
        if (!this.worldObj.isRemote && this.getMobType() == 4) {
            this.setBesideClimbableBlock(this.isCollidedHorizontally);
        }
        if (!this.worldObj.isRemote && this.getMobType() == 0) {
            if (this.isBurning() && this.ticksExisted % 5 == 0) {
                this.setFire(21);
                this.attackEntityFrom(DamageSource.onFire, 4.0f);
                this.hurtResistantTime = 0;
            }
            if (!this.worldObj.isDaytime() && !this.worldObj.canBlockSeeTheSky((int)this.posX, (int)(this.posY + this.getEyeHeight()), (int)this.posZ)) {
                this.setLocationAndAngles(this.posX, this.worldObj.getTopSolidOrLiquidBlock((int)this.posX, (int)this.posZ), this.posZ, 0.0f, 0.0f);
            }
        }
    }
    
    protected void fall(final float p_70069_1_) {
    }
    
    public boolean isPotionApplicable(final PotionEffect p_70687_1_) {
        return (this.getMobType() != 4 || p_70687_1_.getPotionID() != Potion.poison.id) && super.isPotionApplicable(p_70687_1_);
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
    
    public boolean isAIEnabled() {
        return true;
    }
    
    protected int decreaseAirSupply(final int p_70682_1_) {
        return p_70682_1_;
    }
    
    protected Item getDropItem() {
        switch (this.getMobType()) {
            case 1: {
                return Items.coal;
            }
            case 2: {
                return Items.gold_ingot;
            }
            case 3: {
                return Items.ender_eye;
            }
            case 4: {
                return Items.string;
            }
            default: {
                return Items.rotten_flesh;
            }
        }
    }
    
    protected Item getSecondDropItem() {
        switch (this.getMobType()) {
            case 1: {
                return Items.bone;
            }
            case 2: {
                return Items.gold_ingot;
            }
            case 3: {
                return Items.ender_pearl;
            }
            case 4: {
                return Items.fermented_spider_eye;
            }
            default: {
                return this.rand.nextBoolean() ? Items.carrot : Items.potato;
            }
        }
    }
    
    protected void dropRareDrop(final int p_70600_1_) {
        switch (this.getMobType()) {
            case 1: {
                this.entityDropItem(new ItemStack(Items.skull, 1, 1), 0.0f);
                break;
            }
            case 2: {
                this.entityDropItem(new ItemStack(Items.golden_apple, 4, 1), 0.0f);
                break;
            }
            case 3: {
                this.entityDropItem(new ItemStack(TitanBlocks.titanium_block, 1), 0.0f);
                break;
            }
            case 4: {
                this.entityDropItem(new ItemStack(Blocks.web, 64), 0.0f);
                break;
            }
            default: {
                this.entityDropItem(new ItemStack(Items.skull, 1, 2), 0.0f);
                break;
            }
        }
    }
    
    protected void dropFewItems(final boolean p_70628_1_, final int p_70628_2_) {
        Item item = this.getDropItem();
        if (item != null) {
            int j = 16 + this.rand.nextInt(16);
            if (p_70628_2_ > 0) {
                j += this.rand.nextInt(p_70628_2_ + 1);
            }
            for (int k = 0; k < j; ++k) {
                this.dropItem(item, 1);
            }
        }
        item = this.getSecondDropItem();
        if (item != null) {
            int j = 4 + this.rand.nextInt(8);
            if (p_70628_2_ > 0) {
                j += this.rand.nextInt(p_70628_2_ + 1);
            }
            for (int k = 0; k < j; ++k) {
                this.dropItem(item, 1);
            }
        }
        switch (this.getMobType()) {
            case 1: {
                item = Item.getItemFromBlock(Blocks.coal_block);
                break;
            }
            case 2: {
                item = Item.getItemFromBlock(Blocks.gold_block);
                break;
            }
            case 3: {
                item = TitanItems.titanium_ingot;
                break;
            }
            case 4: {
                item = Item.getItemFromBlock(Blocks.web);
                break;
            }
            default: {
                item = Item.getItemFromBlock(Blocks.iron_block);
                break;
            }
        }
        if (item != null) {
            int j = this.rand.nextInt(3);
            if (p_70628_2_ > 0) {
                j += this.rand.nextInt(p_70628_2_ + 1);
            }
            for (int k = 0; k < j; ++k) {
                this.dropItem(item, 1);
            }
        }
    }
    
    public void onDeath(final DamageSource p_70645_1_) {
        super.onDeath(p_70645_1_);
        if (p_70645_1_.getEntity() instanceof EntityPlayer && this.getMobType() > 0) {
            final EntityPlayer entityplayer = (EntityPlayer)p_70645_1_.getEntity();
            switch (this.getMobType()) {
                case 1: {
                    entityplayer.triggerAchievement(TitansAchievments.killWitheredGoliath);
                    break;
                }
                case 2: {
                    entityplayer.triggerAchievement(TitansAchievments.killGoldenGuardian);
                    break;
                }
                case 3: {
                    entityplayer.triggerAchievement(TitansAchievments.killBruterman);
                    break;
                }
                case 4: {
                    entityplayer.triggerAchievement(TitansAchievments.killStrongSpider);
                    break;
                }
                default: {
                    entityplayer.triggerAchievement(TitansAchievments.killZombieBrute);
                    break;
                }
            }
        }
    }
    
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (this.getMobType() == 0 && !this.worldObj.isRemote) {
            if (this.worldObj.isDaytime()) {
                final float f = this.getBrightness(1.0f);
                if (f > 0.5f && this.rand.nextFloat() * 30.0f < (f - 0.4f) * 2.0f && this.worldObj.canBlockSeeTheSky(MathHelper.floor_double(this.posX), MathHelper.floor_double(this.posY), MathHelper.floor_double(this.posZ))) {
                    this.setFire(8);
                }
            }
            else {
                if (this.ticksExisted % 60 == 0) {
                    this.heal(2.0f);
                }
                if (this.rand.nextInt(160) == 0) {
                    final double d1 = this.posX + (this.rand.nextDouble() * 2.0 - 1.0) * 30.0;
                    final double d2 = this.posZ + (this.rand.nextDouble() * 2.0 - 1.0) * 30.0;
                    final double d3 = this.worldObj.getTopSolidOrLiquidBlock((int)d1, (int)d2);
                    final EntityZombie summon = new EntityZombie(this.worldObj);
                    summon.copyLocationAndAnglesFrom(this);
                    summon.setPosition(d1, d3, d2);
                    this.worldObj.spawnEntityInWorld(summon);
                    summon.onSpawnWithEgg(null);
                }
            }
        }
        if (this.getMobType() == 4 && !this.worldObj.isRemote) {
            if (this.getAttackTarget() != null && this.getDistanceToEntity(this.getAttackTarget()) > 2.0f && this.getDistanceToEntity(this.getAttackTarget()) < 6.0f && this.rand.nextInt(10) == 0 && this.onGround) {
                final double d4 = this.getAttackTarget().posX - this.posX;
                final double d5 = this.getAttackTarget().posZ - this.posZ;
                final float f2 = MathHelper.sqrt_double(d4 * d4 + d5 * d5);
                this.motionX = d4 / f2 * 0.5 * 0.800000011920929 + this.motionX * 0.20000000298023224;
                this.motionZ = d5 / f2 * 0.5 * 0.800000011920929 + this.motionZ * 0.20000000298023224;
                this.motionY = 0.4000000059604645;
            }
            if (this.ticksExisted % 100 == 0) {
                this.heal(2.0f);
            }
            if (this.rand.nextInt(240) == 0) {
                final EntitySpider summon2 = new EntitySpider(this.worldObj);
                summon2.copyLocationAndAnglesFrom(this);
                this.worldObj.spawnEntityInWorld(summon2);
                summon2.onSpawnWithEgg(null);
                summon2.motionY += 0.5;
            }
            if (this.rand.nextInt(240) == 0) {
                final EntityCaveSpider summon3 = new EntityCaveSpider(this.worldObj);
                summon3.copyLocationAndAnglesFrom(this);
                this.worldObj.spawnEntityInWorld(summon3);
                summon3.onSpawnWithEgg(null);
                summon3.motionY += 0.5;
            }
        }
        if (this.getMobType() == 3 && !this.worldObj.isRemote && this.isEntityAlive()) {
            if (this.isWet()) {
                this.attackEntityFrom(DamageSource.drown, 1.0f);
            }
            if (this.getAttackTarget() != null) {
                if (this.getAttackTarget().getDistanceSqToEntity(this) < 4.0) {
                    this.teleportRandomly();
                }
                if (this.getAttackTarget().getDistanceSqToEntity(this) > 256.0 && this.teleportDelay++ >= 30 && this.teleportToEntity(this.getAttackTarget())) {
                    this.teleportDelay = 0;
                }
            }
            else {
                this.teleportDelay = 0;
            }
        }
        if (this.attackTimer > 0) {
            --this.attackTimer;
        }
        if (this.motionX * this.motionX + this.motionZ * this.motionZ != 0.0 && this.rand.nextInt(5) == 0) {
            final int i = MathHelper.floor_double(this.posX);
            final int j = MathHelper.floor_double(this.posY - 0.20000000298023224 - this.yOffset);
            final int k = MathHelper.floor_double(this.posZ);
            final Block block = this.worldObj.getBlock(i, j, k);
            if (block.getMaterial() != Material.air) {
                this.worldObj.spawnParticle("blockcrack_" + Block.getIdFromBlock(block) + "_" + this.worldObj.getBlockMetadata(i, j, k), this.posX + (this.rand.nextFloat() - 0.5) * this.width, this.boundingBox.minY + 0.1, this.posZ + (this.rand.nextFloat() - 0.5) * this.width, 4.0 * (this.rand.nextFloat() - 0.5), 0.5, (this.rand.nextFloat() - 0.5) * 4.0);
            }
        }
    }
    
    public boolean attackEntityAsMob(final Entity p_70652_1_) {
        this.attackTimer = 10;
        this.worldObj.setEntityState(this, (byte)4);
        final boolean flag = p_70652_1_.attackEntityFrom(DamageSource.causeMobDamage(this), (float)this.getEntityAttribute(SharedMonsterAttributes.attackDamage).getAttributeValue());
        if (flag) {
            final int i = this.worldObj.difficultySetting.getDifficultyId();
            if (this.getMobType() == 0 && this.isBurning() && this.rand.nextFloat() < i * 0.3f) {
                p_70652_1_.setFire(4 * i);
            }
            p_70652_1_.addVelocity(-MathHelper.sin(this.rotationYaw * 3.1415927f / 180.0f) * 2.0f, 0.6, MathHelper.cos(this.rotationYaw * 3.1415927f / 180.0f) * 2.0f);
            if (p_70652_1_ instanceof EntityLivingBase && this.getMobType() == 1) {
                ((EntityLivingBase)p_70652_1_).addPotionEffect(new PotionEffect(Potion.wither.id, 200));
            }
            if (p_70652_1_ instanceof EntityLivingBase && this.getMobType() == 2) {
                byte b0 = 0;
                if (this.worldObj.difficultySetting == EnumDifficulty.NORMAL) {
                    b0 = 7;
                }
                else if (this.worldObj.difficultySetting == EnumDifficulty.HARD) {
                    b0 = 15;
                }
                if (b0 > 0) {
                    ((EntityLivingBase)p_70652_1_).addPotionEffect(new PotionEffect(Potion.moveSlowdown.id, b0 * 20, 0));
                }
            }
        }
        this.playSound("thetitans:evilGolemPunch", 1.0f, 1.0f);
        return flag;
    }
    
    @SideOnly(Side.CLIENT)
    public void handleHealthUpdate(final byte p_70103_1_) {
        if (p_70103_1_ == 4) {
            this.attackTimer = 10;
            this.playSound("thetitans:evilGolemPunch", 1.0f, 1.0f);
        }
        else {
            super.handleHealthUpdate(p_70103_1_);
        }
    }
    
    protected String getLivingSound() {
        switch (this.getMobType()) {
            case 0: {
                return "thetitans:bigZombieLiving";
            }
            case 1: {
                return "mob.skeleton.say";
            }
            case 3: {
                return "mob.endermen.idle";
            }
            case 4: {
                return "mob.spider.say";
            }
            default: {
                return "none";
            }
        }
    }
    
    protected String getHurtSound() {
        switch (this.getMobType()) {
            case 0: {
                return "thetitans:bigZombieGrunt";
            }
            case 1: {
                return "mob.skeleton.hurt";
            }
            case 3: {
                return "mob.endermen.hit";
            }
            case 4: {
                return "mob.spider.say";
            }
            default: {
                return "mob.irongolem.hit";
            }
        }
    }
    
    protected String getDeathSound() {
        switch (this.getMobType()) {
            case 0: {
                return "thetitans:bigZombieDeath";
            }
            case 1: {
                return "mob.skeleton.death";
            }
            case 3: {
                return "mob.endermen.death";
            }
            case 4: {
                return "mob.spider.death";
            }
            default: {
                return "mob.irongolem.death";
            }
        }
    }
    
    protected void func_145780_a(final int p_145780_1_, final int p_145780_2_, final int p_145780_3_, final Block p_145780_4_) {
        switch (this.getMobType()) {
            case 0: {
                this.playSound("mob.zombie.step", 1.0f, 1.0f);
                this.playSound("mob.irongolem.walk", 2.0f, 1.0f);
                break;
            }
            case 1: {
                this.playSound("mob.skeleton.step", 1.0f, 1.0f);
                this.playSound("mob.irongolem.walk", 2.0f, 1.0f);
                break;
            }
            case 4: {
                this.playSound("mob.spider.step", 1.0f, 1.0f);
                this.playSound("mob.irongolem.walk", 2.0f, 1.0f);
                break;
            }
            default: {
                this.playSound("mob.irongolem.walk", 2.0f, 1.0f);
                break;
            }
        }
    }
    
    public EnumCreatureAttribute getCreatureAttribute() {
        return (this.getMobType() == 0 || this.getMobType() == 1) ? EnumCreatureAttribute.UNDEAD : ((this.getMobType() == 4) ? EnumCreatureAttribute.ARTHROPOD : EnumCreatureAttribute.UNDEFINED);
    }
    
    public void setInWeb() {
        if (this.getMobType() != 4) {
            super.setInWeb();
        }
    }
    
    public boolean isOnLadder() {
        return (this.getMobType() == 4) ? this.isBesideClimbableBlock() : super.isOnLadder();
    }
    
    public IEntityLivingData onSpawnWithEgg(final IEntityLivingData p_110161_1_) {
        IEntityLivingData p_110161_1_2 = super.onSpawnWithEgg(p_110161_1_);
        if (this.worldObj.provider instanceof WorldProviderHell) {
            this.setMobType((this.rand.nextInt(2) == 0) ? 2 : 1);
        }
        else if (this.worldObj.provider instanceof WorldProviderEnd || this.worldObj.provider instanceof WorldProviderNowhere) {
            this.setMobType(3);
        }
        else {
            this.setMobType((this.rand.nextInt(20) == 0 && EventData.getBool(this.worldObj, "PostDragon")) ? 3 : ((this.rand.nextInt(2) == 0) ? 0 : 4));
        }
        if (this.getMobType() == 4) {
            if (this.worldObj.rand.nextInt(10) == 0) {
                final EntitySkeleton entityskeleton = new EntitySkeleton(this.worldObj);
                entityskeleton.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, 0.0f);
                entityskeleton.onSpawnWithEgg(null);
                this.worldObj.spawnEntityInWorld(entityskeleton);
                entityskeleton.mountEntity(this);
            }
            if (p_110161_1_2 == null) {
                p_110161_1_2 = new GroupData();
                if (this.worldObj.rand.nextFloat() < 0.1f * this.worldObj.func_147462_b(this.posX, this.posY, this.posZ)) {
                    ((GroupData)p_110161_1_2).func_111104_a(this.worldObj.rand);
                }
            }
            if (p_110161_1_2 instanceof GroupData) {
                final int i = ((GroupData)p_110161_1_2).field_111105_a;
                if (i > 0 && Potion.potionTypes[i] != null) {
                    this.addPotionEffect(new PotionEffect(i, Integer.MAX_VALUE));
                }
            }
        }
        if (this.getMobType() == 0) {
            this.playSound(this.getLivingSound(), 5.0f, 0.9f);
        }
        return p_110161_1_2;
    }
    
    protected boolean teleportRandomly() {
        final double d0 = this.posX + (this.rand.nextDouble() - 0.5) * 64.0;
        final double d2 = this.posY + (this.rand.nextInt(64) - 32);
        final double d3 = this.posZ + (this.rand.nextDouble() - 0.5) * 64.0;
        return this.teleportTo(d0, d2, d3);
    }
    
    protected boolean teleportToEntity(final Entity p_70816_1_) {
        Vec3 vec3 = Vec3.createVectorHelper(this.posX - p_70816_1_.posX, this.boundingBox.minY + this.height / 2.0f - p_70816_1_.posY + p_70816_1_.getEyeHeight(), this.posZ - p_70816_1_.posZ);
        vec3 = vec3.normalize();
        final double d0 = 16.0;
        final double d2 = this.posX + (this.rand.nextDouble() - 0.5) * 8.0 - vec3.xCoord * d0;
        final double d3 = this.posY + (this.rand.nextInt(16) - 8) - vec3.yCoord * d0;
        final double d4 = this.posZ + (this.rand.nextDouble() - 0.5) * 8.0 - vec3.zCoord * d0;
        return this.teleportTo(d2, d3, d4);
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
        }
        this.worldObj.playSoundEffect(d3, d4, d5, "mob.endermen.portal", 1.0f, 1.0f);
        this.playSound("mob.endermen.portal", 1.0f, 1.0f);
        return true;
    }
    
    public static class GroupData implements IEntityLivingData
    {
        public int field_111105_a;
        
        public void func_111104_a(final Random p_111104_1_) {
            final int i = p_111104_1_.nextInt(5);
            if (i <= 1) {
                this.field_111105_a = Potion.moveSpeed.id;
            }
            else if (i <= 2) {
                this.field_111105_a = Potion.damageBoost.id;
            }
            else if (i <= 3) {
                this.field_111105_a = Potion.regeneration.id;
            }
            else {
                this.field_111105_a = Potion.invisibility.id;
            }
        }
    }
    
    public static class EntityAIAttackOnCollideGolem extends EntityAIBase
    {
        final World worldObj;
        protected final EntityCreature attacker;
        int attackTick;
        final double speedTowardsTarget;
        final boolean longMemory;
        PathEntity entityPathEntity;
        Class<?> classTarget;
        private int field_75445_i;
        private double field_151497_i;
        private double field_151495_j;
        private double field_151496_k;
        private int failedPathFindingPenalty;
        private boolean canPenalize;
        
        public EntityAIAttackOnCollideGolem(final EntityEvilGolem this$0, final EntityCreature p_i1635_1_, final Class p_i1635_2_, final double p_i1635_3_, final boolean p_i1635_5_) {
            this(p_i1635_1_, p_i1635_3_, p_i1635_5_);
            this.classTarget = p_i1635_2_;
            this.canPenalize = (this.classTarget == null || !EntityPlayer.class.isAssignableFrom(this.classTarget));
        }
        
        public EntityAIAttackOnCollideGolem(final EntityCreature p_i1636_1_, final double p_i1636_2_, final boolean p_i1636_4_) {
            this.failedPathFindingPenalty = 0;
            this.canPenalize = false;
            this.attacker = p_i1636_1_;
            this.worldObj = p_i1636_1_.worldObj;
            this.speedTowardsTarget = p_i1636_2_;
            this.longMemory = p_i1636_4_;
            this.setMutexBits(3);
        }

        public boolean shouldExecute() {
            final EntityLivingBase entitylivingbase = this.attacker.getAttackTarget();
            if (entitylivingbase == null) {
                return false;
            }
            if (!entitylivingbase.isEntityAlive()) {
                return false;
            }
            if (this.classTarget != null && !this.classTarget.isAssignableFrom(entitylivingbase.getClass())) {
                return false;
            }
            if (!this.canPenalize) {
                this.entityPathEntity = this.attacker.getNavigator().getPathToEntityLiving(entitylivingbase);
                return this.entityPathEntity != null;
            }
            if (--this.field_75445_i <= 0) {
                this.entityPathEntity = this.attacker.getNavigator().getPathToEntityLiving(entitylivingbase);
                this.field_151497_i = 4 + this.attacker.getRNG().nextInt(7);
                return this.entityPathEntity != null;
            }
            return true;
        }
        
        public boolean continueExecuting() {
            final EntityLivingBase entitylivingbase = this.attacker.getAttackTarget();
            return entitylivingbase != null && entitylivingbase.isEntityAlive() && (this.longMemory ? this.attacker.isWithinHomeDistance(MathHelper.floor_double(entitylivingbase.posX), MathHelper.floor_double(entitylivingbase.posY), MathHelper.floor_double(entitylivingbase.posZ)) : (!this.attacker.getNavigator().noPath()));
        }
        
        public void startExecuting() {
            this.attacker.getNavigator().setPath(this.entityPathEntity, this.speedTowardsTarget);
            this.field_75445_i = 0;
        }
        
        public void resetTask() {
            this.attacker.getNavigator().clearPathEntity();
        }
        
        public void updateTask() {
            final EntityLivingBase entitylivingbase = this.attacker.getAttackTarget();
            this.attacker.getLookHelper().setLookPositionWithEntity(entitylivingbase, 30.0f, 30.0f);
            final double d0 = this.attacker.getDistanceSq(entitylivingbase.posX, entitylivingbase.boundingBox.minY, entitylivingbase.posZ);
            final double d2 = this.func_179512_a(entitylivingbase);
            --this.field_75445_i;
            if ((this.longMemory || this.attacker.getEntitySenses().canSee(entitylivingbase)) && this.field_75445_i <= 0 && ((this.field_151497_i == 0.0 && this.field_151495_j == 0.0 && this.field_151496_k == 0.0) || entitylivingbase.getDistanceSq(this.field_151497_i, this.field_151495_j, this.field_151496_k) >= 1.0 || this.attacker.getRNG().nextFloat() < 0.05f)) {
                this.field_151497_i = entitylivingbase.posX;
                this.field_151495_j = entitylivingbase.boundingBox.minY;
                this.field_151496_k = entitylivingbase.posZ;
                this.field_75445_i = 4 + this.attacker.getRNG().nextInt(7);
                if (this.canPenalize) {
                    this.field_151497_i += this.failedPathFindingPenalty;
                    if (this.attacker.getNavigator().getPath() != null) {
                        final PathPoint finalPathPoint = this.attacker.getNavigator().getPath().getFinalPathPoint();
                        if (finalPathPoint != null && entitylivingbase.getDistanceSq(finalPathPoint.xCoord, finalPathPoint.yCoord, finalPathPoint.zCoord) < 1.0) {
                            this.failedPathFindingPenalty = 0;
                        }
                        else {
                            this.failedPathFindingPenalty += 10;
                        }
                    }
                    else {
                        this.failedPathFindingPenalty += 10;
                    }
                }
                if (d0 > 1024.0) {
                    this.field_75445_i += 10;
                }
                else if (d0 > 256.0) {
                    this.field_75445_i += 5;
                }
                if (!this.attacker.getNavigator().tryMoveToEntityLiving(entitylivingbase, this.speedTowardsTarget)) {
                    this.field_75445_i += 15;
                }
            }
            this.attackTick = Math.max(this.attackTick - 1, 0);
            if (d0 <= d2 && this.attackTick <= 0) {
                this.attackTick = 20;
                if (this.attacker.getHeldItem() != null) {
                    this.attacker.swingItem();
                }
                this.attacker.attackEntityAsMob(entitylivingbase);
            }
        }
        
        protected double func_179512_a(final EntityLivingBase p_179512_1_) {
            return this.attacker.width * this.attacker.width + p_179512_1_.width * p_179512_1_.width + 6.0;
        }
    }
}
