// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan;

import net.minecraft.entity.deity.EnumDeityType;

import java.util.List;
import net.minecraft.entity.item.EntityEnderCrystal;
import net.minecraft.init.Items;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.Potion;
import net.minecraft.entity.titan.minion.EntityGhastMinion;
import net.minecraft.entity.titan.minion.EntityEndermanMinion;
import net.minecraft.entity.titan.minion.EntityBlazeMinion;
import net.minecraft.entity.titan.minion.EntitySkeletonMinion;
import net.minecraft.entity.titan.minion.EntitySpiderMinion;
import net.minecraft.entity.titan.minion.EntityCaveSpiderMinion;
import net.minecraft.entity.titan.minion.EnumMinionType;
import net.minecraft.entity.titan.minion.EntitySilverfishMinion;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.init.Blocks;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.EntityLiving;
import net.minecraft.theTitans.common.api.DamageSourceExtra;
import net.minecraft.theTitans.common.ChunkLoadingEvent;
import java.util.ArrayList;
import net.minecraft.world.WorldServer;
import com.google.common.collect.Lists;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.EntityList;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ChatComponentText;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.theTitans.world.WorldProviderVoid;
import net.minecraft.entity.titan.minion.EntityPigZombieMinion;
import net.minecraft.entity.titan.minion.EntityCreeperMinion;
import net.minecraft.entity.titan.minion.EntityZombieMinion;
import net.minecraft.entity.Entity;
import net.minecraft.util.StatCollector;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.deity.EntityDeity;

public class EntityTitanSpirit extends EntityDeity
{
    public double waypointX;
    public double waypointY;
    public double waypointZ;
    private EntityLivingBase prevEntity;
    
