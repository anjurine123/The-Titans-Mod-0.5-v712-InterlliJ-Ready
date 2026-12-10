// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan;

import java.util.ArrayList;
import com.google.common.collect.Lists;
import net.minecraft.util.DamageSource;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.entity.projectile.EntityHarcadiumArrow;
import java.util.Calendar;
import net.minecraft.world.WorldProviderHell;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.theTitans.init.TitanBlocks;
import net.minecraft.entity.misc.EntityItemBomb;
import net.minecraft.entity.misc.EntityXPBomb;
import net.minecraft.item.Item;
import net.minecraft.theTitans.client.ClientProxy;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.Potion;
import net.minecraft.entity.titan.minion.EntityEnderColossusCrystal;
import net.minecraft.entity.EntityList;
import net.minecraft.util.StatCollector;
import net.minecraft.util.Vec3;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.theTitans.common.api.DamageSourceExtra;
import net.minecraft.entity.misc.EntityGammaLightning;
import net.minecraft.stats.StatBase;
import net.minecraft.theTitans.init.TitansAchievments;
import net.minecraft.theTitans.common.events.EventData;
import thehippomaster.AnimationAPI.AnimationAPI;
import net.minecraftforge.common.util.ForgeDirection;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.misc.EntityFallingBlockTitan;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.world.EnumDifficulty;
import thehippomaster.MutantCreatures.MutantSkeleton;
import cpw.mods.fml.common.Loader;
import net.minecraft.entity.titan.minion.EntityWitherMinion;
import net.minecraft.entity.projectile.EntitySkeletonTitanGiantArrow;
import net.minecraft.entity.titan.minion.EntitySkeletonMinion;
import net.minecraft.entity.deity.IDeity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.titan.animation.skeletontitan.AnimationSkeletonTitanAntiTitanAttack;
import net.minecraft.entity.titan.animation.skeletontitan.AnimationSkeletonTitanAttack4;
import net.minecraft.entity.titan.animation.skeletontitan.AnimationSkeletonTitanAttack1;
import net.minecraft.entity.titan.animation.skeletontitan.AnimationSkeletonTitanAttack5;
import net.minecraft.entity.titan.animation.skeletontitan.AnimationSkeletonTitanRangedAttack2;
import net.minecraft.entity.titan.animation.skeletontitan.AnimationSkeletonTitanRangedAttack1;
import net.minecraft.entity.titan.animation.skeletontitan.AnimationSkeletonTitanAttack2;
import net.minecraft.entity.titan.animation.skeletontitan.AnimationSkeletonTitanAttack3;
import net.minecraft.entity.titan.animation.skeletontitan.AnimationSkeletonTitanStun;
import net.minecraft.entity.titan.animation.skeletontitan.AnimationSkeletonTitanLightningSword;
import net.minecraft.entity.titan.animation.skeletontitan.AnimationSkeletonTitanLightningHand;
import net.minecraft.entity.titan.animation.skeletontitan.AnimationSkeletonTitanDeath;
import net.minecraft.entity.titan.animation.skeletontitan.AnimationSkeletonTitanCreation;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.titan.ai.EntityAINearestTargetTitan;
import net.minecraft.entity.titan.ai.EntityAITitanLookIdle;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.titan.ai.EntityAITitanWatchClosest;
import net.minecraft.entity.titan.ai.EntityAITitanWander;
import net.minecraft.world.World;
import thehippomaster.AnimationAPI.IAnimatedEntity;
import net.minecraft.entity.IRangedAttackMob;

public class EntitySkeletonTitan extends EntityTitan implements IRangedAttackMob, IAnimatedEntity, ITitanHitbox
{
    public boolean shouldBeWitherSkeleton;
    public int attackTimer;
    public boolean isStunned;
    public final EntityTitanPart head;
    public final EntityTitanPart pelvis;
    public final EntityTitanPart spine;
    public final EntityTitanPart ribCage;
    public final EntityTitanPart rightArm;
    public final EntityTitanPart leftArm;
    public final EntityTitanPart rightLeg;
    public final EntityTitanPart leftLeg;
    
