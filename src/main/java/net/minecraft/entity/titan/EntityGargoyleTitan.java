// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan;

import net.minecraft.entity.misc.EntityWitherTurretGround;
import net.minecraft.entity.misc.EntityWitherTurret;
import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.Vec3;
import thehippomaster.AnimationAPI.AnimationAPI;
import net.minecraft.entity.projectile.EntityGargoyleTitanFireball;
import net.minecraft.entity.projectile.EntityLavaSpit;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import java.util.List;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.util.MathHelper;
import net.minecraft.potion.Potion;
import net.minecraftforge.common.ForgeHooks;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.SharedMonsterAttributes;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.titan.animation.gargoyletitan.AnimationGargoyleTitanAntiTitanAttack;
import net.minecraft.entity.titan.animation.gargoyletitan.AnimationGargoyleTitanAttack1;
import net.minecraft.entity.titan.animation.gargoyletitan.AnimationGargoyleTitanAttack2;
import net.minecraft.entity.titan.animation.gargoyletitan.AnimationGargoyleTitanAttack3;
import net.minecraft.entity.titan.animation.gargoyletitan.AnimationGargoyleTitanAttack4;
import net.minecraft.entity.titan.animation.gargoyletitan.AnimationGargoyleTitanMeteorRain;
import net.minecraft.entity.titan.animation.gargoyletitan.AnimationGargoyleTitanWingBuffet;
import net.minecraft.entity.titan.animation.gargoyletitan.AnimationGargoyleTitanWaterSpout;
import net.minecraft.entity.titan.animation.gargoyletitan.AnimationGargoyleTitanLavaSpit;
import net.minecraft.entity.titan.ai.EntityAINearestTargetTitan;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.world.World;
import net.minecraft.command.IEntitySelector;
import thehippomaster.AnimationAPI.IAnimatedEntity;

public class EntityGargoyleTitan extends EntityTitan implements IAnimatedEntity
{
    private static final IEntitySelector attackEntitySelector;
    
