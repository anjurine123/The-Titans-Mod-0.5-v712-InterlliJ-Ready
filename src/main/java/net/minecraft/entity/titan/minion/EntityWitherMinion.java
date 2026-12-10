// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.minion;

import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.potion.PotionEffect;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import cpw.mods.fml.common.eventhandler.Event;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.stats.StatBase;
import net.minecraft.stats.AchievementList;
import net.minecraft.init.Items;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.projectile.EntityWitherSkull;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import net.minecraft.world.IBlockAccess;

import java.util.List;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTTagCompound;
import thehippomaster.MutantCreatures.MutantSkeleton;
import cpw.mods.fml.common.Loader;
import net.minecraft.entity.titan.EntitySkeletonTitan;
import net.minecraft.entity.titan.EntityTitan;
import net.minecraft.entity.titan.ai.EntityAINearestTargetTitan;
import net.minecraft.entity.deity.IDeity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIArrowAttack;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.world.World;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.IRangedAttackMob;
import net.minecraft.entity.monster.EntityMob;

public class EntityWitherMinion extends EntityMob implements IRangedAttackMob, IMinion
{
    private final float[] field_82220_d;
    private final float[] field_82221_e;
    private final float[] field_82217_f;
    private final float[] field_82218_g;
    private final int[] field_82223_h;
    private final int[] field_82224_i;
    private int blockBreakCounter;
    public EntityLiving master;
    
