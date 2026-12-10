// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan;

import net.minecraft.util.Vec3;
import net.minecraft.entity.projectile.EntityTitanFireball;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.misc.EntityItemBomb;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import java.util.List;
import net.minecraft.init.Blocks;
import net.minecraft.block.material.Material;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.monster.EntitySnowman;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.titan.ai.EntityAINearestTargetTitan;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.world.World;
import net.minecraft.entity.IRangedAttackMob;

public class EntitySnowGolemTitan extends EntityTitan implements IRangedAttackMob
{
    public EntitySnowGolemTitan(final World worldIn) {
        super(worldIn);
        this.setSize(10.0f, 30.0f);
        this.getNavigator().setAvoidsWater(true);
        this.targetTasks.addTask(2, new EntityAIHurtByTarget(this, true));
        this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IMob.mobSelector));
        EntityIronGolemTitan.addTitanTargetingTaskToEntity(this);
    }
    
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.25);
    }
    
    @Override
    protected void onHitboxUpdate() {
        super.onHitboxUpdate();
    }
    
    @Override
    public double getHealthValue() {
        return super.getHealthValue() * 4.0;
    }
    
    @Override
    public int getNameColor() {
        return 12632256;
    }
    
    @Override
    public void onKillCommand() {
        this.playSound(this.getDeathSound(), this.getSoundVolume(), this.getSoundPitch());
        this.setDead();
    }
    
    @Override
    public boolean attackEntityAsMob(final Entity p_70652_1_) {
        return super.attackEntityAsMob(p_70652_1_);
    }
    
    @Override
    public EnumTitanStatus getTitanStatus() {
        return EnumTitanStatus.UTILITY;
    }
    
    @Override
    public int getMinionSpawnRate() {
        return TheTitans.SnowGolemMinionSpawnrate;
    }
    
    public boolean canAttackClass(final Class p_70686_1_) {
        return p_70686_1_ != EntityPlayer.class && p_70686_1_ != EntitySnowman.class && p_70686_1_ != EntitySnowGolemTitan.class;
    }
    
    @Override
    public boolean hasNoSoul() {
        return true;
    }
    
    public String getCommandSenderName() {
        return "\u00A7o" + super.getCommandSenderName();
    }
    
    @Override
    public void onLivingUpdate() {
        this.setSize(0.65f * this.getTitanSizeMultiplier(), 1.9f * this.getTitanSizeMultiplier());
        if (this.getAttackTarget() != null && this.ticksExisted % 40 == 0) {
            final double d0 = this.getDistanceToEntity(this.getAttackTarget());
            if (d0 <= this.getMeleeRange()) {
                this.swingItem();
                this.getLookHelper().setLookPositionWithEntity(this.getAttackTarget(), 180.0f, 30.0f);
                this.attackEntityAsMob(this.getAttackTarget());
            }
        }
        final List<?> list1 = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(128.0, 128.0, 128.0));
        if (list1 != null && !list1.isEmpty() && !this.worldObj.isRemote) {
            for (Object o : list1) {
                final Entity entity = (Entity) o;
                if (entity != null && entity instanceof EntitySnowman && this.getAttackTarget() != null) {
                    if (!this.getAttackTarget().canEntityBeSeen(entity)) {
                        ((EntitySnowman) entity).getMoveHelper().setMoveTo(this.getAttackTarget().posX, this.getAttackTarget().posY, this.getAttackTarget().posZ, 2.0);
                    }
                    ((EntitySnowman) entity).setAttackTarget(this.getAttackTarget());
                    ((EntitySnowman) entity).getLookHelper().setLookPositionWithEntity(this.getAttackTarget(), 40.0f, 40.0f);
                    if (entity.isCollidedHorizontally) {
                        entity.motionY = 0.25;
                    }
                    if ((entity.ticksExisted + entity.getEntityId()) % 20 == 0) {
                        ((EntitySnowman) entity).attackEntityWithRangedAttack(this.getAttackTarget(), 1.0f);
                    }
                }
            }
        }
        if (this.getAttackTarget() != null && (this.ticksExisted + this.getEntityId()) % 20 == 0 && !this.worldObj.isRemote) {
            this.attackEntityWithRangedAttack(this.getAttackTarget(), 0.0f);
        }
        if (!this.worldObj.isRemote) {
            int j = MathHelper.floor_double(this.posX);
            int k = MathHelper.floor_double(this.posY);
            int l = MathHelper.floor_double(this.posZ);
            if (this.isWet() && this.ticksExisted % 40 == 0) {
                this.attackEntityFrom(DamageSource.drown, 1.0f);
            }
            if (this.worldObj.getBiomeGenForCoords(j, l).getFloatTemperature(j, k, l) > 1.5f) {
                this.attackEntityFrom(DamageSource.onFire, 1.0f);
            }
            for (int m = 0; m < 1024; ++m) {
                j = MathHelper.floor_double(this.posX + (this.rand.nextFloat() - 0.5) * this.width);
                k = MathHelper.floor_double(this.posY);
                l = MathHelper.floor_double(this.posZ + (this.rand.nextFloat() - 0.5) * this.width);
                if (this.worldObj.getBlock(j, k, l).getMaterial() == Material.air && this.worldObj.getBiomeGenForCoords(j, l).getFloatTemperature(j, k, l) < 1.3f && Blocks.snow_layer.canPlaceBlockAt(this.worldObj, j, k, l)) {
                    this.worldObj.setBlock(j, k, l, Blocks.snow_layer);
                }
            }
        }
        super.onLivingUpdate();
    }
    
    protected Item getDropItem() {
        return Items.snowball;
    }
    
    protected void dropFewItems(final boolean p_70628_1_, final int p_70628_2_) {
        for (int x = 0; x < 1; ++x) {
            final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
            itembomb.setEntityItemStack(new ItemStack(Blocks.lit_pumpkin));
            itembomb.setItemCount(1);
            this.worldObj.spawnEntityInWorld(itembomb);
        }
        for (int x = 0; x < 4; ++x) {
            final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
            itembomb.setEntityItemStack(new ItemStack(Items.snowball));
            itembomb.setItemCount(64 + this.rand.nextInt(64 + p_70628_2_) + p_70628_2_);
            this.worldObj.spawnEntityInWorld(itembomb);
        }
        for (int x = 0; x < 2; ++x) {
            final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
            itembomb.setEntityItemStack(new ItemStack(Items.emerald));
            itembomb.setItemCount(2 + this.rand.nextInt(2 + p_70628_2_) + p_70628_2_);
            this.worldObj.spawnEntityInWorld(itembomb);
        }
        for (int x = 0; x < 2; ++x) {
            final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
            itembomb.setEntityItemStack(new ItemStack(Items.diamond));
            itembomb.setItemCount(2 + this.rand.nextInt(2 + p_70628_2_) + p_70628_2_);
            this.worldObj.spawnEntityInWorld(itembomb);
        }
    }
    
    @Override
    protected String getHurtSound() {
        return "step.snow";
    }
    
    @Override
    protected String getDeathSound() {
        return "dig.snow";
    }
    
    public void attackEntityWithRangedAttack(final EntityLivingBase p_82196_1_, final float p_82196_2_) {
        if (this.getHealth() > 0.0f && !this.worldObj.isRemote) {
            final EntitySnowman entitychicken = new EntitySnowman(this.worldObj);
            entitychicken.setLocationAndAngles(this.posX + (this.rand.nextFloat() - 0.5) * this.width, this.posY + this.getEyeHeight(), this.posZ + (this.rand.nextFloat() - 0.5) * this.width, this.rotationYaw, 0.0f);
            this.worldObj.spawnEntityInWorld(entitychicken);
            entitychicken.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(20.0);
            entitychicken.setHealth(20.0f);
            entitychicken.setCustomNameTag("Reinforced Snow Golem");
        }
        this.faceEntity(p_82196_1_, 180.0f, 30.0f);
        this.getDistanceToEntity(p_82196_1_);
        final double d8 = this.getAreaMP(0.375f);
        final Vec3 vec3 = this.getLook(1.0f);
        final double d9 = p_82196_1_.posX - (this.posX + vec3.xCoord * d8);
        final double d10 = p_82196_1_.posY + p_82196_1_.getEyeHeight() - (this.posY + this.getAreaMP(1.2f) + vec3.yCoord * d8);
        final double d11 = p_82196_1_.posZ - (this.posZ + vec3.zCoord * d8);
        final EntityTitanFireball entitylargefireball = new EntityTitanFireball(this.worldObj, this, d9, d10, d11, 6);
        entitylargefireball.posX = this.posX + vec3.xCoord * d8;
        entitylargefireball.posY = this.posY + this.getAreaMP(1.2f) + vec3.yCoord * d8;
        entitylargefireball.posZ = this.posZ + vec3.zCoord * d8;
        this.worldObj.spawnEntityInWorld(entitylargefireball);
        entitylargefireball.setFireballID(6);
        this.playSound("random.bow", 10.0f, 0.5f);
        this.playSound("random.bow", 10.0f, 0.5f);
    }
    
    @Override
    public int getTotalArmorValue() {
        return 15;
    }
    
    public float getEyeHeight() {
        return this.getAreaMP(0.85f);
    }
    
    @Override
    protected void updateAITasks() {
        super.updateAITasks();
    }
    
    @Override
    protected double cap() {
        return super.cap();
    }
    
    @Override
    protected double getRegen() {
        return 0.009999999776482582;
    }
    
    @Override
    public boolean shouldCrush() {
        return true;
    }
}
