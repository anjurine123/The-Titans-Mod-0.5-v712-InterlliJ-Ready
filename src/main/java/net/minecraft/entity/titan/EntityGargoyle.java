// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan;

import net.minecraft.world.EnumDifficulty;
import net.minecraft.item.Item;
import net.minecraft.theTitans.init.TitanBlocks;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.entity.Entity;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;
import net.minecraft.util.ChunkCoordinates;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.titan.ai.EntityAINearestTargetTitan;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.titan.ai.EntityAIDefendVillage;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIAttackOnCollide;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.world.World;
import net.minecraft.village.Village;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityGolem;

public class EntityGargoyle extends EntityGolem
{
    public double waypointX;
    public double waypointY;
    public double waypointZ;
    private int attackTimer;
    private int field_175479_bo;
    private EntityLivingBase field_175478_bn;
    private int homeCheckTimer;
    Village villageObj;
    
    public EntityGargoyle(final World p_i1694_1_) {
        super(p_i1694_1_);
        switch (this.getGargoyleType()) {
            default: {
                this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(50.0);
                this.setHealth(50.0f);
                break;
            }
            case 1: {
                this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(30.0);
                this.setHealth(30.0f);
                break;
            }
            case 2: {
                this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(200.0);
                this.setHealth(200.0f);
                break;
            }
            case 3: {
                this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(80.0);
                this.setHealth(80.0f);
                break;
            }
            case 4: {
                this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(100.0);
                this.setHealth(100.0f);
                break;
            }
            case 5: {
                this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(120.0);
                this.setHealth(120.0f);
                break;
            }
            case 6: {
                this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(60.0);
                this.setHealth(60.0f);
                break;
            }
        }
        this.setCurrentItemOrArmor(0, new ItemStack(Blocks.stone));
        this.setSize(0.75f, 2.5f);
        this.getNavigator().setAvoidsWater(true);
        this.tasks.addTask(1, new AIPerch());
        this.tasks.addTask(2, new AIBeamAttack());
        this.tasks.addTask(3, new EntityAIAttackOnCollide(this, 1.0, true));
        this.tasks.addTask(6, new EntityAIWander(this, 0.75));
        this.tasks.addTask(7, new EntityAIWatchClosest(this, EntityPlayer.class, 6.0f));
        this.tasks.addTask(8, new EntityAILookIdle(this));
        this.targetTasks.addTask(0, new EntityAIDefendVillage(this));
        this.targetTasks.addTask(1, new EntityAIHurtByTarget(this, true));
        this.targetTasks.addTask(2, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IMob.mobSelector));
    }
    
    protected void updateAITick() {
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
        super.updateAITick();
    }
    
    public void onDeath(final DamageSource p_70645_1_) {
        if (!this.isPlayerCreated() && this.attackingPlayer != null && this.villageObj != null) {
            this.villageObj.setReputationForPlayer(this.attackingPlayer.getCommandSenderName(), -5);
        }
        super.onDeath(p_70645_1_);
    }
    
    public Village getVillage() {
        return this.villageObj;
    }
    
    public float getBlockPathWeight(final int p_70783_1_, final int p_70783_2_, final int p_70783_3_) {
        return (this.worldObj.getBlock(p_70783_1_, p_70783_2_ - 1, p_70783_3_) == Blocks.planks || this.worldObj.getBlock(p_70783_1_, p_70783_2_ - 1, p_70783_3_) == Blocks.cobblestone) ? 10.0f : (this.worldObj.getLightBrightness(p_70783_1_, p_70783_2_, p_70783_3_) - 0.5f);
    }
    
    public float func_175477_p(final float p_175477_1_) {
        return (this.field_175479_bo + p_175477_1_) / 80.0f;
    }
    
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(13, (byte) 0);
        this.dataWatcher.addObject(16, (byte)0);
        this.dataWatcher.addObject(17, (byte)0);
        this.getDataWatcher().addObject(21, (byte)0);
    }
    
    public int getGargoyleType() {
        return this.dataWatcher.getWatchableObjectByte(13);
    }
    
    public void setGargoyleType(final int p_82201_1_) {
        this.dataWatcher.updateObject(13, (byte)p_82201_1_);
        switch (p_82201_1_) {
            default: {
                this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(50.0);
                this.setHealth(50.0f);
                break;
            }
            case 1: {
                this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(30.0);
                this.setHealth(30.0f);
                break;
            }
            case 2: {
                this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(200.0);
                this.setHealth(200.0f);
                break;
            }
            case 3: {
                this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(80.0);
                this.setHealth(80.0f);
                break;
            }
            case 4: {
                this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(100.0);
                this.setHealth(100.0f);
                break;
            }
            case 5: {
                this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(120.0);
                this.setHealth(120.0f);
                break;
            }
            case 6: {
                this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(60.0);
                this.setHealth(60.0f);
                break;
            }
        }
    }
    
    public void readEntityFromNBT(final NBTTagCompound tagCompund) {
        super.readEntityFromNBT(tagCompund);
        this.setPlayerCreated(tagCompund.getBoolean("PlayerCreated"));
        if (tagCompund.hasKey("GargoyleType", 99)) {
            this.setGargoyleType(tagCompund.getByte("GargoyleType"));
        }
    }
    
    public void writeEntityToNBT(final NBTTagCompound tagCompound) {
        super.writeEntityToNBT(tagCompound);
        tagCompound.setBoolean("PlayerCreated", this.isPlayerCreated());
        tagCompound.setByte("GargoyleType", (byte)this.getGargoyleType());
    }
    
    public void setAggressive(final boolean p_82197_1_) {
        this.getDataWatcher().updateObject(21, (byte)(p_82197_1_ ? 1 : 0));
    }
    
    public boolean getAggressive() {
        return this.getDataWatcher().getWatchableObjectByte(21) == 1;
    }
    
    protected float applyPotionDamageCalculations(final DamageSource p_70672_1_, float p_70672_2_) {
        p_70672_2_ = super.applyPotionDamageCalculations(p_70672_1_, p_70672_2_);
        if (p_70672_1_.getEntity() == this) {
            p_70672_2_ = 0.0f;
        }
        if (p_70672_1_.isExplosion()) {
            p_70672_2_ *= 2.0F;
        }
        if (p_70672_1_.isFireDamage()) {
            p_70672_2_ = 0.0f;
        }
        return p_70672_2_;
    }
    
    public boolean canAttackClass(final Class p_70686_1_) {
        return p_70686_1_ != EntityGargoyle.class && p_70686_1_ != EntityGargoyleTitan.class && (!this.isPlayerCreated() || !EntityPlayer.class.isAssignableFrom(p_70686_1_)) && super.canAttackClass(p_70686_1_);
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
    
    public boolean isAIEnabled() {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public int getAttackTimer() {
        return this.attackTimer;
    }
    
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(32.0);
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.25);
    }
    
    protected int decreaseAirSupply(final int p_70682_1_) {
        return p_70682_1_;
    }
    
    protected void collideWithEntity(final Entity p_82167_1_) {
        if (p_82167_1_ instanceof IMob && this.getRNG().nextInt(20) == 0) {
            this.setAttackTarget((EntityLivingBase)p_82167_1_);
        }
        if (p_82167_1_ instanceof EntityGargoyle && this.getAttackTarget() == null && ((EntityGargoyle)p_82167_1_).getAttackTarget() == null && this.onGround && p_82167_1_.onGround && this.getDistanceSq(((EntityGargoyle)p_82167_1_).waypointX, ((EntityGargoyle)p_82167_1_).waypointY, ((EntityGargoyle)p_82167_1_).waypointZ) < 4.0) {
            ++this.waypointY;
            this.noClip = false;
        }
        super.collideWithEntity(p_82167_1_);
    }
    
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (this.ticksExisted == 1) {
            switch (this.getGargoyleType()) {
                default: {
                    this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(50.0);
                    this.setHealth(50.0f);
                }
                case 1: {
                    this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(30.0);
                    this.setHealth(30.0f);
                }
                case 2: {
                    this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(200.0);
                    this.setHealth(200.0f);
                }
                case 3: {
                    this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(80.0);
                    this.setHealth(80.0f);
                }
                case 4: {
                    this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(100.0);
                    this.setHealth(100.0f);
                }
                case 5: {
                    this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(120.0);
                    this.setHealth(120.0f);
                }
                case 6: {
                    this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(60.0);
                    this.setHealth(60.0f);
                    break;
                }
            }
        }
        if (this.getGargoyleType() == 6) {
            this.worldObj.spawnParticle("flame", this.posX + (this.rand.nextDouble() - 0.5) * this.width, this.posY + this.rand.nextDouble() * this.height, this.posZ + (this.rand.nextDouble() - 0.5) * this.width, 0.0, 0.0, 0.0);
            this.worldObj.spawnParticle("largesmoke", this.posX + (this.rand.nextDouble() - 0.5) * this.width, this.posY + this.rand.nextDouble() * this.height, this.posZ + (this.rand.nextDouble() - 0.5) * this.width, 0.0, 0.0, 0.0);
        }
        if (this.attackTimer > 0) {
            --this.attackTimer;
        }
        if (this.getVillage() != null && !this.worldObj.isRemote && this.getAttackTarget() == null && this.getDistanceSq(this.getVillage().getCenter().posX, this.getVillage().getCenter().posY, this.getVillage().getCenter().posZ) > 1024.0) {
            final double d0 = this.getVillage().getCenter().posX - this.posX;
            final double d2 = this.getVillage().getCenter().posZ - this.posZ;
            final double d3 = d0 * d0 + d2 * d2;
            if (this.posY <= this.getVillage().getCenter().posY + 1.0) {
                this.motionY += 0.6 - this.motionY;
            }
            final double d4 = MathHelper.sqrt_double(d3);
            this.motionX += d0 / d4 * 0.6 - this.motionX;
            this.motionZ += d2 / d4 * 0.6 - this.motionZ;
        }
        if (this.getVillage() != null && !this.worldObj.isRemote && this.getAttackTarget() == null) {
            final List<?> list = this.worldObj.getEntitiesWithinAABB(Entity.class, AxisAlignedBB.getBoundingBox(this.getVillage().getCenter().posX - this.getVillage().getVillageRadius(), this.getVillage().getCenter().posY - 4, this.getVillage().getCenter().posZ - this.getVillage().getVillageRadius(), this.getVillage().getCenter().posX + this.getVillage().getVillageRadius(), this.getVillage().getCenter().posY + 4, this.getVillage().getCenter().posZ + this.getVillage().getVillageRadius()));
            if (list != null && !list.isEmpty() && this.rand.nextInt(2) == 0) {
                for (Object o : list) {
                    final Entity entity = (Entity) o;
                    if (this.isEntityAlive() && entity.isEntityAlive() && this.canAttackClass(entity.getClass()) && entity instanceof EntityLivingBase && entity instanceof IMob) {
                        this.setAttackTarget((EntityLivingBase) entity);
                    }
                }
            }
        }
        if (!this.worldObj.isRemote && this.getAttackTarget() == null) {
            final List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(16.0, 32.0, 16.0));
            if (list != null && !list.isEmpty() && this.rand.nextInt(20) == 0) {
                for (Object o : list) {
                    final Entity entity = (Entity) o;
                    if (this.isEntityAlive() && entity.isEntityAlive() && this.canAttackClass(entity.getClass()) && entity instanceof EntityLivingBase && entity instanceof IMob) {
                        this.setAttackTarget((EntityLivingBase) entity);
                    }
                }
            }
        }
        if (this.getAttackTarget() != null && !this.getAttackTarget().isEntityAlive()) {
            this.setAttackTarget(null);
        }
        if (this.getAttackTarget() == null && this.getNatureBlock(this.worldObj.getBlock((int)this.waypointX, (int)this.waypointY, (int)this.waypointZ)) && this.getNatureBlock(this.worldObj.getBlock((int)this.waypointX, (int)this.waypointY, (int)this.waypointZ)) && this.worldObj.canBlockSeeTheSky((int)this.waypointX, (int)this.waypointY + 1, (int)this.waypointZ)) {
            final double d0 = this.waypointX - this.posX;
            final double d2 = this.waypointY + 1.0 - this.posY;
            final double d5 = this.waypointZ - this.posZ;
            final double d6 = d0 * d0 + d2 * d2 + d5 * d5;
            if (d6 == 4.0) {
                final float renderYawOffset = this.rotationYawHead + 180.0f;
                this.rotationYawHead = renderYawOffset;
                this.rotationYaw = renderYawOffset;
                this.renderYawOffset = renderYawOffset;
            }
            if (d6 > 3.0) {
                final double d7 = MathHelper.sqrt_double(d6);
                this.motionX += d0 / d7 * 0.6 - this.motionX;
                this.motionY += d2 / d7 * 0.6 - this.motionY;
                this.motionZ += d5 / d7 * 0.6 - this.motionZ;
                this.getLookHelper().setLookPosition(this.waypointX, this.waypointY, this.waypointZ, 180.0f, 0.0f);
                final float rotationYawHead = this.rotationYawHead;
                this.rotationYaw = rotationYawHead;
                this.renderYawOffset = rotationYawHead;
                this.noClip = true;
            }
            else {
                this.setLocationAndAngles(this.waypointX + 0.5, this.waypointY + 1.0, this.waypointZ + 0.5, this.rotationYawHead, 40.0f);
                final float rotationYawHead2 = this.rotationYawHead;
                this.rotationYaw = rotationYawHead2;
                this.renderYawOffset = rotationYawHead2;
                this.noClip = false;
                this.extinguish();
                if (this.ticksExisted % ((this.worldObj.getBlock((int)this.posX, (int)this.posY - 1, (int)this.posZ) == this.getFavoriteBlockToPerch()) ? 20 : 40) == 0) {
                    this.heal((this.worldObj.getBlock((int)this.posX, (int)this.posY - 1, (int)this.posZ) == this.getFavoriteBlockToPerch()) ? 2.0f : 1.0f);
                }
            }
        }
        final Entity entity2 = this.getAttackTarget();
        final double move = (entity2 != null) ? (0.2 + this.rand.nextDouble() * 0.6) : 0.6;
        this.setAggressive(entity2 != null);
        if (!this.onGround && this.motionY < 0.0) {
            this.motionY *= move;
        }
        if (!this.worldObj.isRemote && entity2 != null) {
            final double d8 = entity2.posX - this.posX;
            final double d9 = entity2.posZ - this.posZ;
            final double d10 = d8 * d8 + d9 * d9;
            if (d10 > ((this.getGargoyleType() == 3) ? 256.0 : 4.0) && (this.canEntityBeSeen(entity2) || this.isEntityInsideOpaqueBlock() || this.posY <= 0.0)) {
                if (this.posY <= entity2.posY + 1.0) {
                    this.motionY += move - this.motionY;
                }
                final double d11 = MathHelper.sqrt_double(d10);
                this.motionX += d8 / d11 * move - this.motionX;
                this.motionZ += d9 / d11 * move - this.motionZ;
                this.faceEntity(entity2, 180.0f, 40.0f);
                final float rotationYawHead3 = this.rotationYawHead;
                this.rotationYaw = rotationYawHead3;
                this.renderYawOffset = rotationYawHead3;
            }
        }
        if (this.motionX * this.motionX + this.motionZ * this.motionZ > 2.500000277905201E-7 && this.rand.nextInt(5) == 0) {
            final int j = MathHelper.floor_double(this.posX);
            final int k = MathHelper.floor_double(this.posY - 0.20000000298023224 - this.yOffset);
            final int l = MathHelper.floor_double(this.posZ);
            final Block block = this.worldObj.getBlock(j, k, l);
            if (block.getMaterial() != Material.air) {
                this.worldObj.spawnParticle("blockcrack_" + Block.getIdFromBlock(block) + "_" + this.worldObj.getBlockMetadata(j, k, l), this.posX + (this.rand.nextFloat() - 0.5) * this.width, this.boundingBox.minY + 0.1, this.posZ + (this.rand.nextFloat() - 0.5) * this.width, 4.0 * (this.rand.nextFloat() - 0.5), 0.5, (this.rand.nextFloat() - 0.5) * 4.0);
            }
        }
        if (this.getNatureBlock(this.worldObj.getBlock((int)this.waypointX, (int)this.waypointY + 1, (int)this.waypointZ))) {
            ++this.waypointY;
        }
        if (!this.worldObj.isRemote && this.ticksExisted % 10 == 0 && !this.getNatureBlock(this.worldObj.getBlock((int)this.waypointX, (int)this.waypointY, (int)this.waypointZ)) && (this.worldObj.getBlock((int)this.posX, (int)this.posY, (int)this.posZ) != this.getFavoriteBlockToPerch() || this.worldObj.getBlock((int)this.waypointX, (int)this.waypointY, (int)this.waypointZ) != this.getFavoriteBlockToPerch() || this.worldObj.getBlock((int)this.waypointX, (int)this.waypointY + 1, (int)this.waypointZ).getMaterial() != Material.air || this.worldObj.getBlock((int)this.waypointX, (int)this.waypointY + 2, (int)this.waypointZ).getMaterial() != Material.air || !this.worldObj.canBlockSeeTheSky((int)this.waypointX, (int)this.waypointY + 1, (int)this.waypointZ))) {
            final int j = MathHelper.floor_double(this.posY);
            final int i2 = MathHelper.floor_double(this.posX);
            final int j2 = MathHelper.floor_double(this.posZ);
            for (int l2 = -6; l2 <= 6; ++l2) {
                for (int i3 = -6; i3 <= 6; ++i3) {
                    for (int m = -6; m <= 6; ++m) {
                        final int j3 = i2 + l2;
                        final int k2 = j + m;
                        final int l3 = j2 + i3;
                        final Block blockmain = this.worldObj.getBlock(j3, k2, l3);
                        final Block block2 = this.worldObj.getBlock(j3, k2 + 1, l3);
                        final Block block3 = this.worldObj.getBlock(j3, k2 + 2, l3);
                        if (!this.worldObj.isRemote && this.getNatureBlock(blockmain) && ((blockmain == this.getFavoriteBlockToPerch() && this.rand.nextInt(20) == 0) || this.rand.nextInt(300) == 0) && this.worldObj.canBlockSeeTheSky(j3, k2 + 1, l3) && block2.getMaterial() == Material.air && block3.getMaterial() == Material.air) {
                            this.waypointX = j3;
                            this.waypointY = k2;
                            this.waypointZ = l3;
                        }
                    }
                }
            }
        }
    }
    
    public boolean getNatureBlock(final Block block) {
        return (block.isOpaqueCube() || block == this.getFavoriteBlockToPerch()) && block != Blocks.stone && block != Blocks.bedrock && block != Blocks.log && block != Blocks.log2 && block != Blocks.sand && block != Blocks.dirt && block != Blocks.gravel && block != Blocks.grass && block != Blocks.mycelium && block != Blocks.netherrack && block != Blocks.soul_sand;
    }
    
    public boolean getUNNatureBlock(final Block block) {
        return (!block.isOpaqueCube() || block != this.getFavoriteBlockToPerch()) && (block == Blocks.stone || block == Blocks.bedrock || block == Blocks.log || block == Blocks.log2 || block == Blocks.sand || block == Blocks.dirt || block == Blocks.gravel || block == Blocks.grass || block == Blocks.mycelium || block == Blocks.netherrack || block == Blocks.soul_sand);
    }
    
    public Block getFavoriteBlockToPerch() {
        switch (this.getGargoyleType()) {
            default: {
                return TitanBlocks.stoneperch;
            }
            case 1: {
                return TitanBlocks.sandstoneperch;
            }
            case 2: {
                return TitanBlocks.obsidianperch;
            }
            case 3: {
                return TitanBlocks.goldperch;
            }
            case 4: {
                return TitanBlocks.ironperch;
            }
            case 5: {
                return TitanBlocks.endstoneperch;
            }
            case 6: {
                return TitanBlocks.netherbrickperch;
            }
        }
    }
    
    public boolean attackEntityFrom(final DamageSource source, final float amount) {
        return !this.isEntityInvulnerable() && source != DamageSource.inWall && source != DamageSource.drown && source != DamageSource.onFire && source != DamageSource.inFire && (source.getEntity() == null || !(source.getEntity() instanceof EntityGargoyleTitan)) && super.attackEntityFrom(source, amount);
    }
    
    public boolean attackEntityAsMob(final Entity p_70652_1_) {
        this.attackTimer = 10;
        this.worldObj.setEntityState(this, (byte)4);
        final boolean flag = p_70652_1_.attackEntityFrom(DamageSource.causeMobDamage(this), (this.getGargoyleType() == 6) ? 14.0f : ((this.getGargoyleType() == 5) ? 26.0f : ((this.getGargoyleType() == 4) ? 14.0f : ((this.getGargoyleType() == 3) ? 20.0f : ((this.getGargoyleType() == 2) ? 18.0f : ((this.getGargoyleType() == 1) ? 4.0f : 8.0f))))));
        this.swingItem();
        if (flag) {
            switch (this.getGargoyleType()) {
                default: {
                    p_70652_1_.motionY += 0.3;
                    break;
                }
                case 1: {
                    p_70652_1_.motionY += 0.15;
                    break;
                }
                case 2: {
                    p_70652_1_.motionY += 0.5;
                    break;
                }
                case 3: {
                    p_70652_1_.motionY += 0.6;
                    this.playSound("mob.zombie.remedy", 1.0f + this.rand.nextFloat(), this.rand.nextFloat() * 0.7f + 0.3f);
                    break;
                }
                case 4: {
                    p_70652_1_.motionY += 0.4;
                    break;
                }
                case 5: {
                    p_70652_1_.motionY += 0.5;
                    break;
                }
                case 6: {
                    p_70652_1_.motionY += 0.3;
                    p_70652_1_.setFire(10);
                    break;
                }
            }
        }
        this.playSound("mob.irongolem.throw", 1.0f, 1.0f);
        return flag && this.attackTime <= 0;
    }
    
    @SideOnly(Side.CLIENT)
    public void handleHealthUpdate(final byte p_70103_1_) {
        if (p_70103_1_ == 4) {
            this.attackTimer = 10;
            this.playSound("mob.irongolem.throw", 1.0f, 1.0f);
        }
        else {
            super.handleHealthUpdate(p_70103_1_);
        }
    }
    
    protected String getLivingSound() {
        return this.getNatureBlock(this.worldObj.getBlock(MathHelper.floor_double(this.posX), MathHelper.floor_double(this.boundingBox.minY - 0.5), MathHelper.floor_double(this.posZ))) ? null : "thetitans:gargoyleLiving";
    }
    
    protected String getHurtSound() {
        return "thetitans:gargoyleGrunt";
    }
    
    protected String getDeathSound() {
        return "thetitans:gargoyleDeath";
    }
    
    protected void func_145780_a(final int p_145780_1_, final int p_145780_2_, final int p_145780_3_, final Block p_145780_4_) {
        this.playSound("mob.irongolem.walk", 1.0f, 1.0f);
    }
    
    public boolean func_175474_cn() {
        return this.dataWatcher.getWatchableObjectInt(17) != 0;
    }
    
    public EntityLivingBase getTargetedEntity() {
        if (!this.func_175474_cn()) {
            return null;
        }
        if (!this.worldObj.isRemote) {
            return this.getAttackTarget();
        }
        if (this.field_175478_bn != null) {
            return this.field_175478_bn;
        }
        final Entity entity = this.worldObj.getEntityByID(this.dataWatcher.getWatchableObjectInt(17));
        if (entity instanceof EntityLivingBase) {
            return this.field_175478_bn = (EntityLivingBase)entity;
        }
        return null;
    }
    
    protected void dropFewItems(final boolean p_70628_1_, final int p_70628_2_) {
        final int j = this.rand.nextInt(5);
        switch (this.getGargoyleType()) {
            default: {
                for (int k = 0; k < j; ++k) {
                    this.func_145778_a(Item.getItemFromBlock(Blocks.stone), 1, 0.0f);
                }
                break;
            }
            case 1: {
                for (int k = 0; k < j; ++k) {
                    this.func_145778_a(Item.getItemFromBlock(Blocks.sandstone), 1, 0.0f);
                }
                break;
            }
            case 2: {
                for (int k = 0; k < j; ++k) {
                    this.func_145778_a(Item.getItemFromBlock(Blocks.obsidian), 1, 0.0f);
                }
                break;
            }
            case 3: {
                for (int k = 0; k < j; ++k) {
                    this.func_145778_a(Item.getItemFromBlock(Blocks.gold_block), 1, 0.0f);
                }
                break;
            }
            case 4: {
                for (int k = 0; k < j; ++k) {
                    this.func_145778_a(Item.getItemFromBlock(Blocks.iron_block), 1, 0.0f);
                }
                break;
            }
            case 5: {
                for (int k = 0; k < j; ++k) {
                    this.func_145778_a(Item.getItemFromBlock(Blocks.end_stone), 1, 0.0f);
                }
                break;
            }
            case 6: {
                for (int k = 0; k < j; ++k) {
                    this.func_145778_a(Item.getItemFromBlock(Blocks.nether_brick), 1, 0.0f);
                }
                break;
            }
        }
    }
    
    class AIBeamAttack extends EntityAIBase
    {
        private final EntityGargoyle field_179456_a;
        private int field_179455_b;
        
        public AIBeamAttack() {
            this.field_179456_a = EntityGargoyle.this;
            this.setMutexBits(3);
        }
        
        public boolean shouldExecute() {
            final EntityLivingBase entitylivingbase = this.field_179456_a.getAttackTarget();
            return entitylivingbase != null && entitylivingbase.isEntityAlive() && this.field_179456_a.getGargoyleType() == 3;
        }
        
        public boolean continueExecuting() {
            return super.continueExecuting() && this.field_179456_a.getAttackTarget() != null && this.field_179456_a.getGargoyleType() == 3;
        }
        
        public void startExecuting() {
            this.field_179455_b = -10;
            this.field_179456_a.getNavigator().clearPathEntity();
            this.field_179456_a.getLookHelper().setLookPositionWithEntity(this.field_179456_a.getAttackTarget(), 90.0f, 90.0f);
            this.field_179456_a.isAirBorne = true;
        }
        
        public void resetTask() {
            this.field_179456_a.setAttackTarget(null);
        }
        
        public void updateTask() {
            final EntityLivingBase entitylivingbase = this.field_179456_a.getAttackTarget();
            this.field_179456_a.getNavigator().clearPathEntity();
            this.field_179456_a.getLookHelper().setLookPositionWithEntity(entitylivingbase, 90.0f, 90.0f);
            if (!this.field_179456_a.canEntityBeSeen(entitylivingbase)) {
                this.field_179456_a.setAttackTarget(null);
            }
            else {
                ++this.field_179455_b;
                final EntityGargoyle field_179456_a = this.field_179456_a;
                final EntityGargoyle field_179456_a2 = this.field_179456_a;
                final float rotationYawHead = this.field_179456_a.rotationYawHead;
                field_179456_a2.rotationYaw = rotationYawHead;
                field_179456_a.renderYawOffset = rotationYawHead;
                if (this.field_179455_b > 0) {
                    entitylivingbase.attackEntityFrom(DamageSource.magic, 1.0f);
                    entitylivingbase.setFire(1 + this.field_179455_b);
                }
                if (this.field_179455_b == 0) {
                    this.field_179456_a.worldObj.setEntityState(this.field_179456_a, (byte)21);
                }
                else if (this.field_179455_b >= 60) {
                    float f = 12.0f;
                    if (this.field_179456_a.worldObj.difficultySetting == EnumDifficulty.HARD) {
                        f += 4.0f;
                    }
                    this.field_179456_a.attackEntityAsMob(entitylivingbase);
                    entitylivingbase.attackEntityFrom(DamageSource.causeIndirectMagicDamage(this.field_179456_a, this.field_179456_a), f);
                    this.field_179456_a.setAttackTarget(null);
                }
                else {}
                super.updateTask();
            }
        }
    }
    
    class AIPerch extends EntityAIBase
    {
        public AIPerch() {
            this.setMutexBits(7);
        }
        
        public boolean shouldExecute() {
            final Block blockmain = EntityGargoyle.this.worldObj.getBlock((int)EntityGargoyle.this.waypointX, (int)EntityGargoyle.this.waypointY, (int)EntityGargoyle.this.waypointZ);
            return EntityGargoyle.this.getNatureBlock(blockmain) && EntityGargoyle.this.getAttackTarget() == null;
        }
    }
}
