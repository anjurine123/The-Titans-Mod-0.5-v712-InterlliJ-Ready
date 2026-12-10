// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.living.EnderTeleportEvent;
import net.minecraft.util.Vec3;
import net.minecraft.block.BlockEndPortal;
import net.minecraft.stats.AchievementList;
import net.minecraft.theTitans.init.TitansAchievments;
import net.minecraft.stats.StatBase;
import net.minecraft.potion.PotionEffect;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.init.Items;
import net.minecraft.theTitans.init.TitanBlocks;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import net.minecraft.entity.misc.EntityItemBomb;
import net.minecraft.entity.misc.EntityXPBomb;
import net.minecraft.entity.player.EntityPlayerMP;
import com.mojang.authlib.GameProfile;
import net.minecraft.entity.passive.EntityWaterMob;
import net.minecraft.entity.passive.EntityAmbientCreature;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.theTitans.items.ItemTitanSpawnEgg;
import net.minecraft.server.management.UserListBansEntry;

import java.util.List;
import net.minecraft.world.storage.WorldInfo;
import net.minecraft.world.WorldServer;
import net.minecraft.entity.effect.EntityWeatherEffect;
import net.minecraft.entity.projectile.EntityWitherSkull;
import net.minecraft.entity.titan.minion.EntityWitherzillaMinion;
import net.minecraft.util.StatCollector;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.misc.EntityWitherTurretMortar;
import net.minecraft.entity.misc.EntityWitherTurretGround;
import net.minecraft.entity.misc.EntityWitherTurret;
import net.minecraft.util.MathHelper;
import net.minecraft.server.MinecraftServer;
import net.minecraft.entity.misc.EntityUrLightning;
import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.util.ChatComponentText;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.entity.Entity;
import net.minecraft.world.WorldProviderEnd;
import net.minecraft.theTitans.world.WorldProviderNowhere;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.titan.ai.EntityAINearestTargetTitan;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAISwimming;
import com.google.common.collect.Lists;
import net.minecraft.world.World;
import net.minecraft.command.IEntitySelector;
import java.util.ArrayList;
import net.minecraft.entity.IRangedAttackMob;

public final class EntityExecutorDragon extends EntityTitan implements IRangedAttackMob
{
    private final float[] field_82220_d;
    private final float[] field_82221_e;
    private final float[] field_82217_f;
    private final float[] field_82218_g;
    private int blockBreakCounter;
    public int affectTicks;
    private int attackTimer;
    ArrayList<?> allPlayerList;
    private static final IEntitySelector attackEntitySelector;
    
    public EntityExecutorDragon(final World worldIn) {
        super(worldIn);
        this.field_82220_d = new float[2];
        this.field_82221_e = new float[2];
        this.field_82217_f = new float[2];
        this.field_82218_g = new float[2];
        this.allPlayerList = Lists.newArrayList(this.worldObj.playerEntities);
        this.noClip = true;
        this.experienceValue = 5000000;
        this.playSound("thetitans:witherzillaSpawn", Float.MAX_VALUE, 1.0f);
    }
    
    @Override
    protected void onHitboxUpdate() {
        super.onHitboxUpdate();
    }
    
