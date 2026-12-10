// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.projectile;

import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;
import java.util.List;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.init.Blocks;
import net.minecraft.block.BlockGlass;
import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.network.play.server.S2BPacketChangeGameState;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.titan.minion.EntitySkeletonMinion;
import net.minecraft.entity.titan.minion.IMinion;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.titan.EntityTitan;
import net.minecraft.theTitans.common.api.DamageSourceExtra;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.entity.titan.EntitySkeletonTitan;
import net.minecraft.util.Vec3;
import net.minecraft.block.material.Material;
import net.mrbt0907.utils.Maths;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;
import net.minecraft.block.Block;

public class EntityHarcadiumArrow extends EntityArrow
{
    private int xTile;
    private int yTile;
    private int zTile;
    private Block inTile;
    private int inData;
    private boolean inGround;
    public int canBePickedUp;
    public int arrowShake;
    public Entity shootingEntity;
    private int ticksInGround;
    private int ticksInAir;
    private double damage;
    private int knockbackStrength;
    private int piercing;
    private Entity pierced;
    
    public EntityHarcadiumArrow(final World worldIn) {
        super(worldIn);
        this.xTile = -1;
        this.yTile = -1;
        this.zTile = -1;
        this.damage = 50.0;
        this.piercing = 0;
        this.renderDistanceWeight = 10.0;
        this.setSize(0.5f, 0.5f);
    }
    
    public EntityHarcadiumArrow(final World worldIn, final double x, final double y, final double z) {
        super(worldIn);
        this.xTile = -1;
        this.yTile = -1;
        this.zTile = -1;
        this.damage = 50.0;
        this.piercing = 0;
        this.renderDistanceWeight = 10.0;
        this.setSize(0.5f, 0.5f);
        this.setPosition(x, y, z);
    }
    
    public EntityHarcadiumArrow(final World worldIn, final EntityLivingBase shooter, final EntityLivingBase p_i1755_3_, final float p_i1755_4_, final float p_i1755_5_) {
        super(worldIn);
        this.xTile = -1;
        this.yTile = -1;
        this.zTile = -1;
        this.damage = 50.0;
        this.piercing = 0;
        this.renderDistanceWeight = 10.0;
        this.shootingEntity = shooter;
        if (shooter instanceof EntityPlayer) {
            this.canBePickedUp = 1;
        }
        this.posY = shooter.posY + shooter.getEyeHeight() - 0.10000000149011612;
        final double d0 = p_i1755_3_.posX - shooter.posX;
        final double d2 = p_i1755_3_.boundingBox.minY + p_i1755_3_.height / 3.0f - this.posY;
        final double d3 = p_i1755_3_.posZ - shooter.posZ;
        final double d4 = MathHelper.sqrt_double(d0 * d0 + d3 * d3);
        if (d4 >= 1.0E-7) {
            final float f2 = (float)(Math.atan2(d3, d0) * 180.0 / 3.141592653589793) - 90.0f;
            final float f3 = (float)(-(Math.atan2(d2, d4) * 180.0 / 3.141592653589793));
            final double d5 = d0 / d4;
            final double d6 = d3 / d4;
            this.setLocationAndAngles(shooter.posX + d5, this.posY, shooter.posZ + d6, f2, f3);
            final float f4 = (float)(d4 * 0.20000000298023224);
            this.setThrowableHeading(d0, d2 + f4, d3, p_i1755_4_, p_i1755_5_);
        }
    }
    
