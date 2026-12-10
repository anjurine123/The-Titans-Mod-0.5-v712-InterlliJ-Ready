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
import net.minecraft.entity.titan.minion.EntityWitherzillaMinion;
import net.minecraft.entity.projectile.EntityWitherSkull;
import net.minecraft.world.storage.WorldInfo;
import net.minecraft.world.WorldServer;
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
import net.minecraft.entity.Entity;
import net.minecraft.world.WorldProviderEnd;
import net.minecraft.theTitans.world.WorldProviderVoid;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.titan.ai.EntityAINearestTargetTitan;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.world.World;
import net.minecraft.command.IEntitySelector;
import java.util.List;
import net.minecraft.entity.IRangedAttackMob;

public final class EntityWitherzilla extends EntityTitan implements IRangedAttackMob
{
    public static EntityWitherzilla theGod = null;
    private final float[] field_82220_d;
    private final float[] field_82221_e;
    private final float[] field_82217_f;
    private final float[] field_82218_g;
    private final int[] field_82223_h;
    private final int[] field_82224_i;
    private int blockBreakCounter;
    public int affectTicks;
    private int attackTimer;
    List<?> allPlayerList;
    private static final IEntitySelector attackEntitySelector;
    
    public EntityWitherzilla(final World worldIn) {
        super(worldIn);
        this.field_82220_d = new float[2];
        this.field_82221_e = new float[2];
        this.field_82217_f = new float[2];
        this.field_82218_g = new float[2];
        this.field_82223_h = new int[2];
        this.field_82224_i = new int[2];
        this.allPlayerList = this.worldObj.playerEntities;
        this.setSize(this.getAreaMP(0.1f), this.getAreaMP(0.1f));
        this.noClip = true;
        this.experienceValue = 5000000;
        this.playSound("thetitans:witherzillaSpawn", Float.MAX_VALUE, 1.0f);
        this.setMood(-10);
    }
    
