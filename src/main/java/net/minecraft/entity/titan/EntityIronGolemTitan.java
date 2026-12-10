// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan;

import java.util.ArrayList;
import com.google.common.collect.Lists;
import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.util.DamageSource;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.util.ChunkCoordinates;
import net.minecraft.util.MathHelper;
import java.util.List;
import net.minecraft.util.Vec3;
import net.minecraft.entity.monster.EntityIronGolem;
import thehippomaster.AnimationAPI.AnimationAPI;
import net.minecraft.entity.projectile.EntityTitanFireball;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.titan.animation.ultimairongolemtitan.AnimationIronGolemTitanAttack1;
import net.minecraft.entity.titan.animation.ultimairongolemtitan.AnimationIronGolemTitanAttack2;
import net.minecraft.entity.titan.animation.ultimairongolemtitan.AnimationIronGolemTitanAttack3;
import net.minecraft.entity.titan.animation.ultimairongolemtitan.AnimationIronGolemTitanAttack4;
import net.minecraft.entity.titan.animation.ultimairongolemtitan.AnimationIronGolemTitanAntiTitanAttack;
import net.minecraft.entity.titan.animation.ultimairongolemtitan.AnimationIronGolemTitanRangedAttack;
import net.minecraft.entity.titan.animation.ultimairongolemtitan.AnimationIronGolemTitanDeath;
import net.minecraft.entity.titan.ai.EntityAINearestTargetTitan;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.world.World;
import net.minecraft.command.IEntitySelector;
import net.minecraft.village.Village;
import thehippomaster.AnimationAPI.IAnimatedEntity;

public class EntityIronGolemTitan extends EntityTitan implements IAnimatedEntity
{
    private int homeCheckTimer;
    Village villageObj;
    private int attackTimer;
    private int holdRoseTick;
    private static final IEntitySelector attackEntitySelector;
    
    @Override
    protected void onHitboxUpdate() {
        if (this.ticksExisted % 5 == 0) {
            this.setSize(32.0f, 86.0f);
        }
        super.onHitboxUpdate();
    }
    
