// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.minion;

import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.util.MathHelper;
import java.util.Iterator;
import java.util.List;

import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.EntityDamageSource;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.boss.EntityDragon;

import net.minecraft.entity.SharedMonsterAttributes;
import cpw.mods.fml.common.Loader;
import net.minecraft.entity.titan.EntityZombieTitan;
import net.minecraft.theTitans.common.events.EventData;
import net.minecraft.entity.titan.EntityTitan;
import net.minecraft.entity.titan.ai.EntityAINearestTargetTitan;
import net.minecraft.entity.deity.IDeity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.theTitans.common.api.TargetingSorter;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.monster.EntityGiantZombie;

public class EntityGiantZombieBetter extends EntityGiantZombie implements IMinion
{
    public EntityLiving master;
    private TargetingSorter TargetSorter;
    
    public EntityGiantZombieBetter(final World worldIn) {
        super(worldIn);
        this.TargetSorter = null;
        this.setSize(3.0f, 12.0f);
        this.stepHeight = 3.0f;
        this.func_110163_bv();
        this.TargetSorter = new TargetingSorter(this);
        this.isImmuneToFire = true;
        this.experienceValue = 6000;
        this.tasks.addTask(0, new EntityAISwimming(this));
        this.targetTasks.addTask(1, new EntityAIHurtByTarget(this, true));
        if (TheTitans.TitansFFAMode) {
            this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IDeity.ZombieTitanSorter));
        }
        else {
            this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IDeity.SearchForAThingToKill));
        }
    }
    
    public String getSummonName() {
        return "GiantMinion";
    }
    
    public boolean isAIEnabled() {
        return true;
    }
    
    public int getTotalArmorValue() {
        return 20;
    }
    
    public void setDead() {
        super.setDead();
        if (this.master != null && this.master instanceof EntityTitan) {
            ((EntityTitan)this.master).retractMinionNumFromType(this.getMinionType());
        }
    }
    
    public EnumMinionType getMinionType() {
        return EnumMinionType.SPECIAL;
    }
    
    public boolean getCanSpawnHere() {
        return EventData.isTitanMode(this.worldObj) && super.getCanSpawnHere();
    }
    
    public boolean canAttackClass(final Class p_70686_1_) {
        if ((p_70686_1_ != EntityZombieMinion.class && p_70686_1_ != EntityGiantZombieBetter.class && p_70686_1_ != EntityZombieTitan.class))
            return true;
        Loader.isModLoaded("MutantCreatures");
        return false;
    }
    
    protected void despawnEntity() {
        this.entityAge = 0;
    }
    
    public float getEyeHeight() {
        return 10.440001f;
    }
    
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(100.0);
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(TheTitans.adjustValueToProgressionSystem(this.worldObj, 1.0E8));
        this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(TheTitans.adjustValueToProgressionSystem(this.worldObj, 5000.0));
        this.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(1.0);
    }
    
    private EntityLivingBase doJumpDamage(final double X, final double Y, final double Z, final double dist, final double damage, final int knock) {
        final List<?> var5 = this.worldObj.selectEntitiesWithinAABB(EntityLivingBase.class, this.boundingBox.expand(dist, dist, dist), IDeity.ZombieTitanSorter);
        var5.sort(this.TargetSorter);
        final Iterator<?> var6 = var5.iterator();
        Entity var7 = null;
        EntityLivingBase var8 = null;
        while (var6.hasNext()) {
            var7 = (Entity)var6.next();
            var8 = (EntityLivingBase)var7;
            if (var8 != null && var8 != this && var8.isEntityAlive() && !(var8 instanceof EntityZombieTitan) && !(var8 instanceof EntityGiantZombieBetter) && !(var8 instanceof EntityZombieMinion)) {
                if (var8 instanceof EntityDragon) {
                    final EntityDragon dr = (EntityDragon)var8;
                    final DamageSource var9 = DamageSource.setExplosionSource(null).setExplosion();
                    dr.attackEntityFromPart(dr.dragonPartBody, var9, (float)damage);
                }
                final EntityDamageSource var10 = (EntityDamageSource)new EntityDamageSource("explosion.player", this).setDifficultyScaled().setExplosion();
                if (this.rand.nextInt(2) == 0) {
                    var10.setDamageBypassesArmor();
                }
                if (this.canAttackClass(var8.getClass())) {
                    var8.attackEntityFrom(var10, (float)damage);
                }
                this.worldObj.playSoundAtEntity(var8, "random.explode", 0.85f, 1.0f + (this.rand.nextFloat() - this.rand.nextFloat()) * 0.5f);
                if (knock != 0) {
                    final double ks = knock * 0.25 + this.rand.nextDouble() + this.rand.nextDouble();
                    final double inair = knock * 0.5;
                    final float f3 = (float)Math.atan2(var8.posZ - this.posZ, var8.posX - this.posX);
                    var8.addVelocity(Math.cos(f3) * ks, inair, Math.sin(f3) * ks);
                    if (this.rand.nextInt(5) == 0) {
                        var8.hurtResistantTime = 0;
                    }
                }
                if (!(var8 instanceof EntityPlayerMP)) {
                    continue;
                }
                final EntityPlayerMP player = (EntityPlayerMP)var8;
                player.mcServer.getConfigurationManager().sendPacketToAllPlayers(new S12PacketEntityVelocity(player));
            }
        }
        return null;
    }
    
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (this.ticksExisted % 20 == 0 && (!this.worldObj.isDaytime() || this.rand.nextInt(5) == 0)) {
            this.heal(this.worldObj.isDaytime() ? (1.0f + this.rand.nextFloat() * 4.0f) : (5.0f + this.rand.nextFloat() * 15.0f));
        }
        this.setSize(3.0f, 12.0f);
        this.ignoreFrustumCheck = true;
        if (this.motionX != 0.0 && this.motionZ != 0.0 && this.rand.nextInt(5) == 0) {
            final int i = MathHelper.floor_double(this.posX);
            final int j = MathHelper.floor_double(this.posY - 0.20000000298023224 - this.yOffset);
            final int k = MathHelper.floor_double(this.posZ);
            final Block block = this.worldObj.getBlock(i, j, k);
            if (block.getMaterial() != Material.air) {
                this.worldObj.spawnParticle("blockcrack_" + Block.getIdFromBlock(block) + "_" + this.worldObj.getBlockMetadata(i, j, k), this.posX + (this.rand.nextFloat() - 0.5) * this.width, this.boundingBox.minY + 0.1, this.posZ + (this.rand.nextFloat() - 0.5) * this.width, 4.0 * (this.rand.nextFloat() - 0.5), 0.5, (this.rand.nextFloat() - 0.5) * 4.0);
            }
        }
    }
    
    public float getBlockPathWeight(final int p_70783_1_, final int p_70783_2_, final int p_70783_3_) {
        return 0.5f - this.worldObj.getLightBrightness(p_70783_1_, p_70783_2_, p_70783_3_);
    }
    
    protected String getLivingSound() {
        return "mob.zombie.say";
    }
    
    protected String getHurtSound() {
        return "mob.zombie.hurt";
    }
    
    protected String getDeathSound() {
        return "mob.zombie.death";
    }
    
    protected void func_145780_a(final int p_145780_1_, final int p_145780_2_, final int p_145780_3_, final Block p_145780_4_) {
        this.playSound("mob.irongolem.walk", 2.0f, 0.9f);
        final double dx = this.posX + 4.0 * -Math.sin(Math.toRadians(this.renderYawOffset));
        final double dz = this.posZ - 4.0 * -Math.cos(Math.toRadians(this.renderYawOffset));
        this.doJumpDamage(dx, this.posY, dz, 2.0, 500 + this.rand.nextInt(4500), 0);
    }
    
    protected float getSoundVolume() {
        return 7.0f;
    }
    
    protected Item getDropItem() {
        return Items.rotten_flesh;
    }
    
    protected void dropFewItems(final boolean p_70628_1_, final int p_70628_2_) {
        if (this.master != null) {
            return;
        }
        for (int j = this.rand.nextInt(13) + this.rand.nextInt(1 + p_70628_2_), k = 0; k < j; ++k) {
            this.dropItem(Items.feather, 1);
        }
        for (int j = this.rand.nextInt(13) + this.rand.nextInt(2 + p_70628_2_), k = 0; k < j; ++k) {
            this.dropItem(Items.rotten_flesh, 1);
        }
        if (p_70628_1_ && (this.rand.nextInt(5) == 0 || this.rand.nextInt(1 + p_70628_2_) > 0)) {
            this.dropItem(Items.iron_ingot, 1);
        }
        if (p_70628_1_ && (this.rand.nextInt(5) == 0 || this.rand.nextInt(1 + p_70628_2_) > 0)) {
            this.dropItem(Items.carrot, 1);
        }
        if (p_70628_1_ && (this.rand.nextInt(5) == 0 || this.rand.nextInt(1 + p_70628_2_) > 0)) {
            this.dropItem(Items.potato, 1);
        }
    }
    
    protected void addRandomArmor() {
        switch (this.rand.nextInt(3)) {
            case 0: {
                this.dropItem(Items.iron_shovel, 1);
                break;
            }
            case 1: {
                this.dropItem(Items.iron_sword, 1);
                break;
            }
            case 2: {
                this.dropItem(Items.iron_helmet, 1);
                break;
            }
        }
    }
    
    protected float getSoundPitch() {
        return this.isChild() ? ((this.rand.nextFloat() - this.rand.nextFloat()) * 0.1f + 1.0f) : ((this.rand.nextFloat() - this.rand.nextFloat()) * 0.1f + 0.5f);
    }
    
    public void onKillEntity(final EntityLivingBase entityLivingIn) {
        super.onKillEntity(entityLivingIn);
        if (entityLivingIn.getMaxHealth() <= 100.0) {
            entityLivingIn.motionY += 15.0;
        }
        this.heal(this.worldObj.isDaytime() ? (5.0f + this.rand.nextFloat() * 15.0f) : (15.0f + this.rand.nextFloat() * 30.0f));
        if (entityLivingIn instanceof EntityVillager) {
            final EntityZombieMinion entityzombie = new EntityZombieMinion(this.worldObj);
            entityzombie.copyLocationAndAnglesFrom(entityLivingIn);
            this.worldObj.removeEntity(entityLivingIn);
            entityzombie.onSpawnWithEgg(null);
            entityzombie.setVillager(true);
            if (entityLivingIn.isChild()) {
                entityzombie.setChild(true);
            }
            this.worldObj.spawnEntityInWorld(entityzombie);
            this.worldObj.playAuxSFXAtEntity(null, 1016, (int)this.posX, (int)this.posY, (int)this.posZ, 0);
        }
    }
    
    public boolean attackEntityAsMob(final Entity par1Entity) {
        if (par1Entity != null) {
            final List<?> var5 = this.worldObj.selectEntitiesWithinAABB(EntityLivingBase.class, par1Entity.boundingBox.expand(6.0, 6.0, 6.0), IDeity.ZombieTitanSorter);
            var5.sort(this.TargetSorter);
            final Iterator<?> var6 = var5.iterator();
            Entity var7 = null;
            EntityLivingBase var8 = null;
            while (var6.hasNext()) {
                var7 = (Entity)var6.next();
                var8 = (EntityLivingBase)var7;
                if (var8 != null && var8 != this && var8.isEntityAlive() && !(var8 instanceof EntityZombieTitan) && !(var8 instanceof EntityGiantZombieBetter) && !(var8 instanceof EntityZombieMinion)) {
                    if (var8 instanceof EntityDragon) {
                        final EntityDragon dr = (EntityDragon)var8;
                        final DamageSource var9 = DamageSource.setExplosionSource(null).setExplosion();
                        dr.attackEntityFromPart(dr.dragonPartBody, var9, 5000.0f);
                    }
                    final EntityDamageSource var10 = (EntityDamageSource)new EntityDamageSource("explosion.player", this).setDifficultyScaled().setExplosion();
                    if (this.rand.nextInt(2) == 0) {
                        var10.setDamageBypassesArmor();
                    }
                    if (this.canAttackClass(var8.getClass())) {
                        var8.attackEntityFrom(var10, 5000.0f);
                    }
                    this.worldObj.playSoundAtEntity(var8, "random.explode", 0.85f, 1.0f + (this.rand.nextFloat() - this.rand.nextFloat()) * 0.5f);
                    final double ks = 0.25 + this.rand.nextDouble() + this.rand.nextDouble();
                    final double inair = 0.5;
                    final float f3 = (float)Math.atan2(var8.posZ - this.posZ, var8.posX - this.posX);
                    var8.addVelocity(Math.cos(f3) * ks, inair, Math.sin(f3) * ks);
                    if (!(var8 instanceof EntityPlayerMP)) {
                        continue;
                    }
                    final EntityPlayerMP player = (EntityPlayerMP)var8;
                    player.mcServer.getConfigurationManager().sendPacketToAllPlayers(new S12PacketEntityVelocity(player));
                }
            }
        }
        if (super.attackEntityAsMob(par1Entity)) {
            if (par1Entity != null && par1Entity instanceof EntityLivingBase) {
                final double ks2;
                final double inair2;
                final float f4 = (float)Math.atan2(par1Entity.posZ - this.posZ, par1Entity.posX - this.posX);
                if (par1Entity.onGround) {
                    ks2 = 1.75;
                    inair2 = 1.75;
                }
                else {
                    ks2 = 3.0;
                    inair2 = 0.5;
                }
                par1Entity.addVelocity(Math.cos(f4) * ks2, inair2, Math.sin(f4) * ks2);
            }
            return true;
        }
        return false;
    }
    
    public void addVelocity(final double p_70024_1_, final double p_70024_3_, final double p_70024_5_) {
        this.motionX += p_70024_1_ * 0.1;
        this.motionY += p_70024_3_ * 0.1;
        this.motionZ += p_70024_5_ * 0.1;
    }
    
    protected void updateAITasks() {
        if (this.getAttackTarget() != null && this.onGround) {
            this.getMoveHelper().setMoveTo(this.getAttackTarget().posX, this.getAttackTarget().posY, this.getAttackTarget().posZ, 1.0);
        }
        if (this.isCollidedHorizontally && this.master != null) {
            this.motionY = 0.2;
        }
        if (this.motionY < -0.95) {
            double df = 1.0;
            if (this.motionY < -1.5) {
                df = 1.5;
            }
            this.doJumpDamage(this.posX, this.posY, this.posZ, 2.0, 4000.0 * df, 3);
            this.doJumpDamage(this.posX, this.posY, this.posZ, 4.0, 2000.0 * df, 2);
            this.doJumpDamage(this.posX, this.posY, this.posZ, 6.0, 1000.0 * df, 1);
            this.doJumpDamage(this.posX, this.posY, this.posZ, 8.0, 500.0 * df, 0);
        }
        if (!this.worldObj.isRemote && this.getAttackTarget() != null && this.ticksExisted % 30 == 0 && this.worldObj.rand.nextInt(3) == 0) {
            final float rotationYawHead = this.rotationYawHead;
            this.rotationYaw = rotationYawHead;
            this.renderYawOffset = rotationYawHead;
            this.motionY += 1.75;
            this.posY += 1.5499999523162842;
            double d1 = this.getAttackTarget().posX - this.posX;
            final double d2 = this.getAttackTarget().posZ - this.posZ;
            final float d3 = (float)Math.atan2(d2, d1);
            this.faceEntity(this.getAttackTarget(), 10.0f, (float)this.getVerticalFaceSpeed());
            d1 = Math.sqrt(d1 * d1 + d2 * d2);
            if (this.getDistanceSqToEntity(this.getAttackTarget()) > (10.0f + this.getAttackTarget().width / 2.0f) * (10.0f + this.getAttackTarget().width / 2.0f) + 45.0) {
                this.motionX += d1 * 0.05 * Math.cos(d3);
                this.motionZ += d1 * 0.05 * Math.sin(d3);
            }
        }
        if (this.getAttackTarget() != null) {
            this.getLookHelper().setLookPositionWithEntity(this.getAttackTarget(), 10.0f, 40.0f);
        }
        if (this.getAttackTarget() != null && this.ticksExisted % 20 == 0 && this.getDistanceSqToEntity(this.getAttackTarget()) <= (14.0f + this.getAttackTarget().width / 2.0f) * (14.0f + this.getAttackTarget().width / 2.0f)) {
            this.attackEntityAsMob(this.getAttackTarget());
        }
        if (this.master != null) {
            if (this.master.getAttackTarget() != null) {
                this.setAttackTarget(this.master.getAttackTarget());
            }
            else if (this.getDistanceSqToEntity(this.master) > 5000.0) {
                this.getMoveHelper().setMoveTo(this.master.posX, this.master.posY, this.master.posZ, 2.0);
            }
        }
        else {
            final List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(100.0, 100.0, 100.0));
            if (list != null && !list.isEmpty()) {
                for (Object o : list) {
                    final Entity entity = (Entity) o;
                    if (entity != null && entity instanceof EntityZombieTitan) {
                        this.master = (EntityLiving) entity;
                    }
                }
            }
        }
        super.updateAITasks();
    }
    
    protected void fall(final float par1) {
        this.doJumpDamage(this.posX, this.posY, this.posZ, 4.0, 10000.0f * par1, 4);
        this.doJumpDamage(this.posX, this.posY, this.posZ, 6.0, 5000.0f * par1, 3);
        this.doJumpDamage(this.posX, this.posY, this.posZ, 8.0, 2500.0f * par1, 2);
        this.doJumpDamage(this.posX, this.posY, this.posZ, 12.0, 1000.0f * par1, 1);
        this.doJumpDamage(this.posX, this.posY, this.posZ, 16.0, 500.0f * par1, 0);
    }
    
    protected void updateFallState(final double par1, final boolean par3) {
    }
    
    public boolean attackEntityFrom(final DamageSource source, final float amount) {
        if (this.isEntityInvulnerable()) {
            return false;
        }
        if (source.getEntity() instanceof EntityZombieMinion || source.getEntity() instanceof EntityZombieTitan || source.getEntity() instanceof EntityGiantZombieBetter) {
            return false;
        }
        final Entity entity = source.getEntity();
        if (entity instanceof EntityLivingBase) {
            final List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(128.0, 64.0, 128.0));
            for (Object o : list) {
                final Entity entity2 = (Entity) o;
                if (entity2 instanceof EntityGiantZombieBetter) {
                    final EntityGiantZombieBetter entitypigzombie = (EntityGiantZombieBetter) entity2;
                    if (entitypigzombie.getAttackTarget() == null) {
                        entitypigzombie.setAttackTarget((EntityLivingBase) entity);
                    }
                    entitypigzombie.setRevengeTarget((EntityLivingBase) entity);
                }
                this.setAttackTarget((EntityLivingBase) entity);
                this.setRevengeTarget((EntityLivingBase) entity);
            }
        }
        return super.attackEntityFrom(source, amount);
    }
    
    public EntityLiving getMaster() {
        return this.master;
    }
    
    public void setMaster(final EntityLiving entity) {
        this.master = entity;
    }
    
    public float getSummonVolume() {
        return 10.0f;
    }
    
    public float getSummonPitch() {
        return 0.5f;
    }
    
    public void setMinionType(final int type) {
    }
    
    public int getMinionTypeInt() {
        return 0;
    }
}