    public EntityTitanSpirit(final World worldIn) {
        super(worldIn);
        this.setSize(8.0f, 8.0f);
        this.noClip = true;
        this.isImmuneToFire = true;
        this.ignoreFrustumCheck = true;
        this.playSound("thetitans:titanBirth", 10000.0f, 2.0f);
    }
    
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(12, (byte)0);
        this.dataWatcher.addObject(13, 1.0f);
        this.dataWatcher.addObject(14, 0);
        this.dataWatcher.addObject(15, 0);
        this.dataWatcher.addObject(16, 0);
    }
    
    public void readEntityFromNBT(final NBTTagCompound tagCompund) {
        super.readEntityFromNBT(tagCompund);
        this.setTonnage(tagCompund.getFloat("Tonnage"));
        this.setSubType(tagCompund.getInteger("SubType"));
        this.setSpiritType(tagCompund.getInteger("SpiritType"));
        this.setSpiritNameID(tagCompund.getInteger("SpiritNameID"));
        this.setVesselHunting(tagCompund.getBoolean("ShouldHuntForVessels"));
    }
    
    public void writeEntityToNBT(final NBTTagCompound tagCompound) {
        super.writeEntityToNBT(tagCompound);
        tagCompound.setFloat("Tonnage", this.getTonnage());
        tagCompound.setInteger("SubType", this.getSubType());
        tagCompound.setInteger("SpiritType", this.getSpiritType());
        tagCompound.setInteger("SpiritNameID", this.getSpiritNameID());
        tagCompound.setBoolean("ShouldHuntForVessels", this.isVesselHunting());
    }
    
    @Override
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(1.0);
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(Double.MAX_VALUE);
    }
    
    protected void fall(final float p_70069_1_) {
    }
    
    protected void updateFallState(final double p_70064_1_, final boolean p_70064_3_) {
    }
    
    public void moveEntityWithHeading(final float p_70612_1_, final float p_70612_2_) {
        if (this.isInWater()) {
            this.moveFlying(p_70612_1_, p_70612_2_, 0.02f);
            this.moveEntity(this.motionX, this.motionY, this.motionZ);
            this.motionX *= 0.800000011920929;
            this.motionY *= 0.800000011920929;
            this.motionZ *= 0.800000011920929;
        }
        else if (this.handleLavaMovement()) {
            this.moveFlying(p_70612_1_, p_70612_2_, 0.02f);
            this.moveEntity(this.motionX, this.motionY, this.motionZ);
            this.motionX *= 0.5;
            this.motionY *= 0.5;
            this.motionZ *= 0.5;
        }
        else {
            float f2 = 0.91f;
            if (this.onGround) {
                f2 = this.worldObj.getBlock(MathHelper.floor_double(this.posX), MathHelper.floor_double(this.boundingBox.minY) - 1, MathHelper.floor_double(this.posZ)).slipperiness * 0.91f;
            }
            final float f3 = 0.16277136f / (f2 * f2 * f2);
            this.moveFlying(p_70612_1_, p_70612_2_, this.onGround ? (0.1f * f3) : 0.02f);
            f2 = 0.91f;
            if (this.onGround) {
                f2 = this.worldObj.getBlock(MathHelper.floor_double(this.posX), MathHelper.floor_double(this.boundingBox.minY) - 1, MathHelper.floor_double(this.posZ)).slipperiness * 0.91f;
            }
            this.moveEntity(this.motionX, this.motionY, this.motionZ);
            this.motionX *= f2;
            this.motionY *= f2;
            this.motionZ *= f2;
        }
        this.prevLimbSwingAmount = this.limbSwingAmount;
        final double d1 = this.posX - this.prevPosX;
        final double d2 = this.posZ - this.prevPosZ;
        float f4 = MathHelper.sqrt_double(d1 * d1 + d2 * d2) * 4.0f;
        if (f4 > 1.0f) {
            f4 = 1.0f;
        }
        this.limbSwingAmount += (f4 - this.limbSwingAmount) * 0.4f;
        this.limbSwing += this.limbSwingAmount;
    }
    
    public boolean isOnLadder() {
        return false;
    }
    
    public boolean isVesselHunting() {
        return this.dataWatcher.getWatchableObjectByte(12) == 1;
    }
    
    public void setVesselHunting(final boolean hunting) {
        this.dataWatcher.updateObject(12, (byte)(hunting ? 1 : 0));
    }
    
    public int getSpiritType() {
        return this.dataWatcher.getWatchableObjectInt(14);
    }
    
    public void setSpiritType(final int type) {
        this.dataWatcher.updateObject(14, type);
    }
    
    public int getSpiritNameID() {
        return this.dataWatcher.getWatchableObjectInt(15);
    }
    
    public void setSpiritNameID(final int nameid) {
        this.dataWatcher.updateObject(15, nameid);
    }
    
    public float getTonnage() {
        return this.dataWatcher.getWatchableObjectFloat(13);
    }
    
    public void setTonnage(final float ton) {
        this.dataWatcher.updateObject(13, ton);
    }
    
    public void setSubType(final int nameid) {
        this.dataWatcher.updateObject(16, nameid);
    }
    
    public int getSubType() {
        return this.dataWatcher.getWatchableObjectInt(16);
    }
    
    public float getMaxTonnage() {
        switch (this.getSpiritType()) {
            case 1: {
                return 7.9999999E15f;
            }
            case 2: {
                return 1.20000001E16f;
            }
            case 3: {
                return 1.59999998E16f;
            }
            case 4: {
                return 1.99999997E18f;
            }
            case 5: {
                return 2.0E20f;
            }
            case 6: {
                return 1.99999997E18f;
            }
            case 7: {
                return 1.99999997E18f;
            }
            case 8: {
                return 1.99999997E18f;
            }
            case 9: {
                return 1.99999997E18f;
            }
            case 10: {
                return 1.0E20f;
            }
            case 11: {
                return 4.0E20f;
            }
            case 12: {
                return 3.0E30f;
            }
            case 13: {
                return 2.0E30f;
            }
            default: {
                return 1.0f;
            }
        }
    }
    
    public String getCommandSenderName() {
        switch (this.getSpiritType()) {
            case 1: {
                return StatCollector.translateToLocal("entity.thetitans.SilverfishTitan." + this.getSubType() + ".name");
            }
            case 2: {
                return StatCollector.translateToLocal("entity.thetitans.CaveSpiderTitan." + this.getSubType() + ".name");
            }
            case 3: {
                return StatCollector.translateToLocal("entity.thetitans.SpiderTitan." + this.getSubType() + ".name");
            }
            case 4: {
                return StatCollector.translateToLocal("entity.thetitans.SkeletonTitan." + this.getSubType() + ".name");
            }
            case 5: {
                return StatCollector.translateToLocal("entity.thetitans.WitherSkeletonTitan." + this.getSubType() + ".name");
            }
            case 6: {
                return StatCollector.translateToLocal("entity.thetitans.ZombieTitan." + this.getSubType() + ".name");
            }
            case 7: {
                return StatCollector.translateToLocal("entity.thetitans.CreeperTitan." + this.getSubType() + ".name");
            }
            case 8: {
                return StatCollector.translateToLocal("entity.thetitans.PigZombieTitan." + this.getSubType() + ".name");
            }
            case 9: {
                return StatCollector.translateToLocal("entity.thetitans.BlazeTitan." + this.getSubType() + ".name");
            }
            case 10: {
                return StatCollector.translateToLocal("entity.thetitans.EndermanTitan." + this.getSubType() + ".name");
            }
            case 11: {
                return StatCollector.translateToLocal("entity.thetitans.GhastTitan." + this.getSubType() + ".name");
            }
            case 12: {
                return "��kRegnator";
            }
            default: {
                return StatCollector.translateToLocal("entity.thetitans.TitanSpirit.name");
            }
        }
    }
    
    public void setDead() {
        if (!this.worldObj.isRemote) {
            switch (this.getSpiritType()) {
                case 1: {
                    this.worldObj.newExplosion(this, this.posX, this.posY, this.posZ, 18.0f, true, this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing"));
                    final EntitySilverfishTitan omegafish = new EntitySilverfishTitan(this.worldObj);
                    omegafish.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, 0.0f);
                    omegafish.setTitanVariant(this.getSubType());
                    this.worldObj.spawnEntityInWorld(omegafish);
                    break;
                }
                case 2: {
                    this.worldObj.newExplosion(this, this.posX, this.posY, this.posZ, 12.0f, true, this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing"));
                    final EntityCaveSpiderTitan cavespidertitan = new EntityCaveSpiderTitan(this.worldObj);
                    cavespidertitan.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, 0.0f);
                    cavespidertitan.setTitanVariant(this.getSubType());
                    this.worldObj.spawnEntityInWorld(cavespidertitan);
                    break;
                }
                case 3: {
                    this.worldObj.newExplosion(this, this.posX, this.posY, this.posZ, 12.0f, true, this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing"));
                    final EntitySpiderTitan spidertitan = new EntitySpiderTitan(this.worldObj);
                    spidertitan.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, 0.0f);
                    spidertitan.setTitanVariant(this.getSubType());
                    this.worldObj.spawnEntityInWorld(spidertitan);
                    break;
                }
                case 4: {
                    this.worldObj.newExplosion(this, this.posX, this.posY, this.posZ, 18.0f, true, this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing"));
                    final EntitySkeletonTitan skeletontitan = new EntitySkeletonTitan(this.worldObj);
                    skeletontitan.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, 0.0f);
                    skeletontitan.setSkeletonType(0);
                    skeletontitan.setTitanVariant(this.getSubType());
                    this.worldObj.spawnEntityInWorld(skeletontitan);
                    break;
                }
                case 5: {
                    this.worldObj.newExplosion(this, this.posX, this.posY, this.posZ, 18.0f, true, this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing"));
                    final EntitySkeletonTitan witherskeletontitan = new EntitySkeletonTitan(this.worldObj);
                    witherskeletontitan.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, 0.0f);
                    witherskeletontitan.setSkeletonType(1);
                    witherskeletontitan.setTitanVariant(this.getSubType());
                    this.worldObj.spawnEntityInWorld(witherskeletontitan);
                    break;
                }
                case 6: {
                    this.worldObj.newExplosion(this, this.posX, this.posY, this.posZ, 18.0f, true, this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing"));
                    final EntityZombieTitan zombietitan = new EntityZombieTitan(this.worldObj);
                    zombietitan.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, 0.0f);
                    zombietitan.onSpawnWithEgg(null);
                    zombietitan.setTitanVariant(this.getSubType());
                    this.worldObj.spawnEntityInWorld(zombietitan);
                    if (this.prevEntity != null) {
                        zombietitan.setChild(this.prevEntity.isChild());
                        zombietitan.setVillager(((EntityZombieMinion)this.prevEntity).isVillager());
                        break;
                    }
                    break;
                }
                case 7: {
                    this.worldObj.newExplosion(this, this.posX, this.posY, this.posZ, 18.0f, true, this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing"));
                    final EntityCreeperTitan creepertitan = new EntityCreeperTitan(this.worldObj);
                    creepertitan.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, 0.0f);
                    creepertitan.setTitanVariant(this.getSubType());
                    this.worldObj.spawnEntityInWorld(creepertitan);
                    if (this.prevEntity != null) {
                        creepertitan.setPowered(((EntityCreeperMinion)this.prevEntity).getPowered());
                        break;
                    }
                    break;
                }
                case 8: {
                    this.worldObj.newExplosion(this, this.posX, this.posY, this.posZ, 18.0f, true, this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing"));
                    final EntityPigZombieTitan pigzombietitan = new EntityPigZombieTitan(this.worldObj);
                    pigzombietitan.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, 0.0f);
                    pigzombietitan.setTitanVariant(this.getSubType());
                    this.worldObj.spawnEntityInWorld(pigzombietitan);
                    if (this.prevEntity != null) {
                        pigzombietitan.setChild(this.prevEntity.isChild());
                        break;
                    }
                    break;
                }
                case 9: {
                    this.worldObj.newExplosion(this, this.posX, this.posY, this.posZ, 16.0f, true, this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing"));
                    final EntityBlazeTitan blazetitan = new EntityBlazeTitan(this.worldObj);
                    blazetitan.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, 0.0f);
                    blazetitan.setTitanVariant(this.getSubType());
                    this.worldObj.spawnEntityInWorld(blazetitan);
                    break;
                }
                case 10: {
                    this.worldObj.newExplosion(this, this.posX, this.posY, this.posZ, 45.0f, true, this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing"));
                    final EntityEnderColossus endercolossus = new EntityEnderColossus(this.worldObj);
                    endercolossus.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, 0.0f);
                    endercolossus.setTitanVariant(this.getSubType());
                    this.worldObj.spawnEntityInWorld(endercolossus);
                    break;
                }
                case 11: {
                    this.worldObj.newExplosion(this, this.posX, this.posY, this.posZ, 8.0f, true, this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing"));
                    final EntityGhastTitan ghasttitan = new EntityGhastTitan(this.worldObj);
                    ghasttitan.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, 0.0f);
                    ghasttitan.setTitanVariant(this.getSubType());
                    this.worldObj.spawnEntityInWorld(ghasttitan);
                    break;
                }
                case 12: {
                    if (this.worldObj.provider instanceof WorldProviderVoid) {
                        if (this.prevEntity != null) {
                            ((EntityPlayer)this.prevEntity).addChatMessage(new ChatComponentText("In the end, you are your own undoing."));
                        }
                        this.worldObj.theProfiler.startSection("changeDimension");
                        final MinecraftServer minecraftserver = MinecraftServer.getServer();
                        final int j = this.dimension;
                        final WorldServer worldserver = minecraftserver.worldServerForDimension(j);
                        final WorldServer worldserver2 = minecraftserver.worldServerForDimension(0);
                        this.dimension = 0;
                        this.worldObj.theProfiler.startSection("reposition");
                        minecraftserver.getConfigurationManager().transferEntityToWorld(this, j, worldserver, worldserver2);
                        this.worldObj.theProfiler.endStartSection("reloading");
                        final Entity entity = EntityList.createEntityByName(EntityList.getEntityString(this), worldserver2);
                        if (entity != null) {
                            entity.copyDataFrom(this, true);
                            worldserver2.spawnEntityInWorld(entity);
                        }
                        this.worldObj.theProfiler.endSection();
                        worldserver.resetUpdateEntityTick();
                        worldserver2.resetUpdateEntityTick();
                        this.worldObj.theProfiler.endSection();
                        break;
                    }
                    if (this.prevEntity != null) {
                        this.prevEntity.attackEntityFrom(DamageSource.outOfWorld, Float.MAX_VALUE);
                        this.prevEntity.setHealth(0.0f);
                        this.prevEntity.getDataWatcher().updateObject(6, MathHelper.clamp_float(0.0f, 0.0f, this.prevEntity.getMaxHealth()));
                    }
                    this.worldObj.newExplosion(this, this.posX, this.posY, this.posZ, 7.0f, true, this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing"));
                    final EntityWitherzilla witherzilla = new EntityWitherzilla(this.worldObj);
                    witherzilla.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, 0.0f);
                    this.worldObj.spawnEntityInWorld(witherzilla);
                    if (this.prevEntity != null) {
                        ((EntityPlayer)this.prevEntity).addChatMessage(new ChatComponentText("This universe is flawed, Notch. They've corrupted it. It has to go."));
                        break;
                    }
                    break;
                }
            }
            final ArrayList<?> listp = Lists.newArrayList(this.worldObj.playerEntities);
            if (this.getSpiritType() != 12 && !listp.isEmpty() && !this.worldObj.isRemote) {
                for (Object o : listp) {
                    final Entity entity2 = (Entity) o;
                    if (entity2 != null && entity2 instanceof EntityPlayer) {
                        this.playLivingSound();
                        ((EntityPlayer) entity2).addChatMessage(new ChatComponentText(this.getCommandSenderName() + ": Now to return to where we left off, " + entity2.getCommandSenderName() + "."));
                    }
                }
            }
        }
        super.setDead();
    }
    
    public void onUpdate() {
        super.onUpdate();
        if (!this.worldObj.isRemote) {
            ChunkLoadingEvent.updateLoaded(this);
        }
        switch (this.getSpiritType()) {
            case 1: {
                this.setSize(8.0f, 8.0f);
                break;
            }
            case 2: {
                this.setSize(8.0f, 8.0f);
                break;
            }
            case 3: {
                this.setSize(8.0f, 8.0f);
                break;
            }
            case 4: {
                this.setSize(12.0f, 12.0f);
                break;
            }
            case 6: {
                this.setSize(12.0f, 12.0f);
                break;
            }
            case 7: {
                this.setSize(12.0f, 12.0f);
                break;
            }
            case 8: {
                this.setSize(12.0f, 12.0f);
                break;
            }
            case 9: {
                this.setSize(12.0f, 12.0f);
                break;
            }
            case 5: {
                this.setSize(16.0f, 16.0f);
                break;
            }
            case 10: {
                this.setSize(16.0f, 16.0f);
                break;
            }
            case 11: {
                this.setSize(16.0f, 16.0f);
                break;
            }
            case 12: {
                this.setSize(20.0f, 20.0f);
                break;
            }
        }
    }
    
    public void onLivingUpdate() {
        if (this.getTonnage() >= this.getMaxTonnage()) {
            this.setDead();
        }
        if (this.getTonnage() < 0.0f) {
            this.setTonnage(0.0f);
        }
        else {
            this.setTonnage(this.getTonnage() - 1.0f);
        }
        final List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(32.0, 32.0, 32.0));
        if (list != null && !list.isEmpty()) {
            for (Object o : list) {
                final Entity entity = (Entity) o;
                if (entity != null && entity.isEntityAlive() && entity instanceof EntityLivingBase && !(entity instanceof EntityTitan) && !(entity instanceof EntityTitanSpirit)) {
                    if (this.ticksExisted % 40 == 0) {
                        entity.attackEntityFrom(DamageSourceExtra.causeSoulStealingDamage(this), 2.0f);
                    }
                    final double speed = entity.isSneaking() ? 0.2 : 0.4;
                    final double mx = this.posX - entity.posX;
                    final double my = this.posY + 4.0 - (entity.posY + 1.0);
                    final double mz = this.posZ - entity.posZ;
                    final float f2 = MathHelper.sqrt_double(mx * mx + my * my + mz * mz);
                    entity.motionX += mx / f2 * speed * speed;
                    entity.motionY += my / f2 * speed * speed;
                    entity.motionZ += mz / f2 * speed * speed;
                    if (entity instanceof EntityLiving) {
                        ((EntityLiving) entity).setAttackTarget(this);
                    }
                    final short short1 = (short) this.getDistanceToEntity(entity);
                    for (int f3 = 0; f3 < short1; ++f3) {
                        final double d9 = f3 / (short1 - 1.0);
                        final double d10 = this.posX + mx * -d9;
                        final double d11 = this.posY + 4.0 + my * -d9;
                        final double d12 = this.posZ + mz * -d9;
                        this.worldObj.spawnParticle("fireworksSpark", d10, d11, d12, entity.motionX, entity.motionY, entity.motionZ);
                    }
                }
                if (entity != null && entity instanceof EntityItem) {
                    entity.hurtResistantTime = 0;
                    final double mx2 = this.posX - entity.posX;
                    final double my2 = this.posY + this.height * 0.5 - entity.posY;
                    final double mz2 = this.posZ - entity.posZ;
                    final float f4 = MathHelper.sqrt_double(mx2 * mx2 + my2 * my2 + mz2 * mz2);
                    entity.motionX += mx2 / f4 * 0.3 * 0.3;
                    entity.motionY += my2 / f4 * 0.3 * 0.3;
                    entity.motionZ += mz2 / f4 * 0.3 * 0.3;
                }
                if (entity != null && entity instanceof EntityTNTPrimed) {
                    entity.hurtResistantTime = 0;
                    final double mx2 = this.posX - entity.posX;
                    final double my2 = this.posY + this.height * 0.5 - entity.posY;
                    final double mz2 = this.posZ - entity.posZ;
                    final float f4 = MathHelper.sqrt_double(mx2 * mx2 + my2 * my2 + mz2 * mz2);
                    entity.motionX += mx2 / f4 * 0.3 * 0.3;
                    entity.motionY += my2 / f4 * 0.3 * 0.3;
                    entity.motionZ += mz2 / f4 * 0.3 * 0.3;
                }
                if (entity != null && entity instanceof EntityFallingBlock) {
                    entity.hurtResistantTime = 0;
                    final float f5 = (entity.ticksExisted + entity.getEntityId()) * 3.1415927f * -0.5f;
                    final double mx3 = this.posX + MathHelper.cos(f5) * 16.0f - entity.posX;
                    final double my3 = this.posY + this.height * 0.5 - entity.posY;
                    final double mz3 = this.posZ + MathHelper.sin(f5) * 16.0f - entity.posZ;
                    final float f6 = MathHelper.sqrt_double(mx3 * mx3 + my3 * my3 + mz3 * mz3);
                    entity.motionX += mx3 / f6 * 0.4 * 0.4;
                    entity.motionY += my3 / f6 * 0.4 * 0.4;
                    entity.motionZ += mz3 / f6 * 0.4 * 0.4;
                    final ArrayList<? extends Entity> arraylist = new ArrayList<Entity>(this.worldObj.getEntitiesWithinAABBExcludingEntity(entity, entity.boundingBox));
                    final boolean flag = ((EntityFallingBlock) entity).func_145805_f() == Blocks.anvil;
                    final DamageSource damagesource = flag ? DamageSource.anvil : DamageSource.fallingBlock;
                    for (final Entity entity2 : arraylist) {
                        entity2.attackEntityFrom(damagesource, 20.0f);
                    }
                }
                if (entity != null && entity instanceof EntityFireball) {
                    entity.hurtResistantTime = 0;
                    final double mx2 = this.posX - entity.posX;
                    final double my2 = this.posY + this.height * 0.5 - entity.posY;
                    final double mz2 = this.posZ - entity.posZ;
                    final float f4 = MathHelper.sqrt_double(mx2 * mx2 + my2 * my2 + mz2 * mz2);
                    entity.motionX += mx2 / f4 * 0.3 * 0.3;
                    entity.motionY += my2 / f4 * 0.3 * 0.3;
                    entity.motionZ += mz2 / f4 * 0.3 * 0.3;
                }
            }
        }
        if (this.getSpiritNameID() <= 0) {
            this.setSpiritNameID(1);
        }
        super.onLivingUpdate();
        this.setHealth(Float.MAX_VALUE);
        this.deathTime = 0;
        for (int i = 0; i < this.width + this.height + 50.0f; ++i) {
            final float f7 = (this.rand.nextFloat() - 0.5f) * this.width;
            final float f8 = (this.rand.nextFloat() - 0.5f) * this.height;
            final float f9 = (this.rand.nextFloat() - 0.5f) * this.width;
            this.worldObj.spawnParticle("largeexplode", this.posX + f7, this.posY + 4.0 + f8, this.posZ + f9, 0.0, 0.0, 0.0);
            this.worldObj.spawnParticle("explode", this.posX + f7, this.posY + 2.0 + f8, this.posZ + f9, this.motionX, this.motionY, this.motionZ);
            this.worldObj.spawnParticle("fireworksSpark", this.posX + f7, this.posY + 4.0 + f8, this.posZ + f9, this.motionX, this.motionY, this.motionZ);
        }
        final List<?> theBoundingBox = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox);
        if (theBoundingBox != null && !theBoundingBox.isEmpty()) {
            for (Object box : theBoundingBox) {
                final Entity entity3 = (Entity) box;
                if (entity3 != null) {
                    if (this.getSpiritType() == 1 && entity3 instanceof EntitySilverfishMinion && ((EntitySilverfishMinion) entity3).getMinionType() == EnumMinionType.TEMPLAR) {
                        this.prevEntity = (EntityLivingBase) entity3;
                        super.setHealth(0.0f);
                        this.setDead();
                    }
                    if (this.getSpiritType() == 2 && entity3 instanceof EntityCaveSpiderMinion && ((EntityCaveSpiderMinion) entity3).getMinionType() == EnumMinionType.TEMPLAR) {
                        this.prevEntity = (EntityLivingBase) entity3;
                        super.setHealth(0.0f);
                        this.setDead();
                    }
                    if (this.getSpiritType() == 3 && entity3 instanceof EntitySpiderMinion && ((EntitySpiderMinion) entity3).getMinionType() == EnumMinionType.TEMPLAR) {
                        this.prevEntity = (EntityLivingBase) entity3;
                        super.setHealth(0.0f);
                        this.setDead();
                    }
                    if (this.getSpiritType() == 4 && entity3 instanceof EntitySkeletonMinion && ((EntitySkeletonMinion) entity3).getSkeletonType() != 1 && ((EntitySkeletonMinion) entity3).getMinionType() == EnumMinionType.TEMPLAR) {
                        this.prevEntity = (EntityLivingBase) entity3;
                        super.setHealth(0.0f);
                        this.setDead();
                    }
                    if (this.getSpiritType() == 5 && entity3 instanceof EntitySkeletonMinion && ((EntitySkeletonMinion) entity3).getSkeletonType() == 1 && ((EntitySkeletonMinion) entity3).getMinionType() == EnumMinionType.TEMPLAR) {
                        this.prevEntity = (EntityLivingBase) entity3;
                        super.setHealth(0.0f);
                        this.setDead();
                    }
                    if (this.getSpiritType() == 6 && entity3 instanceof EntityZombieMinion && ((EntityZombieMinion) entity3).getMinionType() == EnumMinionType.TEMPLAR) {
                        this.prevEntity = (EntityLivingBase) entity3;
                        super.setHealth(0.0f);
                        this.setDead();
                    }
                    if (this.getSpiritType() == 7 && entity3 instanceof EntityCreeperMinion && ((EntityCreeperMinion) entity3).getMinionType() == EnumMinionType.TEMPLAR) {
                        this.prevEntity = (EntityLivingBase) entity3;
                        super.setHealth(0.0f);
                        this.setDead();
                    }
                    if (this.getSpiritType() == 8 && entity3 instanceof EntityPigZombieMinion && ((EntityPigZombieMinion) entity3).getMinionType() == EnumMinionType.TEMPLAR) {
                        this.prevEntity = (EntityLivingBase) entity3;
                        super.setHealth(0.0f);
                        this.setDead();
                    }
                    if (this.getSpiritType() == 9 && entity3 instanceof EntityBlazeMinion && ((EntityBlazeMinion) entity3).getMinionType() == EnumMinionType.TEMPLAR) {
                        this.prevEntity = (EntityLivingBase) entity3;
                        super.setHealth(0.0f);
                        this.setDead();
                    }
                    if (this.getSpiritType() == 10 && entity3 instanceof EntityEndermanMinion && ((EntityEndermanMinion) entity3).getMinionType() == EnumMinionType.TEMPLAR) {
                        this.prevEntity = (EntityLivingBase) entity3;
                        super.setHealth(0.0f);
                        this.setDead();
                    }
                    if (this.getSpiritType() == 11 && entity3 instanceof EntityGhastMinion && ((EntityGhastMinion) entity3).getMinionType() == EnumMinionType.TEMPLAR) {
                        this.prevEntity = (EntityLivingBase) entity3;
                        super.setHealth(0.0f);
                        this.setDead();
                    }
                    if (this.getSpiritType() == 12 && entity3 instanceof EntityPlayer) {
                        this.prevEntity = (EntityLivingBase) entity3;
                        super.setHealth(0.0f);
                        this.setDead();
                    }
                    if (entity3 instanceof EntityLivingBase) {
                        entity3.attackEntityFrom(DamageSourceExtra.causeSoulStealingDamage(this), 100.0f);
                        entity3.getDataWatcher().updateObject(6, MathHelper.clamp_float(((EntityLivingBase) entity3).getHealth() - 100.0f, 0.0f, ((EntityLivingBase) entity3).getMaxHealth()));
                        ((EntityLivingBase) entity3).addPotionEffect(new PotionEffect(Potion.wither.id, 300, 3));
                    }
                    if (entity3 instanceof EntityItem && ((EntityItem) entity3).delayBeforeCanPickup < 0 && ((EntityItem) entity3).getEntityItem().getItem() != Items.nether_star) {
                        entity3.attackEntityFrom(DamageSourceExtra.causeSoulStealingDamage(this), 100.0f);
                    }
                    if (entity3 instanceof EntityEnderCrystal) {
                        entity3.attackEntityFrom(DamageSourceExtra.causeSoulStealingDamage(this), 100.0f);
                    }
                }
            }
        }
    }
    
    protected void updateEntityActionState() {
        super.updateEntityActionState();
        if (this.waypointY <= 0.0) {
            this.waypointY = 0.0;
        }
        if (this.waypointY > 400.0) {
            this.waypointY = 400.0;
        }
        if (this.isVesselHunting()) {
            final EntityPlayer player = this.worldObj.getClosestPlayerToEntity(this, 256.0);
            if (this.getAttackTarget() != null) {
                this.waypointX = this.getAttackTarget().posX;
                this.waypointY = this.getAttackTarget().posY;
                this.waypointZ = this.getAttackTarget().posZ;
                if (!this.getAttackTarget().isEntityAlive()) {
                    this.setAttackTarget(null);
                }
            }
            else if (this.ticksExisted % 40 == 0 && player != null && this.posX != this.waypointX && this.posY != this.waypointZ) {
                this.waypointX = player.posX + (this.rand.nextFloat() * 2.0f - 1.0f) * 100.0f;
                this.waypointY = 200.0 + (this.rand.nextFloat() * 2.0f - 1.0f) * 20.0f;
                this.waypointZ = player.posZ + (this.rand.nextFloat() * 2.0f - 1.0f) * 100.0f;
            }
            else if (player == null && this.ticksExisted % 40 == 0 && this.rand.nextInt(5) == 0) {
                this.waypointX = this.posX + (this.rand.nextFloat() * 2.0f - 1.0f) * 200.0f;
                this.waypointY = 200.0 + (this.rand.nextFloat() * 2.0f - 1.0f) * 20.0f;
                this.waypointZ = this.posZ + (this.rand.nextFloat() * 2.0f - 1.0f) * 200.0f;
            }
        }
        final double d0 = this.waypointX - this.posX;
        final double d2 = this.waypointY - this.posY;
        final double d3 = this.waypointZ - this.posZ;
        double d4 = d0 * d0 + d2 * d2 + d3 * d3;
        d4 = MathHelper.sqrt_double(d4);
        if (this.isVesselHunting() && this.getDistance(this.waypointX, this.waypointY, this.waypointZ) > 300.0) {
            this.waypointX = this.posX;
            this.waypointY = this.posY;
            this.waypointZ = this.posZ;
        }
        if (this.getDistanceSq(this.waypointX, this.waypointY, this.waypointZ) > 4.0) {
            this.motionX += d0 / d4 * 0.15;
            this.motionY += d2 / d4 * 0.15;
            this.motionZ += d3 / d4 * 0.15;
        }
        if (!this.isVesselHunting()) {
            this.waypointX = this.posX + (this.rand.nextFloat() * 2.0f - 1.0f) * 128.0f;
            this.waypointY = 400.0;
            this.waypointZ = this.posZ + (this.rand.nextFloat() * 2.0f - 1.0f) * 128.0f;
            if (this.posY >= 300.0) {
                this.setVesselHunting(true);
                if (!this.worldObj.isRemote) {
                    this.setPosition(this.posX + (this.rand.nextFloat() * 2.0f - 1.0f) * 10000.0f, 250.0, this.posZ + (this.rand.nextFloat() * 2.0f - 1.0f) * 10000.0f);
                }
            }
        }
        else {
            final List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(256.0, 256.0, 256.0));
            if (list != null && !list.isEmpty()) {
                for (Object o : list) {
                    final Entity entity = (Entity) o;
                    if (entity != null && entity instanceof EntityLivingBase) {
                        final EntityLivingBase mob = (EntityLivingBase) entity;
                        if (this.getSpiritType() == 1 && mob instanceof EntitySilverfishMinion && ((EntitySilverfishMinion) mob).getMinionType() == EnumMinionType.TEMPLAR) {
                            this.setAttackTarget(mob);
                            this.waypointX = mob.posX;
                            this.waypointY = mob.posY;
                            this.waypointZ = mob.posZ;
                        }
                        if (this.getSpiritType() == 2 && mob instanceof EntityCaveSpiderMinion && ((EntityCaveSpiderMinion) mob).getMinionType() == EnumMinionType.TEMPLAR) {
                            this.setAttackTarget(mob);
                            this.waypointX = mob.posX;
                            this.waypointY = mob.posY;
                            this.waypointZ = mob.posZ;
                        }
                        if (this.getSpiritType() == 3 && mob instanceof EntitySpiderMinion && ((EntitySpiderMinion) mob).getMinionType() == EnumMinionType.TEMPLAR) {
                            this.setAttackTarget(mob);
                            this.waypointX = mob.posX;
                            this.waypointY = mob.posY;
                            this.waypointZ = mob.posZ;
                        }
                        if (this.getSpiritType() == 4 && mob instanceof EntitySkeletonMinion && ((EntitySkeletonMinion) mob).getSkeletonType() != 1 && ((EntitySkeletonMinion) mob).getMinionType() == EnumMinionType.TEMPLAR) {
                            this.setAttackTarget(mob);
                            this.waypointX = mob.posX;
                            this.waypointY = mob.posY;
                            this.waypointZ = mob.posZ;
                        }
                        if (this.getSpiritType() == 5 && mob instanceof EntitySkeletonMinion && ((EntitySkeletonMinion) mob).getSkeletonType() == 1 && ((EntitySkeletonMinion) mob).getMinionType() == EnumMinionType.TEMPLAR) {
                            this.setAttackTarget(mob);
                            this.waypointX = mob.posX;
                            this.waypointY = mob.posY;
                            this.waypointZ = mob.posZ;
                        }
                        if (this.getSpiritType() == 6 && mob instanceof EntityZombieMinion && ((EntityZombieMinion) mob).getMinionType() == EnumMinionType.TEMPLAR) {
                            this.setAttackTarget(mob);
                            this.waypointX = mob.posX;
                            this.waypointY = mob.posY;
                            this.waypointZ = mob.posZ;
                        }
                        if (this.getSpiritType() == 7 && mob instanceof EntityCreeperMinion && ((EntityCreeperMinion) mob).getMinionType() == EnumMinionType.TEMPLAR) {
                            this.setAttackTarget(mob);
                            this.waypointX = mob.posX;
                            this.waypointY = mob.posY;
                            this.waypointZ = mob.posZ;
                        }
                        if (this.getSpiritType() == 8 && mob instanceof EntityPigZombieMinion && ((EntityPigZombieMinion) mob).getMinionType() == EnumMinionType.TEMPLAR) {
                            this.setAttackTarget(mob);
                            this.waypointX = mob.posX;
                            this.waypointY = mob.posY;
                            this.waypointZ = mob.posZ;
                        }
                        if (this.getSpiritType() == 9 && mob instanceof EntityBlazeMinion && ((EntityBlazeMinion) mob).getMinionType() == EnumMinionType.TEMPLAR) {
                            this.setAttackTarget(mob);
                            this.waypointX = mob.posX;
                            this.waypointY = mob.posY;
                            this.waypointZ = mob.posZ;
                        }
                        if (this.getSpiritType() == 10 && mob instanceof EntityEndermanMinion && ((EntityEndermanMinion) mob).getMinionType() == EnumMinionType.TEMPLAR) {
                            this.setAttackTarget(mob);
                            this.waypointX = mob.posX;
                            this.waypointY = mob.posY;
                            this.waypointZ = mob.posZ;
                        }
                        if (this.getSpiritType() == 11 && mob instanceof EntityGhastMinion && ((EntityGhastMinion) mob).getMinionType() == EnumMinionType.TEMPLAR) {
                            this.setAttackTarget(mob);
                            this.waypointX = mob.posX;
                            this.waypointY = mob.posY;
                            this.waypointZ = mob.posZ;
                        }
                        if (this.getSpiritType() == 12 && mob instanceof EntityPlayer) {
                            this.setAttackTarget(mob);
                            this.waypointX = mob.posX;
                            this.waypointY = mob.posY;
                            this.waypointZ = mob.posZ;
                        }
                    }
                }
            }
        }
    }
    
    @Override
    protected void despawnEntity() {
    }
    
    protected void collideWithNearbyEntities() {
        final List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(1.0, 1.0, 1.0));
        if (list != null && !list.isEmpty()) {
            for (Object o : list) {
                final Entity entity = (Entity) o;
                if (entity != null && entity instanceof EntityLivingBase && !(entity instanceof EntityTitan) && !(entity instanceof EntityTitanSpirit)) {
                    entity.hurtResistantTime = 0;
                    final double mx = this.posX - entity.posX;
                    final double my = this.posY + 4.0 - entity.posY;
                    final double mz = this.posZ - entity.posZ;
                    final float f2 = MathHelper.sqrt_double(mx * mx + my * my + mz * mz);
                    entity.motionX += mx / f2 * 0.9 * 0.9;
                    entity.motionY += my / f2 * 0.9 * 0.9;
                    entity.motionZ += mz / f2 * 0.9 * 0.9;
                    ((EntityLivingBase) entity).setHealth(0.0f);
                    ((EntityLivingBase) entity).addPotionEffect(new PotionEffect(Potion.wither.id, 100, 3));
                    entity.copyLocationAndAnglesFrom(this);
                    if (((EntityLivingBase) entity).deathTime > 0) {
                        this.worldObj.spawnParticle("hugeexplosion", this.posX, this.posY, this.posZ, 1.0, 0.0, 0.0);
                        this.playSound("random.explode", 4.0f, (1.0f + (this.worldObj.rand.nextFloat() - this.worldObj.rand.nextFloat()) * 0.2f) * 0.7f);
                        this.playSound("thetitans:titanCreeperExplosion", 10.0f, this.getSoundPitch() + 0.5f);
                        this.playSound("mob.endermen.portal", 10.0f, this.getSoundPitch() + 0.75f);
                        entity.setDead();
                        this.setTonnage(this.getTonnage() + ((EntityLivingBase) entity).getMaxHealth());
                    }
                }
                if (this.isVesselHunting() && entity != null && entity instanceof EntityItem) {
                    entity.hurtResistantTime = 0;
                    final double mx = this.posX - entity.posX;
                    final double my = this.posY + 4.0 - entity.posY;
                    final double mz = this.posZ - entity.posZ;
                    final float f2 = MathHelper.sqrt_double(mx * mx + my * my + mz * mz);
                    entity.motionX += mx / f2 * 0.9 * 0.9;
                    entity.motionY += my / f2 * 0.9 * 0.9;
                    entity.motionZ += mz / f2 * 0.9 * 0.9;
                    entity.attackEntityFrom(DamageSourceExtra.causeSoulStealingDamage(this), 100.0f);
                }
            }
        }
    }
    
    public boolean canBeCollidedWith() {
        return false;
    }
    
    protected boolean canTriggerWalking() {
        return false;
    }
    
    public boolean canBePushed() {
        return false;
    }
    
    public boolean doesEntityNotTriggerPressurePlate() {
        return true;
    }
    
    protected String getLivingSound() {
        switch (this.getSpiritType()) {
            case 1: {
                return "thetitans:titanSilverfishLiving";
            }
            case 2: {
                return "thetitans:titanSpiderLiving";
            }
            case 3: {
                return "thetitans:titanSpiderLiving";
            }
            case 4: {
                return "thetitans:titanSkeletonLiving";
            }
            case 5: {
                return "thetitans:titanWitherSkeletonLiving";
            }
            case 6: {
                return "thetitans:titanZombieLiving";
            }
            case 7: {
                return "thetitans:titanCreeperLiving";
            }
            case 8: {
                return "thetitans:titanPigZombieLiving";
            }
            case 9: {
                return "thetitans:titanBlazeBreathe";
            }
            case 10: {
                return "thetitans:titanEnderColossusRoar";
            }
            case 11: {
                return "thetitans:titanGhastLiving";
            }
            case 12: {
                return "thetitans:witherzillaLiving";
            }
            default: {
                return "mob.wither.idle";
            }
        }
    }
    
    protected String getHurtSound() {
        return "";
    }
    
    protected String getDeathSound() {
        return "";
    }
    
    protected float getSoundVolume() {
        return 6.0f;
    }
    
    protected void damageEntity(final DamageSource p_70665_1_, final float p_70665_2_) {
    }
    
    public boolean isEntityInvulnerable() {
        return true;
    }
    
    protected void onDeathUpdate() {
    }
    
    public boolean attackEntityFrom(final DamageSource source, final float amount) {
        if (source.getEntity() != null && source.getEntity() instanceof EntityLiving) {
            this.setAttackTarget((EntityLivingBase)source.getEntity());
        }
        return false;
    }
    
    @Override
    public boolean shouldCrush() {
        return false;
    }
    
    @Override
    public EnumDeityType getDeityType() {
        return EnumDeityType.Titan;
    }
    
    @Override
    public EnumTitanStatus getTitanStatus() {
        switch (this.getSpiritType()) {
            case 1: {
                return EnumTitanStatus.LESSER;
            }
            case 2: {
                return EnumTitanStatus.LESSER;
            }
            case 3: {
                return EnumTitanStatus.LESSER;
            }
            case 4: {
                return EnumTitanStatus.AVERAGE;
            }
            case 5: {
                return EnumTitanStatus.GREATER;
            }
            case 6: {
                return EnumTitanStatus.AVERAGE;
            }
            case 7: {
                return EnumTitanStatus.AVERAGE;
            }
            case 8: {
                return EnumTitanStatus.AVERAGE;
            }
            case 9: {
                return EnumTitanStatus.AVERAGE;
            }
            case 10: {
                return EnumTitanStatus.GREATER;
            }
            case 11: {
                return EnumTitanStatus.GREATER;
            }
            case 12: {
                return EnumTitanStatus.GOD;
            }
            case 13: {
                return EnumTitanStatus.GOD;
            }
            default: {
                return EnumTitanStatus.PRIMITIVE;
            }
        }
    }
}
