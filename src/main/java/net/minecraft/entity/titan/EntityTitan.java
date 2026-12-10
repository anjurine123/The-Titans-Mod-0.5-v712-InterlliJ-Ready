//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package net.minecraft.entity.titan;

import com.google.common.collect.Lists;
import cpw.mods.fml.common.Loader;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import danger.orespawn.PurplePower;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.*;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.boss.EntityWither;
import net.minecraft.entity.deity.EntityDeity;
import net.minecraft.entity.deity.EnumDeityType;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.misc.EntityFallingBlockTitan;
import net.minecraft.entity.misc.EntityItemBomb;
import net.minecraft.entity.misc.EntityXPBomb;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.monster.EntitySnowman;
import net.minecraft.entity.passive.EntityTameable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.projectile.*;
import net.minecraft.entity.titan.minion.*;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.server.MinecraftServer;
import net.minecraft.stats.StatBase;
import net.minecraft.theTitans.*;
import net.minecraft.theTitans.client.ClientProxy;
import net.minecraft.theTitans.common.ChunkLoadingEvent;
import net.minecraft.theTitans.common.api.DamageSourceExtra;
import net.minecraft.theTitans.common.configs.TitanConfig;
import net.minecraft.theTitans.common.events.EventData;
import net.minecraft.theTitans.init.TitanBlocks;
import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.theTitans.items.ItemTitanArmor;
import net.minecraft.theTitans.world.WorldProviderVoid;
import net.minecraft.util.*;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.World;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.living.EnderTeleportEvent;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Objects;

public class EntityTitan extends EntityDeity {
    public final List<EntityTitanPart> partArray = new ArrayList();
    private final int[] minionCount = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
    protected int stunTicks;
    public boolean isStunned;
    protected final boolean isSouless;
    public boolean shouldParticlesBeUpward;
    public boolean isFlying;
    public boolean meleeTitan;
    protected int nextStepDistanceTitan;
    protected int numMinions;
    protected int numPriests;
    protected int numZealots;
    protected int numBishop;
    protected int numTemplar;
    protected int numLords;
    protected int numSpecialMinions;
    public int animTick;
    public int footID;
    public final double movePointX;
    public final double movePointZ;
    protected int titanHurtResistantTime;

    public EntityTitan(World worldIn) {
        super(worldIn);
        this.func_110163_bv();
        this.setHealth(this.getMaxHealth());
        this.applyEntityAI();
        this.isStunned = false;
        this.isImmuneToFire = true;
        this.ignoreFrustumCheck = true;
        this.renderDistanceWeight = 100000.0F;
        this.movePointX = this.posX;
        this.movePointZ = this.posZ;
        this.isSouless = false;
        this.setTitanHealth(this.getTitanHealthD());
    }

    @Override
    public boolean isInRangeToRender3d(double p_145770_1_, double p_145770_3_, double p_145770_5_) {
        return true;
    }

