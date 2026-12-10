// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan;

import java.util.ArrayList;
import com.google.common.collect.Lists;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.DamageSource;
import net.minecraft.util.StatCollector;
import net.minecraft.entity.EntityList;
import java.util.List;
import net.minecraft.util.Vec3;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.theTitans.common.api.DamageSourceExtra;
import net.minecraft.entity.misc.EntityGammaLightning;
import net.minecraft.stats.StatBase;
import net.minecraft.theTitans.init.TitansAchievments;
import net.minecraft.theTitans.common.events.EventData;
import thehippomaster.AnimationAPI.AnimationAPI;
import net.minecraft.block.Block;
import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.misc.EntityItemBomb;
import net.minecraft.entity.Entity;
import net.minecraft.entity.misc.EntityXPBomb;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.entity.titan.minion.EntitySilverfishMinion;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.titan.ai.EntityAINearestTargetTitan;
import net.minecraft.entity.deity.IDeity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.titan.ai.EntityAITitanWatchClosest;
import net.minecraft.entity.titan.ai.EntityAITitanWander;
import net.minecraft.entity.titan.animation.omegafish.AnimationOmegafishBurrow;
import net.minecraft.entity.titan.animation.omegafish.AnimationOmegafishUnburrow;
import net.minecraft.entity.titan.animation.omegafish.AnimationOmegafishAttack1;
import net.minecraft.entity.titan.animation.omegafish.AnimationOmegafishAttack3;
import net.minecraft.entity.titan.animation.omegafish.AnimationOmegafishAttack2;
import net.minecraft.entity.titan.animation.omegafish.AnimationOmegafishLightningAttack;
import net.minecraft.entity.titan.animation.omegafish.AnimationOmegafishTailSmash;
import net.minecraft.entity.titan.animation.omegafish.AnimationOmegafishBodySlam;
import net.minecraft.entity.titan.animation.omegafish.AnimationOmegafishAntiTitanAttack;
import net.minecraft.entity.titan.animation.omegafish.AnimationOmegafishStunned;
import net.minecraft.entity.titan.animation.omegafish.AnimationOmegafishDeath;
import net.minecraft.entity.titan.animation.omegafish.AnimationOmegafishCreation;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import thehippomaster.AnimationAPI.IAnimatedEntity;

public class EntitySilverfishTitan extends EntityTitan implements IAnimatedEntity, ITitanHitbox
{
    public boolean isSubdued;
    public boolean isBurrowing;
    public boolean isStunned;
    public final EntityTitanPart head;
    public final EntityTitanPart body;
    public final EntityTitanPart tailbase;
    public final EntityTitanPart tail1;
    public final EntityTitanPart tail2;
    public final EntityTitanPart tailtip;
    
    public EntitySilverfishTitan(final World worldIn) {
        super(worldIn);
        this.head = new EntityTitanPart(worldIn, this, "head", 3.0f, 2.0f);
        this.body = new EntityTitanPart(worldIn, this, "body", 5.0f, 4.0f);
        this.tailbase = new EntityTitanPart(worldIn, this, "tailbase", 3.0f, 3.0f);
        this.tail1 = new EntityTitanPart(worldIn, this, "tail1", 3.0f, 2.0f);
        this.tail2 = new EntityTitanPart(worldIn, this, "tail2", 2.0f, 1.0f);
        this.tailtip = new EntityTitanPart(worldIn, this, "tailtip", 2.0f, 1.0f);
        this.partArray.add(this.head);
        this.partArray.add(this.body);
        this.partArray.add(this.tailbase);
        this.partArray.add(this.tail1);
        this.partArray.add(this.tail2);
        this.partArray.add(this.tailtip);
        this.setSize(9.0f, 6.0f);
        this.experienceValue = 6000 + this.getExtraPower() * 200;
    }
    
