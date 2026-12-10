// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.misc;

import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.projectile.EntityBlazeMinionFireball;
import net.minecraft.util.DamageSource;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.Potion;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.theTitans.common.api.DamageSourceExtra;
import net.minecraft.block.Block;
import net.minecraft.util.StatCollector;
import net.minecraft.entity.projectile.EntityWitherSkull;
import net.minecraft.enchantment.EnchantmentHelper;
import java.util.Calendar;
import net.minecraft.init.Blocks;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.init.Items;
import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.MathHelper;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.titan.EntityTitan;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.titan.minion.IMinion;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.entity.ai.EntityAIAttackOnCollide;
import net.minecraft.entity.ai.EntityAIArrowAttack;
import net.minecraft.entity.IRangedAttackMob;
import net.minecraft.entity.monster.EntityMob;

public class EntityMagicUser extends EntityMob implements IRangedAttackMob
{
    private int spellCastingTickCount;
    private int spellCastId;
    private final EntityAIArrowAttack aiArrowAttack;
    private final EntityAIAttackOnCollide aiAttackOnCollide;
    private final AIPassiveSpell aiPassiveSpells;
    private final AIAttackSpell aiAttackSpells;
    private final AICastingSpell aiCast;
    
    public EntityMagicUser(final World p_i1738_1_) {
        super(p_i1738_1_);
        this.aiArrowAttack = new EntityAIArrowAttack(this, 1.0, 20, 60, 15.0f);
        this.aiAttackOnCollide = new EntityAIAttackOnCollide(this, EntityLivingBase.class, 1.2, false);
        this.aiPassiveSpells = new AIPassiveSpell();
        this.aiAttackSpells = new AIAttackSpell();
        this.aiCast = new AICastingSpell();
        this.tasks.addTask(1, new EntityAISwimming(this));
        this.tasks.addTask(5, new EntityAIWander(this, 0.75));
        this.tasks.addTask(6, new EntityAIWatchClosest(this, EntityPlayer.class, 8.0f));
        this.tasks.addTask(6, new EntityAILookIdle(this));
        this.targetTasks.addTask(0, new EntityAINearestAttackableTarget(this, IMinion.class, 0, true, true));
        this.targetTasks.addTask(0, new EntityAINearestAttackableTarget(this, EntityTitan.class, 0, true, true));
        this.targetTasks.addTask(1, new EntityAIHurtByTarget(this, true));
        this.targetTasks.addTask(2, new EntityAINearestAttackableTarget(this, EntityPlayer.class, 0, true, true));
        this.targetTasks.addTask(2, new EntityAINearestAttackableTarget(this, EntityIronGolem.class, 0, true, true));
        if (p_i1738_1_ != null && !p_i1738_1_.isRemote) {
            this.setCombatTask();
        }
    }
    
