// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan;

import net.minecraft.world.WorldProviderEnd;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.util.DamageSource;
import net.minecraft.theTitans.init.TitansAchievments;
import net.minecraft.stats.StatBase;
import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.theTitans.init.TitanBlocks;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.misc.EntityItemBomb;
import net.minecraft.entity.misc.EntityXPBomb;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.Vec3;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.Potion;
import net.minecraft.theTitans.common.api.DamageSourceExtra;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.material.Material;
import net.minecraft.util.StatCollector;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.util.MathHelper;
import net.minecraft.block.Block;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.entity.projectile.EntityTitanFireball;
import net.minecraft.entity.titan.minion.EntityGhastMinion;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.deity.IDeity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.titan.ai.EntityAITitanLookIdle;
import net.minecraft.entity.titan.ai.EntityAINearestTargetTitan;
import net.minecraft.world.World;

public class EntityGhastTitan extends EntityTitan
{
    public int courseChangeCooldown;
    public double waypointX;
    public double waypointY;
    public double waypointZ;
    public int prevAttackCounter;
    public int attackCounter;
    
    public EntityGhastTitan(final World worldIn) {
        super(worldIn);
        this.shouldParticlesBeUpward = true;
        this.noClip = true;
        this.setSize(110.0f, 110.0f);
        this.experienceValue = 750000;
        this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityIronGolemTitan.class, 0, false));
        this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntitySnowGolemTitan.class, 0, false));
        this.tasks.removeTask(new EntityAITitanLookIdle(this));
    }
    
    @Override
    protected void applyEntityAI() {
        this.targetTasks.addTask(1, new EntityAIHurtByTarget(this, true));
        if (TheTitans.TitansFFAMode) {
            this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IDeity.GhastTitanSorter));
        }
        else {
            this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IDeity.SearchForAThingToKill));
        }
    }
    
    @Override
    protected void onHitboxUpdate() {
        if (this.ticksExisted % 5 == 0) {
            this.setSize(4.5f * this.getTitanSizeMultiplier(), 4.5f * this.getTitanSizeMultiplier());
        }
        super.onHitboxUpdate();
    }
    
    @Override
    public double getHealthValue() {
        return super.getHealthValue() * 10.0;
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
            default: {
                return super.getAttackValue(baseDamage);
            }
        }
    }
    
    @Override
    public int getNameColor() {
        return 12632256;
    }
    
    public float getEyeHeight() {
        return this.height * 0.54545456f;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_110182_bF() {
        return this.dataWatcher.getWatchableObjectByte(16) != 0;
    }
    
    public boolean canAttackClass(final Class p_70686_1_) {
        return p_70686_1_ != EntityGhastMinion.class && p_70686_1_ != EntityGhastTitan.class && p_70686_1_ != EntityTitanFireball.class;
    }
    
    @Override
    public boolean getCanSpawnHere() {
        return this.rand.nextInt(250) == 0 && this.worldObj.difficultySetting != EnumDifficulty.PEACEFUL && super.getCanSpawnHere();
    }
    
    @Override
    public int getMinionSpawnRate() {
        return TheTitans.GhastTitanMinionSpawnrate;
    }
    
    @Override
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(16, (byte) 0);
    }
    
    @Override
    public int getParticleCount() {
        return 100;
    }
    
    @Override
    public String getParticles() {
        return "largesmoke";
    }
    
    @Override
    public EnumTitanStatus getTitanStatus() {
        return EnumTitanStatus.GREATER;
    }
    
    protected String getLivingSound() {
        return "thetitans:titanGhastLiving";
    }
    
    @Override
    protected String getHurtSound() {
        return "thetitans:titanGhastGrunt";
    }
    
    @Override
    protected String getDeathSound() {
        return "thetitans:titanGhastDeath";
    }
    
    protected void func_145780_a(final int p_145780_1_, final int p_145780_2_, final int p_145780_3_, final Block p_145780_4_) {
    }
    
    @SideOnly(Side.CLIENT)
    public int getBrightnessForRender(final float p_70070_1_) {
        return 15728880;
    }
    
    public float getBrightness(final float p_70013_1_) {
        return 1.0f;
    }
    
    @Override
    public double getSpeed() {
        return 0.5 + this.getExtraPower() * 0.001;
    }
    
    @Override
    protected void fall(final float p_70069_1_) {
    }
    
    protected void updateFallState(final double p_70064_1_, final boolean p_70064_3_) {
    }
    
    public void moveEntityWithHeading(final float p_70612_1_, final float p_70612_2_) {
        this.moveEntity(this.motionX, this.motionY, this.motionZ);
        this.motionX *= 0.9100000262260437;
        this.motionY *= 0.9100000262260437;
        this.motionZ *= 0.9100000262260437;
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
    
    public String getCommandSenderName() {
        return StatCollector.translateToLocal("entity." + EntityList.getEntityString(this) + "." + this.getTitanVariant() + ".name");
    }
    
    @Override
    public void onLivingUpdate() {
        this.noClip = true;
        for (int i = 0; i < 90; ++i) {
            final double d0 = this.posX + (this.rand.nextFloat() * 90.0f - 45.0f);
            final double d2 = this.posY + this.rand.nextFloat() * 30.0f;
            final double d3 = this.posZ + (this.rand.nextFloat() * 90.0f - 45.0f);
            if (!this.worldObj.isRemote && this.worldObj.getBlock((int)d0, (int)d2 + (int)this.getEyeHeight(), (int)d3).getMaterial() != Material.air) {
                this.setPosition(this.posX, this.posY + 0.1, this.posZ);
            }
        }
        final EntityPlayer entity = this.worldObj.getClosestPlayerToEntity(this, -1.0);
        if (entity != null && entity == this.getAttackTarget() && this.getAttackTarget() != null) {
            entity.setFire(50);
            if (this.rand.nextInt(200) == 0 && this.getAttackTarget() != null && this.getHealth() <= this.getMaxHealth() / 100.0f) {
                entity.attackEntityFrom(DamageSourceExtra.onFire.setDamageIsAbsolute().setDamageAllowedInCreativeMode(), Float.MAX_VALUE);
            }
            if (entity.getAbsorptionAmount() <= 0.0f && this.ticksExisted % 10 == 0) {
                entity.attackEntityFrom(DamageSourceExtra.onFire.setDamageIsAbsolute().setDamageAllowedInCreativeMode(), 12.0f);
                entity.addPotionEffect(new PotionEffect(Potion.moveSlowdown.id, 400, 9));
                if (entity.getHealth() <= 5.0f) {
                    entity.addPotionEffect(new PotionEffect(Potion.blindness.id, 400, 1));
                }
            }
            else if (entity.getAbsorptionAmount() >= 0.0f && this.ticksExisted % 20 == 0) {
                entity.attackEntityFrom(DamageSourceExtra.onFire.setDamageIsAbsolute().setDamageAllowedInCreativeMode(), 12.0f);
            }
        }
        if (this.worldObj.isRemote) {
            for (int i2 = 0; i2 < this.getParticleCount(); ++i2) {
                this.worldObj.spawnParticle(this.getParticles(), this.posX + (this.rand.nextDouble() - 0.5) * 96.0, this.posY + this.rand.nextDouble() * 96.0, this.posZ + (this.rand.nextDouble() - 0.5) * 96.0, 0.0, 0.5, 0.0);
            }
        }
        super.onLivingUpdate();
    }
    
    @Override
    protected void updateAITasks() {
        this.prevAttackCounter = this.attackCounter;
        final double d0 = this.waypointX - this.posX;
        final double d2 = this.waypointY - this.posY;
        final double d3 = this.waypointZ - this.posZ;
        double d4 = d0 * d0 + d2 * d2 + d3 * d3;
        if (d4 < 400.0 || d4 > 40000.0) {
            if (this.getAttackTarget() != null) {
                this.waypointX = this.getAttackTarget().posX + (this.rand.nextDouble() * 2.0 - 1.0) * 128.0;
                this.waypointY = 150.0 + (this.rand.nextDouble() * 2.0 - 1.0) * 32.0;
                this.waypointZ = this.getAttackTarget().posZ + (this.rand.nextDouble() * 2.0 - 1.0) * 128.0;
            }
            else {
                this.waypointX = this.posX + (this.rand.nextDouble() * 2.0 - 1.0) * 128.0;
                this.waypointY = 200.0 + (this.rand.nextDouble() * 2.0 - 1.0) * 32.0;
                this.waypointZ = this.posZ + (this.rand.nextDouble() * 2.0 - 1.0) * 128.0;
            }
        }
        if (this.courseChangeCooldown-- <= 0) {
            this.courseChangeCooldown += this.rand.nextInt(5) + 2;
            d4 = MathHelper.sqrt_double(d4);
            final double d5 = (this.getAttackTarget() != null) ? 0.3 : 0.1;
            this.motionX += d0 / d4 * d5;
            this.motionY += d2 / d4 * d5;
            this.motionZ += d3 / d4 * d5;
        }
        final float rotationYawHead = this.rotationYawHead;
        this.rotationYaw = rotationYawHead;
        this.renderYawOffset = rotationYawHead;
        if (this.getAttackTarget() != null && this.getAttackTarget().getDistanceToEntity(this) < 1024.0) {
            this.getLookHelper().setLookPositionWithEntity(this.getAttackTarget(), 180.0f, 180.0f);
            final double d6 = this.width * 0.5;
            final Vec3 vec3 = this.getLook(1.0f);
            final double px = this.posX + vec3.xCoord * d6;
            final double py = this.posY + vec3.yCoord * d6 + 10.0;
            final double pz = this.posZ + vec3.zCoord * d6;
            final double d7 = this.getAttackTarget().posX - px;
            final double d8 = this.getAttackTarget().posY - py;
            final double d9 = this.getAttackTarget().posZ - pz;
            if (this.canEntityBeSeen(this.getAttackTarget())) {
                if (this.attackCounter == 10) {
                    this.playSound("thetitans:titanGhastCharge", Float.MAX_VALUE, this.getSoundPitch());
                }
                ++this.attackCounter;
                if (this.attackCounter >= 50) {
                    this.faceEntity(this.getAttackTarget(), 180.0f, 180.0f);
                    if (this.getDistanceToEntity(this.getAttackTarget()) <= this.getMeleeRange() && this.ticksExisted % 10 == 0) {
                        this.attackChoosenEntity(this.getAttackTarget(), (float)this.getAttackValue(3.0), this.getKnockbackAmount());
                    }
                    this.playSound("thetitans:titanGhastFireball", Float.MAX_VALUE, 1.0f);
                    final EntityTitanFireball entitysmallfireball = new EntityTitanFireball(this.worldObj, this, d7 + this.getRNG().nextGaussian() * 16.0, d8, d9 + this.getRNG().nextGaussian() * 16.0);
                    entitysmallfireball.posX = px;
                    entitysmallfireball.posY = py;
                    entitysmallfireball.posZ = pz;
                    this.worldObj.spawnEntityInWorld(entitysmallfireball);
                    if (this.attackCounter == 100) {
                        this.attackCounter = -80;
                    }
                }
            }
            else if (this.attackCounter > 0) {
                --this.attackCounter;
            }
        }
        else {
            if (this.getAttackTarget() == null) {
                final float renderYawOffset = -(float)Math.atan2(this.motionX, this.motionZ) * 180.0f / 3.1415927f;
                this.rotationYawHead = renderYawOffset;
                this.rotationYaw = renderYawOffset;
                this.renderYawOffset = renderYawOffset;
            }
            if (this.attackCounter > 0) {
                --this.attackCounter;
            }
        }
        if (!this.worldObj.isRemote) {
            final byte b1 = this.dataWatcher.getWatchableObjectByte(16);
            final byte b2 = (byte)((this.attackCounter > 20) ? 1 : 0);
            if (b1 != b2) {
                this.dataWatcher.updateObject(16, b2);
            }
        }
        super.updateAITasks();
    }
    
    public int getVerticalFaceSpeed() {
        return 180;
    }
    
    protected Item getDropItem() {
        return Items.blaze_rod;
    }
    
    protected void dropFewItems(final boolean p_70628_1_, final int p_70628_2_) {
        if (this.deathTicks > 0) {
            for (int x = 0; x < 80; ++x) {
                final EntityXPBomb entitylargefireball = new EntityXPBomb(this.worldObj, this.posX, this.posY + 4.0, this.posZ);
                entitylargefireball.setPosition(this.posX, this.posY + 4.0, this.posZ);
                ++entitylargefireball.motionY;
                entitylargefireball.setXPCount(26000);
                this.worldObj.spawnEntityInWorld(entitylargefireball);
            }
            for (int x = 0; x < 16; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Items.gunpowder));
                itembomb.setItemCount(64 + this.rand.nextInt(64 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 16; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Items.ghast_tear));
                itembomb.setItemCount(64 + this.rand.nextInt(64 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 12; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Blocks.end_stone));
                itembomb.setItemCount(64 + this.rand.nextInt(64 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 12; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Blocks.obsidian));
                itembomb.setItemCount(64 + this.rand.nextInt(64 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 8; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Blocks.coal_block));
                itembomb.setItemCount(64 + this.rand.nextInt(64 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 6; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Blocks.iron_block));
                itembomb.setItemCount(64 + this.rand.nextInt(64 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 4; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Blocks.gold_block));
                itembomb.setItemCount(64 + this.rand.nextInt(64 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 2; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Blocks.emerald_block));
                itembomb.setItemCount(64 + this.rand.nextInt(64 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 2; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Blocks.diamond_block));
                itembomb.setItemCount(64 + this.rand.nextInt(64 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
            for (int x = 0; x < 1; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(TitanBlocks.harcadium_block));
                itembomb.setItemCount(64 + this.rand.nextInt(64 + p_70628_2_) + p_70628_2_);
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
            for (int x = 0; x < 1; ++x) {
                final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                itembomb.setEntityItemStack(new ItemStack(Items.golden_apple, 1, 1));
                itembomb.setItemCount(64 + this.rand.nextInt(64 + p_70628_2_) + p_70628_2_);
                this.worldObj.spawnEntityInWorld(itembomb);
            }
        }
    }
    
    protected void addRandomArmor() {
        this.dropItem(Items.brewing_stand, 64);
    }
    
    public boolean func_70845_n() {
        return (this.dataWatcher.getWatchableObjectByte(16) & 0x1) != 0x0;
    }
    
    public void func_70844_e(final boolean p_70844_1_) {
        byte b0 = this.dataWatcher.getWatchableObjectByte(16);
        if (p_70844_1_) {
            b0 |= 0x1;
        }
        else {
            b0 &= 0xFFFFFFFE;
        }
        this.dataWatcher.updateObject(16, b0);
    }
    
    @Override
    protected boolean isValidLightLevel() {
        return true;
    }
    
    protected void collideWithEntity(final Entity p_82167_1_) {
        p_82167_1_.applyEntityCollision((Entity) this);
    }
    
    @Override
    public StatBase getAchievement() {
        return TitansAchievments.ghasttitan;
    }
    
    public boolean canBeCollidedWith() {
        return true;
    }
    
    @Override
    public boolean attackEntityFrom(final DamageSource source, final float amount) {
        if (this.isEntityInvulnerable()) {
            return false;
        }
        if (source.getEntity() instanceof EntityGhastMinion || source.getEntity() instanceof EntityGhastTitan) {
            return false;
        }
        if (source.isFireDamage()) {
            this.heal(amount);
            return false;
        }
        return super.attackEntityFrom(source, amount);
    }
    
    @Override
    protected void inactDeathAction() {
        if (!this.worldObj.isRemote) {
            this.playSound("mob.ghast.death", this.getSoundVolume(), this.getSoundPitch());
            if (this.worldObj.getGameRules().getGameRuleBooleanValue("doMobLoot")) {
                this.dropFewItems(true, 0);
                this.dropEquipment(true, 0);
                this.dropRareDrop(1);
            }
            final EntityTitanSpirit entitytitan = new EntityTitanSpirit(this.worldObj);
            entitytitan.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, 0.0f);
            this.worldObj.spawnEntityInWorld(entitytitan);
            entitytitan.setVesselHunting(false);
            entitytitan.setSpiritType(11);
            entitytitan.setSubType(this.getTitanVariant());
        }
    }
    
    @Override
    protected String getMinion() {
        return "thetitans.GhastMinion";
    }
    
    @Override
    public IEntityLivingData onSpawnWithEgg(final IEntityLivingData p_180482_2_) {
        final IEntityLivingData p_180482_2_2 = super.onSpawnWithEgg(p_180482_2_);
        if (this.worldObj.provider instanceof WorldProviderEnd) {
            this.setTitanVariant(2);
        }
        return p_180482_2_2;
    }
}