    @Override
    protected void applyEntityAI() {
        this.tasks.addTask(0, new EntityAISwimming(this));
        this.targetTasks.addTask(1, new EntityAIHurtByTarget(this, true));
        this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, EntityExecutorDragon.attackEntitySelector));
    }
    
    @Override
    public double getHealthValue() {
        return super.getHealthValue() * 200.0;
    }
    
    @Override
    public int getNameColor() {
        return 12632256;
    }
    
    @Override
    public float getTitanSizeMultiplier() {
        return this.isInOmegaForm() ? (super.getTitanSizeMultiplier() * 2.0f) : super.getTitanSizeMultiplier();
    }
    
    @Override
    public boolean alreadyHasAName() {
        return true;
    }
    
    public boolean canBeCollidedWith() {
        return true;
    }
    
    @Override
    protected void fall(final float p_70069_1_) {
    }
    
    @Override
    public int getMinionSpawnRate() {
        return TheTitans.WitherzillaMinionSpawnrate;
    }
    
    @Override
    public int getParticleCount() {
        return 100;
    }
    
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.5);
        this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(Double.MAX_VALUE);
        this.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(1.0);
    }
    
    @Override
    public EnumTitanStatus getTitanStatus() {
        return EnumTitanStatus.GOD;
    }
    
    @Override
    public float getRenderSizeModifier() {
        return this.isInOmegaForm() ? 128.0f : 64.0f;
    }
    
    @Override
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(15, 0);
        this.dataWatcher.addObject(16, 0);
        this.dataWatcher.addObject(17, 0);
    }
    
    protected String getLivingSound() {
        return "thetitans:executorDragonLiving";
    }
    
    @Override
    protected String getHurtSound() {
        return "thetitans:executorDragonGrunt";
    }
    
    @Override
    protected String getDeathSound() {
        return "thetitans:executorDragonDeath";
    }
    
    @Override
    public boolean getCanSpawnHere() {
        return false;
    }
    
    @Override
    public boolean canBeHurtByPlayer() {
        return this.worldObj.difficultySetting != EnumDifficulty.PEACEFUL && !this.isEntityInvulnerable();
    }
    
    protected void kill() {
        this.worldObj.playBroadcastSound(1013, (int)this.posX, (int)this.posY, (int)this.posZ, 0);
        this.teleportRandomly(this.worldObj.provider instanceof WorldProviderNowhere || this.worldObj.provider instanceof WorldProviderEnd);
    }
    
    public void doLightningAttackTo(final Entity entity) {
        if (entity != null && entity.isEntityAlive() && !(entity instanceof EntityFX) && !(entity instanceof EntityTitanPart)) {
            if (entity instanceof EntityPlayer) {
                if (this.rand.nextInt(1000) == 0) {
                    this.attackChoosenEntity(entity, ((EntityPlayer)entity).getHealth() / 2.0f, 5);
                    entity.setLocationAndAngles(entity.posX, this.posY + this.getEyeHeight(), entity.posZ, this.rotationYawHead + 180.0f, 0.0f);
                }
                ((EntityPlayer)entity).addChatMessage(new ChatComponentText("\u00a7k" + this.rand.nextInt(1234567890)));
                if (((EntityPlayer)entity).inventory.hasItem(TitanItems.optimaAxe)) {
                    entity.motionX = 0.0;
                    entity.motionY = 0.0;
                    entity.motionZ = 0.0;
                    return;
                }
            }
            this.worldObj.addWeatherEffect(new EntityUrLightning(this.worldObj, entity.posX, entity.posY, entity.posZ));
            if (entity instanceof EntityLivingBase && (this.affectTicks >= 600 || entity.height >= 6.0f) && !(entity instanceof EntityTitan)) {
                ((EntityLivingBase)entity).setHealth(0.0f);
                this.attackChoosenEntity(entity, 2.14748365E9f, 0);
            }
            if (entity instanceof EntityTitan && entity instanceof ITitanHitbox) {
                final Entity[] parts = ((ITitanHitbox)entity).getArray();
                if (parts != null) {
                    for (Entity part : parts) {
                        this.worldObj.addWeatherEffect((Entity) new EntityUrLightning(this.worldObj, part.posX, part.posY, part.posZ));
                    }
                }
            }
            entity.motionY += 0.5;
            this.attackChoosenEntity(entity, (entity instanceof EntityTitan || entity.height >= 6.0f) ? 100.0f : 20.0f, 1);
            this.shakeNearbyPlayerCameras(10.0);
        }
    }
    
    @Override
    public void setAttackTarget(EntityLivingBase p_70624_1_) {
        if (this.worldObj.provider instanceof WorldProviderNowhere && p_70624_1_ != null && this.posX == 0.0 && this.posY == 200.0 && this.posZ == 0.0) {
            p_70624_1_ = null;
        }
        else {
            super.setAttackTarget(p_70624_1_);
        }
    }
    
    @Override
    public void onLivingUpdate() {
        this.noClip = true;
        if (!(this.worldObj.provider instanceof WorldProviderNowhere)) {
            final WorldServer worldserver = MinecraftServer.getServer().worldServers[0];
            final WorldInfo worldinfo = worldserver.getWorldInfo();
            if (this.getAttackTarget() != null && this.getAttackTarget() instanceof EntityEnderColossus) {
                worldinfo.setRainTime(0);
                worldinfo.setThunderTime(0);
                worldinfo.setRaining(false);
                worldinfo.setThundering(false);
            }
            else {
                worldinfo.setRainTime(9999999);
                worldinfo.setThunderTime(1000000);
                worldinfo.setRaining(true);
                worldinfo.setThundering(true);
            }
        }
        if (!(this.worldObj.provider instanceof WorldProviderNowhere)) {
            if (this.rand.nextInt(2) == 0) {
                for (int l = 0; l < 20; ++l) {
                    final int i = MathHelper.floor_double(this.posX);
                    final int j = MathHelper.floor_double(this.posY);
                    final int k = MathHelper.floor_double(this.posZ);
                    final int i2 = i + MathHelper.getRandomIntegerInRange(this.rand, 10, 100) * MathHelper.getRandomIntegerInRange(this.rand, -1, 1);
                    final int j2 = j + MathHelper.getRandomIntegerInRange(this.rand, 10, 100) * MathHelper.getRandomIntegerInRange(this.rand, -1, 1);
                    final int k2 = k + MathHelper.getRandomIntegerInRange(this.rand, 10, 100) * MathHelper.getRandomIntegerInRange(this.rand, -1, 1);
                    final EntityUrLightning entitylightning = new EntityUrLightning(this.worldObj, i2, j2, k2);
                    if (this.rand.nextInt(5) == 0 && World.doesBlockHaveSolidTopSurface(this.worldObj, i2, j2 - 1, k2) && this.worldObj.checkNoEntityCollision(entitylightning.boundingBox) && this.worldObj.getCollidingBoundingBoxes(entitylightning, entitylightning.boundingBox).isEmpty() && !this.worldObj.isAnyLiquid(entitylightning.boundingBox)) {
                        this.worldObj.addWeatherEffect(entitylightning);
                    }
                }
            }
        }
        else {
            if (this.getDistanceSq(0.0, 200.0, 0.0) > 50000.0) {
                this.setPosition(0.0, 200.0, 0.0);
            }
            final ArrayList<?> listp = Lists.newArrayList(this.worldObj.loadedEntityList);
            if (!this.worldObj.isRemote && !listp.isEmpty() && this.rand.nextInt(4) == 0) {
                for (Object o : listp) {
                    final Entity entity = (Entity) o;
                    if (entity != null && entity.isEntityAlive()) {
                        if (entity instanceof EntityWitherTurret && !((EntityWitherTurret) entity).isPlayerCreated()) {
                            this.setPosition(0.0, 200.0, 0.0);
                            final float renderYawOffset = 0.0f;
                            this.rotationYawHead = renderYawOffset;
                            this.rotationYaw = renderYawOffset;
                            this.renderYawOffset = renderYawOffset;
                            this.setAttackTarget(null);
                        }
                        if (entity instanceof EntityWitherTurretGround && !((EntityWitherTurretGround) entity).isPlayerCreated()) {
                            this.setPosition(0.0, 200.0, 0.0);
                            final float renderYawOffset2 = 0.0f;
                            this.rotationYawHead = renderYawOffset2;
                            this.rotationYaw = renderYawOffset2;
                            this.renderYawOffset = renderYawOffset2;
                            this.setAttackTarget(null);
                        }
                        if (entity instanceof EntityWitherTurretMortar && !((EntityWitherTurretMortar) entity).isPlayerCreated()) {
                            this.setPosition(0.0, 200.0, 0.0);
                            final float renderYawOffset3 = 0.0f;
                            this.rotationYawHead = renderYawOffset3;
                            this.rotationYaw = renderYawOffset3;
                            this.renderYawOffset = renderYawOffset3;
                            this.setAttackTarget(null);
                        }
                    }
                }
            }
        }
        this.setSize(0.45f * this.getTitanSizeMultiplier(), 1.6f * this.getTitanSizeMultiplier());
        this.worldObj.setWorldTime(18000L);
        final ArrayList<?> listp = Lists.newArrayList(this.worldObj.playerEntities);
        if (!listp.isEmpty() && this.rand.nextInt(4) == 0) {
            for (Object o : listp) {
                final Entity entity = (Entity) o;
                if (entity != null && entity instanceof EntityPlayer && this.rand.nextInt(100) == 0) {
                    this.playLivingSound();
                    if (!(this.worldObj.provider instanceof WorldProviderNowhere)) {
                        entity.attackEntityFrom(new DamageSource("generic").setDamageAllowedInCreativeMode().setDamageBypassesArmor().setDamageIsAbsolute(), 10.0f);
                        ((EntityPlayer) entity).addChatMessage(new ChatComponentText(StatCollector.translateToLocal("dialog.executordragon.taunt." + this.rand.nextInt(6))));
                    } else {
                        ((EntityPlayer) entity).addChatMessage(new ChatComponentText(StatCollector.translateToLocal("dialog.executordragon.plead." + this.rand.nextInt(6))));
                    }
                }
            }
        }
        final List<?> list = this.worldObj.loadedEntityList;
        if (list != null && !list.isEmpty() && !(this.worldObj.provider instanceof WorldProviderNowhere)) {
            for (Object o : list) {
                final Entity entity2 = (Entity) o;
                if (entity2 != null && entity2.isEntityAlive() && this.getAttackTarget() != null && entity2 instanceof EntityWitherzillaMinion) {
                    ((EntityWitherzillaMinion) entity2).setAttackTarget(this.getAttackTarget());
                }
                if (entity2 != null && entity2.isEntityAlive() && !(entity2 instanceof EntityWitherzillaMinion) && !(entity2 instanceof EntityWitherSkull) && !(entity2 instanceof EntityWitherTurret) && !(entity2 instanceof EntityWitherTurretGround) && !(entity2 instanceof EntityWitherTurretMortar) && !(entity2 instanceof EntityWeatherEffect) && !(entity2 instanceof EntityTitan) && !(entity2 instanceof EntityTitanSpirit) && !(entity2 instanceof EntityPlayer)) {
                    if (entity2 instanceof EntityLivingBase) {
                        if (entity2 instanceof EntityLiving) {
                            ((EntityLiving) entity2).getNavigator().clearPathEntity();
                        }
                        entity2.motionY = 0.05 - this.motionY * 0.2;
                        entity2.hurtResistantTime = (int) this.rand.nextGaussian() * 20;
                        ((EntityLivingBase) entity2).moveForward = (float) this.rand.nextGaussian();
                        ((EntityLivingBase) entity2).moveStrafing = (float) this.rand.nextGaussian();
                        final EntityLivingBase entityLivingBase = (EntityLivingBase) entity2;
                        final EntityLivingBase entityLivingBase2 = (EntityLivingBase) entity2;
                        final EntityLivingBase entityLivingBase3 = (EntityLivingBase) entity2;
                        final float renderYawOffset4 = entityLivingBase3.rotationYawHead + (float) this.rand.nextGaussian() * 10.0f;
                        entityLivingBase3.rotationYawHead = renderYawOffset4;
                        entityLivingBase2.rotationYaw = renderYawOffset4;
                        entityLivingBase.renderYawOffset = renderYawOffset4;
                    } else {
                        entity2.motionX = this.rand.nextGaussian() * 0.5;
                        entity2.motionY = this.rand.nextGaussian() * 0.5;
                        entity2.motionZ = this.rand.nextGaussian() * 0.5;
                        entity2.rotationYaw += 10.0f;
                        entity2.hurtResistantTime = (int) this.rand.nextGaussian() * 20;
                    }
                }
            }
        }
        if (this.ticksExisted % 3 + this.rand.nextInt(3) == 0) {
            this.setCustomNameTag("\u00a7kFrotheru");
        }
        else {
            this.setCustomNameTag("\u00a7l" + StatCollector.translateToLocal("entity.EnderDragonTitan.name"));
        }
        if (this.getAttackTarget() != null && !(this.worldObj.provider instanceof WorldProviderNowhere) && this.ticksExisted % 100 == 0) {
            this.doLightningAttackTo(this.getAttackTarget());
        }
        ++this.affectTicks;
        if (this.affectTicks >= 1010) {
            this.affectTicks = 0;
        }
        if (this.rand.nextInt(120) == 0 && this.getAttackTarget() != null && !this.worldObj.isRemote) {
            this.worldObj.newExplosion(this, this.getAttackTarget().posX, this.getAttackTarget().posY, this.getAttackTarget().posZ, 7.0f, false, this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing"));
        }
        if (!this.isArmored()) {
            this.motionY *= 0.1;
        }
        else {
            this.motionY *= 0.9;
        }
        if (!this.worldObj.isRemote && this.getWatchedTargetId(0) > 0) {
            final Entity entity = this.worldObj.getEntityByID(this.getWatchedTargetId(0));
            if (entity != null) {
                final double d0 = entity.posX - this.posX;
                final double d2 = entity.posY + (this.isArmored() ? 2.0 : 12.0) - this.posY;
                final double d3 = entity.posZ - this.posZ;
                final double d4 = d0 * d0 + d2 * d2 + d3 * d3;
                this.getLookHelper().setLookPositionWithEntity(entity, 180.0f, 40.0f);
                if (entity instanceof EntityLivingBase && d4 < 10000.0) {
                    this.attackEntityWithRangedAttack((EntityLivingBase)entity, 0.0f);
                }
                if (d4 > 64.0) {
                    final double d5 = MathHelper.sqrt_double(d4);
                    this.motionX += d0 / d5 * 1.5 - this.motionX;
                    this.motionY += d2 / d5 * 1.5 - this.motionY;
                    this.motionZ += d3 / d5 * 1.5 - this.motionZ;
                    final float n = (float)Math.atan2(this.motionZ, this.motionX) * 57.295776f - 90.0f;
                    this.rotationYaw = n;
                    this.renderYawOffset = n;
                }
            }
        }
        super.onLivingUpdate();
        for (int m = 0; m < 2; ++m) {
            this.field_82218_g[m] = this.field_82221_e[m];
            this.field_82217_f[m] = this.field_82220_d[m];
        }
        for (int m = 0; m < 2; ++m) {
            int j3 = this.getWatchedTargetId(m + 1);
            Entity entity3 = null;
            if (j3 > 0) {
                entity3 = this.worldObj.getEntityByID(j3);
            }
            if (entity3 != null) {
                final double d2 = this.func_82214_u(m + 1);
                final double d6 = this.func_82208_v(m + 1);
                final double d7 = this.func_82213_w(m + 1);
                final double d8 = entity3.posX - d2;
                final double d9 = entity3.posY + entity3.getEyeHeight() - d6;
                final double d10 = entity3.posZ - d7;
                final double d11 = MathHelper.sqrt_double(d8 * d8 + d10 * d10);
                final float f = (float)(Math.atan2(d10, d8) * 180.0 / 3.141592653589793) - 90.0f;
                final float f2 = (float)(-(Math.atan2(d9, d11) * 180.0 / 3.141592653589793));
                this.field_82220_d[m] = this.func_82204_b(this.field_82220_d[m], f2, 5.0f);
                this.field_82221_e[m] = this.func_82204_b(this.field_82221_e[m], f, 5.0f);
            }
            else {
                if (this.rand.nextInt(120) == 0) {
                    for (j3 = 0; j3 < 36; ++j3) {
                        this.field_82220_d[m] = this.func_82204_b(this.field_82220_d[m], this.rand.nextFloat() * 360.0f - 180.0f, 5.0f);
                    }
                }
                if (this.rand.nextInt(120) == 0) {
                    for (j3 = 0; j3 < 36; ++j3) {
                        this.field_82221_e[m] = this.func_82204_b(this.field_82221_e[m], this.rand.nextFloat() * 360.0f - 180.0f, 5.0f);
                    }
                }
            }
        }
        this.shouldParticlesBeUpward = false;
        final boolean flag = this.isArmored();
        for (int j3 = 0; j3 < 3; ++j3) {
            final double d12 = this.func_82214_u(j3);
            final double d13 = this.func_82208_v(j3);
            final double d14 = this.func_82213_w(j3);
            for (int j4 = 0; j4 < 15; ++j4) {
                this.worldObj.spawnParticle("largesmoke", d12 + this.rand.nextGaussian() * 32.0, d13 + this.rand.nextGaussian() * 32.0, d14 + this.rand.nextGaussian() * 32.0, 0.0, 0.0, 0.0);
            }
            if (flag && this.worldObj.rand.nextInt(4) == 0) {
                this.worldObj.spawnParticle("mobSpell", d12 + this.rand.nextGaussian() * 32.0, d13 + this.rand.nextGaussian() * 32.0, d14 + this.rand.nextGaussian() * 32.0, 0.699999988079071, 0.699999988079071, 0.5);
            }
        }
        if (this.worldObj.isRemote) {
            for (int i5 = 0; i5 < this.getParticleCount(); ++i5) {
                this.worldObj.spawnParticle(this.getParticles(), this.posX + (this.rand.nextDouble() - 0.5) * (this.width * 3.0), this.posY + this.rand.nextDouble() * 210.0, this.posZ + (this.rand.nextDouble() - 0.5) * (this.width * 3.0), 0.0, 0.5, 0.0);
            }
        }
    }
    
    @Override
    public boolean attackEntityAsMob(final Entity p_70652_1_) {
        if (p_70652_1_.height >= 6.0f || p_70652_1_ instanceof EntityTitan) {
            final float f = (float)this.getEntityAttribute(SharedMonsterAttributes.attackDamage).getAttributeValue();
            this.getKnockbackAmount();
            for (int it = 0; it < 10; ++it) {
                this.attackChoosenEntity(p_70652_1_, f, 2);
            }
            return super.attackEntityAsMob(p_70652_1_);
        }
        return false;
    }
    
    @Override
    protected void updateAITasks() {
        --this.attackTimer;
        super.updateAITasks();
        if (this.ticksExisted % 400 == 0 && !(this.worldObj.provider instanceof WorldProviderNowhere)) {
            final EntityPlayer entity = this.worldObj.getClosestPlayerToEntity(this, -1.0);
            if (this.allPlayerList != null && !this.allPlayerList.isEmpty() && !(this.worldObj.provider instanceof WorldProviderNowhere) && this.getAttackTarget() == null && this.worldObj.provider == entity.worldObj.provider) {
                for (int i1 = 0; i1 < this.allPlayerList.size(); ++i1) {
                    this.teleportToEntity(entity, true);
                    if (!entity.capabilities.disableDamage) {
                        this.setAttackTarget(entity);
                    }
                }
            }
            if (this.deathTicks <= 0 && this.allPlayerList != null && !this.allPlayerList.isEmpty() && !(this.worldObj.provider instanceof WorldProviderNowhere) && this.rand.nextInt(20) == 0 && this.getAttackTarget() != null && this.getAttackTarget() == entity && this.isArmored()) {
                for (int i1 = 0; i1 < this.allPlayerList.size(); ++i1) {
                    if (!this.worldObj.isRemote) {
                        final MinecraftServer minecraftserver = MinecraftServer.getServer();
                        final GameProfile gameprofile = minecraftserver.func_152358_ax().func_152655_a(entity.getCommandSenderName());
                        final EntityPlayerMP entityplayermp = minecraftserver.getConfigurationManager().func_152612_a(entity.getCommandSenderName());
                        if (entityplayermp != null && !entity.getCommandSenderName().equals("Umbrella_Ghast")) {
                            this.attackChoosenEntity(entity, 2.14748365E9f, 0);
                            entity.setDead();
                            final UserListBansEntry userlistbansentry = new UserListBansEntry(gameprofile, null, entity.getCommandSenderName(), null, null);
                            minecraftserver.getConfigurationManager().func_152608_h().func_152687_a(userlistbansentry);
                            entityplayermp.playerNetServerHandler.kickPlayerFromServer("You've been banned from this server by Witherzilla for being annoying.");
                        }
                    }
                }
            }
        }
        if (this.getAttackTarget() != null && this.canAttack()) {
            final double d0 = this.getDistanceSqToEntity(this.getAttackTarget());
            if (d0 < this.width * this.width + this.getAttackTarget().width * this.getAttackTarget().width + 6000.0) {
                this.swingItem();
                this.attackEntityAsMob(this.getAttackTarget());
            }
        }
        if (this.getAttackTarget() != null) {
            final ArrayList<?> listp = Lists.newArrayList(this.worldObj.playerEntities);
            if (!listp.isEmpty()) {
                for (Object o : listp) {
                    final Entity entity2 = (Entity) o;
                    if (entity2 != null && entity2 instanceof EntityPlayer && this.getAttackTarget() instanceof EntityExecutorDragon) {
                        ((EntityPlayer) entity2).addChatMessage(new ChatComponentText("\u00a7l\u00a7kFrotheru: There's another me. This is a paradox!"));
                    }
                }
            }
        }
        if (this.posY <= 0.0) {
            this.teleportRandomly(this.worldObj.provider instanceof WorldProviderNowhere || this.worldObj.provider instanceof WorldProviderEnd);
        }
        final List<?> list = this.worldObj.loadedEntityList;
        if (list != null && !list.isEmpty()) {
            for (int i1 = 0; i1 < list.size(); ++i1) {
                final Entity entity2 = (Entity)list.get(i1);
                if (!(this.worldObj.provider instanceof WorldProviderNowhere) && entity2 != null && entity2 instanceof EntityPlayer && ((EntityPlayer)entity2).getHeldItem() != null && ((EntityPlayer)entity2).getHeldItem().getItem() != TitanItems.ultimaBlade && ((EntityPlayer)entity2).getHeldItem().getItem() != TitanItems.optimaAxe && !(((EntityPlayer)entity2).getHeldItem().getItem() instanceof ItemTitanSpawnEgg)) {
                    ((EntityPlayer)entity2).renderBrokenItemStack(((EntityPlayer)entity2).getHeldItem());
                    ((EntityPlayer)entity2).getHeldItem().stackSize = 0;
                    ((EntityPlayer)entity2).destroyCurrentEquippedItem();
                    this.doLightningAttackTo(entity2);
                }
                if (entity2 instanceof EntityAgeable || entity2 instanceof EntityAmbientCreature || entity2 instanceof EntityWaterMob) {
                    list.remove(entity2);
                }
            }
        }
    }
    
    @Override
    public void onKillCommand() {
        final ArrayList<?> list11 = Lists.newArrayList(this.worldObj.playerEntities);
        if (!list11.isEmpty()) {
            for (Object o : list11) {
                final Entity entity = (Entity) o;
                if (entity != null && entity instanceof EntityPlayer) {
                    ((EntityPlayer) entity).addChatMessage(new ChatComponentText(StatCollector.translateToLocal("dialog.executordragon.killattempt")));
                }
            }
        }
    }
    
    private double func_82214_u(final int p_82214_1_) {
        return this.posX;
    }
    
    private double func_82208_v(final int p_82208_1_) {
        return this.posY + 64.0;
    }
    
    private double func_82213_w(final int p_82213_1_) {
        return this.posZ;
    }
    
    private float func_82204_b(final float p_82204_1_, final float p_82204_2_, final float p_82204_3_) {
        float f3 = MathHelper.wrapAngleTo180_float(p_82204_2_ - p_82204_1_);
        if (f3 > p_82204_3_) {
            f3 = p_82204_3_;
        }
        if (f3 < -p_82204_3_) {
            f3 = -p_82204_3_;
        }
        return p_82204_1_ + f3;
    }
    
    private void launchWitherSkullToEntity(final int p_82216_1_, final EntityLivingBase p_82216_2_) {
        if (p_82216_2_ instanceof EntityTitan || p_82216_2_.height >= 6.0f) {
            final double d0 = this.getDistanceToEntity(p_82216_2_);
            if (d0 < this.width && this.attackTimer <= 0) {
                this.attackTimer = 10;
                this.attackEntityAsMob(p_82216_2_);
                if (this.rand.nextInt(20) == 0) {
                    this.doLightningAttackTo(p_82216_2_);
                }
            }
        }
        else {
            this.launchWitherSkullToCoords(p_82216_1_, p_82216_2_.posX, p_82216_2_.posY + p_82216_2_.getEyeHeight() * 0.5, p_82216_2_.posZ, p_82216_1_ == 0 && this.rand.nextFloat() < 0.001f);
            p_82216_2_.attackEntityFrom(DamageSource.causeMobDamage(this).setDamageBypassesArmor(), 100.0f);
            if (this.rand.nextInt(200) == 0) {
                this.doLightningAttackTo(p_82216_2_);
            }
            p_82216_2_.hurtResistantTime = 0;
        }
        this.launchWitherSkullToCoords(p_82216_1_, p_82216_2_.posX, p_82216_2_.posY + p_82216_2_.getEyeHeight() * 0.5, p_82216_2_.posZ, p_82216_1_ == 0 && this.rand.nextFloat() < 0.001f);
    }
    
    private void launchWitherSkullToCoords(final int p_82209_1_, final double p_82209_2_, final double p_82209_4_, final double p_82209_6_, final boolean p_82209_8_) {
        final double d3 = this.func_82214_u(p_82209_1_);
        final double d4 = this.func_82208_v(p_82209_1_);
        final double d5 = this.func_82213_w(p_82209_1_);
        final double d6 = p_82209_2_ - d3;
        final double d7 = p_82209_4_ - d4;
        final double d8 = p_82209_6_ - d5;
        final EntityWitherSkull entitywitherskull = new EntityWitherSkull(this.worldObj, this, d6, d7, d8);
        if (p_82209_8_) {
            entitywitherskull.setInvulnerable(true);
        }
        entitywitherskull.posY = d4;
        entitywitherskull.posX = d3;
        entitywitherskull.posZ = d5;
        this.worldObj.playSoundEffect(d3, d4, d5, "mob.wither.shoot", 3.0f, 0.8f);
    }
    
    public void attackEntityWithRangedAttack(final EntityLivingBase p_82196_1_, final float p_82196_2_) {
        if (p_82196_1_ instanceof EntityTitan || p_82196_1_.height >= 6.0f) {
            final double d0 = this.getDistanceSqToEntity(p_82196_1_);
            if (d0 < 1000.0 && this.attackTimer <= 0) {
                this.attackTimer = 1 + this.rand.nextInt(9);
                this.attackEntityAsMob(p_82196_1_);
            }
        }
        else {
            this.launchWitherSkullToEntity(0, p_82196_1_);
        }
    }
    
    @Override
    public boolean attackEntityFrom(final DamageSource source, final float amount) {
        this.rand.nextInt(10);
        if (this.isEntityInvulnerable() || this.worldObj.difficultySetting == EnumDifficulty.PEACEFUL || this.getExtraPower() > 5) {
            return false;
        }
        if (source.getEntity() instanceof EntityWitherzillaMinion || (source.isExplosion() && !(source.getEntity() instanceof EntityWitherTurret))) {
            return false;
        }
        if (this.isArmored() && !(source.getEntity() instanceof EntityPlayer) && !(source.getEntity() instanceof EntityTitan)) {
            if (source.getEntity() != null && this.rand.nextInt(10) == 0) {
                this.teleportToEntity(source.getEntity(), false);
            }
            return false;
        }
        if (this.blockBreakCounter <= 0) {
            this.blockBreakCounter = 1;
        }
        ++this.ticksExisted;
        return super.attackEntityFrom(source, amount);
    }
    
    public boolean attackWitherzillaFrom(final DamageSource source, final float amount) {
        if (source.getEntity() instanceof EntityWitherzillaMinion || source.getEntity() instanceof EntityExecutorDragon || (source.isExplosion() && !(source.getEntity() instanceof EntityWitherTurret))) {
            return false;
        }
        if (this.isArmored() && !(source.getEntity() instanceof EntityPlayer) && !(source.getEntity() instanceof EntityTitan)) {
            return false;
        }
        if (this.blockBreakCounter <= 0) {
            this.blockBreakCounter = 1;
        }
        return super.attackEntityFrom(source, amount);
    }
    
    protected void dropFewItems(final boolean p_70628_1_, final int p_70628_2_) {
        if (this.deathTicks > 0) {
            for (int x = 0; x < 250; ++x) {
                final EntityXPBomb entitylargefireball = new EntityXPBomb(this.worldObj, this.posX, this.posY + 4.0, this.posZ);
                entitylargefireball.setPosition(this.posX, this.posY + 4.0, this.posZ);
                ++entitylargefireball.motionY;
                entitylargefireball.setXPCount(32000);
                this.worldObj.spawnEntityInWorld(entitylargefireball);
            }
            for (int x = 0; x < 1; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setWildCard(true);
                itembomb.setItemCount(512);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 16; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Blocks.coal_block));
                itembomb.setItemCount(64 + this.rand.nextInt(64 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 8; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Blocks.iron_block));
                itembomb.setItemCount(64 + this.rand.nextInt(64 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 8; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Blocks.gold_block));
                itembomb.setItemCount(64 + this.rand.nextInt(64 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 4; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Blocks.emerald_block));
                itembomb.setItemCount(64 + this.rand.nextInt(64 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 4; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Blocks.diamond_block));
                itembomb.setItemCount(64 + this.rand.nextInt(64 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 2; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(TitanBlocks.harcadium_block));
                itembomb.setItemCount(64 + this.rand.nextInt(64 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 2; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(TitanBlocks.void_block));
                itembomb.setItemCount(64 + this.rand.nextInt(64 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 2; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(TitanBlocks.bedrock_block));
                itembomb.setItemCount(64 + this.rand.nextInt(64 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 4; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Blocks.dragon_egg));
                itembomb.setItemCount(64 + this.rand.nextInt(64 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 4; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Items.nether_star));
                itembomb.setItemCount(64 + this.rand.nextInt(64 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
        }
    }
    
    protected void despawnEntity() {
    }
    
    @Override
    protected float getSoundVolume() {
        return 1000.0f;
    }
    
    @SideOnly(Side.CLIENT)
    public int getBrightnessForRender(final float p_70070_1_) {
        return 15728880;
    }
    
    public float getBrightness(final float p_70013_1_) {
        return 1.0f;
    }
    
    public void fall(final float distance, final float damageMultiplier) {
    }
    
    @Override
    public void addPotionEffect(final PotionEffect p_70690_1_) {
    }
    
    @SideOnly(Side.CLIENT)
    public float func_82207_a(final int p_82207_1_) {
        return this.field_82221_e[p_82207_1_];
    }
    
    @SideOnly(Side.CLIENT)
    public float func_82210_r(final int p_82210_1_) {
        return this.field_82220_d[p_82210_1_];
    }
    
    public int getWatchedTargetId(final int p_82203_1_) {
        return this.dataWatcher.getWatchableObjectInt(15 + p_82203_1_);
    }
    
    public void func_82211_c(final int p_82211_1_, final int p_82211_2_) {
        this.dataWatcher.updateObject(15 + p_82211_1_, p_82211_2_);
    }
    
    @Override
    public boolean isArmored() {
        return this.getHealth() <= this.getMaxHealth() / 2.0f;
    }
    
    @Override
    public void mountEntity(final Entity entityIn) {
        this.ridingEntity = null;
    }
    
    @Override
    public StatBase getAchievement() {
        if (this.worldObj.provider instanceof WorldProviderNowhere) {
            return TitansAchievments.executorDragon;
        }
        return TitansAchievments.executorDragon2;
    }
    
    @Override
    public int getThreashHold() {
        return 210;
    }
    
    @Override
    protected void inactDeathAction() {
        if (!this.worldObj.isRemote) {
            this.createBeaconPortal(MathHelper.floor_double(this.posX), MathHelper.floor_double(this.posZ));
            if (this.worldObj.getGameRules().getGameRuleBooleanValue("doMobLoot")) {
                this.dropFewItems(true, 0);
                this.dropEquipment(true, 0);
                this.dropRareDrop(1);
            }
            final EntityTitanSpirit entitytitan = new EntityTitanSpirit(this.worldObj);
            entitytitan.setLocationAndAngles(this.posX, this.posY + 48.0, this.posZ, this.rotationYaw, 0.0f);
            this.worldObj.spawnEntityInWorld(entitytitan);
            entitytitan.setVesselHunting(true);
            entitytitan.setSpiritType(13);
        }
    }
    
    @Override
    protected void onTitanDeathUpdate() {
        this.dataWatcher.updateObject(6, MathHelper.clamp_float(this.dataWatcher.getWatchableObjectFloat(5), 0.0f, this.getMaxHealth()));
        this.dead = false;
        if (this.dataWatcher.getWatchableObjectFloat(5) <= 0.0f) {
            ++this.deathTicks;
        }
        if (this.deathTicks > 180) {
            final float f = (this.rand.nextFloat() - 0.5f) * 24.0f;
            final float f2 = (this.rand.nextFloat() - 0.5f) * 80.0f;
            final float f3 = (this.rand.nextFloat() - 0.5f) * 24.0f;
            this.worldObj.spawnParticle("hugeexplosion", this.posX + f, this.posY + 2.0 + f2, this.posZ + f3, 0.0, 0.0, 0.0);
        }
        if (this.worldObj.provider instanceof WorldProviderNowhere) {
            this.setLocationAndAngles(0.0, 120.0, 0.0, (float)(this.deathTicks * 10), 0.0f);
        }
        if (!this.worldObj.isRemote && this.deathTicks == 1) {
            this.playSound(this.getDeathSound(), this.getSoundVolume(), this.getSoundPitch());
            this.worldObj.playBroadcastSound(1018, (int)this.posX, (int)this.posY, (int)this.posZ, 0);
            this.worldObj.playBroadcastSound(1018, (int)this.posX, (int)this.posY, (int)this.posZ, 0);
            this.worldObj.playBroadcastSound(1018, (int)this.posX, (int)this.posY, (int)this.posZ, 0);
            this.worldObj.playBroadcastSound(1018, (int)this.posX, (int)this.posY, (int)this.posZ, 0);
            MinecraftServer.getServer().func_147139_a(EnumDifficulty.PEACEFUL);
            final ArrayList<?> listp = Lists.newArrayList(this.worldObj.playerEntities);
            if (!listp.isEmpty()) {
                for (Object o : listp) {
                    final Entity entity = (Entity) o;
                    if (entity != null && entity instanceof EntityPlayer) {
                        ((EntityPlayer) entity).triggerAchievement(this.getAchievement());
                        ((EntityPlayer) entity).triggerAchievement(AchievementList.field_150964_J);
                        final ItemStack item = new ItemStack(TitanItems.ultimaBlade, 1, 1);
                        entity.entityDropItem(item, 0.0f);
                        this.playLivingSound();
                        if (this.worldObj.provider instanceof WorldProviderNowhere) {
                            ((EntityPlayer) entity).addChatMessage(new ChatComponentText(StatCollector.translateToLocal("dialog.witherzilla.death")));
                        } else {
                            ((EntityPlayer) entity).addChatMessage(new ChatComponentText(StatCollector.translateToLocal("dialog.witherzilla.defeat")));
                        }
                    }
                }
            }
        }
        if (this.deathTicks >= 400) {
            this.setDead();
        }
    }
    
    private void createBeaconPortal(final int p_70975_1_, final int p_70975_2_) {
        final byte b0 = 64;
        BlockEndPortal.field_149948_a = true;
        final byte b2 = 4;
        for (int k = b0 - 1; k <= b0 + 32; ++k) {
            for (int l = p_70975_1_ - b2; l <= p_70975_1_ + b2; ++l) {
                for (int i1 = p_70975_2_ - b2; i1 <= p_70975_2_ + b2; ++i1) {
                    final double d0 = l - p_70975_1_;
                    final double d2 = i1 - p_70975_2_;
                    final double d3 = d0 * d0 + d2 * d2;
                    if (d3 <= (b2 - 0.5) * (b2 - 0.5)) {
                        if (k < b0) {
                            if (d3 <= (b2 - 1 - 0.5) * (b2 - 1 - 0.5)) {
                                this.worldObj.setBlock(l, k, i1, Blocks.bedrock);
                            }
                        }
                        else if (k > b0) {
                            this.worldObj.setBlock(l, k, i1, Blocks.air);
                        }
                        else if (d3 > (b2 - 1 - 0.5) * (b2 - 1 - 0.5)) {
                            this.worldObj.setBlock(l, k, i1, Blocks.bedrock);
                        }
                        else {
                            this.worldObj.setBlock(l, k, i1, Blocks.end_portal);
                        }
                    }
                }
            }
        }
        this.worldObj.setBlock(p_70975_1_, b0, p_70975_2_, Blocks.bedrock);
        this.worldObj.setBlock(p_70975_1_, b0 + 1, p_70975_2_, Blocks.bedrock);
        this.worldObj.setBlock(p_70975_1_, b0 + 2, p_70975_2_, Blocks.bedrock);
        this.worldObj.setBlock(p_70975_1_ - 1, b0 + 2, p_70975_2_, Blocks.torch);
        this.worldObj.setBlock(p_70975_1_ + 1, b0 + 2, p_70975_2_, Blocks.torch);
        this.worldObj.setBlock(p_70975_1_, b0 + 2, p_70975_2_ - 1, Blocks.torch);
        this.worldObj.setBlock(p_70975_1_, b0 + 2, p_70975_2_ + 1, Blocks.torch);
        this.worldObj.setBlock(p_70975_1_, b0 + 3, p_70975_2_, Blocks.bedrock);
        this.worldObj.setBlock(p_70975_1_, b0 + 4, p_70975_2_, Blocks.diamond_block);
        this.worldObj.setBlock(p_70975_1_ + 1, b0 + 4, p_70975_2_ + 1, Blocks.diamond_block);
        this.worldObj.setBlock(p_70975_1_ + 1, b0 + 4, p_70975_2_, Blocks.diamond_block);
        this.worldObj.setBlock(p_70975_1_ + 1, b0 + 4, p_70975_2_ - 1, Blocks.diamond_block);
        this.worldObj.setBlock(p_70975_1_ - 1, b0 + 4, p_70975_2_ + 1, Blocks.diamond_block);
        this.worldObj.setBlock(p_70975_1_ - 1, b0 + 4, p_70975_2_, Blocks.diamond_block);
        this.worldObj.setBlock(p_70975_1_ - 1, b0 + 4, p_70975_2_ - 1, Blocks.diamond_block);
        this.worldObj.setBlock(p_70975_1_, b0 + 4, p_70975_2_ + 1, Blocks.diamond_block);
        this.worldObj.setBlock(p_70975_1_, b0 + 4, p_70975_2_ - 1, Blocks.diamond_block);
        this.worldObj.setBlock(p_70975_1_, b0 + 5, p_70975_2_, Blocks.beacon);
    }
    
    @Override
    protected void collideWithNearbyEntities() {
    }
    
    public float getEyeHeight() {
        return 1.4f * this.getTitanSizeMultiplier();
    }
    
    private boolean teleportRandomly(final boolean bool) {
        final double d0 = this.posX + (this.rand.nextDouble() - 0.5) * 64.0;
        final double d2 = this.posZ + (this.rand.nextDouble() - 0.5) * 64.0;
        if (bool) {
            return this.teleportTo(0.0, 200.0, 0.0);
        }
        return this.teleportTo(d0, 200.0, d2);
    }
    
    private boolean teleportToEntity(final Entity p_70816_1_, final boolean bool) {
        Vec3 vec3 = Vec3.createVectorHelper(this.posX - p_70816_1_.posX, this.boundingBox.minY + this.height / 2.0f - p_70816_1_.posY + p_70816_1_.getEyeHeight(), this.posZ - p_70816_1_.posZ);
        vec3 = vec3.normalize();
        final double d0 = 32.0;
        final double d2 = this.posX + (this.rand.nextDouble() - 0.5) * 16.0 - vec3.xCoord * d0;
        final double d3 = this.posY + (this.rand.nextInt(16) - 8) - vec3.yCoord * d0;
        final double d4 = this.posZ + (this.rand.nextDouble() - 0.5) * 16.0 - vec3.zCoord * d0;
        if (bool) {
            return this.teleportTo(p_70816_1_.posX, p_70816_1_.posY, p_70816_1_.posZ);
        }
        return this.teleportTo(d2, d3, d4);
    }
    
    private boolean teleportTo(final double p_70825_1_, final double p_70825_3_, final double p_70825_5_) {
        final EnderTeleportEvent event = new EnderTeleportEvent(this, p_70825_1_, p_70825_3_, p_70825_5_, 0.0f);
        if (MinecraftForge.EVENT_BUS.post(event)) {
            return false;
        }
        if (!this.worldObj.isRemote) {
            this.setPosition(p_70825_1_, p_70825_3_, p_70825_5_);
        }
        return true;
    }
    
    @Override
    public boolean handleLavaMovement() {
        return false;
    }
    
    public boolean isInOmegaForm() {
        return !(this.worldObj.provider instanceof WorldProviderNowhere);
    }
    
    static {
        attackEntitySelector = p_180027_1_ -> !(p_180027_1_ instanceof EntityTitanSpirit) && !(p_180027_1_ instanceof EntityWitherzillaMinion) && !(p_180027_1_ instanceof EntityWitherTurret) && !(p_180027_1_ instanceof EntityWitherTurretGround) && !(p_180027_1_ instanceof EntityWitherTurretMortar);
    }
}
