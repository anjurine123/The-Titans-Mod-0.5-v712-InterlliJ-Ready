// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.og;

import java.util.Calendar;
import net.minecraft.init.Blocks;
import net.minecraftforge.common.ForgeModContainer;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import java.util.List;
import net.minecraft.potion.PotionEffect;
import net.minecraft.entity.titan.minion.EntityCreeperMinion;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EntityDamageSource;
import net.minecraft.potion.Potion;
import net.minecraftforge.common.ForgeHooks;
import net.minecraft.theTitans.common.events.EventData;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.Entity;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.deity.IDeity;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.ai.EntityAIAttackOnCollide;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.world.World;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import java.util.UUID;
import net.minecraft.entity.boss.IBossDisplayData;
import net.minecraft.entity.monster.EntityMob;

public class EntityOgZombieTitan extends EntityMob implements IBossDisplayData
{
    private static final UUID babySpeedBoostUUID;
    private static final AttributeModifier babySpeedBoostModifier;
    private float field_146074_bv;
    private float field_146073_bw;
    
    public EntityOgZombieTitan(final World p_i1745_1_) {
        super(p_i1745_1_);
        this.field_146074_bv = -1.0f;
        this.tasks.addTask(0, new EntityAISwimming(this));
        this.tasks.addTask(2, new EntityAIAttackOnCollide(this, EntityLivingBase.class, 1.0, false));
//        this.tasks.addTask(5, (EntityAIBase)new EntityAIWander((EntityCreature)this, 0.8));
        this.tasks.addTask(8, new EntityAIWatchClosest(this, EntityLivingBase.class, 64.0f));
        this.tasks.addTask(8, new EntityAILookIdle(this));
        this.targetTasks.addTask(1, new EntityAIHurtByTarget(this, true));
        this.targetTasks.addTask(1, new EntityAINearestAttackableTarget(this, EntityLivingBase.class, 0, true, false, IDeity.OGSearchForAThingToKill));
        this.setSize(8.0f, 32.0f);
        this.experienceValue = 50000;
        this.isImmuneToFire = true;
        this.func_110163_bv();
    }
    
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(48.0);
        this.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(1.0);
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.2);
        this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(234.0);
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(7000.0);
    }
    
    protected void entityInit() {
        super.entityInit();
        this.getDataWatcher().addObject(12, (byte)0);
        this.getDataWatcher().addObject(13, (byte)0);
    }
    
    public int getTotalArmorValue() {
        int i = super.getTotalArmorValue() + 15;
        if (i > 24) {
            i = 24;
        }
        return i;
    }
    
    protected boolean isAIEnabled() {
        return true;
    }
    
    public boolean isChild() {
        return this.getDataWatcher().getWatchableObjectByte(12) == 1;
    }
    
    public void setChild(final boolean p_82227_1_) {
        this.getDataWatcher().updateObject(12, (byte)(p_82227_1_ ? 1 : 0));
        if (this.worldObj != null && !this.worldObj.isRemote) {
            final IAttributeInstance iattributeinstance = this.getEntityAttribute(SharedMonsterAttributes.movementSpeed);
            iattributeinstance.removeModifier(EntityOgZombieTitan.babySpeedBoostModifier);
            if (p_82227_1_) {
                iattributeinstance.applyModifier(EntityOgZombieTitan.babySpeedBoostModifier);
            }
        }
        this.func_146071_k(p_82227_1_);
    }
    
    public boolean isVillager() {
        return this.getDataWatcher().getWatchableObjectByte(13) == 1;
    }
    
    public void setVillager(final boolean p_82229_1_) {
        this.getDataWatcher().updateObject(13, (byte)(p_82229_1_ ? 1 : 0));
    }
    
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (this.ticksExisted % 20 == 0) {
            if (this.worldObj.isDaytime()) {
                this.heal(2.0f);
            }
            else {
                this.heal(20.0f);
            }
        }
        if (this.getAttackTarget() != null && !this.getAttackTarget().onGround) {
            this.getNavigator().clearPathEntity();
        }
        if (this.motionX != 0.0 && this.motionZ != 0.0) {
            final int i = MathHelper.floor_double(this.posX);
            final int j = MathHelper.floor_double(this.posY - 0.20000000298023224 - this.yOffset);
            final int k = MathHelper.floor_double(this.posZ);
            final Block block = this.worldObj.getBlock(i, j, k);
            if (block.getMaterial() != Material.air) {
                this.worldObj.spawnParticle("blockcrack_" + Block.getIdFromBlock(block) + "_" + this.worldObj.getBlockMetadata(i, j, k), this.posX + (this.rand.nextFloat() - 0.5) * this.width, this.boundingBox.minY + 0.1, this.posZ + (this.rand.nextFloat() - 0.5) * this.width, 4.0 * (this.rand.nextFloat() - 0.5), 0.5, (this.rand.nextFloat() - 0.5) * 4.0);
            }
        }
        if (this.rand.nextInt(40) == 0 && !this.worldObj.isRemote && !(this instanceof EntityOgPigZombieTitan)) {
            final double d1 = this.posX + (this.rand.nextDouble() * 2.0 - 1.0) * 30.0;
            final double d2 = this.posZ + (this.rand.nextDouble() * 2.0 - 1.0) * 30.0;
            final double d3 = this.worldObj.getTopSolidOrLiquidBlock((int)d1, (int)d2) - 1.5;
            final EntityZombie summon = new EntityZombie(this.worldObj);
            summon.copyLocationAndAnglesFrom(this);
            summon.setPosition(d1, d3, d2);
            this.worldObj.spawnEntityInWorld(summon);
            summon.playSound("thetitans:titansummonminion", 2.0f, 1.0f);
            summon.addVelocity(0.0, 0.9, 0.0);
            summon.onSpawnWithEgg(null);
        }
    }
    
    public boolean getCanSpawnHere() {
        return (this.rand.nextInt(500) == 0 || (EventData.getBool(this.worldObj, "PostWither") && EventData.getBool(this.worldObj, "PostDragon"))) && super.getCanSpawnHere();
    }
    
    public float getEyeHeight() {
        return 0.8625f * this.height;
    }
    
    protected void fall(float p_70069_1_) {
        this.onGround = true;
        this.isAirBorne = false;
        p_70069_1_ = ForgeHooks.onLivingFall(this, p_70069_1_);
        if (p_70069_1_ <= 0.0f) {
            return;
        }
        final PotionEffect potioneffect = this.getActivePotionEffect(Potion.jump);
        final float f1 = (potioneffect != null) ? ((float)(potioneffect.getAmplifier() + 1)) : 0.0f;
        final int i = MathHelper.ceiling_float_int(p_70069_1_ - 12.0f - f1);
        if (i > 0) {
            this.playSound("thetitans:funnyExplosion", 20.0f, 1.0f);
            final List<?> list11 = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(48.0, 4.0, 48.0));
            if (!list11.isEmpty() && !this.worldObj.isRemote) {
                for (Object o : list11) {
                    final Entity entity = (Entity) o;
                    if (entity instanceof EntityLivingBase && !(entity instanceof IDeity)) {
                        float smash = 20000.0f - this.getDistanceToEntity(entity) * this.getDistanceToEntity(entity);
                        if (smash <= 1.0f) {
                            smash = 1.0f;
                        }
                        entity.attackEntityFrom(new EntityDamageSource("explosion.player", this).setDifficultyScaled().setExplosion(), smash);
                        entity.attackEntityFrom(DamageSource.setExplosionSource(null), smash);
                        final float f2 = (float) Math.atan2(entity.posZ - this.posZ, entity.posX - this.posX);
                        entity.addVelocity(Math.cos(f2) * 4.0, smash * 1.0E-4, Math.sin(f2) * 4.0);
                        if (entity instanceof EntityCreeperMinion && ((EntityCreeperMinion) entity).getHealth() <= 0.0f) {
                            ((EntityCreeperMinion) entity).explode();
                        }
                    }
                }
            }
            this.playSound(this.func_146067_o(i), 1.0f, 1.0f);
            final int j = MathHelper.floor_double(this.posX);
            final int k = MathHelper.floor_double(this.posY - 0.20000000298023224 - this.yOffset);
            final int l = MathHelper.floor_double(this.posZ);
            final Block block = this.worldObj.getBlock(j, k, l);
            if (block.getMaterial() != Material.air) {
                final Block.SoundType soundtype = block.stepSound;
                this.playSound(soundtype.getStepResourcePath(), soundtype.getVolume() * 0.5f, soundtype.getPitch() * 0.75f);
            }
        }
    }

    @Override
    public boolean attackEntityAsMob(Entity p_70652_1_) {
        this.swingItem();
        return super.attackEntityAsMob(p_70652_1_);
    }

    public boolean attackEntityFrom(final DamageSource p_70097_1_, final float p_70097_2_) {
        return !this.isEntityInvulnerable() && p_70097_1_.getEntity() != null && super.attackEntityFrom(p_70097_1_, p_70097_2_);
    }
    
    protected float getSoundVolume() {
        return 10.0f;
    }
    
    protected String getLivingSound() {
        return "thetitans:titanZombieLiving";
    }
    
    protected String getHurtSound() {
        return "thetitans:titanZombieGrunt";
    }
    
    protected String getDeathSound() {
        return "thetitans:titanZombieDeath";
    }
    
    protected void func_145780_a(final int p_145780_1_, final int p_145780_2_, final int p_145780_3_, final Block p_145780_4_) {
        this.playSound("thetitans:titanStep", 10.0f, 1.0f);
    }
    
    protected Item getDropItem() {
        return Items.rotten_flesh;
    }
    
    protected void dropFewItems(final boolean p_70628_1_, final int p_70628_2_) {
        final Item item = this.getDropItem();
        this.dropItem(item, 16);
        if (item != null) {
            for (int j = this.rand.nextInt(63), k = 0; k < j; ++k) {
                this.dropItem(item, 1 + p_70628_2_);
            }
            for (int j = this.rand.nextInt(63), k = 0; k < j; ++k) {
                this.dropItem(Items.feather, 1 + p_70628_2_);
            }
        }
        for (int j = 2 + this.rand.nextInt(8 + p_70628_2_), k = 0; k < j; ++k) {
            this.dropItem(Items.emerald, 1);
        }
        for (int j = 4 + this.rand.nextInt(16 + p_70628_2_), l = 0; l < j; ++l) {
            this.dropItem(Items.diamond, 1);
        }
        for (int j = 1 + this.rand.nextInt(6 + p_70628_2_), l = 0; l < j; ++l) {
            this.dropItem(TitanItems.ruby, 1);
        }
        for (int j = 2 + this.rand.nextInt(8 + p_70628_2_), l = 0; l < j; ++l) {
            this.dropItem(TitanItems.onyx, 1);
        }
    }
    
    public EnumCreatureAttribute getCreatureAttribute() {
        return EnumCreatureAttribute.UNDEAD;
    }
    
    protected void dropRareDrop(final int p_70600_1_) {
        switch (this.rand.nextInt(3)) {
            case 0: {
                this.dropItem(Items.iron_ingot, 1);
                break;
            }
            case 1: {
                this.dropItem(Items.carrot, 1);
                break;
            }
            case 2: {
                this.dropItem(Items.potato, 1);
                break;
            }
        }
    }
    
    protected void addRandomArmor() {
        super.addRandomArmor();
        if (this.rand.nextFloat() < ((this.worldObj.difficultySetting == EnumDifficulty.HARD) ? 0.05f : 0.01f)) {
            final int i = this.rand.nextInt(3);
            if (i == 0) {
                this.setCurrentItemOrArmor(0, new ItemStack(Items.iron_sword));
            }
            else {
                this.setCurrentItemOrArmor(0, new ItemStack(Items.iron_shovel));
            }
        }
    }
    
    public void writeEntityToNBT(final NBTTagCompound p_70014_1_) {
        super.writeEntityToNBT(p_70014_1_);
        p_70014_1_.setBoolean("IsVillager", this.isVillager());
        p_70014_1_.setBoolean("IsBaby", this.isChild());
    }
    
    public void readEntityFromNBT(final NBTTagCompound p_70037_1_) {
        super.readEntityFromNBT(p_70037_1_);
        this.setVillager(p_70037_1_.getBoolean("IsVillager"));
        this.setChild(p_70037_1_.getBoolean("IsBaby"));
    }
    
    public void onKillEntity(final EntityLivingBase p_70074_1_) {
        super.onKillEntity(p_70074_1_);
        if ((this.worldObj.difficultySetting == EnumDifficulty.NORMAL || this.worldObj.difficultySetting == EnumDifficulty.HARD) && p_70074_1_ instanceof EntityVillager) {
            if (this.worldObj.difficultySetting != EnumDifficulty.HARD && this.rand.nextBoolean()) {
                return;
            }
            final EntityZombie entityzombie = new EntityZombie(this.worldObj);
            entityzombie.copyLocationAndAnglesFrom(p_70074_1_);
            this.worldObj.removeEntity(p_70074_1_);
            entityzombie.onSpawnWithEgg(null);
            entityzombie.setVillager(true);
            if (p_70074_1_.isChild()) {
                entityzombie.setChild(true);
            }
            this.worldObj.spawnEntityInWorld(entityzombie);
            this.worldObj.playAuxSFXAtEntity(null, 1016, (int)this.posX, (int)this.posY, (int)this.posZ, 0);
        }
    }
    
    public IEntityLivingData onSpawnWithEgg(final IEntityLivingData p_110161_1_) {
        IEntityLivingData p_110161_1_2 = super.onSpawnWithEgg(p_110161_1_);
        final float f = this.worldObj.func_147462_b(this.posX, this.posY, this.posZ);
        this.setCanPickUpLoot(this.rand.nextFloat() < 0.55f * f);
        if (p_110161_1_2 == null) {
            p_110161_1_2 = new GroupData(this.worldObj.rand.nextFloat() < ForgeModContainer.zombieBabyChance, this.worldObj.rand.nextFloat() < 0.05f);
        }
        if (p_110161_1_2 instanceof GroupData) {
            final GroupData groupdata = (GroupData)p_110161_1_2;
            if (groupdata.field_142046_b) {
                this.setVillager(true);
            }
            if (groupdata.field_142048_a) {
                this.setChild(true);
            }
        }
        this.addRandomArmor();
        this.enchantEquipment();
        if (this.getEquipmentInSlot(4) == null) {
            final Calendar calendar = this.worldObj.getCurrentDate();
            if (calendar.get(Calendar.MONTH) + 1 == 10 && calendar.get(Calendar.DATE) == 31 && this.rand.nextFloat() < 0.25f) {
                this.setCurrentItemOrArmor(4, new ItemStack((this.rand.nextFloat() < 0.1f) ? Blocks.lit_pumpkin : Blocks.pumpkin));
                this.equipmentDropChances[4] = 0.0f;
            }
        }
        return p_110161_1_2;
    }
    
    protected boolean canDespawn() {
        return false;
    }
    
    public void func_146071_k(final boolean p_146071_1_) {
        this.func_146069_a(p_146071_1_ ? 0.5f : 1.0f);
    }
    
    protected final void setSize(final float p_70105_1_, final float p_70105_2_) {
        final boolean flag = this.field_146074_bv > 0.0f && this.field_146073_bw > 0.0f;
        this.field_146074_bv = p_70105_1_;
        this.field_146073_bw = p_70105_2_;
        if (!flag) {
            this.func_146069_a(1.0f);
        }
    }
    
    protected final void func_146069_a(final float p_146069_1_) {
        super.setSize(this.field_146074_bv * p_146069_1_, this.field_146073_bw * p_146069_1_);
    }
    
    static {
        babySpeedBoostUUID = UUID.fromString("B9766B59-9566-4402-BC1F-2EE2A276D836");
        babySpeedBoostModifier = new AttributeModifier(EntityOgZombieTitan.babySpeedBoostUUID, "Baby speed boost", 0.5, 1);
    }
    
    static class GroupData implements IEntityLivingData
    {
        public boolean field_142048_a;
        public boolean field_142046_b;
        
        private GroupData(final boolean p_i2348_2_, final boolean p_i2348_3_) {
            this.field_142048_a = false;
            this.field_142046_b = false;
            this.field_142048_a = p_i2348_2_;
            this.field_142046_b = p_i2348_3_;
        }
        
        GroupData(final EntityOgZombieTitan this$0, final boolean p_i2349_2_, final boolean p_i2349_3_, final Object p_i2349_4_) {
            this(p_i2349_2_, p_i2349_3_);
        }
    }
}
