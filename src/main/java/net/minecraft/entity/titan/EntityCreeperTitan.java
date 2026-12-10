// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan;

import net.minecraft.entity.misc.EntityWitherTurret;
import net.minecraft.theTitans.client.ClientProxy;
import net.minecraft.theTitans.world.WorldProviderVoid;
import net.minecraft.theTitans.world.WorldProviderNowhere;
import net.minecraft.world.WorldProviderEnd;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.misc.EntityItemBomb;
import net.minecraft.entity.misc.EntityXPBomb;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.util.StatCollector;
import net.minecraft.entity.EntityList;
import net.minecraft.theTitans.common.api.DamageSourceExtra;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.Potion;
import net.minecraftforge.common.ForgeHooks;
import net.minecraft.world.EnumDifficulty;
import java.util.ArrayList;
import com.google.common.collect.Lists;
import net.minecraft.util.DamageSource;
import java.util.List;
import net.minecraft.util.Vec3;
import net.minecraft.world.storage.WorldInfo;
import net.minecraft.world.WorldServer;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.entity.titan.minion.EntityCreeperMinion;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.entity.projectile.EntityTitanFireball;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.misc.EntityGammaLightning;
import net.minecraft.server.MinecraftServer;
import net.minecraft.init.Blocks;
import net.minecraft.stats.StatBase;
import net.minecraft.theTitans.init.TitansAchievments;
import net.minecraft.theTitans.common.events.EventData;
import net.minecraft.entity.Entity;
import thehippomaster.AnimationAPI.AnimationAPI;
import net.minecraft.entity.deity.IDeity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.titan.ai.EntityAITitanLookIdle;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.titan.ai.EntityAITitanWatchClosest;
import net.minecraft.entity.titan.ai.EntityAITitanWander;
import net.minecraft.entity.titan.animation.creepertitan.AnimationCreeperTitanAttack3;
import net.minecraft.entity.titan.animation.creepertitan.AnimationCreeperTitanAttack1;
import net.minecraft.entity.titan.animation.creepertitan.AnimationCreeperTitanAttack2;
import net.minecraft.entity.titan.animation.creepertitan.AnimationCreeperTitanAntiTitanAttack;
import net.minecraft.entity.titan.animation.creepertitan.AnimationCreeperTitanAttack4;
import net.minecraft.entity.titan.animation.creepertitan.AnimationCreeperTitanSpit;
import net.minecraft.entity.titan.animation.creepertitan.AnimationCreeperTitanThunderClap;
import net.minecraft.entity.titan.animation.creepertitan.AnimationCreeperTitanStunned;
import net.minecraft.entity.titan.animation.creepertitan.AnimationCreeperTitanDeath;
import net.minecraft.entity.titan.animation.creepertitan.AnimationCreeperTitanCreation;
import net.minecraft.entity.titan.ai.EntityAICreeperTitanSwell;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.titan.ai.EntityAINearestTargetTitan;
import net.minecraft.world.World;
import thehippomaster.AnimationAPI.IAnimatedEntity;

public class EntityCreeperTitan extends EntityTitan implements IAnimatedEntity, ITitanHitbox
{
    public int damageToLegs;
    private int lastActiveTime;
    private int timeSinceIgnited;
    private int fuseTime;
    public final EntityTitanPart head;
    public final EntityTitanPart body;
    public final EntityTitanPart leg1;
    public final EntityTitanPart leg2;
    public final EntityTitanPart leg3;
    public final EntityTitanPart leg4;
    
