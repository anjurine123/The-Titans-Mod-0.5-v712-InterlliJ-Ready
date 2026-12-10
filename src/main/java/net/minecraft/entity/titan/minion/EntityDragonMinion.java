// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.minion;

import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.AxisAlignedBB;
import java.util.Iterator;
import net.minecraft.world.Explosion;
import java.util.List;
import net.minecraft.util.Vec3;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.titan.EntityEnderColossus;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.entity.titan.EntityTitan;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.world.World;
import net.minecraft.entity.item.EntityEnderCrystal;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.boss.EntityDragonPart;
import net.minecraft.entity.IEntityMultiPart;
import net.minecraft.entity.EntityLiving;

public class EntityDragonMinion extends EntityLiving implements IEntityMultiPart, IMinion
{
    public EntityLiving master;
    public double targetX;
    public double targetY;
    public double targetZ;
    public final double[][] ringBuffer;
    public int ringBufferIndex;
    public final EntityDragonPart[] dragonPartArray;
    public final EntityDragonPart dragonPartHead;
    public final EntityDragonPart dragonPartBody;
    public final EntityDragonPart dragonPartTail1;
    public final EntityDragonPart dragonPartTail2;
    public final EntityDragonPart dragonPartTail3;
    public final EntityDragonPart dragonPartWing1;
    public final EntityDragonPart dragonPartWing2;
    public float prevAnimTime;
    public float animTime;
    public boolean forceNewTarget;
    public boolean slowed;
    private EntityLivingBase target;
    public int deathTicks;
    public EntityEnderCrystal healingEnderCrystal;
    
