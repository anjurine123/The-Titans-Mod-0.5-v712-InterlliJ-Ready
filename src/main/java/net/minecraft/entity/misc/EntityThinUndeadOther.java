// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.misc;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.StatCollector;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.util.MathHelper;
import net.minecraft.world.WorldProviderHell;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.monster.EntityGolem;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import java.util.UUID;
import net.minecraft.entity.monster.EntitySkeleton;

public class EntityThinUndeadOther extends EntitySkeleton implements IVariedMob
{
    private static final UUID field_110189_bq;
    private static final AttributeModifier field_110190_br;
    private Entity field_110191_bu;
    
    public EntityThinUndeadOther(final World p_i1745_1_) {
        super(p_i1745_1_);
        this.targetTasks.addTask(2, new EntityAINearestAttackableTarget(this, EntityGolem.class, 0, false));
    }
    
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(31, 0);
    }
    
    public boolean isAIEnabled() {
        return this.getMobType() != 1;
    }
    
    public int getMobType() {
        return this.dataWatcher.getWatchableObjectInt(31);
    }
    
    public int getSkeletonType() {
        return (this.getMobType() == 1) ? 1 : 0;
    }
    
    public void setSkeletonType(final int p_82201_1_) {
        if (p_82201_1_ == 1) {
            this.setMobType(1);
        }
        this.setSize(0.6f, 1.8f);
    }
    
    public void setMobType(final int miniontype) {
        this.dataWatcher.updateObject(31, miniontype);
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(this.getMobHealth());
        this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(this.getMobAttack());
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(this.getMobSpeed());
        this.setHealth(this.getMaxHealth());
        this.isImmuneToFire = (miniontype == 1);
        final ItemStack itemstack = this.getHeldItem();
        if (miniontype == 1) {
            if (itemstack == null || itemstack.getItem() == Items.bow) {
                this.setCurrentItemOrArmor(0, new ItemStack(Items.stone_sword));
            }
        }
        else if (itemstack == null || itemstack.getItem() == Items.stone_sword) {
            this.addRandomArmor();
        }
        this.enchantEquipment();
        this.setCombatTask();
    }
    
    public IEntityLivingData onSpawnWithEgg(final IEntityLivingData p_110161_1_) {
        this.setMobType(5 + this.rand.nextInt(10));
        if (this.worldObj.provider instanceof WorldProviderHell) {
            this.setMobType(2);
        }
        final BiomeGenBase biomegenbase = this.worldObj.getBiomeGenForCoords(MathHelper.floor_double(this.posX), MathHelper.floor_double(this.posZ));
        if (biomegenbase.getFloatTemperature((int)this.posX, (int)this.posY, (int)this.posX) < 0.15f) {
            this.setMobType(3 + this.rand.nextInt(2));
        }
        return super.onSpawnWithEgg(p_110161_1_);
    }
    
    public int getTotalArmorValue() {
        switch (this.getMobType()) {
            case 5: {
                return super.getTotalArmorValue() + 12;
            }
            default: {
                return super.getTotalArmorValue();
            }
        }
    }
    
    public String getCommandSenderName() {
        return StatCollector.translateToLocal("entity." + this.getVarientNames() + ".name");
    }
    
    public void attackEntityWithRangedAttack(final EntityLivingBase p_82196_1_, final float p_82196_2_) {
        final EntityArrow entityarrow = new EntityArrow(this.worldObj, this, p_82196_1_, 1.6f, (float)(14 - this.worldObj.difficultySetting.getDifficultyId() * 4));
        final int i = EnchantmentHelper.getEnchantmentLevel(Enchantment.power.effectId, this.getHeldItem());
        final int j = EnchantmentHelper.getEnchantmentLevel(Enchantment.punch.effectId, this.getHeldItem());
        entityarrow.setDamage(p_82196_2_ * this.getMobAttack() + this.rand.nextGaussian() * 0.25 + this.worldObj.difficultySetting.getDifficultyId() * 0.11f);
        if (i > 0) {
            entityarrow.setDamage(entityarrow.getDamage() + i * 0.5 + 0.5);
        }
        if (j > 0) {
            entityarrow.setKnockbackStrength(j);
        }
        if (EnchantmentHelper.getEnchantmentLevel(Enchantment.flame.effectId, this.getHeldItem()) > 0 || this.getSkeletonType() == 1) {
            entityarrow.setFire(100);
        }
        this.playSound("random.bow", 1.0f, 1.0f / (this.getRNG().nextFloat() * 0.4f + 0.8f));
        this.worldObj.spawnEntityInWorld(entityarrow);
    }
    
    public String getVarientNames() {
        switch (this.getMobType()) {
            case 1: {
                return "SkeletonWitherSmall";
            }
            case 2: {
                return "SkeletonAsh";
            }
            case 3: {
                return "SkeletonFrail";
            }
            case 4: {
                return "SkeletonFrozen";
            }
            case 5: {
                return "SkeletonMail";
            }
            case 6: {
                return "SkeletonBrokenHead";
            }
            case 7: {
                return "SkeletonOvergrown";
            }
            case 8: {
                return "Skeleton4Face";
            }
            case 9: {
                return "SkeletonFang";
            }
            case 10: {
                return "SkeletonHoly";
            }
            case 11: {
                return "SkeletonDoctor";
            }
            case 12: {
                return "SkeletonSad";
            }
            case 13: {
                return "SkeletonMud";
            }
            case 14: {
                return "SkeletonCreepster";
            }
            case 15: {
                return "SkeletonWerid";
            }
            default: {
                return "Skeleton";
            }
        }
    }
    
    public double getMobHealth() {
        switch (this.getMobType()) {
            case 1: {
                return 20.0;
            }
            case 2: {
                return 25.0;
            }
            case 3: {
                return 15.0;
            }
            case 4: {
                return 30.0;
            }
            case 5: {
                return 60.0;
            }
            case 6: {
                return 10.0;
            }
            case 7: {
                return 22.0;
            }
            case 8: {
                return 80.0;
            }
            case 9: {
                return 16.0;
            }
            case 10: {
                return 30.0;
            }
            case 11: {
                return 40.0;
            }
            case 12: {
                return 20.0;
            }
            case 13: {
                return 40.0;
            }
            case 14: {
                return 30.0;
            }
            case 15: {
                return 50.0;
            }
            default: {
                return 20.0;
            }
        }
    }
    
    public double getMobAttack() {
        switch (this.getMobType()) {
            case 1: {
                return 4.0;
            }
            case 2: {
                return 3.0;
            }
            case 3: {
                return 5.0;
            }
            case 4: {
                return 2.0;
            }
            case 5: {
                return 3.0;
            }
            case 6: {
                return 3.0;
            }
            case 7: {
                return 3.0;
            }
            case 8: {
                return 4.0;
            }
            case 9: {
                return 5.0;
            }
            case 10: {
                return 2.0;
            }
            case 11: {
                return 10.0;
            }
            case 12: {
                return 2.0;
            }
            case 13: {
                return 6.0;
            }
            case 14: {
                return 3.0;
            }
            case 15: {
                return 2.0;
            }
            default: {
                return 2.0;
            }
        }
    }
    
    public double getMobSpeed() {
        switch (this.getMobType()) {
            case 1: {
                return 0.5;
            }
            case 3: {
                return 0.3;
            }
            case 6: {
                return 0.275;
            }
            default: {
                return 0.25;
            }
        }
    }
    
    public void onUpdate() {
        if (!this.isAIEnabled()) {
            if (this.field_110191_bu != this.entityToAttack && !this.worldObj.isRemote) {
                final IAttributeInstance iattributeinstance = this.getEntityAttribute(SharedMonsterAttributes.movementSpeed);
                iattributeinstance.removeModifier(EntityThinUndeadOther.field_110190_br);
                if (this.entityToAttack != null) {
                    iattributeinstance.applyModifier(EntityThinUndeadOther.field_110190_br);
                }
            }
            this.field_110191_bu = this.entityToAttack;
        }
        super.onUpdate();
    }
    
    public void writeEntityToNBT(final NBTTagCompound tagCompound) {
        super.writeEntityToNBT(tagCompound);
        tagCompound.setInteger("Type", this.getMobType());
    }
    
    public void readEntityFromNBT(final NBTTagCompound tagCompund) {
        super.readEntityFromNBT(tagCompund);
        this.setMobType(tagCompund.getInteger("Type"));
    }
    
    static {
        field_110189_bq = UUID.fromString("49455A49-7EC5-45BA-B886-3B90B23A1718");
        field_110190_br = new AttributeModifier(EntityThinUndeadOther.field_110189_bq, "Attacking speed boost", 0.45, 0).setSaved(false);
    }
}