    public EntityHarcadiumArrow(final World worldIn, final EntityLivingBase shooter, final float p_i1756_3_) {
        super(worldIn);
        this.xTile = -1;
        this.yTile = -1;
        this.zTile = -1;
        this.damage = 50.0;
        this.piercing = 0;
        this.renderDistanceWeight = 10.0;
        this.shootingEntity = shooter;
        if (shooter instanceof EntityPlayer) {
            this.canBePickedUp = 1;
        }
        this.setSize(0.5f, 0.5f);
        this.setLocationAndAngles(shooter.posX, shooter.posY + shooter.getEyeHeight(), shooter.posZ, shooter.rotationYaw, shooter.rotationPitch);
        this.posX -= MathHelper.cos(this.rotationYaw / 180.0f * 3.1415927f) * 0.16f;
        this.posY -= 0.10000000149011612;
        this.posZ -= MathHelper.sin(this.rotationYaw / 180.0f * 3.1415927f) * 0.16f;
        this.setPosition(this.posX, this.posY, this.posZ);
        this.motionX = -MathHelper.sin(this.rotationYaw / 180.0f * 3.1415927f) * MathHelper.cos(this.rotationPitch / 180.0f * 3.1415927f);
        this.motionZ = MathHelper.cos(this.rotationYaw / 180.0f * 3.1415927f) * MathHelper.cos(this.rotationPitch / 180.0f * 3.1415927f);
        this.motionY = -MathHelper.sin(this.rotationPitch / 180.0f * 3.1415927f);
        this.setThrowableHeading(this.motionX, this.motionY, this.motionZ, p_i1756_3_ * 1.5f, 1.0f);
    }
    
    protected void entityInit() {
        this.dataWatcher.addObject(16, (byte)0);
        this.dataWatcher.addObject(19, 0);
    }
    
    public int getArrowType() {
        return this.dataWatcher.getWatchableObjectInt(19);
    }
    
    public void setArrowType(final int type) {
        this.noClip = (type == 3);
        this.dataWatcher.updateObject(19, type);
    }
    
    public void setThrowableHeading(double x, double y, double z, final float velocity, final float inaccuracy) {
        final float f2 = MathHelper.sqrt_double(x * x + y * y + z * z);
        x /= f2;
        y /= f2;
        z /= f2;
        x += this.rand.nextGaussian() * (this.rand.nextBoolean() ? -1 : 1) * 0.007499999832361937 * inaccuracy;
        y += this.rand.nextGaussian() * (this.rand.nextBoolean() ? -1 : 1) * 0.007499999832361937 * inaccuracy;
        z += this.rand.nextGaussian() * (this.rand.nextBoolean() ? -1 : 1) * 0.007499999832361937 * inaccuracy;
        x *= velocity;
        y *= velocity;
        z *= velocity;
        this.motionX = x;
        this.motionY = y;
        this.motionZ = z;
        final float f3 = MathHelper.sqrt_double(x * x + z * z);
        final float n = (float)(Math.atan2(x, z) * 180.0 / 3.141592653589793);
        this.rotationYaw = n;
        this.prevRotationYaw = n;
        final float n2 = (float)(Math.atan2(y, f3) * 180.0 / 3.141592653589793);
        this.rotationPitch = n2;
        this.prevRotationPitch = n2;
        this.ticksInGround = 0;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180426_a(final double p_180426_1_, final double p_180426_3_, final double p_180426_5_, final float p_180426_7_, final float p_180426_8_, final int p_180426_9_, final boolean p_180426_10_) {
        this.setPosition(p_180426_1_, p_180426_3_, p_180426_5_);
        this.setRotation(p_180426_7_, p_180426_8_);
    }
    
    @SideOnly(Side.CLIENT)
    public void setVelocity(final double x, final double y, final double z) {
        this.motionX = x;
        this.motionY = y;
        this.motionZ = z;
        if (this.prevRotationPitch == 0.0f && this.prevRotationYaw == 0.0f) {
            final float f = MathHelper.sqrt_double(x * x + z * z);
            final float n = (float)(Math.atan2(x, z) * 180.0 / 3.141592653589793);
            this.rotationYaw = n;
            this.prevRotationYaw = n;
            final float n2 = (float)(Math.atan2(y, f) * 180.0 / 3.141592653589793);
            this.rotationPitch = n2;
            this.prevRotationPitch = n2;
            this.prevRotationPitch = this.rotationPitch;
            this.prevRotationYaw = this.rotationYaw;
            this.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, this.rotationPitch);
            this.ticksInGround = 0;
        }
    }
    