    public boolean isAIEnabled() {
        return true;
    }
    
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(16, (byte) 0);
        this.dataWatcher.addObject(19, 0);
    }
    
    public boolean isCastingSpell() {
        return this.worldObj.isRemote ? (this.dataWatcher.getWatchableObjectByte(16) > 0) : (this.spellCastingTickCount > 0);
    }
    
    public void setIsCastingSpell(final int p_190753_1_) {
        this.dataWatcher.updateObject(16, (byte)p_190753_1_);
    }
    
    public int getMobType() {
        return this.dataWatcher.getWatchableObjectInt(19);
    }
    
    public void setMobType(final int miniontype) {
        this.dataWatcher.updateObject(19, miniontype);
        this.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(32.0);
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.25);
        switch (this.getMobType()) {
            case 1: {
                this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(20.0);
                this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(2.0);
                break;
            }
            case 2: {
                this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(20.0);
                this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(3.0);
                break;
            }
            case 3: {
                this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(25.0);
                this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(2.0);
                this.isImmuneToFire = true;
                break;
            }
            case 4: {
                this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(25.0);
                this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(3.0);
                break;
            }
            case 5: {
                this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(25.0);
                this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(4.0);
                break;
            }
            case 6: {
                this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(30.0);
                this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(4.0);
                break;
            }
            case 7: {
                this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(30.0);
                this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(3.0);
                break;
            }
            case 8: {
                this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(30.0);
                this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(10.0);
                this.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(64.0);
                break;
            }
            case 9: {
                this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(40.0);
                this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(5.0);
                break;
            }
            case 10: {
                this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(80.0);
                this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(5.0);
                break;
            }
            case 11: {
                this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(800.0);
                this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(5.0);
                break;
            }
            case 12: {
                this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(TheTitans.adjustValueToProgressionSystem(this.worldObj, 1200.0));
                this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(TheTitans.adjustValueToProgressionSystem(this.worldObj, 30.0));
                this.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(64.0);
                this.isImmuneToFire = true;
                break;
            }
            default: {
                this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(20.0);
                this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(4.0);
                break;
            }
        }
        this.setCombatTask();
        this.setHealth(this.getMaxHealth());
    }
    
    private int getSpellCastingTime() {
        return this.spellCastingTickCount;
    }
    
    protected void updateAITasks() {
        super.updateAITasks();
        if (this.spellCastingTickCount > 0) {
            --this.spellCastingTickCount;
        }
    }
    
    public void onUpdate() {
        super.onUpdate();
        if (this.worldObj.isRemote && this.isCastingSpell()) {
            final int i = this.dataWatcher.getWatchableObjectByte(16);
            double d0 = 0.7;
            double d2 = 0.5;
            double d3 = 0.2;
            if (i == 2) {
                d0 = 0.4;
                d2 = 0.3;
                d3 = 0.35;
            }
            else if (i == 1) {
                d0 = 0.7;
                d2 = 0.7;
                d3 = 0.8;
            }
            final float f = this.renderYawOffset * 0.017453292f + MathHelper.cos(this.ticksExisted * 0.6662f) * 0.25f;
            final float f2 = MathHelper.cos(f);
            final float f3 = MathHelper.sin(f);
            this.worldObj.spawnParticle("mobSpell", this.posX + f2 * 0.6, this.posY + 1.8, this.posZ + f3 * 0.6, d0, d2, d3);
            this.worldObj.spawnParticle("mobSpell", this.posX - f2 * 0.6, this.posY + 1.8, this.posZ - f3 * 0.6, d0, d2, d3);
        }
    }
    
    public void readEntityFromNBT(final NBTTagCompound compound) {
        super.readEntityFromNBT(compound);
        this.spellCastingTickCount = compound.getInteger("SpellTicks");
        this.setMobType(compound.getInteger("Type"));
        this.setCombatTask();
    }
    
    public void writeEntityToNBT(final NBTTagCompound compound) {
        super.writeEntityToNBT(compound);
        compound.setInteger("SpellTicks", this.spellCastingTickCount);
        compound.setInteger("Type", this.getMobType());
    }
    
    public void setCurrentItemOrArmor(final int p_70062_1_, final ItemStack p_70062_2_) {
        super.setCurrentItemOrArmor(p_70062_1_, p_70062_2_);
        if (!this.worldObj.isRemote && p_70062_1_ == 0) {
            this.setCombatTask();
        }
    }
    
    protected void addRandomArmor() {
        final int i = this.rand.nextInt(100);
        if (i == 0) {
            this.setCurrentItemOrArmor(0, new ItemStack(TitanItems.sacredSword));
        }
        if (i > 0 && i <= 10) {
            this.setCurrentItemOrArmor(0, new ItemStack(Items.diamond_sword));
        }
        if (i > 10 && i <= 30) {
            this.setCurrentItemOrArmor(0, new ItemStack(Items.iron_sword));
        }
        if (i > 30 && i <= 50) {
            this.setCurrentItemOrArmor(0, new ItemStack(TitanItems.bronzeSword));
        }
        else {
            this.setCurrentItemOrArmor(0, new ItemStack(Items.golden_sword));
        }
    }
    
    public IEntityLivingData onSpawnWithEgg(final IEntityLivingData p_110161_1_) {
        final IEntityLivingData p_110161_1_2 = super.onSpawnWithEgg(p_110161_1_);
        if (!this.worldObj.isRemote) {
            this.setMobType(this.rand.nextInt(12));
        }
        if (this.getMobType() == 0) {
            this.addRandomArmor();
            this.enchantEquipment();
        }
        if (this.getMobType() == 1) {
            this.setCurrentItemOrArmor(0, new ItemStack(Items.bow));
        }
        if (this.getEquipmentInSlot(4) == null) {
            final Calendar calendar = this.worldObj.getCurrentDate();
            if (calendar.get(Calendar.MONTH) + 1 == 10 && calendar.get(Calendar.DATE) == 31 && this.rand.nextFloat() < 0.25f) {
                this.setCurrentItemOrArmor(4, new ItemStack((this.rand.nextFloat() < 0.1f) ? Blocks.lit_pumpkin : Blocks.pumpkin));
                this.equipmentDropChances[4] = 0.0f;
            }
        }
        return p_110161_1_2;
    }
    
    protected void enchantEquipment() {
        final float f = this.worldObj.func_147462_b(this.posX, this.posY, this.posZ);
        if (this.getHeldItem() != null) {
            EnchantmentHelper.addRandomEnchantment(this.rand, this.getHeldItem(), (int)(10.0f + f * this.rand.nextInt(10)));
        }
    }
    
    public void attackEntityWithRangedAttack(final EntityLivingBase p_82196_1_, final float p_82196_2_) {
        final double d0 = p_82196_1_.posX - this.posX;
        final double d2 = p_82196_1_.boundingBox.minY + p_82196_1_.height / 2.0f - (this.posY + this.height / 2.0f);
        final double d3 = p_82196_1_.posZ - this.posZ;
        final float f1 = MathHelper.sqrt_float(p_82196_2_) * 0.5f;
        this.worldObj.playAuxSFXAtEntity(null, 1009, (int)this.posX, (int)this.posY, (int)this.posZ, 0);
        final EntityWitherSkull entitysmallfireball = new EntityWitherSkull(this.worldObj, this, d0 + this.rand.nextGaussian() * f1, d2, d3 + this.rand.nextGaussian() * f1);
        entitysmallfireball.posY = this.posY + this.height / 2.0f + 0.5;
        this.worldObj.spawnEntityInWorld(entitysmallfireball);
    }
    
    public void setCombatTask() {
        this.tasks.removeTask(this.aiAttackOnCollide);
        this.tasks.removeTask(this.aiArrowAttack);
        this.tasks.removeTask(this.aiAttackSpells);
        this.tasks.removeTask(this.aiPassiveSpells);
        this.tasks.removeTask(this.aiCast);
        this.getHeldItem();
        if (this.getMobType() == 1) {
            this.tasks.addTask(4, this.aiArrowAttack);
        }
        else if (this.getMobType() == 0) {
            this.tasks.addTask(4, this.aiAttackOnCollide);
        }
        else {
            this.tasks.addTask(2, this.aiCast);
            this.tasks.addTask(3, this.aiAttackSpells);
            this.tasks.addTask(4, this.aiPassiveSpells);
        }
    }
    
    public String getCommandSenderName() {
        switch (this.getMobType()) {
            case 1: {
                return StatCollector.translateToLocal("entity.MagicalArcher.name");
            }
            case 2: {
                return StatCollector.translateToLocal("entity.NoviceMage.name");
            }
            case 3: {
                return StatCollector.translateToLocal("entity.FireMage.name");
            }
            case 4: {
                return StatCollector.translateToLocal("entity.IceMage.name");
            }
            case 5: {
                return StatCollector.translateToLocal("entity.EarthMage.name");
            }
            case 6: {
                return StatCollector.translateToLocal("entity.ZombieFresh.name");
            }
            case 7: {
                return StatCollector.translateToLocal("entity.ZombieRotting.name");
            }
            case 8: {
                return StatCollector.translateToLocal("entity.ZombieBrat.name");
            }
            case 9: {
                return StatCollector.translateToLocal("entity.ZombieMutilated.name");
            }
            case 10: {
                return StatCollector.translateToLocal("entity.ZombieHeadless.name");
            }
            case 11: {
                return StatCollector.translateToLocal("entity.ZombieGhoul.name");
            }
            case 12: {
                return StatCollector.translateToLocal("entity.ZombieWight.name");
            }
            default: {
                return StatCollector.translateToLocal("entity.MagicalGrunt.name");
            }
        }
    }
    
    class AIAttackSpell extends AIUseSpell
    {
        private AIAttackSpell() {
        }
        
        @Override
        public boolean shouldExecute() {
            return super.shouldExecute() && EntityMagicUser.this.getAttackTarget() != null && EntityMagicUser.this.getMobType() != 9 && EntityMagicUser.this.rand.nextBoolean();
        }
        
        @Override
        protected int getCastingTime() {
            return (EntityMagicUser.this.getMobType() == 12) ? 20 : 40;
        }
        
        @Override
        protected int getCastingInterval() {
            return (EntityMagicUser.this.getMobType() == 12) ? 10 : 40;
        }
        
        @Override
        protected void castSpell() {
            final EntityLivingBase entitylivingbase = EntityMagicUser.this.getAttackTarget();
            if (!entitylivingbase.worldObj.isRemote && entitylivingbase.isEntityAlive()) {
                switch ((EntityMagicUser.this.getMobType() == 12) ? EntityMagicUser.this.rand.nextInt(12) : EntityMagicUser.this.getMobType()) {
                    case 3: {
                        final int i = MathHelper.floor_double(entitylivingbase.boundingBox.minX - (1 + EntityMagicUser.this.rand.nextInt(2)));
                        final int j = MathHelper.floor_double(entitylivingbase.boundingBox.minY - (1 + EntityMagicUser.this.rand.nextInt(2)));
                        final int k = MathHelper.floor_double(entitylivingbase.boundingBox.minZ - (1 + EntityMagicUser.this.rand.nextInt(2)));
                        final int l = MathHelper.floor_double(entitylivingbase.boundingBox.maxX + (1 + EntityMagicUser.this.rand.nextInt(2)));
                        final int i2 = MathHelper.floor_double(entitylivingbase.boundingBox.maxY + (1 + EntityMagicUser.this.rand.nextInt(2)));
                        final int j2 = MathHelper.floor_double(entitylivingbase.boundingBox.maxZ + (1 + EntityMagicUser.this.rand.nextInt(2)));
                        for (int k2 = i; k2 <= l; ++k2) {
                            for (int l2 = j; l2 <= i2; ++l2) {
                                for (int i3 = k; i3 <= j2; ++i3) {
                                    final Block block = EntityMagicUser.this.worldObj.getBlock(k2, l2, i3);
                                    if (EntityMagicUser.this.worldObj.checkChunksExist(k2, l2, i3, k2, l2, i3) && !block.isAir(EntityMagicUser.this.worldObj, k2, l2, i3) && EntityMagicUser.this.rand.nextInt(2) == 0 && block == Blocks.air) {
                                        EntityMagicUser.this.worldObj.setBlock(k2, l2, i3, Blocks.fire, 0, 3);
                                    }
                                }
                            }
                        }
                    }
                    case 4: {
                        EntityMagicUser.this.playSound("random.explode", 0.5f, 1.0f + (EntityMagicUser.this.rand.nextFloat() - EntityMagicUser.this.rand.nextFloat()) * 0.5f);
                        for (int i = 0; i < 5 + EntityMagicUser.this.worldObj.rand.nextInt(5); ++i) {
                            int x = EntityMagicUser.this.worldObj.rand.nextInt(3);
                            if (EntityMagicUser.this.worldObj.rand.nextInt(2) == 1) {
                                x = -x;
                            }
                            int y = EntityMagicUser.this.worldObj.rand.nextInt(3);
                            if (EntityMagicUser.this.worldObj.rand.nextInt(2) == 1) {
                                y = -y;
                            }
                            int z = EntityMagicUser.this.worldObj.rand.nextInt(3);
                            if (EntityMagicUser.this.worldObj.rand.nextInt(2) == 1) {
                                z = -z;
                            }
                            x += (int)entitylivingbase.posX;
                            y += (int)entitylivingbase.posY;
                            z += (int)entitylivingbase.posZ;
                            if (!EntityMagicUser.this.worldObj.getBlock(x, y, z).isOpaqueCube() && EntityMagicUser.this.worldObj.getBlock(x, y, z).getBlockHardness(EntityMagicUser.this.worldObj, x, y, z) != -1.0f) {
                                EntityMagicUser.this.worldObj.setBlock(x, y, z, Blocks.ice);
                                final EntityFallingBlockTitan entityfallingblock = new EntityFallingBlockTitan(EntityMagicUser.this.worldObj, x + 0.5, y + 0.5, z + 0.5, Blocks.ice, EntityMagicUser.this.worldObj.getBlockMetadata(x, y, z));
                                entityfallingblock.setPosition(x + 0.5, y + 0.5, z + 0.5);
                                entityfallingblock.addVelocity(0.0, 0.5, 0.0);
                                EntityMagicUser.this.worldObj.spawnEntityInWorld(entityfallingblock);
                                EntityMagicUser.this.worldObj.setBlockToAir(x, y, z);
                            }
                        }
                        EntityMagicUser.this.worldObj.createExplosion(EntityMagicUser.this, entitylivingbase.posX, entitylivingbase.posY, entitylivingbase.posZ, (EntityMagicUser.this.getMobType() == 12) ? 3.0f : 1.0f, false);
                        break;
                    }
                    case 5: {
                        final int i = MathHelper.floor_double(entitylivingbase.boundingBox.minX - (1 + EntityMagicUser.this.rand.nextInt(2)));
                        final int j = MathHelper.floor_double(entitylivingbase.boundingBox.minY - 1.0);
                        final int k = MathHelper.floor_double(entitylivingbase.boundingBox.minZ - (1 + EntityMagicUser.this.rand.nextInt(2)));
                        final int l = MathHelper.floor_double(entitylivingbase.boundingBox.maxX + (1 + EntityMagicUser.this.rand.nextInt(2)));
                        final int i2 = MathHelper.floor_double(entitylivingbase.boundingBox.maxY + 1.0);
                        final int j2 = MathHelper.floor_double(entitylivingbase.boundingBox.maxZ + (1 + EntityMagicUser.this.rand.nextInt(2)));
                        for (int k2 = i; k2 <= l; ++k2) {
                            for (int l2 = j; l2 <= i2; ++l2) {
                                for (int i3 = k; i3 <= j2; ++i3) {
                                    final Block block = EntityMagicUser.this.worldObj.getBlock(k2, l2, i3);
                                    if (EntityMagicUser.this.worldObj.checkChunksExist(k2, l2, i3, k2, l2, i3) && !block.isAir(EntityMagicUser.this.worldObj, k2, l2, i3) && block.getBlockHardness(EntityMagicUser.this.worldObj, k2, l2, i3) != -1.0f) {
                                        if (block.getMaterial().isLiquid() || block == Blocks.fire || block == Blocks.web) {
                                            EntityMagicUser.this.worldObj.setBlockToAir(k2, l2, i3);
                                        }
                                        else {
                                            final EntityFallingBlockTitan entityfallingblock2 = new EntityFallingBlockTitan(EntityMagicUser.this.worldObj, k2 + 0.5, l2 + 0.5, i3 + 0.5, block, EntityMagicUser.this.worldObj.getBlockMetadata(k2, l2, i3));
                                            entityfallingblock2.setPosition(k2 + 0.5, l2 + 0.5, i3 + 0.5);
                                            entityfallingblock2.addVelocity(0.0, 1.0, 0.0);
                                            EntityMagicUser.this.worldObj.spawnEntityInWorld(entityfallingblock2);
                                            EntityMagicUser.this.worldObj.setBlockToAir(k2, l2, i3);
                                        }
                                    }
                                }
                            }
                        }
                        break;
                    }
                    case 6: {
                        entitylivingbase.attackEntityFrom(DamageSourceExtra.lightningBolt.setMagicDamage(), 25.0f);
                        EntityMagicUser.this.worldObj.addWeatherEffect(new EntityLightningBolt(EntityMagicUser.this.worldObj, entitylivingbase.posX, entitylivingbase.posY, entitylivingbase.posZ));
                        break;
                    }
                    case 12: {
                        EntityMagicUser.this.playSound("mob.skeleton.death", 1.0f, 0.5f);
                        EntityMagicUser.this.worldObj.playSoundEffect(entitylivingbase.posX, entitylivingbase.posY, entitylivingbase.posZ, "random.explode", 4.0f, (1.0f + (entitylivingbase.worldObj.rand.nextFloat() - entitylivingbase.worldObj.rand.nextFloat()) * 0.2f) * 0.7f);
                        for (int i4 = 0; i4 < 256; ++i4) {
                            final EntityItem entityitem = entitylivingbase.dropItem(Items.bone, 1);
                            entityitem.motionY = 1.0;
                            entityitem.delayBeforeCanPickup = 6000;
                            entityitem.lifespan = 40 + EntityMagicUser.this.rand.nextInt(20);
                        }
                        entitylivingbase.addPotionEffect(new PotionEffect(Potion.wither.id, 400, 3));
                        entitylivingbase.attackEntityFrom(DamageSource.wither, 20.0f);
                        entitylivingbase.hurtResistantTime = 1;
                        break;
                    }
                    default: {
                        final double d0 = entitylivingbase.posX - EntityMagicUser.this.posX;
                        final double d2 = entitylivingbase.boundingBox.minY + entitylivingbase.height / 2.0f - (EntityMagicUser.this.posY + EntityMagicUser.this.height / 2.0f);
                        final double d3 = entitylivingbase.posZ - EntityMagicUser.this.posZ;
                        final float f1 = MathHelper.sqrt_float(1.0f) * 0.5f;
                        EntityMagicUser.this.worldObj.playAuxSFXAtEntity(null, 1009, (int)EntityMagicUser.this.posX, (int)EntityMagicUser.this.posY, (int)EntityMagicUser.this.posZ, 0);
                        final EntityBlazeMinionFireball entitysmallfireball = new EntityBlazeMinionFireball(EntityMagicUser.this.worldObj, EntityMagicUser.this, d0 + EntityMagicUser.this.rand.nextGaussian() * f1, d2, d3 + EntityMagicUser.this.rand.nextGaussian() * f1);
                        entitysmallfireball.posY = EntityMagicUser.this.posY + EntityMagicUser.this.height / 2.0f + 0.5;
                        EntityMagicUser.this.worldObj.spawnEntityInWorld(entitysmallfireball);
                        break;
                    }
                }
            }
        }
        
        @Override
        protected String getSpellPrepareSound() {
            return "thetitans:castAttack";
        }
        
        @Override
        protected int getSpellId() {
            EntityMagicUser.this.getMobType();
            return 2;
        }
    }
    
    class AIPassiveSpell extends AIUseSpell
    {
        EntityLivingBase target;
        
        private AIPassiveSpell() {
        }
        
        @Override
        public boolean shouldExecute() {
            return super.shouldExecute() && EntityMagicUser.this.getAttackTarget() != null && EntityMagicUser.this.getMobType() == 9;
        }
        
        @Override
        protected int getCastingTime() {
            return (EntityMagicUser.this.getMobType() == 12) ? 20 : 40;
        }
        
        @Override
        protected int getCastingInterval() {
            return (EntityMagicUser.this.getMobType() == 12) ? 10 : 40;
        }
        
        @Override
        protected void castSpell() {
            final EntityLivingBase entitylivingbase = EntityMagicUser.this.getAttackTarget();
            if (!entitylivingbase.worldObj.isRemote && entitylivingbase.isEntityAlive()) {
                EntityMagicUser.this.getMobType();
            }
        }
        
        @Override
        protected String getSpellPrepareSound() {
            return "thetitans:castPassive";
        }
        
        @Override
        protected int getSpellId() {
            EntityMagicUser.this.getMobType();
            return 1;
        }
    }
    
    class AICastingSpell extends EntityAIBase
    {
        public AICastingSpell() {
            this.setMutexBits(3);
        }
        
        public boolean shouldExecute() {
            return EntityMagicUser.this.getSpellCastingTime() > 0;
        }
        
        public void startExecuting() {
            super.startExecuting();
            EntityMagicUser.this.setIsCastingSpell(EntityMagicUser.this.spellCastId);
            EntityMagicUser.this.getNavigator().clearPathEntity();
        }
        
        public void resetTask() {
            super.resetTask();
            EntityMagicUser.this.setIsCastingSpell(0);
        }
        
        public void updateTask() {
            if (EntityMagicUser.this.getAttackTarget() != null) {
                EntityMagicUser.this.getLookHelper().setLookPositionWithEntity(EntityMagicUser.this.getAttackTarget(), 10.0f, (float)EntityMagicUser.this.getVerticalFaceSpeed());
            }
        }
    }
    
    abstract class AIUseSpell extends EntityAIBase
    {
        protected int spellWarmup;
        protected int nextCastTime;
        
        private AIUseSpell() {
        }
        
        public boolean shouldExecute() {
            return EntityMagicUser.this.getAttackTarget() != null && !EntityMagicUser.this.isCastingSpell() && EntityMagicUser.this.ticksExisted >= this.nextCastTime;
        }
        
        public boolean continueExecuting() {
            return EntityMagicUser.this.getAttackTarget() != null && this.spellWarmup > 0;
        }
        
        public void startExecuting() {
            this.spellWarmup = this.getCastWarmupTime();
            EntityMagicUser.this.spellCastingTickCount = this.getCastingTime();
            this.nextCastTime = EntityMagicUser.this.ticksExisted + this.getCastingInterval();
            EntityMagicUser.this.playSound(this.getSpellPrepareSound(), 1.0f, 1.0f);
            EntityMagicUser.this.spellCastId = this.getSpellId();
        }
        
        public void updateTask() {
            --this.spellWarmup;
            if (this.spellWarmup == 0) {
                this.castSpell();
                switch (EntityMagicUser.this.getMobType()) {
                    case 3: {
                        EntityMagicUser.this.worldObj.playAuxSFX(2001, (int)EntityMagicUser.this.posX, (int)EntityMagicUser.this.posY + 1, (int)EntityMagicUser.this.posZ, Block.getIdFromBlock(Blocks.fire));
                        EntityMagicUser.this.worldObj.playAuxSFXAtEntity(null, 1008, (int)EntityMagicUser.this.posX, (int)EntityMagicUser.this.posY, (int)EntityMagicUser.this.posZ, 0);
                        break;
                    }
                    case 4: {
                        EntityMagicUser.this.worldObj.playAuxSFX(2001, (int)EntityMagicUser.this.posX, (int)EntityMagicUser.this.posY + 1, (int)EntityMagicUser.this.posZ, Block.getIdFromBlock(Blocks.ice));
                        break;
                    }
                    case 5: {
                        EntityMagicUser.this.worldObj.playAuxSFX(2001, (int)EntityMagicUser.this.posX, (int)EntityMagicUser.this.posY + 1, (int)EntityMagicUser.this.posZ, Block.getIdFromBlock(Blocks.dirt));
                        break;
                    }
                    case 6: {
                        EntityMagicUser.this.worldObj.playSoundEffect(EntityMagicUser.this.posX, EntityMagicUser.this.posY, EntityMagicUser.this.posZ, "ambient.weather.thunder", 10000.0f, 0.8f + EntityMagicUser.this.rand.nextFloat() * 0.2f);
                        EntityMagicUser.this.worldObj.playSoundEffect(EntityMagicUser.this.posX, EntityMagicUser.this.posY, EntityMagicUser.this.posZ, "random.explode", 2.0f, 0.5f + EntityMagicUser.this.rand.nextFloat() * 0.2f);
                        break;
                    }
                    default: {
                        EntityMagicUser.this.playSound("thetitans:cast", 1.0f, 1.0f);
                        break;
                    }
                }
            }
        }
        
        protected abstract void castSpell();
        
        protected int getCastWarmupTime() {
            return 20;
        }
        
        protected abstract int getCastingTime();
        
        protected abstract int getCastingInterval();
        
        protected abstract String getSpellPrepareSound();
        
        protected abstract int getSpellId();
    }
}