    @Override
    public boolean isInRangeToRenderDist(double p_70112_1_) {
        return true;
    }

    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(18, 0);
        this.dataWatcher.addObject(19, 0);
        this.dataWatcher.addObject(20, 0);
        this.dataWatcher.addObject(21, 0);
        this.dataWatcher.addObject(22, 0);
        this.dataWatcher.addObject(23, (byte) 0);
        this.dataWatcher.addObject(24, 0);
        this.dataWatcher.addObject(25, 0);
        this.dataWatcher.addObject(26, 20.0F);
        this.dataWatcher.addObject(27, 20.0F);
    }

    public void readEntityFromNBT(NBTTagCompound tagCompund) {
        super.readEntityFromNBT(tagCompund);
        this.setAnimID(tagCompund.getInteger("AnimationId"));
        this.setAnimTick(tagCompund.getInteger("AnimationTick"));
        this.setTitanVariant(tagCompund.getInteger("Variant"));
        this.setATAAID(tagCompund.getInteger("ATAAID"));
        this.setExtraPower(tagCompund.getInteger("ExtraPower"));
        this.setMood(tagCompund.getInteger("Mood"));
        this.setWaiting(tagCompund.getBoolean("Waiting"));
    }

    public void writeEntityToNBT(NBTTagCompound tagCompound) {
        super.writeEntityToNBT(tagCompound);
        tagCompound.setInteger("AnimationId", this.getAnimID());
        tagCompound.setInteger("AnimationTick", this.getAnimTick());
        tagCompound.setInteger("Variant", this.getTitanVariant());
        tagCompound.setInteger("ATAAID", this.getATAAID());
        tagCompound.setInteger("ExtraPower", this.getExtraPower());
        tagCompound.setInteger("Mood", this.getMood());
        tagCompound.setBoolean("Waiting", this.getWaiting());
    }

    public void onUpdate() {
        this.worldObj.theProfiler.startSection("onTitanUpdateLiving");
        if (this.isDead && this.getTitanHealthD() > (double)0.0F && this.isServer()) {
            this.isDead = false;
            if (this.getWaiting()) {
                this.setMood(this.getMood() - this.rand.nextInt(4));
                this.setWaiting(false);
                EventData.sendMessage(this.worldObj, "Yudun goofed up...");
            }
        }

        if (this.getMood() > 10) {
            this.setMood(10);
        }

        if (this.getMood() < -10) {
            this.setMood(-10);
        }

        if (this.getMood() < -4 && !this.worldObj.isRemote) {
            List<Entity> entities = this.worldObj.loadedEntityList;

            for(int i = 0; i < this.worldObj.loadedEntityList.size(); ++i) {
                Entity entity = (Entity)this.worldObj.loadedEntityList.get(i);
                if (entity instanceof EntityPlayer && this.getMood() < -6 && (this.getAttackTarget() == null || this.getAttackTarget() == null && !(this.getAttackTarget() instanceof EntityPlayer))) {
                    this.setAttackTarget((EntityPlayer)entity);
                    break;
                }

                if (entity instanceof EntityLivingBase && this.getAttackTarget() == null && (this.canAttackClass(entity.getClass()) || this.getMood() <= -10)) {
                    this.setAttackTarget((EntityLivingBase)entity);
                }
            }
        }

        super.onUpdate();
        if (this.titanHurtResistantTime > 0) {
            --this.titanHurtResistantTime;
        }

        if (this.getTitanMaxHealth() / 4.0F > this.getMaxStamina()) {
            this.setMaxStamina(this.getTitanMaxHealth() / 4.0F);
            this.setStamina(this.getTitanMaxHealth() / 4.0F);
        }

        if (!this.isStunned && this.getStamina() < this.getMaxStamina()) {
            this.setStamina(this.getStamina() + this.getMaxStamina() / 6000.0F);
        }

        if (this.getTitanHealth() <= 0.0F) {
            this.setStamina(0.0F);
        }

        if (this.isServer() && !this.getWaiting() && this.getAnimID() != 0 && this.deathTicks < this.getThreashHold()) {
            this.setAnimTick(this.getAnimTick() + 1);
            if (this.isChild() && this.isEntityAlive()) {
                this.setAnimTick(this.getAnimTick() + 1);
            }
        }

        if (this.isStunned && this.maxHurtResistantTime != 5) {
            this.maxHurtResistantTime = 5;
        } else if (!this.isStunned && this.maxHurtResistantTime != 25) {
            this.maxHurtResistantTime = 25;
        }

        if (this.onGround && this.isFlying) {
            this.isFlying = false;
        }

        if (this.isServer() && !this.getWaiting()) {
            ChunkLoadingEvent.updateLoaded(this);
        }

        this.worldObj.theProfiler.endSection();
    }

    protected void onStunUpdate() {
        ++this.stunTicks;
        if (this.stunTicks >= this.recoveryTime()) {
            this.stunTicks = 0;
            this.isStunned = false;
            this.setStamina(this.getMaxStamina());
        }

    }

    public void onLivingUpdate() {
        this.onAnimationUpdate();
        this.onHitboxUpdate();
        this.onMinionUpdate();
        if (this.isStunned) {
            this.onStunUpdate();
        }

        if (this.isEntityAlive()) {
            if (this.getTitanMaxHealthD() != this.getHealthValue()) {
                this.setTitanMaxHealth(this.getHealthValue());
                this.setTitanHealth(this.getHealthValue());
            }

            if (this.getEntityAttribute(SharedMonsterAttributes.attackDamage).getBaseValue() != this.getAttackValue(1.0F)) {
                this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(this.getAttackValue(1.0F));
            }

            if (this.getEntityAttribute(SharedMonsterAttributes.maxHealth).getBaseValue() != (double)this.getTitanMaxHealth()) {
                this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(this.getTitanMaxHealth());
            }

            if (this.getEntityAttribute(SharedMonsterAttributes.followRange).getBaseValue() != (double)16.0F * (double)this.getTitanSizeMultiplier()) {
                this.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue((double)16.0F * (double)this.getTitanSizeMultiplier());
            }

            if (this.getAttackTarget() != null && this.getAttackTarget() instanceof EntityLiving && TheTitans.isAnOreSpawnBoss(this.getAttackTarget())) {
                ((EntityLiving)this.getAttackTarget()).setAttackTarget(this);
                ((EntityLiving)this.getAttackTarget()).getLookHelper().setLookPositionWithEntity(this, 180.0F, 180.0F);
            }
        }

        this.isAirBorne = !this.onGround;
        if (this.motionX > (double)3.0F) {
            this.motionX = 3.0F;
        }

        if (this.motionZ > (double)3.0F) {
            this.motionZ = 3.0F;
        }

        if (this.motionX < (double)-3.0F) {
            this.motionX = -3.0F;
        }

        if (this.motionZ < (double)-3.0F) {
            this.motionZ = -3.0F;
        }

        Calendar calendar = this.worldObj.getCurrentDate();
        if (!this.isDead && calendar.get(Calendar.MONTH) + 1 == 3 && calendar.get(Calendar.DATE) == 1) {
            this.motionY += this.rand.nextDouble();
            this.noClip = true;
            this.rotationYawHead += 20.0F;
            this.rotationPitch += 10.0F;
        }

        if (!this.getWaiting() && this.ticksExisted % 40 == 0 && this.getTitanStatus() != EnumTitanStatus.UTILITY && this.getTitanStatus() != EnumTitanStatus.PRIMITIVE && calendar.get(Calendar.MONTH) + 1 == 10) {
            calendar.get(Calendar.DATE);
            calendar.get(Calendar.DATE);
            this.worldObj.setWorldTime(13000L);
        }

        if (this.getAttackTarget() != null) {
            if (!this.getAttackTarget().isEntityAlive() || this.getAttackTarget().posY > (double)256.0F || this.getAttackTarget().posY < (double)-45.0F) {
                this.setAttackTarget(null);
            }

            if (TitanConfig.isAntiCheat && this.getAttackTarget() instanceof EntityLiving && !(this.getAttackTarget() instanceof IMinion) && !(this.getAttackTarget() instanceof EntityTitanSpirit) && !(this.getAttackTarget() instanceof EntityTitan) && !(this.getAttackTarget() instanceof EntityPlayer) && this.getAttackTarget().getMaxHealth() > 1.0E9F) {
                if (this.isClient()) {
                    this.getAttackTarget().playSound("random.explode", 2.0F, 1.0F + this.rand.nextFloat());
                }

                this.damageBypassEntity(this.getAttackTarget(), (new DamageSource("infinity")).setDamageBypassesArmor().setDamageAllowedInCreativeMode().setDamageIsAbsolute(), this.getAttackTarget().getHealth() / 2.0F);
                if (this.getAttackTarget().getHealth() <= 1.0F) {
                    List<?> list11 = this.worldObj.getEntitiesWithinAABBExcludingEntity(this.getAttackTarget(), this.getAttackTarget().boundingBox.expand(7.0F, 7.0F, 7.0F));
                    if (list11 != null && !list11.isEmpty()) {
                        for (Object o : list11) {
                            Entity entity = (Entity) o;
                            if (entity instanceof EntityLivingBase && this.isClient()) {
                                ((EntityLivingBase) entity).addPotionEffect(new PotionEffect(ClientProxy.electricJudgment.id, Integer.MAX_VALUE, 9));
                            }
                        }
                    }

                    this.worldObj.createExplosion(this, this.getAttackTarget().posX, this.getAttackTarget().posY, this.getAttackTarget().posZ, 14.0F, false);
                    this.getAttackTarget().setDead();
                }
            }

            if (TitanConfig.isAntiCheat && this.isServer() && this.getAttackTarget() instanceof EntityPlayer && ((EntityPlayer) this.getAttackTarget()).capabilities.disableDamage && !((EntityPlayer) this.getAttackTarget()).capabilities.isCreativeMode) {
                MinecraftServer.getServer().getConfigurationManager().func_152612_a(this.getAttackTarget().getCommandSenderName()).playerNetServerHandler.kickPlayerFromServer(this.getCommandSenderName() + " has detected you not taking normal damage out of creative, and kicked you for it.");
            }
        }

        if (this.ridingEntity != null) {
            this.renderYawOffset = this.rotationYaw = this.ridingEntity.rotationYaw;
        }

        if (this.getAnimID() == 0) {
            this.setAnimTick(0);
        } else {
            this.renderYawOffset = this.rotationYaw = this.rotationYawHead;
        }

        if (this.getWaiting()) {
            this.motionX = 0.0F;
            this.motionZ = 0.0F;
            if (this.motionY > (double)0.0F) {
                this.motionY = 0.0F;
            }
        }

        if (this.isServer() && this.getAnimID() == 0 && this.getAttackTarget() != null && this.shouldMove() && !(this instanceof EntityGhastTitan)) {
            this.moveTitanToPoint(this.getAttackTarget().posX, this.getAttackTarget().posZ, false);
        }

        if (this.deathTime == 1) {
            this.playSound(this.getDeathSound(), this.getSoundVolume(), this.getSoundPitch());
        }

        if (this.getTitanHealth() <= 0.0F) {
            if (this.getWaiting() && this.getAnimID() == 13) {
                this.setTitanHealth(this.getTitanMaxHealthD());
            } else {
                this.onTitanDeathUpdate();
            }
        }

        if (TheTitans.TitansFFAMode && this.ridingEntity != null) {
            this.ridingEntity = null;
        }

        if (this.getAnimID() < 0) {
            this.setAnimID(0);
        }

        if (this.getTitanHealth() > 0.0F) {
            this.dataWatcher.updateObject(6, MathHelper.clamp_float(this.getTitanHealth(), 0.0F, this.getTitanMaxHealth()));
            this.deathTicks = 0;
            if (this.getAnimID() == 10) {
                this.setAnimID(0);
            }
        }

        if (this.posY > (double)300.0F) {
            this.motionY = 0.0F;
            this.setPosition(this.posX + (double)(this.rand.nextFloat() * 32.0F - 16.0F), 60.0F, this.posZ + (double)(this.rand.nextFloat() * 32.0F - 16.0F));
        }

        if (this.posY <= (double)0.0F) {
            this.setPosition(this.posX, 0.0F, this.posZ);
            this.onGround = true;
            this.isAirBorne = false;
            this.fallDistance = 0.0F;
            if (this.motionY < (double)0.0F) {
                this.motionY = 0.0F;
            }
        }

        for(int u = 0; u < this.minionCount.length; ++u) {
            if (this.minionCount[u] < 0) {
                this.minionCount[u] = 0;
            }
        }

        if (this.getHealth() <= 0.0F && this.motionY > (double)0.0F) {
            this.motionY = 0.0F;
        }

        if (this.getAnimTick() < 0) {
            this.setAnimTick(0);
        }

        this.isInWeb = false;
        this.lastDamage = (float)Integer.MAX_VALUE;
        this.stepHeight = this.height / 2.0F;
        this.updateArmSwingProgress();
        this.ignoreFrustumCheck = true;
        if (this.getAttackTarget() != null && this.getAnimID() == 0) {
            this.getLookHelper().setLookPositionWithEntity(this.getAttackTarget(), 64.0F / this.getTitanSizeMultiplier(), (float)this.getVerticalFaceSpeed());
        }

        for(int u = 0; u < 30; ++u) {
            if (this.ticksExisted % 10 == 0 && this.motionX != (double)0.0F && this.motionZ != (double)0.0F && this.onGround) {
                int i = MathHelper.floor_double(this.posX + (this.rand.nextDouble() * (double)this.width - (double)(this.width / 2.0F)));
                int j = MathHelper.floor_double(this.posY - (double)0.2F);
                int k = MathHelper.floor_double(this.posZ + (this.rand.nextDouble() * (double)this.width - (double)(this.width / 2.0F)));
                Block block = this.worldObj.getBlock(i, j, k);
                if (block.getMaterial() != Material.air) {
                    this.worldObj.spawnParticle("blockcrack_" + Block.getIdFromBlock(block) + "_" + this.worldObj.getBlockMetadata(i, j, k), this.posX + ((double)this.rand.nextFloat() - (double)0.5F) * (double)this.width, this.boundingBox.minY + 0.1, this.posZ + ((double)this.rand.nextFloat() - (double)0.5F) * (double)this.width, (double)4.0F * ((double)this.rand.nextFloat() - (double)0.5F), 0.5F, ((double)this.rand.nextFloat() - (double)0.5F) * (double)4.0F);
                }
            }
        }

        super.setHealth(this.getTitanHealth());
        super.onLivingUpdate();
        if (this.getAttackTarget() != null && this.getAnimID() == 0 && this.ticksExisted % 30 == 0 && this.canAttack()) {
            double d0 = this.getDistanceToEntity(this.getAttackTarget());
            if (d0 < this.getMeleeRange()) {
                this.swingItem();
                this.getLookHelper().setLookPositionWithEntity(this.getAttackTarget(), 5.0F, (float)this.getVerticalFaceSpeed());
                this.renderYawOffset = this.rotationYaw = this.rotationYawHead;
                this.attackEntityAsMob(this.getAttackTarget());
            }
        }

        if (this.getAttackTarget() != null && this.getAttackTarget() == this.ridingEntity || this.getAttackTarget() != null && this.getAttackTarget() == this.riddenByEntity) {
            this.setAttackTarget(null);
        }

        if (this.isClient() && this.ticksExisted % 2 == 0 && this.deathTicks < this.getThreashHold() && !(this instanceof EntityWitherzilla)) {
            for(int i = 0; i < this.getParticleCount(); ++i) {
                if (this.shouldParticlesBeUpward) {
                    this.worldObj.spawnParticle(this.getParticles(), this.posX + (this.rand.nextDouble() - (double)0.5F) * (double)this.width, this.posY + this.rand.nextDouble() * (double)this.height, this.posZ + (this.rand.nextDouble() - (double)0.5F) * (double)this.width, 0.0F, 0.25F, 0.0F);
                } else {
                    this.worldObj.spawnParticle(this.getParticles(), this.posX + (this.rand.nextDouble() - (double)0.5F) * (double)this.width, this.posY + this.rand.nextDouble() * (double)this.height, this.posZ + (this.rand.nextDouble() - (double)0.5F) * (double)this.width, 0.0F, 0.0F, 0.0F);
                }
            }

            if (TheTitans.isDifficulty(TheTitans.getDifficulty(this.worldObj), 5, 7) && this.ticksExisted % 2 == 0 && this.rand.nextInt(5) == 0) {
                for(int i = 0; i < 5; ++i) {
                    this.worldObj.spawnParticle("largeexplode", this.posX + (this.rand.nextDouble() - (double)0.5F) * (double)this.width, this.posY, this.posZ + (this.rand.nextDouble() - (double)0.5F) * (double)this.width, 0.0F, 0.0F, 0.0F);
                }
            }

            if (TheTitans.isDifficulty(TheTitans.getDifficulty(this.worldObj), 6, 7) && this.ticksExisted % 2 == 0 && this.rand.nextInt(20) == 0) {
                for(int i = 0; i < 5; ++i) {
                    this.worldObj.spawnParticle("largeexplode", this.posX + (this.rand.nextDouble() - (double)0.5F) * (double)this.width, this.posY + this.rand.nextDouble() * (double)this.height, this.posZ + (this.rand.nextDouble() - (double)0.5F) * (double)this.width, 0.0F, 0.0F, 0.0F);
                    this.worldObj.spawnParticle("flame", this.posX + (this.rand.nextDouble() - (double)0.5F) * (double)this.width, this.posY + this.rand.nextDouble() * (double)this.height, this.posZ + (this.rand.nextDouble() - (double)0.5F) * (double)this.width, 0.0F, 0.0F, 0.0F);
                    this.worldObj.spawnParticle("flame", this.posX + (this.rand.nextDouble() - (double)0.5F) * (double)this.width, this.posY + this.rand.nextDouble() * (double)this.height, this.posZ + (this.rand.nextDouble() - (double)0.5F) * (double)this.width, 0.0F, 0.0F, 0.0F);
                    this.worldObj.spawnParticle("lava", this.posX + (this.rand.nextDouble() - (double)0.5F) * (double)this.width, this.posY + this.rand.nextDouble() * (double)this.height, this.posZ + (this.rand.nextDouble() - (double)0.5F) * (double)this.width, 0.0F, 0.0F, 0.0F);
                    this.worldObj.spawnParticle("largesmoke", this.posX + (this.rand.nextDouble() - (double)0.5F) * (double)this.width, this.posY + this.rand.nextDouble() * (double)this.height, this.posZ + (this.rand.nextDouble() - (double)0.5F) * (double)this.width, 0.0F, 0.0F, 0.0F);
                    this.worldObj.spawnParticle("smoke", this.posX + (this.rand.nextDouble() - (double)0.5F) * (double)this.width, this.posY + this.rand.nextDouble() * (double)this.height, this.posZ + (this.rand.nextDouble() - (double)0.5F) * (double)this.width, 0.0F, 0.0F, 0.0F);
                }
            }
        }

    }

    protected void onDeathUpdate() {
    }

    protected void onTitanDeathUpdate() {
        if (this instanceof EntitySnowGolemTitan || this instanceof EntitySlimeTitan) {
            ++this.deathTime;
            this.destroyBlocksInAABB(this.boundingBox);
            if (this.deathTime == 20) {
                this.setDead();

                for(int i = 0; i < 20; ++i) {
                    double d2 = this.rand.nextGaussian() * 0.02;
                    double d0 = this.rand.nextGaussian() * 0.02;
                    double d1 = this.rand.nextGaussian() * 0.02;
                    this.worldObj.spawnParticle("largeexplode", this.posX + (double)(this.rand.nextFloat() * this.width * 2.0F) - (double)this.width, this.posY + (double)(this.rand.nextFloat() * this.height), this.posZ + (double)(this.rand.nextFloat() * this.width * 2.0F) - (double)this.width, d2, d0, d1);
                }
            }
        }

        this.dataWatcher.updateObject(6, MathHelper.clamp_float(this.getTitanHealth(), 0.0F, this.getTitanMaxHealth()));
        if (this.getTitanHealth() <= 0.0F) {
            ++this.deathTicks;
        } else {
            this.deathTicks = 0;
        }

        if (this.deathTicks == 1 && this.isServer()) {
            this.playSound(this.getDeathSound(), this.getSoundVolume(), this.getSoundPitch());
            ArrayList<?> listp = Lists.newArrayList(this.worldObj.playerEntities);
            if (!listp.isEmpty()) {
                for (Object o : listp) {
                    Entity entity = (Entity) o;
                    if (entity != null && entity instanceof EntityPlayer && this.getAchievement() != null) {
                        ((EntityPlayer) entity).triggerAchievement(this.getAchievement());
                    }
                }
            }
        }

        this.motionX *= 0.0F;
        this.motionZ *= 0.0F;
        this.setAttackTarget(null);
        if (this.isClient()) {
            this.performHurtAnimation();
            this.spawnExplosionParticle();
        }

        if (this.getTitanSizeMultiplier() <= 1.0F) {
            this.setDead();
        }

    }

    protected void onMinionUpdate() {
        if (this.isServer() && this.getMinion() != null && !this.getWaiting() && this.getAnimID() != 13 && !(this.worldObj.provider instanceof WorldProviderVoid) && (TitanConfig.minionLimit < 0 || TitanConfig.minionLimit > this.minionCount[0] + this.minionCount[1] + this.minionCount[2] + this.minionCount[3] + this.minionCount[4] + this.minionCount[5] + this.minionCount[6] + this.minionCount[7] + this.minionCount[8] + this.minionCount[9]) && this.getTitanHealth() > 0.0F && this.worldObj.difficultySetting != EnumDifficulty.PEACEFUL) {
            if (this.getSpecialMinion() != null && this.minionCount[9] < this.getSpecialMinionCap() && this.rand.nextInt(this.getMinionSpawnRate() * 100) == 0) {
                this.spawnMinion(this.getSpecialMinion(), 9);
            }

            if (this.minionCount[0] < this.getMinionCap() && this.rand.nextInt(this.getMinionSpawnRate()) == 0) {
                this.spawnMinion(this.getMinion(), 0);
            }

            if (this.minionCount[1] < this.getPriestCap() && this.rand.nextInt(this.getMinionSpawnRate() * 2) == 0) {
                this.spawnMinion(this.getMinion(), 1);
            }

            if (this.minionCount[2] < this.getZealotCap() && this.rand.nextInt(this.getMinionSpawnRate() * 5) == 0) {
                this.spawnMinion(this.getMinion(), 2);
            }

            if (this.minionCount[3] < this.getBishopCap() && this.rand.nextInt(this.getMinionSpawnRate() * 10) == 0) {
                this.spawnMinion(this.getMinion(), 3);
            }

            if (this.minionCount[4] < this.getTemplarCap() && this.rand.nextInt(this.getMinionSpawnRate() * 20) == 0) {
                this.spawnMinion(this.getMinion(), 4);
            }

            if (this.minionCount[5] < this.getGuardianCap() && this.rand.nextInt(this.getMinionSpawnRate() * 50) == 0) {
                this.spawnMinion(this.getMinion(), 5);
            }

            if (this.minionCount[6] < this.getArbitratorCap() && this.rand.nextInt(this.getMinionSpawnRate() * 100) == 0) {
                this.spawnMinion(this.getMinion(), 6);
            }

            if (this.minionCount[7] < this.getGrandMasterCap() && this.rand.nextInt(this.getMinionSpawnRate() * 200) == 0) {
                this.spawnMinion(this.getMinion(), 7);
            }

            if (this.minionCount[8] < this.getLordCap() && this.rand.nextInt(this.getMinionSpawnRate() * 500) == 0) {
                this.spawnMinion(this.getMinion(), 8);
            }
        }

    }

    protected void onHitboxUpdate() {
        if (this.isEntityAlive() && this.ticksExisted > 5) {
            if (!this.partArray.isEmpty()) {
                for(EntityTitanPart part : this.partArray) {
                    this.collideWithProjectiles(part.boundingBox);
                    this.collideWithEntities(part, this.worldObj.getEntitiesWithinAABBExcludingEntity(this, part.boundingBox.expand(0.1, 0.0F, 0.1)));
                    if (this.ticksExisted % 10 == 0 && this.motionX != (double)0.0F && this.motionY != (double)0.0F && this.motionZ != (double)0.0F) {
                        this.destroyBlocksInAABB(part.boundingBox);
                    }

                    if (part.shouldCrush()) {
                        this.onCrushingEntity(part.boundingBox);
                    }
                }
            } else {
                this.collideWithProjectiles(this.boundingBox);
                this.onCrushingEntity(this.boundingBox);
            }
        }

    }

    protected void onAnimationUpdate() {
    }

    protected void updateAITasks() {
        List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox);
        if (list != null && !list.isEmpty()) {
            for (Object o : list) {
                this.applyEntityCollision((Entity) o);
            }
        }

        if (this.getRegen() > (double)0.0F && this.hurtResistantTime <= 10 && this.isEntityAlive()) {
            this.heal(this.getRegen());
        }

        super.updateAITasks();
    }

    protected void onCrushingEntity(AxisAlignedBB boundingBox) {
        List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, boundingBox.expand(0.1, 0.1, 0.1));
        if (list != null && !list.isEmpty()) {
            for (Object o : list) {
                Entity entity = (Entity) o;
                if (entity instanceof EntityLivingBase && this.canAttackClass(entity.getClass()) && entity.onGround && !(entity instanceof EntityTitan)) {
                    entity.attackEntityFrom(DamageSourceExtra.causeSquishingDamage(this), (float) this.getAttackValue(1.0F));
                }
            }
        }

    }

    public Entity[] getArray() {
        return (Entity[])this.partArray.toArray();
    }

    public void moveEntity(double p_70091_1_, double p_70091_3_, double p_70091_5_) {
        if (this.noClip) {
            this.boundingBox.offset(p_70091_1_, p_70091_3_, p_70091_5_);
            this.posX = (this.boundingBox.minX + this.boundingBox.maxX) / (double)2.0F;
            this.posY = this.boundingBox.minY + (double)this.yOffset - (double)this.ySize;
            this.posZ = (this.boundingBox.minZ + this.boundingBox.maxZ) / (double)2.0F;
        } else {
            this.worldObj.theProfiler.startSection("move");
            this.ySize *= 0.4F;
            double d3 = this.posX;
            double d4 = this.posY;
            double d5 = this.posZ;
            double d6 = p_70091_1_;
            double d7 = p_70091_3_;
            double d8 = p_70091_5_;
            AxisAlignedBB axisalignedbb = this.boundingBox.copy();
            List<?> list = this.worldObj.getCollidingBoundingBoxes(this, this.boundingBox.addCoord(p_70091_1_, p_70091_3_, p_70091_5_));

            for (Object o2 : list) {
                p_70091_3_ = ((AxisAlignedBB) o2).calculateYOffset(this.boundingBox, p_70091_3_);
            }

            this.boundingBox.offset(0.0F, p_70091_3_, 0.0F);
            if (!this.field_70135_K && d7 != p_70091_3_) {
                p_70091_5_ = 0.0F;
                p_70091_3_ = 0.0F;
                p_70091_1_ = 0.0F;
            }

            boolean flag1 = this.onGround || d7 != p_70091_3_ && d7 < (double)0.0F;

            for (Object o1 : list) {
                p_70091_1_ = ((AxisAlignedBB) o1).calculateXOffset(this.boundingBox, p_70091_1_);
            }

            this.boundingBox.offset(p_70091_1_, 0.0F, 0.0F);
            if (!this.field_70135_K && d6 != p_70091_1_) {
                p_70091_5_ = 0.0F;
                p_70091_3_ = 0.0F;
                p_70091_1_ = 0.0F;
            }

            for (Object element : list) {
                p_70091_5_ = ((AxisAlignedBB) element).calculateZOffset(this.boundingBox, p_70091_5_);
            }

            this.boundingBox.offset(0.0F, 0.0F, p_70091_5_);
            if (!this.field_70135_K && d8 != p_70091_5_) {
                p_70091_5_ = 0.0F;
                p_70091_3_ = 0.0F;
                p_70091_1_ = 0.0F;
            }

            if (this.stepHeight > 0.0F && flag1 && this.ySize < 0.05F && (d6 != p_70091_1_ || d8 != p_70091_5_)) {
                double d12 = p_70091_1_;
                double d10 = p_70091_3_;
                double d11 = p_70091_5_;
                p_70091_1_ = d6;
                p_70091_3_ = this.stepHeight;
                p_70091_5_ = d8;
                AxisAlignedBB axisalignedbb1 = this.boundingBox.copy();
                this.boundingBox.setBB(axisalignedbb);
                list = this.worldObj.getCollidingBoundingBoxes(this, this.boundingBox.addCoord(d6, p_70091_3_, d8));

                for (Object item : list) {
                    p_70091_3_ = ((AxisAlignedBB) item).calculateYOffset(this.boundingBox, p_70091_3_);
                }

                this.boundingBox.offset(0.0F, p_70091_3_, 0.0F);
                if (!this.field_70135_K && d7 != p_70091_3_) {
                    p_70091_5_ = 0.0F;
                    p_70091_3_ = 0.0F;
                    p_70091_1_ = 0.0F;
                }

                for (Object value : list) {
                    p_70091_1_ = ((AxisAlignedBB) value).calculateXOffset(this.boundingBox, p_70091_1_);
                }

                this.boundingBox.offset(p_70091_1_, 0.0F, 0.0F);
                if (!this.field_70135_K && d6 != p_70091_1_) {
                    p_70091_5_ = 0.0F;
                    p_70091_3_ = 0.0F;
                    p_70091_1_ = 0.0F;
                }

                for (Object object : list) {
                    p_70091_5_ = ((AxisAlignedBB) object).calculateZOffset(this.boundingBox, p_70091_5_);
                }

                this.boundingBox.offset(0.0F, 0.0F, p_70091_5_);
                if (!this.field_70135_K && d8 != p_70091_5_) {
                    p_70091_5_ = 0.0F;
                    p_70091_3_ = 0.0F;
                    p_70091_1_ = 0.0F;
                }

                if (!this.field_70135_K && d7 != p_70091_3_) {
                    p_70091_5_ = 0.0F;
                    p_70091_3_ = 0.0F;
                    p_70091_1_ = 0.0F;
                } else {
                    p_70091_3_ = -this.stepHeight;

                    for (Object o : list) {
                        p_70091_3_ = ((AxisAlignedBB) o).calculateYOffset(this.boundingBox, p_70091_3_);
                    }

                    this.boundingBox.offset(0.0F, p_70091_3_, 0.0F);
                }

                if (d12 * d12 + d11 * d11 >= p_70091_1_ * p_70091_1_ + p_70091_5_ * p_70091_5_) {
                    p_70091_1_ = d12;
                    p_70091_3_ = d10;
                    p_70091_5_ = d11;
                    this.boundingBox.setBB(axisalignedbb1);
                }
            }

            this.worldObj.theProfiler.endSection();
            this.worldObj.theProfiler.startSection("rest");
            this.posX = (this.boundingBox.minX + this.boundingBox.maxX) / (double)2.0F;
            this.posY = this.boundingBox.minY + (double)this.yOffset - (double)this.ySize;
            this.posZ = (this.boundingBox.minZ + this.boundingBox.maxZ) / (double)2.0F;
            this.isCollidedHorizontally = d6 != p_70091_1_ || d8 != p_70091_5_;
            this.isCollidedVertically = d7 != p_70091_3_;
            this.onGround = d7 != p_70091_3_ && d7 < (double)0.0F || this.posY <= (double)0.0F;
            this.isCollided = this.isCollidedHorizontally || this.isCollidedVertically;
            this.updateFallState(p_70091_3_, this.onGround);
            if (d6 != p_70091_1_) {
                this.motionX = 0.0F;
            }

            if (d7 != p_70091_3_) {
                this.motionY = 0.0F;
            }

            if (d8 != p_70091_5_) {
                this.motionZ = 0.0F;
            }

            double d12 = this.posX - d3;
            double d10 = this.posY - d4;
            double d11 = this.posZ - d5;
            if (this.ridingEntity == null && this.onGround) {
                int j1 = MathHelper.floor_double(this.posX);
                int k = MathHelper.floor_double(this.posY - (double)0.5F - (double)this.yOffset);
                int l = MathHelper.floor_double(this.posZ);
                Block block = this.worldObj.getBlock(j1, k, l);
                int i1 = this.worldObj.getBlock(j1, k - 1, l).getRenderType();
                if (i1 == 11 || i1 == 32 || i1 == 21) {
                    block = this.worldObj.getBlock(j1, k - 1, l);
                }

                if (block != Blocks.ladder) {
                    d10 = 0.0F;
                }

                this.distanceWalkedModified = (float)((double)this.distanceWalkedModified + (double)MathHelper.sqrt_double(d12 * d12 + d11 * d11) * 0.4);
                this.distanceWalkedOnStepModified = (float)((double)this.distanceWalkedOnStepModified + (double)MathHelper.sqrt_double(d12 * d12 + d10 * d10 + d11 * d11) * 0.4);
                if (this.distanceWalkedOnStepModified > (float)this.nextStepDistanceTitan) {
                    this.nextStepDistanceTitan = (int)this.distanceWalkedOnStepModified + this.getFootStepModifer();
                    this.func_145780_a(j1, k, l, block);
                    block.onEntityWalking(this.worldObj, j1, k, l, this);
                }
            } else {
                this.nextStepDistanceTitan = this.getFootStepModifer();
                this.distanceWalkedModified = 0.0F;
                this.distanceWalkedOnStepModified = 0.0F;
                this.footID = 0;
            }

            try {
                this.func_145775_I();
            } catch (Throwable throwable) {
                CrashReport crashreport = CrashReport.makeCrashReport(throwable, "Checking entity block collision");
                CrashReportCategory crashreportcategory = crashreport.makeCategory("Entity being checked for collision");
                this.addEntityCrashInfo(crashreportcategory);
                throw new ReportedException(crashreport);
            }

            this.worldObj.theProfiler.endSection();
        }

    }

    public int getFootStepModifer() {
        return 1 + (int)this.getTitanSizeMultiplier() / 8;
    }

    public float getDistanceToEntity(Entity p_70032_1_) {
        float f = (float)(this.posX - p_70032_1_.posX);
        float f1 = (float)(this.posY + (double)(this.rand.nextFloat() * this.height) - p_70032_1_.posY);
        float f2 = (float)(this.posZ - p_70032_1_.posZ);
        return MathHelper.sqrt_float(f * f + f1 * f1 + f2 * f2);
    }

    protected void collideWithNearbyEntities() {
        List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(0.1, 0.1, 0.1));
        if (list != null && !list.isEmpty() && !this.getWaiting() && this.getAnimID() != 13) {
            for (Object o : list) {
                Entity entity = (Entity) o;
                if (this.isEntityAlive() && entity.isEntityAlive() && (entity.canBePushed() || entity instanceof EntityTitan || entity instanceof EntityThrowable && ((EntityThrowable) entity).getThrower() != this || entity instanceof EntityFireball && ((EntityFireball) entity).shootingEntity != this) && entity.height > 6.0F && !(entity instanceof EntityPlayer)) {
                    this.collideWithEntity(entity);
                }
            }
        }

    }

    public void applyEntityCollision(Entity p_70108_1_) {
        if (this.canAttackClass(p_70108_1_.getClass()) && !this.getWaiting() && this.getAnimID() != 13 && !(p_70108_1_ instanceof EntitySkeletonTitanGiantArrow) && !(p_70108_1_ instanceof EntityHarcadiumArrow) && !(p_70108_1_ instanceof EntityFireball) && !(p_70108_1_ instanceof EntityThrowable) && !(p_70108_1_ instanceof EntityTitanPart) && this.isEntityAlive() && p_70108_1_.riddenByEntity != this && p_70108_1_.ridingEntity != this) {
            double d0 = p_70108_1_.posX - this.posX;
            double d1 = p_70108_1_.posZ - this.posZ;
            double d2 = MathHelper.abs_max(d0, d1);
            if (d2 >= (double)0.01F) {
                d2 = MathHelper.sqrt_double(d2);
                d0 /= d2;
                d1 /= d2;
                double d3 = (double)1.0F / d2;
                if (d3 > (double)1.0F) {
                    d3 = 1.0F;
                }

                d0 *= d3;
                d1 *= d3;
                d0 *= 0.25F;
                d1 *= 0.25F;
                d0 *= 1.0F - this.entityCollisionReduction;
                d1 *= 1.0F - this.entityCollisionReduction;
                if (p_70108_1_.height >= 6.0F || p_70108_1_ instanceof EntityTitan) {
                    this.addTitanVelocity(-d0, 0.0F, -d1);
                }

                d0 *= 4.0F;
                d1 *= 4.0F;
                p_70108_1_.addVelocity(d0, 0.75F, d1);
            }
        }

    }

    public Vec3 getLook(float p_70676_1_) {
        if (p_70676_1_ == 1.0F) {
            float f1 = MathHelper.cos(-this.rotationYawHead * ((float)Math.PI / 180F) - (float)Math.PI);
            float f2 = MathHelper.sin(-this.rotationYawHead * ((float)Math.PI / 180F) - (float)Math.PI);
            float f3 = -MathHelper.cos(-this.rotationPitch * ((float)Math.PI / 180F));
            float f4 = MathHelper.sin(-this.rotationPitch * ((float)Math.PI / 180F));
            return Vec3.createVectorHelper(f2 * f3, f4, f1 * f3);
        } else {
            float f1 = this.prevRotationPitch + (this.rotationPitch - this.prevRotationPitch) * p_70676_1_;
            float f2 = this.prevRotationYawHead + (this.rotationYawHead - this.prevRotationYawHead) * p_70676_1_;
            float f3 = MathHelper.cos(-f2 * ((float)Math.PI / 180F) - (float)Math.PI);
            float f4 = MathHelper.sin(-f2 * ((float)Math.PI / 180F) - (float)Math.PI);
            float f5 = -MathHelper.cos(-f1 * ((float)Math.PI / 180F));
            float f6 = MathHelper.sin(-f1 * ((float)Math.PI / 180F));
            return Vec3.createVectorHelper(f4 * f5, f6, f3 * f5);
        }
    }

    public void heal(float p_70691_1_) {
        this.heal((double)p_70691_1_);
    }

    protected void damageEntity(DamageSource source, float damage) {
        if (!this.isEntityInvulnerable()) {
            if (damage <= 500.0F) {
                return;
            }

            if (source.getEntity() instanceof EntityPlayer && !this.canBeHurtByPlayer() && !source.damageType.equals("playerwithgodpower")) {
                damage *= 0.25F;
            }

            if (this.isArmored()) {
                damage *= 0.25F;
            }

            damage = this.applyArmorCalculations(source, damage);
            damage = this.applyPotionDamageCalculations(source, damage);
            damage = ForgeHooks.onLivingHurt(this, source, damage);
            if (damage > 0.0F) {
                this.hurt(damage);
                this.func_110142_aN().func_94547_a(source, this.getTitanHealth(), damage);
                this.setAbsorptionAmount(this.getAbsorptionAmount() - damage);
            }
        }

    }

    @SideOnly(Side.CLIENT)
    public void handleHealthUpdate(byte p_70103_1_) {
        if (p_70103_1_ == 2) {
            this.hurtResistantTime = this.maxHurtResistantTime;
            this.hurtTime = this.maxHurtTime = 10;
            this.attackedAtYaw = 0.0F;
            this.playSound(this.getHurtSound(), this.getSoundVolume(), (this.rand.nextFloat() - this.rand.nextFloat()) * 0.2F + 1.0F);
            this.attackEntityFrom(DamageSource.generic, 0.0F);
        }

    }

    public void setDead() {
        if (this.isClient()) {
            super.setDead();
        }

        if (this.deathTicks > 0 || this.getTitanStatus() == EnumTitanStatus.PRIMITIVE || this.getTitanHealthD() <= (double)0.0F) {
            this.inactDeathAction();
            ArrayList<?> listp = Lists.newArrayList(this.worldObj.playerEntities);
            if (!listp.isEmpty() && this.isServer() && !this.isSouless()) {
                for (Object o : listp) {
                    EntityPlayer player = (EntityPlayer) o;
                    if (player != null) {
                        this.playLivingSound();
                        player.addChatMessage(new ChatComponentText(this.getCommandSenderName() + ": I will return, " + player.getCommandSenderName()));
                    }
                }
            }

            super.setDead();
        }

    }

    protected void inactDeathAction() {
        this.worldObj.newExplosion(this, this.posX, this.posY + (double)3.0F, this.posZ, 0.0F, false, false);
        if (this.isServer() && this.worldObj.getGameRules().getGameRuleBooleanValue("doMobLoot")) {
            this.dropFewItems(true, 0);
            this.dropEquipment(true, 0);
            this.dropRareDrop(1);
        }

    }

    protected void applyEntityAI() {
    }

    public boolean isAIEnabled() {
        return true;
    }

    public void setAttackTarget(EntityLivingBase p_70624_1_) {
        ForgeHooks.onLivingSetAttackTarget(this, p_70624_1_);
        if (p_70624_1_ != null && !TheTitans.isADudEntity(p_70624_1_) && !this.getWaiting() && this.getAnimID() != 13 && p_70624_1_.posY < (double) 256.0F && p_70624_1_.isEntityAlive() && p_70624_1_ != this.ridingEntity && p_70624_1_ != this.riddenByEntity) {
            super.setAttackTarget(p_70624_1_);
            if (TitanConfig.isAntiCheat && this.isServer() && p_70624_1_ instanceof EntityPlayer && p_70624_1_.ticksExisted > 100 && !((EntityPlayer) p_70624_1_).inventory.hasItem(TitanItems.ultimaBlade) && !((EntityPlayer) p_70624_1_).getGameProfile().getId().toString().equals("90f155bc-a9de-4f94-afaa-33f53290cde1") && p_70624_1_.isEntityAlive() && p_70624_1_.hurtResistantTime <= 10) {
                if (this.worldObj.difficultySetting == EnumDifficulty.PEACEFUL) {
                    MinecraftServer.getServer().func_147139_a(EnumDifficulty.EASY);
                }

                if (!p_70624_1_.attackEntityFrom((new DamageSource("other")).setDamageBypassesArmor().setDamageIsAbsolute().setDamageAllowedInCreativeMode(), 1.0F)) {
                    ((EntityPlayer)p_70624_1_).inventory.dropAllItems();
                    p_70624_1_.setHealth(0.0F);
                    MinecraftServer.getServer().getConfigurationManager().func_152612_a(p_70624_1_.getCommandSenderName()).playerNetServerHandler.kickPlayerFromServer(this.getCommandSenderName() + " has kicked you for cheating.");
                }
            }
        } else if (p_70624_1_ instanceof EntityTitan && (this.worldObj.provider instanceof WorldProviderVoid || ((EntityTitan)p_70624_1_).getWaiting() || ((EntityTitan)p_70624_1_).getAnimID() == 13) && !(p_70624_1_ instanceof EntityWitherzilla)) {
            super.setAttackTarget(null);
        } else {
            super.setAttackTarget(null);
        }

    }

    protected void titanFly(float width, float height, double yoffset) {
        if (this.getAttackTarget() != null && (double)this.getDistanceToEntity(this.getAttackTarget()) > this.getMeleeRange() + (!this.getAttackTarget().onGround ? (double)64.0F : (double)150.0F) + (this.meleeTitan ? (double)0.0F : (double)100.0F)) {
            if (this.posY <= this.getAttackTarget().posY + (double)12.0F && this.posY < (double)256.0F - (double)height) {
                this.motionY += 0.9 - this.motionY;
                if (this.motionY < (double)0.0F) {
                    this.motionY = 0.0F;
                }
            }

            this.motionY *= 0.6;
        }

        if (!this.onGround) {
            this.fallDistance *= 0.0F;
            this.isFlying = true;
            float f = (this.rand.nextFloat() - 0.5F) * width;
            float f1 = (this.rand.nextFloat() - 0.5F) * height;
            float f2 = (this.rand.nextFloat() - 0.5F) * width;
            this.worldObj.spawnParticle("hugeexplosion", this.posX + (double)f, this.posY + yoffset + (double)f1, this.posZ + (double)f2, 0.0F, 0.0F, 0.0F);
        }

    }

    protected void jumpAtEntity(EntityLivingBase e) {
        ++this.motionY;
        ++this.posY;
        double d1 = e.posX - this.posX;
        double d2 = e.posZ - this.posZ;
        float d = (float)Math.atan2(d2, d1);
        this.rotationYaw = (float)((double)d * (double)180.0F / Math.PI) - 90.0F;
        d1 = Math.sqrt(d1 * d1 + d2 * d2);
        this.motionX += d1 * 0.05 * Math.cos(d);
        this.motionZ += d1 * 0.05 * Math.sin(d);
        this.isAirBorne = true;
    }

    public void mountEntity(Entity p_70078_1_) {
        if (p_70078_1_ instanceof EntityLivingBase) {
            super.mountEntity(p_70078_1_);
        }

    }

    public int getMinionCap() {
        int multi = 2;
        if (this.worldObj.difficultySetting == EnumDifficulty.EASY) {
            --multi;
        }

        if (this.worldObj.difficultySetting == EnumDifficulty.HARD) {
            ++multi;
        }

        return 32 * multi;
    }

    public int getPriestCap() {
        int multi = 2;
        if (this.worldObj.difficultySetting == EnumDifficulty.EASY) {
            --multi;
        }

        if (this.worldObj.difficultySetting == EnumDifficulty.HARD) {
            ++multi;
        }

        return 16 * multi;
    }

    public int getZealotCap() {
        int multi = 2;
        if (this.worldObj.difficultySetting == EnumDifficulty.EASY) {
            --multi;
        }

        if (this.worldObj.difficultySetting == EnumDifficulty.HARD) {
            ++multi;
        }

        return 8 * multi;
    }

    public int getBishopCap() {
        int multi = 2;
        if (this.worldObj.difficultySetting == EnumDifficulty.EASY) {
            --multi;
        }

        if (this.worldObj.difficultySetting == EnumDifficulty.HARD) {
            ++multi;
        }

        return 4 * multi;
    }

    public int getTemplarCap() {
        int multi = 2;
        if (this.worldObj.difficultySetting == EnumDifficulty.EASY) {
            --multi;
        }

        if (this.worldObj.difficultySetting == EnumDifficulty.HARD) {
            ++multi;
        }

        return 2 * multi;
    }

    public int getGuardianCap() {
        int multi = 2;
        if (this.worldObj.difficultySetting == EnumDifficulty.EASY) {
            --multi;
        }

        if (this.worldObj.difficultySetting == EnumDifficulty.HARD) {
            ++multi;
        }

        return 3 * multi;
    }

    public int getArbitratorCap() {
        return this.worldObj.difficultySetting == EnumDifficulty.HARD ? 6 : 4;
    }

    public int getGrandMasterCap() {
        return this.worldObj.difficultySetting == EnumDifficulty.HARD ? 3 : 1;
    }

    public int getLordCap() {
        return 1;
    }

    public int getSpecialMinionCap() {
        return 4;
    }

    public int getExtraPower() {
        return this.dataWatcher.getWatchableObjectInt(21);
    }

    public void setExtraPower(int p_82215_1_) {
        this.dataWatcher.updateObject(21, p_82215_1_);
    }

    public int getRandomName() {
        return this.dataWatcher.getWatchableObjectInt(21);
    }

    public void setRandomName(int p_82215_1_) {
        this.dataWatcher.updateObject(21, p_82215_1_);
    }

    public boolean getWaiting() {
        return this.dataWatcher.getWatchableObjectByte(23) == 1;
    }

    public void setWaiting(boolean p_82215_1_) {
        this.dataWatcher.updateObject(23, (byte) (p_82215_1_ ? 1 : 0));
    }

    public int getTitanVariant() {
        return this.dataWatcher.getWatchableObjectInt(25);
    }

    public void setTitanVariant(int p_82215_1_) {
        this.dataWatcher.updateObject(25, p_82215_1_);
    }

    public int getATAAID() {
        return this.dataWatcher.getWatchableObjectInt(24);
    }

    public void setATAAID(int p_82215_1_) {
        this.dataWatcher.updateObject(24, p_82215_1_);
    }

    public int getMood() {
        return this.dataWatcher.getWatchableObjectInt(20);
    }

    public void setMood(int p_82215_1_) {
        this.dataWatcher.updateObject(20, p_82215_1_);
    }

    public int getInvulTime() {
        return this.dataWatcher.getWatchableObjectInt(20);
    }

    public void setInvulTime(int p_82215_1_) {
        if (this.isServer()) {
            if (p_82215_1_ < 0) {
                this.dataWatcher.updateObject(20, 0);
            } else {
                this.dataWatcher.updateObject(20, p_82215_1_);
                this.prevRotationPitch = this.rotationPitch = 0.0F + (float)p_82215_1_ / ((float)this.getThreashHold() / 180.0F);
            }
        }

    }

    public boolean destroyBlocksInAABBGriefingBypass(AxisAlignedBB p_70972_1_) {
        int i = MathHelper.floor_double(p_70972_1_.minX);
        int j = MathHelper.floor_double(p_70972_1_.minY);
        int k = MathHelper.floor_double(p_70972_1_.minZ);
        int l = MathHelper.floor_double(p_70972_1_.maxX);
        int i1 = MathHelper.floor_double(p_70972_1_.maxY);
        int j1 = MathHelper.floor_double(p_70972_1_.maxZ);
        boolean flag = false;
        boolean flag1 = false;

        for(int k1 = i; k1 <= l; ++k1) {
            for(int l1 = j; l1 <= i1; ++l1) {
                for(int i2 = k; i2 <= j1; ++i2) {
                    Block block = this.worldObj.getBlock(k1, l1, i2);
                    if (!block.isAir(this.worldObj, k1, l1, i2) && this.isServer() && block.getBlockHardness(this.worldObj, k1, l1, i2) >= 0.0F && block != Blocks.bedrock && block != TitanBlocks.bedrock_block) {
                        flag1 = this.worldObj.setBlockToAir(k1, l1, i2) || flag1;
                    }
                }
            }
        }

        return flag;
    }

    public void destroyBlocksInAABB(AxisAlignedBB p_70972_1_) {
        int i = MathHelper.floor_double(p_70972_1_.minX);
        int j = MathHelper.floor_double(p_70972_1_.minY);
        int k = MathHelper.floor_double(p_70972_1_.minZ);
        int l = MathHelper.floor_double(p_70972_1_.maxX);
        int i1 = MathHelper.floor_double(p_70972_1_.maxY);
        int j1 = MathHelper.floor_double(p_70972_1_.maxZ);

        for(int k1 = i; k1 <= l; ++k1) {
            for(int l1 = j; l1 <= i1; ++l1) {
                for(int i2 = k; i2 <= j1; ++i2) {
                    Block block = this.worldObj.getBlock(k1, l1, i2);
                    if (this.ticksExisted > 5 && this.worldObj.checkChunksExist(k1, l1, i2, k1, l1, i2) && !block.isAir(this.worldObj, k1, l1, i2) && this.isServer() && block.getBlockHardness(this.worldObj, k1, l1, i2) != -1.0F) {
                        if (this.worldObj.getGameRules().getGameRuleBooleanValue("doTileDrops") && !block.getMaterial().isLiquid() && block != Blocks.fire && block != Blocks.web) {
                            if (this.rand.nextInt(5) == 0) {
                                this.worldObj.setBlockToAir(k1, l1, i2);
                            } else if (this.worldObj.getClosestPlayerToEntity(this, 16.0F) != null) {
                                this.worldObj.func_147480_a(k1, l1, i2, true);
                            } else {
                                this.worldObj.setBlockToAir(k1, l1, i2);
//                                block.dropBlockAsItem(this.worldObj, k1, l1, i2, this.worldObj.getBlockMetadata(k1, l1, i2), 0);
                            }
                        } else {
                            this.worldObj.setBlockToAir(k1, l1, i2);
                        }
                    }
                }
            }
        }

    }

    public void destroyBlocksInAABBTopless(AxisAlignedBB p_70972_1_) {
        int i = MathHelper.floor_double(p_70972_1_.minX);
        int j = MathHelper.floor_double(p_70972_1_.minY);
        int k = MathHelper.floor_double(p_70972_1_.minZ);
        int l = MathHelper.floor_double(p_70972_1_.maxX);
        int i1 = MathHelper.floor_double(p_70972_1_.maxY);
        int j1 = MathHelper.floor_double(p_70972_1_.maxZ);

        for(int k1 = i; k1 <= l; ++k1) {
            for(int l1 = j; l1 <= i1; ++l1) {
                for(int i2 = k; i2 <= j1; ++i2) {
                    Block block = this.worldObj.getBlock(k1, l1, i2);
                    Block block1 = this.worldObj.getBlock(k1, l1 + 1, i2);
                    if (this.ticksExisted > 5 && this.worldObj.checkChunksExist(k1, l1, i2, k1, l1, i2) && block.isOpaqueCube() && !block1.isOpaqueCube() && this.isServer() && block.getBlockHardness(this.worldObj, k1, l1, i2) != -1.0F) {
                        if (this.worldObj.getGameRules().getGameRuleBooleanValue("doTileDrops") && !block.getMaterial().isLiquid() && block != Blocks.fire && block != Blocks.web) {
                            if (this.rand.nextInt(3) == 0) {
                                EntityFallingBlockTitan entityfallingblock = new EntityFallingBlockTitan(this.worldObj, (double)k1 + (double)0.5F, (double)l1 + (double)0.5F, (double)i2 + (double)0.5F, block, this.worldObj.getBlockMetadata(k1, l1, i2));
                                entityfallingblock.setPosition((double)k1 + (double)0.5F, (double)l1 + (double)0.5F, (double)i2 + (double)0.5F);
                                double d0 = (this.boundingBox.minX + this.boundingBox.maxX) / (double)2.0F;
                                double d1 = (this.boundingBox.minZ + this.boundingBox.maxZ) / (double)2.0F;
                                double d2 = entityfallingblock.posX - d0;
                                double d3 = entityfallingblock.posZ - d1;
                                double d4 = d2 * d2 + d3 * d3;
                                entityfallingblock.setFire(10);
                                entityfallingblock.addVelocity(d2 / d4 * (double)10.0F, (double)2.0F + this.rand.nextGaussian(), d3 / d4 * (double)10.0F);
                                this.worldObj.spawnEntityInWorld(entityfallingblock);
                                this.worldObj.setBlockToAir(k1, l1, i2);
                            } else if (this.worldObj.getClosestPlayerToEntity(this, 16.0F) != null) {
                                this.worldObj.func_147480_a(k1, l1, i2, true);
                            } else {
                                this.worldObj.setBlockToAir(k1, l1, i2);
                                block.dropBlockAsItem(this.worldObj, k1, l1, i2, this.worldObj.getBlockMetadata(k1, l1, i2), 0);
                            }
                        } else {
                            this.worldObj.setBlockToAir(k1, l1, i2);
                        }
                    }
                }
            }
        }

    }

    protected void fall(float p_70069_1_) {
        this.onGround = true;
        this.isAirBorne = false;
        p_70069_1_ = ForgeHooks.onLivingFall(this, p_70069_1_);
        if (!(p_70069_1_ <= 0.0F)) {
            PotionEffect potioneffect = this.getActivePotionEffect(Potion.jump);
            float f1 = potioneffect != null ? (float)(potioneffect.getAmplifier() + 1) : 0.0F;
            int i = MathHelper.ceiling_float_int(p_70069_1_ - 24.0F - f1);
            if (i > 0) {
                this.shakeNearbyPlayerCameras(this.width);
                this.playSound("thetitans:groundSmash", 20.0F, 1.0F);
                this.playSound("thetitans:titanland", 10000.0F, 1.0F);
                this.destroyBlocksInAABBTopless(this.boundingBox.expand(this.getTitanStatus() == EnumTitanStatus.LESSER ? (double)6.0F : (double)12.0F, 1.0F, this.getTitanStatus() == EnumTitanStatus.LESSER ? (double)6.0F : (double)12.0F));
                this.doAreaAttack(this, null, this.width, 2.0F, 10.0F, this.getKnockbackAmount(), 0.0F, (float)i * 2.0F, (float)i * 0.0125F, false);
            }

        }
    }

    public boolean canBePushed() {
        return false;
    }

    @SideOnly(Side.CLIENT)
    public boolean canRenderOnFire() {
        return false;
    }

    public int getTotalArmorValue() {
        switch (this.getTitanStatus()) {
            case GOD:
                return 99;
            case GREATER:
                return 90;
            case AVERAGE:
                return 80;
            case LESSER:
                return 70;
            case UTILITY:
                return 50;
            default:
                return 0;
        }
    }

    public boolean isArmored() {
        return false;
    }

    protected float applyArmorCalculations(DamageSource p_70655_1_, float p_70655_2_) {
        int i = 100 - this.getTotalArmorValue();
        float f1 = p_70655_2_ * (float)i;
        p_70655_2_ = f1 / 100.0F;
        return p_70655_2_;
    }

    public int getMaxSpawnedInChunk() {
        return 1;
    }

    public int getTitanExperienceDropAmount() {
        return 1;
    }

    public float getRenderSizeModifier() {
        return this.getTitanSizeMultiplier();
    }

    public void addPotionEffect(PotionEffect p_70690_1_) {
    }

    protected float getSoundVolume() {
        return this.getTitanSizeMultiplier();
    }

    public int getMaxFallHeight() {
        return this.worldObj.getHeight();
    }

    public void setInWeb() {
    }

    public int getMinionSpawnRate() {
        return 0;
    }

    public boolean handleWaterMovement() {
        return false;
    }

    public boolean handleLavaMovement() {
        return false;
    }

    protected int decreaseAirSupply(int p_70682_1_) {
        return p_70682_1_;
    }

    public double getSpeed() {
        return 0.25F;
    }

    public double getMeleeRange() {
        return this.width + this.getTitanSizeMultiplier();
    }

    public void addVelocity(double p_70024_1_, double p_70024_3_, double p_70024_5_) {
    }

    public void addTitanVelocity(double p_70024_1_, double p_70024_3_, double p_70024_5_) {
        if (!this.getWaiting() && this.getAnimID() != 13) {
            this.motionX += p_70024_1_;
            this.motionY += p_70024_3_;
            this.motionZ += p_70024_5_;
        }

    }

    public boolean hasNoSoul() {
        return false;
    }

    public EnumCreatureAttribute getCreatureAttribute() {
        return TheTitans.TITAN;
    }

    public void moveTitanToPoint(double x, double z, boolean uselook) {
        double d0 = x - this.posX;
        double d1 = z - this.posZ;
        float f2 = MathHelper.sqrt_double(d0 * d0 + d1 * d1);
        if (uselook) {
            this.getLookHelper().setLookPosition(x, this.posY + (double)this.getEyeHeight(), z, 64.0F / this.getTitanSizeMultiplier(), (float)this.getVerticalFaceSpeed());
        }

        this.motionX += d0 / (double)f2 * this.getSpeed() - this.motionX * this.getSpeed();
        this.motionZ += d1 / (double)f2 * this.getSpeed() - this.motionZ * this.getSpeed();
        if (this.ticksExisted % 100 == 0) {
            this.renderYawOffset = this.rotationYaw = this.rotationYawHead;
        }

        if (!(this instanceof EntitySnowGolemTitan)) {
            this.destroyBlocksInAABB(this.boundingBox.offset(this.motionX, 0.0F, this.motionZ));
        }

    }

    public boolean isNoDespawnRequired() {
        return true;
    }

    public boolean canAttack() {
        return this.meleeTitan;
    }

    public boolean shouldMove() {
        return this.getAnimID() == 0 && !this.getWaiting() && !(this instanceof EntityWitherzilla) && this.getAttackTarget() != null && (double)this.getDistanceToEntity(this.getAttackTarget()) > this.getMeleeRange() + (this.meleeTitan ? (double)0.0F : (double)96.0F);
    }

    public int getFootID() {
        return this.footID;
    }

    public IEntityLivingData onSpawnWithEgg(IEntityLivingData p_110161_1_) {
        this.setTitanHealth(this.getMaxHealth());
        return super.onSpawnWithEgg(p_110161_1_);
    }

    public void onDeath(DamageSource p_70645_1_) {
        Entity entity = p_70645_1_.getEntity();
        ArrayList<?> listp = Lists.newArrayList(this.worldObj.playerEntities);
        if (this.isServer() && !listp.isEmpty() && entity != null && entity instanceof EntityLivingBase) {
            for (Object o : listp) {
                EntityPlayer entityplayer = (EntityPlayer) o;
                if (this.getTitanHealth() > 0.0F) {
                    entityplayer.addChatMessage(new ChatComponentText(this.getCommandSenderName() + " has refused to let " + entity.getCommandSenderName() + " cheat..."));
                } else {
                    entityplayer.addChatMessage(new ChatComponentText(this.getCommandSenderName() + " has been defeated by " + entity.getCommandSenderName()));
                }
            }
        }

        if (this.getTitanHealth() <= 0.0F) {
            EntityLivingBase entitylivingbase = this.func_94060_bK();
            if (this.scoreValue >= 0 && entitylivingbase != null) {
                entitylivingbase.addToPlayerScore(this, this.scoreValue);
            }

            if (entity != null) {
                entity.onKillEntity(this);
            }

            this.dead = true;
            this.func_110142_aN().func_94549_h();
            if (this.isServer()) {
                int i = 0;
                if (entity instanceof EntityPlayer) {
                    i = EnchantmentHelper.getLootingModifier((EntityLivingBase)entity);
                    ((EntityPlayer)entity).addStat(TheTitans.titansDefeatedStat, 1);
                }

                this.captureDrops = true;
                this.capturedDrops.clear();
                int j = 0;
                if (this.func_146066_aG() && this.worldObj.getGameRules().getGameRuleBooleanValue("doMobLoot")) {
                    this.dropFewItems(this.recentlyHit > 0, i);
                    this.dropEquipment(this.recentlyHit > 0, i);
                    if (this.recentlyHit > 0) {
                        j = this.rand.nextInt(200) - i;
                        if (j < 5) {
                            this.dropRareDrop(j <= 0 ? 1 : 0);
                        }
                    }
                }

                this.captureDrops = false;
                if (!ForgeHooks.onLivingDrops(this, p_70645_1_, this.capturedDrops, i, this.recentlyHit > 0, j)) {
                    for(EntityItem item : this.capturedDrops) {
                        this.worldObj.spawnEntityInWorld(item);
                    }
                }
            }

            this.worldObj.setEntityState(this, (byte)3);
        }

    }

    protected void jump() {
        super.jump();
        this.playSound("thetitans:titanSwing", 5.0F, 2.0F);
        ++this.motionY;
        ++this.motionY;
    }

    public int getParticleCount() {
        return 6;
    }

    public String getParticles() {
        switch (this.getTitanStatus()) {
            case GOD:
                return "fireworksSpark";
            case GREATER:
                return "magicCrit";
            case AVERAGE:
                return "crit";
            default:
                return "enchantmenttable";
        }
    }

    public int getThreashHold() {
        return this.getTitanStatus() == EnumTitanStatus.GOD ? 7100 : (this.getTitanStatus() == EnumTitanStatus.GREATER ? 1310 : (!(this instanceof EntitySnowGolemTitan) && !(this instanceof EntitySlimeTitan) ? 850 : 150));
    }

    public void enactEffectAura(int type, AxisAlignedBB boundery) {
        List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, boundery);
        if (this.worldObj != null && !this.getWaiting() && list != null && !list.isEmpty()) {
            for (Object o : list) {
                Entity entity = (Entity) o;
                if (this.isServer() && entity instanceof EntityLivingBase && !(entity instanceof EntityTitan) && this.canAttackClass(entity.getClass())) {
                    EntityLivingBase mob = (EntityLivingBase) entity;
                    switch (type) {
                        case 1:
                            mob.attackEntityFrom(DamageSourceExtra.wither.setDamageIsAbsolute().setDamageAllowedInCreativeMode(), 4.0F);
                            mob.addPotionEffect(new PotionEffect(ClientProxy.advancedWither.id, 1200));
                            mob.addPotionEffect(new PotionEffect(Potion.wither.id, 1200, 3));
                            mob.addPotionEffect(new PotionEffect(Potion.moveSlowdown.id, 400, 4));
                            if (mob.getHealth() <= 5.0F) {
                                mob.addPotionEffect(new PotionEffect(Potion.blindness.id, 400, 1));
                            }
                            break;
                        case 2:
                            mob.addPotionEffect(new PotionEffect(ClientProxy.electricJudgment.id, 1200));
                            break;
                        case 3:
                            mob.setFire(40);
                            break;
                        case 4:
                            mob.addPotionEffect(new PotionEffect(Potion.moveSlowdown.id, 400, 4));
                            break;
                        case 5:
                            mob.addPotionEffect(new PotionEffect(Potion.poison.id, 400, 2));
                            break;
                        case 6:
                            mob.addPotionEffect(new PotionEffect(Potion.poison.id, 400, 2));
                            break;
                        default:
                            mob.addPotionEffect(new PotionEffect(ClientProxy.creeperTitanRadiation.id, 600));
                    }
                }
            }
        }

    }

    public void collideWithProjectiles(AxisAlignedBB hitbox) {
        if (this.hurtResistantTime < 1) {
            List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, hitbox.expand(0.5F, 0.5F, 0.5F));
            if (list != null && !list.isEmpty()) {
                for (Object o : list) {
                    Entity entity = (Entity) o;
                    if (Loader.isModLoaded("OreSpawn") && entity instanceof PurplePower) {
                        ((PurplePower) entity).attackEntityAsMob(this);
                    }

                    if (entity instanceof EntityTitanFireball && ((EntityTitanFireball) entity).shootingEntity != null && ((EntityTitanFireball) entity).shootingEntity != this) {
                        ((EntityTitanFireball) entity).onImpactPublic(this);
                    }

                    if (entity instanceof EntityFireball && ((EntityFireball) entity).shootingEntity != this && !(entity instanceof EntityLightningBall) && !(entity instanceof EntityGargoyleTitanFireball) && !(entity instanceof EntityWebShot)) {
                        entity.attackEntityFrom(DamageSource.causeThornsDamage(this), 0.0F);
                    }

                    if (entity instanceof EntityGargoyleTitanFireball) {
                        this.playSound("thetitans:titanpunch", 10.0F, 1.0F);
                        this.worldObj.newExplosion(((EntityGargoyleTitanFireball) entity).shootingEntity != null ? ((EntityGargoyleTitanFireball) entity).shootingEntity : (EntityGargoyleTitanFireball) entity, entity.posX, entity.posY, entity.posZ, 8.0F, false, false);
                        this.attackEntityFrom(DamageSource.causeFireballDamage((EntityGargoyleTitanFireball) entity, ((EntityGargoyleTitanFireball) entity).shootingEntity != null ? ((EntityGargoyleTitanFireball) entity).shootingEntity : (EntityGargoyleTitanFireball) entity), 1000.0F);
                        entity.setDead();
                    }

                    if (entity instanceof EntityHarcadiumArrow) {
                        EntityHarcadiumArrow arrow = (EntityHarcadiumArrow) entity;
                        float f2 = MathHelper.sqrt_double(arrow.motionX * arrow.motionX + arrow.motionY * arrow.motionY + arrow.motionZ * arrow.motionZ);
                        float k = (float) arrow.getDamage() * 1.0E13F;
                        if (arrow.getIsCritical()) {
                            k *= 2.0F;
                        }

                        this.playSound("thetitans:titanpunch", 10.0F, 1.0F);
                        this.attackEntityFrom(DamageSourceExtra.causeHarcadiumArrowDamage(arrow, arrow.shootingEntity != null ? arrow.shootingEntity : arrow), f2 * k);
                        entity.setDead();
                    } else if (entity instanceof IProjectile) {
                        ((IProjectile) entity).setThrowableHeading(0.0F, 2.0F, 0.0F, 0.0F, 0.0F);
                    }

                    if (entity instanceof EntityWebShot && ((EntityWebShot) entity).shootingEntity != this) {
                        this.playSound("thetitans:titanpunch", 10.0F, 1.0F);
                        this.attackEntityFrom(DamageSourceExtra.causeAntiTitanDamage(((EntityWebShot) entity).shootingEntity != this ? ((EntityWebShot) entity).shootingEntity : (EntityWebShot) entity), 300.0F);
                        int i1 = MathHelper.floor_double(this.posY);
                        int i11 = MathHelper.floor_double(this.posX);
                        int j1 = MathHelper.floor_double(this.posZ);

                        for (int l1 = -2 - this.rand.nextInt(4); l1 <= 2 + this.rand.nextInt(4); ++l1) {
                            for (int i2 = -2 - this.rand.nextInt(4); i2 <= 2 + this.rand.nextInt(4); ++i2) {
                                for (int h = -2; h <= 2 + this.rand.nextInt(5); ++h) {
                                    int j2 = i11 + l1;
                                    int k = i1 + h;
                                    int l = j1 + i2;
                                    Block block1 = this.worldObj.getBlock(j2, k, l);
                                    if (!block1.isOpaqueCube()) {
                                        this.worldObj.setBlock(j2, k, l, Blocks.web);
                                    }
                                }
                            }
                        }

                        entity.setDead();
                    }
                }
            }
        }

    }

    public void collideWithEntities(EntityTitanPart part, List<? extends Entity> entities) {
        if (part != null && part.worldObj != null && !this.getWaiting()) {
            double d0 = (part.boundingBox.minX + part.boundingBox.maxX) / (double)2.0F;
            double d1 = (part.boundingBox.minZ + part.boundingBox.maxZ) / (double)2.0F;

            for(Entity entity : entities) {
                boolean leg = part.getCommandSenderName().toLowerCase().contains("leg");
                if (entity != null && !entity.noClip && this.canAttackClass(entity.getClass()) && !(entity instanceof EntityWebShot) && !(entity instanceof EntitySkeletonTitanGiantArrow) && !(entity instanceof EntityWitherSkull) && !(entity instanceof EntityTitanFireball) && !(entity instanceof EntityProtoBall) && !(entity instanceof EntityLightningBall) && !(entity instanceof EntityTitanPart) && !(entity instanceof EntityHarcadiumArrow) && !(entity instanceof EntityTitan) && !(entity instanceof EntityTitanSpirit)) {
                    part.playSound("random.explode", 1.0F, 1.0F + this.rand.nextFloat());
                    double d2 = entity.posX - d0;
                    double d3 = entity.posZ - d1;
                    double d4 = d2 * d2 + d3 * d3;
                    entity.addVelocity(d2 / d4 * (leg ? (double)5.0F : (double)1.5F), leg ? (double)1.75F : (double)0.5F, d3 / d4 * (leg ? (double)5.0F : (double)1.5F));
                    if (this.isServer() && this.canAttackClass(entity.getClass()) && entity.posY <= part.posY - (double)part.height - 0.01) {
                        entity.attackEntityFrom(DamageSource.causeThornsDamage(this), 20.0F);
                    }

                    if (this instanceof EntitySkeletonTitan && ((EntitySkeletonTitan)this).getSkeletonType() == 1 && entity instanceof EntityLivingBase) {
                        ((EntityLivingBase)entity).addPotionEffect(new PotionEffect(Potion.wither.id, 1200, 3));
                    }
                }
            }
        }

    }

    public double getHealthValue() {
        return this.getTitanMultiplier() * (this.isChild() ? (double)0.5F : (double)1.0F) * (double)this.getTitanSizeMultiplier();
    }

    public final double getTitanMultiplier() {
        switch (this.getTitanStatus()) {
            case GOD:
                return 1.0E24;
            case GREATER:
                return 1.0E18;
            case AVERAGE:
                return 1.0E15;
            case LESSER:
                return 1.0E12;
            case UTILITY:
            default:
                return 1.0E14;
            case PRIMITIVE:
                return 1000000.0F;
        }
    }

    public double getAttackValue(double baseDamage) {
        return baseDamage * (this.isChild() ? (double)0.5F : (double)1.0F) * this.getTitanAttackMultiplier() * (double)this.getTitanSizeMultiplier();
    }

    public final double getTitanAttackMultiplier() {
        switch (this.getTitanStatus()) {
            case GOD:
                return 1.0E10F;
            case GREATER:
                return 1000000.0F;
            case AVERAGE:
                return 100000.0F;
            case LESSER:
                return 10000.0F;
            case UTILITY:
            default:
                return 100000.0F;
            case PRIMITIVE:
                return 100.0F;
        }
    }

    public int getNameColor() {
        return 12632256;
    }

    public int getKnockbackAmount() {
        switch (this.getTitanStatus()) {
            case GOD:
                return 40;
            case GREATER:
                return 30;
            case AVERAGE:
                return 20;
            case LESSER:
                return 10;
            default:
                return 10;
        }
    }

    public EnumDeityType getDeityType() {
        return EnumDeityType.Titan;
    }

    public EnumTitanStatus getTitanStatus() {
        return EnumTitanStatus.LESSER;
    }

    protected String getSwimSound() {
        return "game.hostile.swim";
    }

    protected String getSplashSound() {
        return "game.hostile.swim.splash";
    }

    public boolean isPotionApplicable(PotionEffect p_70687_1_) {
        return false;
    }

    public boolean attackEntityFrom(DamageSource source, float amount) {
        Entity entity = source.getEntity();
        if (TheTitans.isMythicalCreaturesBoss(entity) || TheTitans.isAnOreSpawnBoss(entity) || entity instanceof EntityIronGolem || entity instanceof EntityGiantZombieBetter || entity instanceof EntityDragon || entity instanceof EntityWither || entity instanceof EntityDragonMinion || entity instanceof EntityWitherMinion) {
            amount *= 100.0F;
            this.playSound("thetitans:titanpunch", 50.0F, this.isChild() ? 1.5F : 1.0F);
        }

        if (Loader.isModLoaded("OreSpawn") && entity instanceof PurplePower) {
            amount *= 1.0E-5F;
        }

        if (!this.isEntityInvulnerable() && !this.isClient() && (entity != null || source.getDamageType().equals("blindness") || source.getDamageType().equals("other")) && !(amount <= 50.0F)) {
            if (source.getEntity() instanceof EntitySnowGolemTitan && this instanceof EntitySnowGolemTitan) {
                return false;
            } else if (this.riddenByEntity != null && this.riddenByEntity == source.getEntity()) {
                return false;
            } else if (this.ridingEntity != null && this.ridingEntity == source.getEntity()) {
                return false;
            } else if (entity != null && entity instanceof EntityLivingBase && (this.riddenByEntity != null && source.getEntity() == this.riddenByEntity || entity.getClass() == EntityList.stringToClassMapping.get("legends.Godzilla") || entity.isEntityInvulnerable() || entity.height >= 6.0F || ((EntityLivingBase)entity).getTotalArmorValue() > 24 && !((EntityLivingBase)entity).isPotionActive(Potion.field_76444_x) || entity.isEntityInvulnerable() || ((EntityLivingBase)entity).isPotionActive(Potion.damageBoost) && ((EntityLivingBase)entity).getActivePotionEffect(Potion.damageBoost).getAmplifier() > 255) && !whiteListNoDamage(entity) && !(entity instanceof EntityTameable)) {
                return false;
            } else if ((source.isMagicDamage() || source.isExplosion() || source.isFireDamage() || source.getDamageType().equals("inFire") || source.getDamageType().equals("onFire") || source.getDamageType().equals("lava") || source.getDamageType().equals("inWall") || source.getDamageType().equals("drown") || source.getDamageType().equals("starve") || source.getDamageType().equals("cactus") || source.getDamageType().equals("fall") || source.getDamageType().equals("generic") || source.getDamageType().equals("outOfWorld") || source.getDamageType().equals("magic") || source.getDamageType().equals("wither") || source.getDamageType().equals("anvil") || source.getDamageType().equals("fallingBlock") || source.getDamageType().equals("explosion.player") || source.getDamageType().equals("explosion") || source.getDamageType().equals("indirectMagic")) && this.getTitanStatus() != EnumTitanStatus.PRIMITIVE) {
                return false;
            } else {
                this.entityAge = 0;
                if (this.getTitanHealth() <= 0.0F) {
                    return false;
                } else if (source.isFireDamage()) {
                    return false;
                } else {
                    if (entity != null && entity instanceof EntityLivingBase && this.getAnimTick() <= 12 && !(this.worldObj.provider instanceof WorldProviderVoid)) {
                        this.setAttackTarget((EntityLivingBase)entity);
                        this.setRevengeTarget((EntityLivingBase)entity);
                    }

                    boolean flag = true;
                    this.attackedAtYaw = 0.0F;
                    if (entity != null) {
                        if (entity instanceof EntityLivingBase) {
                            this.setRevengeTarget((EntityLivingBase)entity);
                        }

                        if (entity instanceof EntityPlayer) {
                            this.recentlyHit = 200;
                            this.attackingPlayer = (EntityPlayer)entity;
                        } else {
                            this.recentlyHit = 200;
                            this.attackingPlayer = null;
                        }
                    }

                    this.worldObj.setEntityState(this, (byte) 2);
                    if (source != DamageSource.drown) {
                        this.setBeenAttacked();
                    }

                    if (entity != null) {
                        double d1 = entity.posX - this.posX;

                        double d0;
                        for(d0 = entity.posZ - this.posZ; d1 * d1 + d0 * d0 < 1.0E-4; d0 = (Math.random() - Math.random()) * 0.01) {
                            d1 = (Math.random() - Math.random()) * 0.01;
                        }

                        this.attackedAtYaw = (float)(Math.atan2(d0, d1) * (double)180.0F / Math.PI) - this.rotationYaw;
                        this.knockBack(entity, amount, d1, d0);
                    } else {
                        this.attackedAtYaw = (float)((int)(Math.random() * (double)2.0F) * 180);
                    }

                    if (this.titanHurtResistantTime <= 0) {
                        if (this.getTitanHealth() <= 0.0F) {
                            String s = this.getDeathSound();
                            if (s != null) {
                                this.playSound(s, this.getSoundVolume(), this.getSoundPitch());
                            }

                            this.onDeath(source);
                        } else {
                            String s = this.getHurtSound();
                            if (s != null) {
                                this.playSound(s, this.getSoundVolume(), this.getSoundPitch());
                            }
                        }
                    }

                    if (entity instanceof EntityTitan) {
                        this.titanHurtResistantTime = 0;
                    }

                    if (this.titanHurtResistantTime <= 0) {
                        this.prevHealth = this.getHealth();
                        this.titanHurtResistantTime = 20;
                        this.damageEntity(source, amount);
                    }

                    return true;
                }
            }
        } else {
            return false;
        }
    }

    protected String getHurtSound() {
        return "game.hostile.hurt";
    }

    protected String getDeathSound() {
        return "game.hostile.die";
    }

    protected String getFallSoundString(int damageValue) {
        return "thetitans:titanStep";
    }

    public void shakeNearbyPlayerCameras(double distance) {
        if (!this.worldObj.playerEntities.isEmpty()) {
            for(int l1 = 0; l1 < this.worldObj.playerEntities.size(); ++l1) {
                Entity entity = (Entity)this.worldObj.playerEntities.get(l1);
                if (entity != null && entity.dimension == this.dimension && entity.isEntityAlive() && entity instanceof EntityLivingBase && !(entity instanceof EntityTitan) && entity.getDistanceToEntity(this) < this.getAreaMP((float)distance)) {
                    entity.hurtResistantTime = 0;
                    this.worldObj.setEntityState(entity, (byte)2);
                }
            }
        }

    }

    public boolean interact(EntityPlayer player) {
        return super.interact(player);
    }

    public static boolean whiteListNoDamage(Entity entity) {
        if (entity instanceof EntityPlayer) {
            return true;
        } else if (entity instanceof EntityTitan) {
            return true;
        } else if (entity instanceof EntityWitherMinion) {
            return true;
        } else if (entity instanceof EntityGiantZombieBetter) {
            return true;
        } else if (entity instanceof EntityDragonMinion) {
            return true;
        } else if (TheTitans.isAnOreSpawnBoss(entity)) {
            return true;
        } else if (TheTitans.isMythicalCreaturesBoss(entity)) {
            return true;
        } else if (entity instanceof EntityLivingBase && entity.getEyeHeight() >= 6.0F) {
            return false;
        } else {
            return entity instanceof EntityLivingBase || entity instanceof EntityFireball || entity instanceof EntityArrow || entity instanceof EntityThrowable;
        }
    }

    public void addAdditionAttackEffects(Entity damagedEntity) {
        damagedEntity.hurtResistantTime = 0;
    }

    public final void attackChoosenEntity(Entity damagedEntity, float damage, int knockbackAmount) {
        if (damagedEntity != null && !TheTitans.isQuackos(damagedEntity) && this.isEntityAlive() && !this.isEntity(damagedEntity, EntityFallingBlockTitan.class, EntityItemBomb.class, EntityXPBomb.class, EntityItem.class, EntityXPOrb.class, EntityTitanPart.class, EntityTitanSpirit.class) && this.canAttackClass(damagedEntity.getClass()) && (!(damagedEntity instanceof EntityPlayer) || !this.isPlayerBlacklisted((EntityPlayer) damagedEntity))) {
            if (this.isServer() && damagedEntity instanceof EntityPlayerMP) {
                TheTitans.reflect.set(EntityPlayerMP.class, (EntityPlayerMP)damagedEntity, -1, new String[]{"field_147101_bU"});
                ((EntityPlayerMP)damagedEntity).mcServer.getConfigurationManager().sendPacketToAllPlayers(new S12PacketEntityVelocity(damagedEntity));
            }

            this.addAdditionAttackEffects(damagedEntity);
            if (damagedEntity.height < 12.0F) {
                damagedEntity.motionY += this.rand.nextDouble();
                damagedEntity.addVelocity((double)(-MathHelper.sin(this.renderYawOffset * (float)Math.PI / 180.0F) * (float)(1 + knockbackAmount)) * 0.2, (double)(1 + knockbackAmount) * 0.2, (double)(MathHelper.cos(this.renderYawOffset * (float)Math.PI / 180.0F) * (float)(1 + knockbackAmount)) * 0.2);
            }

            if (Loader.isModLoaded("OreSpawn") && damagedEntity instanceof PurplePower) {
                for(int d = 0; d <= 100; ++d) {
                    damagedEntity.hurtResistantTime = 0;
                    damagedEntity.attackEntityFrom((new DamageSource("other")).setDamageBypassesArmor().setDamageIsAbsolute().setDamageAllowedInCreativeMode(), 10.0F);
                }
            }

            if (damagedEntity instanceof EntityLivingBase && (damagedEntity instanceof EntityLiving || damagedEntity instanceof EntityPlayer)) {
                if (this.isEntityCheating(damagedEntity) && damagedEntity instanceof EntityPlayer) {
                    if (!damagedEntity.attackEntityFrom(DamageSourceExtra.causeArmorPiercingMobDamage(this).setDamageIsAbsolute().setDamageAllowedInCreativeMode(), damage)) {
                        this.damageBypassEntity((EntityPlayer)damagedEntity, (new DamageSource("infinity")).setDamageBypassesArmor().setDamageAllowedInCreativeMode().setDamageIsAbsolute(), damage);
                        this.damageBypassEntity((EntityPlayer)damagedEntity, (new DamageSource("other")).setDamageBypassesArmor().setDamageIsAbsolute().setDamageAllowedInCreativeMode(), damage);
                        this.damageBypassEntity((EntityPlayer)damagedEntity, DamageSource.outOfWorld.setDamageIsAbsolute(), damage);
                    } else if (!damagedEntity.attackEntityFrom((new DamageSource("infinity")).setDamageBypassesArmor().setDamageAllowedInCreativeMode().setDamageIsAbsolute(), damage)) {
                        this.damageBypassEntity((EntityLivingBase)damagedEntity, (new DamageSource("infinity")).setDamageBypassesArmor().setDamageAllowedInCreativeMode().setDamageIsAbsolute(), damage);
                    }
                }

                this.renderYawOffset = this.rotationYaw = this.rotationYawHead;
                damage = MathHelper.clamp_float(damage + EnchantmentHelper.func_152377_a(this.getHeldItem(), ((EntityLivingBase)damagedEntity).getCreatureAttribute()), 0.0F, Float.MAX_VALUE);
                TheTitans.reflect.set(EntityLivingBase.class, (EntityLivingBase)damagedEntity, 100, new String[]{"recentlyHit", "field_70718_bc"});
                if (TheTitans.isAnOreSpawnBoss(damagedEntity) || TheTitans.isMythicalCreaturesBoss(damagedEntity)) {
                    this.damageBypassEntity((EntityLivingBase)damagedEntity, DamageSourceExtra.causeSoulStealingDamage(this), damage * 1.0E-4F);
                }

                if (knockbackAmount > 0) {
                    knockbackAmount += EnchantmentHelper.getKnockbackModifier(this, (EntityLivingBase)damagedEntity);
                    damagedEntity.motionY += this.rand.nextDouble();
                    damagedEntity.addVelocity((double)(-MathHelper.sin(this.renderYawOffset * (float)Math.PI / 180.0F) * (float)knockbackAmount) * (double)0.25F, (double)knockbackAmount * (double)0.25F, (double)(MathHelper.cos(this.renderYawOffset * (float)Math.PI / 180.0F) * (float)knockbackAmount) * (double)0.25F);
                }

                if (damagedEntity.getEyeHeight() >= 6.0F) {
                    this.damageBypassEntity((EntityLivingBase)damagedEntity, (new DamageSource("other")).setDamageBypassesArmor().setDamageIsAbsolute().setDamageAllowedInCreativeMode(), damage);
                    damage = MathHelper.clamp_float(damage * TheTitans.getBonusDamageVSGiantMobs(damagedEntity instanceof EntityTitan), 0.0F, Float.MAX_VALUE);
                    damagedEntity.playSound("thetitans:titanpunch", 50.0F, this.isChild() ? 1.5F : 1.0F);
                }

                if (EnchantmentHelper.getFireAspectModifier(this) > 0) {
                    damagedEntity.setFire(EnchantmentHelper.getFireAspectModifier(this) * 100);
                }

                if (damagedEntity instanceof EntityDragon) {
                    this.worldObj.newExplosion((Entity)null, damagedEntity.posX, damagedEntity.posY, damagedEntity.posZ, 6.0F, false, false);
                    return;
                }

                if (damagedEntity instanceof EntityPlayer) {
                    float armor = 0.0F;
                    EntityPlayer player = (EntityPlayer)damagedEntity;

                    for(int i = 1; i <= 4; ++i) {
                        ItemStack stack = player.getEquipmentInSlot(i);
                        if (stack != null) {
                            stack.setItemDamage((int)Math.min((double)stack.getItemDamage() + (double)damage / (double)100.0F, (double)stack.getMaxDamage()));
                            if (stack.getItem() instanceof ItemTitanArmor) {
                                damage *= ((ItemTitanArmor)stack.getItem()).getTitanResistance();
                                armor += ((ItemTitanArmor)stack.getItem()).getTitanArmor();
                            }
                        }
                    }

                    damage = ((armor > 24.0F ? armor + 1.0F : 25.0F) - armor * damage) / (armor > 24.0F ? armor + 1.0F : 25.0F);
                }

                damagedEntity.attackEntityFrom(damagedEntity.getEyeHeight() >= 6.0F ? DamageSourceExtra.causeAntiTitanDamage(this) : DamageSource.causeMobDamage(this), damage);

                if (damagedEntity instanceof EntityLiving && ((EntityLiving)damagedEntity).getAttackTarget() == null) {
                    ((EntityLiving)damagedEntity).setAttackTarget(this);
                }

                if (damagedEntity instanceof EntityPlayer && !damagedEntity.isEntityAlive()) {
                    ((EntityPlayer)damagedEntity).addStat(TheTitans.deathsTitansStat, 1);
                }

            } else {
                damagedEntity.attackEntityFrom((new DamageSource("other")).setDamageBypassesArmor().setDamageIsAbsolute().setDamageAllowedInCreativeMode(), Float.MAX_VALUE);
                damagedEntity.isDead = true;
            }
        }
    }

    private void damageBypassEntity(EntityLivingBase entity, DamageSource source, float damage) {
        if (damage > 0.0F && entity.isEntityAlive()) {
            float calDamage = Math.max(damage - entity.getAbsorptionAmount(), 0.0F);
            entity.setAbsorptionAmount(entity.getAbsorptionAmount() - calDamage);
            if (calDamage > entity.getHealth()) {
                calDamage = entity.getHealth() - 1.0F;
            }

            if (calDamage != 0.0F) {
                float rawHealth = entity.getHealth();
                if (!entity.attackEntityFrom(source, calDamage + 1.0F) && (!(entity instanceof EntityPlayer) || this.isEntityCheating(entity))) {
                    entity.getDataWatcher().updateObject(6, MathHelper.clamp_float(rawHealth - calDamage, 0.0F, entity.getMaxHealth()));
                }

                entity.func_110142_aN().func_94547_a(source, rawHealth, calDamage);
                if (!(entity instanceof EntityTitan)) {
                    if (entity.height == 50.0F && entity.width == 15.0F) {
                        entity.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(0.0F);
                        entity.attackEntityFrom(DamageSourceExtra.causeAntiTitanDamage(this).setDamageBypassesArmor().setDamageIsAbsolute(), 40.0F);
                        entity.addPotionEffect(new PotionEffect(ClientProxy.death.id, Integer.MAX_VALUE, 19));
                    }

                    if (!entity.isEntityAlive()) {
                        entity.onDeath(source);
                    }
                }
            }
        }

    }

    public boolean canBeHurtByPlayer() {
        return !this.isEntityInvulnerable();
    }

    public boolean attackEntityAsMob(Entity p_70652_1_) {
        this.swingItem();
        if (p_70652_1_ instanceof EntityLivingBase) {
            this.doAreaAttack((EntityLivingBase)p_70652_1_, null, 5.0F, 0.25F, 2.0F, this.getKnockbackAmount(), 0.0F, 0.1F, 0.1F, false);
        }

        this.getLookHelper().setLookPositionWithEntity(p_70652_1_, 180.0F, (float)this.getVerticalFaceSpeed());
        return true;
    }

    protected boolean isValidLightLevel() {
        int i = MathHelper.floor_double(this.posX);
        int j = MathHelper.floor_double(this.boundingBox.minY);
        int k = MathHelper.floor_double(this.posZ);
        if (this.worldObj.getSavedLightValue(EnumSkyBlock.Sky, i, j, k) > this.rand.nextInt(32)) {
            return false;
        } else {
            int l = this.worldObj.getBlockLightValue(i, j, k);
            if (this.worldObj.isThundering()) {
                int i1 = this.worldObj.skylightSubtracted;
                this.worldObj.skylightSubtracted = 10;
                l = this.worldObj.getBlockLightValue(i, j, k);
                this.worldObj.skylightSubtracted = i1;
            }

            return l <= this.rand.nextInt(8);
        }
    }

    public boolean getCanSpawnHere() {
        return this.worldObj.difficultySetting != EnumDifficulty.PEACEFUL;
    }

    public void onKillCommand() {
        if (this.getTitanStatus() != EnumTitanStatus.GOD) {
            this.playSound(this.getDeathSound(), this.getSoundVolume(), this.getSoundPitch());
            this.setDead();
        }

    }

    protected boolean func_146066_aG() {
        return false;
    }

    public StatBase getAchievement() {
        return null;
    }

    public boolean isEntityInvulnerable() {
        return this.getWaiting() || this.getAnimID() == 13 || this.deathTicks > 0 || this instanceof EntityWitherzilla && !(this.worldObj.provider instanceof WorldProviderVoid) && this.getExtraPower() > 5 || super.isEntityInvulnerable();
    }

    protected void teleportMinionRandomly(EntityLivingBase entity) {
        double d0 = this.posX + (this.rand.nextDouble() - (double)0.5F) * ((double)72.0F + (double)this.width);
        double d1 = this.posY;
        double d2 = this.posZ + (this.rand.nextDouble() - (double)0.5F) * ((double)72.0F + (double)this.width);
        entity.setLocationAndAngles(d0, d1, d2, this.rotationYawHead, this.rotationPitch);
    }

    protected boolean teleportEntityRandomly(EntityLivingBase entity) {
        double d0 = this.posX + (this.rand.nextDouble() - (double)0.5F) * ((double)72.0F + (double)this.width);
        double d1 = this.posY - (double)this.height + (double)(this.height * 2.0F);
        double d2 = this.posZ + (this.rand.nextDouble() - (double)0.5F) * ((double)72.0F + (double)this.width);
        return this.teleportEntityTo(entity, d0, d1, d2);
    }

    protected boolean teleportEntityTo(EntityLivingBase entity, double p_70825_1_, double p_70825_3_, double p_70825_5_) {
        EnderTeleportEvent event = new EnderTeleportEvent(entity, p_70825_1_, p_70825_3_, p_70825_5_, 0.0F);
        if (MinecraftForge.EVENT_BUS.post(event)) {
            return false;
        } else {
            double d3 = this.posX;
            double d4 = this.posY;
            double d5 = this.posZ;
            entity.posX = event.targetX;
            entity.posY = event.targetY;
            entity.posZ = event.targetZ;
            boolean flag = false;
            int i = MathHelper.floor_double(entity.posX);
            int j = MathHelper.floor_double(entity.posY);
            int k = MathHelper.floor_double(entity.posZ);
            if (this.worldObj.blockExists(i, j, k)) {
                boolean flag1 = false;

                while(!flag1 && j > 0) {
                    Block block = this.worldObj.getBlock(i, j - 1, k);
                    if (block.getMaterial().isSolid()) {
                        flag1 = true;
                    } else {
                        --entity.posY;
                        --j;
                    }
                }

                if (flag1) {
                    entity.setLocationAndAngles(entity.posX, entity.posY, entity.posZ, this.rotationYaw, this.rotationPitch);
                    if (this.worldObj.getCollidingBoundingBoxes(entity, entity.boundingBox).isEmpty() && !this.worldObj.isAnyLiquid(entity.boundingBox)) {
                        flag = true;
                    }
                }
            }

            if (!flag) {
                entity.setLocationAndAngles(d3, d4, d5, this.rotationYaw, this.rotationPitch);
                return false;
            } else {
                return true;
            }
        }
    }

    public void retractMinionNumFromType(EnumMinionType minionType) {
        int var10002 = this.minionCount[minionType.getID()]--;
    }

    public boolean alreadyHasAName() {
        return false;
    }

    public float getTitanSizeMultiplier() {
        float growth = 48.0F;
        if (this.deathTicks >= 800) {
            growth = 48.0F - (float)(this.deathTicks - 800) / 5.0F;
        }

        if (this.deathTime >= 800) {
            growth = 48.0F - (float)(this.deathTime - 800) / 5.0F;
        }

        if (growth <= 1.0F) {
            growth = 1.0F;
        }

        if (growth >= 48.0F) {
            growth = 48.0F;
        }

        if (growth >= 16.0F && this.getTitanStatus() == EnumTitanStatus.PRIMITIVE) {
            growth = 16.0F;
        }

        return this.getTitanStatus() == EnumTitanStatus.GOD ? 64.0F : (this.getTitanStatus() != EnumTitanStatus.PRIMITIVE && this.getTitanStatus() != EnumTitanStatus.UTILITY ? growth * (1.0F + (float)this.getExtraPower() * 1.0E-5F) : growth);
    }

    public float getAreaMP(float defaultsize) {
        return defaultsize * this.getTitanSizeMultiplier();
    }

    public void setAnimID(int id) {
        this.dataWatcher.updateObject(18, id);
    }

    public void setAnimTick(int tick) {
        this.dataWatcher.updateObject(19, tick);
    }

    public int getAnimID() {
        return this.dataWatcher.getWatchableObjectInt(18);
    }

    public int getAnimTick() {
        return this.dataWatcher.getWatchableObjectInt(19);
    }

    public void setFire(int p_70015_1_) {
    }

    public boolean allowLeashing() {
        return false;
    }

    protected String getMinion() {
        return null;
    }

    protected String getSpecialMinion() {
        return null;
    }

    public boolean isClient() {
        return this.worldObj.isRemote;
    }

    public boolean isServer() {
        return !this.worldObj.isRemote;
    }

    public boolean attackEntityFromPart(EntityTitanPart p_70965_1_, DamageSource source, float amount) {
        return this.attackEntityFrom(source, amount);
    }

    private void spawnMinion(String minion, int type) {
        EntityLiving living = TheTitans.spawnMobCreature(minion, this.worldObj, this.posX + (this.rand.nextDouble() - (double)0.5F) * ((double)72.0F + (double)this.width), this.posY, this.posZ + (this.rand.nextDouble() - (double)0.5F) * ((double)72.0F + (double)this.width));
        if (living instanceof EntitySkeletonMinion && this instanceof EntitySkeletonTitan) {
            ((EntitySkeletonMinion)living).setSkeletonType(((EntitySkeletonTitan)this).getSkeletonType());
        }

        Objects.requireNonNull(living).onSpawnWithEgg(null);
        if (living instanceof IMinion) {
            ((IMinion)living).setMinionType(type);
            ((IMinion)living).setMaster(this);
            living.setPosition(living.posX, living.posY - ((IMinion)living).getSummonYOffset(), living.posZ);
            living.playSound(((IMinion)living).getSummonSound(), ((IMinion)living).getSummonVolume(), ((IMinion)living).getSummonPitch());
            if (((IMinion)living).startGrounded()) {
                living.addVelocity(0.0F, 0.6 * (double)living.height, 0.0F);
                Block block = this.worldObj.getBlock((int)living.posX, (int)living.posY, (int)living.posZ);
                this.worldObj.playAuxSFX(2001, (int)living.posX, (int)living.posY, (int)living.posZ, Block.getIdFromBlock(block));
                if (block == Blocks.grass) {
                    this.worldObj.setBlock((int)living.posX, (int)living.posY, (int)living.posZ, Blocks.dirt);
                }
            }

            int var10002 = this.minionCount[type]++;
        }

        if (living instanceof EntityGargoyle) {
            living.setPosition(living.posX, living.posY + (double)this.height + (double)this.height, living.posZ);
            ((EntityGargoyle)living).setGargoyleType(this.rand.nextInt(5));
        }

        if (living instanceof EntitySnowman) {
            living.setPosition(living.posX, living.posY + (double)this.getEyeHeight(), living.posZ);
            living.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(20.0F);
            living.setHealth(20.0F);
            living.setCustomNameTag("Reinforced Snow Golem");
        }

        if (living instanceof EntityIronGolem) {
            living.setPosition(living.posX, living.posY + (double)this.getEyeHeight(), living.posZ);
            ((EntityIronGolem)living).setPlayerCreated(((EntityIronGolemTitan)this).isPlayerCreated());
            living.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(2000.0F);
            living.setHealth(2000.0F);
            living.setCustomNameTag("Reinforced Iron Golem");
            EntityIronGolemTitan.addTitanTargetingTaskToEntity((EntityIronGolem)living);
            living.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(32.0F);
            living.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(1.0F);
        }

        living.addPotionEffect(new PotionEffect(Potion.resistance.id, 40, 4, false));
    }

    public boolean isSouless() {
        return this.isSouless;
    }

    public void hurt(double value) {
        if (!this.isEntityInvulnerable()) {
            double health = MathHelper.clamp_double(value, 0.0F, this.cap());
            double healthLeft = 0.0F;
            this.setStamina(this.getStamina() - (float)health);
            super.hurt(value);
        }
    }

    protected double cap() {
        if (this.isStunned) {
            return this.getTitanMaxHealthD() / (double)2.0F;
        } else {
            switch (this.getTitanStatus()) {
                case GOD:
                    return this.getTitanMaxHealthD() / (double)100.0F;
                case GREATER:
                    return this.getTitanMaxHealthD() / (double)60.0F;
                case AVERAGE:
                    return this.getTitanMaxHealthD() / (double)30.0F;
                case LESSER:
                    return this.getTitanMaxHealthD() / (double)10.0F;
                default:
                    return this.getTitanMaxHealthD() + (double)1.0F;
            }
        }
    }

    protected double getRegen() {
        double mult = TheTitans.adjustValueToProgressionSystem(this.worldObj, 5.0F);
        switch (this.getTitanStatus()) {
            case GOD:
                return (double)200.0F * mult;
            case GREATER:
                return (double)45.0F * mult;
            case AVERAGE:
                return (double)15.0F * mult;
            case LESSER:
                return (double)5.0F * mult;
            default:
                return (double)0.0F * mult;
        }
    }

    public float getStamina() {
        return this.dataWatcher.getWatchableObjectFloat(26);
    }

    protected void setStamina(float value) {
        this.dataWatcher.updateObject(26, value);
    }

    public float getMaxStamina() {
        return this.dataWatcher.getWatchableObjectFloat(27);
    }

    protected void setMaxStamina(float value) {
        this.dataWatcher.updateObject(27, value);
    }

    protected boolean isPlayerBlacklisted(EntityPlayer player) {
        if (player == null) {
            return false;
        } else {
            String uuid = player.getUniqueID().toString();
            return uuid.equals("07d5aa7f-81d0-41e1-8981-04723d12c2ef") || uuid.equals("19d96ed2-6c4d-42bd-9855-498482daa5ab") || uuid.equals("39c0cf10-5f5d-4c89-8057-cee67479c7c2");
        }
    }

    protected boolean isEntityCheating(Entity entity) {
        if (TitanConfig.isAntiCheat && entity != null && entity instanceof EntityLivingBase) {
            EntityLivingBase living = (EntityLivingBase)entity;
            if (living instanceof EntityTitan) {
                return false;
            } else if ((TheTitans.equippedAll(living, TitanItems.demontiumArmorSet) || TheTitans.equippedAll(living, TitanItems.harcadiumArmorSet) || TheTitans.equippedAll(living, TitanItems.withreniumArmorSet) || TheTitans.equippedAll(living, TitanItems.titanusArmorSet) || TheTitans.equippedAll(living, TitanItems.voidArmorSet) || TheTitans.equippedAll(living, TitanItems.adminiumArmorSet)) && living instanceof EntityPlayer) {
                return false;
            } else {
                return living.isEntityInvulnerable() || living.getAbsorptionAmount() > 10000.0F || living.isPotionActive(Potion.resistance) && living.getActivePotionEffect(Potion.resistance).getAmplifier() > 4 || living instanceof EntityPlayer && ((EntityPlayer) entity).capabilities.disableDamage;
            }
        } else {
            return false;
        }
    }

    protected boolean isEntity(Entity entity, Class<?>... clazzes) {
        if (entity != null) {
            for (Class<?> clazz : clazzes) {
                if (clazz.equals(entity.getClass())) {
                    return true;
                }
            }

        }
        return false;
    }

    protected int recoveryTime() {
        return 420;
    }

    public boolean shouldCrush() {
        return false;
    }

    public List getAreaAttack(Entity center, float forwardoffset, float area, float height, boolean followpitch, EntityTitanPart bodypart) {
        double d8 = this.getAreaMP(forwardoffset);
        Vec3 vec3 = this.getLook(1.0F);
        double dx = vec3.xCoord * d8;
        double dy = !followpitch ? (double)0.0F : vec3.yCoord * d8;
        double dz = vec3.zCoord * d8;
        if (bodypart != null) {
            this.collideWithEntities(bodypart, this.worldObj.getEntitiesWithinAABBExcludingEntity(this, bodypart.boundingBox.expand(this.getAreaMP(area * 2.0F), this.getAreaMP(height * 2.0F), this.getAreaMP(area * 2.0F))));
        }

        return this.worldObj.getEntitiesWithinAABBExcludingEntity(this, center.boundingBox.expand(this.getAreaMP(area), this.getAreaMP(height), this.getAreaMP(area)).offset(dx, dy, dz));
    }

    public void doAreaAttack(EntityLivingBase target, EntityTitanPart bodypart, double shake, float launchvalue, float attack, int knockback, float forwardoffset, float area, float height, boolean followpitch) {
        if (TheTitans.isQuackos(target)) {
            target = null;
        }

        if (target != null && target.isEntityAlive()) {
            if (target != this) {
                this.attackChoosenEntity(target, (float)this.getAttackValue(attack), this.getKnockbackAmount() + knockback);
            }

            this.shakeNearbyPlayerCameras(shake);
            List hitarea = this.getAreaAttack(target, forwardoffset, area, height, followpitch, bodypart);
            if (!hitarea.isEmpty()) {
                for (Object o : hitarea) {
                    Entity caughtmob = (Entity) o;
                    if (this.canAttackClass(caughtmob.getClass()) && !TheTitans.isADudEntity(caughtmob) && !TheTitans.isQuackos(caughtmob)) {
                        if (!(caughtmob instanceof EntityTitan)) {
                            caughtmob.motionY += launchvalue + this.rand.nextFloat() * launchvalue;
                        }

                        this.attackChoosenEntity(caughtmob, (float) this.getAttackValue(attack), this.getKnockbackAmount() + knockback);
                    }
                }
            }
        }

    }
}
