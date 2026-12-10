// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.minion;

import net.minecraft.entity.misc.EntityWitherTurretMortar;
import net.minecraft.entity.misc.EntityWitherTurretGround;
import net.minecraft.entity.misc.EntityWitherTurret;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.potion.PotionEffect;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.init.Items;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.projectile.EntityWitherSkull;
import net.minecraft.block.Block;
import java.util.List;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.titan.EntityWitherzilla;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.ai.EntityAIArrowAttack;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.world.World;
import net.minecraft.command.IEntitySelector;
import net.minecraft.entity.IRangedAttackMob;
import net.minecraft.entity.monster.EntityMob;

public class EntityWitherzillaMinion extends EntityMob implements IRangedAttackMob, IMinion
{
    private final float[] field_82220_d;
    private final float[] field_82221_e;
    private final float[] field_82217_f;
    private final float[] field_82218_g;
    private final int[] field_82223_h;
    private final int[] field_82224_i;
    private int blockBreakCounter;
    private static final IEntitySelector attackEntitySelector;
    
    public EntityWitherzillaMinion(final World worldIn) {
        super(worldIn);
        this.field_82220_d = new float[2];
        this.field_82221_e = new float[2];
        this.field_82217_f = new float[2];
        this.field_82218_g = new float[2];
        this.field_82223_h = new int[2];
        this.field_82224_i = new int[2];
        this.setHealth(this.getMaxHealth());
        this.setSize(0.9f, 3.5f);
        this.isImmuneToFire = true;
        this.tasks.addTask(0, new EntityAISwimming(this));
        this.tasks.addTask(2, new EntityAIArrowAttack(this, 1.0, 10, 40, 48.0f));
        this.tasks.addTask(6, new EntityAIWatchClosest(this, EntityPlayer.class, 8.0f));
        this.tasks.addTask(7, new EntityAILookIdle(this));
        this.tasks.addTask(7, new EntityAIWander(this, 0.5));
        this.targetTasks.addTask(1, new EntityAIHurtByTarget(this, true));
        this.targetTasks.addTask(0, new EntityAINearestAttackableTarget(this, EntityLivingBase.class, 0, false, false, EntityWitherzillaMinion.attackEntitySelector));
        this.experienceValue = 20;
    }
    
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(17, 0);
        this.dataWatcher.addObject(18, 0);
        this.dataWatcher.addObject(19, 0);
        this.dataWatcher.addObject(20, 0);
    }
    
    public String getSummonName() {
        return "WitherBossMinion";
    }
    
    public void readEntityFromNBT(final NBTTagCompound tagCompund) {
        super.readEntityFromNBT(tagCompund);
        this.setInvulTime(tagCompund.getInteger("Invul"));
    }
    
    public void writeEntityToNBT(final NBTTagCompound tagCompound) {
        super.writeEntityToNBT(tagCompound);
        tagCompound.setInteger("Invul", this.getInvulTime());
    }
    
    protected boolean canTriggerWalking() {
        return false;
    }
    
    public int getInvulTime() {
        return this.dataWatcher.getWatchableObjectInt(20);
    }
    
    public void setInvulTime(final int p_82215_1_) {
        this.dataWatcher.updateObject(20, p_82215_1_);
    }
    
    public float getBlockPathWeight(final int p_70783_1_, final int p_70783_2_, final int p_70783_3_) {
        return (this.worldObj.getBlock(p_70783_1_, p_70783_2_ - 1, p_70783_3_) == Blocks.obsidian) ? 10.0f : super.getBlockPathWeight(p_70783_1_, p_70783_2_, p_70783_3_);
    }
    
    public int getMaxSpawnedInChunk() {
        return 12;
    }
    
    protected boolean isValidLightLevel() {
        return true;
    }
    
    public boolean getCanSpawnHere() {
        return true;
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
        if (this.getAttackTarget() instanceof EntityWitherzilla) {
            this.setAttackTarget(null);
        }
        if (this.getInvulTime() < 1) {
            this.motionY *= 0.6000000238418579;
        }
        if (!this.worldObj.isRemote && this.getWatchedTargetId(0) > 0) {
            final Entity entity = this.worldObj.getEntityByID(this.getWatchedTargetId(0));
            if (entity != null) {
                if (this.posY < entity.posY || (!this.isArmored() && this.posY < entity.posY + 5.0 + entity.getEyeHeight())) {
                    if (this.motionY < 0.0) {
                        this.motionY = 0.0;
                    }
                    this.motionY += (0.5 - this.motionY) * 0.6000000238418579;
                }
                final double d0 = entity.posX - this.posX;
                final double d2 = entity.posZ - this.posZ;
                final double d3 = d0 * d0 + d2 * d2;
                if (d3 > 9.0) {
                    final double d4 = MathHelper.sqrt_double(d3);
                    this.motionX += (d0 / d4 * 0.5 - this.motionX) * 0.6000000238418579;
                    this.motionZ += (d2 / d4 * 0.5 - this.motionZ) * 0.6000000238418579;
                }
            }
        }
        if (this.motionX * this.motionX + this.motionZ * this.motionZ != 0.0) {
            this.rotationYaw = (float)Math.atan2(this.motionZ, this.motionX) * 57.295776f - 90.0f;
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
                final double d2 = this.func_82214_u(i + 1);
                final double d3 = this.func_82208_v(i + 1);
                final double d4 = this.func_82213_w(i + 1);
                final double d5 = entity2.posX - d2;
                final double d6 = entity2.posY + entity2.getEyeHeight() - d3;
                final double d7 = entity2.posZ - d4;
                final double d8 = MathHelper.sqrt_double(d5 * d5 + d7 * d7);
                final float f = (float)(Math.atan2(d7, d5) * 180.0 / 3.141592653589793) - 90.0f;
                final float f2 = (float)(-(Math.atan2(d6, d8) * 180.0 / 3.141592653589793));
                this.field_82220_d[i] = this.func_82204_b(this.field_82220_d[i], f2, 40.0f);
                this.field_82221_e[i] = this.func_82204_b(this.field_82221_e[i], f, 10.0f);
            }
            else {
                this.field_82221_e[i] = this.func_82204_b(this.field_82221_e[i], this.renderYawOffset, 10.0f);
            }
        }
        final boolean flag = this.isArmored();
        for (int j = 0; j < 3; ++j) {
            final double d9 = this.func_82214_u(j);
            final double d10 = this.func_82208_v(j);
            final double d11 = this.func_82213_w(j);
            this.worldObj.spawnParticle("smoke", d9 + this.rand.nextGaussian() * 0.30000001192092896, d10 + this.rand.nextGaussian() * 0.30000001192092896, d11 + this.rand.nextGaussian() * 0.30000001192092896, 0.0, 0.0, 0.0);
            if (flag && this.worldObj.rand.nextInt(4) == 0) {
                this.worldObj.spawnParticle("mobSpell", d9 + this.rand.nextGaussian() * 0.30000001192092896, d10 + this.rand.nextGaussian() * 0.30000001192092896, d11 + this.rand.nextGaussian() * 0.30000001192092896, 0.699999988079071, 0.699999988079071, 0.5);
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
        if (this.getInvulTime() > 0) {
            final int i = this.getInvulTime() - 1;
            if (i <= 0) {
                this.worldObj.newExplosion(this, this.posX, this.posY + this.getEyeHeight(), this.posZ, 7.0f, false, this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing"));
                this.worldObj.playBroadcastSound(1013, (int)this.posX, (int)this.posY, (int)this.posZ, 0);
            }
            this.setInvulTime(i);
            if (this.ticksExisted % 10 == 0) {
                this.heal(10.0f);
            }
        }
        else {
            super.updateAITasks();
            for (int i = 1; i < 3; ++i) {
                if (this.ticksExisted >= this.field_82223_h[i - 1]) {
                    this.field_82223_h[i - 1] = this.ticksExisted + 10 + this.rand.nextInt(10);
                    if (this.worldObj.difficultySetting == EnumDifficulty.NORMAL || this.worldObj.difficultySetting == EnumDifficulty.HARD) {
                        final int k2 = i - 1;
                        final int l2 = this.field_82224_i[i - 1];
                        this.field_82224_i[k2] = this.field_82224_i[i - 1] + 1;
                        if (l2 > 15) {
                            final float f = 10.0f;
                            final float f2 = 5.0f;
                            final double d0 = MathHelper.getRandomDoubleInRange(this.rand, this.posX - f, this.posX + f);
                            final double d2 = MathHelper.getRandomDoubleInRange(this.rand, this.posY - f2, this.posY + f2);
                            final double d3 = MathHelper.getRandomDoubleInRange(this.rand, this.posZ - f, this.posZ + f);
                            this.launchWitherSkullToCoords(i + 1, d0, d2, d3, true);
                            this.field_82224_i[i - 1] = 0;
                        }
                    }
                    final int i2 = this.getWatchedTargetId(i);
                    if (i2 > 0) {
                        final Entity entity = this.worldObj.getEntityByID(i2);
                        if (entity instanceof EntityLivingBase && entity.isEntityAlive() && this.getDistanceToEntity(entity) <= 48.0 && this.canEntityBeSeen(entity)) {
                            this.launchWitherSkullToEntity(i + 1, (EntityLivingBase)entity);
                            this.field_82223_h[i - 1] = this.ticksExisted + this.rand.nextInt(40);
                            this.field_82224_i[i - 1] = 0;
                        }
                        else {
                            this.func_82211_c(i, 0);
                        }
                    }
                    else {
                        final List<?> list = this.worldObj.selectEntitiesWithinAABB(EntityLivingBase.class, this.boundingBox.expand(48.0, 48.0, 48.0), EntityWitherzillaMinion.attackEntitySelector);
                        int k3 = 0;
                        while (k3 < 10 && !list.isEmpty()) {
                            final EntityLivingBase entitylivingbase = (EntityLivingBase)list.get(this.rand.nextInt(list.size()));
                            if (entitylivingbase != this && entitylivingbase.isEntityAlive() && this.canEntityBeSeen(entitylivingbase)) {
                                if (!(entitylivingbase instanceof EntityPlayer)) {
                                    this.func_82211_c(i, entitylivingbase.getEntityId());
                                    break;
                                }
                                if (((EntityPlayer)entitylivingbase).capabilities.disableDamage) {
                                    break;
                                }
                                this.func_82211_c(i, entitylivingbase.getEntityId());
                                break;
                            }
                            else {
                                list.remove(entitylivingbase);
                                ++k3;
                            }
                        }
                    }
                }
            }
            if (this.getAttackTarget() != null) {
                this.func_82211_c(0, this.getAttackTarget().getEntityId());
            }
            else {
                this.func_82211_c(0, 0);
            }
            if (this.blockBreakCounter > 0) {
                --this.blockBreakCounter;
                if (this.blockBreakCounter == 0 && this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing")) {
                    final int i = MathHelper.floor_double(this.posY);
                    final int i2 = MathHelper.floor_double(this.posX);
                    final int j1 = MathHelper.floor_double(this.posZ);
                    boolean flag = false;
                    for (int l3 = -1; l3 <= 1; ++l3) {
                        for (int i3 = -1; i3 <= 1; ++i3) {
                            for (int m = 0; m <= 3; ++m) {
                                final int j2 = i2 + l3;
                                final int k4 = i + m;
                                final int l4 = j1 + i3;
                                final Block block = this.worldObj.getBlock(j2, k4, l4);
                                if (!block.isAir(this.worldObj, j2, k4, l4) && this.canEntityDestroy(block, this.worldObj, j2, k4, l4, this)) {
                                    flag = (this.worldObj.func_147480_a(j2, k4, l4, true) || flag);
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
        return 4;
    }
    
    private double func_82214_u(final int p_82214_1_) {
        if (p_82214_1_ <= 0) {
            return this.posX;
        }
        final float f = (this.renderYawOffset + 180 * (p_82214_1_ - 1)) / 180.0f * 3.1415927f;
        final float f2 = MathHelper.cos(f);
        return this.posX + f2 * 1.2;
    }
    
    private double func_82208_v(final int p_82208_1_) {
        return (p_82208_1_ <= 0) ? (this.posY + 3.0) : (this.posY + 2.25);
    }
    
    private double func_82213_w(final int p_82213_1_) {
        if (p_82213_1_ <= 0) {
            return this.posZ;
        }
        final float f = (this.renderYawOffset + 180 * (p_82213_1_ - 1)) / 180.0f * 3.1415927f;
        final float f2 = MathHelper.sin(f);
        return this.posZ + f2 * 1.2;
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
        this.launchWitherSkullToCoords(p_82216_1_, p_82216_2_.posX + p_82216_2_.motionX + this.motionX, p_82216_2_.posY + p_82216_2_.motionY + 0.325, p_82216_2_.posZ + p_82216_2_.motionZ + this.motionZ, p_82216_1_ == 0 && this.rand.nextFloat() < 0.001f);
    }
    
    private void launchWitherSkullToCoords(final int p_82209_1_, final double p_82209_2_, final double p_82209_4_, final double p_82209_6_, final boolean p_82209_8_) {
        this.worldObj.playAuxSFXAtEntity(null, 1014, (int)this.posX, (int)this.posY, (int)this.posZ, 0);
        final double d3 = this.func_82214_u(p_82209_1_);
        final double d4 = this.func_82208_v(p_82209_1_);
        final double d5 = this.func_82213_w(p_82209_1_);
        final double d6 = p_82209_2_ - d3;
        final double d7 = p_82209_4_ - d4;
        final double d8 = p_82209_6_ - d5;
        final EntityWitherSkull entitywitherskull = new EntityWitherSkull(this.worldObj, this, d6, d7, d8);
        if (p_82209_8_) {
            entitywitherskull.setInvulnerable(true);
        }
        entitywitherskull.posY = d4;
        entitywitherskull.posX = d3;
        entitywitherskull.posZ = d5;
        this.worldObj.spawnEntityInWorld(entitywitherskull);
    }
    
    public void attackEntityWithRangedAttack(final EntityLivingBase p_82196_1_, final float p_82196_2_) {
        this.launchWitherSkullToEntity(0, p_82196_1_);
    }
    
    public boolean attackEntityFrom(final DamageSource source, final float amount) {
        if (this.isEntityInvulnerable() || source.isExplosion()) {
            return false;
        }
        if (source == DamageSource.drown || source.getEntity() instanceof EntityWitherzillaMinion || source.getEntity() instanceof EntityWitherzilla) {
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
        final Entity entity = source.getEntity();
        if (entity instanceof EntityLivingBase) {
            final List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(32.0, 32.0, 32.0));
            for (Object o : list) {
                final Entity entity2 = (Entity) o;
                if (entity2 instanceof EntityWitherzillaMinion) {
                    final EntityWitherzillaMinion entitypigzombie = (EntityWitherzillaMinion) entity2;
                    entitypigzombie.setAttackTarget((EntityLivingBase) entity);
                    entitypigzombie.setRevengeTarget((EntityLivingBase) entity);
                    entitypigzombie.func_82211_c(1, entity.getEntityId());
                    entitypigzombie.func_82211_c(2, entity.getEntityId());
                }
                this.setAttackTarget((EntityLivingBase) entity);
                this.setRevengeTarget((EntityLivingBase) entity);
                this.func_82211_c(1, entity.getEntityId());
                this.func_82211_c(2, entity.getEntityId());
            }
        }
        if ((entity != null && entity instanceof EntityWitherzilla) || (entity != null && entity instanceof EntityWitherzillaMinion)) {
            return false;
        }
        if (this.blockBreakCounter <= 0) {
            this.blockBreakCounter = 20;
        }
        for (int j = 0; j < this.field_82224_i.length; ++j) {
            final int[] field_82224_i = this.field_82224_i;
            field_82224_i[j] += 3;
        }
        return super.attackEntityFrom(source, amount);
    }
    
    protected void dropFewItems(final boolean p_70628_1_, final int p_70628_2_) {
        if (this.rand.nextInt(4) == 0) {
            this.dropItem(Items.nether_star, 1);
        }
    }
    
    protected void despawnEntity() {
        this.entityAge = 0;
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
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(3.0E9);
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
    
    public int getWatchedTargetId(final int p_82203_1_) {
        return this.dataWatcher.getWatchableObjectInt(17 + p_82203_1_);
    }
    
    public void func_82211_c(final int p_82211_1_, final int p_82211_2_) {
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
    
    public EnumMinionType getMinionType() {
        return EnumMinionType.LOYALIST;
    }
    
    public void setMinionType(final int type) {
    }
    
    public EntityLiving getMaster() {
        return null;
    }
    
    public void setMaster(final EntityLiving entity) {
    }
    
    public boolean startGrounded() {
        return false;
    }
    
    public boolean isFriendly(final Entity entity) {
        return !TheTitans.isApril1st(this.worldObj) && entity != null && TheTitans.isSameFaction(this, entity);
    }
    
    public int getMinionTypeInt() {
        return 0;
    }
    
    static {
        attackEntitySelector = p_180027_1_ -> !(p_180027_1_ instanceof EntityWitherzilla) && !(p_180027_1_ instanceof EntityWitherzillaMinion) && !(p_180027_1_ instanceof EntityWitherTurret) && !(p_180027_1_ instanceof EntityWitherTurretGround) && !(p_180027_1_ instanceof EntityWitherTurretMortar);
    }
}