    public EntityDragonMinion(final World p_i1700_1_) {
        super(p_i1700_1_);
        this.ringBuffer = new double[64][3];
        this.ringBufferIndex = -1;
        this.func_110163_bv();
        this.dragonPartArray = new EntityDragonPart[] { this.dragonPartHead = new EntityDragonPart(this, "head", 6.0f, 6.0f), this.dragonPartBody = new EntityDragonPart(this, "body", 8.0f, 8.0f), this.dragonPartTail1 = new EntityDragonPart(this, "tail", 4.0f, 4.0f), this.dragonPartTail2 = new EntityDragonPart(this, "tail", 4.0f, 4.0f), this.dragonPartTail3 = new EntityDragonPart(this, "tail", 4.0f, 4.0f), this.dragonPartWing1 = new EntityDragonPart(this, "wing", 4.0f, 4.0f), this.dragonPartWing2 = new EntityDragonPart(this, "wing", 4.0f, 4.0f) };
        this.setHealth(this.getMaxHealth());
        this.setSize(14.0f, 3.6f);
        this.noClip = true;
        this.isImmuneToFire = true;
        this.targetY = 100.0;
        this.ignoreFrustumCheck = true;
        if (this.getAttackTarget() != null) {
            this.target = this.getAttackTarget();
        }
    }
    
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(2.0E9);
    }
    
    protected void entityInit() {
        super.entityInit();
    }
    
    public String getSummonName() {
        return "EnderDragonMinion";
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
        return p_70686_1_ != EntityEnderman.class && p_70686_1_ != EntityEndermanMinion.class && p_70686_1_ != EntityEnderColossus.class && p_70686_1_ != EntityDragon.class && p_70686_1_ != EntityDragonMinion.class && p_70686_1_ != EntityEnderColossusCrystal.class;
    }
    
    public double[] getMovementOffsets(final int p_70974_1_, float p_70974_2_) {
        if (this.getHealth() <= 0.0f) {
            p_70974_2_ = 0.0f;
        }
        p_70974_2_ = 1.0f - p_70974_2_;
        final int j = this.ringBufferIndex - p_70974_1_ & 0x3F;
        final int k = this.ringBufferIndex - p_70974_1_ - 1 & 0x3F;
        final double[] adouble = new double[3];
        double d0 = this.ringBuffer[j][0];
        double d2 = MathHelper.wrapAngleTo180_double(this.ringBuffer[k][0] - d0);
        adouble[0] = d0 + d2 * p_70974_2_;
        d0 = this.ringBuffer[j][1];
        d2 = this.ringBuffer[k][1] - d0;
        adouble[1] = d0 + d2 * p_70974_2_;
        adouble[2] = this.ringBuffer[j][2] + (this.ringBuffer[k][2] - this.ringBuffer[j][2]) * p_70974_2_;
        return adouble;
    }
    
    public void onLivingUpdate() {
        this.setSize(14.0f, 3.6f);
        if (this.ticksExisted % 10 == 0) {
            this.heal(5.0f + this.rand.nextFloat() * 15.0f);
        }
        if (this.ticksExisted == 20 || this.ticksExisted == 40) {
            this.attackEntityFromPart(this.dragonPartHead, new DamageSource("none"), 0.0f);
        }
        if (this.getAttackTarget() != null) {
            if (this.rand.nextInt(2) == 0) {
                this.target = this.getAttackTarget();
            }
            if (this.getAttackTarget() instanceof EntityPlayer && ((EntityPlayer)this.getAttackTarget()).capabilities.disableDamage) {
                this.setAttackTarget(null);
            }
        }
        if (this.getAttackTarget() == null && this.ticksExisted % 60 == 0) {
            final double d = this.getEntityAttribute(SharedMonsterAttributes.followRange).getBaseValue();
            final List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(d, d, d));
            if (list != null && !list.isEmpty() && this.isEntityAlive()) {
                for (Object o : list) {
                    final Entity entity = (Entity) o;
                    if (entity != null && entity instanceof EntityLivingBase && this.canAttackClass(entity.getClass())) {
                        this.setAttackTarget((EntityLivingBase) entity);
                    }
                }
            }
        }
        this.ignoreFrustumCheck = true;
        if (!this.worldObj.isRemote && this.worldObj.difficultySetting == EnumDifficulty.PEACEFUL) {
            this.setDead();
        }
        if (this.worldObj.isRemote) {
            final float f = MathHelper.cos(this.animTime * 3.1415927f * 2.0f);
            final float f2 = MathHelper.cos(this.prevAnimTime * 3.1415927f * 2.0f);
            if (f2 <= -0.3f && f >= -0.3f) {
                this.worldObj.playSound(this.posX, this.posY, this.posZ, "mob.enderdragon.wings", 5.0f, 0.8f + this.rand.nextFloat() * 0.3f, false);
            }
        }
        this.prevAnimTime = this.animTime;
        if (this.getHealth() <= 0.0f) {
            final float f = (this.rand.nextFloat() - 0.5f) * 8.0f;
            final float f2 = (this.rand.nextFloat() - 0.5f) * 4.0f;
            final float f3 = (this.rand.nextFloat() - 0.5f) * 8.0f;
            this.worldObj.spawnParticle("largeexplode", this.posX + f, this.posY + 2.0 + f2, this.posZ + f3, 0.0, 0.0, 0.0);
        }
        else {
            this.updateDragonEnderCrystal();
            float f = 0.2f / (MathHelper.sqrt_double(this.motionX * this.motionX + this.motionZ * this.motionZ) * 10.0f + 1.0f);
            f *= (float)Math.pow(2.0, this.motionY);
            if (this.slowed) {
                this.animTime += f * 0.5f;
            }
            else {
                this.animTime += f;
            }
        }
        if (this.getAttackTarget() != null && !this.getAttackTarget().isEntityAlive()) {
            this.setAttackTarget(null);
        }
        if (this.master != null) {
            if (this.getDistanceSqToEntity(this.master) > 10000.0) {
                this.forceNewTarget = true;
            }
            if (this.master.getAttackTarget() != null) {
                this.setAttackTarget(this.master.getAttackTarget());
            }
        }
        else {
            final List<?> list2 = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(100.0, 100.0, 100.0));
            if (list2 != null && !list2.isEmpty()) {
                for (Object o : list2) {
                    final Entity entity2 = (Entity) o;
                    if (entity2 != null && entity2 instanceof EntityEnderColossus) {
                        this.master = (EntityLiving) entity2;
                    }
                }
            }
        }
        this.rotationYaw = MathHelper.wrapAngleTo180_float(this.rotationYaw);
        if (this.ringBufferIndex < 0) {
            for (int i = 0; i < this.ringBuffer.length; ++i) {
                this.ringBuffer[i][0] = this.rotationYaw;
                this.ringBuffer[i][1] = this.posY;
            }
        }
        if (++this.ringBufferIndex == this.ringBuffer.length) {
            this.ringBufferIndex = 0;
        }
        this.ringBuffer[this.ringBufferIndex][0] = this.rotationYaw;
        this.ringBuffer[this.ringBufferIndex][1] = this.posY;
        if (this.worldObj.isRemote) {
            if (this.newPosRotationIncrements > 0) {
                final double d2 = this.posX + (this.newPosX - this.posX) / this.newPosRotationIncrements;
                final double d3 = this.posY + (this.newPosY - this.posY) / this.newPosRotationIncrements;
                final double d4 = this.posZ + (this.newPosZ - this.posZ) / this.newPosRotationIncrements;
                final double d5 = MathHelper.wrapAngleTo180_double(this.newRotationYaw - this.rotationYaw);
                this.rotationYaw += (float)(d5 / this.newPosRotationIncrements);
                this.rotationPitch += (float)((this.newRotationPitch - this.rotationPitch) / this.newPosRotationIncrements);
                --this.newPosRotationIncrements;
                this.setPosition(d2, d3, d4);
                this.setRotation(this.rotationYaw, this.rotationPitch);
            }
        }
        else {
            final double d2 = this.targetX - this.posX;
            double d3 = this.targetY - this.posY;
            final double d4 = this.targetZ - this.posZ;
            final double d5 = d2 * d2 + d3 * d3 + d4 * d4;
            if (this.target != null) {
                this.targetX = this.target.posX;
                this.targetY = this.target.posY;
                this.targetZ = this.target.posZ;
            }
            else {
                this.targetX += this.rand.nextGaussian() * 2.0;
                this.targetZ += this.rand.nextGaussian() * 2.0;
            }
            if (this.forceNewTarget || d5 < 64.0 || d5 > 22500.0 || this.isCollidedHorizontally || this.isCollidedVertically) {
                this.setNewTarget();
            }
            d3 /= MathHelper.sqrt_double(d2 * d2 + d4 * d4);
            final float f4 = 0.6f;
            if (d3 < -f4) {
                d3 = -f4;
            }
            if (d3 > f4) {
                d3 = f4;
            }
            this.motionY += d3 * 0.10000000149011612;
            this.rotationYaw = MathHelper.wrapAngleTo180_float(this.rotationYaw);
            final double d6 = 180.0 - Math.atan2(d2, d4) * 180.0 / 3.141592653589793;
            double d7 = MathHelper.wrapAngleTo180_double(d6 - this.rotationYaw);
            if (d7 > 50.0) {
                d7 = 50.0;
            }
            if (d7 < -50.0) {
                d7 = -50.0;
            }
            final Vec3 vec3 = Vec3.createVectorHelper(this.targetX - this.posX, this.targetY - this.posY, this.targetZ - this.posZ).normalize();
            final Vec3 vec4 = Vec3.createVectorHelper(MathHelper.sin(this.rotationYaw * 3.1415927f / 180.0f), this.motionY, -MathHelper.cos(this.rotationYaw * 3.1415927f / 180.0f)).normalize();
            float f5 = (float)(vec4.dotProduct(vec3) + 0.5) / 1.5f;
            if (f5 < 0.0f) {
                f5 = 0.0f;
            }
            this.randomYawVelocity *= 0.8f;
            final float f6 = MathHelper.sqrt_double(this.motionX * this.motionX + this.motionZ * this.motionZ) + 1.0f;
            double d8 = Math.sqrt(this.motionX * this.motionX + this.motionZ * this.motionZ) + 1.0;
            if (d8 > 40.0) {
                d8 = 40.0;
            }
            this.randomYawVelocity += (float)(d7 * (0.699999988079071 / d8 / f6));
            this.rotationYaw += this.randomYawVelocity * 0.1f;
            final float f7 = (float)(2.0 / (d8 + 1.0));
            final float f8 = 0.06f;
            this.moveFlying(0.0f, -1.0f, f8 * (f5 * f7 + (1.0f - f7)));
            if (this.isEntityAlive()) {
                if (this.target != null) {
                    this.moveEntity(this.motionX * 5.0, this.motionY * 5.0, this.motionZ * 5.0);
                }
                else if (this.getAttackTarget() != null) {
                    this.moveEntity(this.motionX * 2.0, this.motionY * 2.0, this.motionZ * 2.0);
                }
                else if (this.slowed) {
                    this.moveEntity(this.motionX * 0.75, this.motionY * 0.75, this.motionZ * 0.75);
                }
                else {
                    this.moveEntity(this.motionX, this.motionY, this.motionZ);
                }
            }
            final Vec3 vec5 = Vec3.createVectorHelper(this.motionX, this.motionY, this.motionZ).normalize();
            float f9 = (float)(vec5.dotProduct(vec4) + 1.0) / 2.0f;
            f9 = 0.8f + 0.15f * f9;
            this.motionX *= f9;
            this.motionZ *= f9;
            this.motionY *= 0.9100000262260437;
        }
        this.renderYawOffset = this.rotationYaw;
        final EntityDragonPart dragonPartHead = this.dragonPartHead;
        final EntityDragonPart dragonPartHead2 = this.dragonPartHead;
        final float n = 3.0f;
        dragonPartHead2.height = n;
        dragonPartHead.width = n;
        final EntityDragonPart dragonPartTail1 = this.dragonPartTail1;
        final EntityDragonPart dragonPartTail2 = this.dragonPartTail1;
        final float n2 = 2.0f;
        dragonPartTail2.height = n2;
        dragonPartTail1.width = n2;
        final EntityDragonPart dragonPartTail3 = this.dragonPartTail2;
        final EntityDragonPart dragonPartTail4 = this.dragonPartTail2;
        final float n3 = 2.0f;
        dragonPartTail4.height = n3;
        dragonPartTail3.width = n3;
        final EntityDragonPart dragonPartTail5 = this.dragonPartTail3;
        final EntityDragonPart dragonPartTail6 = this.dragonPartTail3;
        final float n4 = 2.0f;
        dragonPartTail6.height = n4;
        dragonPartTail5.width = n4;
        this.dragonPartBody.height = 3.0f;
        this.dragonPartBody.width = 5.0f;
        this.dragonPartWing1.height = 2.0f;
        this.dragonPartWing1.width = 4.0f;
        this.dragonPartWing2.height = 3.0f;
        this.dragonPartWing2.width = 4.0f;
        final float f2 = (float)(this.getMovementOffsets(5, 1.0f)[1] - this.getMovementOffsets(10, 1.0f)[1]) * 10.0f / 180.0f * 3.1415927f;
        final float f3 = MathHelper.cos(f2);
        final float f10 = -MathHelper.sin(f2);
        final float f11 = this.rotationYaw * 3.1415927f / 180.0f;
        final float f12 = MathHelper.sin(f11);
        final float f13 = MathHelper.cos(f11);
        this.dragonPartBody.onUpdate();
        this.dragonPartBody.setLocationAndAngles(this.posX + f12 * 0.5f, this.posY, this.posZ - f13 * 0.5f, 0.0f, 0.0f);
        this.dragonPartWing1.onUpdate();
        this.dragonPartWing1.setLocationAndAngles(this.posX + f13 * 4.5f, this.posY + 2.0, this.posZ + f12 * 4.5f, 0.0f, 0.0f);
        this.dragonPartWing2.onUpdate();
        this.dragonPartWing2.setLocationAndAngles(this.posX - f13 * 4.5f, this.posY + 2.0, this.posZ - f12 * 4.5f, 0.0f, 0.0f);
        this.collideWithEntities(this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.dragonPartTail1.boundingBox.expand(1.0, 1.0, 1.0)));
        this.collideWithEntities(this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.dragonPartTail2.boundingBox.expand(1.0, 1.0, 1.0)));
        this.collideWithEntities(this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.dragonPartTail3.boundingBox.expand(1.0, 1.0, 1.0)));
        this.collideWithEntities(this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.dragonPartWing1.boundingBox.expand(1.0, 1.0, 1.0)));
        this.collideWithEntities(this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.dragonPartWing2.boundingBox.expand(1.0, 1.0, 1.0)));
        this.collideWithEntities(this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.dragonPartBody.boundingBox.expand(1.0, 1.0, 1.0)));
        this.attackEntitiesInList(this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(2.0, 2.0, 2.0)));
        final double[] adouble1 = this.getMovementOffsets(5, 1.0f);
        final double[] adouble2 = this.getMovementOffsets(0, 1.0f);
        final float f4 = MathHelper.sin(this.rotationYaw * 3.1415927f / 180.0f - this.randomYawVelocity * 0.01f);
        final float f14 = MathHelper.cos(this.rotationYaw * 3.1415927f / 180.0f - this.randomYawVelocity * 0.01f);
        this.dragonPartHead.onUpdate();
        this.dragonPartHead.setLocationAndAngles(this.posX + f4 * 5.5f * f3, this.posY + (adouble2[1] - adouble1[1]) + f10 * 5.5f, this.posZ - f14 * 5.5f * f3, 0.0f, 0.0f);
        for (int j = 0; j < 3; ++j) {
            EntityDragonPart entitydragonpart = null;
            if (j == 0) {
                entitydragonpart = this.dragonPartTail1;
            }
            if (j == 1) {
                entitydragonpart = this.dragonPartTail2;
            }
            if (j == 2) {
                entitydragonpart = this.dragonPartTail3;
            }
            final double[] adouble3 = this.getMovementOffsets(12 + j * 2, 1.0f);
            final float f15 = this.rotationYaw * 3.1415927f / 180.0f + this.simplifyAngle(adouble3[0] - adouble1[0]) * 3.1415927f / 180.0f;
            final float f16 = MathHelper.sin(f15);
            final float f17 = MathHelper.cos(f15);
            final float f18 = 1.5f;
            final float f19 = (j + 1) * 2.0f;
            entitydragonpart.onUpdate();
            entitydragonpart.setLocationAndAngles(this.posX - (f12 * f18 + f16 * f19) * f3, this.posY + (adouble3[1] - adouble1[1]) - (f19 + f18) * f10 + 1.5, this.posZ + (f13 * f18 + f17 * f19) * f3, 0.0f, 0.0f);
        }
        if (!this.worldObj.isRemote) {
            this.slowed = (this.destroyBlocksInAABB(this.dragonPartHead.boundingBox) | this.destroyBlocksInAABB(this.dragonPartBody.boundingBox) | this.destroyBlocksInAABB(this.dragonPartTail1.boundingBox) | this.destroyBlocksInAABB(this.dragonPartTail2.boundingBox) | this.destroyBlocksInAABB(this.dragonPartTail3.boundingBox));
        }
        if (this.targetY >= 240.0) {
            this.targetY = 240.0;
        }
    }
    
    private void updateDragonEnderCrystal() {
        if (this.healingEnderCrystal != null) {
            if (this.healingEnderCrystal.isDead) {
                if (!this.worldObj.isRemote) {
                    this.attackEntityFromPart(this.dragonPartHead, DamageSource.setExplosionSource(null), 10.0f);
                }
                this.healingEnderCrystal = null;
            }
            else if (this.ticksExisted % 10 == 0 && this.getHealth() < this.getMaxHealth()) {
                this.setHealth(this.getHealth() + 1.0f);
            }
        }
        if (this.rand.nextInt(10) == 0) {
            final float f = 32.0f;
            final List<? extends EntityEnderCrystal> list = this.worldObj.getEntitiesWithinAABB(EntityEnderCrystal.class, this.boundingBox.expand(f, f, f));
            EntityEnderCrystal entityendercrystal = null;
            double d0 = Double.MAX_VALUE;
            for (final EntityEnderCrystal entityendercrystal2 : list) {
                final double d2 = entityendercrystal2.getDistanceSqToEntity(this);
                if (d2 < d0) {
                    d0 = d2;
                    entityendercrystal = entityendercrystal2;
                }
            }
            this.healingEnderCrystal = entityendercrystal;
        }
    }
    
    private void collideWithEntities(final List<?> p_70970_1_) {
        final double d0 = (this.dragonPartBody.boundingBox.minX + this.dragonPartBody.boundingBox.maxX) / 2.0;
        final double d2 = (this.dragonPartBody.boundingBox.minZ + this.dragonPartBody.boundingBox.maxZ) / 2.0;
        final Iterator<?> iterator = p_70970_1_.iterator();
        while (iterator.hasNext() && this.ticksExisted > 20) {
            final Entity entity = (Entity)iterator.next();
            if (entity instanceof EntityLivingBase && this.canAttackClass(entity.getClass()) && !(entity instanceof EntityTitan) && entity.canBeCollidedWith()) {
                final double d3 = entity.posX - d0;
                final double d4 = entity.posZ - d2;
                final double d5 = d3 * d3 + d4 * d4;
                double d6 = 5.0;
                if (this.target != null && entity == this.target) {
                    d6 = 25.0;
                }
                else if (this.getAttackTarget() != null && entity == this.getAttackTarget()) {
                    d6 = 10.0;
                }
                else if (this.slowed) {
                    d6 = 3.75;
                }
                entity.addVelocity(d3 / d5 * d6, 0.33, d4 / d5 * d6);
            }
        }
    }
    
    private void attackEntitiesInList(final List<?> p_70971_1_) {
        for (Object o : p_70971_1_) {
            final Entity entity = (Entity) o;
            if (entity instanceof EntityLivingBase && this.canAttackClass(entity.getClass())) {
                ++this.animTime;
                this.playLivingSound();
                entity.attackEntityFrom(DamageSource.causeMobDamage(this), 1000.0f);
                entity.hurtResistantTime = 0;
            }
        }
        this.collideWithEntities(p_70971_1_);
    }
    
    private void setNewTarget() {
        this.forceNewTarget = false;
        if (this.getAttackTarget() != null) {
            if (this.rand.nextInt() == 0) {
                this.target = this.getAttackTarget();
            }
            else {
                boolean flag = false;
                do {
                    this.targetX = this.getAttackTarget().posX;
                    this.targetY = this.worldObj.getTopSolidOrLiquidBlock((int)this.getAttackTarget().posX, (int)this.getAttackTarget().posZ) + (double)(40.0f + this.rand.nextFloat() * 30.0f);
                    this.targetZ = this.getAttackTarget().posZ;
                    this.targetX += MathHelper.cos((float)(this.ticksExisted / 20 + this.getEntityId())) * 60.0;
                    this.targetZ += MathHelper.sin((float)(this.ticksExisted / 20 + this.getEntityId())) * 60.0;
                    final double d0 = this.posX - this.targetX;
                    final double d2 = this.posY - this.targetY;
                    final double d3 = this.posZ - this.targetZ;
                    flag = (d0 * d0 + d2 * d2 + d3 * d3 > 100.0);
                } while (!flag);
                this.target = null;
            }
        }
        else if (this.master != null) {
            boolean flag = false;
            do {
                this.targetX = this.master.posX;
                this.targetY = this.master.posY + (70.0f + this.rand.nextFloat() * 30.0f);
                this.targetZ = this.master.posZ;
                this.targetX += this.rand.nextFloat() * 100.0f - 50.0f;
                this.targetZ += this.rand.nextFloat() * 100.0f - 50.0f;
                final double d0 = this.posX - this.targetX;
                final double d2 = this.posY - this.targetY;
                final double d3 = this.posZ - this.targetZ;
                flag = (d0 * d0 + d2 * d2 + d3 * d3 > 100.0);
            } while (!flag);
            this.target = null;
        }
        else {
            final EntityPlayer player = this.worldObj.getClosestPlayerToEntity(this, 256.0);
            boolean flag2 = false;
            if (player != null) {
                do {
                    this.targetX = player.posX;
                    this.targetY = this.worldObj.getTopSolidOrLiquidBlock((int)player.posX, (int)player.posZ) + (double)(20.0f + this.rand.nextFloat() * 30.0f);
                    this.targetZ = player.posZ;
                    this.targetX += this.rand.nextFloat() * 100.0f - 50.0f;
                    this.targetZ += this.rand.nextFloat() * 100.0f - 50.0f;
                    final double d4 = this.posX - this.targetX;
                    final double d5 = this.posY - this.targetY;
                    final double d6 = this.posZ - this.targetZ;
                    flag2 = (d4 * d4 + d5 * d5 + d6 * d6 > 100.0);
                } while (!flag2);
            }
            else {
                do {
                    this.targetX = 0.0;
                    this.targetY = 110.0f + this.rand.nextFloat() * 30.0f;
                    this.targetZ = 0.0;
                    this.targetX += this.rand.nextFloat() * 100.0f - 50.0f;
                    this.targetZ += this.rand.nextFloat() * 100.0f - 50.0f;
                    final double d4 = this.posX - this.targetX;
                    final double d5 = this.posY - this.targetY;
                    final double d6 = this.posZ - this.targetZ;
                    flag2 = (d4 * d4 + d5 * d5 + d6 * d6 > 100.0);
                } while (!flag2);
            }
            this.target = null;
        }
    }
    
    private float simplifyAngle(final double p_70973_1_) {
        return (float)MathHelper.wrapAngleTo180_double(p_70973_1_);
    }
    
    private boolean destroyBlocksInAABB(final AxisAlignedBB p_70972_1_) {
        final int i = MathHelper.floor_double(p_70972_1_.minX);
        final int j = MathHelper.floor_double(p_70972_1_.minY);
        final int k = MathHelper.floor_double(p_70972_1_.minZ);
        final int l = MathHelper.floor_double(p_70972_1_.maxX);
        final int i2 = MathHelper.floor_double(p_70972_1_.maxY);
        final int j2 = MathHelper.floor_double(p_70972_1_.maxZ);
        boolean flag = false;
        boolean flag2 = false;
        for (int k2 = i; k2 <= l; ++k2) {
            for (int l2 = j; l2 <= i2; ++l2) {
                for (int i3 = k; i3 <= j2; ++i3) {
                    final Block block = this.worldObj.getBlock(k2, l2, i3);
                    if (!block.isAir(this.worldObj, k2, l2, i3) && this.isEntityAlive()) {
                        if (block != Blocks.obsidian && block != Blocks.end_stone && block != Blocks.bedrock && block.canEntityDestroy(this.worldObj, k2, l2, i3, this) && this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing")) {
                            flag2 = (this.worldObj.setBlockToAir(k2, l2, i3) || flag2);
                        }
                        else {
                            flag = true;
                        }
                    }
                }
            }
        }
        if (flag2) {
            final double d1 = p_70972_1_.minX + (p_70972_1_.maxX - p_70972_1_.minX) * this.rand.nextFloat();
            final double d2 = p_70972_1_.minY + (p_70972_1_.maxY - p_70972_1_.minY) * this.rand.nextFloat();
            final double d3 = p_70972_1_.minZ + (p_70972_1_.maxZ - p_70972_1_.minZ) * this.rand.nextFloat();
            this.worldObj.spawnParticle("largeexplode", d1, d2, d3, 0.0, 0.0, 0.0);
        }
        return flag;
    }
    
    public boolean attackEntityFromPart(final EntityDragonPart p_70965_1_, final DamageSource source, float p_70965_3_) {
        if (p_70965_1_ != this.dragonPartHead) {
            p_70965_3_ = p_70965_3_ / 4.0f + 1.0f;
        }
        final float f1 = this.rotationYaw * 3.1415927f / 180.0f;
        final float f2 = MathHelper.sin(f1);
        final float f3 = MathHelper.cos(f1);
        this.targetX = this.posX + f2 * 5.0f + (this.rand.nextFloat() - 0.5f) * 2.0f;
        this.targetY = this.posY + this.rand.nextFloat() * 3.0f + 1.0;
        this.targetZ = this.posZ - f3 * 5.0f + (this.rand.nextFloat() - 0.5f) * 2.0f;
        this.target = null;
        if (source.getEntity() != null && source.getEntity() instanceof EntityLivingBase && this.canAttackClass(source.getEntity().getClass())) {
            this.setAttackTarget((EntityLivingBase)source.getEntity());
            if (this.rand.nextInt(3) == 0) {
                this.forceNewTarget = true;
            }
            return this.attackEntityFrom(source, p_70965_3_);
        }
        return false;
    }
    
    public boolean attackEntityFrom(final DamageSource p_70097_1_, final float p_70097_2_) {
        if (p_70097_1_.getEntity() instanceof EntityEndermanMinion || p_70097_1_.getEntity() instanceof EntityEnderColossus || p_70097_1_.getEntity() instanceof EntityDragon || p_70097_1_.getEntity() instanceof EntityDragonMinion) {
            return false;
        }
        if (p_70097_1_.getDamageType().equals("inFire") || p_70097_1_.getDamageType().equals("onFire") || p_70097_1_.getDamageType().equals("lava") || p_70097_1_.getDamageType().equals("inWall") || p_70097_1_.getDamageType().equals("drown") || p_70097_1_.getDamageType().equals("starve") || p_70097_1_.getDamageType().equals("cactus") || p_70097_1_.getDamageType().equals("fall") || p_70097_1_.getDamageType().equals("outOfWorld") || p_70097_1_.getDamageType().equals("generic") || p_70097_1_.getDamageType().equals("outOfWorld") || p_70097_1_.getDamageType().equals("magic") || p_70097_1_.getDamageType().equals("wither") || p_70097_1_.getDamageType().equals("anvil") || p_70097_1_.getDamageType().equals("fallingBlock") || p_70097_1_.getDamageType().equals("explosion") || p_70097_1_.getDamageType().equals("indirectMagic")) {
            return false;
        }
        final Entity entity = p_70097_1_.getEntity();
        if (entity instanceof EntityLivingBase) {
            final List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(64.0, 64.0, 64.0));
            for (Object o : list) {
                final Entity entity2 = (Entity) o;
                if (entity2 instanceof EntityDragonMinion) {
                    final EntityDragonMinion entitypigzombie = (EntityDragonMinion) entity2;
                    entitypigzombie.setAttackTarget((EntityLivingBase) entity);
                    entitypigzombie.setRevengeTarget((EntityLivingBase) entity);
                }
                this.setAttackTarget((EntityLivingBase) entity);
                this.setRevengeTarget((EntityLivingBase) entity);
            }
        }
        return super.attackEntityFrom(p_70097_1_, p_70097_2_);
    }
    
    protected boolean func_82195_e(final DamageSource p_82195_1_, final float p_82195_2_) {
        return true;
    }
    
    protected void onDeathUpdate() {
        ++this.deathTicks;
        if (this.deathTicks >= 180 && this.deathTicks <= 200) {
            final float f = (this.rand.nextFloat() - 0.5f) * 8.0f;
            final float f2 = (this.rand.nextFloat() - 0.5f) * 4.0f;
            final float f3 = (this.rand.nextFloat() - 0.5f) * 8.0f;
            this.worldObj.spawnParticle("hugeexplosion", this.posX + f, this.posY + 2.0 + f2, this.posZ + f3, 0.0, 0.0, 0.0);
        }
        this.moveEntity(this.motionX * 0.2, this.motionY * 0.2 + 0.15, this.motionZ * 0.2);
        final float renderYawOffset = this.rotationYawHead + 10.0f;
        this.rotationYawHead = renderYawOffset;
        this.rotationYaw = renderYawOffset;
        this.renderYawOffset = renderYawOffset;
        if (!this.worldObj.isRemote) {
            if (this.deathTicks == 1) {
                this.worldObj.playBroadcastSound(1018, (int)this.posX, (int)this.posY, (int)this.posZ, 0);
            }
            if (this.deathTicks >= 200) {
                if (this.worldObj.getGameRules().getGameRuleBooleanValue("doMobLoot")) {
                    int i = 500;
                    while (i > 0) {
                        final int j = EntityXPOrb.getXPSplit(i);
                        i -= j;
                        this.worldObj.spawnEntityInWorld(new EntityXPOrb(this.worldObj, this.posX, this.posY, this.posZ, j));
                    }
                    this.worldObj.setBlock((int)this.posX, (int)this.posY, (int)this.posZ, Blocks.dragon_egg);
                }
                this.setDead();
            }
        }
    }
    
    protected void despawnEntity() {
        this.entityAge = 0;
    }
    
    public Entity[] getParts() {
        return this.dragonPartArray;
    }
    
    public boolean canBeCollidedWith() {
        return false;
    }
    
    public World func_82194_d() {
        return this.worldObj;
    }
    
    protected String getLivingSound() {
        return "mob.enderdragon.growl";
    }
    
    protected String getHurtSound() {
        return "mob.enderdragon.hit";
    }
    
    protected float getSoundVolume() {
        return 5.0f;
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
