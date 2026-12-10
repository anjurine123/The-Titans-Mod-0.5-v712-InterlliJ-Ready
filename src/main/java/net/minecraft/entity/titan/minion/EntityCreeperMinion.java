// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.minion;

import net.minecraft.entity.*;
import net.minecraft.entity.misc.EntityXPBomb;

import java.util.List;

import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.entity.projectile.EntitySmallFireball;
import net.minecraft.entity.projectile.EntityPotion;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.potion.PotionEffect;
import net.minecraft.theTitans.common.api.DamageSourceExtra;
import net.minecraft.enchantment.EnchantmentProtection;
import net.minecraft.entity.titan.EntityZombieTitan;
import net.minecraft.util.Vec3;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.util.MathHelper;
import net.minecraft.theTitans.client.ClientProxy;
import net.minecraft.entity.boss.EntityDragonPart;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.item.Item;
import net.minecraft.init.Items;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.StatCollector;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.titan.EntityTitan;
import net.minecraft.entity.titan.ai.EntityAINearestTargetTitan;
import net.minecraft.entity.deity.IDeity;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.titan.ai.EntityAIHurtByTargetTitan;
import net.minecraft.entity.titan.EntityCreeperTitan;
import net.minecraft.entity.ai.EntityAIAttackOnCollide;
import net.minecraft.entity.titan.ai.EntityAICreeperLoyalistSwell;
import net.minecraft.entity.ai.EntityAICreeperSwell;
import net.minecraft.entity.ai.EntityAIMoveTowardsRestriction;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.titan.ai.EntityAIBreakDoorMinion;
import net.minecraft.world.World;
import net.minecraft.entity.ai.EntityAIArrowAttack;
import net.minecraft.entity.monster.EntityCreeper;

public class EntityCreeperMinion extends EntityCreeper implements IRangedAttackMob, ITemplar
{
    public int randomSoundDelay;
    private int lastActiveTime;
    private int timeSinceIgnited;
    public int fuseTime;
    public int explosionRadius;
    public EntityLiving master;
    public boolean shouldMelee;
    public EntityLiving entityToHeal;
    public boolean isSelfSacrificing;
    private int attackPattern;
    private final EntityAIArrowAttack aiArrowAttack;
    private float heightOffset;
    private int heightOffsetUpdateTime;
    public int deathTicks;
    