    public EntityIronGolemTitan(final World worldIn) {
        super(worldIn);
        this.setSize(32.0f, 86.0f);
        this.getNavigator().setAvoidsWater(true);
        this.targetTasks.addTask(2, new EntityAIHurtByTarget(this, true));
        this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IMob.mobSelector));
        addTitanTargetingTaskToEntity(this);
        this.tasks.addTask(1, new AnimationIronGolemTitanDeath(this));
        this.tasks.addTask(1, new AnimationIronGolemTitanRangedAttack(this));
        this.tasks.addTask(1, new AnimationIronGolemTitanAntiTitanAttack(this));
        this.tasks.addTask(1, new AnimationIronGolemTitanAttack4(this));
        this.tasks.addTask(1, new AnimationIronGolemTitanAttack3(this));
        this.tasks.addTask(1, new AnimationIronGolemTitanAttack2(this));
        this.tasks.addTask(1, new AnimationIronGolemTitanAttack1(this));
    }
    
    @Override
    public double getHealthValue() {
        return super.getHealthValue() * 100.0;
    }
    
    @Override
    public int getNameColor() {
        return 12632256;
    }
    
    public static void addTitanTargetingTaskToEntity(final EntityCreature entity) {
        entity.targetTasks.addTask(0, new EntityAINearestTargetTitan(entity, EntityTitan.class, 0, false, false, EntityIronGolemTitan.attackEntitySelector));
    }
    
    public float getEyeHeight() {
        return 0.86821705f * this.height;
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
        this.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(1.0);
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.25);
    }
    
    @Override
    public EnumTitanStatus getTitanStatus() {
        return EnumTitanStatus.GREATER;
    }
    
    @Override
    protected int decreaseAirSupply(final int p_70682_1_) {
        return p_70682_1_;
    }
    
    @Override
    public int getMinionSpawnRate() {
        return TheTitans.UltimaIronGolemMinionSpawnrate;
    }
    
    @Override
    public boolean canBeHurtByPlayer() {
        return !this.isPlayerCreated() && !this.isEntityInvulnerable();
    }
    
    @Override
    public boolean hasNoSoul() {
        return true;
    }
    
    public String getCommandSenderName() {
        return "\u00a7l" + super.getCommandSenderName();
    }
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (this.isPlayerCreated() && this.getAttackTarget() != null && this.getAttackTarget() instanceof EntityPlayer) {
            this.setAttackTarget(null);
        }
        if (this.getAnimID() == 10) {
            if (this.getAnimTick() == 30 || this.getAnimTick() == 70) {
                this.func_145780_a(0, 0, 0, Blocks.stone);
            }
            if (this.getAnimTick() == 190) {
                this.playSound("thetitans:titanFall", 20.0f, 0.9f);
                this.playSound("thetitans:groundSmash", 20.0f, 1.0f);
                this.shakeNearbyPlayerCameras(20.0);
            }
            if (this.getAnimTick() == 200) {
                this.playSound("thetitans:distantLargeFall", 10000.0f, 0.5f);
            }
        }
        if (!this.worldObj.isRemote && this.getAnimID() == 5 && this.getAnimTick() == 34 && this.getAttackTarget() != null) {
            this.attackEntityAsMob(this.getAttackTarget());
            final Vec3 vec3 = this.getLook(1.0f);
            final double d5 = this.getAttackTarget().posX - (this.posX + vec3.xCoord * 30.0);
            final double d6 = this.getAttackTarget().posY - (this.posY + 30.0);
            final double d7 = this.getAttackTarget().posZ - (this.posZ + vec3.zCoord * 30.0);
            final EntityTitanFireball entitylargefireball = new EntityTitanFireball(this.worldObj, this, d5, d6, d7, 1);
            entitylargefireball.posX = this.posX + vec3.xCoord * 30.0;
            entitylargefireball.posY = this.posY + 30.0;
            entitylargefireball.posZ = this.posZ + vec3.zCoord * 30.0;
            this.worldObj.spawnEntityInWorld(entitylargefireball);
            entitylargefireball.setFireballID(5);
            entitylargefireball.playSound("thetitans:titanSwing", 10.0f, 1.0f);
        }
        if (this.deathTicks > 0) {
            this.motionX *= 0.0;
            this.motionZ *= 0.0;
        }
        if (!AnimationAPI.isEffectiveClient() && this.getAttackTarget() != null && this.getAnimID() == 0 && this.ticksExisted > 5) {
            final double d8 = this.getDistanceToEntity(this.getAttackTarget());
            if (d8 < this.getMeleeRange()) {
                switch (this.rand.nextInt(5)) {
                    case 0: {
                        AnimationAPI.sendAnimPacket(this, 6);
                        this.setAnimID(6);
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
                        if (this.getAttackTarget() instanceof EntityTitan || this.getAttackTarget().height >= 6.0f || this.getAttackTarget().posY > this.posY + 6.0) {
                            AnimationAPI.sendAnimPacket(this, 1);
                            this.setAnimID(1);
                            break;
                        }
                        AnimationAPI.sendAnimPacket(this, 7);
                        this.setAnimID(7);
                        break;
                    }
                }
            }
            else if (this.getAnimID() == 0 && this.getRNG().nextInt(160) == 0) {
                switch (this.rand.nextInt(2)) {
                    case 0: {
                        AnimationAPI.sendAnimPacket(this, 5);
                        this.setAnimID(5);
                        break;
                    }
                    case 1: {
                        AnimationAPI.sendAnimPacket(this, 5);
                        this.setAnimID(5);
                        break;
                    }
                }
            }
        }
        if (this.motionY > 1.0) {
            this.motionY *= 0.8;
        }
        this.meleeTitan = true;
        final List<?> list1 = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(96.0, 96.0, 96.0));
        if (list1 != null && !list1.isEmpty()) {
            for (Object o : list1) {
                final Entity entity = (Entity) o;
                if (entity != null && entity instanceof EntityIronGolem) {
                    if (entity.isCollidedHorizontally) {
                        entity.motionY = 0.25;
                    }
                    if (((EntityIronGolem) entity).getAttackTarget() == null && entity.getDistanceSqToEntity(this) > 4096.0) {
                        ((EntityIronGolem) entity).getLookHelper().setLookPositionWithEntity(this, 180.0f, 40.0f);
                        ((EntityIronGolem) entity).getMoveHelper().setMoveTo(this.posX, this.posY, this.posZ, 1.0);
                    }
                    if (entity.ticksExisted == 20) {
                        addTitanTargetingTaskToEntity(this);
                    }
                }
            }
        }
        if (this.attackTimer > 0) {
            --this.attackTimer;
        }
        if (this.holdRoseTick > 0) {
            --this.holdRoseTick;
        }
    }
    
    @Override
    protected void updateAITasks() {
        final int homeCheckTimer = this.homeCheckTimer - 1;
        this.homeCheckTimer = homeCheckTimer;
        if (homeCheckTimer <= 0) {
            this.homeCheckTimer = 70 + this.rand.nextInt(50);
            this.villageObj = this.worldObj.villageCollectionObj.findNearestVillage(MathHelper.floor_double(this.posX), MathHelper.floor_double(this.posY), MathHelper.floor_double(this.posZ), 32);
            if (this.villageObj == null) {
                this.detachHome();
            }
            else {
                final ChunkCoordinates chunkcoordinates = this.villageObj.getCenter();
                this.setHomeArea(chunkcoordinates.posX, chunkcoordinates.posY, chunkcoordinates.posZ, (int)(this.villageObj.getVillageRadius() * 0.6f));
            }
        }
        super.updateAITasks();
    }
    
    public boolean canAttackClass(final Class p_70686_1_) {
        return p_70686_1_ != EntityVillager.class && p_70686_1_ != EntityIronGolem.class && p_70686_1_ != EntityIronGolemTitan.class && (!this.isPlayerCreated() || !EntityPlayer.class.isAssignableFrom(p_70686_1_));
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
        float f = (float)this.getAttackValue(3.0);
        if (p_70652_1_ instanceof EntityWitherzilla) {
            f *= 5.0f;
        }
        if (p_70652_1_ instanceof EntityGhastTitan && p_70652_1_.posY > this.posY + 32.0) {
            --p_70652_1_.motionY;
        }
        for (int l = 0; l < 4 + this.rand.nextInt(6); ++l) {
            this.attackChoosenEntity(p_70652_1_, f, this.getKnockbackAmount());
        }
        return true;
    }
    
    @Override
    public boolean attackEntityFrom(final DamageSource source, final float amount) {
        return !this.isEntityInvulnerable() && (!(source.getEntity() instanceof EntityPlayer) || !this.isPlayerCreated()) && !(source.getEntity() instanceof EntityIronGolem) && !(source.getEntity() instanceof EntityIronGolemTitan) && super.attackEntityFrom(source, amount);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void handleHealthUpdate(final byte p_70103_1_) {
        if (p_70103_1_ == 4) {
            this.attackTimer = 10;
            this.playSound("mob.irongolem.throw", 100.0f, 0.5f);
        }
        else if (p_70103_1_ == 11) {
            this.holdRoseTick = 800;
        }
        else {
            super.handleHealthUpdate(p_70103_1_);
        }
    }
    
    public Village getVillage() {
        return this.villageObj;
    }
    
    @SideOnly(Side.CLIENT)
    public int getAttackTimer() {
        return this.attackTimer;
    }
    
    public void setHoldingRose(final boolean p_70851_1_) {
        this.holdRoseTick = (p_70851_1_ ? 800 : 0);
        this.worldObj.setEntityState(this, (byte)11);
    }
    
    @Override
    protected String getHurtSound() {
        return "mob.irongolem.hit";
    }
    
    @Override
    protected String getDeathSound() {
        return "mob.irongolem.death";
    }
    
    protected float getSoundPitch() {
        return this.isChild() ? ((this.rand.nextFloat() - this.rand.nextFloat()) * 0.2f + 1.0f) : ((this.rand.nextFloat() - this.rand.nextFloat()) * 0.2f + 0.5f);
    }
    
    protected void func_145780_a(final int p_145780_1_, final int p_145780_2_, final int p_145780_3_, final Block p_145780_4_) {
        this.playSound("mob.irongolem.walk", 10.0f, 0.5f);
        this.playSound("mob.irongolem.walk", 10.0f, 0.5f);
        this.playSound("mob.irongolem.walk", 10.0f, 0.5f);
        this.playSound("mob.irongolem.walk", 10.0f, 0.5f);
        this.playSound("mob.irongolem.walk", 10.0f, 0.5f);
        this.playSound("mob.irongolem.walk", 10.0f, 0.5f);
        this.playSound("mob.irongolem.walk", 10.0f, 0.5f);
        this.playSound("mob.irongolem.walk", 10.0f, 0.5f);
        this.playSound("thetitans:titanStep", 10.0f, 1.0f);
        this.shakeNearbyPlayerCameras(8.0);
    }
    
    @Override
    protected float getSoundVolume() {
        return 100.0f;
    }
    
    protected void dropFewItems(final boolean p_70628_1_, final int p_70628_2_) {
        for (int l = 0; l < 512 + this.rand.nextInt(512 + p_70628_2_); ++l) {
            this.entityDropItem(new ItemStack(Blocks.iron_block), 12.0f);
        }
        for (int l = 0; l < 128 + this.rand.nextInt(128 + p_70628_2_); ++l) {
            this.entityDropItem(new ItemStack(Blocks.red_flower), 12.0f);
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
    
    public int getHoldRoseTick() {
        return this.holdRoseTick;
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
    public void onDeath(final DamageSource cause) {
        if (!this.isPlayerCreated() && this.attackingPlayer != null && this.villageObj != null) {
            this.villageObj.setReputationForPlayer(this.attackingPlayer.getDisplayName(), -50000);
        }
        super.onDeath(cause);
    }
    
    @Override
    protected void onTitanDeathUpdate() {
        this.dataWatcher.updateObject(6, MathHelper.clamp_float(this.getTitanHealth(), 0.0f, this.getMaxHealth()));
        if (this.getTitanHealth() <= 0.0f) {
            ++this.deathTicks;
            AnimationAPI.sendAnimPacket(this, 10);
            this.setAnimID(10);
            this.setTitanHealth(0.0);
        }
        else {
            this.attackEntityFrom(DamageSource.outOfWorld, 25.0f);
            this.setTitanHealth(this.getTitanHealth());
            this.setHealth(this.getTitanHealth());
            this.deathTicks = 0;
            if (this.getAnimID() == 10) {
                this.setAnimID(0);
            }
        }
        this.motionX *= 0.0;
        this.motionZ *= 0.0;
        this.setAttackTarget(null);
        if (this.deathTicks == 1 && !this.worldObj.isRemote) {
            this.playSound(this.getDeathSound(), this.getSoundVolume(), this.getSoundPitch());
            final ArrayList<?> listp = Lists.newArrayList(this.worldObj.playerEntities);
            if (!listp.isEmpty()) {
                for (Object o : listp) {
                    final Entity entity = (Entity) o;
                    if (entity != null && entity instanceof EntityPlayer) {
                        ((EntityPlayer) entity).triggerAchievement(this.getAchievement());
                    }
                }
            }
        }
        if (this.deathTicks == 1) {
            this.setAnimTick(1);
        }
        if (this.getTitanSizeMultiplier() <= 1.0f) {
            this.setDead();
        }
    }
    
    @Override
    protected String getMinion() {
        return "VillagerGolem";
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
        attackEntitySelector = p_180027_1_ -> p_180027_1_.isEntityAlive() && p_180027_1_ instanceof EntityTitan && !((EntityTitan)p_180027_1_).getWaiting() && ((EntityTitan)p_180027_1_).getAnimID() != 11 && !(p_180027_1_ instanceof EntityGargoyleTitan) && !(p_180027_1_ instanceof EntityIronGolemTitan) && !(p_180027_1_ instanceof EntitySnowGolemTitan);
    }
}
