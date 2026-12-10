// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan;

import net.minecraft.theTitans.init.TitansAchievments;
import net.minecraft.stats.StatBase;
import net.minecraft.util.DamageSource;
import net.minecraftforge.common.ForgeHooks;
import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.misc.EntityItemBomb;
import net.minecraft.entity.misc.EntityXPBomb;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.entity.player.EntityPlayer;
import java.util.List;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.Potion;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.util.MathHelper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.monster.EntityMagmaCube;
import net.minecraft.entity.Entity;
import net.minecraft.entity.deity.IDeity;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.titan.ai.EntityAINearestTargetTitan;
import net.minecraft.world.World;

public class EntitySlimeTitan extends EntityTitan
{
    public float squishAmount;
    public float squishFactor;
    public float prevSquishFactor;
    private boolean field_175452_bi;
    private int slimeJumpDelay;
    public boolean doubleJumped;
    
    public EntitySlimeTitan(final World worldIn) {
        super(worldIn);
        this.setSize(this.getAreaMP(0.5f) * this.getSlimeSize(), this.getAreaMP(0.5f) * this.getSlimeSize());
        this.slimeJumpDelay = 0;
        this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityIronGolemTitan.class, 0, false));
        this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntitySnowGolemTitan.class, 0, false));
    }
    
    @Override
    protected void onHitboxUpdate() {
        if (this.ticksExisted % 5 == 0) {
            this.destroyBlocksInAABB(this.boundingBox.offset(this.motionX, (this.motionY > 0.0) ? this.motionY : 0.0, this.motionZ));
            this.doAreaAttack(this, null, this.getSlimeSize(), this.getSlimeSize() * 0.25f, (float)this.getAttackStrength(), (int)(this.getSlimeSize() * 0.5f), 0.0f, 0.0f, 0.0f, false);
        }
        super.onHitboxUpdate();
    }
    
    @Override
    public double getHealthValue() {
        return super.getHealthValue() * (this.getSlimeSize() * this.getSlimeSize());
    }
    
    @Override
    public int getNameColor() {
        return 12632256;
    }
    
    @Override
    public EnumTitanStatus getTitanStatus() {
        return EnumTitanStatus.PRIMITIVE;
    }
    
    @Override
    public boolean canAttack() {
        return true;
    }
    
    @Override
    protected void applyEntityAI() {
        this.targetTasks.addTask(1, new EntityAIHurtByTarget(this, true));
        if (TheTitans.TitansFFAMode) {
            this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IDeity.SlimeTitanSorter));
        }
        else {
            this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IDeity.SearchForAThingToKill));
        }
    }
    
    @Override
    protected void updateAITasks() {
        super.updateAITasks();
        final EntityLivingBase entity = this.getAttackTarget();
        if (this.onGround && this.slimeJumpDelay-- <= 0) {
            this.slimeJumpDelay = this.getJumpDelay();
            if (entity != null) {
                this.slimeJumpDelay /= 3;
                this.getLookHelper().setLookPositionWithEntity(entity, 180.0f, 60.0f);
            }
            this.jump();
            if (this.makesSoundOnJump()) {
                this.playSound(this.getJumpSound(), this.getSoundVolume(), ((this.rand.nextFloat() - this.rand.nextFloat()) * 0.2f + 1.0f) * 0.8f);
            }
            this.moveForward = (float)(4 * this.getSlimeSize());
            this.moveEntityWithHeading(this.moveStrafing, this.moveForward);
        }
        else {
            this.isJumping = false;
            if (this.onGround) {
                final float n = 0.0f;
                this.moveForward = n;
                this.moveStrafing = n;
            }
        }
    }
    
    public boolean canAttackClass(final Class p_70686_1_) {
        return (p_70686_1_ == EntityMagmaCube.class || p_70686_1_ != EntitySlime.class) && (p_70686_1_ == EntityMagmaCubeTitan.class || p_70686_1_ != EntitySlimeTitan.class);
    }
    
    @Override
    public boolean hasNoSoul() {
        return true;
    }
    
    @Override
    public boolean getCanSpawnHere() {
        return this.rand.nextInt(20) == 0 && this.worldObj.difficultySetting != EnumDifficulty.PEACEFUL;
    }
    
    @Override
    public int getMinionSpawnRate() {
        return TheTitans.SlimeTitanMinionSpawnrate;
    }
    
    @Override
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(16, (byte)1);
    }
    
    protected void setSlimeSize(final int p_70799_1_) {
        this.dataWatcher.updateObject(16, (byte)p_70799_1_);
        this.setSize(this.getAreaMP(0.5f) * p_70799_1_, this.getAreaMP(0.5f) * p_70799_1_);
        this.setPosition(this.posX, this.posY, this.posZ);
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.5f + 0.1f * p_70799_1_);
        if (this instanceof EntityMagmaCubeTitan) {
            this.experienceValue = p_70799_1_ * 3000;
        }
        else {
            this.experienceValue = p_70799_1_ * 1000;
        }
    }
    
    @Override
    public int getParticleCount() {
        return 4;
    }
    
    @Override
    public String getParticles() {
        return this.func_180487_n();
    }
    
    public int getSlimeSize() {
        return this.dataWatcher.getWatchableObjectByte(16);
    }
    
    @Override
    public void writeEntityToNBT(final NBTTagCompound tagCompound) {
        super.writeEntityToNBT(tagCompound);
        tagCompound.setInteger("Size", this.getSlimeSize() - 1);
        tagCompound.setBoolean("wasOnGround", this.field_175452_bi);
    }
    
    @Override
    public void readEntityFromNBT(final NBTTagCompound tagCompund) {
        super.readEntityFromNBT(tagCompund);
        int i = tagCompund.getInteger("Size");
        if (i < 0) {
            i = 0;
        }
        this.setSlimeSize(i + 1);
        this.field_175452_bi = tagCompund.getBoolean("wasOnGround");
    }
    
    protected String func_180487_n() {
        return "slime";
    }
    
    protected String getJumpSound() {
        return "mob.slime.big";
    }
    
    protected String getSlimeParticle() {
        return "slime";
    }
    
    @Override
    public void onUpdate() {
        this.squishFactor += (this.squishAmount - this.squishFactor) * 0.5f;
        this.prevSquishFactor = this.squishFactor;
        final boolean flag = this.onGround;
        super.onUpdate();
        this.setMood(-5);
        if (this.onGround && !flag) {
            for (int i = this.getSlimeSize(), j = 0; j < i * 32; ++j) {
                final float f = this.rand.nextFloat() * 3.1415927f * 2.0f;
                final float f2 = this.rand.nextFloat() * 8.0f + 8.0f;
                final float f3 = MathHelper.sin(f) * i * 0.5f * f2;
                final float f4 = MathHelper.cos(f) * i * 0.5f * f2;
                this.worldObj.spawnParticle(this.getSlimeParticle(), this.posX + f3, this.boundingBox.minY, this.posZ + f4, 0.0, 0.0, 0.0);
            }
            if (this.makesSoundOnLand()) {
                this.playSound(this.getJumpSound(), this.getSoundVolume(), ((this.rand.nextFloat() - this.rand.nextFloat()) * 0.2f + 1.0f) / 0.8f);
            }
            this.squishAmount = -0.5f;
        }
        else if (!this.onGround && flag) {
            this.squishAmount = 1.0f;
        }
        this.alterSquishAmount();
    }
    
    @Override
    public boolean shouldMove() {
        return false;
    }
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        this.renderYawOffset = this.rotationYaw;
        if (!this.isEntityAlive()) {
            if (this instanceof EntityMagmaCubeTitan) {
                this.squishAmount = 1.0f;
            }
            else {
                this.squishAmount = -0.5f;
            }
        }
        this.meleeTitan = true;
        if (!this.getWaiting()) {
            if (this.createProtoInstance() instanceof EntityMagmaCube) {
                this.jumpMovementFactor = 0.75f;
                final List<?> list1 = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(128.0, 128.0, 128.0));
                if (list1 != null && !list1.isEmpty()) {
                    for (Object o : list1) {
                        final Entity entity = (Entity) o;
                        if (entity != null && entity instanceof EntityMagmaCube && this.getAttackTarget() != null) {
                            ((EntityMagmaCube) entity).faceEntity(this.getAttackTarget(), 180.0f, 180.0f);
                            if (entity.onGround || entity.isInWater() || entity.handleLavaMovement()) {
                                entity.motionY = 0.6f + ((EntityMagmaCube) entity).getSlimeSize() * 0.1f;
                            }
                            ((EntityMagmaCube) entity).setMoveForward(2.0f);
                        }
                    }
                }
            }
            else {
                this.jumpMovementFactor = 0.5f;
                final List<?> list1 = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(128.0, 128.0, 128.0));
                if (list1 != null && !list1.isEmpty()) {
                    for (Object o : list1) {
                        final Entity entity = (Entity) o;
                        if (entity != null && entity instanceof EntitySlime && !(entity instanceof EntityMagmaCube) && this.getAttackTarget() != null) {
                            ((EntitySlime) entity).faceEntity(this.getAttackTarget(), 180.0f, 180.0f);
                            if (entity.onGround || entity.isInWater() || entity.handleLavaMovement()) {
                                entity.motionY = 0.5;
                            }
                            ((EntitySlime) entity).setMoveForward(2.0f);
                        }
                    }
                }
            }
        }
        if (this.getAttackTarget() != null) {
            this.faceEntity(this.getAttackTarget(), 180.0f, 40.0f);
        }
        if ((this.getAttackTarget() == null && this.doubleJumped) || this.onGround) {
            this.doubleJumped = false;
        }
        if (this.getAttackTarget() != null && !this.doubleJumped && this.rand.nextInt(100) == 0 && !this.onGround) {
            this.squishAmount = 2.0f;
            this.jump();
            this.doubleJumped = true;
            this.playSound(this.getJumpSound(), this.getSoundVolume(), ((this.getRNG().nextFloat() - this.getRNG().nextFloat()) * 0.2f + 1.0f) * 0.8f);
        }
        if (this.rand.nextInt(this.getMinionSpawnRate()) == 0 && this.getHealth() > 0.0f && !this.worldObj.isRemote) {
            final EntitySlime entitychicken = this.createProtoInstance();
            entitychicken.onSpawnWithEgg(null);
            this.worldObj.spawnEntityInWorld(entitychicken);
            entitychicken.addPotionEffect(new PotionEffect(Potion.resistance.id, 40, 4, false));
            entitychicken.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, 0.0f);
        }
    }
    
    protected void alterSquishAmount() {
        this.squishAmount *= 0.85f;
    }
    
    protected int getJumpDelay() {
        return this.rand.nextInt(40) + 20;
    }
    
    protected EntitySlimeTitan createInstance() {
        return new EntitySlimeTitan(this.worldObj);
    }
    
    protected EntitySlime createProtoInstance() {
        return new EntitySlime(this.worldObj);
    }
    
    public void func_145781_i(final int p_145781_1_) {
        if (p_145781_1_ == 16) {
            final int j = this.getSlimeSize();
            this.setSize(this.getAreaMP(0.5f) * j, this.getAreaMP(0.5f) * j);
        }
        super.func_145781_i(p_145781_1_);
    }
    
    @Override
    public void applyEntityCollision(final Entity entityIn) {
        if (entityIn instanceof EntityTitan) {
            super.applyEntityCollision(entityIn);
        }
        if (this.canAttackClass(entityIn.getClass())) {
            this.getSlimeSize();
            if (this.ticksExisted % 5 == 0 && this.isEntityAlive()) {
                final float f = (float)this.getAttackValue(this.getSlimeSize());
                final int i1 = this.getKnockbackAmount();
                final float rotationYawHead = this.rotationYawHead;
                this.rotationYaw = rotationYawHead;
                this.renderYawOffset = rotationYawHead;
                this.attackChoosenEntity(entityIn, f, i1);
                if (!entityIn.isEntityAlive() && !(entityIn instanceof EntityTitan)) {
                    this.playSound("mob.slime.attack", 100.0f, 0.5f);
                    if (entityIn instanceof EntityLivingBase) {
                        this.heal(((EntityLivingBase)entityIn).getMaxHealth());
                    }
                    entityIn.isDead = true;
                    if (!this.worldObj.isRemote) {
                        final EntitySlime entitychicken = this.createProtoInstance();
                        entitychicken.onSpawnWithEgg(null);
                        entitychicken.addPotionEffect(new PotionEffect(Potion.resistance.id, 100, 4, false));
                        entitychicken.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, 0.0f);
                        this.worldObj.spawnEntityInWorld(entitychicken);
                    }
                }
            }
        }
    }
    
    public void onCollideWithPlayer(final EntityPlayer entityIn) {
        this.func_175451_e(entityIn);
    }
    
    protected void func_175451_e(final EntityLivingBase p_175451_1_) {
    }
    
    public float getEyeHeight() {
        return 0.625f * this.height;
    }
    
    protected int getAttackStrength() {
        return this.getSlimeSize() * 10;
    }
    
    @Override
    protected String getHurtSound() {
        return "mob.slime.big";
    }
    
    @Override
    protected String getDeathSound() {
        return "mob.slime.big";
    }
    
    protected Item getDropItem() {
        return Items.slime_ball;
    }
    
    protected void dropFewItems(final boolean p_70628_1_, final int p_70628_2_) {
        if (this.deathTicks > 0) {
            for (int x = 0; x < this.getSlimeSize(); ++x) {
                final EntityXPBomb entitylargefireball = new EntityXPBomb(this.worldObj, this.posX, this.posY + 4.0, this.posZ);
                entitylargefireball.setPosition(this.posX, this.posY + 4.0, this.posZ);
                entitylargefireball.motionY += 0.5;
                entitylargefireball.setXPCount((this instanceof EntityMagmaCubeTitan) ? 2000 : 1000);
                this.worldObj.spawnEntityInWorld(entitylargefireball);
            }
            if (this.getSlimeSize() <= 1) {
                for (int x = 0; x < 2; ++x) {
                    final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                    itembomb.setEntityItemStack(new ItemStack(this.getDropItem()));
                    itembomb.setItemCount(32 + this.rand.nextInt(32 + p_70628_2_) + p_70628_2_);
                    this.worldObj.spawnEntityInWorld(itembomb);
                }
                for (int x = 0; x < 1; ++x) {
                    final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                    itembomb.setEntityItemStack(new ItemStack(Items.coal));
                    itembomb.setItemCount(8 + this.rand.nextInt(8 + p_70628_2_) + p_70628_2_);
                    this.worldObj.spawnEntityInWorld(itembomb);
                }
                for (int x = 0; x < 1; ++x) {
                    final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                    itembomb.setEntityItemStack(new ItemStack(Items.emerald));
                    itembomb.setItemCount(2 + this.rand.nextInt(4 + p_70628_2_) + p_70628_2_);
                    this.worldObj.spawnEntityInWorld(itembomb);
                }
                for (int x = 0; x < 1; ++x) {
                    final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                    itembomb.setEntityItemStack(new ItemStack(Items.diamond));
                    itembomb.setItemCount(2 + this.rand.nextInt(4 + p_70628_2_) + p_70628_2_);
                    this.worldObj.spawnEntityInWorld(itembomb);
                }
                if (this.rand.nextInt(2) == 0 || this.rand.nextInt(1 + p_70628_2_) > 0) {
                    for (int x = 0; x < 1; ++x) {
                        final EntityItemBomb itembomb = new EntityItemBomb(this.worldObj, this.posX, this.posY + 6.0, this.posZ);
                        itembomb.setEntityItemStack(new ItemStack(TitanItems.harcadiumWaflet));
                        itembomb.setItemCount(1 + this.rand.nextInt(1 + p_70628_2_) + p_70628_2_);
                        this.worldObj.spawnEntityInWorld(itembomb);
                    }
                }
            }
        }
    }
    
    @Override
    protected boolean isValidLightLevel() {
        return true;
    }
    
    public int getVerticalFaceSpeed() {
        return 30;
    }
    
    protected boolean makesSoundOnJump() {
        return true;
    }
    
    protected boolean makesSoundOnLand() {
        return true;
    }
    
    @Override
    protected void jump() {
        this.motionY = 1.5 + this.getSlimeSize() * 0.2f;
        this.isAirBorne = true;
        if (this.getAttackTarget() != null) {
            final double d01 = this.getAttackTarget().posX - this.posX;
            final double d2 = this.getAttackTarget().posZ - this.posZ;
            final float f21 = MathHelper.sqrt_double(d01 * d01 + d2 * d2);
            final double hor = 1.5 + this.getSlimeSize() * 0.25f;
            this.motionX = d01 / f21 * hor * hor + this.motionX * hor;
            this.motionZ = d2 / f21 * hor * hor + this.motionZ * hor;
        }
    }
    
    @Override
    protected void fall(float p_70069_1_) {
        this.onGround = true;
        this.isAirBorne = false;
        if (!this.worldObj.isRemote && this.rand.nextInt(5) == 0 && this.getAttackTarget() == null) {
            final float renderYawOffset = this.rand.nextFloat() * 360.0f;
            this.rotationYawHead = renderYawOffset;
            this.rotationYaw = renderYawOffset;
            this.renderYawOffset = renderYawOffset;
        }
        p_70069_1_ = ForgeHooks.onLivingFall(this, p_70069_1_);
        if (p_70069_1_ <= 0.0f) {
            return;
        }
        final PotionEffect potioneffect = this.getActivePotionEffect(Potion.jump);
        final float f1 = (potioneffect != null) ? ((float)(potioneffect.getAmplifier() + 1)) : 0.0f;
        final int i = MathHelper.ceiling_float_int(p_70069_1_ - 12.0f - f1);
        if (i > 0) {
            this.shakeNearbyPlayerCameras(50.0);
            this.playSound("thetitans:titanSlam", 5.0f * this.getSlimeSize(), 2.0f - (float) this.getSlimeSize() / 4);
            this.playSound("mob.slime.big", 5.0f * this.getSlimeSize(), 2.0f - (float) this.getSlimeSize() / 8);
            this.doAreaAttack(this, null, 50.0, this.getSlimeSize() * 0.5f, (float)this.getAttackStrength(), this.getSlimeSize(), 0.0f, 0.2f, 0.2f, false);
            final List<?> list11 = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(6.0 * this.getSlimeSize(), 6.0 * this.getSlimeSize(), 6.0 * this.getSlimeSize()));
            if (list11 != null && !list11.isEmpty()) {
                for (Object o : list11) {
                    final Entity entity = (Entity) o;
                    if (entity instanceof EntityLivingBase && this.canAttackClass(entity.getClass()) && this.getDistanceToEntity(entity) <= this.getMeleeRange()) {
                        final float f2 = (float) this.getAttackValue(this.getSlimeSize());
                        final int i3 = this.getKnockbackAmount();
                        this.attackChoosenEntity(entity, f2, i3);
                        final double d0 = this.boundingBox.minX + this.boundingBox.maxX;
                        final double d2 = this.boundingBox.minZ + this.boundingBox.maxZ;
                        final double d3 = entity.posX - d0;
                        final double d4 = entity.posZ - d2;
                        final double d5 = d3 * d3 + d4 * d4;
                        if (this.doubleJumped) {
                            entity.addVelocity(d3 / d5 * 16.0, 2.0, d4 / d5 * 16.0);
                        } else {
                            entity.addVelocity(d3 / d5 * 8.0, 1.0, d4 / d5 * 8.0);
                        }
                    }
                }
            }
        }
    }
    
    @Override
    public boolean attackEntityFrom(final DamageSource source, final float amount) {
        if (!this.worldObj.isRemote) {
            final EntitySlime entitychicken = this.createProtoInstance();
            entitychicken.onSpawnWithEgg(null);
            entitychicken.addPotionEffect(new PotionEffect(Potion.resistance.id, 100, 4, false));
            entitychicken.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, 0.0f);
            this.worldObj.spawnEntityInWorld(entitychicken);
        }
        if (this.isEntityInvulnerable()) {
            return false;
        }
        Label_0126: {
            if (this instanceof EntityMagmaCubeTitan) {
                if (!(source.getEntity() instanceof EntityMagmaCubeTitan)) {
                    break Label_0126;
                }
            }
            else if (!(source.getEntity() instanceof EntitySlimeTitan) || source.getEntity() instanceof EntityMagmaCubeTitan) {
                break Label_0126;
            }
            return false;
        }
        final Entity entity = source.getEntity();
        if (entity instanceof EntityLivingBase && !this.isEntityInvulnerable() && amount > 25.0f) {
            final List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(100.0, 100.0, 100.0));
            for (Object o : list) {
                final Entity entity2 = (Entity) o;
                Label_0267:
                {
                    if (this instanceof EntityMagmaCubeTitan) {
                        if (!(entity2 instanceof EntityMagmaCubeTitan)) {
                            break Label_0267;
                        }
                    } else if (!(entity2 instanceof EntitySlimeTitan) || entity2 instanceof EntityMagmaCubeTitan) {
                        break Label_0267;
                    }
                    final EntitySlimeTitan entitypigzombie = (EntitySlimeTitan) entity2;
                    entitypigzombie.setAttackTarget((EntityLivingBase) entity);
                    entitypigzombie.setRevengeTarget((EntityLivingBase) entity);
                }
                this.setAttackTarget((EntityLivingBase) entity);
                this.setRevengeTarget((EntityLivingBase) entity);
            }
        }
        return super.attackEntityFrom(source, amount);
    }
    
    @Override
    public IEntityLivingData onSpawnWithEgg(final IEntityLivingData p_180482_2_) {
        int i = this.rand.nextInt(3);
        if (i < 2 && this.rand.nextFloat() < 0.5f) {
            ++i;
        }
        final int j = 1 << i;
        this.setSlimeSize(j);
        return super.onSpawnWithEgg(p_180482_2_);
    }
    
    @Override
    public StatBase getAchievement() {
        if (this.createProtoInstance() instanceof EntityMagmaCube) {
            return TitansAchievments.magmacubetitan;
        }
        return TitansAchievments.slimetitan;
    }
    
    @Override
    protected void inactDeathAction() {
        this.worldObj.newExplosion(this, this.posX, this.posY + 3.0, this.posZ, 0.0f, false, false);
        if (!this.worldObj.isRemote && this.worldObj.getGameRules().getGameRuleBooleanValue("doMobLoot")) {
            this.dropFewItems(true, 0);
            this.dropEquipment(true, 0);
            this.dropRareDrop(1);
        }
        final int i = this.getSlimeSize();
        if (!this.worldObj.isRemote) {
            for (int i2 = 0; i2 < 8 * this.getSlimeSize() + this.worldObj.rand.nextInt(8 * this.getSlimeSize()); ++i2) {
                final EntitySlime entitychicken = this.createProtoInstance();
                entitychicken.onSpawnWithEgg(null);
                entitychicken.addPotionEffect(new PotionEffect(Potion.resistance.id, 100, 4, false));
                entitychicken.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, 0.0f);
                this.worldObj.spawnEntityInWorld(entitychicken);
            }
        }
        if (!this.worldObj.isRemote && i > 1) {
            for (int j = 2 + this.rand.nextInt(3), k = 0; k < j; ++k) {
                final float f = (k % 2 - 0.5f) * i / 4.0f;
                final float f2 = ((float) k / 2 - 0.5f) * i / 4.0f;
                final EntitySlimeTitan entityslime = this.createInstance();
                if (this.hasCustomNameTag()) {
                    entityslime.setCustomNameTag(this.getCustomNameTag());
                }
                if (this.isNoDespawnRequired()) {
                    entityslime.func_110163_bv();
                }
                entityslime.setSlimeSize(i / 2);
                entityslime.setLocationAndAngles(this.posX + f, this.posY + 0.5, this.posZ + f2, this.rand.nextFloat() * 360.0f, 0.0f);
                this.worldObj.spawnEntityInWorld(entityslime);
            }
        }
    }
    
    @Override
    protected double cap() {
        return super.cap();
    }
    
    @Override
    public boolean shouldCrush() {
        return true;
    }
}
