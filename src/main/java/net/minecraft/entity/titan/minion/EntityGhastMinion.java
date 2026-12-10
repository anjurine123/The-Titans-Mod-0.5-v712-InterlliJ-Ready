// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.minion;

import net.minecraft.entity.projectile.EntityTitanFireball;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.entity.projectile.EntityPotion;
import net.minecraft.entity.projectile.EntityHarcadiumArrow;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.stats.AchievementList;
import net.minecraft.theTitans.common.api.DamageSourceExtra;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.entity.misc.EntityXPBomb;
import net.minecraft.util.Vec3;
import java.util.List;
import net.minecraft.entity.projectile.EntityGhastMinionFireball;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.EnumDifficulty;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.util.MathHelper;
import net.minecraft.theTitans.client.ClientProxy;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.boss.EntityDragonPart;
import net.minecraft.entity.IEntityMultiPart;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.util.StatCollector;
import net.minecraft.entity.titan.EntityTitan;
import net.minecraft.entity.titan.ai.EntityAINearestTargetTitan;
import net.minecraft.entity.deity.IDeity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.titan.ai.EntityAIHurtByTargetTitan;
import net.minecraft.entity.titan.EntityGhastTitan;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.world.World;
import net.minecraft.entity.ai.EntityAIArrowAttack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.IRangedAttackMob;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.EntityCreature;

public class EntityGhastMinion extends EntityCreature implements IMob, IRangedAttackMob, ITemplar
{
    public EntityLiving master;
    public int courseChangeCooldown;
    public double waypointX;
    public double waypointY;
    public double waypointZ;
    private Entity targetedEntity;
    private int aggroCooldown;
    public int prevAttackCounter;
    public int attackCounter;
    protected int explosionStrength;
    public EntityLiving entityToHeal;
    private int attackPattern;
    private final EntityAIArrowAttack aiArrowAttack;
    public int deathTicks;
    