    @Override
    protected void onHitboxUpdate() {
        if (this.ticksExisted > 5) {
            this.setSize(0.5625f * this.getTitanSizeMultiplier(), 0.375f * this.getTitanSizeMultiplier());
            final float f = this.renderYawOffset * 3.1415927f / 180.0f;
            final float f2 = MathHelper.sin(f);
            final float f3 = MathHelper.cos(f);
            this.body.height = 0.275f * this.getTitanSizeMultiplier();
            this.body.width = 0.35f * this.getTitanSizeMultiplier();
            final EntityTitanPart head = this.head;
            final EntityTitanPart tailbase = this.tailbase;
            final EntityTitanPart tailbase2 = this.tailbase;
            final EntityTitanPart tail1 = this.tail1;
            final float n = 0.1875f * this.getTitanSizeMultiplier();
            tail1.width = n;
            tailbase2.width = n;
            tailbase.height = n;
            head.width = n;
            final EntityTitanPart head2 = this.head;
            final EntityTitanPart tail2 = this.tail1;
            final EntityTitanPart tail3 = this.tail2;
            final EntityTitanPart tailtip = this.tailtip;
            final float n2 = 0.125f * this.getTitanSizeMultiplier();
            tailtip.width = n2;
            tail3.width = n2;
            tail2.height = n2;
            head2.height = n2;
            final EntityTitanPart tail4 = this.tail2;
            final EntityTitanPart tailtip2 = this.tailtip;
            final float n3 = 0.0625f * this.getTitanSizeMultiplier();
            tailtip2.height = n3;
            tail4.height = n3;
            this.head.setLocationAndAngles(this.posX - MathHelper.sin(this.rotationYawHead * 3.1415927f / 180.0f) * (0.375f * this.width), this.posY - MathHelper.sin(this.rotationPitch * 3.1415927f / 180.0f) * (0.335f * this.height), this.posZ + MathHelper.cos(this.rotationYawHead * 3.1415927f / 180.0f) * (0.375f * this.width), 0.0f, 0.0f);
            this.body.setLocationAndAngles(this.posX, this.posY, this.posZ, 0.0f, 0.0f);
            this.tailbase.setLocationAndAngles(this.posX + f2 * (0.375f * this.width), this.posY, this.posZ - f3 * (0.375f * this.width), 0.0f, 0.0f);
            this.tail1.setLocationAndAngles(this.posX + f2 * (0.775f * this.width), this.posY, this.posZ - f3 * (0.775f * this.width), 0.0f, 0.0f);
            this.tail2.setLocationAndAngles(this.posX + f2 * (1.05f * this.width), this.posY, this.posZ - f3 * (1.05f * this.width), 0.0f, 0.0f);
            this.tailtip.setLocationAndAngles(this.posX + f2 * (1.275f * this.width), this.posY, this.posZ - f3 * (1.275f * this.width), 0.0f, 0.0f);
            if (this.isBurrowing) {
                this.destroyBlocksInAABB(this.boundingBox.expand(1.0, 0.0, 1.0));
            }
        }
        super.onHitboxUpdate();
    }
    