    public EntitySkeletonTitan(final World worldIn) {
        super(worldIn);
        this.head = new EntityTitanPart(worldIn, this, "head", 8.0f, 8.0f);
        this.pelvis = new EntityTitanPart(worldIn, this, "pelvis", 8.0f, 6.0f);
        this.spine = new EntityTitanPart(worldIn, this, "spine", 2.0f, 12.0f);
        this.ribCage = new EntityTitanPart(worldIn, this, "ribcage", 8.0f, 8.0f);
        this.rightArm = new EntityTitanPart(worldIn, this, "rightarm", 2.0f, 2.0f);
        this.leftArm = new EntityTitanPart(worldIn, this, "leftarm", 2.0f, 2.0f);
        this.rightLeg = new EntityTitanPart(worldIn, this, "rightleg", 2.0f, 12.0f, true);
        this.leftLeg = new EntityTitanPart(worldIn, this, "leftleg", 2.0f, 12.0f, true);
        this.partArray.add(this.head);
        this.partArray.add(this.pelvis);
        this.partArray.add(this.spine);
        this.partArray.add(this.ribCage);
        this.partArray.add(this.rightArm);
        this.partArray.add(this.leftArm);
        this.partArray.add(this.rightLeg);
        this.partArray.add(this.leftLeg);
        if (this.getSkeletonType() == 1) {
            this.setSize(14.0f, 56.0f);
            this.experienceValue = 50000;
        }
        this.setSize(8.0f, 32.0f);
        this.experienceValue = 20000;
        if (worldIn != null && !worldIn.isRemote) {
            this.setCombatTask();
        }
        this.tasks.addTask(6, new EntityAITitanWander(this, 300));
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
            this.setSize(0.5f * this.getTitanSizeMultiplier(), 2.0f * this.getTitanSizeMultiplier());
            final float f = this.renderYawOffset * 3.1415927f / 180.0f;
            final float f2 = MathHelper.sin(f);
            final float f3 = MathHelper.cos(f);
            final EntityTitanPart head = this.head;
            final EntityTitanPart head2 = this.head;
            final float n = 0.5f * this.getTitanSizeMultiplier();
            head2.height = n;
            head.width = n;
            this.pelvis.width = 0.5f * this.getTitanSizeMultiplier();
            this.spine.height = 0.375f * this.getTitanSizeMultiplier();
            this.ribCage.height = 0.3125f * this.getTitanSizeMultiplier();
            this.ribCage.width = 0.4375f * this.getTitanSizeMultiplier();
            final EntityTitanPart pelvis = this.pelvis;
            final EntityTitanPart spine = this.spine;
            final EntityTitanPart rightLeg = this.rightLeg;
            final EntityTitanPart leftLeg = this.leftLeg;
            final EntityTitanPart leftArm = this.leftArm;
            final EntityTitanPart rightArm = this.rightArm;
            final float n2 = 0.125f * this.getTitanSizeMultiplier();
            rightArm.width = n2;
            leftArm.width = n2;
            leftLeg.width = n2;
            rightLeg.width = n2;
            spine.width = n2;
            pelvis.height = n2;
            final EntityTitanPart rightLeg2 = this.rightLeg;
            final EntityTitanPart leftLeg2 = this.leftLeg;
            final EntityTitanPart leftArm2 = this.leftArm;
            final EntityTitanPart rightArm2 = this.rightArm;
            final float n3 = 0.75f * this.getTitanSizeMultiplier();
            rightArm2.height = n3;
            leftArm2.height = n3;
            leftLeg2.height = n3;
            rightLeg2.height = n3;
            this.head.setLocationAndAngles(this.posX, this.posY + 0.75 * this.height, this.posZ, 0.0f, 0.0f);
            this.pelvis.setLocationAndAngles(this.posX, this.posY + 0.375 * this.height, this.posZ, 0.0f, 0.0f);
            this.spine.setLocationAndAngles(this.posX + f2 * (0.25 * this.width), this.posY + 0.425 * this.height, this.posZ - f3 * (0.25 * this.width), 0.0f, 0.0f);
            this.ribCage.setLocationAndAngles(this.posX, this.posY + 0.59375 * this.height, this.posZ, 0.0f, 0.0f);
            this.rightArm.setLocationAndAngles(this.posX + f3 * (0.725 * this.width), this.posY + 0.359375 * this.height, this.posZ + f2 * (0.725 * this.width), 0.0f, 0.0f);
            this.leftArm.setLocationAndAngles(this.posX - f3 * (0.725 * this.width), this.posY + 0.359375 * this.height, this.posZ - f2 * (0.725 * this.width), 0.0f, 0.0f);
            this.rightLeg.setLocationAndAngles(this.posX + f3 * (0.25 * this.width), this.posY, this.posZ + f2 * (0.25 * this.width), 0.0f, 0.0f);
            this.leftLeg.setLocationAndAngles(this.posX - f3 * (0.25 * this.width), this.posY, this.posZ - f2 * (0.25 * this.width), 0.0f, 0.0f);
        }
        super.onHitboxUpdate();
    }
    
    @Override
    protected void applyEntityAI() {
        this.tasks.addTask(1, new AnimationSkeletonTitanCreation(this));
        this.tasks.addTask(1, new AnimationSkeletonTitanDeath(this));
        this.tasks.addTask(1, new AnimationSkeletonTitanLightningHand(this));
        this.tasks.addTask(1, new AnimationSkeletonTitanLightningSword(this));
        this.tasks.addTask(1, new AnimationSkeletonTitanStun(this));
        this.tasks.addTask(1, new AnimationSkeletonTitanAttack3(this));
        this.tasks.addTask(1, new AnimationSkeletonTitanAttack2(this));
        this.tasks.addTask(1, new AnimationSkeletonTitanRangedAttack1(this));
        this.tasks.addTask(1, new AnimationSkeletonTitanRangedAttack2(this));
        this.tasks.addTask(1, new AnimationSkeletonTitanAttack5(this));
        this.tasks.addTask(1, new AnimationSkeletonTitanAttack1(this));
        this.tasks.addTask(1, new AnimationSkeletonTitanAttack4(this));
        this.tasks.addTask(1, new AnimationSkeletonTitanAntiTitanAttack(this));
        this.targetTasks.addTask(1, new EntityAIHurtByTarget(this, true));
        if (TheTitans.TitansFFAMode) {
            this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IDeity.SkeletonTitanSorter));
        }
        else {
            this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IDeity.SearchForAThingToKill));
        }
    }
    
    @Override
    public double getHealthValue() {
        switch (this.getSkeletonType()) {
            case 1: {
                switch (this.getTitanVariant()) {
                    case 1: {
                        return super.getHealthValue() * 30.0;
                    }
                    case 2: {
                        return super.getHealthValue() * 40.0;
                    }
                    default: {
                        return super.getHealthValue() * 20.0;
                    }
                }
            }
            default: {
                switch (this.getTitanVariant()) {
                    case 1: {
                        return super.getHealthValue() * 18.0;
                    }
                    case 2: {
                        return super.getHealthValue() * 25.0;
                    }
                    case 3: {
                        return super.getHealthValue() * 22.0;
                    }
                    case 4: {
                        return super.getHealthValue() * 40.0;
                    }
                    default: {
                        return super.getHealthValue() * 20.0;
                    }
                }
            }
        }
    }
    
    @Override
    public double getAttackValue(final double baseDamage) {
        switch (this.getSkeletonType()) {
            case 1: {
                switch (this.getTitanVariant()) {
                    case 1: {
                        return super.getAttackValue(baseDamage) + this.numSpecialMinions * 180000.0f;
                    }
                    case 2: {
                        return super.getAttackValue(baseDamage) + this.numSpecialMinions * 240000.0f;
                    }
                    default: {
                        return super.getAttackValue(baseDamage) + this.numSpecialMinions * 120000.0f;
                    }
                }
            }
            default: {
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
    }
    
    @Override
    public int getNameColor() {
        switch (this.getSkeletonType()) {
            case 1: {
                switch (this.getTitanVariant()) {
                    case 1: {
                        return 12632256;
                    }
                    case 2: {
                        return 12632256;
                    }
                    default: {
                        return 6908265;
                    }
                }
            }
            default: {
                switch (this.getTitanVariant()) {
                    case 1: {
                        return 12632256;
                    }
                    case 2: {
                        return 12632256;
                    }
                    case 3: {
                        return 12632256;
                    }
                    case 4: {
                        return 12632256;
                    }
                    default: {
                        return 12632256;
                    }
                }
            }
        }
    }
    
    @Override
    public boolean isArmored() {
        return this.getTitanHealthD() <= this.getTitanMaxHealthD() / 8.0;
    }
    
    public boolean canAttackClass(final Class p_70686_1_) {
        return (p_70686_1_ != this.head.getClass() && p_70686_1_ != this.pelvis.getClass() && p_70686_1_ != this.rightArm.getClass() && p_70686_1_ != this.leftArm.getClass() && p_70686_1_ != this.rightLeg.getClass() && p_70686_1_ != this.leftLeg.getClass() && p_70686_1_ != EntitySkeletonMinion.class && p_70686_1_ != EntitySkeletonTitan.class && p_70686_1_ != EntitySkeletonTitanGiantArrow.class && p_70686_1_ != EntityWitherMinion.class) || (Loader.isModLoaded("MutantCreatures") && p_70686_1_ == MutantSkeleton.class);
    }
    
    @Override
    public boolean getCanSpawnHere() {
        return this.rand.nextInt(100) == 0 && this.worldObj.difficultySetting != EnumDifficulty.PEACEFUL && this.isValidLightLevel();
    }
    
    @Override
    public int getMinionSpawnRate() {
        if (this.getSkeletonType() == 1) {
            return TheTitans.WitherSkeletonTitanMinionSpawnrate;
        }
        return TheTitans.SkeletonTitanMinionSpawnrate;
    }
    
    @Override
    public float getRenderSizeModifier() {
        return super.getRenderSizeModifier();
    }
    
    @Override
    public int getParticleCount() {
        if (this.getSkeletonType() == 1) {
            return 48;
        }
        return super.getParticleCount();
    }
    
    @Override
    public String getParticles() {
        if (this.getSkeletonType() == 1) {
            this.shouldParticlesBeUpward = true;
            return "largesmoke";
        }
        return super.getParticles();
    }
    
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(1.0);
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.2);
        this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(140.0);
    }
    
    @Override
    public boolean canBeHurtByPlayer() {
        return this.isStunned && !this.isEntityInvulnerable();
    }
    
    @Override
    public void destroyBlocksInAABB(final AxisAlignedBB p_70972_1_) {
        final boolean flag = this.getSkeletonType() == 1 && this.getTitanVariant() == 1;
        final int i = MathHelper.floor_double(p_70972_1_.minX);
        final int j = MathHelper.floor_double(p_70972_1_.minY);
        final int k = MathHelper.floor_double(p_70972_1_.minZ);
        final int l = MathHelper.floor_double(p_70972_1_.maxX);
        final int i2 = MathHelper.floor_double(p_70972_1_.maxY);
        final int j2 = MathHelper.floor_double(p_70972_1_.maxZ);
        for (int k2 = i; k2 <= l; ++k2) {
            for (int l2 = j; l2 <= i2; ++l2) {
                for (int i3 = k; i3 <= j2; ++i3) {
                    final Block block = this.worldObj.getBlock(k2, l2, i3);
                    if (this.getSkeletonType() == 0 && this.getTitanVariant() == 1 && (block == Blocks.grass || block == Blocks.dirt || block == Blocks.gravel)) {
                        this.worldObj.setBlock(k2, l2, i3, Blocks.sand);
                    }
                    if (flag && block == Blocks.fire) {
                        this.worldObj.setBlock(k2, l2, i3, Blocks.fire);
                    }
                    else if (this.ticksExisted > 5 && this.worldObj.checkChunksExist(k2, l2, i3, k2, l2, i3) && !block.isAir(this.worldObj, k2, l2, i3) && !this.worldObj.isRemote && block.getBlockHardness(this.worldObj, k2, l2, i3) != -1.0f) {
                        if (!this.worldObj.getGameRules().getGameRuleBooleanValue("doTileDrops") || block.getMaterial().isLiquid() || block == Blocks.fire || block == Blocks.web) {
                            this.worldObj.setBlockToAir(k2, l2, i3);
                        }
                        else if (this.rand.nextInt(5) == 0) {
                            final EntityFallingBlockTitan entityfallingblock = new EntityFallingBlockTitan(this.worldObj, k2 + 0.5, l2 + 0.5, i3 + 0.5, (this.getSkeletonType() == 0 && this.getTitanVariant() == 1 && (block == Blocks.grass || block == Blocks.dirt || block == Blocks.gravel)) ? Blocks.sand : block, this.worldObj.getBlockMetadata(k2, l2, i3));
                            entityfallingblock.setPosition(k2 + 0.5, l2 + 0.5, i3 + 0.5);
                            final double d0 = (this.boundingBox.minX + this.boundingBox.maxX) / 2.0;
                            final double d2 = (this.boundingBox.minZ + this.boundingBox.maxZ) / 2.0;
                            final double d3 = entityfallingblock.posX - d0;
                            final double d4 = entityfallingblock.posZ - d2;
                            final double d5 = d3 * d3 + d4 * d4;
                            entityfallingblock.setFire(10);
                            entityfallingblock.addVelocity(d3 / d5 * 10.0, 2.0 + this.rand.nextGaussian(), d4 / d5 * 10.0);
                            this.worldObj.spawnEntityInWorld(entityfallingblock);
                            this.worldObj.setBlockToAir(k2, l2, i3);
                        }
                        else if (this.worldObj.getClosestPlayerToEntity(this, 16.0) != null) {
                            this.worldObj.func_147480_a(k2, l2, i3, true);
                        }
                        else {
                            this.worldObj.setBlockToAir(k2, l2, i3);
                            block.dropBlockAsItem(this.worldObj, k2, l2, i3, this.worldObj.getBlockMetadata(k2, l2, i3), 0);
                        }
                    }
                }
            }
        }
    }
    
    @Override
    public void destroyBlocksInAABBTopless(final AxisAlignedBB p_70972_1_) {
        final boolean flag = this.getSkeletonType() == 1 && this.getTitanVariant() == 1;
        final int i = MathHelper.floor_double(p_70972_1_.minX);
        final int j = MathHelper.floor_double(p_70972_1_.minY);
        final int k = MathHelper.floor_double(p_70972_1_.minZ);
        final int l = MathHelper.floor_double(p_70972_1_.maxX);
        final int i2 = MathHelper.floor_double(p_70972_1_.maxY);
        final int j2 = MathHelper.floor_double(p_70972_1_.maxZ);
        for (int k2 = i; k2 <= l; ++k2) {
            for (int l2 = j; l2 <= i2; ++l2) {
                for (int i3 = k; i3 <= j2; ++i3) {
                    final Block block = this.worldObj.getBlock(k2, l2, i3);
                    final Block block2 = this.worldObj.getBlock(k2, l2 + 1, i3);
                    if (flag && block == Blocks.fire) {
                        this.worldObj.setBlock(k2, l2, i3, Blocks.fire);
                    }
                    else if (this.ticksExisted > 5 && this.worldObj.checkChunksExist(k2, l2, i3, k2, l2, i3) && block.isOpaqueCube() && !block2.isOpaqueCube() && !this.worldObj.isRemote && block.getBlockHardness(this.worldObj, k2, l2, i3) != -1.0f) {
                        if (!this.worldObj.getGameRules().getGameRuleBooleanValue("doTileDrops") || block.getMaterial().isLiquid() || block == Blocks.fire || block == Blocks.web) {
                            this.worldObj.setBlockToAir(k2, l2, i3);
                        }
                        else if (this.rand.nextInt(3) == 0) {
                            final EntityFallingBlockTitan entityfallingblock = new EntityFallingBlockTitan(this.worldObj, k2 + 0.5, l2 + 0.5, i3 + 0.5, (this.getSkeletonType() == 0 && this.getTitanVariant() == 1 && (block == Blocks.grass || block == Blocks.dirt || block == Blocks.gravel)) ? Blocks.sand : block, this.worldObj.getBlockMetadata(k2, l2, i3));
                            entityfallingblock.setPosition(k2 + 0.5, l2 + 0.5, i3 + 0.5);
                            final double d0 = (this.boundingBox.minX + this.boundingBox.maxX) / 2.0;
                            final double d2 = (this.boundingBox.minZ + this.boundingBox.maxZ) / 2.0;
                            final double d3 = entityfallingblock.posX - d0;
                            final double d4 = entityfallingblock.posZ - d2;
                            final double d5 = d3 * d3 + d4 * d4;
                            entityfallingblock.setFire(10);
                            entityfallingblock.addVelocity(d3 / d5 * 10.0, 2.0 + this.rand.nextGaussian(), d4 / d5 * 10.0);
                            this.worldObj.spawnEntityInWorld(entityfallingblock);
                            this.worldObj.setBlockToAir(k2, l2, i3);
                        }
                        else if (this.worldObj.getClosestPlayerToEntity(this, 16.0) != null) {
                            this.worldObj.func_147480_a(k2, l2, i3, true);
                        }
                        else {
                            this.worldObj.setBlockToAir(k2, l2, i3);
                            block.dropBlockAsItem(this.worldObj, k2, l2, i3, this.worldObj.getBlockMetadata(k2, l2, i3), 0);
                        }
                    }
                }
            }
        }
    }
    
    public boolean isEntityUndead() {
        return true;
    }
    
    @Override
    public EnumTitanStatus getTitanStatus() {
        return (this.getSkeletonType() == 1) ? EnumTitanStatus.GREATER : EnumTitanStatus.AVERAGE;
    }
    
    @Override
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(13, (byte) 0);
    }
    
    @Override
    public int getFootStepModifer() {
        return super.getFootStepModifer();
    }
    
    protected String getLivingSound() {
        return (this.isStunned || this.getWaiting() || this.getAnimID() == 13) ? null : ((this.getSkeletonType() == 1) ? "thetitans:titanWitherSkeletonLiving" : "thetitans:titanSkeletonLiving");
    }
    
    @Override
    protected String getHurtSound() {
        return (this.getSkeletonType() == 1) ? "thetitans:titanWitherSkeletonGrunt" : "thetitans:titanSkeletonGrunt";
    }
    
    @Override
    protected String getDeathSound() {
        return (this.getSkeletonType() == 1) ? "thetitans:titanWitherSkeletonDeath" : "thetitans:titanSkeletonDeath";
    }
    
    protected void func_145780_a(final int p_145780_1_, final int p_145780_2_, final int p_145780_3_, final Block p_145780_4_) {
        this.playSound("thetitans:titanStep", 20.0f, 1.0f);
        this.playSound("mob.skeleton.step", 20.0f, 0.5f);
        this.shakeNearbyPlayerCameras((this.getSkeletonType() == 1) ? 6.0 : 4.0);
        if (!this.getWaiting() && this.getAnimID() != 13) {
            final float f3 = this.rotationYaw * 3.1415927f / 180.0f;
            final float f4 = MathHelper.sin(f3);
            final float f5 = MathHelper.cos(f3);
            if (this.footID == 0) {
                if (this.getSkeletonType() == 1 && this.getTitanVariant() == 1) {
                    for (int l = 0; l < this.getTitanSizeMultiplier(); ++l) {
                        final int i1 = MathHelper.floor_double(this.rightLeg.posX + (this.rand.nextFloat() - 0.5) * this.rightLeg.width);
                        final int j1 = MathHelper.floor_double(this.rightLeg.posY);
                        final int k1 = MathHelper.floor_double(this.rightLeg.posZ + (this.rand.nextFloat() - 0.5) * this.rightLeg.width);
                        if (this.worldObj.getBlock(i1, j1, k1).getMaterial() == Material.air && Blocks.fire.canPlaceBlockAt(this.worldObj, i1, j1, k1)) {
                            this.worldObj.setBlock(i1, j1, k1, Blocks.fire);
                        }
                    }
                }
                else {
                    this.destroyBlocksInAABB(this.rightLeg.boundingBox.offset(0.0, -1.0, 0.0));
                }
                this.collideWithEntities(this.rightLeg, this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.rightLeg.boundingBox.expand(1.0, 1.0, 1.0).offset(f4 * 4.0f, 0.0, f5 * 4.0f)));
                ++this.footID;
            }
            else {
                if (this.getSkeletonType() == 1 && this.getTitanVariant() == 1) {
                    for (int l = 0; l < this.getTitanSizeMultiplier(); ++l) {
                        final int i1 = MathHelper.floor_double(this.leftLeg.posX + (this.rand.nextFloat() - 0.5) * this.leftLeg.width);
                        final int j1 = MathHelper.floor_double(this.leftLeg.posY);
                        final int k1 = MathHelper.floor_double(this.leftLeg.posZ + (this.rand.nextFloat() - 0.5) * this.leftLeg.width);
                        if (this.worldObj.getBlock(i1, j1, k1).getMaterial() == Material.air && Blocks.fire.canPlaceBlockAt(this.worldObj, i1, j1, k1)) {
                            this.worldObj.setBlock(i1, j1, k1, Blocks.fire);
                        }
                    }
                }
                else {
                    this.destroyBlocksInAABB(this.leftLeg.boundingBox.offset(0.0, -1.0, 0.0));
                }
                this.collideWithEntities(this.leftLeg, this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.leftLeg.boundingBox.expand(1.0, 1.0, 1.0).offset(f4 * 4.0f, 0.0, f5 * 4.0f)));
                this.footID = 0;
            }
        }
    }
    
    @Override
    public boolean attackEntityAsMob(final Entity p_70652_1_) {
        return false;
    }
    
    @Override
    public double getSpeed() {
        return (this.getSkeletonType() == 1) ? 0.049999999999999996 : 0.041666666666666664;
    }
    
    public void becomeWitherSkeleton(final boolean skelly) {
        if (skelly) {
            this.setSkeletonType(1);
            this.setCurrentItemOrArmor(0, new ItemStack(Items.stone_sword));
        }
    }
    
    @Override
    public boolean canAttack() {
        return false;
    }
    
    @Override
    public boolean shouldMove() {
        return !this.isStunned && super.shouldMove();
    }
    
    @Override
    public void collideWithEntities(final EntityTitanPart part, final List p_70970_1_) {
        super.collideWithEntities(part, p_70970_1_);
        if (this.rand.nextInt(5) == 0 && this.getSkeletonType() == 1 && part.isWet()) {
            part.playSound("random.fizz", 1.0f, 1.0f);
        }
    }
    
    @Override
    public float getTitanSizeMultiplier() {
        return (this.getSkeletonType() == 1) ? (super.getTitanSizeMultiplier() * 1.2f) : super.getTitanSizeMultiplier();
    }
    
    @Override
    public void onLivingUpdate() {
        final float dis = this.getTitanSizeMultiplier();
        if (this.motionY > ((this.getSkeletonType() == 1) ? 1.5 : 3.0)) {
            this.motionY *= 0.8;
        }
        final float xfac = MathHelper.sin(this.renderYawOffset * 3.1415927f / 180.0f);
        final float zfac = MathHelper.cos(this.renderYawOffset * 3.1415927f / 180.0f);
        if (!this.isRiding() && !this.getWaiting() && !this.isStunned && this.getAnimID() == 0) {
            this.titanFly(0.625f * this.getTitanSizeMultiplier(), 0.125f * this.getTitanSizeMultiplier(), 0.25 * this.getTitanSizeMultiplier());
        }
        this.meleeTitan = (this.getSkeletonType() == 1);
        if (this.getSkeletonType() == 1 && this.getTitanVariant() == 1 && !this.worldObj.isRemote) {
            int i = MathHelper.floor_double(this.posX);
            int j = MathHelper.floor_double(this.posY);
            int k = MathHelper.floor_double(this.posZ);
            for (int l = 0; l < dis * dis; ++l) {
                i = MathHelper.floor_double(this.posX + (this.rand.nextFloat() - 0.5) * this.width * 10.0);
                j = MathHelper.floor_double(this.posY + (this.rand.nextFloat() - 0.5) * this.height * 2.0);
                k = MathHelper.floor_double(this.posZ + (this.rand.nextFloat() - 0.5) * this.width * 10.0);
                if (this.worldObj.getBlock(i, j, k) == Blocks.air && this.worldObj.getBlock(i, j - 1, k).isFlammable(this.worldObj, i, j - 1, k, ForgeDirection.UP)) {
                    this.worldObj.setBlock(i, j, k, Blocks.fire);
                }
                if (this.worldObj.getBlock(i, j, k) == Blocks.air && this.worldObj.getBlock(i, j + 1, k).isFlammable(this.worldObj, i, j + 1, k, ForgeDirection.DOWN)) {
                    this.worldObj.setBlock(i, j, k, Blocks.fire);
                }
            }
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
        else {
            if (this.getAnimID() != 13) {
                if (this.getSkeletonType() == 1) {
                    switch (this.getTitanVariant()) {
                        case 1: {
                            this.enactEffectAura(3, this.boundingBox.expand(super.getTitanSizeMultiplier(), super.getTitanSizeMultiplier(), super.getTitanSizeMultiplier()));
                            break;
                        }
                        case 2: {
                            this.enactEffectAura(4, this.boundingBox.expand(super.getTitanSizeMultiplier(), super.getTitanSizeMultiplier(), super.getTitanSizeMultiplier()));
                            break;
                        }
                        default: {
                            this.enactEffectAura(1, this.boundingBox.expand(super.getTitanSizeMultiplier(), super.getTitanSizeMultiplier(), super.getTitanSizeMultiplier()));
                            break;
                        }
                    }
                }
                else {
                    switch (this.getTitanVariant()) {
                        case 3: {
                            this.enactEffectAura(3, this.boundingBox.expand(super.getTitanSizeMultiplier(), super.getTitanSizeMultiplier(), super.getTitanSizeMultiplier()));
                            break;
                        }
                        case 4: {
                            this.enactEffectAura(4, this.boundingBox.expand(super.getTitanSizeMultiplier(), super.getTitanSizeMultiplier(), super.getTitanSizeMultiplier()));
                            break;
                        }
                    }
                }
            }
            if (this.getAnimID() == 13 && (this.getAnimTick() == 130 || this.getAnimTick() == 390 || this.getAnimTick() == 430 || this.getAnimTick() == 450)) {
                this.func_145780_a(0, 0, 0, Blocks.stone);
                this.playSound("thetitans:titanPress", this.getSoundVolume(), 1.0f);
            }
        }
        if (this.isStunned) {
            this.setAttackTarget(null);
            AnimationAPI.sendAnimPacket(this, 8);
            this.setAnimID(8);
        }
        if (this.getAnimID() == 8) {
            if (this.getAnimTick() == 70) {
                this.playSound("thetitans:groundSmash", 8.0f, 0.9f);
                this.playSound("thetitans:titanFall", 10.0f, 1.0f);
            }
            if (this.getAnimTick() == 74) {
                this.playSound("thetitans:distantLargeFall", 10000.0f, 1.0f);
                this.playSound(this.getHurtSound(), this.getSoundVolume(), this.getSoundPitch());
            }
            if (this.getAnimTick() == 480) {
                this.playSound("thetitans:titanFall", 10.0f, 1.0f);
                this.playSound("thetitans:titanStep", 10.0f, 1.0f);
                this.playSound("mob.skeleton.step", 10.0f, 0.5f);
                this.playSound("thetitans:titanStep", 10.0f, 1.0f);
                this.playSound("mob.skeleton.step", 10.0f, 0.5f);
                this.collideWithEntities(this.leftLeg, this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.leftLeg.boundingBox.expand(16.0, 1.0, 16.0)));
                this.collideWithEntities(this.rightLeg, this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.rightLeg.boundingBox.expand(16.0, 1.0, 16.0)));
                this.collideWithEntities(this.leftLeg, this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.leftLeg.boundingBox.expand(16.0, 1.0, 16.0)));
                this.collideWithEntities(this.rightLeg, this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.rightLeg.boundingBox.expand(16.0, 1.0, 16.0)));
            }
            if (this.getAnimTick() == 450) {
                this.isStunned = false;
            }
            else {
                this.setAttackTarget(null);
            }
        }
        if (this.getAnimID() == 10) {
            if (this.getAnimTick() == 30 || this.getAnimTick() == 70) {
                this.playSound("thetitans:titanStep", 10.0f, 1.0f);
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
        if (this.getAnimID() == 9 && this.getAnimTick() <= 85 && this.getAnimTick() >= 54) {
            final float rotationYawHead = this.rotationYawHead;
            this.rotationYaw = rotationYawHead;
            this.renderYawOffset = rotationYawHead;
            final double d8 = this.getAnimTick() - 30;
            final Vec3 vec3 = this.getLook(1.0f);
            final double dx = vec3.xCoord * d8;
            final double dz = vec3.zCoord * d8;
            this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, this.posX + dx, this.posY + dis + 6.0, this.posZ + dz, (this.getSkeletonType() == 1) ? 0.0f : 0.5f, (this.getSkeletonType() == 1) ? 0.0f : 0.5f, (this.getSkeletonType() == 1) ? 0.0f : 0.5f));
        }
        if (((this.getAnimID() == 9 && this.getAnimTick() == 90) || (this.getAnimID() == 5 && this.getAnimTick() == 230 + this.rand.nextInt(100))) && this.getAttackTarget() != null) {
            final double d8 = 1.8 * this.getTitanSizeMultiplier();
            final Vec3 vec3 = this.getLook(1.0f);
            final double dx = vec3.xCoord * d8;
            final double dz = vec3.zCoord * d8;
            final float da = (float)this.getAttackValue(10.0);
            final int m = this.getKnockbackAmount();
            this.attackChoosenEntity(this.getAttackTarget(), da * 3.0f, m);
            final EntityLivingBase attackTarget = this.getAttackTarget();
            attackTarget.motionY += 2.0f + this.rand.nextFloat();
            this.worldObj.newExplosion(this, this.getAttackTarget().posX, this.getAttackTarget().posY, this.getAttackTarget().posZ, 6.0f, false, false);
            this.worldObj.newExplosion(this, this.posX + dx, this.posY + dis + 4.0, this.posZ + dz, 3.0f, false, false);
            this.getAttackTarget().attackEntityFrom(DamageSourceExtra.lightningBolt, da);
            this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, this.posX + dx, this.posY + dis + 4.0, this.posZ + dz, (this.getSkeletonType() == 1) ? 0.0f : 0.5f, (this.getSkeletonType() == 1) ? 0.0f : 0.5f, (this.getSkeletonType() == 1) ? 0.0f : 0.5f));
            this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, this.posX + dx, this.posY + dis + 4.0, this.posZ + dz, (this.getSkeletonType() == 1) ? 0.0f : 0.5f, (this.getSkeletonType() == 1) ? 0.0f : 0.5f, (this.getSkeletonType() == 1) ? 0.0f : 0.5f));
            this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, this.posX + dx, this.posY + dis + 4.0, this.posZ + dz, (this.getSkeletonType() == 1) ? 0.0f : 0.5f, (this.getSkeletonType() == 1) ? 0.0f : 0.5f, (this.getSkeletonType() == 1) ? 0.0f : 0.5f));
            this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, this.posX + dx, this.posY + dis + 4.0, this.posZ + dz, (this.getSkeletonType() == 1) ? 0.0f : 0.5f, (this.getSkeletonType() == 1) ? 0.0f : 0.5f, (this.getSkeletonType() == 1) ? 0.0f : 0.5f));
            this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, this.getAttackTarget().posX, this.getAttackTarget().posY, this.getAttackTarget().posZ, (this.getSkeletonType() == 1) ? 0.0f : 0.5f, (this.getSkeletonType() == 1) ? 0.0f : 0.5f, (this.getSkeletonType() == 1) ? 0.0f : 0.5f));
            for (int i2 = 0; i2 < 3; ++i2) {
                final List<?> list1 = this.worldObj.getEntitiesWithinAABBExcludingEntity(this.getAttackTarget(), this.getAttackTarget().boundingBox.expand(16.0, 16.0, 16.0));
                if (list1 != null && !list1.isEmpty()) {
                    for (Object o : list1) {
                        final Entity entity1 = (Entity) o;
                        if (entity1 instanceof EntityLivingBase && this.canAttackClass(entity1.getClass())) {
                            this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, entity1.posX, entity1.posY, entity1.posZ, (this.getSkeletonType() == 1) ? 0.0f : 0.5f, (this.getSkeletonType() == 1) ? 0.0f : 0.5f, (this.getSkeletonType() == 1) ? 0.0f : 0.5f));
                            this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, entity1.posX, entity1.posY, entity1.posZ, (this.getSkeletonType() == 1) ? 0.0f : 0.5f, (this.getSkeletonType() == 1) ? 0.0f : 0.5f, (this.getSkeletonType() == 1) ? 0.0f : 0.5f));
                            this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, entity1.posX, entity1.posY, entity1.posZ, (this.getSkeletonType() == 1) ? 0.0f : 0.5f, (this.getSkeletonType() == 1) ? 0.0f : 0.5f, (this.getSkeletonType() == 1) ? 0.0f : 0.5f));
                            this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, entity1.posX, entity1.posY, entity1.posZ, (this.getSkeletonType() == 1) ? 0.0f : 0.5f, (this.getSkeletonType() == 1) ? 0.0f : 0.5f, (this.getSkeletonType() == 1) ? 0.0f : 0.5f));
                            this.attackChoosenEntity(entity1, da, m);
                            entity1.motionY += 2.0 + this.rand.nextDouble();
                        }
                    }
                }
            }
        }
        if (this.getAnimID() == 12 && this.getAnimTick() == 40) {
            this.playSound("random.explode", 20.0f, 2.0f);
            this.playSound("mob.wither.shoot", 20.0f, 1.0f);
            final float da2 = (float)this.getAttackValue(1.0);
            final int i4 = this.getKnockbackAmount();
            this.worldObj.newExplosion(this, this.posX - xfac * (dis * 0.9), this.posY + dis * 1.25, this.posZ + zfac * (dis * 0.9), 3.0f, false, false);
            this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, this.posX - xfac * (dis * 0.9), this.posY + dis * 1.25, this.posZ + zfac * (dis * 0.9), (this.getSkeletonType() == 1) ? 0.0f : 0.5f, (this.getSkeletonType() == 1) ? 0.0f : 0.5f, (this.getSkeletonType() == 1) ? 0.0f : 0.5f));
            if (this.getAttackTarget() != null) {
                this.attackChoosenEntity(this.getAttackTarget(), da2, i4);
                this.getAttackTarget().attackEntityFrom(DamageSourceExtra.lightningBolt, da2);
                final EntityLivingBase attackTarget2 = this.getAttackTarget();
                attackTarget2.motionY += 1.0 + this.rand.nextDouble();
                if (this.getAttackTarget().width <= 8.0f) {
                    this.worldObj.newExplosion(this, this.getAttackTarget().posX, this.getAttackTarget().posY, this.getAttackTarget().posZ, 3.0f, false, false);
                }
                this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, this.getAttackTarget().posX, this.getAttackTarget().posY, this.getAttackTarget().posZ, (this.getSkeletonType() == 1) ? 0.0f : 0.5f, (this.getSkeletonType() == 1) ? 0.0f : 0.5f, (this.getSkeletonType() == 1) ? 0.0f : 0.5f));
            }
        }
        if (this.getAnimID() == 7 && this.getAnimTick() == 92 && !AnimationAPI.isEffectiveClient()) {
            final int y = MathHelper.floor_double(this.posY);
            final int x = MathHelper.floor_double(this.posX - xfac * (dis * 2.0f));
            final int z = MathHelper.floor_double(this.posZ + zfac * (dis * 2.0f));
            if (this.worldObj.getBlock(x, y - 1, z).getMaterial() != Material.air) {
                this.playSound("thetitans:titanStrike", 20.0f, 1.0f);
                this.playSound("thetitans:titanSlam", 20.0f, 1.0f);
                this.playSound("thetitans:titanPress", 100.0f, 1.0f);
            }
            for (int l2 = -4; l2 <= 4; ++l2) {
                for (int i5 = -4; i5 <= 4; ++i5) {
                    for (int j2 = -1; j2 <= 1; ++j2) {
                        final int j3 = x + l2;
                        final int k2 = y + j2;
                        final int l3 = z + i5;
                        final Block block = this.worldObj.getBlock(j3, k2, l3);
                        if (!block.isAir(this.worldObj, j3, k2, l3)) {
                            this.worldObj.playAuxSFX(2001, j3, k2, l3, Block.getIdFromBlock(block));
                            if (block == Blocks.grass) {
                                this.worldObj.setBlock(j3, k2, l3, Blocks.dirt);
                            }
                        }
                        if (block.getExplosionResistance(this) > 500.0f && block.isOpaqueCube()) {
                            AnimationAPI.sendAnimPacket(this, 8);
                            this.setAnimID(8);
                            this.setAnimTick(0);
                            this.playSound("random.anvil_land", 20.0f, 0.5f);
                            this.isStunned = true;
                        }
                    }
                }
            }
        }
        if (this.isStunned || this.deathTicks > 0) {
            this.motionX *= 0.0;
            this.motionZ *= 0.0;
        }
        final List<?> list2 = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(256.0, 256.0, 256.0));
        if (list2 != null && !list2.isEmpty() && this.ticksExisted % 400 == 0) {
            for (Object o : list2) {
                final Entity entity2 = (Entity) o;
                if (entity2 != null && entity2 instanceof EntityArrow) {
                    entity2.setDead();
                }
            }
        }
        if ((this.getAnimID() == 5 || this.getAnimID() == 11) && this.getAnimTick() >= 40) {
            ++this.attackTimer;
        }
        if (this.attackTimer < 0 || (this.getAnimID() != 5 && this.getAnimID() != 11) || (this.getAnimID() == 11 && this.getAnimTick() >= 80) || (this.getAnimID() == 5 && this.getAnimTick() >= 320)) {
            this.attackTimer = 0;
        }
        if (!this.worldObj.isRemote && this.getAttackTarget() != null && this.getAnimID() == 5 && this.getAnimTick() >= 100 && this.getAnimTick() <= 300) {
            this.attackEntityWithRangedAttack(this.getAttackTarget(), 1.0f);
            this.attackEntityWithRangedAttack(this.getAttackTarget(), 1.0f);
            this.attackEntityWithRangedAttack(this.getAttackTarget(), 1.0f);
            this.attackEntityWithRangedAttack(this.getAttackTarget(), 1.0f);
            this.attackEntityWithRangedAttack(this.getAttackTarget(), 1.0f);
            this.attackEntityWithRangedAttack(this.getAttackTarget(), 1.0f);
            this.attackEntityWithRangedAttack(this.getAttackTarget(), 1.0f);
            this.attackEntityWithRangedAttack(this.getAttackTarget(), 1.0f);
        }
        if (!this.worldObj.isRemote && this.getAttackTarget() != null && this.getAnimID() == 11 && this.getAnimTick() == 78) {
            this.attackEntityWithEnlargedRangedAttack(this.getAttackTarget(), 1.0f);
        }
        if (!AnimationAPI.isEffectiveClient() && this.getAttackTarget() != null && !this.isStunned && this.getAnimID() == 0) {
            final double d9 = this.getDistanceToEntity(this.getAttackTarget());
            if (d9 < this.getMeleeRange()) {
                switch (this.rand.nextInt(6)) {
                    case 0: {
                        AnimationAPI.sendAnimPacket(this, 6);
                        this.setAnimID(6);
                        break;
                    }
                    case 1: {
                        if (this.getAttackTarget().height >= this.height - 12.0f || this.posY + this.getEyeHeight() < this.getAttackTarget().posY + this.getAttackTarget().getEyeHeight()) {
                            AnimationAPI.sendAnimPacket(this, 1);
                            this.setAnimID(1);
                            break;
                        }
                        AnimationAPI.sendAnimPacket(this, 3);
                        this.setAnimID(3);
                        break;
                    }
                    case 2: {
                        AnimationAPI.sendAnimPacket(this, 7);
                        this.setAnimID(7);
                        break;
                    }
                    case 3: {
                        if (this.getAttackTarget().height >= this.height - 12.0f || this.posY + this.getEyeHeight() < this.getAttackTarget().posY + this.getAttackTarget().getEyeHeight()) {
                            AnimationAPI.sendAnimPacket(this, 1);
                            this.setAnimID(1);
                            break;
                        }
                        AnimationAPI.sendAnimPacket(this, 2);
                        this.setAnimID(2);
                        break;
                    }
                    case 4: {
                        if (this.getAttackTarget().height >= this.height - 12.0f || this.posY + this.getEyeHeight() < this.getAttackTarget().posY + this.getAttackTarget().getEyeHeight()) {
                            AnimationAPI.sendAnimPacket(this, 1);
                            this.setAnimID(1);
                            break;
                        }
                        AnimationAPI.sendAnimPacket(this, 4);
                        this.setAnimID(4);
                        break;
                    }
                }
            }
            else if (this.getAnimID() == 0 && this.getRNG().nextInt((this.getSkeletonType() == 1) ? 100 : 2) == 0) {
                switch (this.rand.nextInt(6)) {
                    case 0: {
                        if (this.getSkeletonType() == 1) {
                            AnimationAPI.sendAnimPacket(this, 9);
                            this.setAnimID(9);
                            break;
                        }
                        if (this.rand.nextFloat() < 0.5f || this.getAttackTarget() instanceof EntityTitan || this.getAttackTarget().height >= 6.0f || this.getAttackTarget().posY > this.posY + 6.0) {
                            AnimationAPI.sendAnimPacket(this, 11);
                            this.setAnimID(11);
                            break;
                        }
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
                        if (this.getSkeletonType() != 1) {
                            AnimationAPI.sendAnimPacket(this, 11);
                            this.setAnimID(11);
                            break;
                        }
                        AnimationAPI.sendAnimPacket(this, 12);
                        this.setAnimID(12);
                        break;
                    }
                }
            }
        }
        super.onLivingUpdate();
    }
    
    public String getCommandSenderName() {
        if (this.getSkeletonType() == 1) {
            return StatCollector.translateToLocal("entity.thetitans.WitherSkeletonTitan." + this.getTitanVariant() + ".name");
        }
        return StatCollector.translateToLocal("entity." + EntityList.getEntityString(this) + "." + this.getTitanVariant() + ".name");
    }
    
    @Override
    public void addAdditionAttackEffects(final Entity damagedEntity) {
        super.addAdditionAttackEffects(damagedEntity);
        if (this.getSkeletonType() == 1 && damagedEntity instanceof EntityLivingBase && !(damagedEntity instanceof EntityEnderColossusCrystal)) {
            ((EntityLivingBase)damagedEntity).addPotionEffect(new PotionEffect(Potion.wither.id, 800, 3));
            ((EntityLivingBase)damagedEntity).addPotionEffect(new PotionEffect(ClientProxy.advancedWither.id, 100, 3));
        }
    }
    
    public void updateRidden() {
        super.updateRidden();
        if (this.ridingEntity instanceof EntitySpiderTitan) {
            final EntitySpiderTitan entitycreature = (EntitySpiderTitan)this.ridingEntity;
            this.renderYawOffset = entitycreature.renderYawOffset;
            if (this.getAttackTarget() != null) {
                entitycreature.setAttackTarget(this.getAttackTarget());
            }
            if (!entitycreature.isEntityAlive()) {
                this.ridingEntity = null;
            }
        }
    }
    
    @Override
    public StatBase getAchievement() {
        if (this.ridingEntity != null && this.ridingEntity instanceof EntitySpiderTitan) {
            return TitansAchievments.spiderjockeytitan;
        }
        if (this.getSkeletonType() == 1) {
            return TitansAchievments.witherskeletontitan;
        }
        return TitansAchievments.skeletontitan;
    }
    
    protected Item getDropItem() {
        return Items.arrow;
    }
    
    protected void dropFewItems(final boolean p_70628_1_, final int p_70628_2_) {
        if (this.deathTicks > 0) {
            if (this.getSkeletonType() == 1) {
                for (int x = 0; x < 70; ++x) {
                    final EntityXPBomb entitylargefireball = new EntityXPBomb(this.worldObj, this.posX, this.posY + 4.0, this.posZ);
                    entitylargefireball.setPosition(this.posX, this.posY + 4.0, this.posZ);
                    ++entitylargefireball.motionY;
                    entitylargefireball.setXPCount(24000);
                    this.worldObj.spawnEntityInWorld(entitylargefireball);
                }
                for (int x = 0; x < 1; ++x) {
                    final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                    itembomb.setEntityItemStack(new ItemStack(Items.diamond));
                    itembomb.setItemCount(16);
                    this.worldObj.spawnEntityInWorld(itembomb);
                }
                for (int x = 0; x < 2; ++x) {
                    final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                    itembomb.setEntityItemStack(new ItemStack(Items.iron_ingot));
                    itembomb.setItemCount(16);
                    this.worldObj.spawnEntityInWorld(itembomb);
                }
                for (int x = 0; x < 16; ++x) {
                    final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                    itembomb.setEntityItemStack(new ItemStack(Items.bone));
                    itembomb.setItemCount(32 + this.rand.nextInt(32 + p_70628_2_) + p_70628_2_);
                    this.worldObj.spawnEntityInWorld(itembomb);
                }
                for (int x = 0; x < 12; ++x) {
                    final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                    itembomb.setEntityItemStack(new ItemStack(Items.dye, 1, 15));
                    itembomb.setItemCount(32 + this.rand.nextInt(32 + p_70628_2_) + p_70628_2_);
                    this.worldObj.spawnEntityInWorld(itembomb);
                }
                for (int x = 0; x < 16; ++x) {
                    final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                    itembomb.setEntityItemStack(new ItemStack(Blocks.coal_block));
                    itembomb.setItemCount(32 + this.rand.nextInt(32 + p_70628_2_) + p_70628_2_);
                    this.worldObj.spawnEntityInWorld(itembomb);
                }
                for (int x = 0; x < 12; ++x) {
                    final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                    itembomb.setEntityItemStack(new ItemStack(Blocks.iron_block));
                    itembomb.setItemCount(32 + this.rand.nextInt(32 + p_70628_2_) + p_70628_2_);
                    this.worldObj.spawnEntityInWorld(itembomb);
                }
                for (int x = 0; x < 8; ++x) {
                    final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                    itembomb.setEntityItemStack(new ItemStack(Blocks.gold_block));
                    itembomb.setItemCount(32 + this.rand.nextInt(32 + p_70628_2_) + p_70628_2_);
                    this.worldObj.spawnEntityInWorld(itembomb);
                }
                for (int x = 0; x < 4; ++x) {
                    final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                    itembomb.setEntityItemStack(new ItemStack(Blocks.emerald_block));
                    itembomb.setItemCount(32 + this.rand.nextInt(32 + p_70628_2_) + p_70628_2_);
                    this.worldObj.spawnEntityInWorld(itembomb);
                }
                for (int x = 0; x < 4; ++x) {
                    final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                    itembomb.setEntityItemStack(new ItemStack(Blocks.diamond_block));
                    itembomb.setItemCount(32 + this.rand.nextInt(32 + p_70628_2_) + p_70628_2_);
                    this.worldObj.spawnEntityInWorld(itembomb);
                }
                for (int x = 0; x < 2; ++x) {
                    final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                    itembomb.setEntityItemStack(new ItemStack(TitanBlocks.harcadium_block));
                    itembomb.setItemCount(32 + this.rand.nextInt(32 + p_70628_2_) + p_70628_2_);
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
            }
            else {
                for (int x = 0; x < 16; ++x) {
                    final EntityXPBomb entitylargefireball = new EntityXPBomb(this.worldObj, this.posX, this.posY + 4.0, this.posZ);
                    entitylargefireball.setPosition(this.posX, this.posY + 4.0, this.posZ);
                    ++entitylargefireball.motionY;
                    entitylargefireball.setXPCount(14000);
                    this.worldObj.spawnEntityInWorld(entitylargefireball);
                }
                for (int x = 0; x < 8; ++x) {
                    final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                    itembomb.setEntityItemStack(new ItemStack(Items.bone));
                    itembomb.setItemCount(16 + this.rand.nextInt(16 + p_70628_2_) + p_70628_2_);
                    this.worldObj.spawnEntityInWorld(itembomb);
                }
                for (int x = 0; x < 8; ++x) {
                    final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                    itembomb.setEntityItemStack(new ItemStack(Items.arrow));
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
    }
    
    protected void dropRareDrop(final int p_70600_1_) {
        if (this.getSkeletonType() == 1) {
            for (int x = 0; x < 1; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Items.skull, 256, 1));
                itembomb.setItemCount(256);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
        }
        else {
            for (int x = 0; x < 1; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Items.skull, 256, 0));
                itembomb.setItemCount(256);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
        }
    }
    
    protected void addRandomArmor() {
        super.addRandomArmor();
        if (this.getSkeletonType() == 1) {
            this.setCurrentItemOrArmor(0, new ItemStack(Items.stone_sword));
        }
        else {
            this.setCurrentItemOrArmor(0, new ItemStack(Items.bow));
        }
    }
    
    @Override
    public IEntityLivingData onSpawnWithEgg(IEntityLivingData p_180482_2_) {
        p_180482_2_ = super.onSpawnWithEgg(p_180482_2_);
        this.setCanPickUpLoot(true);
        this.enchantEquipment();
        this.setWaiting(true);
        if ((this.worldObj.provider instanceof WorldProviderHell && this.getRNG().nextInt(5) > 0 && !this.worldObj.isRemote) || (this.shouldBeWitherSkeleton && !this.worldObj.isRemote)) {
            this.setSkeletonType(1);
        }
        else {
            this.setSkeletonType(0);
        }
        if (this.getEquipmentInSlot(4) == null) {
            final Calendar calendar = this.worldObj.getCurrentDate();
            if (calendar.get(Calendar.MONTH) + 1 == 10 && calendar.get(Calendar.DATE) == 31 && this.rand.nextFloat() < 0.25f) {
                this.setCurrentItemOrArmor(4, new ItemStack((this.rand.nextFloat() < 0.1f) ? Blocks.lit_pumpkin : Blocks.pumpkin));
                this.equipmentDropChances[4] = 0.0f;
            }
        }
        this.addRandomArmor();
        return p_180482_2_;
    }
    
    public void setCombatTask() {
        this.meleeTitan = (this.getSkeletonType() == 1);
    }
    
    public void attackEntityWithRangedAttack(final EntityLivingBase p_82196_1_, final float p_82196_2_) {
        final float rotationYawHead = this.rotationYawHead;
        this.rotationYaw = rotationYawHead;
        this.renderYawOffset = rotationYawHead;
        this.faceEntity(p_82196_1_, 180.0f, 30.0f);
        final float dis = 0.625f * this.getTitanSizeMultiplier();
        final float xfac = MathHelper.sin(this.renderYawOffset * 3.1415927f / 180.0f);
        final float zfac = MathHelper.cos(this.renderYawOffset * 3.1415927f / 180.0f);
        final EntityHarcadiumArrow entityarrow = new EntityHarcadiumArrow(this.worldObj, this, p_82196_2_);
        final double d0 = p_82196_1_.posX - (this.posX - xfac * dis);
        final double d2 = p_82196_1_.posY - (this.posY + 1.175 * this.getTitanSizeMultiplier());
        final double d3 = p_82196_1_.posZ - (this.posZ + zfac * dis);
        final float f1 = MathHelper.sqrt_double(d0 * d0 + d3 * d3);
        entityarrow.setThrowableHeading(d0, d2 + f1, d3, f1 / 57.295776f * 1.75f, 1.0f + this.rand.nextFloat() * 36.0f);
        entityarrow.posX = this.posX - xfac * dis;
        entityarrow.posY = this.posY + 1.175 * this.getTitanSizeMultiplier();
        entityarrow.posZ = this.posZ + zfac * dis;
        final int i = EnchantmentHelper.getEnchantmentLevel(Enchantment.power.effectId, this.getHeldItem());
        final int j = EnchantmentHelper.getEnchantmentLevel(Enchantment.punch.effectId, this.getHeldItem());
        final int f2 = EnchantmentHelper.getEnchantmentLevel(Enchantment.flame.effectId, this.getHeldItem());
        entityarrow.setDamage(30.0);
        entityarrow.setIsCritical(true);
        if (i > 0) {
            entityarrow.setDamage(entityarrow.getDamage() + i * 10.0 + 1.0);
        }
        if (j > 1) {
            entityarrow.setKnockbackStrength(j);
        }
        else {
            entityarrow.setKnockbackStrength(2);
        }
        if (f2 > 0 || this.getSkeletonType() == 1) {
            entityarrow.setFire(10000);
        }
        this.worldObj.spawnEntityInWorld(entityarrow);
        this.playSound("random.bow", 3.0f, 1.9f / (this.getRNG().nextFloat() * 0.4f + 0.8f));
        if (this.getDistanceToEntity(p_82196_1_) <= this.getMeleeRange()) {
            this.attackChoosenEntity(p_82196_1_, 10.0f, 5);
        }
    }
    
    public void attackEntityWithEnlargedRangedAttack(final EntityLivingBase p_82196_1_, final float p_82196_2_) {
        final float rotationYawHead = this.rotationYawHead;
        this.rotationYaw = rotationYawHead;
        this.renderYawOffset = rotationYawHead;
        this.faceEntity(p_82196_1_, 180.0f, 30.0f);
        final float dis = 0.625f * this.getTitanSizeMultiplier();
        final float xfac = MathHelper.sin(this.renderYawOffset * 3.1415927f / 180.0f);
        final float zfac = MathHelper.cos(this.renderYawOffset * 3.1415927f / 180.0f);
        final double d0 = p_82196_1_.posX - (this.posX - xfac * dis);
        final double d2 = p_82196_1_.posY + p_82196_1_.getEyeHeight() - (this.posY + 1.125 * this.getTitanSizeMultiplier());
        final double d3 = p_82196_1_.posZ - (this.posZ + zfac * dis);
        final EntitySkeletonTitanGiantArrow entityarrow = new EntitySkeletonTitanGiantArrow(this.worldObj, this, d0, d2, d3);
        MathHelper.sqrt_double(d0 * d0 + d3 * d3);
        entityarrow.posX = this.posX - xfac * dis;
        entityarrow.posY = this.posY + 1.1 * this.getTitanSizeMultiplier();
        entityarrow.posZ = this.posZ + zfac * dis;
        if (this.isArmored()) {
            entityarrow.setArrowType(1);
        }
        if (this.getTitanVariant() == 4) {
            entityarrow.setArrowType(2);
        }
        this.worldObj.spawnEntityInWorld(entityarrow);
        this.playSound("random.bow", 20.0f, 1.0f / (this.getRNG().nextFloat() * 0.4f + 0.8f));
        if (this.getDistanceToEntity(p_82196_1_) <= this.getMeleeRange()) {
            this.attackChoosenEntity(p_82196_1_, 10.0f, 5);
        }
    }
    
    public int getSkeletonType() {
        return this.dataWatcher.getWatchableObjectByte(13);
    }
    
    public EntitySkeletonTitan setSkeletonType(final int p_82201_1_) {
        this.dataWatcher.updateObject(13, (byte)p_82201_1_);
        return this;
    }
    
    @Override
    public void readEntityFromNBT(final NBTTagCompound tagCompund) {
        super.readEntityFromNBT(tagCompund);
        if (tagCompund.hasKey("SkeletonType", 99)) {
            final byte b0 = tagCompund.getByte("SkeletonType");
            this.setSkeletonType(b0);
        }
        this.setCombatTask();
    }
    
    @Override
    public void writeEntityToNBT(final NBTTagCompound tagCompound) {
        super.writeEntityToNBT(tagCompound);
        tagCompound.setByte("SkeletonType", (byte)this.getSkeletonType());
    }
    
    public void setCurrentItemOrArmor(final int slotIn, final ItemStack stack) {
        super.setCurrentItemOrArmor(slotIn, stack);
        if (!this.worldObj.isRemote && slotIn == 0) {
            this.setCombatTask();
        }
    }
    
    public float getEyeHeight() {
        return 0.8625f * this.height;
    }
    
    @Override
    protected void updateAITasks() {
        super.updateAITasks();
    }
    
    public double getYOffset() {
        if (this.getSkeletonType() == 1) {
            return super.getYOffset() - 12.48;
        }
        return super.getYOffset() - 10.4;
    }
    
    @Override
    protected void inactDeathAction() {
        if (!this.worldObj.isRemote) {
            this.playSound("mob.skeleton.death", this.getSoundVolume(), this.getSoundPitch());
            if (this.worldObj.getGameRules().getGameRuleBooleanValue("doMobLoot")) {
                this.dropFewItems(true, 0);
                this.dropEquipment(true, 0);
                this.dropRareDrop(1);
            }
            final EntityTitanSpirit entitytitan = new EntityTitanSpirit(this.worldObj);
            entitytitan.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, 0.0f);
            this.worldObj.spawnEntityInWorld(entitytitan);
            entitytitan.setVesselHunting(false);
            entitytitan.setSpiritType((this.getSkeletonType() == 1) ? 5 : 4);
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
    
    public boolean attackSkeletonFrom(final DamageSource source, final float amount) {
        if (this.isEntityInvulnerable()) {
            return false;
        }
        if (source.getEntity() instanceof EntitySkeletonMinion || (this.ridingEntity != null && source.getEntity() == this.ridingEntity && this.ridingEntity instanceof EntitySpiderTitan) || source.getEntity() instanceof EntitySkeletonTitan || source.getEntity() instanceof EntityWitherMinion) {
            return false;
        }
        this.recentlyHit = 200;
        final Entity entity = source.getEntity();
        if (entity instanceof EntityLivingBase && !this.isEntityInvulnerable() && amount > 25.0f) {
            final List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(256.0, 256.0, 256.0));
            for (Object o : list) {
                final Entity entity2 = (Entity) o;
                if (entity2 instanceof EntitySkeletonTitan) {
                    final EntitySkeletonTitan entitypigzombie = (EntitySkeletonTitan) entity2;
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
        if (source.getEntity() instanceof EntityPlayer && !this.worldObj.isRemote) {
            this.setAttackTarget((EntityLivingBase)source.getEntity());
            this.setRevengeTarget((EntityLivingBase)source.getEntity());
        }
        if (this.isEntityInvulnerable()) {
            return false;
        }
        if (source.getEntity() instanceof EntitySkeletonMinion || (this.ridingEntity != null && source.getEntity() == this.ridingEntity && this.ridingEntity instanceof EntitySpiderTitan) || source.getEntity() instanceof EntitySkeletonTitan || source.getEntity() instanceof EntityWitherMinion) {
            return false;
        }
        if (this.getSkeletonType() == 1 && source.isFireDamage()) {
            this.heal(amount);
            return false;
        }
        this.recentlyHit = 200;
        final Entity entity = source.getEntity();
        if (entity instanceof EntityLivingBase && !this.isEntityInvulnerable() && amount > 25.0f) {
            final List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(256.0, 256.0, 256.0));
            for (Object o : list) {
                final Entity entity2 = (Entity) o;
                if (entity2 instanceof EntitySkeletonTitan) {
                    final EntitySkeletonTitan entitypigzombie = (EntitySkeletonTitan) entity2;
                    entitypigzombie.setAttackTarget((EntityLivingBase) entity);
                    entitypigzombie.setRevengeTarget((EntityLivingBase) entity);
                }
                this.setAttackTarget((EntityLivingBase) entity);
                this.setRevengeTarget((EntityLivingBase) entity);
            }
        }
        return super.attackEntityFrom(source, amount);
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
        return this.attackEntityFrom(p_82195_1_, p_82195_2_);
    }
    
    public World func_82194_d() {
        return this.worldObj;
    }
    
    @Override
    protected String getMinion() {
        return "thetitans.SkeletonMinion";
    }
    
    @Override
    protected String getSpecialMinion() {
        return (this.getSkeletonType() == 1) ? "thetitans.WitherMinion" : null;
    }
    
    @Override
    protected double cap() {
        return super.cap();
    }
}