    public EntityGhastMinion(final World worldIn) {
        super(worldIn);
        this.aiArrowAttack = new EntityAIArrowAttack(this, 1.0, 5, 64.0f);
        this.explosionStrength = 1;
        this.setSize(4.5f, 4.5f);
        this.isImmuneToFire = true;
        this.experienceValue = 20;
        this.tasks.addTask(0, new EntityAIFindEntityNearestInjuredAlly(this));
        this.targetTasks.addTask(0, new EntityAIHurtByTargetTitan(this, true, new Class[] { EntityGhastMinion.class, EntityGhastTitan.class }));
        if (TheTitans.TitansFFAMode) {
            this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IDeity.GhastTitanSorter));
        }
        else {
            this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IDeity.SearchForAThingToKill));
        }
    }
    
    public String getSummonName() {
        return "GhastMinion";
    }
    
    public boolean isAIEnabled() {
        return true;
    }
    
    protected boolean canTriggerWalking() {
        return false;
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
    
    public boolean canAttackClass(final Class p_70686_1_) {
        return p_70686_1_ != EntityGhastMinion.class && p_70686_1_ != EntityGhastTitan.class;
    }
    
    public String getCommandSenderName() {
        if (this.getMinionType() == EnumMinionType.LORD) {
            return "Sorrow, The Crying Lord";
        }
        return StatCollector.translateToLocal("entity.Ghast.name") + " " + StatCollector.translateToLocal("rank." + this.getMinionType().getKey());
    }
    
    protected void fall(final float p_70069_1_) {
    }
    
    protected void updateFallState(final double p_70064_1_, final boolean p_70064_3_) {
    }
    
    public boolean attackEntityAsMob(final Entity p_70652_1_) {
        float f = (float)this.getEntityAttribute(SharedMonsterAttributes.attackDamage).getAttributeValue();
        int i = 0;
        if (p_70652_1_ instanceof EntityLivingBase) {
            f += EnchantmentHelper.getEnchantmentModifierLiving(this, (EntityLivingBase)p_70652_1_);
            i += EnchantmentHelper.getKnockbackModifier(this, (EntityLivingBase)p_70652_1_);
        }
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
            if (i > 0) {
                p_70652_1_.addVelocity(-MathHelper.sin(this.rotationYaw * 3.1415927f / 180.0f) * i * 0.5f, 0.1, MathHelper.cos(this.rotationYaw * 3.1415927f / 180.0f) * i * 0.5f);
                this.motionX *= 0.6;
                this.motionZ *= 0.6;
            }
            final int k = EnchantmentHelper.getFireAspectModifier(this);
            if (k > 0) {
                p_70652_1_.setFire(k * 4);
            }
            if (p_70652_1_ instanceof EntityLivingBase) {
                EnchantmentHelper.func_151384_a((EntityLivingBase)p_70652_1_, this);
            }
            EnchantmentHelper.func_151385_b(this, p_70652_1_);
        }
        return flag;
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
    
    @SideOnly(Side.CLIENT)
    public boolean func_110182_bF() {
        return this.dataWatcher.getWatchableObjectByte(16) != 0;
    }
    
    public void func_175454_a(final boolean p_175454_1_) {
        this.dataWatcher.updateObject(16, (byte)(p_175454_1_ ? 1 : 0));
    }
    
    public int func_175453_cd() {
        return this.explosionStrength;
    }
    
    public void onUpdate() {
        if (this.isDead && this.getMinionType() == EnumMinionType.LORD && this.getHealth() > 0.0f && !this.worldObj.isRemote) {
            this.isDead = false;
        }
        super.onUpdate();
        if (this.getAttackTarget() != null) {
            this.getLookHelper().setLookPosition(this.getAttackTarget().posX, this.getAttackTarget().posY + this.getAttackTarget().getEyeHeight(), this.getAttackTarget().posZ, 180.0f, 180.0f);
        }
    }
    
    protected void updateAITasks() {
        if (this.rand.nextInt(60) == 0 && this.getAttackTarget() != null) {
            this.setCombatTask();
            if (!this.onGround) {
                this.attackPattern = 0;
            }
            else {
                this.attackPattern = 1;
            }
        }
        if (this.master != null) {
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
                    if (entity != null && entity instanceof EntityGhastTitan) {
                        this.master = (EntityLiving) entity;
                    }
                }
            }
        }
        if (this.getAttackTarget() != null && !this.canEntityBeSeen(this.getAttackTarget()) && this.rand.nextInt(150) == 0) {
            this.setAttackTarget(null);
        }
        if (!this.worldObj.isRemote && this.worldObj.difficultySetting == EnumDifficulty.PEACEFUL) {
            this.setDead();
        }
        this.despawnEntity();
        this.prevAttackCounter = this.attackCounter;
        double d0 = this.waypointX - this.posX;
        double d2 = this.waypointY - this.posY;
        double d3 = this.waypointZ - this.posZ;
        double d4 = d0 * d0 + d2 * d2 + d3 * d3;
        if (d4 < 1.0 || d4 > 10000.0) {
            if (this.master != null) {
                final double x = this.master.posX;
                final double y = this.master.posY - 32.0;
                final double z = this.master.posZ;
                d0 += this.rand.nextDouble() * 96.0 - 48.0;
                d2 += this.rand.nextDouble() * 96.0 - 48.0;
                d3 += this.rand.nextDouble() * 96.0 - 48.0;
                this.waypointX = x + d0;
                this.waypointY = y + d2;
                this.waypointZ = z + d3;
            }
            else if (this.getAttackTarget() != null) {
                this.waypointX = this.getAttackTarget().posX + (this.rand.nextDouble() * 2.0 - 1.0) * 16.0;
                this.waypointY = this.getAttackTarget().posY + 32.0 + (this.rand.nextDouble() * 2.0 - 1.0) * 16.0;
                this.waypointZ = this.getAttackTarget().posZ + (this.rand.nextDouble() * 2.0 - 1.0) * 16.0;
            }
            else {
                final EntityPlayer player = this.worldObj.getClosestPlayerToEntity(this, 512.0);
                if (player != null) {
                    this.waypointX = player.posX + (this.rand.nextDouble() * 2.0 - 1.0) * 16.0;
                    this.waypointY = player.posY + 32.0 + (this.rand.nextDouble() * 2.0 - 1.0) * 16.0;
                    this.waypointZ = player.posZ + (this.rand.nextDouble() * 2.0 - 1.0) * 16.0;
                }
                else {
                    this.waypointX = this.posX + (this.rand.nextDouble() * 2.0 - 1.0) * 16.0;
                    this.waypointY = this.posY + (this.rand.nextDouble() * 2.0 - 1.0) * 16.0;
                    this.waypointZ = this.posZ + (this.rand.nextDouble() * 2.0 - 1.0) * 16.0;
                }
            }
        }
        if (this.courseChangeCooldown-- <= 0) {
            this.courseChangeCooldown += this.rand.nextInt(5) + 2;
            d4 = MathHelper.sqrt_double(d4);
            if (this.isCourseTraversable(this.waypointX, this.waypointY, this.waypointZ, d4)) {
                if (this.master != null && this.getDistanceSqToEntity(this.master) > 4096.0) {
                    this.motionX += d0 / d4 * ((this.getMinionType() == EnumMinionType.ZEALOT) ? 0.8 : 0.2);
                    this.motionY += d2 / d4 * ((this.getMinionType() == EnumMinionType.ZEALOT) ? 0.8 : 0.2);
                    this.motionZ += d3 / d4 * ((this.getMinionType() == EnumMinionType.ZEALOT) ? 0.8 : 0.2);
                }
                else {
                    this.motionX += d0 / d4 * ((this.getMinionType() == EnumMinionType.ZEALOT) ? 0.4 : 0.1);
                    this.motionY += d2 / d4 * ((this.getMinionType() == EnumMinionType.ZEALOT) ? 0.4 : 0.1);
                    this.motionZ += d3 / d4 * ((this.getMinionType() == EnumMinionType.ZEALOT) ? 0.4 : 0.1);
                }
            }
            else {
                this.waypointX = this.posX;
                this.waypointY = this.posY;
                this.waypointZ = this.posZ;
            }
        }
        if (this.targetedEntity != null && this.targetedEntity.isDead) {
            this.targetedEntity = null;
        }
        if (this.targetedEntity == null || this.aggroCooldown-- <= 0) {
            this.targetedEntity = this.getAttackTarget();
            if (this.targetedEntity != null) {
                this.aggroCooldown = 20;
            }
        }
        final double d5 = 100.0;
        if (this.targetedEntity != null && this.targetedEntity.getDistanceSqToEntity(this) < d5 * d5) {
            final double d6 = 2.0;
            final Vec3 vec3 = this.getLook(1.0f);
            final double d7 = this.targetedEntity.posX + this.targetedEntity.motionX - (this.posX + vec3.xCoord * d6);
            final double d8 = this.targetedEntity.posY + 1.0 - (this.posY + vec3.yCoord * d6 + 1.0);
            final double d9 = this.targetedEntity.posZ + this.targetedEntity.motionZ - (this.posZ + vec3.zCoord * d6);
            final float n = -(float)Math.atan2(d7, d9) * 180.0f / 3.1415927f;
            this.rotationYaw = n;
            this.renderYawOffset = n;
            if (this.canEntityBeSeen(this.targetedEntity)) {
                if (this.attackCounter == 10) {
                    this.worldObj.playAuxSFXAtEntity(null, 1007, (int)this.posX, (int)this.posY, (int)this.posZ, 0);
                }
                ++this.attackCounter;
                if (this.attackCounter > 20 && TheTitans.isHeraldLevel(this.getMinionType())) {
                    this.worldObj.playAuxSFXAtEntity(null, 1008, (int)this.posX, (int)this.posY, (int)this.posZ, 0);
                    final EntityGhastMinionFireball entitylargefireball = new EntityGhastMinionFireball(this.worldObj, this, d7, d8, d9);
                    entitylargefireball.field_92057_e = this.explosionStrength;
                    entitylargefireball.posX = this.posX + vec3.xCoord * d6;
                    entitylargefireball.posY = this.posY + vec3.yCoord * d6 + 1.0;
                    entitylargefireball.posZ = this.posZ + vec3.zCoord * d6;
                    this.worldObj.spawnEntityInWorld(entitylargefireball);
                }
                if (this.attackCounter >= (TheTitans.isHeraldLevel(this.getMinionType()) ? 40 : 20)) {
                    this.worldObj.playAuxSFXAtEntity(null, 1008, (int)this.posX, (int)this.posY, (int)this.posZ, 0);
                    final EntityGhastMinionFireball entitylargefireball = new EntityGhastMinionFireball(this.worldObj, this, d7, d8, d9);
                    entitylargefireball.field_92057_e = this.explosionStrength;
                    entitylargefireball.posX = this.posX + vec3.xCoord * d6;
                    entitylargefireball.posY = this.posY + vec3.yCoord * d6 + 1.0;
                    entitylargefireball.posZ = this.posZ + vec3.zCoord * d6;
                    this.worldObj.spawnEntityInWorld(entitylargefireball);
                    this.attackCounter = ((this.getMinionTypeInt() >= 2) ? 0 : -40);
                }
            }
            else if (this.attackCounter > 0) {
                --this.attackCounter;
            }
        }
        else {
            final float n2 = -(float)Math.atan2(this.motionX, this.motionZ) * 180.0f / 3.1415927f;
            this.rotationYaw = n2;
            this.renderYawOffset = n2;
            if (this.attackCounter > 0) {
                --this.attackCounter;
            }
        }
        if (!this.worldObj.isRemote) {
            final byte b1 = this.dataWatcher.getWatchableObjectByte(16);
            final byte b2 = (byte)((this.attackCounter > 10) ? 1 : 0);
            if (b1 != b2) {
                this.dataWatcher.updateObject(16, b2);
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
    
    private boolean isCourseTraversable(final double p_70790_1_, final double p_70790_3_, final double p_70790_5_, final double p_70790_7_) {
        final double d4 = (this.waypointX - this.posX) / p_70790_7_;
        final double d5 = (this.waypointY - this.posY) / p_70790_7_;
        final double d6 = (this.waypointZ - this.posZ) / p_70790_7_;
        final AxisAlignedBB axisalignedbb = this.boundingBox.copy();
        for (int i = 1; i < p_70790_7_; ++i) {
            axisalignedbb.offset(d4, d5, d6);
            if (!this.worldObj.getCollidingBoundingBoxes(this, axisalignedbb).isEmpty()) {
                return false;
            }
        }
        return true;
    }
    
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(16, (byte)0);
        this.dataWatcher.addObject(19, 0);
    }
    
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getAttributeMap().registerAttribute(SharedMonsterAttributes.attackDamage);
        this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(6.0);
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(1.0);
        this.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(100.0);
    }
    
    protected String getLivingSound() {
        return TheTitans.isHeraldLevel(this.getMinionType()) ? "thetitans:titanGhastLiving" : "mob.ghast.moan";
    }
    
    protected String getHurtSound() {
        return TheTitans.isHeraldLevel(this.getMinionType()) ? "thetitans:titanGhastGrunt" : "mob.ghast.scream";
    }
    
    protected String getDeathSound() {
        return TheTitans.isHeraldLevel(this.getMinionType()) ? "thetitans:titanGhastDeath" : "mob.ghast.death";
    }
    
    protected float getSoundPitch() {
        return TheTitans.isHeraldLevel(this.getMinionType()) ? (super.getSoundPitch() + (0.8f - this.getMinionTypeInt() * 0.1f)) : super.getSoundPitch();
    }
    
    protected Item getDropItem() {
        return Items.gunpowder;
    }
    
    protected void dropFewItems(final boolean p_70628_1_, final int p_70628_2_) {
        for (int j = this.rand.nextInt(2) + this.rand.nextInt(1 + p_70628_2_), k = 0; k < j; ++k) {
            this.dropItem(Items.ghast_tear, 1);
        }
        for (int j = this.rand.nextInt(3) + this.rand.nextInt(1 + p_70628_2_), k = 0; k < j; ++k) {
            this.dropItem(Items.gunpowder, 1);
        }
        IMinion.minionLoot(this, this, this.worldObj, this.rand, p_70628_2_);
    }
    
    protected float getSoundVolume() {
        return 10.0f;
    }
    
    public boolean getCanSpawnHere() {
        return this.rand.nextInt(20) == 0 && super.getCanSpawnHere() && this.worldObj.difficultySetting != EnumDifficulty.PEACEFUL;
    }
    
    public int getMaxSpawnedInChunk() {
        return 1;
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
    
    public void writeEntityToNBT(final NBTTagCompound tagCompound) {
        super.writeEntityToNBT(tagCompound);
        tagCompound.setInteger("ExplosionPower", this.explosionStrength);
        tagCompound.setInteger("MinionType", this.getMinionTypeInt());
    }
    
    public void readEntityFromNBT(final NBTTagCompound tagCompund) {
        super.readEntityFromNBT(tagCompund);
        if (tagCompund.hasKey("ExplosionPower", 99)) {
            this.explosionStrength = tagCompund.getInteger("ExplosionPower");
        }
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
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(IMinion.getMinionHealthMultiplier(10.0, miniontype, 2));
        this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(IMinion.getMinionAttackMultiplier(6.0, miniontype, 2));
        this.experienceValue = IMinion.getMinionExpMultiplier(12, miniontype);
        this.setHealth(this.getMaxHealth());
    }
    
    public float getEyeHeight() {
        return 3.0f;
    }
    
    public void onLivingUpdate() {
        if (this.isEntityAlive() || !TheTitans.isHeraldLevel(this.getMinionType())) {
            super.onLivingUpdate();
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
            IMinion.healAlly(this, this.entityToHeal, 64.0);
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
            IMinion.heraldOnUpdate(this, this.worldObj, this.rand, false, 0.0f, 0.8);
        }
    }
    
    public boolean attackEntityFrom(final DamageSource source, final float amount) {
        if (this.isEntityInvulnerable() || source.getDamageType().equals("thorns") || (TheTitans.isHeraldLevel(this.getMinionType()) && source == DamageSourceExtra.radiation)) {
            return false;
        }
        if (source.getEntity() instanceof EntityGhastMinion || source.getEntity() instanceof EntityGhastTitan) {
            return false;
        }
        if ("fireball".equals(source.getDamageType()) && source.getEntity() instanceof EntityPlayer) {
            super.attackEntityFrom(source, 1000.0f);
            ((EntityPlayer)source.getEntity()).triggerAchievement(AchievementList.ghast);
            return true;
        }
        final Entity entity = source.getEntity();
        if (entity instanceof EntityLivingBase) {
            IMinion.callAllies(this, (EntityLivingBase)entity, this.getEntityAttribute(SharedMonsterAttributes.followRange).getBaseValue());
        }
        return super.attackEntityFrom(source, amount);
    }
    
    public void TransformEntity(final Entity entity) {
        entity.worldObj.newExplosion(entity, entity.posX, entity.posY, entity.posZ, 8.0f, true, entity.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing"));
        final EntityGhastTitan entitytitan = new EntityGhastTitan(entity.worldObj);
        entitytitan.setLocationAndAngles(entity.posX, entity.posY, entity.posZ, entity.rotationYaw, 0.0f);
        entity.setDead();
        entity.worldObj.spawnEntityInWorld(entitytitan);
        entitytitan.playSound("thetitans:titanGhastLiving", 10000.0f, 0.8f);
    }
    
    public void setCombatTask() {
        this.tasks.removeTask(this.aiArrowAttack);
        if (this.attackPattern == 0 && TheTitans.isHeraldLevel(this.getMinionType())) {
            this.tasks.addTask(0, this.aiArrowAttack);
        }
    }
    
    public IEntityLivingData onSpawnWithEgg(final IEntityLivingData p_110161_1_) {
        super.onSpawnWithEgg(p_110161_1_);
        IMinion.minionRandomizer(this, this.worldObj, this.rand, this.worldObj.getClosestPlayerToEntity(this, -1.0), "GhastMinion", this.posX, this.posY, this.posZ);
        return p_110161_1_;
    }
    
    public void attackEntityWithRangedAttack(final EntityLivingBase p_82196_1_, final float p_82196_2_) {
        this.attackCounter = 10;
        this.swingItem();
        this.worldObj.playAuxSFXAtEntity(null, 1007, (int)this.posX, (int)this.posY, (int)this.posZ, 0);
        if (this.getDistanceSqToEntity(p_82196_1_) < p_82196_1_.width * p_82196_1_.width + 36.0) {
            this.attackEntityAsMob(p_82196_1_);
        }
        else {
            switch (this.rand.nextInt(5)) {
                case 0: {
                    for (int i = 0; i < 100; ++i) {
                        final EntityHarcadiumArrow entityarrow = new EntityHarcadiumArrow(this.worldObj, this, p_82196_1_, 4.0f, 16.0f);
                        entityarrow.setIsCritical(true);
                        entityarrow.setDamage(p_82196_2_ * 2.0f + this.rand.nextGaussian() * 0.25 + this.worldObj.difficultySetting.getDifficultyId() * 0.11f);
                        this.worldObj.spawnEntityInWorld(entityarrow);
                        final double d8 = 4.0;
                        final Vec3 vec3 = this.getLook(1.0f);
                        entityarrow.posX = this.posX + vec3.xCoord * d8;
                        entityarrow.posY = this.posY + vec3.yCoord * d8 + 1.0;
                        entityarrow.posZ = this.posZ + vec3.zCoord * d8;
                    }
                    break;
                }
                case 1: {
                    for (int i = 0; i < 200; ++i) {
                        final EntityPotion entitypotion = new EntityPotion(this.worldObj, this, (this.rand.nextInt(5) == 0) ? 32660 : ((this.rand.nextInt(4) == 0) ? 32696 : ((this.rand.nextInt(3) == 0) ? 32698 : 32732)));
                        if (p_82196_1_.isEntityUndead()) {
                            entitypotion.setPotionDamage(32725);
                        }
                        final double d9 = p_82196_1_.posY + 0.5;
                        entitypotion.rotationPitch += 20.0f;
                        final double d10 = p_82196_1_.posX + p_82196_1_.motionX - this.posX;
                        final double d11 = d9 - this.posY;
                        final double d12 = p_82196_1_.posZ + p_82196_1_.motionZ - this.posZ;
                        final float f1 = MathHelper.sqrt_double(d10 * d10 + d12 * d12);
                        entitypotion.setThrowableHeading(d10, d11 + f1 * 0.2f, d12, 2.0f, 25.0f);
                        this.worldObj.spawnEntityInWorld(entitypotion);
                        final double d13 = 4.0;
                        final Vec3 vec4 = this.getLook(1.0f);
                        entitypotion.posX = this.posX + vec4.xCoord * d13;
                        entitypotion.posY = this.posY + vec4.yCoord * d13 + 1.0;
                        entitypotion.posZ = this.posZ + vec4.zCoord * d13;
                    }
                    break;
                }
                case 2: {
                    this.worldObj.newExplosion(this, p_82196_1_.posX, p_82196_1_.posY + 1.0, p_82196_1_.posZ, 2.0f, false, false);
                    p_82196_1_.attackEntityFrom(DamageSourceExtra.lightningBolt, 100.0f);
                    this.worldObj.addWeatherEffect(new EntityLightningBolt(this.worldObj, p_82196_1_.posX, p_82196_1_.posY, p_82196_1_.posZ));
                    this.worldObj.addWeatherEffect(new EntityLightningBolt(this.worldObj, p_82196_1_.posX, p_82196_1_.posY, p_82196_1_.posZ));
                    this.worldObj.addWeatherEffect(new EntityLightningBolt(this.worldObj, p_82196_1_.posX, p_82196_1_.posY, p_82196_1_.posZ));
                    this.worldObj.addWeatherEffect(new EntityLightningBolt(this.worldObj, p_82196_1_.posX, p_82196_1_.posY, p_82196_1_.posZ));
                    break;
                }
                case 3: {
                    for (int i = 0; i < 50; ++i) {
                        final double d14 = 4.0;
                        final Vec3 vec5 = this.getLook(1.0f);
                        this.worldObj.playAuxSFXAtEntity(null, 1008, (int)this.posX, (int)this.posY, (int)this.posZ, 0);
                        this.getDistanceSqToEntity(p_82196_1_);
                        final double d15 = p_82196_1_.posX + p_82196_1_.motionX - (this.posX + vec5.xCoord * d14);
                        final double d16 = p_82196_1_.posY + 1.0 - (this.posY + vec5.yCoord * d14 + 1.0);
                        final double d17 = p_82196_1_.posZ + p_82196_1_.motionZ - (this.posZ + vec5.zCoord * d14);
                        final EntityGhastMinionFireball entityfireball = new EntityGhastMinionFireball(this.worldObj, this, d15 + this.getRNG().nextGaussian() * 9.0, d16, d17 + this.getRNG().nextGaussian() * 9.0);
                        entityfireball.field_92057_e = this.explosionStrength;
                        this.worldObj.spawnEntityInWorld(entityfireball);
                        entityfireball.posX = this.posX + vec5.xCoord * d14;
                        entityfireball.posY = this.posY + vec5.yCoord * d14 + 1.0;
                        entityfireball.posZ = this.posZ + vec5.zCoord * d14;
                    }
                    break;
                }
                case 4: {
                    final double d18 = 4.0;
                    final Vec3 vec6 = this.getLook(1.0f);
                    this.worldObj.playAuxSFXAtEntity(null, 1008, (int)this.posX, (int)this.posY, (int)this.posZ, 0);
                    this.getDistanceSqToEntity(p_82196_1_);
                    final double d19 = p_82196_1_.posX + p_82196_1_.motionX - (this.posX + vec6.xCoord * d18);
                    final double d20 = p_82196_1_.posY + 1.0 - (this.posY + vec6.yCoord * d18 + 1.0);
                    final double d21 = p_82196_1_.posZ + p_82196_1_.motionZ - (this.posZ + vec6.zCoord * d18);
                    final EntityTitanFireball entityfireball2 = new EntityTitanFireball(this.worldObj, this, d19 + this.getRNG().nextGaussian() * 9.0, d20, d21 + this.getRNG().nextGaussian() * 9.0);
                    this.worldObj.spawnEntityInWorld(entityfireball2);
                    entityfireball2.posX = this.posX + vec6.xCoord * d18;
                    entityfireball2.posY = this.posY + vec6.yCoord * d18 + 1.0;
                    entityfireball2.posZ = this.posZ + vec6.zCoord * d18;
                    break;
                }
            }
        }
    }
    
    public EntityLiving getMaster() {
        return this.master;
    }
    
    public void setMaster(final EntityLiving entity) {
        this.master = entity;
    }
    
    public String getSummonSound() {
        return "mob.ghast.moan";
    }
    
    public float getSummonVolume() {
        return 10.0f;
    }
    
    public float getSummonPitch() {
        return 1.0f;
    }
    
    public boolean startGrounded() {
        return false;
    }
    
    public static class EntityAIFindEntityNearestInjuredAlly extends EntityAIBase
    {
        private final EntityGhastMinion field_179434_b;
        private EntityLivingBase field_179433_e;
        
        public EntityAIFindEntityNearestInjuredAlly(final EntityGhastMinion entityCaveSpiderPriest) {
            this.field_179434_b = entityCaveSpiderPriest;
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
            final List<?> list = this.field_179434_b.worldObj.getEntitiesWithinAABB(EntityGhastMinion.class, this.field_179434_b.boundingBox.expand(d0, d0, d0));
            if (list.isEmpty()) {
                return false;
            }
            for (Object o : list) {
                final EntityGhastMinion entity = (EntityGhastMinion) o;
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
        
        protected double func_179431_f() {
            return 100.0;
        }
    }
}