    public EntityGargoyleTitan(final World worldIn) {
        super(worldIn);
        this.meleeTitan = true;
        this.setSize(32.0f, 74.0f);
        this.getNavigator().setAvoidsWater(true);
        this.targetTasks.addTask(2, new EntityAIHurtByTarget(this, true));
        this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IMob.mobSelector));
        addTitanTargetingTaskToEntity(this);
        this.tasks.addTask(1, new AnimationGargoyleTitanLavaSpit(this));
        this.tasks.addTask(1, new AnimationGargoyleTitanWaterSpout(this));
        this.tasks.addTask(1, new AnimationGargoyleTitanWingBuffet(this));
        this.tasks.addTask(1, new AnimationGargoyleTitanMeteorRain(this));
        this.tasks.addTask(1, new AnimationGargoyleTitanAttack4(this));
        this.tasks.addTask(1, new AnimationGargoyleTitanAttack3(this));
        this.tasks.addTask(1, new AnimationGargoyleTitanAttack2(this));
        this.tasks.addTask(1, new AnimationGargoyleTitanAttack1(this));
        this.tasks.addTask(1, new AnimationGargoyleTitanAntiTitanAttack(this));
    }
    
    @Override
    protected void onHitboxUpdate() {
        if (this.ticksExisted % 5 == 0) {
            this.setSize(32.0f, 74.0f);
        }
        super.onHitboxUpdate();
    }
    
    @Override
    public double getHealthValue() {
        return super.getHealthValue() * 60.0;
    }
    
    @Override
    public int getNameColor() {
        return 12632256;
    }
    
    @SideOnly(Side.CLIENT)
    public int getBrightnessForRender(final float p_70070_1_) {
        return 15728880;
    }
    
    public float getBrightness(final float p_70013_1_) {
        return 1.0f;
    }
    
    public static void addTitanTargetingTaskToEntity(final EntityCreature entity) {
        entity.targetTasks.addTask(0, new EntityAINearestTargetTitan(entity, EntityTitan.class, 0, false, false, EntityGargoyleTitan.attackEntitySelector));
    }
    
    public float getEyeHeight() {
        return 0.9189189f * this.height;
    }
    
    @Override
    public void onKillCommand() {
        this.playSound(this.getDeathSound(), this.getSoundVolume(), this.getSoundPitch());
        this.setDead();
    }
    
    @Override
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(16, (byte)0);
    }
    
    @Override
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.25);
    }
    
    @Override
    public EnumTitanStatus getTitanStatus() {
        return EnumTitanStatus.AVERAGE;
    }
    
    @Override
    protected int decreaseAirSupply(final int p_70682_1_) {
        return p_70682_1_;
    }
    
    @Override
    public int getMinionSpawnRate() {
        return TheTitans.GargoyleKingMinionSpawnrate;
    }
    
    @Override
    protected void fall(float p_70069_1_) {
        p_70069_1_ = ForgeHooks.onLivingFall(this, p_70069_1_);
        if (p_70069_1_ <= 0.0f) {
            return;
        }
        super.fall(p_70069_1_);
        final PotionEffect potioneffect = this.getActivePotionEffect(Potion.jump);
        final float f1 = (potioneffect != null) ? ((float)(potioneffect.getAmplifier() + 1)) : 0.0f;
        final int i = MathHelper.ceiling_float_int(p_70069_1_ - 20.0f - f1);
        if (i > 0) {
            this.func_145780_a(0, 0, 0, Blocks.stone);
            final List<?> list11 = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(48.0, 2.0, 48.0));
            if (list11 != null && !list11.isEmpty()) {
                for (Object o : list11) {
                    final Entity entity = (Entity) o;
                    if (entity instanceof EntityLivingBase && this.canAttackClass(entity.getClass()) && !(entity instanceof EntityTitan)) {
                        float smash = 100.0f - this.getDistanceToEntity(entity);
                        if (smash <= 1.0f) {
                            smash = 1.0f;
                        }
                        entity.attackEntityFrom(DamageSource.causeMobDamage(this), smash);
                        final double d0 = this.boundingBox.minX + this.boundingBox.maxX;
                        final double d2 = this.boundingBox.minZ + this.boundingBox.maxZ;
                        final double d3 = entity.posX - d0;
                        final double d4 = entity.posZ - d2;
                        final double d5 = d3 * d3 + d4 * d4;
                        entity.addVelocity(d3 / d5 * 8.0, 1.0, d4 / d5 * 8.0);
                    }
                }
            }
        }
    }
    
    @Override
    public boolean hasNoSoul() {
        return true;
    }
    
    public String getCommandSenderName() {
        return "\u00A7l" + super.getCommandSenderName();
    }
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (this.getAttackTarget() != null && this.getAnimID() == 0 && this.posY <= this.getAttackTarget().posY + 16.0 && this.getDistanceToEntity(this.getAttackTarget()) > (this.getAttackTarget().onGround ? 6400.0 : this.getMeleeRange())) {
            this.motionY += 0.6 - this.motionY;
        }
        if (!this.worldObj.isRemote && this.getAnimID() == 5 && this.getAnimTick() == 30 && this.getAttackTarget() != null) {
            final int i1 = MathHelper.floor_double(this.getAttackTarget().posX);
            final int j = MathHelper.floor_double(this.getAttackTarget().posY);
            final int j2 = MathHelper.floor_double(this.getAttackTarget().posZ);
            for (int l1 = -16; l1 <= 16; ++l1) {
                for (int i2 = -16; i2 <= 16; ++i2) {
                    for (int k = 0; k <= 1; ++k) {
                        final int j3 = i1 + l1;
                        int m = j + k;
                        final int l2 = j2 + i2;
                        for (int y = 0; y <= 256 && this.worldObj.getBlock(j3, m - 1, l2).getMaterial() == Material.air; --m, ++y) {}
                        final Block block = this.worldObj.getBlock(j3, m, l2);
                        if (block.getMaterial() == Material.air) {
                            this.worldObj.setBlock(j3, m, l2, Blocks.flowing_water, 7, 3);
                        }
                    }
                }
            }
            this.attackChoosenEntity(this.getAttackTarget(), (float)this.getAttackValue(2.0), 3);
        }
        if (!this.worldObj.isRemote && this.getAnimID() == 6 && this.getAnimTick() == 20 && this.getAttackTarget() != null) {
            final double d8 = 10.0;
            final Vec3 vec3 = this.getLook(1.0f);
            final double dx = vec3.xCoord * d8;
            final double dz = vec3.zCoord * d8;
            final double d9 = this.getAttackTarget().posX - (this.posX + dx);
            final double d10 = this.getAttackTarget().posY - (this.posY + 28.0);
            final double d11 = this.getAttackTarget().posZ - (this.posZ + dz);
            final EntityLavaSpit entitylargefireball = new EntityLavaSpit(this.worldObj, this, d9, d10, d11);
            entitylargefireball.setPosition(this.posX + dx, this.posY + 28.0, this.posZ + dz);
            this.worldObj.spawnEntityInWorld(entitylargefireball);
        }
        if (!this.worldObj.isRemote && this.getAnimID() == 2 && this.getAnimTick() > 60 && this.getAttackTarget() != null) {
            for (int i3 = 0; i3 < 2; ++i3) {
                final double ranX = this.rand.nextGaussian() * 100.0;
                final double ranZ = this.rand.nextGaussian() * 100.0;
                final double ranTargetX = this.rand.nextGaussian() * 16.0;
                final double ranTargetZ = this.rand.nextGaussian() * 16.0;
                final double d12 = this.getAttackTarget().posX + ranTargetX - (this.posX + ranX);
                final double d13 = this.getAttackTarget().posY - 200.0;
                final double d14 = this.getAttackTarget().posZ + ranTargetZ - (this.posZ + ranZ);
                final EntityGargoyleTitanFireball entitylargefireball2 = new EntityGargoyleTitanFireball(this.worldObj, this, d12, d13, d14);
                entitylargefireball2.setPosition(this.posX + ranX, 200.0, this.posZ + ranZ);
                this.worldObj.spawnEntityInWorld(entitylargefireball2);
            }
        }
        if (!this.worldObj.isRemote && this.getAnimID() == 4 && this.getAnimTick() > 20 && this.getAttackTarget() != null) {
            for (int i3 = 0; i3 < 2; ++i3) {
                final double ranX = this.rand.nextGaussian() * 100.0;
                final double ranZ = this.rand.nextGaussian() * 100.0;
                final double ranTargetX = this.rand.nextGaussian() * 16.0;
                final double ranTargetZ = this.rand.nextGaussian() * 16.0;
                final double d12 = this.getAttackTarget().posX + ranTargetX - (this.posX + ranX);
                final double d13 = this.getAttackTarget().posY - 200.0;
                final double d14 = this.getAttackTarget().posZ + ranTargetZ - (this.posZ + ranZ);
                final EntityGargoyleTitanFireball entitylargefireball2 = new EntityGargoyleTitanFireball(this.worldObj, this, d12, d13, d14);
                entitylargefireball2.setPosition(this.posX + ranX, 200.0, this.posZ + ranZ);
                this.worldObj.spawnEntityInWorld(entitylargefireball2);
            }
        }
        if (!AnimationAPI.isEffectiveClient() && this.getAttackTarget() != null && this.getAnimID() == 0) {
            final double d15 = this.getDistanceToEntity(this.getAttackTarget());
            if (d15 < this.getMeleeRange()) {
                switch (this.rand.nextInt(6)) {
                    case 0: {
                        AnimationAPI.sendAnimPacket(this, 3);
                        this.setAnimID(3);
                        break;
                    }
                    case 1: {
                        AnimationAPI.sendAnimPacket(this, 7);
                        this.setAnimID(7);
                        break;
                    }
                    case 2: {
                        AnimationAPI.sendAnimPacket(this, 8);
                        this.setAnimID(8);
                        break;
                    }
                    case 3: {
                        AnimationAPI.sendAnimPacket(this, 9);
                        this.setAnimID(9);
                        break;
                    }
                    case 4: {
                        if (!(this.getAttackTarget() instanceof EntityTitan) && this.getAttackTarget().height < 6.0f && this.getAttackTarget().posY <= this.posY + 6.0) {
                            AnimationAPI.sendAnimPacket(this, 7);
                            this.setAnimID(7);
                            break;
                        }
                        if (this.rand.nextInt(7) == 0) {
                            AnimationAPI.sendAnimPacket(this, 2);
                            this.setAnimID(2);
                            break;
                        }
                        AnimationAPI.sendAnimPacket(this, 1);
                        this.setAnimID(1);
                        break;
                    }
                }
            }
            else if (this.getAnimID() == 0 && this.getRNG().nextInt(60) == 0) {
                switch (this.rand.nextInt(2)) {
                    case 0: {
                        if (this.getAttackTarget() instanceof EntityTitan) {
                            AnimationAPI.sendAnimPacket(this, 4);
                            this.setAnimID(4);
                            break;
                        }
                        AnimationAPI.sendAnimPacket(this, 5);
                        this.setAnimID(5);
                        break;
                    }
                    case 1: {
                        AnimationAPI.sendAnimPacket(this, 6);
                        this.setAnimID(6);
                        break;
                    }
                }
            }
        }
        final List<?> list1 = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(256.0, 256.0, 256.0));
        if (list1 != null && !list1.isEmpty() && this.rand.nextInt(60) == 0) {
            for (Object o : list1) {
                final Entity entity = (Entity) o;
                if (entity != null && entity instanceof EntityGargoyle && this.getAttackTarget() != null && this.getAttackTarget().height <= 6.0f) {
                    ((EntityGargoyle) entity).setAttackTarget(this.getAttackTarget());
                    ((EntityGargoyle) entity).getLookHelper().setLookPositionWithEntity(this.getAttackTarget(), 30.0f, 30.0f);
                    ((EntityGargoyle) entity).getMoveHelper().setMoveTo(this.getAttackTarget().posX, this.getAttackTarget().posY, this.getAttackTarget().posZ, 1.0);
                    ((EntityGargoyle) entity).getNavigator().tryMoveToXYZ(this.getAttackTarget().posX, this.getAttackTarget().posY, this.getAttackTarget().posZ, 1.0);
                }
            }
        }
    }
    
    @Override
    protected void updateAITasks() {
        super.updateAITasks();
    }
    
    public boolean canAttackClass(final Class p_70686_1_) {
        return p_70686_1_ != EntityGargoyle.class && p_70686_1_ != EntityGargoyleTitan.class && (!this.isPlayerCreated() || !EntityPlayer.class.isAssignableFrom(p_70686_1_)) && super.canAttackClass(p_70686_1_);
    }
    
    @Override
    public void writeEntityToNBT(final NBTTagCompound tagCompound) {
        super.writeEntityToNBT(tagCompound);
        tagCompound.setBoolean("PlayerCreated", this.isPlayerCreated());
    }
    
    @Override
    public void readEntityFromNBT(final NBTTagCompound tagCompund) {
        super.readEntityFromNBT(tagCompund);
        this.setPlayerCreated(tagCompund.getBoolean("PlayerCreated"));
    }
    
    @Override
    public boolean attackEntityAsMob(final Entity p_70652_1_) {
        return false;
    }
    
    @Override
    public boolean attackEntityFrom(final DamageSource source, final float amount) {
        return !this.isEntityInvulnerable() && !source.isExplosion() && (source.getEntity() == null || !(source.getEntity() instanceof EntityPlayer) || !this.isPlayerCreated()) && super.attackEntityFrom(source, amount);
    }
    
    protected String getLivingSound() {
        return "thetitans:gargoyleLiving";
    }
    
    @Override
    protected String getHurtSound() {
        return "thetitans:gargoyleGrunt";
    }
    
    @Override
    protected String getDeathSound() {
        return "thetitans:gargoyleDeath";
    }
    
    protected float getSoundPitch() {
        return this.isChild() ? ((this.rand.nextFloat() - this.rand.nextFloat()) * 0.2f + 1.0f) : ((this.rand.nextFloat() - this.rand.nextFloat()) * 0.2f + 0.5f);
    }
    
    protected void func_145780_a(final int p_145780_1_, final int p_145780_2_, final int p_145780_3_, final Block p_145780_4_) {
        if (this.onGround) {
            this.playSound("mob.irongolem.walk", 10.0f, 0.5f);
            this.playSound("mob.irongolem.walk", 10.0f, 0.5f);
            this.playSound("mob.irongolem.walk", 10.0f, 0.5f);
            this.playSound("mob.irongolem.walk", 10.0f, 0.5f);
            this.playSound("mob.irongolem.walk", 10.0f, 0.5f);
            this.playSound("mob.irongolem.walk", 10.0f, 0.5f);
            this.playSound("mob.irongolem.walk", 10.0f, 0.5f);
            this.playSound("mob.irongolem.walk", 10.0f, 0.5f);
            this.playSound("thetitans:titanStep", 10.0f, 1.0f);
            this.shakeNearbyPlayerCameras(6.0);
        }
    }
    
    @Override
    protected float getSoundVolume() {
        return 100.0f;
    }
    
    protected void dropFewItems(final boolean p_70628_1_, final int p_70628_2_) {
        for (int l = 0; l < 512 + this.rand.nextInt(512 + p_70628_2_); ++l) {
            this.entityDropItem(new ItemStack(Blocks.stone), 12.0f);
        }
        for (int l = 0; l < 32 + this.rand.nextInt(96 + p_70628_2_); ++l) {
            this.entityDropItem(new ItemStack(Items.emerald), 12.0f);
        }
        for (int l = 0; l < 32 + this.rand.nextInt(96 + p_70628_2_); ++l) {
            this.entityDropItem(new ItemStack(Items.diamond), 12.0f);
        }
        for (int l = 0; l < this.rand.nextInt(16 + p_70628_2_); ++l) {
            this.entityDropItem(new ItemStack(TitanItems.harcadium), 12.0f);
        }
        for (int l = 0; l < this.rand.nextInt(8); ++l) {
            this.entityDropItem(new ItemStack(Blocks.bedrock), 12.0f);
        }
    }
    
    public boolean isPlayerCreated() {
        return (this.dataWatcher.getWatchableObjectByte(16) & 0x1) != 0x0;
    }
    
    public void setPlayerCreated(final boolean p_70849_1_) {
        final byte b0 = this.dataWatcher.getWatchableObjectByte(16);
        if (p_70849_1_) {
            this.dataWatcher.updateObject(16, (byte)(b0 | 0x1));
        }
        else {
            this.dataWatcher.updateObject(16, (byte)(b0 & 0xFFFFFFFE));
        }
    }
    
    @Override
    protected String getMinion() {
        return "thetitans.Gargoyle";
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
    
    static {
        attackEntitySelector = p_180027_1_ -> !(p_180027_1_ instanceof EntityGargoyleTitan) && !(p_180027_1_ instanceof EntityIronGolemTitan) && !(p_180027_1_ instanceof EntitySnowGolemTitan) && !(p_180027_1_ instanceof EntityWitherTurret) && !(p_180027_1_ instanceof EntityWitherTurretGround);
    }
}