    @Override
    protected void applyEntityAI() {
        this.tasks.addTask(1, new AnimationOmegafishCreation(this));
        this.tasks.addTask(1, new AnimationOmegafishDeath(this));
        this.tasks.addTask(1, new AnimationOmegafishStunned(this));
        this.tasks.addTask(1, new AnimationOmegafishAntiTitanAttack(this));
        this.tasks.addTask(1, new AnimationOmegafishBodySlam(this));
        this.tasks.addTask(1, new AnimationOmegafishTailSmash(this));
        this.tasks.addTask(1, new AnimationOmegafishLightningAttack(this));
        this.tasks.addTask(1, new AnimationOmegafishAttack2(this));
        this.tasks.addTask(1, new AnimationOmegafishAttack3(this));
        this.tasks.addTask(1, new AnimationOmegafishAttack1(this));
        this.tasks.addTask(1, new AnimationOmegafishUnburrow(this));
        this.tasks.addTask(1, new AnimationOmegafishBurrow(this));
        this.tasks.addTask(6, new EntityAITitanWander(this, 50));
        this.tasks.addTask(7, new EntityAITitanWatchClosest(this, EntityTitanSpirit.class, 128.0f));
        this.tasks.addTask(8, new EntityAITitanWatchClosest(this, EntityTitan.class, 128.0f));
        this.tasks.addTask(9, new EntityAITitanWatchClosest(this, EntityPlayer.class, 64.0f));
        this.targetTasks.addTask(1, new EntityAIHurtByTarget(this, true));
        if (!this.isSubdued) {
            if (TheTitans.TitansFFAMode) {
                this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IDeity.SilverfishTitanSorter));
            }
            else {
                this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IDeity.SearchForAThingToKill));
            }
            this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityIronGolemTitan.class, 0, false));
            this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntitySnowGolemTitan.class, 0, false));
        }
    }
    
    @Override
    public void readEntityFromNBT(final NBTTagCompound tagCompund) {
        super.readEntityFromNBT(tagCompund);
        this.isStunned = tagCompund.getBoolean("Stunned");
        this.isBurrowing = tagCompund.getBoolean("Burrowing");
        this.isSubdued = tagCompund.getBoolean("Subdued");
    }
    
    @Override
    public void writeEntityToNBT(final NBTTagCompound tagCompound) {
        super.writeEntityToNBT(tagCompound);
        tagCompound.setBoolean("Stunned", this.isStunned);
        tagCompound.setBoolean("Burrowing", this.isBurrowing);
        tagCompound.setBoolean("Subdued", this.isSubdued);
    }
    
    @Override
    public double getHealthValue() {
        switch (this.getTitanVariant()) {
            case 1: {
                return super.getHealthValue() * 6.0;
            }
            case 2: {
                return super.getHealthValue() * 9.0;
            }
            case 3: {
                return super.getHealthValue() * 7.0;
            }
            case 4: {
                return super.getHealthValue() * 10.0;
            }
            case 5: {
                return super.getHealthValue() * 12.0;
            }
            case 6: {
                return super.getHealthValue() * 16.0;
            }
            default: {
                return super.getHealthValue() * 8.0;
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
    
    public boolean canAttackClass(final Class p_70686_1_) {
        return p_70686_1_ != this.head.getClass() && p_70686_1_ != this.body.getClass() && p_70686_1_ != this.tailbase.getClass() && p_70686_1_ != this.tail1.getClass() && p_70686_1_ != this.tail2.getClass() && p_70686_1_ != this.tailtip.getClass() && p_70686_1_ != EntitySilverfishMinion.class && p_70686_1_ != EntitySilverfishTitan.class;
    }
    
    @Override
    public boolean isArmored() {
        return this.getTitanHealthD() <= this.getTitanMaxHealthD() / 3.0;
    }
    
    @Override
    public boolean getCanSpawnHere() {
        return this.rand.nextInt(10) == 0 && this.worldObj.difficultySetting != EnumDifficulty.PEACEFUL && this.isValidLightLevel();
    }
    
    @Override
    public int getMinionSpawnRate() {
        return TheTitans.OmegafishMinionSpawnrate;
    }
    
    public float getEyeHeight() {
        return 0.33333334f * this.height;
    }
    
    @Override
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.25);
        this.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(1.0);
    }
    
    protected String getLivingSound() {
        return (this.isStunned || this.getWaiting() || this.getAnimID() == 2) ? null : "thetitans:titanSilverfishLiving";
    }
    
    @Override
    protected String getHurtSound() {
        return "thetitans:titanSilverfishGrunt";
    }
    
    @Override
    protected String getDeathSound() {
        return "thetitans:titanSilverfishDeath";
    }
    
    protected Item getDropItem() {
        return Items.paper;
    }
    
    protected void dropFewItems(final boolean p_70628_1_, final int p_70628_2_) {
        if (this.deathTicks > 0) {
            for (int x = 0; x < 6; ++x) {
                final EntityXPBomb entitylargefireball = new EntityXPBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                entitylargefireball.setPosition(this.posX, this.posY + 6.0, this.posZ);
                ++entitylargefireball.motionY;
                entitylargefireball.setXPCount(5333333);
                this.worldObj.spawnEntityInWorld(entitylargefireball);
            }
            for (int x = 0; x < 12; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Items.paper));
                itembomb.setItemCount(24 + this.rand.nextInt(24 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 6; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Items.coal));
                itembomb.setItemCount(16 + this.rand.nextInt(16 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 1; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Items.emerald));
                itembomb.setItemCount(24 + this.rand.nextInt(24 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 1; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Items.diamond));
                itembomb.setItemCount(48 + this.rand.nextInt(48 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 12; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Blocks.cobblestone));
                itembomb.setItemCount(128 + this.rand.nextInt(128 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 12; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Blocks.stone));
                itembomb.setItemCount(128 + this.rand.nextInt(128 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 6; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Blocks.mossy_cobblestone));
                itembomb.setItemCount(64 + this.rand.nextInt(64 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 2; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Blocks.stonebrick));
                itembomb.setItemCount(64 + this.rand.nextInt(64 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 2; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Blocks.monster_egg));
                itembomb.setItemCount(48 + this.rand.nextInt(48 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            if (this.rand.nextInt(2) == 0 || this.rand.nextInt(1 + p_70628_2_) > 0) {
                for (int x = 0; x < 2; ++x) {
                    final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                    itembomb.setEntityItemStack(new ItemStack(TitanItems.harcadiumNugget));
                    itembomb.setItemCount(36 + this.rand.nextInt(36 + p_70628_2_) + p_70628_2_);
                    this.worldObj.spawnEntityInWorld(itembomb);
                }
            }
        }
    }
    
    @Override
    public boolean canBeHurtByPlayer() {
        return this.isStunned && !this.isBurrowing && !this.isEntityInvulnerable();
    }
    
    @Override
    public boolean attackEntityAsMob(final Entity p_70652_1_) {
        return false;
    }
    
    protected void func_145780_a(final int p_145780_1_, final int p_145780_2_, final int p_145780_3_, final Block p_145780_4_) {
    }
    
    @Override
    public boolean shouldMove() {
        return !this.isStunned && super.shouldMove();
    }
    
    @Override
    public double getSpeed() {
        return this.isBurrowing ? (0.9 + this.getExtraPower() * 0.001) : (0.7 + this.getExtraPower() * 0.001);
    }
    
    @Override
    public void onLivingUpdate() {
        this.setInvisible(this.isBurrowing);
        if (!this.isRiding() && !this.isBurrowing && !this.getWaiting() && !this.isStunned && this.getAnimID() == 0) {
            this.titanFly(5.0f, 1.0f, 2.0);
        }
        if (this.getWaiting()) {
            AnimationAPI.sendAnimPacket(this, 13);
            final EntityPlayer player = this.worldObj.getClosestPlayerToEntity(this, 24.0);
            if (player != null && EventData.isTitanMode(this.worldObj)) {
                this.setWaiting(false);
                AnimationAPI.sendAnimPacket(this, 13);
                player.triggerAchievement(TitansAchievments.locateTitan);
            }
        }
        else {
            if (this.getAnimID() == 13) {
                this.motionX = 0.0;
                this.motionZ = 0.0;
                if (this.motionY > 0.0) {
                    this.motionY = 0.0;
                }
            }
            if (this.getAnimID() == 13) {
                switch (this.getAnimTick()) {
                    case 1: {
                        this.playSound("thetitans:titanBirth", 100.0f, 1.25f);
                    }
                    case 10: {
                        this.playSound("thetitans:titanSilverfishLiving", this.getSoundVolume(), 0.7f);
                    }
                    case 150: {
                        this.playSound("thetitans:titanPress", this.getSoundVolume(), 1.0f);
                        this.shakeNearbyPlayerCameras(4.0);
                        break;
                    }
                }
            }
        }
        if (!this.isBurrowing && !this.isStunned && this.getAnimID() != 2 && this.getAnimID() != 9 && this.getAttackTarget() != null && this.getDistanceToEntity(this.getAttackTarget()) > 200.0) {
            if (this.posY <= this.getAttackTarget().posY + 24.0) {
                this.motionY += 0.9 - this.motionY;
                if (this.motionY < 0.0) {
                    this.motionY = 0.0;
                }
            }
            this.motionY *= 0.9;
        }
        if (!this.isBurrowing && !this.onGround) {
            final float f = (this.rand.nextFloat() - 0.5f) * 8.0f;
            final float f2 = (this.rand.nextFloat() - 0.5f);
            final float f3 = (this.rand.nextFloat() - 0.5f) * 8.0f;
            this.worldObj.spawnParticle("largeexplode", this.posX + f, this.posY + f2, this.posZ + f3, 0.0, 0.0, 0.0);
        }
        if (this.isSubdued) {
            final float rotationYawHead = this.rotationYawHead;
            this.rotationYaw = rotationYawHead;
            this.renderYawOffset = rotationYawHead;
        }
        final EntityPlayer player = this.worldObj.getClosestPlayerToEntity(this.head, 4.0);
        if (player != null && this.head.posY < player.posY - 2.0) {
            this.rotationYawHead += MathHelper.sin((float)this.ticksExisted) * 40.0f;
            this.rotationPitch -= MathHelper.cos((float)this.ticksExisted) * 40.0f;
        }
        if (this.getAnimID() == 1 && this.getAnimTick() > 80) {
            this.isBurrowing = true;
        }
        else if (this.getAnimID() == 2) {
            this.isBurrowing = false;
        }
        if (this.isBurrowing) {
            this.destroyBlocksInAABB(this.boundingBox.expand(2.0, 0.0, 2.0));
            this.worldObj.playAuxSFX(2006, MathHelper.floor_double(this.posX), MathHelper.floor_double(this.posY - 0.20000000298023224 - this.yOffset), MathHelper.floor_double(this.posZ), MathHelper.ceiling_float_int(128.0f));
            if (this.ticksExisted % 40 == 0) {
                this.playSound("thetitans:titanRumble", 10.0f, 1.0f);
                this.playSound("thetitans:titanRumble", 9.0f, 1.0f);
                this.playSound("thetitans:titanRumble", 8.0f, 1.0f);
                this.playSound("thetitans:titanRumble", 7.0f, 1.0f);
                this.playSound("thetitans:titanRumble", 6.0f, 1.0f);
                this.playSound("thetitans:titanQuake", 5.0f, 1.0f);
                this.playSound("thetitans:titanQuake", 4.0f, 1.0f);
                this.playSound("thetitans:titanQuake", 3.0f, 1.0f);
                this.playSound("thetitans:titanQuake", 2.0f, 1.0f);
                this.playSound("thetitans:titanQuake", 1.0f, 1.0f);
            }
        }
        if (this.isSubdued && this.ticksExisted % 40 == 0) {
            this.targetTasks.removeTask(new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IDeity.SearchForAThingToKill));
            this.targetTasks.removeTask(new EntityAINearestTargetTitan(this, EntityIronGolemTitan.class, 0, false));
            this.targetTasks.removeTask(new EntityAINearestTargetTitan(this, EntitySnowGolemTitan.class, 0, false));
        }
        if (this.getAnimID() == 7 && this.getAnimTick() == 20) {
            final double d8 = -3.0;
            final Vec3 vec3 = this.getLook(1.0f);
            final double dx = vec3.xCoord * d8;
            final double dz = vec3.zCoord * d8;
            final float f4 = (float)this.getAttackValue(3.0);
            final int i = this.getKnockbackAmount();
            this.worldObj.newExplosion(this, this.posX + dx, this.posY + 8.0, this.posZ + dz, 1.0f, false, false);
            this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, this.posX + dx, this.posY + 8.0, this.posZ + dz, 0.5f, 0.5f, 0.5f));
            if (this.getAttackTarget() != null) {
                this.attackChoosenEntity(this.getAttackTarget(), f4, i);
                final EntityLivingBase attackTarget = this.getAttackTarget();
                attackTarget.motionY += 2.0;
                this.getAttackTarget().attackEntityFrom(DamageSourceExtra.lightningBolt, f4);
                this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, this.getAttackTarget().posX, this.getAttackTarget().posY, this.getAttackTarget().posZ, 0.25f, 0.25f, 0.25f));
                final List<?> list1 = this.worldObj.getEntitiesWithinAABBExcludingEntity(this.getAttackTarget(), this.getAttackTarget().boundingBox.expand(2.0, 2.0, 2.0));
                if (list1 != null && !list1.isEmpty()) {
                    for (Object o : list1) {
                        final Entity entity1 = (Entity) o;
                        if (entity1 instanceof EntityLivingBase && !(entity1 instanceof EntitySilverfishMinion) && !(entity1 instanceof EntitySilverfishTitan)) {
                            this.attackChoosenEntity(entity1, f4, i);
                            ++entity1.motionY;
                        }
                    }
                }
            }
        }
        this.meleeTitan = true;
        if (this.isStunned) {
            this.setAttackTarget(null);
            AnimationAPI.sendAnimPacket(this, 8);
        }
        if (!AnimationAPI.isEffectiveClient() && this.getAttackTarget() != null && !this.isStunned && this.isBurrowing && this.posY > this.getAttackTarget().posY) {
            this.destroyBlocksInAABBTopless(this.boundingBox.offset(0.0, -1.0, 0.0));
        }
        if (!AnimationAPI.isEffectiveClient() && this.getAttackTarget() != null && !this.isStunned && this.getAnimID() == 0) {
            final double d9 = this.getDistanceToEntity(this.getAttackTarget());
            if (!this.isBurrowing && this.canEntityBeSeen(this.getAttackTarget()) && d9 > 200.0 && this.onGround) {
                AnimationAPI.sendAnimPacket(this, 1);
            }
            if (d9 < this.getMeleeRange()) {
                if (this.isBurrowing) {
                    AnimationAPI.sendAnimPacket(this, 2);
                    this.setAnimID(2);
                }
                else if (this.getAttackTarget() instanceof EntityTitan || this.getAttackTarget().height >= 6.0f || this.getAttackTarget().posY > this.posY + 6.0) {
                    AnimationAPI.sendAnimPacket(this, 11);
                    this.setAnimID(11);
                }
                else {
                    switch (this.rand.nextInt(5)) {
                        case 0: {
                            AnimationAPI.sendAnimPacket(this, 6);
                            this.setAnimID(6);
                            break;
                        }
                        case 1: {
                            AnimationAPI.sendAnimPacket(this, 5);
                            this.setAnimID(5);
                            break;
                        }
                        case 2: {
                            AnimationAPI.sendAnimPacket(this, 4);
                            this.setAnimID(4);
                            break;
                        }
                    }
                }
            }
            else {
                int j = 60;
                if (this.isArmored()) {
                    j = 20;
                }
                if (this.getAnimID() == 0 && !this.isBurrowing && this.getRNG().nextInt(j) == 0) {
                    if (this.getAttackTarget().posY > this.posY + 12.0) {
                        AnimationAPI.sendAnimPacket(this, 7);
                        this.setAnimID(7);
                    }
                    else {
                        switch (this.rand.nextInt(4)) {
                            case 0: {
                                AnimationAPI.sendAnimPacket(this, 3);
                                this.setAnimID(3);
                                break;
                            }
                            case 1: {
                                AnimationAPI.sendAnimPacket(this, 7);
                                this.setAnimID(7);
                                break;
                            }
                            case 2: {
                                if (!this.isBurrowing) {
                                    AnimationAPI.sendAnimPacket(this, 1);
                                    this.setAnimID(1);
                                    break;
                                }
                                AnimationAPI.sendAnimPacket(this, 3);
                                this.setAnimID(3);
                                break;
                            }
                            case 3: {
                                if (this.getRNG().nextInt(3) == 0) {
                                    AnimationAPI.sendAnimPacket(this, 9);
                                    this.setAnimID(9);
                                    break;
                                }
                                AnimationAPI.sendAnimPacket(this, 3);
                                this.setAnimID(3);
                                break;
                            }
                        }
                    }
                }
            }
        }
        if (this.isStunned || this.deathTicks > 0) {
            this.motionX *= 0.0;
            this.motionZ *= 0.0;
        }
        if (this.getAnimID() == 8) {
            this.setAttackTarget(null);
        }
        if (this.getAnimID() == 8) {
            if (this.getAnimTick() == 37) {
                this.playSound("thetitans:largeFall", 4.0f, 1.0f);
            }
            if (this.getAnimTick() == 37) {
                this.playSound("thetitans:distantLargeFall", 10000.0f, 1.0f);
            }
            if (this.getAnimTick() == 380) {
                this.isStunned = false;
            }
            else {
                this.setAttackTarget(null);
            }
        }
        if (this.getAnimID() == 10) {
            if (this.getAnimTick() == 74 || this.getAnimTick() == 216) {
                this.playSound("thetitans:titanFall", 10.0f, 1.0f);
            }
            if (this.getAnimTick() == 76) {
                this.playSound("thetitans:distantLargeFall", 10000.0f, 1.0f);
            }
        }
        if (this.rand.nextInt(100) == 0 && this.getAttackTarget() != null && this.getAnimID() == 0) {
            this.faceEntity(this.getAttackTarget(), 180.0f, 180.0f);
            final double d9 = this.getAttackTarget().posX - this.posX;
            final double d10 = this.getAttackTarget().posZ - this.posZ;
            final float f5 = MathHelper.sqrt_double(d9 * d9 + d10 * d10);
            this.motionX = d9 / f5 * 2.0 * 2.0 + this.motionX * 2.0;
            this.motionZ = d10 / f5 * 2.0 * 2.0 + this.motionZ * 2.0;
        }
        if (this.isEntityAlive() && this.rand.nextInt(40) == 0 && this.getAttackTarget() != null && this.isArmored() && !(this.getAttackTarget() instanceof EntityTitan)) {
            this.rotationPitch = -90.0f;
            this.worldObj.newExplosion(this, this.getAttackTarget().posX, this.getAttackTarget().posY, this.getAttackTarget().posZ, 2.0f, false, false);
        }
        if (!this.worldObj.isRemote && !this.isStunned && !this.getWaiting() && this.getAnimID() != 13) {
            final int k = MathHelper.floor_double(this.posX);
            final int l = MathHelper.floor_double(this.posY);
            final int m = MathHelper.floor_double(this.posZ);
            boolean flag = false;
            for (int l2 = 0; !flag && l2 <= 20 && l2 >= -20; l2 = ((l2 <= 0) ? (1 - l2) : (-l2))) {
                for (int i3 = 0; !flag && i3 <= 20 && i3 >= -20; i3 = ((i3 <= 0) ? (1 - i3) : (-i3))) {
                    for (int j2 = 0; j2 <= 20 && j2 >= -20; j2 = ((j2 <= 0) ? (1 - j2) : (-j2))) {
                        if (this.worldObj.getBlock(k + i3, l + l2, m + j2) == Blocks.monster_egg) {
                            this.worldObj.func_147480_a(k + i3, l + l2, m + j2, false);
                            final EntitySilverfishMinion entitysilverfish = new EntitySilverfishMinion(this.worldObj);
                            entitysilverfish.setLocationAndAngles(k + i3 + 0.5, l + l2, m + j2 + 0.5, 0.0f, 0.0f);
                            entitysilverfish.onSpawnWithEgg(null);
                            if (!this.worldObj.isRemote) {
                                this.worldObj.spawnEntityInWorld(entitysilverfish);
                            }
                            this.worldObj.createExplosion(entitysilverfish, entitysilverfish.posX, entitysilverfish.posY, entitysilverfish.posZ, 2.0f, false);
                            entitysilverfish.spawnExplosionParticle();
                            this.worldObj.setBlockToAir(k + i3, l + l2, m + j2);
                            if (this.rand.nextBoolean()) {
                                flag = true;
                                break;
                            }
                        }
                    }
                }
            }
        }
        super.onLivingUpdate();
    }
    
    public String getCommandSenderName() {
        return StatCollector.translateToLocal("entity." + EntityList.getEntityString(this) + "." + this.getTitanVariant() + ".name");
    }
    
    @Override
    public StatBase getAchievement() {
        return TitansAchievments.omegafish;
    }
    
    public boolean attackOmegafishFrom(final DamageSource source, final float amount) {
        if (source.getEntity() != null && source.getEntity() instanceof EntityPlayer && source.canHarmInCreative()) {
            this.playSound(this.getHurtSound(), this.getSoundVolume(), this.getSoundPitch());
            this.isStunned = true;
            this.setAttackTarget(null);
        }
        if (this.isEntityInvulnerable() || this.isBurrowing) {
            return false;
        }
        if (source.getEntity() instanceof EntitySilverfishMinion || source.getEntity() instanceof EntitySilverfishTitan) {
            return false;
        }
        this.recentlyHit = 200;
        final Entity entity = source.getEntity();
        if (entity instanceof EntityLivingBase && !this.isEntityInvulnerable() && amount > 25.0f) {
            final List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(100.0, 100.0, 100.0));
            for (Object o : list) {
                final Entity entity2 = (Entity) o;
                if (entity2 instanceof EntitySilverfishTitan) {
                    final EntitySilverfishTitan entitypigzombie = (EntitySilverfishTitan) entity2;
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
        return true;
    }
    
    @Override
    public boolean attackEntityFrom(final DamageSource source, final float amount) {
        return this.attackOmegafishFrom(source, amount);
    }
    
    protected boolean isMovementBlocked() {
        return (this.isSubdued && this.riddenByEntity == null) || super.isMovementBlocked();
    }
    
    public void updateRiderPosition() {
        if (this.riddenByEntity != null) {
            final double d8 = 0.4 + this.getExtraPower() * 0.05;
            final Vec3 vec3 = this.getLook(1.0f);
            final double dx = vec3.xCoord * d8;
            final double dz = vec3.zCoord * d8;
            this.riddenByEntity.setPosition(this.posX + dx, this.posY + (this.isBurrowing ? 1.0 : (0.3125 * this.getTitanSizeMultiplier())), this.posZ + dz);
        }
    }
    
    public boolean interact(final EntityPlayer p_70085_1_) {
        final ItemStack itemstack = p_70085_1_.inventory.getCurrentItem();
        p_70085_1_.swingItem();
        super.interact(p_70085_1_);
        if (this.isStunned && !this.isSubdued) {
            if (itemstack != null && itemstack.getItem() == Items.golden_apple) {
                this.isSubdued = true;
                this.worldObj.playSoundAtEntity(this, "random.levelup", 10.0f, 1.0f);
                p_70085_1_.addChatMessage(new ChatComponentText(this.getCustomNameTag() + " has been subdued by " + p_70085_1_.getCommandSenderName()));
                return true;
            }
        }
        else if (this.isSubdued) {
            if (itemstack == null && p_70085_1_.ridingEntity == null) {
                p_70085_1_.mountEntity(this);
            }
            else if (itemstack != null) {
                if (itemstack.getItem() == Items.diamond) {
                    AnimationAPI.sendAnimPacket(this, 9);
                    this.setAnimID(9);
                }
                if (itemstack.getItem() == Items.iron_shovel) {
                    if (this.isBurrowing) {
                        AnimationAPI.sendAnimPacket(this, 2);
                        this.setAnimID(2);
                    }
                    else {
                        AnimationAPI.sendAnimPacket(this, 1);
                        this.setAnimID(1);
                    }
                }
                if (itemstack.getItem() == Items.cooked_chicken) {
                    AnimationAPI.sendAnimPacket(this, 3);
                    this.setAnimID(3);
                }
                if (itemstack.getItem() == Items.bone) {
                    switch (this.rand.nextInt(2)) {
                        case 0: {
                            AnimationAPI.sendAnimPacket(this, 5);
                            this.setAnimID(5);
                            break;
                        }
                        case 1: {
                            AnimationAPI.sendAnimPacket(this, 6);
                            this.setAnimID(6);
                            break;
                        }
                    }
                }
            }
        }
        return false;
    }
    
    @Override
    protected void inactDeathAction() {
        if (!this.worldObj.isRemote) {
            this.playSound("mob.silverfish.kill", this.getSoundVolume(), this.getSoundPitch());
            if (this.worldObj.getGameRules().getGameRuleBooleanValue("doMobLoot")) {
                this.dropFewItems(true, 0);
                this.dropEquipment(true, 0);
                this.dropRareDrop(1);
            }
            final EntityTitanSpirit entitytitan = new EntityTitanSpirit(this.worldObj);
            entitytitan.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, 0.0f);
            this.worldObj.spawnEntityInWorld(entitytitan);
            entitytitan.setVesselHunting(false);
            entitytitan.setSpiritType(1);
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
        this.isBurrowing = false;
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
            final float f = (this.rand.nextFloat() - 0.5f) * this.getAreaMP(0.4f);
            final float f2 = (this.rand.nextFloat() - 0.5f) * this.getAreaMP(0.3f);
            final float f3 = (this.rand.nextFloat() - 0.5f) * this.getAreaMP(0.4f);
            this.worldObj.spawnParticle("hugeexplosion", this.posX + f, this.posY + 2.0 + f2, this.posZ + f3, 0.0, 0.0, 0.0);
            if (this.getTitanSizeMultiplier() <= 1.0f) {
                this.setDead();
            }
        }
    }
    
    @Override
    public boolean attackEntityFromPart(final EntityTitanPart p_70965_1_, final DamageSource source, final float amount) {
        this.func_82195_e(source, amount);
        return true;
    }
    
    protected boolean func_82195_e(final DamageSource p_82195_1_, final float p_82195_2_) {
        return this.attackOmegafishFrom(p_82195_1_, p_82195_2_);
    }
    
    public World func_82194_d() {
        return this.worldObj;
    }
    
    @Override
    protected void updateAITasks() {
        super.updateAITasks();
    }
    
    @Override
    public IEntityLivingData onSpawnWithEgg(final IEntityLivingData p_180482_2_) {
        final IEntityLivingData p_180482_2_2 = super.onSpawnWithEgg(p_180482_2_);
        this.setWaiting(true);
        return p_180482_2_2;
    }
    
    public void moveEntityWithHeading(float p_70612_1_, float p_70612_2_) {
        if (this.riddenByEntity != null && this.riddenByEntity instanceof EntityLivingBase && this.isSubdued) {
            this.setAttackTarget(null);
            this.rotationPitch = this.riddenByEntity.rotationPitch;
            this.rotationYawHead = ((EntityLivingBase)this.riddenByEntity).rotationYawHead;
            this.setRotation(this.rotationYaw, this.rotationPitch);
            p_70612_1_ = ((EntityLivingBase)this.riddenByEntity).moveStrafing;
            p_70612_2_ = ((EntityLivingBase)this.riddenByEntity).moveForward;
            if (((EntityLivingBase)this.riddenByEntity).moveForward > 0.0f) {
                this.addTitanVelocity(-MathHelper.sin(((EntityLivingBase)this.riddenByEntity).rotationYawHead * 3.1415927f / 180.0f) * this.getSpeed(), 0.0, MathHelper.cos(((EntityLivingBase)this.riddenByEntity).rotationYawHead * 3.1415927f / 180.0f) * this.getSpeed());
            }
            if (((EntityLivingBase)this.riddenByEntity).moveForward < 0.0f) {
                this.addTitanVelocity(-MathHelper.sin(((EntityLivingBase)this.riddenByEntity).rotationYawHead * 3.1415927f / 180.0f) * -this.getSpeed(), 0.0, MathHelper.cos(((EntityLivingBase)this.riddenByEntity).rotationYawHead * 3.1415927f / 180.0f) * -this.getSpeed());
            }
            if (this.onGround && this.riddenByEntity.rotationPitch < -80.0f) {
                this.jump();
            }
            if (!this.worldObj.isRemote) {
                super.moveEntityWithHeading(p_70612_1_, p_70612_2_);
            }
            this.prevLimbSwingAmount = this.limbSwingAmount;
            final double do1 = this.posX - this.prevPosX;
            final double do2 = this.posZ - this.prevPosZ;
            float f4 = MathHelper.sqrt_double(do1 * do1 + do2 * do2) * 4.0f;
            if (f4 > 1.0f) {
                f4 = 1.0f;
            }
            this.limbSwingAmount += (f4 - this.limbSwingAmount) * 0.4f;
            this.limbSwing += this.limbSwingAmount;
        }
        else {
            super.moveEntityWithHeading(p_70612_1_, p_70612_2_);
        }
    }
    
    @Override
    public double getMeleeRange() {
        return this.width + 0.325 * this.getTitanSizeMultiplier();
    }
    
    @Override
    protected String getMinion() {
        return "thetitans.SilverfishMinion";
    }
    
    @Override
    protected double cap() {
        return super.cap();
    }
}