    public EntityCreeperMinion(final World worldIn) {
        super(worldIn);
        this.fuseTime = 30;
        this.explosionRadius = 3;
        this.shouldMelee = true;
        this.aiArrowAttack = new EntityAIArrowAttack(this, 1.0, 10, 64.0f);
        this.setSize(this.heightOffset = 0.5f, 1.625f);
        this.getNavigator().setBreakDoors(true);
        this.getNavigator().setEnterDoors(true);
        this.tasks.addTask(0, new EntityAIBreakDoorMinion(this));
        this.tasks.addTask(0, new EntityAIMoveTowardsRestriction(this, 1.0));
        this.tasks.removeTask(new EntityAICreeperSwell(this));
        this.tasks.addTask(0, new EntityAICreeperLoyalistSwell(this));
        this.tasks.addTask(0, new EntityAIFindEntityNearestInjuredAlly(this));
        this.tasks.addTask(1, new EntityAIAttackOnCollide(this, 1.0, true));
        this.targetTasks.addTask(0, new EntityAIHurtByTargetTitan(this, true, new Class[] { EntityCreeperMinion.class, EntityCreeperTitan.class }));
        if (TheTitans.TitansFFAMode) {
            this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IDeity.CreeperTitanSorter));
        }
        else {
            this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IDeity.SearchForAThingToKill));
        }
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
    
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.25);
    }
    
    public boolean canAttackClass(final Class p_70686_1_) {
        return p_70686_1_ != EntityCreeperMinion.class && p_70686_1_ != EntityCreeperTitan.class;
    }
    
    protected void fall(final float p_70069_1_) {
        if (!TheTitans.isHeraldLevel(this.getMinionType())) {
            super.fall(p_70069_1_);
            this.moveForward = 0.0f;
            this.moveStrafing = 0.0f;
            this.timeSinceIgnited += (int)(p_70069_1_ * 1.5f);
            if (this.timeSinceIgnited > this.fuseTime - 5) {
                this.timeSinceIgnited = this.fuseTime - 5;
            }
        }
        else {
            this.timeSinceIgnited = 0;
        }
    }
    
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(19, 0);
    }
    
    public String getSummonName() {
        return "CreeperMinion";
    }
    
    public void setCombatTask() {
        this.tasks.removeTask(this.aiArrowAttack);
        if (this.attackPattern == 0 && TheTitans.isHeraldLevel(this.getMinionType())) {
            this.tasks.addTask(0, this.aiArrowAttack);
        }
    }
    
    protected String getLivingSound() {
        return TheTitans.isHeraldLevel(this.getMinionType()) ? "thetitans:titanCreeperLiving" : null;
    }
    
    protected String getHurtSound() {
        return TheTitans.isHeraldLevel(this.getMinionType()) ? "thetitans:titanCreeperGrunt" : "mob.creeper.say";
    }
    
    protected String getDeathSound() {
        return TheTitans.isHeraldLevel(this.getMinionType()) ? "thetitans:titanCreeperDeath" : "mob.creeper.death";
    }
    
    protected float getSoundPitch() {
        return TheTitans.isHeraldLevel(this.getMinionType()) ? (super.getSoundPitch() + (0.8f - this.getMinionTypeInt() * 0.1f)) : super.getSoundPitch();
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
    
    public int getMinionTypeInt() {
        return this.dataWatcher.getWatchableObjectInt(19);
    }
    
    public EnumMinionType getMinionType() {
        return IMinion.minionTypes(this.getMinionTypeInt());
    }
    
    public void setMinionType(final int miniontype) {
        this.dataWatcher.updateObject(19, miniontype);
        this.isImmuneToFire = (miniontype >= 3);
        this.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue((miniontype >= 3) ? 1.0 : 0.0);
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(IMinion.getMinionHealthMultiplier(20.0, miniontype, 1));
        this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(IMinion.getMinionAttackMultiplier(2.0, miniontype, 1));
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(IMinion.getMinionSpeedMultiplier(0.23, miniontype, 1));
        this.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(16.0 + miniontype * 8);
        this.explosionRadius = (int)IMinion.getMinionAttackMultiplier(3.0, miniontype, 1);
        if (miniontype > 2)
            this.explosionRadius /= 4;
        this.experienceValue = IMinion.getMinionExpMultiplier(6, miniontype);
        this.setHealth(this.getMaxHealth());
    }
    
    public void TransformEntity(final Entity entity) {
        entity.worldObj.newExplosion(entity, entity.posX, entity.posY, entity.posZ, 18.0f, true, entity.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing"));
        final EntityCreeperTitan entitytitan = new EntityCreeperTitan(entity.worldObj);
        entitytitan.setLocationAndAngles(entity.posX, entity.posY, entity.posZ, entity.rotationYaw, 0.0f);
        entity.setDead();
        entity.worldObj.spawnEntityInWorld(entitytitan);
    }
    
    public String getCommandSenderName() {
        if (this.getMinionType() == EnumMinionType.LORD) {
            return "Yotta, The Nuclear Lord";
        }
        return StatCollector.translateToLocal("entity.Creeper.name") + " " + StatCollector.translateToLocal("rank." + this.getMinionType().getKey());
    }
    
    public void writeEntityToNBT(final NBTTagCompound tagCompound) {
        super.writeEntityToNBT(tagCompound);
        tagCompound.setShort("Fuse", (short)this.fuseTime);
        tagCompound.setByte("ExplosionRadius", (byte)this.explosionRadius);
        tagCompound.setBoolean("ignited", this.func_146078_ca());
        tagCompound.setShort("Fuse", (short)this.fuseTime);
        tagCompound.setByte("ExplosionRadius", (byte)this.explosionRadius);
        tagCompound.setBoolean("ignited", this.func_146078_ca());
        tagCompound.setBoolean("Suicidal", this.isSelfSacrificing);
        tagCompound.setInteger("MinionType", this.getMinionTypeInt());
    }
    
    public void readEntityFromNBT(final NBTTagCompound tagCompund) {
        super.readEntityFromNBT(tagCompund);
        if (tagCompund.hasKey("Fuse", 99)) {
            this.fuseTime = tagCompund.getShort("Fuse");
        }
        if (tagCompund.hasKey("ExplosionRadius", 99)) {
            this.explosionRadius = tagCompund.getByte("ExplosionRadius");
        }
        if (tagCompund.getBoolean("ignited")) {
            this.func_146079_cb();
        }
        this.setMinionType(tagCompund.getInteger("MinionType"));
        this.isSelfSacrificing = tagCompund.getBoolean("Suicidal");
    }
    
    public void onUpdate() {
        if (this.isDead && this.timeSinceIgnited < this.fuseTime && this.getMinionType() == EnumMinionType.LORD && this.getHealth() > 0.0f && !this.worldObj.isRemote) {
            this.isDead = false;
        }
        if (this.isEntityAlive()) {
            this.shouldMelee = !(this.getHealth() < this.getMaxHealth() / 4.0f) && !this.func_146078_ca();
            this.lastActiveTime = this.timeSinceIgnited;
            if (this.func_146078_ca()) {
                this.setCreeperState(1);
            }
            final int i = this.getCreeperState();
            if (i > 0 && !this.shouldMelee && this.timeSinceIgnited == 0) {
                this.playSound("creeper.primed", 1.0f, 0.5f);
            }
            if (!this.shouldMelee) {
                this.timeSinceIgnited += i;
            }
            else {
                this.timeSinceIgnited = -1;
            }
            if (this.timeSinceIgnited < 0) {
                this.timeSinceIgnited = 0;
            }
            if (this.timeSinceIgnited >= this.fuseTime) {
                this.timeSinceIgnited = this.fuseTime;
                this.explode();
            }
        }
        super.onUpdate();
    }
    
    public IEntityLivingData onSpawnWithEgg(final IEntityLivingData p_180482_2_) {
        final IEntityLivingData p_180482_2_2 = super.onSpawnWithEgg(p_180482_2_);
        if (this.rand.nextInt(3) == 0) {
            this.isSelfSacrificing = true;
        }
        IMinion.minionRandomizer(this, this.worldObj, this.rand, this.worldObj.getClosestPlayerToEntity(this, -1.0), "CreeperMinion", this.posX, this.posY, this.posZ);
        return p_180482_2_2;
    }
    
    public void onDeath(final DamageSource cause) {
        super.onDeath(cause);
        if (cause.getEntity() instanceof EntitySkeleton) {
            final int i = Item.getIdFromItem(Items.record_13);
            final int j = Item.getIdFromItem(Items.record_wait);
            final int k = i + this.rand.nextInt(j - i + 1);
            this.dropItem(Item.getItemById(k), 1);
        }
    }
    
    public boolean attackEntityAsMob(final Entity p_70652_1_) {
        if (this.shouldMelee) {
            float f = (float)this.getEntityAttribute(SharedMonsterAttributes.attackDamage).getAttributeValue();
            int i = 0;
            if (p_70652_1_ instanceof EntityLivingBase) {
                f += EnchantmentHelper.getEnchantmentModifierLiving(this, (EntityLivingBase)p_70652_1_);
                i += EnchantmentHelper.getKnockbackModifier(this, (EntityLivingBase)p_70652_1_);
            }
            boolean flag = p_70652_1_.attackEntityFrom(DamageSource.causeMobDamage(this), f);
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
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public float getCreeperFlashIntensity(final float p_70831_1_) {
        return (this.lastActiveTime + (this.timeSinceIgnited - this.lastActiveTime) * p_70831_1_) / (this.fuseTime - 2);
    }
    
    protected void dropFewItems(final boolean p_70628_1_, final int p_70628_2_) {
        super.dropFewItems(p_70628_1_, p_70628_2_);
        for (int j = this.rand.nextInt(3 + p_70628_2_), k = 0; k < j; ++k) {
            this.entityDropItem(new ItemStack(Blocks.leaves, 1, this.rand.nextInt(3)), 0.0f);
        }
        if (this.rand.nextInt(60) == 0 || this.rand.nextInt(1 + p_70628_2_) > 0) {
            this.entityDropItem(new ItemStack(Blocks.tnt), 0.0f);
        }
        IMinion.minionLoot(this, this, this.worldObj, this.rand, p_70628_2_);
    }
    
    protected void dropRareDrop(final int p_70600_1_) {
        this.entityDropItem(new ItemStack(Items.skull, 1, 4), 0.0f);
    }
    
    public void onStruckByLightning(final EntityLightningBolt lightningBolt) {
        this.dataWatcher.updateObject(17, (byte)1);
    }
    
    protected boolean interact(final EntityPlayer player) {
        final ItemStack itemstack = player.inventory.getCurrentItem();
        if (itemstack != null && itemstack.getItem() == Items.flint_and_steel) {
            this.worldObj.playSoundEffect(this.posX + 0.5, this.posY + 0.5, this.posZ + 0.5, "fire.ignite", 1.0f, this.rand.nextFloat() * 0.4f + 0.8f);
            player.swingItem();
            if (!this.worldObj.isRemote) {
                this.func_146079_cb();
                itemstack.damageItem(1, player);
                return true;
            }
        }
        return super.interact(player);
    }
    
    public void explode() {
        if (!this.worldObj.isRemote) {
            final float f = this.getPowered() ? ((float)(this.explosionRadius * 2)) : ((float)this.explosionRadius);
            final boolean flag = this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing");
            if (TheTitans.isHeraldLevel(this.getMinionType())) {
                this.playSound(this.getDeathSound(), this.getSoundVolume(), this.getSoundPitch());
                final Vec3 vec3 = Vec3.createVectorHelper(this.posX, this.posY, this.posZ);
                if (!this.worldObj.loadedEntityList.isEmpty()) {
                    for (int i = 0; i < this.worldObj.loadedEntityList.size(); ++i) {
                        final Entity entity = (Entity) this.worldObj.loadedEntityList.get(i);
                        if (entity instanceof EntityLivingBase && entity.isEntityAlive() && this.canAttackClass(entity.getClass())) {
                            if (this.getDistanceToEntity(entity) <= f) {
                                if (entity instanceof EntityZombieTitan && ((EntityZombieTitan)entity).getTitanVariant() == 0) {
                                    ((EntityZombieTitan)entity).setTitanVariant(3);
                                }
                                if (entity instanceof EntityCreeperTitan) {
                                    ((EntityCreeperTitan)entity).heal(f);
                                }
                                final double d5 = entity.posX - vec3.xCoord;
                                final double d6 = entity.posY + entity.getEyeHeight() - vec3.yCoord;
                                final double d7 = entity.posZ - vec3.zCoord;
                                final double d8 = MathHelper.sqrt_double(d5 * d5 + d6 * d6 + d7 * d7);
                                final double d9 = this.worldObj.getBlockDensity(vec3, entity.boundingBox);
                                final double d10 = (1.0 - this.getDistanceToEntity(entity)) * d9;
                                final double d11 = EnchantmentProtection.func_92092_a(entity, d10);
                                entity.attackEntityFrom(DamageSourceExtra.causeCreeperTitanExplosionDamage(this), (float)(int)((d10 * d10 + d10) / 2.0 * 8.0 * f + 1.0));
                                entity.motionX += d5 * d11;
                                entity.motionY += d6 * d11;
                                entity.motionZ += d7 * d11;
                            }
                            if (this.getDistanceToEntity(entity) <= f * 4.0f && (!(entity instanceof EntityPlayer) || !((EntityPlayer) entity).capabilities.disableDamage)) {
                                ((EntityLivingBase)entity).addPotionEffect(new PotionEffect(ClientProxy.creeperTitanRadiation.id, 30000, 1));
                                if (this.getPowered()) {
                                    ((EntityLivingBase)entity).addPotionEffect(new PotionEffect(ClientProxy.electricJudgment.id, 30000, 3));
                                }
                            }
                        }
                    }
                }
                this.worldObj.createExplosion(this, this.posX, this.posY, this.posZ, 200.0f, flag);
                this.playSound("thetitans:titanland", 10000.0f, 1.0f);
                this.playSound("thetitans:titanCreeperExplosion", (float)this.explosionRadius, 1.0f);
            }
            else {
                this.worldObj.createExplosion(this, this.posX, this.posY, this.posZ, (f > 200.0f) ? 200.0f : f, flag);
            }
            this.setDead();
        }
        this.playSound("thetitans:funnyExplosion", (float)this.explosionRadius, 1.0f - this.getMinionTypeInt() * 0.05f);
    }
    
    public boolean isAIEnabled() {
        return true;
    }
    
    public void setCreeperState(final int p_70829_1_) {
        if (!this.shouldMelee || this.func_146078_ca()) {
            super.setCreeperState(p_70829_1_);
        }
        else {
            super.setCreeperState(-1);
        }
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
            IMinion.healAlly(this, this.entityToHeal, 32.0);
        }
        if (this.getMinionTypeInt() >= 2) {
            IMinion.superJump(this, this.getAttackTarget());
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
            --this.heightOffsetUpdateTime;
            if (this.heightOffsetUpdateTime <= 0) {
                this.heightOffsetUpdateTime = 100 + this.rand.nextInt(300);
                this.heightOffset = this.height + (float)this.rand.nextGaussian() * 3.0f;
                this.attackPattern = 0;
            }
            IMinion.heraldOnUpdate(this, this.worldObj, this.rand, this.attackPattern == 0, this.heightOffset, 0.8);
        }
        if (this.getAttackTarget() != null) {
            final double d0 = this.getDistanceToEntity(this.getAttackTarget());
            if (d0 < this.width && this.canEntityBeSeen(this.getAttackTarget()) && this.isEntityAlive() && this.ticksExisted % 20 == 0) {
                this.attackEntityAsMob(this.getAttackTarget());
            }
            if (d0 < 2.0 && this.isSelfSacrificing && !TheTitans.isHeraldLevel(this.getMinionType())) {
                this.explode();
            }
        }
    }
    
    public boolean attackEntityFrom(final DamageSource source, final float amount) {
        if (source.getDamageType().equals("nuclearBlast")) {
            return false;
        }
        if ((source.isFireDamage() && !this.isImmuneToFire) || source.isExplosion()) {
            this.func_146079_cb();
            this.timeSinceIgnited = this.rand.nextInt(30);
        }
        if ((source == DamageSource.lava && !this.isImmuneToFire) || source.getDamageType().equals("radiation")) {
            this.explode();
        }
        if (this.isEntityInvulnerable() || this.isFriendly(source.getEntity()) || (TheTitans.isHeraldLevel(this.getMinionType()) && source == DamageSourceExtra.radiation)) {
            return false;
        }
        if (source.getEntity() != null) {
            if (IMinion.dodge(this, this.worldObj, this.rand)) {
                return false;
            }
            final Entity entity = source.getEntity();
            if (entity instanceof EntityLivingBase) {
                IMinion.callAllies(this, (EntityLivingBase)entity, this.getEntityAttribute(SharedMonsterAttributes.followRange).getBaseValue());
            }
        }
        return super.attackEntityFrom(source, amount);
    }
    
    public void setAttackTarget(final EntityLivingBase target) {
        if (target != null && this.getAttackTarget() == null) {
            this.randomSoundDelay = this.rand.nextInt(40);
        }
        super.setAttackTarget(target);
    }
    
    @SideOnly(Side.CLIENT)
    public int getBrightnessForRender(final float p_70070_1_) {
        return this.getPowered() ? 15728880 : super.getBrightnessForRender(p_70070_1_);
    }
    
    public float getBrightness(final float p_70013_1_) {
        return this.getPowered() ? 1.0f : super.getBrightness(p_70013_1_);
    }
    
    public void attackEntityWithRangedAttack(final EntityLivingBase p_82196_1_, final float p_82196_2_) {
        this.swingItem();
        if (this.getDistanceSqToEntity(p_82196_1_) < p_82196_1_.width * p_82196_1_.width + 36.0) {
            this.attackEntityAsMob(p_82196_1_);
        }
        else {
            switch (this.rand.nextInt(5)) {
                case 0: {
                    final EntityArrow entityarrow = new EntityArrow(this.worldObj, this, p_82196_1_, 1.6f, 1.0f);
                    entityarrow.setIsCritical(true);
                    entityarrow.setDamage(p_82196_2_ * 2.0f + this.rand.nextGaussian() * 0.25 + this.worldObj.difficultySetting.getDifficultyId() * 0.11f);
                    this.playSound("random.bow", 1.0f, 1.0f / (this.getRNG().nextFloat() * 0.4f + 0.8f));
                    this.worldObj.spawnEntityInWorld(entityarrow);
                    break;
                }
                case 1: {
                    final EntityPotion entitypotion = new EntityPotion(this.worldObj, this, 32732);
                    if (p_82196_1_.isEntityUndead()) {
                        entitypotion.setPotionDamage(32725);
                    }
                    final double d0 = p_82196_1_.posY + 0.5;
                    entitypotion.rotationPitch += 20.0f;
                    final double d2 = p_82196_1_.posX + p_82196_1_.motionX - this.posX;
                    final double d3 = d0 - this.posY;
                    final double d4 = p_82196_1_.posZ + p_82196_1_.motionZ - this.posZ;
                    final float f1 = MathHelper.sqrt_double(d2 * d2 + d4 * d4);
                    entitypotion.setThrowableHeading(d2, d3 + f1 * 0.2f, d4, 1.6f, f1 / 20.0f);
                    this.worldObj.spawnEntityInWorld(entitypotion);
                    break;
                }
                case 2: {
                    final double d5 = this.getDistanceSqToEntity(p_82196_1_);
                    final double d6 = p_82196_1_.posX - this.posX;
                    final double d7 = p_82196_1_.boundingBox.minY + p_82196_1_.height / 2.0f - (this.posY + p_82196_1_.height / 2.0f);
                    final double d8 = p_82196_1_.posZ - this.posZ;
                    final float f2 = MathHelper.sqrt_float(MathHelper.sqrt_double(d5)) * 0.1f;
                    this.worldObj.playAuxSFXAtEntity(null, 1009, (int)this.posX, (int)this.posY, (int)this.posZ, 0);
                    final EntitySmallFireball entitysmallfireball = new EntitySmallFireball(this.worldObj, this, d6 + this.getRNG().nextGaussian() * f2, d7, d8 + this.getRNG().nextGaussian() * f2);
                    entitysmallfireball.posY = this.posY + 1.6;
                    this.worldObj.spawnEntityInWorld(entitysmallfireball);
                    break;
                }
                case 3: {
                    this.worldObj.newExplosion(this, p_82196_1_.posX, p_82196_1_.posY, p_82196_1_.posZ, p_82196_1_.width, false, false);
                    p_82196_1_.attackEntityFrom(DamageSourceExtra.lightningBolt, 49.0f);
                    this.worldObj.addWeatherEffect(new EntityLightningBolt(this.worldObj, p_82196_1_.posX, p_82196_1_.posY, p_82196_1_.posZ));
                    break;
                }
                case 4: {
                    if (!this.worldObj.isRemote) {
                        final EntityTNTPrimed entitytntprimed = new EntityTNTPrimed(this.worldObj, p_82196_1_.posX + 0.5, p_82196_1_.posY + 20.0, p_82196_1_.posZ + 0.5, this);
                        this.worldObj.spawnEntityInWorld(entitytntprimed);
                        this.playSound("game.tnt.primed", 1.0f, 1.0f);
                        entitytntprimed.fuse = 80;
                        break;
                    }
                    break;
                }
            }
        }
    }
    
    protected void updateAITasks() {
        if (this.randomSoundDelay > 0 && --this.randomSoundDelay == 0) {
            this.playSound(this.getHurtSound(), this.getSoundVolume(), this.getSoundPitch() + 0.25f);
        }
        if (this.getAttackTarget() != null && this.worldObj.rand.nextInt(5) == 1) {
            final EntityLivingBase e = this.getAttackTarget();
            if (e != null && this.getDistanceToEntity(e) < this.width + e.width && (this.worldObj.rand.nextInt(3) == 0 || this.worldObj.rand.nextInt(2) == 1)) {
                this.attackEntityAsMob(e);
            }
        }
        if (this.isCollidedHorizontally && this.master != null) {
            this.motionY = 0.2;
        }
        if (this.getAttackTarget() != null && !this.getAttackTarget().isEntityAlive()) {
            this.setAttackTarget(null);
        }
        if (this.master != null) {
            if (this.getDistanceSqToEntity(this.master) > 2304.0) {
                this.getMoveHelper().setMoveTo(this.master.posX, this.master.posY, this.master.posZ, 2.0);
            }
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
                    if (entity != null && entity instanceof EntityCreeperTitan) {
                        this.master = (EntityLiving) entity;
                    }
                }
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
    
    public EntityLiving getMaster() {
        return this.master;
    }
    
    public void setMaster(final EntityLiving entity) {
        this.master = entity;
    }
    
    public boolean isFriendly(final Entity entity) {
        return !TheTitans.isApril1st(this.worldObj) && entity != null && TheTitans.isSameFaction(this, entity);
    }
    
    public static class EntityAIFindEntityNearestInjuredAlly extends EntityAIBase
    {
        private final EntityCreeperMinion field_179434_b;
        private EntityLivingBase field_179433_e;
        
        public EntityAIFindEntityNearestInjuredAlly(final EntityCreeperMinion entityCaveSpiderPriest) {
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
            final List<?> list = this.field_179434_b.worldObj.getEntitiesWithinAABB(EntityCreeperMinion.class, this.field_179434_b.boundingBox.expand(d0, d0, d0));
            if (list.isEmpty()) {
                return false;
            }
            for (Object o : list) {
                final EntityCreeperMinion entity = (EntityCreeperMinion) o;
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
            if (entitylivingbase.getHealth() > entitylivingbase.getMaxHealth()) {
                return false;
            }
            final double d0 = this.func_179431_f();
            return this.field_179434_b.getDistanceSqToEntity(entitylivingbase) <= d0 * d0;
        }
        
        public void startExecuting() {
            this.field_179434_b.entityToHeal = (EntityLiving)this.field_179433_e;
            super.resetTask();
        }
        
        public void resetTask() {
            this.field_179434_b.entityToHeal = null;
            this.field_179433_e = null;
            super.resetTask();
        }
        
        public void updateTask() {
            if (this.field_179434_b.entityToHeal != null && this.field_179434_b.getDistanceToEntity(this.field_179434_b.entityToHeal) > 16.0) {
                this.field_179434_b.getNavigator().tryMoveToEntityLiving(this.field_179434_b.entityToHeal, 1.0);
                this.field_179434_b.getLookHelper().setLookPositionWithEntity(this.field_179434_b.entityToHeal, 10.0f, (float)this.field_179434_b.getVerticalFaceSpeed());
            }
        }
        
        protected double func_179431_f() {
            return 32.0;
        }
    }
}