    public EntityCreeperTitan(final World worldIn) {
        super(worldIn);
        this.fuseTime = 200;
        this.head = new EntityTitanPart(worldIn, this, "head", 8.0f, 8.0f);
        this.body = new EntityTitanPart(worldIn, this, "body", 7.0f, 12.0f);
        this.leg1 = new EntityTitanPart(worldIn, this, "leg1", 4.5f, 8.0f);
        this.leg2 = new EntityTitanPart(worldIn, this, "leg2", 4.5f, 8.0f);
        this.leg3 = new EntityTitanPart(worldIn, this, "leg3", 4.5f, 8.0f);
        this.leg4 = new EntityTitanPart(worldIn, this, "leg4", 4.5f, 8.0f);
        this.partArray.add(this.head);
        this.partArray.add(this.body);
        this.partArray.add(this.leg1);
        this.partArray.add(this.leg2);
        this.partArray.add(this.leg3);
        this.partArray.add(this.leg4);
        this.setSize(this.getAreaMP(0.5f), this.getAreaMP(1.625f));
        this.experienceValue = 50000;
        this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityIronGolemTitan.class, 0, false));
        this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntitySnowGolemTitan.class, 0, false));
    }
    
    @Override
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(16, (byte)(-1));
        this.dataWatcher.addObject(17, (byte)0);
    }
    
    @Override
    public void writeEntityToNBT(final NBTTagCompound tagCompound) {
        super.writeEntityToNBT(tagCompound);
        if (this.dataWatcher.getWatchableObjectByte(17) == 1) {
            tagCompound.setBoolean("Charged", true);
        }
        tagCompound.setInteger("DamageToLegs", this.damageToLegs);
        tagCompound.setShort("Fuse", (short)this.fuseTime);
        tagCompound.setBoolean("Stunned", this.isStunned);
    }
    
    @Override
    public void readEntityFromNBT(final NBTTagCompound tagCompund) {
        super.readEntityFromNBT(tagCompund);
        this.dataWatcher.updateObject(17, (byte)(tagCompund.getBoolean("Charged") ? 1 : 0));
        if (tagCompund.hasKey("DamageToLegs", 99)) {
            this.damageToLegs = tagCompund.getInteger("DamageToLegs");
        }
        this.isStunned = tagCompund.getBoolean("Stunned");
        if (tagCompund.hasKey("Fuse", 99)) {
            this.fuseTime = tagCompund.getShort("Fuse");
        }
    }
    
    @Override
    protected void applyEntityAI() {
        this.tasks.addTask(0, new EntityAICreeperTitanSwell(this));
        this.tasks.addTask(1, new AnimationCreeperTitanCreation(this));
        this.tasks.addTask(1, new AnimationCreeperTitanDeath(this));
        this.tasks.addTask(1, new AnimationCreeperTitanStunned(this));
        this.tasks.addTask(1, new AnimationCreeperTitanThunderClap(this));
        this.tasks.addTask(1, new AnimationCreeperTitanSpit(this));
        this.tasks.addTask(1, new AnimationCreeperTitanAttack4(this));
        this.tasks.addTask(1, new AnimationCreeperTitanAntiTitanAttack(this));
        this.tasks.addTask(1, new AnimationCreeperTitanAttack2(this));
        this.tasks.addTask(1, new AnimationCreeperTitanAttack1(this));
        this.tasks.addTask(1, new AnimationCreeperTitanAttack3(this));
        this.tasks.addTask(6, new EntityAITitanWander(this, 300));
        this.tasks.addTask(7, new EntityAITitanWatchClosest(this, EntityTitanSpirit.class, 128.0f));
        this.tasks.addTask(8, new EntityAITitanWatchClosest(this, EntityTitan.class, 128.0f));
        this.tasks.addTask(9, new EntityAITitanWatchClosest(this, EntityPlayer.class, 64.0f));
        this.tasks.addTask(10, new EntityAITitanLookIdle(this));
        this.targetTasks.addTask(1, new EntityAIHurtByTarget(this, true));
        if (TheTitans.TitansFFAMode) {
            this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IDeity.CreeperTitanSorter));
        }
        else {
            this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IDeity.SearchForAThingToKill));
        }
    }
    
    @Override
    public double getHealthValue() {
        switch (this.getTitanVariant()) {
            case 1: {
                return super.getHealthValue() * 25.0;
            }
            case 2: {
                return super.getHealthValue() * 15.0;
            }
            case 3: {
                return super.getHealthValue() * 30.0;
            }
            case 4: {
                return super.getHealthValue() * 40.0;
            }
            default: {
                return super.getHealthValue() * 20.0;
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
        final int ran = this.rand.nextInt(3);
        if (this.getPowered()) {
            switch (this.getTitanVariant()) {
                case 1: {
                    return (ran == 2) ? 16729149 : ((ran == 1) ? 14560808 : 11736850);
                }
                case 2: {
                    return (ran == 2) ? 13631487 : ((ran == 1) ? 14942207 : 16777215);
                }
                case 3: {
                    return (ran == 2) ? 8716438 : ((ran == 1) ? 10944701 : 12976352);
                }
                case 4: {
                    return (ran == 2) ? 2757422 : ((ran == 1) ? 3414328 : 3612219);
                }
                default: {
                    return (ran == 2) ? 681970 : ((ran == 1) ? 695794 : 712944);
                }
            }
        }
        else {
            switch (this.getTitanVariant()) {
                case 1: {
                    return 5988449;
                }
                case 2: {
                    return 16777215;
                }
                case 3: {
                    return 15760127;
                }
                case 4: {
                    return 3612219;
                }
                default: {
                    return 6946631;
                }
            }
        }
    }
    
    @Override
    public void onLivingUpdate() {
        this.meleeTitan = true;
        if (this.motionY > 3.0) {
            this.motionY *= 0.8;
        }
        if (!this.isRiding() && !this.getWaiting() && !this.isStunned && this.getAnimID() == 0) {
            this.titanFly(0.625f * this.getTitanSizeMultiplier(), 0.125f * this.getTitanSizeMultiplier(), 0.25 * this.getTitanSizeMultiplier());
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
            if (this.getAnimID() == 13 && this.getAnimTick() == 1) {
                this.playSound("thetitans:titanBirth", 1000.0f, 1.0f);
            }
            if (this.getAnimID() == 13 && this.getAnimTick() == 10) {
                this.playSound("thetitans:titanCreeperAwaken", this.getSoundVolume(), 1.0f);
            }
            if (this.getAnimID() == 13 && this.getAnimTick() == 130) {
                this.playSound("thetitans:titanRumble", this.getSoundVolume(), 1.0f);
            }
            if (this.getAnimID() == 13 && this.getAnimTick() == 160) {
                this.playSound("thetitans:titanCreeperBeginMove", this.getSoundVolume(), 1.0f);
            }
            if (this.getAnimID() == 13 && (this.getAnimTick() == 260 || this.getAnimTick() == 261 || this.getAnimTick() == 390 || this.getAnimTick() == 410)) {
                this.func_145780_a(0, 0, 0, Blocks.stone);
                this.playSound("thetitans:titanPress", this.getSoundVolume(), 1.0f);
            }
            if (this.getAnimID() != 13 && this.getPowered() && !this.isStunned) {
                final WorldServer worldserver = MinecraftServer.getServer().worldServers[0];
                final WorldInfo worldinfo = worldserver.getWorldInfo();
                if (this.rand.nextInt(20) == 0) {
                    final EntityGammaLightning entitylightning = new EntityGammaLightning(this.worldObj, this.posX, this.head.posY + 4.0, this.posZ, 0.0f, 0.5f, 1.0f);
                    this.worldObj.addWeatherEffect(entitylightning);
                }
                if (this.rand.nextInt(40) == 0) {
                    for (int l = 0; l < 50; ++l) {
                        final int i = MathHelper.floor_double(this.posX);
                        final int j = MathHelper.floor_double(this.posY);
                        final int k = MathHelper.floor_double(this.posZ);
                        final int i2 = i + MathHelper.getRandomIntegerInRange(this.rand, 10, 100) * MathHelper.getRandomIntegerInRange(this.rand, -1, 1);
                        final int j2 = j + MathHelper.getRandomIntegerInRange(this.rand, 10, 100) * MathHelper.getRandomIntegerInRange(this.rand, -1, 1);
                        final int k2 = k + MathHelper.getRandomIntegerInRange(this.rand, 10, 100) * MathHelper.getRandomIntegerInRange(this.rand, -1, 1);
                        final EntityGammaLightning entitylightning2 = new EntityGammaLightning(this.worldObj, i2, j2, k2, 0.0f, 0.5f, 1.0f);
                        if (World.doesBlockHaveSolidTopSurface(this.worldObj, i2, j2 - 1, k2) && this.worldObj.checkNoEntityCollision(entitylightning2.boundingBox) && this.worldObj.getCollidingBoundingBoxes(entitylightning2, entitylightning2.boundingBox).isEmpty() && !this.worldObj.isAnyLiquid(entitylightning2.boundingBox)) {
                            this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, i2, j2, k2, 0.0f, 0.5f, 1.0f));
                        }
                    }
                }
            }
        }
        if (this.isStunned) {
            this.setAttackTarget(null);
            AnimationAPI.sendAnimPacket(this, 8);
        }
        if (this.getAnimID() == 10) {
            if (this.getAnimTick() == 50 || this.getAnimTick() == 70 || this.getAnimTick() == 100) {
                this.func_145780_a(0, 0, 0, Blocks.stone);
            }
            if (this.getAnimTick() == 120) {
                this.shakeNearbyPlayerCameras(10.0);
                this.playSound("thetitans:titanFall", 20.0f, 1.0f);
                this.playSound("thetitans:groundSmash", 20.0f, 1.0f);
            }
            if (this.getAnimTick() == 160) {
                this.shakeNearbyPlayerCameras(10.0);
                this.playSound("thetitans:titanFall", 20.0f, 1.0f);
            }
        }
        if (this.getAnimID() == 8) {
            if (this.getAnimTick() == 120) {
                this.shakeNearbyPlayerCameras(10.0);
                this.playSound("thetitans:groundSmash", 8.0f, 0.9f);
                this.playSound("thetitans:titanFall", 10.0f, 1.0f);
            }
            if (this.getAnimTick() == 20) {
                this.playSound("thetitans:titanCreeperStun", this.getSoundVolume(), this.getSoundPitch());
            }
            this.isStunned = this.getAnimTick() <= 500;
            this.setAttackTarget(null);
        }
        if (this.isStunned || this.deathTicks > 0) {
            this.motionX *= 0.0;
            this.motionZ *= 0.0;
        }
        if (!AnimationAPI.isEffectiveClient() && this.getAttackTarget() != null && !this.isStunned && this.getAnimID() == 0) {
            final double d0 = this.getDistanceToEntity(this.getAttackTarget());
            if (d0 < this.getMeleeRange()) {
                switch (this.rand.nextInt(4)) {
                    case 0: {
                        AnimationAPI.sendAnimPacket(this, 3);
                        this.setAnimID(3);
                        break;
                    }
                    case 1: {
                        AnimationAPI.sendAnimPacket(this, 2);
                        this.setAnimID(2);
                        break;
                    }
                    case 2: {
                        if (d0 <= this.getAreaMP(1.0f)) {
                            AnimationAPI.sendAnimPacket(this, 5);
                            this.setAnimID(5);
                            break;
                        }
                        AnimationAPI.sendAnimPacket(this, 4);
                        this.setAnimID(4);
                        break;
                    }
                    case 3: {
                        AnimationAPI.sendAnimPacket(this, 4);
                        this.setAnimID(4);
                        break;
                    }
                    case 4: {
                        if (this.getAttackTarget().height >= this.height - 12.0f || this.posY + this.getEyeHeight() < this.getAttackTarget().posY + this.getAttackTarget().getEyeHeight()) {
                            AnimationAPI.sendAnimPacket(this, 1);
                            this.setAnimID(1);
                            break;
                        }
                        AnimationAPI.sendAnimPacket(this, 3);
                        this.setAnimID(3);
                        break;
                    }
                }
            }
            else if (this.getAnimID() == 0 && this.getRNG().nextInt(100) == 0) {
                switch (this.rand.nextInt(3)) {
                    case 0: {
                        AnimationAPI.sendAnimPacket(this, 7);
                        this.setAnimID(7);
                        break;
                    }
                    default: {
                        AnimationAPI.sendAnimPacket(this, 6);
                        this.setAnimID(6);
                        break;
                    }
                }
            }
        }
        if (this.getAnimID() == 6 && this.getAnimTick() <= 50 && this.getAnimTick() >= 20 && this.getAttackTarget() != null) {
            for (int it = this.getPowered() ? (5 + this.rand.nextInt(5)) : (2 + this.rand.nextInt(2)), m = 0; m < it; ++m) {
                switch (this.rand.nextInt(3)) {
                    case 0: {
                        final Vec3 vec3 = this.getLook(1.0f);
                        final double d2 = this.getAttackTarget().posX + (this.getRNG().nextFloat() * 2.0f - 1.0f) * this.getAreaMP(0.25f) - this.posX + vec3.xCoord * (0.5 * this.getTitanSizeMultiplier());
                        final double d3 = this.getAttackTarget().posY - this.getAreaMP(0.5f) + (this.getRNG().nextFloat() * 2.0f - 1.0f) * this.getAreaMP(0.25f) - (this.posY - this.getAreaMP(0.4f) + this.getEyeHeight());
                        final double d4 = this.getAttackTarget().posZ + (this.getRNG().nextFloat() * 2.0f - 1.0f) * this.getAreaMP(0.25f) - this.posZ + vec3.zCoord * (0.5 * this.getTitanSizeMultiplier());
                        final EntityTitanFireball entitylargefireball = new EntityTitanFireball(this.worldObj, this, d2, d3, d4, 1);
                        entitylargefireball.posX = this.posX + vec3.xCoord * (0.5 * this.getTitanSizeMultiplier());
                        entitylargefireball.posY = this.posY - this.getAreaMP(0.4f) + this.getEyeHeight();
                        entitylargefireball.posZ = this.posZ + vec3.zCoord * (0.5 * this.getTitanSizeMultiplier());
                        this.worldObj.spawnEntityInWorld(entitylargefireball);
                        entitylargefireball.setFireballID(1);
                        this.playSound("thetitans:titanGhastFireball", 100.0f, 1.25f);
                        break;
                    }
                    case 1: {
                        if (!this.worldObj.isRemote) {
                            final EntityTNTPrimed entitytntprimed = new EntityTNTPrimed(this.worldObj, this.getAttackTarget().posX + 0.5 + (this.getRNG().nextFloat() * 2.0f - 1.0f) * 32.0f, this.getAttackTarget().posY + 32.0 + (this.getRNG().nextFloat() * 2.0f - 1.0f) * 32.0f, this.getAttackTarget().posZ + 0.5 + (this.getRNG().nextFloat() * 2.0f - 1.0f) * 32.0f, this);
                            this.worldObj.spawnEntityInWorld(entitytntprimed);
                            this.playSound("game.tnt.primed", 1.0f, 1.0f);
                            entitytntprimed.fuse = 100 + this.rand.nextInt(60);
                            break;
                        }
                        break;
                    }
                }
            }
        }
        final List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(100.0, 100.0, 100.0));
        if (list != null && !list.isEmpty() && this.ticksExisted % 20 == 0) {
            for (Object o : list) {
                final Entity entity = (Entity) o;
                if (entity != null && this.getPowered() && entity instanceof EntityCreeperMinion) {
                    if (!((EntityCreeperMinion) entity).getPowered()) {
                        this.worldObj.addWeatherEffect(new EntityLightningBolt(this.worldObj, entity.posX, entity.posY + entity.height, entity.posZ));
                    } else {
                        ((EntityCreeperMinion) entity).heal(5.0f);
                    }
                }
            }
        }
        if (this.getAttackTarget() != null && this.getAttackTarget() instanceof EntityPlayer && this.getAttackTarget().getCommandSenderName().equals("Boom337317")) {
            this.setAttackTarget(null);
        }
        if (this.getAttackTarget() != null && this.onGround && !this.isStunned && this.getAnimID() == 0) {
            int in;
            if (this.getPowered()) {
                in = 50;
            }
            else {
                in = 600;
            }
            if (this.rand.nextInt(in) == 0) {
                if (this.rand.nextInt(4) == 0) {
                    this.jump();
                    final double d5 = this.getAttackTarget().posX - this.posX;
                    final double d6 = this.getAttackTarget().posZ - this.posZ;
                    final float f21 = MathHelper.sqrt_double(d5 * d5 + d6 * d6);
                    final double hor = f21 / 16.0f;
                    final double ver = 2.0;
                    this.motionX = d5 / f21 * hor * hor + this.motionX * hor;
                    this.motionZ = d6 / f21 * hor * hor + this.motionZ * hor;
                    this.motionY = ver;
                }
                else {
                    this.jumpAtEntity(this.getAttackTarget());
                }
            }
        }
        if (this.getAttackTarget() != null && !(this.getAttackTarget() instanceof EntityTitan) && ((this.rand.nextInt(30) == 0 && this.getPowered()) || (this.rand.nextInt(150) == 0 && !this.getPowered())) && !this.isStunned) {
            this.doLightningAttackToEntity(this);
            this.doLightningAttackToEntity(this.getAttackTarget());
        }
        super.onLivingUpdate();
    }
    
    @Override
    protected void onTitanDeathUpdate() {
        if (this.timeSinceIgnited >= this.fuseTime) {
            this.deathTicks = 200;
            this.setDead();
        }
        else {
            this.setHealth(this.getTitanHealth());
            if (this.getTitanHealth() <= 0.0) {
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
            if (this.deathTicks < 300) {
                this.timeSinceIgnited = 0;
            }
            if (this.deathTicks >= 300) {
                if (this.timeSinceIgnited == 1) {
                    this.playSound("thetitans:titanCreeperWarning", Float.MAX_VALUE, 1.0f);
                }
                ++this.timeSinceIgnited;
                this.setCreeperState(1);
                final float f = (this.rand.nextFloat() - 0.5f) * 16.0f;
                final float f2 = (this.rand.nextFloat() - 0.5f) * 12.0f;
                final float f3 = (this.rand.nextFloat() - 0.5f) * 16.0f;
                this.worldObj.spawnParticle("hugeexplosion", this.posX + f, this.posY + 2.0 + f2, this.posZ + f3, 0.0, 0.0, 0.0);
            }
            if (this.timeSinceIgnited >= this.fuseTime) {
                this.deathTicks = 200;
                this.setDead();
            }
        }
    }
    
    @Override
    protected void onHitboxUpdate() {
        if (this.ticksExisted > 5) {
            this.setSize(this.getAreaMP(0.5f), this.getAreaMP(1.625f));
            final EntityTitanPart head = this.head;
            final EntityTitanPart head2 = this.head;
            final float n = 0.5f * this.getTitanSizeMultiplier();
            head2.width = n;
            head.height = n;
            this.body.height = 0.75f * this.getTitanSizeMultiplier();
            this.body.width = 0.4f * this.getTitanSizeMultiplier();
            final EntityTitanPart leg1 = this.leg1;
            final EntityTitanPart leg2 = this.leg2;
            final EntityTitanPart leg3 = this.leg3;
            final EntityTitanPart leg4 = this.leg4;
            final float n2 = 0.5f * this.getTitanSizeMultiplier();
            leg4.height = n2;
            leg3.height = n2;
            leg2.height = n2;
            leg1.height = n2;
            final EntityTitanPart leg5 = this.leg1;
            final EntityTitanPart leg6 = this.leg2;
            final EntityTitanPart leg7 = this.leg3;
            final EntityTitanPart leg8 = this.leg4;
            final float n3 = 0.28125f * this.getTitanSizeMultiplier();
            leg8.width = n3;
            leg7.width = n3;
            leg6.width = n3;
            leg5.width = n3;
            final float f = this.renderYawOffset * 3.1415927f / 180.0f;
            final float f2 = MathHelper.sin(f);
            final float f3 = MathHelper.cos(f);
            final float dis = 0.34375f * this.getTitanSizeMultiplier();
            final float offset = ((this.getAnimID() == 3 && this.getAnimTick() > 30 && this.getAnimTick() < 70) || (this.getAnimID() == 7 && this.getAnimTick() > 30 && this.getAnimTick() < 130)) ? (0.375f * this.getTitanSizeMultiplier()) : 0.0f;
            this.head.setLocationAndAngles(this.posX, this.posY + ((this.getAnimID() == 8) ? (0.75f * this.getTitanSizeMultiplier()) : (1.125f * this.getTitanSizeMultiplier())), this.posZ, 0.0f, 0.0f);
            this.body.setLocationAndAngles(this.posX, this.posY + ((this.getAnimID() == 8) ? 0.0 : (0.375f * this.getTitanSizeMultiplier())), this.posZ, 0.0f, 0.0f);
            this.leg1.setLocationAndAngles(this.posX - f2 * dis + f3 * dis, this.posY + offset, this.posZ + f3 * dis + f2 * dis, 0.0f, 0.0f);
            this.leg2.setLocationAndAngles(this.posX - f2 * dis - f3 * dis, this.posY + offset, this.posZ + f3 * dis - f2 * dis, 0.0f, 0.0f);
            this.leg3.setLocationAndAngles(this.posX + f2 * dis + f3 * dis, this.posY, this.posZ - f3 * dis + f2 * dis, 0.0f, 0.0f);
            this.leg4.setLocationAndAngles(this.posX + f2 * dis - f3 * dis, this.posY, this.posZ - f3 * dis - f2 * dis, 0.0f, 0.0f);
        }
        super.onHitboxUpdate();
    }
    
    @Override
    protected void onAnimationUpdate() {
    }
    
    public boolean canAttackClass(final Class p_70686_1_) {
        return p_70686_1_ != this.head.getClass() && p_70686_1_ != this.body.getClass() && p_70686_1_ != this.leg1.getClass() && p_70686_1_ != this.leg2.getClass() && p_70686_1_ != this.leg3.getClass() && p_70686_1_ != this.leg4.getClass() && p_70686_1_ != EntityCreeperMinion.class && p_70686_1_ != EntityCreeperTitan.class;
    }
    
    @Override
    public boolean isArmored() {
        return this.getPowered();
    }
    
    @Override
    public boolean getCanSpawnHere() {
        return this.rand.nextInt(250) == 0 && this.worldObj.difficultySetting != EnumDifficulty.PEACEFUL && this.isValidLightLevel();
    }
    
    @Override
    public int getMinionSpawnRate() {
        return TheTitans.CreeperTitanMinionSpawnrate;
    }
    
    @Override
    public int getParticleCount() {
        if (this.getPowered()) {
            return 28;
        }
        return super.getParticleCount();
    }
    
    @Override
    public boolean canBeHurtByPlayer() {
        return this.isStunned && !this.isEntityInvulnerable();
    }
    
    public float getEyeHeight() {
        return 0.9076923f * this.height;
    }
    
    @Override
    public EnumTitanStatus getTitanStatus() {
        return EnumTitanStatus.AVERAGE;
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
        final int i = MathHelper.ceiling_float_int(p_70069_1_ - 32.0f - f1);
        this.playSound("thetitans:titanSlam", 1.0f + i, 1.0f);
        if (i > 0) {
            this.shakeNearbyPlayerCameras(i);
            this.playSound("thetitans:groundSmash", 20.0f, 1.0f);
            this.playSound("thetitans:titanland", 10000.0f, 1.0f);
            this.playSound("thetitans:titanStrike", 10.0f, 1.0f);
            this.destroyBlocksInAABBTopless(this.boundingBox.expand(24.0, 1.0, 24.0));
            this.collideWithEntities(this.body, this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(24.0, 4.0, 24.0)));
            final List<?> list11 = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(48.0, 4.0, 48.0));
            if (list11 != null && !list11.isEmpty()) {
                for (Object o : list11) {
                    final Entity entity = (Entity) o;
                    if (entity instanceof EntityLivingBase && this.canAttackClass(entity.getClass()) && !(entity instanceof EntityTitan)) {
                        float smash = 50.0f - this.getDistanceToEntity(entity);
                        if (smash <= 1.0f) {
                            smash = 1.0f;
                        }
                        entity.attackEntityFrom(DamageSource.causeMobDamage(this), smash);
                        final double d0 = this.boundingBox.minX + this.boundingBox.maxX;
                        final double d2 = this.boundingBox.minZ + this.boundingBox.maxZ;
                        final double d3 = entity.posX - d0;
                        final double d4 = entity.posZ - d2;
                        final double d5 = d3 * d3 + d4 * d4;
                        entity.addVelocity(d3 / d5 * 8.0, 1.0, d4 / d5 * 8.0);
                        if (!this.worldObj.isRemote && this.isEntityAlive() && !this.isStunned) {
                            this.collideWithEntities(this.body, this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(16.0, 1.0, 16.0)));
                        }
                    }
                }
            }
        }
        if (this.getCreeperState() > 0) {
            this.timeSinceIgnited += 20;
        }
    }
    
    @Override
    public double getSpeed() {
        return (this.getPowered() ? 0.375 : 0.25) / 6.0;
    }
    
    @Override
    public void addAdditionAttackEffects(final Entity damagedEntity) {
        super.addAdditionAttackEffects(damagedEntity);
        if (this.getPowered() && damagedEntity instanceof EntityLivingBase && this.isEntityAlive()) {
            this.worldObj.playSoundEffect(this.posX, this.posY, this.posZ, "ambient.weather.thunder", 10000.0f, 0.8f + this.rand.nextFloat() * 0.2f);
            this.worldObj.playSoundEffect(this.posX, this.posY, this.posZ, "ambient.weather.thunder", 10000.0f, 0.8f + this.rand.nextFloat() * 0.2f);
            damagedEntity.attackEntityFrom(DamageSourceExtra.lightningBolt, 49.0f);
            this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, this.posX, this.posY + this.getEyeHeight(), this.posZ, 0.0f, 0.5f, 1.0f));
            this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, damagedEntity.posX, damagedEntity.posY, damagedEntity.posZ, 0.0f, 0.5f, 1.0f));
        }
    }
    
    @Override
    public boolean shouldMove() {
        return !this.isStunned && super.shouldMove();
    }
    
    public String getCommandSenderName() {
        return StatCollector.translateToLocal("entity." + EntityList.getEntityString(this) + "." + this.getTitanVariant() + ".name");
    }
    
    public void doLightningAttackToEntity(final Entity p_70652_1_) {
        if (this.getPowered()) {
            this.worldObj.playSoundEffect(p_70652_1_.posX, p_70652_1_.posY + p_70652_1_.getEyeHeight(), p_70652_1_.posZ, "ambient.weather.thunder", 10000.0f, 0.8f + this.rand.nextFloat() * 0.2f);
            this.worldObj.playSoundEffect(this.posX, this.posY + this.getEyeHeight(), this.posZ, "ambient.weather.thunder", 10000.0f, 0.8f + this.rand.nextFloat() * 0.2f);
            this.worldObj.newExplosion(this, p_70652_1_.posX, p_70652_1_.posY + p_70652_1_.getEyeHeight(), p_70652_1_.posZ, 8.0f, false, false);
            this.worldObj.newExplosion(this, this.posX, this.posY + this.getEyeHeight(), this.posZ, 4.0f, false, false);
            p_70652_1_.attackEntityFrom(DamageSourceExtra.lightningBolt, 49.0f);
            final float f = (float)this.getAttackValue(5.0);
            final int i = this.getKnockbackAmount();
            if (p_70652_1_ != this) {
                this.attackChoosenEntity(p_70652_1_, f, i);
            }
            this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, this.posX, this.posY + this.getEyeHeight(), this.posZ, 0.0f, 0.5f, 1.0f));
            this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, p_70652_1_.posX, p_70652_1_.posY, p_70652_1_.posZ, 0.0f, 0.5f, 1.0f));
        }
        else if (!this.getPowered()) {
            this.worldObj.newExplosion(this, p_70652_1_.posX, p_70652_1_.posY + p_70652_1_.getEyeHeight(), p_70652_1_.posZ, 4.0f, false, false);
            this.worldObj.newExplosion(this, this.posX, this.posY + this.getEyeHeight(), this.posZ, 2.0f, false, false);
            p_70652_1_.attackEntityFrom(DamageSourceExtra.lightningBolt, 49.0f);
            final float f = (float)this.getAttackValue(2.0);
            final int i = this.getKnockbackAmount();
            if (p_70652_1_ != this) {
                this.attackChoosenEntity(p_70652_1_, f, i);
            }
            this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, this.posX, this.posY + this.getEyeHeight(), this.posZ, 0.0f, 0.5f, 0.25f));
            this.worldObj.addWeatherEffect(new EntityGammaLightning(this.worldObj, p_70652_1_.posX, p_70652_1_.posY, p_70652_1_.posZ, 0.0f, 0.5f, 0.25f));
        }
    }
    
    @Override
    public boolean attackEntityAsMob(final Entity p_70652_1_) {
        return false;
    }
    
    @Override
    public double getMeleeRange() {
        return this.width + 1.25 * this.getTitanSizeMultiplier();
    }
    
    protected String getLivingSound() {
        return (this.isStunned || this.getWaiting() || this.getAnimID() == 13) ? null : "thetitans:titanCreeperLiving";
    }
    
    @Override
    protected String getHurtSound() {
        return "thetitans:titanCreeperGrunt";
    }
    
    @Override
    protected String getDeathSound() {
        return "thetitans:titanCreeperDeath";
    }
    
    protected void func_145780_a(final int p_145780_1_, final int p_145780_2_, final int p_145780_3_, final Block p_145780_4_) {
        this.playSound("thetitans:titanStep", 10.0f, 1.1f);
        this.playSound("thetitans:titanStep", 10.0f, 1.1f);
        this.shakeNearbyPlayerCameras(4.0);
        this.shakeNearbyPlayerCameras(4.0);
        if (!this.getWaiting() && this.getAnimID() != 13) {
            if (this.footID == 0) {
                this.destroyBlocksInAABB(this.leg1.boundingBox.offset(0.0, -1.0, 0.0));
                this.destroyBlocksInAABB(this.leg4.boundingBox.offset(0.0, -1.0, 0.0));
                ++this.footID;
            }
            else {
                this.destroyBlocksInAABB(this.leg2.boundingBox.offset(0.0, -1.0, 0.0));
                this.destroyBlocksInAABB(this.leg3.boundingBox.offset(0.0, -1.0, 0.0));
                this.footID = 0;
            }
        }
    }
    
    @Override
    public StatBase getAchievement() {
        return TitansAchievments.creepertitan;
    }
    
    public void setPowered(final boolean powered) {
        this.dataWatcher.updateObject(17, (byte)(powered ? 1 : 0));
    }
    
    public boolean getPowered() {
        return this.dataWatcher.getWatchableObjectByte(17) == 1;
    }
    
    @SideOnly(Side.CLIENT)
    public float getCreeperFlashIntensity(final float p_70831_1_) {
        return (this.lastActiveTime + (this.timeSinceIgnited - this.lastActiveTime) * p_70831_1_) / (this.fuseTime - 2);
    }
    
    protected Item getDropItem() {
        return Items.gunpowder;
    }
    
    protected void dropFewItems(final boolean p_70628_1_, final int p_70628_2_) {
        if (this.deathTicks > 0) {
            for (int x = 0; x < (this.getPowered() ? 60 : 16); ++x) {
                final EntityXPBomb entitylargefireball = new EntityXPBomb(this.worldObj, this.posX, this.posY + 4.0, this.posZ);
                entitylargefireball.setPosition(this.posX, this.posY + 4.0, this.posZ);
                ++entitylargefireball.motionY;
                entitylargefireball.setXPCount(16000);
                this.worldObj.spawnEntityInWorld(entitylargefireball);
            }
            for (int x = 0; x < 8; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Items.gunpowder));
                itembomb.setItemCount(32 + this.rand.nextInt(32 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 4; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Blocks.tnt));
                itembomb.setItemCount(16 + this.rand.nextInt(16 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 2; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Items.coal));
                itembomb.setItemCount(16 + this.rand.nextInt(16 + p_70628_2_) + p_70628_2_);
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
    
    public int getCreeperState() {
        return this.dataWatcher.getWatchableObjectByte(16);
    }
    
    public void setCreeperState(final int p_70829_1_) {
        this.dataWatcher.updateObject(16, (byte)p_70829_1_);
    }
    
    @Override
    public IEntityLivingData onSpawnWithEgg(final IEntityLivingData p_180482_2_) {
        final IEntityLivingData p_180482_2_2 = super.onSpawnWithEgg(p_180482_2_);
        this.setWaiting(true);
        if (this.rand.nextInt(100) == 0) {
            this.setPowered(true);
        }
        if (this.worldObj.provider instanceof WorldProviderEnd) {
            this.setTitanVariant(3);
        }
        if (this.worldObj.provider instanceof WorldProviderNowhere || this.worldObj.provider instanceof WorldProviderVoid) {
            this.setTitanVariant(4);
        }
        return p_180482_2_2;
    }
    
    private void explode() {
        for (int i = 0; i < 1000; ++i) {
            final float f = (this.rand.nextFloat() - 0.5f) * 16.0f;
            final float f2 = (this.rand.nextFloat() - 0.5f) * 48.0f;
            final float f3 = (this.rand.nextFloat() - 0.5f) * 16.0f;
            this.worldObj.spawnParticle("hugeexplosion", this.posX + f, this.posY + f2, this.posZ + f3, this.rand.nextDouble() - 0.5, 0.0, this.rand.nextDouble() - 0.5);
        }
        this.playSound("thetitans:titanCreeperExplosion", Float.MAX_VALUE, 1.0f);
        this.playSound(this.getDeathSound(), this.getSoundVolume(), this.getSoundPitch());
        this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing");
        final double d1 = this.getPowered() ? (16.0 * this.getTitanSizeMultiplier()) : (8.0 * this.getTitanSizeMultiplier());
        final double d2 = this.getPowered() ? (64.0 * this.getTitanSizeMultiplier()) : (32.0 * this.getTitanSizeMultiplier());
        this.destroyBlocksInAABBGriefingBypass(this.boundingBox.expand(d1, d1, d1));
        this.playSound("thetitans:titanland", 10000.0f, 1.0f);
        for (int da = 0; da <= 10; ++da) {
            final List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(d1, d1, d1));
            if (list != null && !list.isEmpty()) {
                for (Object o : list) {
                    final Entity entity = (Entity) o;
                    if (entity != null && entity instanceof EntityLivingBase) {
                        if (entity instanceof EntityZombieTitan && ((EntityZombieTitan) entity).getTitanVariant() == 0) {
                            ((EntityZombieTitan) entity).setTitanVariant(3);
                        }
                        this.attackChoosenEntity(entity, (float) this.getAttackValue(50.0), 2);
                        entity.attackEntityFrom(DamageSourceExtra.causeCreeperTitanExplosionDamage(this), (float) this.getAttackValue(1.0));
                        entity.attackEntityFrom(new DamageSource("blindness").setDamageBypassesArmor().setDamageIsAbsolute(), (float) this.getAttackValue(1.0));
                        if (entity instanceof EntityCreeperTitan) {
                            ((EntityCreeperTitan) entity).heal(this.getPowered() ? 1000.0f : 500.0f);
                            ((EntityCreeperTitan) entity).setPowered(true);
                        }
                    }
                }
            }
        }
        final List<?> list2 = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(d2, d2, d2));
        if (list2 != null && !list2.isEmpty()) {
            for (Object o : list2) {
                final Entity entity2 = (Entity) o;
                if (this.worldObj.isRemote && entity2 instanceof EntityLivingBase) {
                    ((EntityLivingBase) entity2).addPotionEffect(new PotionEffect(ClientProxy.creeperTitanRadiation.id, 30000, 1));
                    if (this.getPowered()) {
                        ((EntityLivingBase) entity2).addPotionEffect(new PotionEffect(ClientProxy.electricJudgment.id, 30000, 3));
                    }
                }
            }
        }
    }
    
    public void func_175493_co() {
    }
    
    @Override
    protected void updateAITasks() {
        super.updateAITasks();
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
        if (this.isEntityInvulnerable()) {
            return false;
        }
        if (source.getDamageType().equals("lightningBolt") || source.getDamageType().equals("explosion") || source.getEntity() instanceof EntityCreeperMinion || source.getEntity() instanceof EntityCreeperTitan || (source.isExplosion() && !(source.getEntity() instanceof EntityWitherTurret))) {
            this.heal(amount);
            return false;
        }
        this.recentlyHit = 200;
        final Entity entity = source.getEntity();
        if (entity instanceof EntityLivingBase && !this.isEntityInvulnerable() && amount > 25.0f) {
            final List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(256.0, 256.0, 256.0));
            for (Object o : list) {
                final Entity entity2 = (Entity) o;
                if (entity2 instanceof EntityCreeperTitan) {
                    final EntityCreeperTitan entitypigzombie = (EntityCreeperTitan) entity2;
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
    public boolean attackEntityFromPart(final EntityTitanPart p_70965_1_, final DamageSource source, final float amount) {
        this.func_82195_e(source, amount);
        if (source == DamageSourceExtra.lightningBolt || source.getEntity() instanceof EntityCreeperMinion || source.getEntity() instanceof EntityCreeperTitan || (source.isExplosion() && !(source.getEntity() instanceof EntityWitherTurret))) {
            this.heal(amount);
            return false;
        }
        if (source.getEntity() != null && source.getEntity() instanceof EntityPlayer && source.canHarmInCreative() && this.damageToLegs < 32 && !this.isStunned && (p_70965_1_ == this.leg1 || p_70965_1_ == this.leg2 || p_70965_1_ == this.leg3 || p_70965_1_ == this.leg4)) {
            ++this.damageToLegs;
            this.setAttackTarget((EntityLivingBase)source.getEntity());
            this.setRevengeTarget((EntityLivingBase)source.getEntity());
            if (this.damageToLegs >= 32) {
                this.playSound(this.getDeathSound(), this.getSoundVolume(), this.getSoundPitch());
                this.isStunned = true;
                this.damageToLegs = 0;
            }
        }
        return true;
    }
    
    protected boolean func_82195_e(final DamageSource p_82195_1_, final float p_82195_2_) {
        return this.attackEntityFrom(p_82195_1_, p_82195_2_);
    }
    
    public World func_82194_d() {
        return this.worldObj;
    }
    
    @Override
    protected void inactDeathAction() {
        if (!this.worldObj.isRemote) {
            this.explode();
            this.playSound("mob.creeper.death", this.getSoundVolume(), this.getSoundPitch());
            if (this.worldObj.getGameRules().getGameRuleBooleanValue("doMobLoot")) {
                this.dropFewItems(true, 0);
                if (this.getPowered()) {
                    this.dropFewItems(true, 0);
                }
                this.dropEquipment(true, 0);
                this.dropRareDrop(1);
            }
            final EntityTitanSpirit entitytitan = new EntityTitanSpirit(this.worldObj);
            entitytitan.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, 0.0f);
            this.worldObj.spawnEntityInWorld(entitytitan);
            entitytitan.setVesselHunting(false);
            entitytitan.setSpiritType(7);
            entitytitan.setSubType(this.getTitanVariant());
        }
    }
    
    @Override
    protected String getMinion() {
        return "thetitans.CreeperMinion";
    }
    
    @Override
    protected double cap() {
        return super.cap();
    }
    
    @Override
    protected double getRegen() {
        return this.getPowered() ? (super.getRegen() * 2.0) : super.getRegen();
    }
}
