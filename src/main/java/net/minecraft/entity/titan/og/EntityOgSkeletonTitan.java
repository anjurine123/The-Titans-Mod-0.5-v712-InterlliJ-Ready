// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.og;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.*;
import net.minecraft.entity.ai.*;
import net.minecraft.entity.boss.IBossDisplayData;
import net.minecraft.entity.deity.IDeity;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.titan.minion.EntityCreeperMinion;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.theTitans.common.events.EventData;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EntityDamageSource;
import net.minecraft.util.MathHelper;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;
import net.minecraft.world.WorldProviderHell;
import net.minecraftforge.common.ForgeHooks;

import java.util.Calendar;
import java.util.List;

public class EntityOgSkeletonTitan extends EntityMob implements IBossDisplayData, IRangedAttackMob
{
    private final EntityAIArrowAttack aiArrowAttack = new EntityAIArrowAttack(this, 1.0F, 1, 256.0F);
    private final EntityAIAttackOnCollide aiAttackOnCollide = new EntityAIAttackOnCollide(this, EntityPlayer.class, 1.2D, false);

    public EntityOgSkeletonTitan(final World p_i1745_1_) {
        super(p_i1745_1_);
        this.tasks.addTask(1, new EntityAISwimming(this));
        this.tasks.addTask(2, new EntityAIRestrictSun(this));
        this.tasks.addTask(3, new EntityAIFleeSun(this, 1.0D));
//        this.tasks.addTask(5, new EntityAIWander(this, 1.0D));
        this.tasks.addTask(6, new EntityAIWatchClosest(this, EntityPlayer.class, 8.0F));
        this.tasks.addTask(6, new EntityAILookIdle(this));
        this.targetTasks.addTask(1, new EntityAIHurtByTarget(this, true));
        this.targetTasks.addTask(1, new EntityAINearestAttackableTarget(this, EntityLivingBase.class, 0, true, false, IDeity.OGSearchForAThingToKill));
        if (p_i1745_1_ != null && !p_i1745_1_.isRemote)
        {
            this.setCombatTask();
        }
        this.setSize(8.0f, 32.0f);
        this.experienceValue = 50000;
        this.isImmuneToFire = true;
        this.func_110163_bv();
    }
    
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(48.0);
        this.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(1.0);
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.25D);
        this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(70.0);
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(7000.0);
    }
    
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(13, (byte) 0);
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
    
    public void onLivingUpdate() {
        if (this.worldObj.isDaytime() && !this.worldObj.isRemote)
        {
            float f = this.getBrightness(1.0F);

            if (f > 0.5F && this.rand.nextFloat() * 30.0F < (f - 0.4F) * 2.0F && this.worldObj.canBlockSeeTheSky(MathHelper.floor_double(this.posX), MathHelper.floor_double(this.posY), MathHelper.floor_double(this.posZ)))
            {
                boolean flag = true;
                ItemStack itemstack = this.getEquipmentInSlot(4);

                if (itemstack != null)
                {
                    if (itemstack.isItemStackDamageable())
                    {
                        itemstack.setItemDamage(itemstack.getItemDamageForDisplay() + this.rand.nextInt(2));

                        if (itemstack.getItemDamageForDisplay() >= itemstack.getMaxDamage())
                        {
                            this.renderBrokenItemStack(itemstack);
                            this.setCurrentItemOrArmor(4, null);
                        }
                    }

                    flag = false;
                }

                if (flag)
                {
                    this.setFire(8);
                }
            }
        }

        if (this.worldObj.isRemote && this.getSkeletonType() == 1)
        {
            this.setSize(0.72F * 16.0F, 2.34F * 16.0F);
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
        if (this.rand.nextInt(40) == 0 && !this.worldObj.isRemote) {
            final double d1 = this.posX + (this.rand.nextDouble() * 2.0 - 1.0) * 30.0;
            final double d2 = this.posZ + (this.rand.nextDouble() * 2.0 - 1.0) * 30.0;
            final double d3 = this.worldObj.getTopSolidOrLiquidBlock((int)d1, (int)d2) - 1.5;
            final EntitySkeleton summon = new EntitySkeleton(this.worldObj);
            summon.copyLocationAndAnglesFrom(this);
            summon.setPosition(d1, d3, d2);
            this.worldObj.spawnEntityInWorld(summon);
            summon.playSound("thetitans:titansummonminion", 2.0f, 1.0f);
            summon.addVelocity(0.0, 0.9, 0.0);
            summon.onSpawnWithEgg(null);
        }

        super.onLivingUpdate();
    }

    public void updateRidden()
    {
        super.updateRidden();

        if (this.ridingEntity instanceof EntityCreature)
        {
            EntityCreature entitycreature = (EntityCreature)this.ridingEntity;
            this.renderYawOffset = entitycreature.renderYawOffset;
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

    public boolean attackEntityAsMob(Entity p_70652_1_)
    {
        if (super.attackEntityAsMob(p_70652_1_))
        {
            if (this.getSkeletonType() == 1 && p_70652_1_ instanceof EntityLivingBase)
            {
                ((EntityLivingBase)p_70652_1_).addPotionEffect(new PotionEffect(Potion.wither.id, 200));
            }

            return true;
        }
        else
        {
            return false;
        }
    }

    public boolean attackEntityFrom(final DamageSource p_70097_1_, final float p_70097_2_) {
        return !this.isEntityInvulnerable() && p_70097_1_.getEntity() != null && super.attackEntityFrom(p_70097_1_, p_70097_2_);
    }
    
    protected float getSoundVolume() {
        return 10.0f;
    }
    
    protected String getLivingSound() {
        return "thetitans:titanSkeletonLiving";
    }
    
    protected String getHurtSound() {
        return "thetitans:titanSkeletonGrunt";
    }
    
    protected String getDeathSound() {
        return "thetitans:titanSkeletonDeath";
    }
    
    protected void func_145780_a(final int p_145780_1_, final int p_145780_2_, final int p_145780_3_, final Block p_145780_4_) {
        this.playSound("thetitans:titanStep", 10.0f, 1.0f);
    }

    protected Item getDropItem()
    {
        return Items.arrow;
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
        int j;
        int k;

        if (this.getSkeletonType() == 1)
        {
            j = this.rand.nextInt(3 + p_70628_2_) - 1;

            for (k = 0; k < j; ++k)
            {
                this.dropItem(Items.coal, 1);
            }
        }
        else
        {
            j = this.rand.nextInt(3 + p_70628_2_);

            for (k = 0; k < j; ++k)
            {
                this.dropItem(Items.arrow, 1);
            }
        }

        j = this.rand.nextInt(3 + p_70628_2_);

        for (k = 0; k < j; ++k)
        {
            this.dropItem(Items.bone, 1);
        }
    }
    
    public EnumCreatureAttribute getCreatureAttribute() {
        return EnumCreatureAttribute.UNDEAD;
    }


    protected void dropRareDrop(int p_70600_1_)
    {
        if (this.getSkeletonType() == 1)
        {
            this.entityDropItem(new ItemStack(Items.skull, 1, 1), 0.0F);
        }
    }

    protected void addRandomArmor()
    {
        super.addRandomArmor();
        this.setCurrentItemOrArmor(0, new ItemStack(Items.bow));
    }
    /**
     * (abstract) Protected helper method to read subclass entity data from NBT.
     */
    public void readEntityFromNBT(NBTTagCompound p_70037_1_)
    {
        super.readEntityFromNBT(p_70037_1_);

        if (p_70037_1_.hasKey("SkeletonType", 99))
        {
            byte b0 = p_70037_1_.getByte("SkeletonType");
            this.setSkeletonType(b0);
        }

        this.setCombatTask();
    }

    /**
     * (abstract) Protected helper method to write subclass entity data to NBT.
     */
    public void writeEntityToNBT(NBTTagCompound p_70014_1_)
    {
        super.writeEntityToNBT(p_70014_1_);
        p_70014_1_.setByte("SkeletonType", (byte)this.getSkeletonType());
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

    public IEntityLivingData onSpawnWithEgg(IEntityLivingData p_110161_1_)
    {
        p_110161_1_ = super.onSpawnWithEgg(p_110161_1_);

        if (this.worldObj.provider instanceof WorldProviderHell && this.getRNG().nextInt(5) > 0)
        {
            this.tasks.addTask(4, this.aiAttackOnCollide);
            this.setSkeletonType(1);
            this.setCurrentItemOrArmor(0, new ItemStack(Items.stone_sword));
            this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(4.0D);
        }
        else
        {
            this.tasks.addTask(4, this.aiArrowAttack);
            this.addRandomArmor();
            this.enchantEquipment();
        }

        this.setCanPickUpLoot(this.rand.nextFloat() < 0.55F * this.worldObj.func_147462_b(this.posX, this.posY, this.posZ));

        if (this.getEquipmentInSlot(4) == null)
        {
            Calendar calendar = this.worldObj.getCurrentDate();

            if (calendar.get(Calendar.MONTH) + 1 == 10 && calendar.get(Calendar.DATE) == 31 && this.rand.nextFloat() < 0.25F)
            {
                this.setCurrentItemOrArmor(4, new ItemStack(this.rand.nextFloat() < 0.1F ? Blocks.lit_pumpkin : Blocks.pumpkin));
                this.equipmentDropChances[4] = 0.0F;
            }
        }

        return p_110161_1_;
    }
    /**
     * sets this entity's combat AI.
     */
    public void setCombatTask()
    {
        this.tasks.removeTask(this.aiAttackOnCollide);
        this.tasks.removeTask(this.aiArrowAttack);
        ItemStack itemstack = this.getHeldItem();

        if (itemstack != null && itemstack.getItem() == Items.bow)
        {
            this.tasks.addTask(4, this.aiArrowAttack);
        }
        else
        {
            this.tasks.addTask(4, this.aiAttackOnCollide);
        }
    }

    /**
     * Attack the specified entity using a ranged attack.
     */
    public void attackEntityWithRangedAttack(EntityLivingBase p_82196_1_, float p_82196_2_)
    {
        EntityArrow entityarrow = new EntityArrow(this.worldObj, this, p_82196_1_, 1.6F, (float)(14 - this.worldObj.difficultySetting.getDifficultyId() * 4));
        int i = EnchantmentHelper.getEnchantmentLevel(Enchantment.power.effectId, this.getHeldItem());
        int j = EnchantmentHelper.getEnchantmentLevel(Enchantment.punch.effectId, this.getHeldItem());
        entityarrow.setDamage((double)(p_82196_2_ * 1421.0F) + this.rand.nextGaussian() * 54.23D + (double)((float)this.worldObj.difficultySetting.getDifficultyId() * 12.42F));

        if (i > 0)
        {
            entityarrow.setDamage(entityarrow.getDamage() + (double)i * 0.5D + 0.5D);
        }

        if (j > 0)
        {
            entityarrow.setKnockbackStrength(j);
        }

        if (EnchantmentHelper.getEnchantmentLevel(Enchantment.flame.effectId, this.getHeldItem()) > 0 || this.getSkeletonType() == 1)
        {
            entityarrow.setFire(100);
        }

        this.playSound("random.bow", 1.0F, 1.0F / (this.getRNG().nextFloat() * 0.4F + 0.8F));
        this.worldObj.spawnEntityInWorld(entityarrow);
    }

    /**
     * Return this skeleton's type.
     */
    public int getSkeletonType()
    {
        return this.dataWatcher.getWatchableObjectByte(13);
    }

    /**
     * Set this skeleton's type.
     */
    public void setSkeletonType(int p_82201_1_)
    {
        this.dataWatcher.updateObject(13, (byte) p_82201_1_);
        this.isImmuneToFire = p_82201_1_ == 1;

        if (p_82201_1_ == 1)
        {
            this.setSize(0.72F, 2.34F);
        }
        else
        {
            this.setSize(0.6F, 1.8F);
        }
    }
    
    protected boolean canDespawn() {
        return false;
    }

    /**
     * Sets the held item, or an armor slot. Slot 0 is held item. Slot 1-4 is armor. Params: Item, slot
     */
    public void setCurrentItemOrArmor(int p_70062_1_, ItemStack p_70062_2_)
    {
        super.setCurrentItemOrArmor(p_70062_1_, p_70062_2_);

        if (!this.worldObj.isRemote && p_70062_1_ == 0)
        {
            this.setCombatTask();
        }
    }

    /**
     * Returns the Y Offset of this entity.
     */
    public double getYOffset()
    {
        return super.getYOffset() - 0.5D;
    }
}
