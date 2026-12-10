// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.minion;

import net.minecraft.stats.StatBase;
import net.minecraft.stats.AchievementList;
import net.minecraft.util.DamageSource;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import java.util.List;
import net.minecraft.entity.projectile.EntityGhastGuardFireball;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.EnumDifficulty;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.titan.EntityZombieTitan;
import net.minecraft.entity.titan.EntityTitan;
import net.minecraft.entity.titan.ai.EntityAINearestTargetTitan;
import net.minecraft.entity.deity.IDeity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.titan.ai.EntityAIHurtByTargetTitan;
import net.minecraft.entity.titan.EntityPigZombieTitan;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.EntityCreature;

public class EntityGhastGuard extends EntityCreature implements IMob, IMinion
{
    public EntityLiving master;
    public int courseChangeCooldown;
    public double waypointX;
    public double waypointY;
    public double waypointZ;
    private Entity targetedEntity;
    private int aggroCooldown;
    public int prevAttackCounter;
    public int attackCounter;
    private int explosionStrength;
    
    public EntityGhastGuard(final World worldIn) {
        super(worldIn);
        this.explosionStrength = 3;
        this.func_110163_bv();
        this.setSize(4.5f, 4.5f);
        this.isImmuneToFire = true;
        this.experienceValue = 20;
        this.targetTasks.addTask(0, new EntityAIHurtByTargetTitan(this, true, new Class[] { EntityPigZombieMinion.class, EntityPigZombieTitan.class, EntityGhastGuard.class }));
        if (TheTitans.TitansFFAMode) {
            this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IDeity.PigZombieTitanSorter));
        }
        else {
            this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IDeity.SearchForAThingToKill));
        }
    }
    
    public String getSummonName() {
        return "GhastGuard";
    }
    
    public boolean isAIEnabled() {
        return true;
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
        return p_70686_1_ != EntityPigZombieMinion.class && p_70686_1_ != EntityGhastGuard.class && p_70686_1_ != EntityPigZombieTitan.class;
    }
    
    protected void despawnEntity() {
        this.entityAge = 0;
    }
    
    protected void fall(final float p_70069_1_) {
    }
    
    protected void updateFallState(final double p_70064_1_, final boolean p_70064_3_) {
    }
    
    public void moveEntityWithHeading(final float p_70612_1_, final float p_70612_2_) {
        if (this.isInWater()) {
            this.moveFlying(p_70612_1_, p_70612_2_, 0.02f);
            this.moveEntity(this.motionX, this.motionY, this.motionZ);
            this.motionX *= 0.800000011920929;
            this.motionY *= 0.800000011920929;
            this.motionZ *= 0.800000011920929;
        }
        else if (this.handleLavaMovement()) {
            this.moveFlying(p_70612_1_, p_70612_2_, 0.02f);
            this.moveEntity(this.motionX, this.motionY, this.motionZ);
            this.motionX *= 0.5;
            this.motionY *= 0.5;
            this.motionZ *= 0.5;
        }
        else {
            float f2 = 0.91f;
            if (this.onGround) {
                f2 = this.worldObj.getBlock(MathHelper.floor_double(this.posX), MathHelper.floor_double(this.boundingBox.minY) - 1, MathHelper.floor_double(this.posZ)).slipperiness * 0.91f;
            }
            final float f3 = 0.16277136f / (f2 * f2 * f2);
            this.moveFlying(p_70612_1_, p_70612_2_, this.onGround ? (0.1f * f3) : 0.02f);
            f2 = 0.91f;
            if (this.onGround) {
                f2 = this.worldObj.getBlock(MathHelper.floor_double(this.posX), MathHelper.floor_double(this.boundingBox.minY) - 1, MathHelper.floor_double(this.posZ)).slipperiness * 0.91f;
            }
            this.moveEntity(this.motionX, this.motionY, this.motionZ);
            this.motionX *= f2;
            this.motionY *= f2;
            this.motionZ *= f2;
        }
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
    
    @SideOnly(Side.CLIENT)
    public boolean func_110182_bF() {
        return this.dataWatcher.getWatchableObjectByte(16) != 0;
    }
    
    public void func_175454_a(final boolean p_175454_1_) {
        this.dataWatcher.updateObject(16, (byte)(p_175454_1_ ? 1 : 0));
    }
    
    public int func_175453_cd() {
        return this.explosionStrength;
    }
    
    public void onUpdate() {
        super.onUpdate();
        this.ignoreFrustumCheck = true;
        if (!this.worldObj.isRemote && this.worldObj.difficultySetting == EnumDifficulty.PEACEFUL) {
            this.setDead();
        }
        if (this.getAttackTarget() != null) {
            this.getLookHelper().setLookPosition(this.getAttackTarget().posX, this.getAttackTarget().posY + this.getAttackTarget().getEyeHeight(), this.getAttackTarget().posZ, 180.0f, 180.0f);
        }
    }
    
    protected void updateAITasks() {
        this.explosionStrength = 3;
        if (this.master != null) {
            if (this.master.getAttackTarget() != null) {
                this.setAttackTarget(this.master.getAttackTarget());
            }
        }
        else {
            final List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(100.0, 100.0, 100.0));
            if (list != null && !list.isEmpty()) {
                for (Object o : list) {
                    final Entity entity = (Entity) o;
                    if (entity != null && entity instanceof EntityPigZombieTitan) {
                        this.master = (EntityLiving) entity;
                    }
                }
            }
        }
        if (this.getAttackTarget() != null && !this.canEntityBeSeen(this.getAttackTarget()) && this.rand.nextInt(150) == 0) {
            this.setAttackTarget(null);
        }
        if (!this.worldObj.isRemote && this.worldObj.difficultySetting == EnumDifficulty.PEACEFUL) {
            this.setDead();
        }
        this.despawnEntity();
        this.prevAttackCounter = this.attackCounter;
        double d0 = this.waypointX - this.posX;
        double d2 = this.waypointY - this.posY;
        double d3 = this.waypointZ - this.posZ;
        double d4 = d0 * d0 + d2 * d2 + d3 * d3;
        if (d4 < 1.0 || d4 > 3600.0) {
            if (this.master != null) {
                double extra = 0.0;
                if (this.getAttackTarget() != null && this.getAttackTarget().height > 4.0f) {
                    extra = 64.0;
                }
                final double x = this.master.posX;
                final double y = this.master.posY + 32.0 + extra;
                final double z = this.master.posZ;
                d0 += this.rand.nextDouble() * 96.0 - 48.0;
                d2 += this.rand.nextDouble() * 96.0 - 48.0;
                d3 += this.rand.nextDouble() * 96.0 - 48.0;
                this.waypointX = x + d0;
                this.waypointY = y + d2;
                this.waypointZ = z + d3;
            }
            else if (this.getAttackTarget() != null) {
                this.waypointX = this.getAttackTarget().posX + (this.rand.nextDouble() * 2.0 - 1.0) * 16.0;
                this.waypointY = this.getAttackTarget().posY + 32.0 + (this.rand.nextDouble() * 2.0 - 1.0) * 16.0;
                this.waypointZ = this.getAttackTarget().posZ + (this.rand.nextDouble() * 2.0 - 1.0) * 16.0;
            }
            else {
                final EntityPlayer player = this.worldObj.getClosestPlayerToEntity(this, 512.0);
                if (player != null) {
                    this.waypointX = player.posX + (this.rand.nextDouble() * 2.0 - 1.0) * 16.0;
                    this.waypointY = player.posY + 32.0 + (this.rand.nextDouble() * 2.0 - 1.0) * 16.0;
                    this.waypointZ = player.posZ + (this.rand.nextDouble() * 2.0 - 1.0) * 16.0;
                }
                else {
                    this.waypointX = this.posX + (this.rand.nextDouble() * 2.0 - 1.0) * 16.0;
                    this.waypointY = this.posY + (this.rand.nextDouble() * 2.0 - 1.0) * 16.0;
                    this.waypointZ = this.posZ + (this.rand.nextDouble() * 2.0 - 1.0) * 16.0;
                }
            }
        }
        if (this.courseChangeCooldown-- <= 0) {
            this.courseChangeCooldown += this.rand.nextInt(5) + 2;
            d4 = MathHelper.sqrt_double(d4);
            if (this.isCourseTraversable(this.waypointX, this.waypointY, this.waypointZ, d4)) {
                if (this.master != null && this.getDistanceSqToEntity(this.master) > 2304.0) {
                    this.motionX += d0 / d4 * 0.3;
                    this.motionY += d2 / d4 * 0.3;
                    this.motionZ += d3 / d4 * 0.3;
                }
                else {
                    this.motionX += d0 / d4 * 0.1;
                    this.motionY += d2 / d4 * 0.1;
                    this.motionZ += d3 / d4 * 0.1;
                }
            }
            else {
                this.waypointX = this.posX;
                this.waypointY = this.posY;
                this.waypointZ = this.posZ;
            }
        }
        if (this.targetedEntity != null && this.targetedEntity.isDead) {
            this.targetedEntity = null;
        }
        if (this.targetedEntity == null || this.aggroCooldown-- <= 0) {
            this.targetedEntity = this.getAttackTarget();
            if (this.targetedEntity != null) {
                this.aggroCooldown = 20;
            }
        }
        final double d5 = 100.0;
        if (this.targetedEntity != null && this.targetedEntity.getDistanceSqToEntity(this) < d5 * d5) {
            final double d6 = 2.0;
            final Vec3 vec3 = this.getLook(1.0f);
            final double d7 = this.targetedEntity.posX - (this.posX + vec3.xCoord * d6);
            final double d8 = this.targetedEntity.posY - (this.posY + vec3.yCoord * d6 + 1.0);
            final double d9 = this.targetedEntity.posZ - (this.posZ + vec3.zCoord * d6);
            final float n = -(float)Math.atan2(d7, d9) * 180.0f / 3.1415927f;
            this.rotationYaw = n;
            this.renderYawOffset = n;
            if (this.canEntityBeSeen(this.targetedEntity)) {
                if (this.attackCounter == 10) {
                    this.worldObj.playAuxSFXAtEntity(null, 1007, (int)this.posX, (int)this.posY, (int)this.posZ, 0);
                }
                ++this.attackCounter;
                if (this.attackCounter == 20) {
                    this.worldObj.playAuxSFXAtEntity(null, 1008, (int)this.posX, (int)this.posY, (int)this.posZ, 0);
                    final EntityGhastGuardFireball entitylargefireball = new EntityGhastGuardFireball(this.worldObj, this, d7, d8, d9);
                    entitylargefireball.field_92057_e = this.explosionStrength;
                    entitylargefireball.posX = this.posX + vec3.xCoord * d6;
                    entitylargefireball.posY = this.posY + vec3.yCoord * d6 + 1.0;
                    entitylargefireball.posZ = this.posZ + vec3.zCoord * d6;
                    this.worldObj.spawnEntityInWorld(entitylargefireball);
                    this.attackCounter = -40;
                }
            }
            else if (this.attackCounter > 0) {
                --this.attackCounter;
            }
        }
        else {
            final float n2 = -(float)Math.atan2(this.motionX, this.motionZ) * 180.0f / 3.1415927f;
            this.rotationYaw = n2;
            this.renderYawOffset = n2;
            if (this.attackCounter > 0) {
                --this.attackCounter;
            }
        }
        if (!this.worldObj.isRemote) {
            final byte b1 = this.dataWatcher.getWatchableObjectByte(16);
            final byte b2 = (byte)((this.attackCounter > 10) ? 1 : 0);
            if (b1 != b2) {
                this.dataWatcher.updateObject(16, b2);
            }
        }
        super.updateAITasks();
    }
    
    private boolean isCourseTraversable(final double p_70790_1_, final double p_70790_3_, final double p_70790_5_, final double p_70790_7_) {
        final double d4 = (this.waypointX - this.posX) / p_70790_7_;
        final double d5 = (this.waypointY - this.posY) / p_70790_7_;
        final double d6 = (this.waypointZ - this.posZ) / p_70790_7_;
        final AxisAlignedBB axisalignedbb = this.boundingBox.copy();
        for (int i = 1; i < p_70790_7_; ++i) {
            axisalignedbb.offset(d4, d5, d6);
            if (!this.worldObj.getCollidingBoundingBoxes(this, axisalignedbb).isEmpty()) {
                return false;
            }
        }
        return true;
    }
    
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(16, (byte)0);
    }
    
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(40.0);
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(1.0);
        this.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(100.0);
    }
    
    protected String getLivingSound() {
        return "mob.ghast.moan";
    }
    
    protected String getHurtSound() {
        return "mob.ghast.scream";
    }
    
    protected String getDeathSound() {
        return "mob.ghast.death";
    }
    
    protected Item getDropItem() {
        return Items.gunpowder;
    }
    
    protected void dropFewItems(final boolean p_70628_1_, final int p_70628_2_) {
        if (this.master != null) {
            return;
        }
        for (int j = this.rand.nextInt(2) + this.rand.nextInt(1 + p_70628_2_), k = 0; k < j; ++k) {
            this.dropItem(Items.ghast_tear, 1);
        }
        for (int j = this.rand.nextInt(3) + this.rand.nextInt(1 + p_70628_2_), k = 0; k < j; ++k) {
            this.dropItem(Items.gunpowder, 1);
        }
    }
    
    protected float getSoundVolume() {
        return 10.0f;
    }
    
    public boolean getCanSpawnHere() {
        return this.rand.nextInt(20) == 0 && super.getCanSpawnHere() && this.worldObj.difficultySetting != EnumDifficulty.PEACEFUL;
    }
    
    public int getMaxSpawnedInChunk() {
        return 1;
    }
    
    public void writeEntityToNBT(final NBTTagCompound tagCompound) {
        super.writeEntityToNBT(tagCompound);
        tagCompound.setInteger("ExplosionPower", this.explosionStrength);
    }
    
    public void readEntityFromNBT(final NBTTagCompound tagCompund) {
        super.readEntityFromNBT(tagCompund);
        if (tagCompund.hasKey("ExplosionPower", 99)) {
            this.explosionStrength = tagCompund.getInteger("ExplosionPower");
        }
    }
    
    public float getEyeHeight() {
        return 3.0f;
    }
    
    public boolean attackEntityFrom(final DamageSource source, final float amount) {
        if (this.isEntityInvulnerable()) {
            return false;
        }
        if (source.getEntity() instanceof EntityPigZombieMinion || source.getEntity() instanceof EntityPigZombieTitan || source.getEntity() instanceof EntityGhastGuard) {
            return false;
        }
        if ("fireball".equals(source.getDamageType()) && source.getEntity() instanceof EntityPlayer) {
            super.attackEntityFrom(source, 1000.0f);
            ((EntityPlayer)source.getEntity()).triggerAchievement(AchievementList.ghast);
            return true;
        }
        return super.attackEntityFrom(source, amount);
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
    
    class AILookAround extends EntityAIBase
    {
        private final EntityGhastGuard field_179472_a;
        
        public AILookAround() {
            this.field_179472_a = EntityGhastGuard.this;
            this.setMutexBits(2);
        }
        
        public boolean shouldExecute() {
            return true;
        }
        
        public void updateTask() {
            if (this.field_179472_a.getAttackTarget() == null) {
                final EntityGhastGuard field_179472_a = this.field_179472_a;
                final EntityGhastGuard field_179472_a2 = this.field_179472_a;
                final float n = -(float)Math.atan2(this.field_179472_a.motionX, this.field_179472_a.motionZ) * 180.0f / 3.1415927f;
                field_179472_a2.rotationYaw = n;
                field_179472_a.renderYawOffset = n;
            }
            else {
                final EntityLivingBase entitylivingbase = this.field_179472_a.getAttackTarget();
                final double d0 = 100.0;
                if (entitylivingbase.getDistanceSqToEntity(this.field_179472_a) < d0 * d0) {
                    final double d2 = entitylivingbase.posX - this.field_179472_a.posX;
                    final double d3 = entitylivingbase.posZ - this.field_179472_a.posZ;
                    final EntityGhastGuard field_179472_a3 = this.field_179472_a;
                    final EntityGhastGuard field_179472_a4 = this.field_179472_a;
                    final float n2 = -(float)Math.atan2(d2, d3) * 180.0f / 3.1415927f;
                    field_179472_a4.rotationYaw = n2;
                    field_179472_a3.renderYawOffset = n2;
                }
            }
        }
    }
}
