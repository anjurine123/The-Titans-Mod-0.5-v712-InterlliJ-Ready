// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.misc;

import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.init.Items;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.Potion;
import java.util.List;
import net.minecraft.util.EntityDamageSourceIndirect;
import net.minecraft.theTitans.init.TitansAchievments;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.theTitans.common.events.EventData;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.WorldProviderHell;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.passive.EntityTameable;
import net.minecraft.entity.monster.EntityGolem;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.world.World;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.monster.EntityMob;

public class EntityWraith extends EntityMob implements IEntityLivingData
{
    public int courseChangeCooldown;
    public double waypointX;
    public double waypointY;
    public double waypointZ;
    
    public EntityWraith(final World p_i1745_1_) {
        super(p_i1745_1_);
        this.isImmuneToFire = true;
        this.noClip = true;
        this.targetTasks.addTask(1, new EntityAIHurtByTarget(this, true));
        this.targetTasks.addTask(2, new EntityAINearestAttackableTarget(this, EntityPlayer.class, 0, false));
        this.targetTasks.addTask(3, new EntityAINearestAttackableTarget(this, EntityVillager.class, 0, false));
        this.targetTasks.addTask(3, new EntityAINearestAttackableTarget(this, EntityGolem.class, 0, false));
        this.targetTasks.addTask(3, new EntityAINearestAttackableTarget(this, EntityTameable.class, 0, false));
        this.experienceValue = 20;
    }
    
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(24.0);
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(TheTitans.adjustValueToProgressionSystem(this.worldObj, 120.0));
        this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(TheTitans.adjustValueToProgressionSystem(this.worldObj, 6.0));
    }
    
    protected boolean canTriggerWalking() {
        return false;
    }
    
    public boolean getCanSpawnHere() {
        if (this.worldObj.provider instanceof WorldProviderHell) {
            return this.worldObj.difficultySetting != EnumDifficulty.PEACEFUL;
        }
        return this.rand.nextInt(2) == 0 && EventData.getBool(this.worldObj, "PostWither") && this.worldObj.difficultySetting != EnumDifficulty.PEACEFUL && this.isValidLightLevel();
    }
    
    public int getTotalArmorValue() {
        int i = super.getTotalArmorValue() + (int)TheTitans.adjustValueToProgressionSystem(this.worldObj, 2.0);
        if (i > 24) {
            i = 24;
        }
        return i;
    }
    
    protected boolean isAIEnabled() {
        return true;
    }
    
    protected void onDeathUpdate() {
        if (!this.worldObj.isRemote && this.recentlyHit > 0 && this.worldObj.getGameRules().getGameRuleBooleanValue("doMobLoot")) {
            int i = this.getExperiencePoints(this.attackingPlayer);
            while (i > 0) {
                final int j = EntityXPOrb.getXPSplit(i);
                i -= j;
                this.worldObj.spawnEntityInWorld(new EntityXPOrb(this.worldObj, this.posX, this.posY, this.posZ, j));
            }
        }
        this.setDead();
        for (int i2 = 0; i2 < 200; ++i2) {
            final double d2 = this.rand.nextGaussian() * 0.1;
            final double d3 = 0.1 + this.rand.nextGaussian() * 0.01;
            final double d4 = this.rand.nextGaussian() * 0.1;
            this.worldObj.spawnParticle("largesmoke", this.posX + this.rand.nextFloat() * this.width * 2.0f - this.width, this.posY + this.rand.nextFloat() * this.height, this.posZ + this.rand.nextFloat() * this.width * 2.0f - this.width, d2, d3, d4);
        }
    }
    
    public void onLivingUpdate() {
        this.experienceValue = (int)this.getEntityAttribute(SharedMonsterAttributes.attackDamage).getBaseValue() * 2;
        if (this.ticksExisted == 1) {
            this.waypointX = this.posX;
            this.waypointY = this.posY;
            this.waypointZ = this.posZ;
        }
        if (this.motionX > 0.75) {
            this.motionX = 0.75;
        }
        if (this.motionZ > 0.75) {
            this.motionZ = 0.75;
        }
        if (this.motionX < -0.75) {
            this.motionX = -0.75;
        }
        if (this.motionZ < -0.75) {
            this.motionZ = -0.75;
        }
        this.isImmuneToFire = !this.isEntityInsideOpaqueBlock();
        super.onLivingUpdate();
    }
    
    public boolean canBePushed() {
        return false;
    }
    
    protected void collideWithEntity(final Entity p_82167_1_) {
    }
    
    public boolean isEntityInsideOpaqueBlock() {
        return !this.isWet() && this.worldObj.isDaytime() && !this.worldObj.provider.hasNoSky && this.getBrightness(1.0f) > 0.5f && this.worldObj.canBlockSeeTheSky(MathHelper.floor_double(this.posX), MathHelper.floor_double(this.posY + 2.0), MathHelper.floor_double(this.posZ));
    }
    
    protected void updateAITasks() {
        if (this.getAttackTarget() != null && this.getDistanceToEntity(this.getAttackTarget()) <= this.getAttackTarget().width + this.width + 1.0f) {
            this.attackEntityAsMob(this.getAttackTarget());
        }
        if (this.getAttackTarget() != null) {
            this.getLookHelper().setLookPositionWithEntity(this.getAttackTarget(), 180.0f, (float)this.getVerticalFaceSpeed());
        }
        else {
            final float n = -(float)Math.atan2(this.motionX, this.motionZ) * 180.0f / 3.1415927f;
            this.rotationYawHead = n;
            this.prevRotationYawHead = n;
            this.rotationYaw = n;
            this.prevRotationYaw = n;
            this.renderYawOffset = n;
            this.prevRenderYawOffset = n;
        }
        final float rotationYawHead = this.rotationYawHead;
        this.prevRotationYawHead = rotationYawHead;
        this.rotationYaw = rotationYawHead;
        this.prevRotationYaw = rotationYawHead;
        this.renderYawOffset = rotationYawHead;
        this.prevRenderYawOffset = rotationYawHead;
        final double d0 = this.waypointX - this.posX;
        final double d2 = this.waypointY - this.posY;
        final double d3 = this.waypointZ - this.posZ;
        double d4 = d0 * d0 + d2 * d2 + d3 * d3;
        final boolean flag = this.getAttackTarget() != null;
        if (d4 < 6.0 || d4 >= 40000.0 || (flag && this.getAttackTarget().getDistance(this.waypointX, this.waypointY, this.waypointZ) > 2.0)) {
            if (flag) {
                this.waypointX = this.getAttackTarget().posX + (this.rand.nextDouble() * 2.0 - 1.0);
                this.waypointY = this.getAttackTarget().posY + 0.5 + MathHelper.cos(this.ticksExisted * 0.1f) * 0.25;
                this.waypointZ = this.getAttackTarget().posZ + (this.rand.nextDouble() * 2.0 - 1.0);
            }
            else if (this.rand.nextInt(40) == 0 || this.isEntityInsideOpaqueBlock()) {
                this.waypointX = this.posX + (this.rand.nextDouble() * 2.0 - 1.0) * 32.0;
                this.waypointY = this.posY + (this.rand.nextDouble() * 2.0 - 1.0) * 8.0;
                this.waypointZ = this.posZ + (this.rand.nextDouble() * 2.0 - 1.0) * 32.0;
            }
        }
        else if (this.courseChangeCooldown-- <= 0) {
            this.courseChangeCooldown += this.rand.nextInt(5) + 5;
            d4 = MathHelper.sqrt_double(d4);
            this.motionX += d0 / d4 * (flag ? 0.1 : 0.05);
            this.motionY += d2 / d4 * (flag ? 0.1 : 0.05);
            this.motionZ += d3 / d4 * (flag ? 0.1 : 0.05);
        }
        if (this.worldObj.canBlockSeeTheSky((int)this.waypointX, (int)this.waypointY, (int)this.waypointZ) && this.worldObj.isDaytime()) {
            this.courseChangeCooldown = 0;
            this.waypointX = this.posX;
            this.waypointY = this.posY;
            this.waypointZ = this.posZ;
        }
        if (!flag && (this.worldObj.getTopSolidOrLiquidBlock((int)this.posX, (int)this.posZ) <= (int)this.posY - 12 || this.posY <= -20.0)) {
            this.courseChangeCooldown = 0;
            this.waypointX = this.posX;
            this.waypointZ = this.posZ;
            this.waypointY = ((this.posY <= -20.0) ? this.rand.nextInt(40) : ((double)(this.worldObj.getTopSolidOrLiquidBlock((int)this.posX, (int)this.posZ) - 2)));
        }
        if (this.isEntityInsideOpaqueBlock()) {
            this.courseChangeCooldown = 0;
            this.waypointY = this.posY - 3.0;
            this.motionY -= 0.25 + this.motionY;
            this.setAttackTarget(null);
            this.setRevengeTarget(null);
            this.setFire(5);
        }
        else if ((this.ticksExisted + this.getEntityId()) % (this.worldObj.isDaytime() ? 40 : 20) == 0) {
            this.heal(this.worldObj.isDaytime() ? 1.0f : 2.0f);
        }
        if (this.ticksExisted > 20) {
            super.updateAITasks();
        }
    }
    
    protected void fall(final float p_70069_1_) {
    }
    
    protected void updateFallState(final double p_70064_1_, final boolean p_70064_3_) {
    }
    
    public void moveEntityWithHeading(final float p_70612_1_, final float p_70612_2_) {
        this.onGround = false;
        this.isAirBorne = true;
        float f2 = 0.95f;
        final float f3 = 0.16277136f / (f2 * f2 * f2);
        this.moveFlying(p_70612_1_, p_70612_2_, 0.05f);
        f2 = 0.95f;
        this.moveEntity(this.motionX, this.motionY, this.motionZ);
        this.motionX *= f2;
        this.motionY *= f2;
        this.motionZ *= f2;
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
    
    public void onDeath(final DamageSource p_70645_1_) {
        super.onDeath(p_70645_1_);
        if (p_70645_1_.getEntity() instanceof EntityPlayer) {
            final EntityPlayer entityplayer = (EntityPlayer)p_70645_1_.getEntity();
            entityplayer.triggerAchievement(TitansAchievments.slaywraith);
        }
    }
    
    public void setInWeb() {
    }
    
    public boolean attackEntityFrom(final DamageSource p_70097_1_, final float p_70097_2_) {
        if (this.isEntityInvulnerable()) {
            return false;
        }
        if (p_70097_1_ instanceof EntityDamageSourceIndirect && !p_70097_1_.isMagicDamage()) {
            return false;
        }
        if (p_70097_1_.getEntity() != null && !this.worldObj.isRemote) {
            final Entity entity = p_70097_1_.getEntity();
            if (entity instanceof EntityLivingBase) {
                final List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(64.0, 64.0, 64.0));
                for (Object o : list) {
                    final Entity entity2 = (Entity) o;
                    if (entity2 instanceof EntityWraith) {
                        final EntityWraith entitypigzombie = (EntityWraith) entity2;
                        if (entitypigzombie.getAttackTarget() == null) {
                            entitypigzombie.setAttackTarget((EntityLivingBase) entity);
                        }
                    }
                    if (this.getAttackTarget() == null) {
                        this.setAttackTarget((EntityLivingBase) entity);
                    }
                }
            }
        }
        return super.attackEntityFrom(p_70097_1_, p_70097_2_);
    }
    
    public boolean attackEntityAsMob(final Entity p_70652_1_) {
        final boolean flag = super.attackEntityAsMob(p_70652_1_);
        if (flag) {
            if (p_70652_1_ instanceof EntityLivingBase) {
                final int b0 = this.worldObj.difficultySetting.getDifficultyId() * 10;
                if (b0 > 0) {
                    ((EntityLivingBase)p_70652_1_).addPotionEffect(new PotionEffect(Potion.hunger.id, b0 * 15, 0));
                    ((EntityLivingBase)p_70652_1_).addPotionEffect(new PotionEffect(Potion.blindness.id, b0 * 10, 0));
                    ((EntityLivingBase)p_70652_1_).addPotionEffect(new PotionEffect(Potion.digSlowdown.id, b0 * 5, 0));
                }
            }
            return true;
        }
        return false;
    }
    
    protected String getLivingSound() {
        return "mob.wither.idle";
    }
    
    protected String getHurtSound() {
        return "thetitans:wraithHurt";
    }
    
    protected String getDeathSound() {
        return "thetitans:wraithDeath";
    }
    
    protected float getSoundVolume() {
        return 1.5f;
    }
    
    public EnumCreatureAttribute getCreatureAttribute() {
        return EnumCreatureAttribute.UNDEAD;
    }
    
    protected void dropFewItems(final boolean p_70628_1_, final int p_70628_2_) {
        int j = 1 + this.rand.nextInt(3);
        if (p_70628_2_ > 0) {
            j += this.rand.nextInt(p_70628_2_ + 1);
        }
        for (int k = 0; k < j + 1; ++k) {
            this.dropItem(Items.rotten_flesh, 1);
        }
        for (int k = 0; k < j; ++k) {
            this.dropItem(Items.gold_nugget, 1);
        }
        j = this.rand.nextInt(3);
        if (p_70628_2_ > 0) {
            j += this.rand.nextInt(p_70628_2_ + 1);
        }
        for (int k = 0; k < j; ++k) {
            this.dropItem(Items.blaze_powder, 1);
        }
        if (p_70628_1_ && (this.rand.nextInt(3) == 0 || this.rand.nextInt(1 + p_70628_2_) > 0)) {
            this.dropItem(Items.gold_ingot, 1);
        }
    }
    
    protected void dropRareDrop(final int p_70600_1_) {
        switch (this.rand.nextInt(4)) {
            case 0: {
                this.dropItem(TitanItems.sapphire, 1);
                break;
            }
            case 1: {
                this.dropItem(TitanItems.ruby, 1);
                break;
            }
            case 2: {
                this.dropItem(Items.emerald, 1);
                break;
            }
            default: {
                this.dropItem(Items.diamond, 1);
                break;
            }
        }
    }
}