    public void onUpdate() {
        this.onEntityUpdate();
        final Maths.Vec3 vector = new Maths.Vec3(this.motionX, this.motionY, this.motionZ);
        if (this.worldObj.isRemote && this.getArrowType() == 1) {
            if (!this.inGround && vector.speed() > 0.1) {
                for (int i = 0; i < 2; ++i) {
                    this.worldObj.spawnParticle("largesmoke", this.posX + this.motionX * i / 4.0, this.posY + this.motionY * i / 4.0, this.posZ + this.motionZ * i / 4.0, -(vector.vecX * 0.25), -(vector.vecY * 0.25), -(vector.vecZ * 0.25));
                }
            }
            else if (this.ticksExisted % 2 == 0) {
                for (int i = 0; i < 2; ++i) {
                    this.worldObj.spawnParticle("smoke", this.posX + Maths.random(-0.05, 0.05), this.posY + Maths.random(-0.05, 0.05), this.posZ + Maths.random(-0.05, 0.05), 0.0, 0.0, 0.0);
                }
            }
        }
        if (this.prevRotationPitch == 0.0f && this.prevRotationYaw == 0.0f) {
            final float f = MathHelper.sqrt_double(this.motionX * this.motionX + this.motionZ * this.motionZ);
            final float n = (float)(Math.atan2(this.motionX, this.motionZ) * 180.0 / 3.141592653589793);
            this.rotationYaw = n;
            this.prevRotationYaw = n;
            final float n2 = (float)(Math.atan2(this.motionY, f) * 180.0 / 3.141592653589793);
            this.rotationPitch = n2;
            this.prevRotationPitch = n2;
        }
        final Block block = this.worldObj.getBlock(this.xTile, this.yTile, this.zTile);
        if (this.getArrowType() != 2 && block.getMaterial() != Material.air) {
            block.setBlockBoundsBasedOnState(this.worldObj, this.xTile, this.yTile, this.zTile);
            final AxisAlignedBB axisalignedbb = block.getCollisionBoundingBoxFromPool(this.worldObj, this.xTile, this.yTile, this.zTile);
            if (axisalignedbb != null && axisalignedbb.isVecInside(Vec3.createVectorHelper(this.posX, this.posY, this.posZ))) {
                this.inGround = true;
            }
        }
        if (this.arrowShake > 0) {
            --this.arrowShake;
        }
        if (this.inGround) {
            final int j = this.worldObj.getBlockMetadata(this.xTile, this.yTile, this.zTile);
            if (block == this.inTile && j == this.inData) {
                ++this.ticksInGround;
                if (this.shootingEntity != null && (this.shootingEntity instanceof EntitySkeletonTitan || (this.shootingEntity instanceof EntityLivingBase && ((EntityLivingBase)this.shootingEntity).getHeldItem() != null && EnchantmentHelper.getEnchantmentLevel(Enchantment.infinity.effectId, ((EntityLivingBase)this.shootingEntity).getHeldItem()) > 0))) {
                    this.worldObj.newExplosion(this, this.posX, this.posY, this.posZ, 1.0f + this.rand.nextFloat() * 7.0f, false, this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing"));
                    this.setDead();
                }
                if (this.ticksInGround >= 1200 || (this.ticksInGround >= 100 && !(this.shootingEntity instanceof EntityPlayer))) {
                    this.setDead();
                }
            }
            else {
                this.inGround = false;
                this.motionX *= this.rand.nextFloat() * 0.2f;
                this.motionY *= this.rand.nextFloat() * 0.2f;
                this.motionZ *= this.rand.nextFloat() * 0.2f;
                this.ticksInGround = 0;
                this.ticksInAir = 0;
            }
        }
        else {
            ++this.ticksInAir;
            Vec3 vec31 = Vec3.createVectorHelper(this.posX, this.posY, this.posZ);
            Vec3 vec32 = Vec3.createVectorHelper(this.posX + this.motionX, this.posY + this.motionY, this.posZ + this.motionZ);
            MovingObjectPosition movingobjectposition = this.worldObj.func_147447_a(vec31, vec32, false, true, false);
            vec31 = Vec3.createVectorHelper(this.posX, this.posY, this.posZ);
            vec32 = Vec3.createVectorHelper(this.posX + this.motionX, this.posY + this.motionY, this.posZ + this.motionZ);
            if (movingobjectposition != null) {
                vec32 = Vec3.createVectorHelper(movingobjectposition.hitVec.xCoord, movingobjectposition.hitVec.yCoord, movingobjectposition.hitVec.zCoord);
            }
            Entity entity = null;
            final List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.addCoord(this.motionX, this.motionY, this.motionZ).expand(1.0, 1.0, 1.0));
            double d0 = 0.0;
            for (Object o : list) {
                final Entity entity2 = (Entity) o;
                if (entity2 != this.pierced && entity2.canBeCollidedWith() && (entity2 != this.shootingEntity || this.ticksInAir >= 5)) {
                    final float f2 = 0.3f;
                    final AxisAlignedBB axisalignedbb2 = entity2.boundingBox.expand(f2, f2, f2);
                    final MovingObjectPosition movingobjectposition2 = axisalignedbb2.calculateIntercept(vec31, vec32);
                    if (movingobjectposition2 != null) {
                        final double d2 = vec31.distanceTo(movingobjectposition2.hitVec);
                        if (d2 < d0 || d0 == 0.0) {
                            entity = entity2;
                            d0 = d2;
                        }
                    }
                }
            }
            if (entity != null) {
                movingobjectposition = new MovingObjectPosition(entity);
            }
            if (movingobjectposition != null && movingobjectposition.entityHit != null && movingobjectposition.entityHit instanceof EntityPlayer) {
                final EntityPlayer entityplayer = (EntityPlayer)movingobjectposition.entityHit;
                if (entityplayer.capabilities.disableDamage || (this.shootingEntity instanceof EntityPlayer && !((EntityPlayer)this.shootingEntity).canAttackPlayer(entityplayer))) {
                    movingobjectposition = null;
                }
            }
            if (movingobjectposition != null) {
                if (movingobjectposition.entityHit != null) {
                    if (this.canHitEntity(movingobjectposition.entityHit)) {
                        DamageSource damagesource = DamageSourceExtra.causeHarcadiumArrowDamage(this, (this.shootingEntity != null) ? this.shootingEntity : this);
                        final float f3 = MathHelper.sqrt_double(this.motionX * this.motionX + this.motionY * this.motionY + this.motionZ * this.motionZ);
                        float l = (float)this.getDamage();
                        if (this.getArrowType() != 3 && (movingobjectposition.entityHit instanceof EntityTitan || movingobjectposition.entityHit.getEyeHeight() >= 6.0f)) {
                            if (this.shootingEntity != null) {
                                damagesource = DamageSourceExtra.causeAntiTitanDamage(this.shootingEntity);
                            }
                            l *= TheTitans.getBonusDamageVSGiantMobs(movingobjectposition.entityHit instanceof EntityTitan);
                            movingobjectposition.entityHit.playSound("thetitans:titanpunch", 10.0f, 1.0f);
                        }
                        if (this.getArrowType() != 3 && movingobjectposition.entityHit instanceof IMinion && TheTitans.isHeraldLevel(((IMinion)movingobjectposition.entityHit).getMinionType())) {
                            if (this.shootingEntity != null) {
                                damagesource = DamageSourceExtra.causeAntiTitanDamage(this.shootingEntity);
                            }
                            switch (((IMinion)movingobjectposition.entityHit).getMinionType()) {
                                case LORD: {
                                    l *= TheTitans.getBonusDamageVSGiantMobs(true) * 0.1f;
                                    break;
                                }
                                case GRANDMASTER: {
                                    l *= TheTitans.getBonusDamageVSGiantMobs(true) * 0.01f;
                                    break;
                                }
                                case ARBITRATOR: {
                                    l *= TheTitans.getBonusDamageVSGiantMobs(true) * 0.001f;
                                    break;
                                }
                                default: {
                                    l *= TheTitans.getBonusDamageVSGiantMobs(true) * 1.0E-4f;
                                    break;
                                }
                            }
                            movingobjectposition.entityHit.playSound("thetitans:titanpunch", 10.0f, 1.0f);
                        }
                        if (this.getIsCritical()) {
                            l *= 2.0f;
                        }
                        if (this.isBurning()) {
                            movingobjectposition.entityHit.setFire(150);
                        }
                        if (movingobjectposition.entityHit.attackEntityFrom(damagesource, f3 * l)) {
                            if (movingobjectposition.entityHit instanceof EntityLivingBase) {
                                final EntityLivingBase entitylivingbase = (EntityLivingBase)movingobjectposition.entityHit;
                                if (this.getArrowType() == 3 && this.shootingEntity instanceof EntitySkeletonMinion && ((EntitySkeletonMinion)this.shootingEntity).getMinionTypeInt() >= 3) {
                                    ((EntitySkeletonMinion)this.shootingEntity).attackEntityAsMob(entitylivingbase);
                                }
                                if (!this.worldObj.isRemote) {
                                    entitylivingbase.setArrowCountInEntity(entitylivingbase.getArrowCountInEntity() + 1);
                                }
                                if (this.knockbackStrength > 0) {
                                    final float f4 = MathHelper.sqrt_double(this.motionX * this.motionX + this.motionZ * this.motionZ);
                                    if (f4 > 0.0f) {
                                        movingobjectposition.entityHit.addVelocity(this.motionX * this.knockbackStrength * 1.5 / f4, 0.75, this.motionZ * this.knockbackStrength * 1.5 / f4);
                                    }
                                }
                                if (this.shootingEntity instanceof EntityLivingBase) {
                                    EnchantmentHelper.func_151384_a(entitylivingbase, this.shootingEntity);
                                    EnchantmentHelper.func_151385_b((EntityLivingBase)this.shootingEntity, entitylivingbase);
                                }
                                if (this.shootingEntity != null && movingobjectposition.entityHit != this.shootingEntity && movingobjectposition.entityHit instanceof EntityPlayer && this.shootingEntity instanceof EntityPlayerMP) {
                                    ((EntityPlayerMP)this.shootingEntity).playerNetServerHandler.sendPacket(new S2BPacketChangeGameState(6, 0.0f));
                                }
                            }
                            this.playSound("random.bowhit", 1.0f, 1.2f / (this.rand.nextFloat() * 0.2f + 0.9f));
                            if (movingobjectposition.entityHit.isEntityAlive()) {
                                ++this.piercing;
                            }
                            if (!(movingobjectposition.entityHit instanceof EntityEnderman) && (this.getArrowType() == 3 || this.getArrowType() == 2 || (this.getArrowType() == 1 && this.piercing > 9) || this.piercing > 4)) {
                                this.setDead();
                                if (this.canBePickedUp == 1) {
                                    switch (this.getArrowType()) {
                                        case 1: {
                                            movingobjectposition.entityHit.dropItem(TitanItems.withreniumArrow, 1);
                                            break;
                                        }
                                        case 2: {
                                            movingobjectposition.entityHit.dropItem(TitanItems.voidArrow, 1);
                                            break;
                                        }
                                        case 3: {
                                            break;
                                        }
                                        default: {
                                            movingobjectposition.entityHit.dropItem(TitanItems.harcadiumArrow, 1);
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                else if (this.getArrowType() != 3) {
                    this.xTile = movingobjectposition.blockX;
                    this.yTile = movingobjectposition.blockY;
                    this.zTile = movingobjectposition.blockZ;
                    this.inTile = this.worldObj.getBlock(this.xTile, this.yTile, this.zTile);
                    this.inData = this.worldObj.getBlockMetadata(this.xTile, this.yTile, this.zTile);
                    if (this.inTile instanceof BlockGlass) {
                        this.playSound("dig.glass", 1.0f, 1.0f / (this.rand.nextFloat() * 0.2f + 0.9f));
                        this.worldObj.setBlock(this.xTile, this.yTile, this.zTile, Blocks.air);
                    }
                    else {
                        this.motionX = (float)(movingobjectposition.hitVec.xCoord - this.posX);
                        this.motionY = (float)(movingobjectposition.hitVec.yCoord - this.posY);
                        this.motionZ = (float)(movingobjectposition.hitVec.zCoord - this.posZ);
                        final float f5 = MathHelper.sqrt_double(this.motionX * this.motionX + this.motionY * this.motionY + this.motionZ * this.motionZ);
                        this.posX -= this.motionX / f5 * 0.05000000074505806;
                        this.posY -= this.motionY / f5 * 0.05000000074505806;
                        this.posZ -= this.motionZ / f5 * 0.05000000074505806;
                        this.inGround = true;
                        this.arrowShake = 7;
                        this.playSound("random.bowhit", 1.0f, 1.2f / (this.rand.nextFloat() * 0.2f + 0.9f));
                        this.setIsCritical(false);
                        if (this.inTile.getMaterial() != Material.air) {
                            this.inTile.onEntityCollidedWithBlock(this.worldObj, this.xTile, this.yTile, this.zTile, this);
                        }
                    }
                }
            }
            if (this.getArrowType() == 3) {
                if (this.getIsCritical()) {
                    for (int k = 0; k < 4; ++k) {
                        this.worldObj.spawnParticle("critMagic", this.posX + this.motionX * k / 4.0, this.posY + this.motionY * k / 4.0, this.posZ + this.motionZ * k / 4.0, -this.motionX, -this.motionY + 0.2, -this.motionZ);
                    }
                }
                for (int k = 0; k < 4; ++k) {
                    this.worldObj.spawnParticle("crit", this.posX + this.motionX * k / 4.0, this.posY + this.motionY * k / 4.0, this.posZ + this.motionZ * k / 4.0, -this.motionX, -this.motionY + 0.2, -this.motionZ);
                }
            }
            this.posX += this.motionX;
            this.posY += this.motionY;
            this.posZ += this.motionZ;
            final float f5 = MathHelper.sqrt_double(this.motionX * this.motionX + this.motionZ * this.motionZ);
            this.rotationYaw = (float)(Math.atan2(this.motionX, this.motionZ) * 180.0 / 3.141592653589793);
            this.rotationPitch = (float)(Math.atan2(this.motionY, f5) * 180.0 / 3.141592653589793);
            while (this.rotationPitch - this.prevRotationPitch < -180.0f) {
                this.prevRotationPitch -= 360.0f;
            }
            while (this.rotationPitch - this.prevRotationPitch >= 180.0f) {
                this.prevRotationPitch += 360.0f;
            }
            while (this.rotationYaw - this.prevRotationYaw < -180.0f) {
                this.prevRotationYaw -= 360.0f;
            }
            while (this.rotationYaw - this.prevRotationYaw >= 180.0f) {
                this.prevRotationYaw += 360.0f;
            }
            this.rotationPitch = this.prevRotationPitch + (this.rotationPitch - this.prevRotationPitch) * 0.2f;
            this.rotationYaw = this.prevRotationYaw + (this.rotationYaw - this.prevRotationYaw) * 0.2f;
            float f6 = 0.99f;
            final float f2 = 0.05f;
            if (this.isInWater()) {
                for (int m = 0; m < 4; ++m) {
                    final float f4 = 0.25f;
                    this.worldObj.spawnParticle("bubble", this.posX - this.motionX * f4, this.posY - this.motionY * f4, this.posZ - this.motionZ * f4, this.motionX, this.motionY, this.motionZ);
                }
                f6 = 0.8f;
            }
            if (this.isWet()) {
                this.extinguish();
            }
            this.motionX *= f6;
            this.motionY *= f6;
            this.motionZ *= f6;
            this.motionY -= f2;
            this.setPosition(this.posX, this.posY, this.posZ);
            this.func_145775_I();
        }
    }
    
    private boolean canHitEntity(final Entity entityHit) {
        return !TheTitans.isQuackos(entityHit) && (this.shootingEntity == null || ((!(this.shootingEntity instanceof EntitySkeletonMinion) || !(entityHit instanceof EntitySkeletonMinion)) && (!(this.shootingEntity instanceof EntitySkeletonTitan) || ((EntitySkeletonTitan)this.shootingEntity).canAttackClass(entityHit.getClass()))));
    }
    
    public void writeEntityToNBT(final NBTTagCompound p_70014_1_) {
        p_70014_1_.setShort("xTile", (short)this.xTile);
        p_70014_1_.setShort("yTile", (short)this.yTile);
        p_70014_1_.setShort("zTile", (short)this.zTile);
        p_70014_1_.setShort("life", (short)this.ticksInGround);
        p_70014_1_.setByte("inTile", (byte)Block.getIdFromBlock(this.inTile));
        p_70014_1_.setByte("inData", (byte)this.inData);
        p_70014_1_.setByte("shake", (byte)this.arrowShake);
        p_70014_1_.setByte("inGround", (byte)(this.inGround ? 1 : 0));
        p_70014_1_.setByte("pickup", (byte)this.canBePickedUp);
        p_70014_1_.setDouble("damage", this.getDamage());
        p_70014_1_.setInteger("ArrowType", this.getArrowType());
    }
    
    public void readEntityFromNBT(final NBTTagCompound p_70037_1_) {
        this.setArrowType(p_70037_1_.getInteger("ArrowType"));
        this.xTile = p_70037_1_.getShort("xTile");
        this.yTile = p_70037_1_.getShort("yTile");
        this.zTile = p_70037_1_.getShort("zTile");
        this.ticksInGround = p_70037_1_.getShort("life");
        this.inTile = Block.getBlockById(p_70037_1_.getByte("inTile") & 0xFF);
        this.inData = (p_70037_1_.getByte("inData") & 0xFF);
        this.arrowShake = (p_70037_1_.getByte("shake") & 0xFF);
        this.inGround = (p_70037_1_.getByte("inGround") == 1);
        if (p_70037_1_.hasKey("damage", 99)) {
            this.setDamage(p_70037_1_.getDouble("damage"));
        }
        if (p_70037_1_.hasKey("pickup", 99)) {
            this.canBePickedUp = p_70037_1_.getByte("pickup");
        }
        else if (p_70037_1_.hasKey("player", 99)) {
            this.canBePickedUp = (p_70037_1_.getBoolean("player") ? 1 : 0);
        }
    }
    
    public void onCollideWithPlayer(final EntityPlayer entityIn) {
        if (!this.worldObj.isRemote && this.inGround && this.arrowShake <= 0) {
            boolean flag = this.canBePickedUp == 1 || (this.canBePickedUp == 2 && entityIn.capabilities.isCreativeMode);
            if (this.canBePickedUp == 1 && !entityIn.inventory.addItemStackToInventory(new ItemStack((this.getArrowType() == 2) ? TitanItems.voidArrow : ((this.getArrowType() == 1) ? TitanItems.withreniumArrow : TitanItems.harcadiumArrow), 1))) {
                flag = false;
            }
            if (flag) {
                this.playSound("random.pop", 0.2f, ((this.rand.nextFloat() - this.rand.nextFloat()) * 0.7f + 1.0f) * 2.0f);
                entityIn.onItemPickup(this, 1);
                this.setDead();
            }
        }
    }
    
    protected boolean canTriggerWalking() {
        return false;
    }
    
    public void setDamage(final double p_70239_1_) {
        this.damage = p_70239_1_;
    }
    
    public double getDamage() {
        return this.damage;
    }
    
    public void setKnockbackStrength(final int p_70240_1_) {
        this.knockbackStrength = p_70240_1_;
    }
    
    public boolean canAttackWithItem() {
        return false;
    }
    
    public void setIsCritical(final boolean p_70243_1_) {
        final byte b0 = this.dataWatcher.getWatchableObjectByte(16);
        if (p_70243_1_) {
            this.dataWatcher.updateObject(16, (byte)(b0 | 0x1));
        }
        else {
            this.dataWatcher.updateObject(16, (byte)(b0 & 0xFFFFFFFE));
        }
    }
    
    public boolean getIsCritical() {
        final byte b0 = this.dataWatcher.getWatchableObjectByte(16);
        return (b0 & 0x1) != 0x0;
    }
}