    @Override
    protected void applyEntityAI() {
        this.targetTasks.addTask(1, new EntityAIHurtByTarget(this, true));
        this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, EntityWitherzilla.attackEntitySelector));
    }

    @Override
    public double getSpeed() {
        return 0.0;
    }

    @Override
    public double getHealthValue() {
        return super.getHealthValue() * 300.0;
    }
    
    @Override
    public int getNameColor() {
        return this.rand.nextInt(16777215);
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
        return this.getTitanSizeMultiplier();
    }
    
    @Override
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(15, 0);
        this.dataWatcher.addObject(16, 0);
        this.dataWatcher.addObject(17, 0);
    }
    
    protected String getLivingSound() {
        return "thetitans:witherzillaLiving";
    }
    
    @Override
    protected String getHurtSound() {
        return "thetitans:witherzillaGrunt";
    }
    
    @Override
    protected String getDeathSound() {
        return "thetitans:witherzillaDeath";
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
        this.teleportRandomly(this.worldObj.provider instanceof WorldProviderVoid || this.worldObj.provider instanceof WorldProviderEnd);
    }
    
    public void doLightningAttackTo(final Entity entity) {
        if (entity != null && this.isEntityAlive() && entity.isEntityAlive() && !(entity instanceof EntityTitanPart)) {
            this.attackChoosenEntity(entity, (float)this.getAttackValue(2500.0), 0);
            if (entity instanceof EntityPlayer) {
                if (this.rand.nextInt(1000) == 0) {
                    this.attackChoosenEntity(entity, ((EntityPlayer)entity).getHealth() / 2.0f, 0);
                }
                ((EntityPlayer)entity).addChatMessage(new ChatComponentText("\u00a7k" + this.rand.nextInt(1234567890)));
                if (((EntityPlayer) entity).inventory.hasItem(TitanItems.ultimaBlade) || ((EntityPlayer) entity).inventory.hasItem(TitanItems.optimaAxe) || ((EntityPlayer) entity).getGameProfile().getId().toString().equals("90f155bc-a9de-4f94-afaa-33f53290cde1")) {
                    final EntityPlayer entityPlayer = (EntityPlayer)entity;
                    entityPlayer.motionX *= 0.0;
                    final EntityPlayer entityPlayer2 = (EntityPlayer)entity;
                    entityPlayer2.motionY *= 0.0;
                    final EntityPlayer entityPlayer3 = (EntityPlayer)entity;
                    entityPlayer3.motionZ *= 0.0;
                }
            }
            this.worldObj.addWeatherEffect(new EntityUrLightning(this.worldObj, entity.posX, entity.posY, entity.posZ));
            if (entity instanceof EntityLivingBase && entity.height >= 6.0f && !(entity instanceof EntityTitan)) {
                ((EntityLivingBase)entity).setHealth(0.0f);
                this.attackChoosenEntity(entity, 2.14748365E9f, 0);
            }
            this.shakeNearbyPlayerCameras(10.0);
        }
    }
    
    @Override
    public void setAttackTarget(final EntityLivingBase p_70624_1_) {
        super.setAttackTarget(p_70624_1_);
    }
    
    @Override
    public void onLivingUpdate() {
        this.noClip = true;
        if (!this.isEntityAlive()) {
            this.setAttackTarget(null);
        }
        if (this.deathTicks > 0) {
            final float renderYawOffset = (float)(this.deathTicks * 20);
            this.rotationYawHead = renderYawOffset;
            this.rotationYaw = renderYawOffset;
            this.renderYawOffset = renderYawOffset;
        }
        if (this.worldObj.getWorldTime() != 18000L) {
            this.worldObj.setWorldTime(18000L);
        }
        this.motionY *= ((this.getAttackTarget() != null) ? 0.75 : 0.0);
        if (this.getAttackTarget() != null && !(this.worldObj.provider instanceof WorldProviderVoid) && this.ticksExisted % 100 == 0) {
            this.doLightningAttackTo(this.getAttackTarget());
        }
        if (this.isServer() && !(this.worldObj.provider instanceof WorldProviderVoid)) {
            final WorldServer worldserver = MinecraftServer.getServer().worldServers[0];
            final WorldInfo worldinfo = worldserver.getWorldInfo();
            if (this.getAttackTarget() != null && this.getAttackTarget() instanceof EntityEnderColossus && worldinfo.isRaining()) {
                worldinfo.setRainTime(0);
                worldinfo.setThunderTime(0);
                worldinfo.setRaining(false);
                worldinfo.setThundering(false);
            }
            else if (!worldinfo.isRaining()) {
                worldinfo.setRainTime(9999999);
                worldinfo.setThunderTime(1000000);
                worldinfo.setRaining(true);
                worldinfo.setThundering(true);
            }
        }
        if (!(this.worldObj.provider instanceof WorldProviderVoid)) {
            if (this.rand.nextInt(5) == 0) {
                for (int l = 0; l < 10; ++l) {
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
            if (this.getDistance(0.0, 200.0, 0.0) > 500.0) {
                this.setPosition(0.0, 200.0, 0.0);
            }
            final List<?> listp = this.worldObj.loadedEntityList;
            if (this.isServer() && listp != null && !listp.isEmpty() && this.rand.nextInt(4) == 0) {
                for (Object o : listp) {
                    final Entity entity = (Entity) o;
                    if (entity != null && entity.isEntityAlive()) {
                        if (entity instanceof EntityWitherTurret && !((EntityWitherTurret) entity).isPlayerCreated()) {
                            this.setPosition(0.0, 200.0, 0.0);
                            final float renderYawOffset2 = 0.0f;
                            this.rotationYawHead = renderYawOffset2;
                            this.rotationYaw = renderYawOffset2;
                            this.renderYawOffset = renderYawOffset2;
                            this.setAttackTarget(null);
                        } else if (entity instanceof EntityWitherTurretGround && !((EntityWitherTurretGround) entity).isPlayerCreated()) {
                            this.setPosition(0.0, 200.0, 0.0);
                            final float renderYawOffset3 = 0.0f;
                            this.rotationYawHead = renderYawOffset3;
                            this.rotationYaw = renderYawOffset3;
                            this.renderYawOffset = renderYawOffset3;
                            this.setAttackTarget(null);
                        } else if (entity instanceof EntityWitherTurretMortar && !((EntityWitherTurretMortar) entity).isPlayerCreated()) {
                            this.setPosition(0.0, 200.0, 0.0);
                            final float renderYawOffset4 = 0.0f;
                            this.rotationYawHead = renderYawOffset4;
                            this.rotationYaw = renderYawOffset4;
                            this.renderYawOffset = renderYawOffset4;
                            this.setAttackTarget(null);
                        }
                    }
                }
            }
        }
        if (this.rand.nextInt(1000) == 0 && !this.allPlayerList.isEmpty()) {
            for (Object o : this.allPlayerList) {
                final EntityPlayer player = (EntityPlayer) o;
                if (player != null) {
                    this.playLivingSound();
                    if (!(this.worldObj.provider instanceof WorldProviderVoid)) {
                        player.attackEntityFrom(new DamageSource("generic").setDamageAllowedInCreativeMode().setDamageBypassesArmor().setDamageIsAbsolute(), 10.0f);
                        player.addChatMessage(new ChatComponentText(StatCollector.translateToLocal("dialog.witherzilla.taunt." + this.rand.nextInt(6))));
                    } else {
                        player.addChatMessage(new ChatComponentText(StatCollector.translateToLocal("dialog.witherzilla.plead." + this.rand.nextInt(6))));
                    }
                }
            }
        }
        ++this.affectTicks;
        if (this.affectTicks >= 1010) {
            this.affectTicks = 0;
        }
        if (this.isServer() && this.rand.nextInt(120) == 0 && this.getAttackTarget() != null) {
            this.worldObj.newExplosion(this, this.getAttackTarget().posX, this.getAttackTarget().posY, this.getAttackTarget().posZ, 7.0f, false, this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing"));
        }
        if (this.isEntityAlive() && this.isServer() && this.getWatchedTargetId(0) > 0) {
            final Entity entity2 = this.worldObj.getEntityByID(this.getWatchedTargetId(0));
            if (entity2 != null) {
                final double d0 = entity2.posX - this.posX;
                final double d2 = entity2.posY - this.posY;
                final double d3 = entity2.posZ - this.posZ;
                final double d4 = d0 * d0 + d2 * d2 + d3 * d3;
                this.getLookHelper().setLookPositionWithEntity(entity2, 180.0f, 40.0f);
                if (entity2 instanceof EntityLivingBase && d4 < 10000.0) {
                    this.attackEntityWithRangedAttack((EntityLivingBase)entity2, 0.0f);
                }
                if (d4 > 10.0) {
                    final double d5 = MathHelper.sqrt_double(d4);
//                    this.motionX += d0 / d5 * 1.5 - this.motionX;
//                    this.motionY += d2 / d5 * 1.5 - this.motionY;
//                    this.motionZ += d3 / d5 * 1.5 - this.motionZ;
                    final float n = (float)Math.atan2(this.motionZ, this.motionX) * 57.295776f - 90.0f;
                    this.rotationYaw = n;
                    this.renderYawOffset = n;
                }
                else {
                    if (entity2 instanceof EntityLivingBase) {
                        this.attackEntityWithRangedAttack((EntityLivingBase)entity2, 0.0f);
                    }
                }
            }
        }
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
        if (this.ticksExisted % 5 == 0) {
            for (int j4 = 0; j4 < 3; ++j4) {
                final double d12 = this.func_82214_u(j4);
                final double d13 = this.func_82208_v(j4);
                final double d14 = this.func_82213_w(j4);
                for (int j5 = 0; j5 < 15; ++j5) {
                    this.worldObj.spawnParticle("largesmoke", d12 + this.rand.nextGaussian() * 32.0, d13 + this.rand.nextGaussian() * 32.0, d14 + this.rand.nextGaussian() * 32.0, 0.0, 0.0, 0.0);
                }
                if (this.isArmored() && this.worldObj.rand.nextInt(4) == 0) {
                    this.worldObj.spawnParticle("mobSpell", d12 + this.rand.nextGaussian() * 32.0, d13 + this.rand.nextGaussian() * 32.0, d14 + this.rand.nextGaussian() * 32.0, 0.699999988079071, 0.699999988079071, 0.5);
                }
            }
            if (this.isClient()) {
                for (int i4 = 0; i4 < this.getParticleCount(); ++i4) {
                    this.worldObj.spawnParticle(this.getParticles(), this.posX + (this.rand.nextDouble() - 0.5) * (this.width * 3.0), this.posY + this.rand.nextDouble() * 210.0, this.posZ + (this.rand.nextDouble() - 0.5) * (this.width * 3.0), 0.0, 0.5, 0.0);
                }
            }
        }
        super.onLivingUpdate();
    }
    
    @Override
    protected void onHitboxUpdate() {
        this.setSize(0.9f, 2.844f);
    }
    
    @Override
    public void collideWithEntities(final EntityTitanPart part, final List<? extends Entity> entities) {
    }
    
    @Override
    public boolean attackEntityAsMob(final Entity p_70652_1_) {
        if (p_70652_1_.height >= 6.0f || p_70652_1_ instanceof EntityTitan) {
            final float f = (float)this.getAttackValue(1.0);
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
        if (this.posY <= 0.0) {
            this.teleportRandomly(this.worldObj.provider instanceof WorldProviderVoid || this.worldObj.provider instanceof WorldProviderEnd);
        }
        for (int i = 1; i < 3; ++i) {
            if (this.ticksExisted >= this.field_82223_h[i - 1] && this.getAttackTarget() != null) {
                this.field_82223_h[i - 1] = this.ticksExisted + this.rand.nextInt(20);
                final int k2 = i - 1;
                final int l2 = this.field_82224_i[i - 1];
                this.field_82224_i[k2] = this.field_82224_i[i - 1] + 1;
                if (l2 > 15) {
                    for (int i2 = 0; i2 < 100; ++i2) {
                        final float f = 100.0f;
                        final float f2 = 20.0f;
                        final double d0 = MathHelper.getRandomDoubleInRange(this.rand, this.posX - f, this.posX + f);
                        final double d2 = MathHelper.getRandomDoubleInRange(this.rand, this.posY - f2, this.posY + f2);
                        final double d3 = MathHelper.getRandomDoubleInRange(this.rand, this.posZ - f, this.posZ + f);
                        this.launchWitherSkullToCoords(i + 1, d0, d2, d3, true);
                    }
                    this.field_82224_i[i - 1] = 0;
                }
                final int i3 = this.getWatchedTargetId(i);
                if (i3 > 0) {
                    final Entity entity = this.worldObj.getEntityByID(i3);
                    if (entity != null && entity.isEntityAlive()) {
                        this.launchWitherSkullToEntity(i + 1, (EntityLivingBase)entity);
                        this.field_82223_h[i - 1] = this.ticksExisted;
                        this.field_82224_i[i - 1] = 0;
                    }
                    else {
                        this.func_82211_c(i, 0);
                    }
                }
                else if (this.getAttackTarget() != null && this.getAttackTarget().isEntityAlive()) {
                    this.func_82211_c(i, this.getAttackTarget().getEntityId());
                }
                else {
                    this.func_82211_c(i, 0);
                }
            }
        }
        if (this.getAttackTarget() != null) {
            this.func_82211_c(0, this.getAttackTarget().getEntityId());
        }
        else {
            this.func_82211_c(0, 0);
        }
        super.updateAITasks();
    }
    
    @Override
    public void onKillCommand() {
        final List<?> list = this.worldObj.playerEntities;
        if (list != null && !list.isEmpty()) {
            for (Object o : list) {
                final Entity entity = (Entity) o;
                if (entity != null) {
                    ((EntityPlayer) entity).addChatMessage(new ChatComponentText(StatCollector.translateToLocal("dialog.witherzilla.killattempt")));
                }
            }
        }
    }
    
    private double func_82214_u(final int p_82214_1_) {
        if (p_82214_1_ <= 0) {
            return this.posX;
        }
        final float f = (this.renderYawOffset + 180 * (p_82214_1_ - 1)) / 180.0f * 3.1415927f;
        final float f2 = MathHelper.cos(f);
        return this.posX + f2 * 1.3;
    }
    
    private double func_82208_v(final int p_82208_1_) {
        return (p_82208_1_ <= 0) ? (this.posY + 3.0) : (this.posY + 2.2);
    }
    
    private double func_82213_w(final int p_82213_1_) {
        if (p_82213_1_ <= 0) {
            return this.posZ;
        }
        final float f = (this.renderYawOffset + 180 * (p_82213_1_ - 1)) / 180.0f * 3.1415927f;
        final float f2 = MathHelper.sin(f);
        return this.posZ + f2 * 1.3;
    }
    
    private float func_82204_b(final float p_82204_1_, final float p_82204_2_, final float p_82204_3_) {
        float f3 = MathHelper.wrapAngleTo180_float(p_82204_2_ - p_82204_1_);
        if (f3 > p_82204_3_) {
            f3 = p_82204_3_;
        }
        else if (f3 < -p_82204_3_) {
            f3 = -p_82204_3_;
        }
        return p_82204_1_ + f3;
    }
    
    private void launchWitherSkullToEntity(final int p_82216_1_, final EntityLivingBase p_82216_2_) {
        if (p_82216_2_ instanceof EntityTitan || p_82216_2_.height >= 6.0f) {
            final double d0 = this.getDistanceToEntity(p_82216_2_);
            if (d0 < p_82216_2_.width && this.attackTimer <= 0) {
                this.attackTimer = 10;
                this.attackEntityAsMob(p_82216_2_);
                if (this.rand.nextInt(20) == 0) {
                    this.doLightningAttackTo(p_82216_2_);
                }
            }
        }
        else {
            this.launchWitherSkullToCoords(p_82216_1_, p_82216_2_.posX, p_82216_2_.posY + p_82216_2_.getEyeHeight() * 0.5, p_82216_2_.posZ, p_82216_1_ == 0 && this.rand.nextFloat() < 0.001f);
            if (!(this.worldObj.provider instanceof WorldProviderVoid)) {
                this.doLightningAttackTo(p_82216_2_);
            }
        }
        this.launchWitherSkullToCoords(p_82216_1_, p_82216_2_.posX, p_82216_2_.posY + p_82216_2_.getEyeHeight() * 0.5, p_82216_2_.posZ, p_82216_1_ == 0 && this.rand.nextFloat() < 0.001f);
    }
    
    private void launchWitherSkullToCoords(final int p_82209_1_, final double p_82209_2_, final double p_82209_4_, final double p_82209_6_, final boolean p_82209_8_) {
        if (this.isEntityAlive()) {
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
            this.worldObj.playSoundEffect(d3, d4, d5, "mob.wither.shoot", 5.0f, 0.7f);
        }
    }
    
    public void attackEntityWithRangedAttack(final EntityLivingBase p_82196_1_, final float p_82196_2_) {
        this.launchWitherSkullToEntity(0, p_82196_1_);
    }
    
    @Override
    public boolean attackEntityFrom(final DamageSource source, final float amount) {
        if (this.isEntityInvulnerable() || this.worldObj.difficultySetting == EnumDifficulty.PEACEFUL || this.getExtraPower() > 5) {
            return false;
        }
        if (source.getEntity() instanceof EntityWitherzillaMinion || (source.isExplosion() && !(source.getEntity() instanceof EntityWitherTurret))) {
            return false;
        }
        if (this.isArmored() && !(source.getEntity() instanceof EntityPlayer) && !(source.getEntity() instanceof EntityTitan)) {
            if (this.rand.nextInt(10) == 0 && source.getEntity() != null) {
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
        if (source.getEntity() instanceof EntityWitherzillaMinion || source.getEntity() instanceof EntityWitherzilla || (source.isExplosion() && !(source.getEntity() instanceof EntityWitherTurret))) {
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
        return this.getTitanHealth() <= this.getMaxHealth() / 2.0f;
    }
    
    @Override
    public void mountEntity(final Entity entityIn) {
        this.ridingEntity = null;
    }
    
    @Override
    public StatBase getAchievement() {
        if (this.worldObj.provider instanceof WorldProviderVoid) {
            return TitansAchievments.witherzilla;
        }
        return TitansAchievments.witherzilla2;
    }
    
    @Override
    public int getThreashHold() {
        return 210;
    }
    
    @Override
    protected void inactDeathAction() {
        if (this.isServer()) {
            this.createBeaconPortal(MathHelper.floor_double(this.posX), MathHelper.floor_double(this.posZ));
            if (this.worldObj.getGameRules().getGameRuleBooleanValue("doMobLoot")) {
                this.dropFewItems(true, 0);
                this.dropEquipment(true, 0);
                this.dropRareDrop(1);
            }
            final EntityTitanSpirit entitytitan = new EntityTitanSpirit(this.worldObj);
            entitytitan.setLocationAndAngles(this.posX, this.posY + 48.0, this.posZ, this.rotationYaw, 0.0f);
            this.worldObj.spawnEntityInWorld(entitytitan);
            entitytitan.setVesselHunting(false);
            entitytitan.setSpiritType(12);
            theGod = null;
        }
    }
    
    @Override
    protected void onTitanDeathUpdate() {
        this.dataWatcher.updateObject(6, MathHelper.clamp_float(this.getTitanHealth(), 0.0f, this.getTitanMaxHealth()));
        this.dead = false;
        if (this.getTitanHealth() <= 0.0f) {
            ++this.deathTicks;
        }
        if (this.deathTicks > 180) {
            final float f = (this.rand.nextFloat() - 0.5f) * 24.0f;
            final float f2 = (this.rand.nextFloat() - 0.5f) * 80.0f;
            final float f3 = (this.rand.nextFloat() - 0.5f) * 24.0f;
            this.worldObj.spawnParticle("hugeexplosion", this.posX + f, this.posY + 2.0 + f2, this.posZ + f3, 0.0, 0.0, 0.0);
        }
        if (this.worldObj.provider instanceof WorldProviderVoid) {
            this.setLocationAndAngles(0.0, 120.0, 0.0, (float)(this.deathTicks * 10), 0.0f);
        }
        if (this.isServer() && this.deathTicks == 1) {
            this.playSound(this.getDeathSound(), this.getSoundVolume(), this.getSoundPitch());
            this.worldObj.playBroadcastSound(1018, (int)this.posX, (int)this.posY, (int)this.posZ, 0);
            this.worldObj.playBroadcastSound(1018, (int)this.posX, (int)this.posY, (int)this.posZ, 0);
            this.worldObj.playBroadcastSound(1018, (int)this.posX, (int)this.posY, (int)this.posZ, 0);
            this.worldObj.playBroadcastSound(1018, (int)this.posX, (int)this.posY, (int)this.posZ, 0);
            MinecraftServer.getServer().func_147139_a(EnumDifficulty.PEACEFUL);
            final List<?> listp = this.worldObj.playerEntities;
            if (listp != null && !listp.isEmpty()) {
                for (Object o : listp) {
                    final EntityPlayer player = (EntityPlayer) o;
                    if (player != null) {
                        player.triggerAchievement(this.getAchievement());
                        player.triggerAchievement(AchievementList.field_150964_J);
                        final ItemStack item = new ItemStack(TitanItems.ultimaBlade, 1, 1);
                        player.entityDropItem(item, 0.0f);
                        this.playLivingSound();
                        if (this.worldObj.provider instanceof WorldProviderVoid) {
                            player.addChatMessage(new ChatComponentText(StatCollector.translateToLocal("dialog.witherzilla.death")));
                        } else {
                            player.addChatMessage(new ChatComponentText(StatCollector.translateToLocal("dialog.witherzilla.defeat")));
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
                    if (d3 <= (b2 - 0.5) * (b2 - 0.5) && k < b0) {
                        if (d3 <= (b2 - 1 - 0.5) * (b2 - 1 - 0.5)) {
                            this.worldObj.setBlock(l, k, i1, Blocks.bedrock);
                        }
                        else {
                            this.worldObj.setBlock(l, k, i1, Blocks.bedrock);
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
        if (this.isServer()) {
            this.setPosition(p_70825_1_, p_70825_3_, p_70825_5_);
        }
        return true;
    }
    
    @Override
    public boolean handleLavaMovement() {
        return false;
    }
    
    public boolean isInOmegaForm() {
        return !(this.worldObj.provider instanceof WorldProviderVoid);
    }
    
    @Override
    protected String getMinion() {
        return "thetitans.WitherBossMinion";
    }
    
    @Override
    protected double cap() {
        return super.cap();
    }
    
    static {
        attackEntitySelector = p_180027_1_ -> !(p_180027_1_ instanceof EntityTitanSpirit) && !(p_180027_1_ instanceof EntityWitherzillaMinion) && !(p_180027_1_ instanceof EntityWitherTurret) && !(p_180027_1_ instanceof EntityWitherTurretGround) && !(p_180027_1_ instanceof EntityWitherTurretMortar);
    }
}