    public EntityWitherMinion(final World worldIn) {
        super(worldIn);
        this.field_82220_d = new float[2];
        this.field_82221_e = new float[2];
        this.field_82217_f = new float[2];
        this.field_82218_g = new float[2];
        this.field_82223_h = new int[2];
        this.field_82224_i = new int[2];
        this.func_110163_bv();
        this.setHealth(this.getMaxHealth());
        this.setSize(0.9f, 3.5f);
        this.isImmuneToFire = true;
        this.getNavigator().setCanSwim(true);
        this.tasks.addTask(0, new EntityAISwimming(this));
        this.tasks.addTask(2, new EntityAIArrowAttack(this, 1.0, 30, 100.0f));
        this.tasks.addTask(5, new EntityAIWander(this, 1.0));
        this.tasks.addTask(6, new EntityAIWatchClosest(this, EntityPlayer.class, 8.0f));
        this.tasks.addTask(7, new EntityAILookIdle(this));
        this.targetTasks.addTask(1, new EntityAIHurtByTarget(this, true));
        if (TheTitans.TitansFFAMode) {
            this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IDeity.SkeletonTitanSorter));
        }
        else {
            this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IDeity.SearchForAThingToKill));
        }
        this.experienceValue = 200;
    }
    
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(17, 0);
        this.dataWatcher.addObject(18, 0);
        this.dataWatcher.addObject(19, 0);
        this.dataWatcher.addObject(20, 0);
    }
    
    public String getSummonName() {
        return "WitherMinion";
    }
    
    protected boolean canTriggerWalking() {
        return false;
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
    
    public boolean canAttackClass(final Class p_70686_1_) {
        if ((p_70686_1_ != EntitySkeletonMinion.class && p_70686_1_ != EntitySkeletonTitan.class && p_70686_1_ != EntityWitherMinion.class))
            return true;
        Loader.isModLoaded("MutantCreatures");
        return false;
    }
    
    public void writeEntityToNBT(final NBTTagCompound tagCompound) {
        super.writeEntityToNBT(tagCompound);
        tagCompound.setInteger("Invul", this.getInvulTime());
    }
    
    public void readEntityFromNBT(final NBTTagCompound tagCompund) {
        super.readEntityFromNBT(tagCompund);
        this.setInvulTime(tagCompund.getInteger("Invul"));
    }
    
    protected String getLivingSound() {
        return "mob.wither.idle";
    }
    
    protected String getHurtSound() {
        return "mob.wither.hurt";
    }
    
    protected String getDeathSound() {
        return "mob.wither.death";
    }
    
    public void onLivingUpdate() {
        this.stepHeight = 1.5f;
        if (this.isEntityAlive() && this.master == null) {
            final float f = 256.0f;
            final List<? extends EntitySkeletonTitan> list = this.worldObj.getEntitiesWithinAABB(EntitySkeletonTitan.class, this.boundingBox.expand(f, f, f));
            EntitySkeletonTitan entityendercrystal = null;
            double d0 = Double.MAX_VALUE;
            for (final EntitySkeletonTitan entityendercrystal2 : list) {
                final double d2 = entityendercrystal2.getDistanceSqToEntity(this);
                if (d2 < d0 && entityendercrystal2.getSkeletonType() == 1) {
                    d0 = d2;
                    entityendercrystal = entityendercrystal2;
                }
            }
            this.master = entityendercrystal;
        }
        if (this.getAttackTarget() != null) {
            this.targetEntityId(1, this.getAttackTarget().getEntityId());
            this.targetEntityId(2, this.getAttackTarget().getEntityId());
        }
        if (!this.onGround) {
            this.motionY *= 0.5;
        }
        if (!this.worldObj.isRemote && this.getWatchedTargetId(0) > 0) {
            final Entity entity = this.worldObj.getEntityByID(this.getWatchedTargetId(0));
            if (entity != null) {
                if (this.posY < entity.posY || (!this.isArmored() && this.posY < entity.posY + entity.height + 4.0)) {
                    if (this.motionY < 0.0) {
                        this.motionY = 0.0;
                    }
                    this.motionY += 0.6 - this.motionY * 0.6;
                }
                final double d3 = entity.posX - this.posX;
                final double d4 = entity.posZ - this.posZ;
                final double d5 = d3 * d3 + d4 * d4;
                if (d5 > 9.0) {
                    final double d6 = MathHelper.sqrt_double(d5);
                    this.motionX += d3 / d6 * 0.6 - this.motionX * 0.6;
                    this.motionZ += d4 / d6 * 0.6 - this.motionZ * 0.6;
                    this.rotationYaw = (float)Math.atan2(this.motionZ, this.motionX) * 57.295776f - 90.0f;
                }
            }
        }
        super.onLivingUpdate();
        for (int i = 0; i < 2; ++i) {
            this.field_82218_g[i] = this.field_82221_e[i];
            this.field_82217_f[i] = this.field_82220_d[i];
        }
        for (int i = 0; i < 2; ++i) {
            final int j = this.getWatchedTargetId(i + 1);
            Entity entity2 = null;
            if (j > 0) {
                entity2 = this.worldObj.getEntityByID(j);
            }
            if (entity2 != null) {
                final double d4 = this.func_82214_u(i + 1);
                final double d5 = this.func_82208_v(i + 1);
                final double d6 = this.func_82213_w(i + 1);
                final double d7 = entity2.posX - d4;
                final double d8 = entity2.posY + entity2.getEyeHeight() - d5;
                final double d9 = entity2.posZ - d6;
                final double d10 = MathHelper.sqrt_double(d7 * d7 + d9 * d9);
                final float f2 = (float)(Math.atan2(d9, d7) * 180.0 / 3.141592653589793) - 90.0f;
                final float f3 = (float)(-(Math.atan2(d8, d10) * 180.0 / 3.141592653589793));
                this.field_82220_d[i] = this.func_82204_b(this.field_82220_d[i], f3, 40.0f);
                this.field_82221_e[i] = this.func_82204_b(this.field_82221_e[i], f2, 10.0f);
            }
            else {
                this.field_82221_e[i] = this.func_82204_b(this.field_82221_e[i], this.renderYawOffset, 10.0f);
            }
        }
        final boolean flag = this.isArmored();
        for (int j = 0; j < 3; ++j) {
            final double d11 = this.func_82214_u(j);
            final double d12 = this.func_82208_v(j);
            final double d13 = this.func_82213_w(j);
            this.worldObj.spawnParticle("smoke", d11 + this.rand.nextGaussian() * 0.30000001192092896, d12 + this.rand.nextGaussian() * 0.30000001192092896, d13 + this.rand.nextGaussian() * 0.30000001192092896, 0.0, 0.0, 0.0);
            if (flag && this.worldObj.rand.nextInt(4) == 0) {
                this.worldObj.spawnParticle("mobSpell", d11 + this.rand.nextGaussian() * 0.30000001192092896, d12 + this.rand.nextGaussian() * 0.30000001192092896, d13 + this.rand.nextGaussian() * 0.30000001192092896, 0.699999988079071, 0.699999988079071, 0.5);
            }
        }
        if (this.getInvulTime() > 0) {
            for (int j = 0; j < 3; ++j) {
                this.worldObj.spawnParticle("mobSpell", this.posX + this.rand.nextGaussian(), this.posY + this.rand.nextFloat() * 3.3f, this.posZ + this.rand.nextGaussian(), 0.699999988079071, 0.699999988079071, 0.8999999761581421);
            }
        }
    }
    
    protected boolean isAIEnabled() {
        return true;
    }
    
    protected void updateAITasks() {
        if (this.master != null) {
            if (this.getDistanceSqToEntity(this.master) > 10000.0) {
                this.getMoveHelper().setMoveTo(this.master.posX, this.master.posY, this.master.posZ, 2.0);
            }
            if (this.master.getAttackTarget() != null) {
                this.setAttackTarget(this.master.getAttackTarget());
            }
        }
        else {
            final List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(256.0, 256.0, 256.0));
            if (list != null && !list.isEmpty()) {
                for (Object o : list) {
                    final Entity entity = (Entity) o;
                    if (entity != null && entity instanceof EntitySkeletonTitan && ((EntitySkeletonTitan) entity).getSkeletonType() == 1) {
                        this.master = (EntityLiving) entity;
                    }
                }
            }
        }
        if (this.getInvulTime() > 0) {
            final int j = this.getInvulTime() - 1;
            if (j <= 0) {
                this.worldObj.newExplosion(this, this.posX, this.posY + this.getEyeHeight(), this.posZ, 7.0f, false, this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing"));
                this.worldObj.playBroadcastSound(1013, (int)this.posX, (int)this.posY, (int)this.posZ, 0);
            }
            this.setInvulTime(j);
            if (this.ticksExisted % 10 == 0) {
                this.heal(10.0f);
            }
        }
        else {
            super.updateAITasks();
            for (int j = 1; j < 3; ++j) {
                if (this.ticksExisted >= this.field_82223_h[j - 1]) {
                    final int i1 = this.getWatchedTargetId(j);
                    if (i1 > 0) {
                        final Entity entity = this.worldObj.getEntityByID(i1);
                        if (entity != null && entity.isEntityAlive() && this.getDistanceSqToEntity(entity) <= 10000.0 && this.canEntityBeSeen(entity)) {
                            if (entity instanceof EntityWitherMinion) {
                                this.getNavigator().tryMoveToXYZ(entity.posX + (this.rand.nextDouble() * 24.0 - 12.0), entity.posY, entity.posZ + (this.rand.nextDouble() * 24.0 - 12.0), 0.75);
                                this.getLookHelper().setLookPositionWithEntity(entity, 180.0f, 30.0f);
                            }
                            this.launchWitherSkullToEntity(j + 1, (EntityLivingBase)entity);
                            this.field_82223_h[j - 1] = this.ticksExisted + 1 + this.rand.nextInt(29);
                            this.field_82224_i[j - 1] = 0;
                        }
                        else {
                            this.targetEntityId(j, 0);
                        }
                    }
                    else {
                        final List<?> list2 = this.worldObj.getEntitiesWithinAABB(EntityLivingBase.class, this.boundingBox.expand(64.0, 100.0, 64.0));
                        int k1 = 0;
                        while (k1 < 2 && !list2.isEmpty()) {
                            final EntityLivingBase entitylivingbase = (EntityLivingBase)list2.get(this.rand.nextInt(list2.size()));
                            if (entitylivingbase != this && entitylivingbase.isEntityAlive() && this.canEntityBeSeen(entitylivingbase)) {
                                if (entitylivingbase == this.getAttackTarget()) {
                                    this.targetEntityId(j, entitylivingbase.getEntityId());
                                    break;
                                }
                                if (!(entitylivingbase instanceof EntityWitherMinion)) {
                                    break;
                                }
                                this.targetEntityId(j, entitylivingbase.getEntityId());
                                break;
                            }
                            else {
                                list2.remove(entitylivingbase);
                                ++k1;
                            }
                        }
                    }
                }
            }
            if (this.getAttackTarget() != null) {
                this.targetEntityId(0, this.getAttackTarget().getEntityId());
            }
            else {
                this.targetEntityId(0, 0);
            }
            if (this.blockBreakCounter > 0) {
                --this.blockBreakCounter;
                if (this.blockBreakCounter == 0 && this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing")) {
                    final int j = MathHelper.floor_double(this.posY);
                    final int i1 = MathHelper.floor_double(this.posX);
                    final int j2 = MathHelper.floor_double(this.posZ);
                    boolean flag = false;
                    for (int l1 = -1; l1 <= 1; ++l1) {
                        for (int i2 = -1; i2 <= 1; ++i2) {
                            for (int m = 0; m <= 3; ++m) {
                                final int j3 = i1 + l1;
                                final int k2 = j + m;
                                final int l2 = j2 + i2;
                                final Block block = this.worldObj.getBlock(j3, k2, l2);
                                if (!block.isAir(this.worldObj, j3, k2, l2) && this.canEntityDestroy(block, this.worldObj, j3, k2, l2, this)) {
                                    flag = (this.worldObj.func_147480_a(j3, k2, l2, true) || flag);
                                }
                            }
                        }
                    }
                    if (flag) {
                        this.worldObj.playAuxSFXAtEntity(null, 1012, (int)this.posX, (int)this.posY, (int)this.posZ, 0);
                    }
                }
            }
            if (this.ticksExisted % 20 == 0) {
                this.heal(1.0f);
            }
        }
    }
    
    public boolean canEntityDestroy(final Block block, final IBlockAccess world, final int x, final int y, final int z, final Entity entity) {
        return block != Blocks.bedrock && block != Blocks.end_portal && block != Blocks.end_portal_frame && block != Blocks.command_block;
    }
    
    public void func_82206_m() {
        this.setInvulTime(220);
        this.setHealth(this.getMaxHealth() / 3.0f);
    }
    
    public void setInWeb() {
    }
    
    public int getTotalArmorValue() {
        return 15;
    }
    
    private double func_82214_u(final int p_82214_1_) {
        if (p_82214_1_ <= 0) {
            return this.posX;
        }
        final float f = (this.renderYawOffset + 180 * (p_82214_1_ - 1)) / 180.0f * 3.1415927f;
        final float f2 = MathHelper.cos(f);
        return this.posX + f2 * 1.3;
    }
    
    private double func_82208_v(final int p_82208_1_) {
        return (p_82208_1_ <= 0) ? (this.posY + 3.0) : (this.posY + 2.2);
    }
    
    private double func_82213_w(final int p_82213_1_) {
        if (p_82213_1_ <= 0) {
            return this.posZ;
        }
        final float f = (this.renderYawOffset + 180 * (p_82213_1_ - 1)) / 180.0f * 3.1415927f;
        final float f2 = MathHelper.sin(f);
        return this.posZ + f2 * 1.3;
    }
    
    private float func_82204_b(final float p_82204_1_, final float p_82204_2_, final float p_82204_3_) {
        float f3 = MathHelper.wrapAngleTo180_float(p_82204_2_ - p_82204_1_);
        if (f3 > p_82204_3_) {
            f3 = p_82204_3_;
        }
        if (f3 < -p_82204_3_) {
            f3 = -p_82204_3_;
        }
        return p_82204_1_ + f3;
    }
    
    private void launchWitherSkullToEntity(final int p_82216_1_, final EntityLivingBase p_82216_2_) {
        if (p_82216_2_ instanceof EntityWitherMinion) {
            this.launchWitherSkullToCoords(p_82216_1_, p_82216_2_.posX, p_82216_2_.posY + p_82216_2_.getEyeHeight(), p_82216_2_.posZ, false);
        }
        else {
            this.launchWitherSkullToCoords(p_82216_1_, p_82216_2_.posX, p_82216_2_.posY + p_82216_2_.getEyeHeight() * 0.5, p_82216_2_.posZ, p_82216_1_ == 0 && this.rand.nextFloat() < 0.001f);
            p_82216_2_.hurtResistantTime = 0;
        }
    }
    
    private void launchWitherSkullToCoords(final int p_82209_1_, final double p_82209_2_, final double p_82209_4_, final double p_82209_6_, final boolean p_82209_8_) {
        this.worldObj.playAuxSFXAtEntity(null, 1014, (int)this.posX, (int)this.posY, (int)this.posZ, 0);
        final double d3 = this.func_82214_u(p_82209_1_);
        final double d4 = this.func_82208_v(p_82209_1_);
        final double d5 = this.func_82213_w(p_82209_1_);
        final double d6 = p_82209_2_ - d3;
        final double d7 = p_82209_4_ - d4;
        final double d8 = p_82209_6_ - d5;
        final EntityWitherSkull entitywitherskull1 = new EntityWitherSkull(this.worldObj, this, d6, d7, d8);
        if (p_82209_8_) {
            entitywitherskull1.setInvulnerable(true);
        }
        entitywitherskull1.posY = d4;
        entitywitherskull1.posX = d3;
        entitywitherskull1.posZ = d5;
        this.worldObj.spawnEntityInWorld(entitywitherskull1);
    }
    
    public void attackEntityWithRangedAttack(final EntityLivingBase p_82196_1_, final float p_82196_2_) {
        this.launchWitherSkullToEntity(0, p_82196_1_);
    }
    
    public boolean attackEntityFrom(final DamageSource source, final float amount) {
        if (this.isEntityInvulnerable()) {
            return false;
        }
        if (source.getEntity() instanceof EntitySkeletonMinion || source.getEntity() instanceof EntitySkeletonTitan) {
            return false;
        }
        if (source.getEntity() instanceof EntityWitherMinion) {
            this.getNavigator().tryMoveToXYZ(this.posX + (this.rand.nextDouble() * 24.0 - 12.0), this.posY, this.posZ + (this.rand.nextDouble() * 24.0 - 12.0), 1.2);
            this.heal(5.0f);
            return false;
        }
        if (source == DamageSource.drown) {
            return false;
        }
        if (this.getInvulTime() > 0 && source != DamageSource.outOfWorld) {
            return false;
        }
        if (this.isArmored()) {
            final Entity entity = source.getSourceOfDamage();
            if (entity instanceof EntityArrow) {
                return false;
            }
        }
        if (source.getEntity() instanceof EntityLivingBase) {
            this.setAttackTarget((EntityLivingBase)source.getEntity());
            this.setRevengeTarget((EntityLivingBase)source.getEntity());
        }
        if (this.blockBreakCounter <= 0) {
            this.blockBreakCounter = 20;
        }
        for (int i = 0; i < this.field_82224_i.length; ++i) {
            final int[] field_82224_i = this.field_82224_i;
            field_82224_i[i] += 3;
        }
        final Entity entity = source.getEntity();
        if (entity instanceof EntityLivingBase) {
            final List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(256.0, 256.0, 256.0));
            for (Object o : list) {
                final Entity entity2 = (Entity) o;
                if (entity2 instanceof EntityWitherMinion) {
                    final EntityWitherMinion entitypigzombie = (EntityWitherMinion) entity2;
                    entitypigzombie.setAttackTarget((EntityLivingBase) entity);
                    entitypigzombie.setRevengeTarget((EntityLivingBase) entity);
                }
                this.setAttackTarget((EntityLivingBase) entity);
                this.setRevengeTarget((EntityLivingBase) entity);
            }
        }
        return super.attackEntityFrom(source, amount);
    }
    
    protected void dropFewItems(final boolean p_70628_1_, final int p_70628_2_) {
        if (this.master != null) {
            return;
        }
        this.dropItem(Items.nether_star, 1);
        if (!this.worldObj.isRemote) {
            for (final EntityPlayer entityplayer : (List<EntityPlayer>)this.worldObj.getEntitiesWithinAABB(EntityPlayer.class, this.boundingBox.expand(50.0, 100.0, 50.0))) {
                entityplayer.triggerAchievement(AchievementList.field_150964_J);
            }
        }
    }
    
    protected void despawnEntity() {
        Event.Result result = null;
        if (this.master != null) {
            this.entityAge = 0;
        }
        else if ((this.entityAge & 0x1F) == 0x1F && (result = ForgeEventFactory.canEntityDespawn(this)) != Event.Result.DEFAULT) {
            if (result == Event.Result.DENY) {
                this.entityAge = 0;
            }
            else {
                this.setDead();
            }
        }
        else {
            final EntityPlayer entityplayer = this.worldObj.getClosestPlayerToEntity(this, -1.0);
            if (entityplayer != null) {
                final double d0 = entityplayer.posX - this.posX;
                final double d2 = entityplayer.posY - this.posY;
                final double d3 = entityplayer.posZ - this.posZ;
                final double d4 = d0 * d0 + d2 * d2 + d3 * d3;
                if (this.canDespawn() && d4 > 40000.0) {
                    this.setDead();
                }
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public int getBrightnessForRender(final float p_70070_1_) {
        return 15728880;
    }
    
    protected void fall(final float p_70069_1_) {
    }
    
    public void addPotionEffect(final PotionEffect p_70690_1_) {
    }
    
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(3.0E8);
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.6);
        this.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(64.0);
    }
    
    @SideOnly(Side.CLIENT)
    public float func_82207_a(final int p_82207_1_) {
        return this.field_82221_e[p_82207_1_];
    }
    
    @SideOnly(Side.CLIENT)
    public float func_82210_r(final int p_82210_1_) {
        return this.field_82220_d[p_82210_1_];
    }
    
    public int getInvulTime() {
        return this.dataWatcher.getWatchableObjectInt(20);
    }
    
    public void setInvulTime(final int p_82215_1_) {
        this.dataWatcher.updateObject(20, p_82215_1_);
    }
    
    public int getWatchedTargetId(final int p_82203_1_) {
        return this.dataWatcher.getWatchableObjectInt(17 + p_82203_1_);
    }
    
    public void targetEntityId(final int p_82211_1_, final int p_82211_2_) {
        this.dataWatcher.updateObject(17 + p_82211_1_, p_82211_2_);
    }
    
    public boolean isArmored() {
        return this.getHealth() <= this.getMaxHealth() / 2.0f;
    }
    
    public EnumCreatureAttribute getCreatureAttribute() {
        return EnumCreatureAttribute.UNDEAD;
    }
    
    public void mountEntity(final Entity entityIn) {
        this.ridingEntity = null;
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
