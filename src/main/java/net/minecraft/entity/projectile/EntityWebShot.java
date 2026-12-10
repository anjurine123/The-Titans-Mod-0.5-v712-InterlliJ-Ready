// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.projectile;

import net.minecraft.util.DamageSource;
import java.util.ArrayList;
import net.minecraft.util.AxisAlignedBB;
import java.util.List;
import net.minecraft.entity.titan.EntityTitanPart;
import net.minecraft.entity.titan.EntityTitan;
import com.google.common.collect.Lists;
import net.minecraft.entity.Entity;
import net.minecraft.util.Vec3;
import net.minecraft.init.Blocks;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.titan.EntitySpiderTitan;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.block.Block;

public class EntityWebShot extends EntityFireball
{
    private final int field_145795_e;
    private final int field_145793_f;
    private final int field_145794_g;
    private Block field_145796_h;
    private boolean inGround;
    private int ticksAlive;
    
    public EntityWebShot(final World worldIn) {
        super(worldIn);
        this.field_145795_e = -1;
        this.field_145793_f = -1;
        this.field_145794_g = -1;
        this.setSize(6.0f, 6.0f);
    }
    
    public EntityWebShot(final World worldIn, final EntityLivingBase p_i1771_2_, final double p_i1771_3_, final double p_i1771_5_, final double p_i1771_7_) {
        super(worldIn, p_i1771_2_, p_i1771_3_, p_i1771_5_, p_i1771_7_);
        this.field_145795_e = -1;
        this.field_145793_f = -1;
        this.field_145794_g = -1;
        this.setSize(6.0f, 6.0f);
    }
    
    public EntityWebShot(final World worldIn, final double p_i1772_2_, final double p_i1772_4_, final double p_i1772_6_, final double p_i1772_8_, final double p_i1772_10_, final double p_i1772_12_) {
        super(worldIn, p_i1772_2_, p_i1772_4_, p_i1772_6_, p_i1772_8_, p_i1772_10_, p_i1772_12_);
        this.field_145795_e = -1;
        this.field_145793_f = -1;
        this.field_145794_g = -1;
        this.setSize(6.0f, 6.0f);
    }
    
    protected void onImpact(final MovingObjectPosition movingObject) {
        if (!this.worldObj.isRemote) {
            if (movingObject.entityHit != null) {
                if (this.ticksExisted >= 5 && this.shootingEntity != null && this.shootingEntity instanceof EntitySpiderTitan && ((EntitySpiderTitan)this.shootingEntity).canAttackClass(movingObject.entityHit.getClass())) {
                    ((EntitySpiderTitan)this.shootingEntity).attackChoosenEntity(movingObject.entityHit, (float)((EntitySpiderTitan)this.shootingEntity).getAttackValue(2.0), ((EntitySpiderTitan)this.shootingEntity).getKnockbackAmount());
                    final int i1 = MathHelper.floor_double(this.posY + 1.0);
                    final int i2 = MathHelper.floor_double(this.posX);
                    final int j1 = MathHelper.floor_double(this.posZ);
                    for (int l1 = -2 - this.rand.nextInt(4); l1 <= 2 + this.rand.nextInt(4); ++l1) {
                        for (int i3 = -2 - this.rand.nextInt(4); i3 <= 2 + this.rand.nextInt(4); ++i3) {
                            for (int k = -2 - this.rand.nextInt(4); k <= 2 + this.rand.nextInt(4); ++k) {
                                final int j2 = i2 + l1;
                                final int m = i1 + k;
                                final int l2 = j1 + i3;
                                final Block block1 = this.worldObj.getBlock(j2, m, l2);
                                if (!block1.isOpaqueCube()) {
                                    this.worldObj.setBlock(j2, m, l2, Blocks.web);
                                }
                            }
                        }
                    }
                    this.setDead();
                }
            }
            else {
                int x = movingObject.blockX;
                int y = movingObject.blockY;
                int z = movingObject.blockZ;
                if (this.ticksExisted >= 5 && this.worldObj.getBlock(x, y, z) != Blocks.web) {
                    switch (movingObject.sideHit) {
                        case 0: {
                            --y;
                            break;
                        }
                        case 1: {
                            ++y;
                            break;
                        }
                        case 2: {
                            --z;
                            break;
                        }
                        case 3: {
                            ++z;
                            break;
                        }
                        case 4: {
                            --x;
                            break;
                        }
                        case 5: {
                            ++x;
                            break;
                        }
                    }
                    if (this.worldObj.isAirBlock(x, y, z)) {
                        for (int l3 = -2 - this.rand.nextInt(4); l3 <= 2 + this.rand.nextInt(4); ++l3) {
                            for (int i6 = -2 - this.rand.nextInt(4); i6 <= 2 + this.rand.nextInt(4); ++i6) {
                                for (int j4 = -2 - this.rand.nextInt(4); j4 <= 2 + this.rand.nextInt(4); ++j4) {
                                    final int j5 = y + l3;
                                    final int k2 = x + j4;
                                    final int l4 = z + i6;
                                    final Block block2 = this.worldObj.getBlock(j5, k2, l4);
                                    if (!block2.isOpaqueCube()) {
                                        this.worldObj.setBlock(j5, k2, l4, Blocks.web);
                                    }
                                }
                            }
                        }
                        this.setDead();
                    }
                }
            }
        }
    }
    
    public void onUpdate() {
        this.noClip = true;
        if ((this.shootingEntity != null && this.shootingEntity.isDead) || !this.worldObj.blockExists((int)this.posX, (int)this.posY, (int)this.posZ)) {
            this.setDead();
        }
        else {
            this.onEntityUpdate();
            if (this.inGround) {
                if (this.worldObj.getBlock(this.field_145795_e, this.field_145793_f, this.field_145794_g) == this.field_145796_h) {
                    ++this.ticksAlive;
                    if (this.ticksAlive == 600) {
                        this.setDead();
                    }
                    return;
                }
                this.inGround = false;
                this.motionX *= this.rand.nextFloat() * 0.2f;
                this.motionY *= this.rand.nextFloat() * 0.2f;
                this.motionZ *= this.rand.nextFloat() * 0.2f;
                this.ticksAlive = 0;
            }
            Vec3 vec3 = Vec3.createVectorHelper(this.posX, this.posY + 1.5, this.posZ);
            Vec3 vec4 = Vec3.createVectorHelper(this.posX + this.motionX, this.posY + 1.5 + this.motionY, this.posZ + this.motionZ);
            MovingObjectPosition movingobjectposition = this.worldObj.rayTraceBlocks(vec3, vec4);
            vec3 = Vec3.createVectorHelper(this.posX, this.posY + 1.5, this.posZ);
            vec4 = Vec3.createVectorHelper(this.posX + this.motionX, this.posY + 1.5 + this.motionY, this.posZ + this.motionZ);
            if (movingobjectposition != null) {
                vec4 = Vec3.createVectorHelper(movingobjectposition.hitVec.xCoord, movingobjectposition.hitVec.yCoord, movingobjectposition.hitVec.zCoord);
            }
            Entity entity = null;
            final List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.addCoord(this.motionX, this.motionY, this.motionZ).expand(2.0, 2.0, 2.0));
            if (list != null && !list.isEmpty()) {
                for (Object o : list) {
                    final Entity entity2 = (Entity) o;
                    if (entity2.canBeCollidedWith() && this.ticksExisted >= 5) {
                        final float f = entity2.width;
                        final AxisAlignedBB axisalignedbb = entity2.boundingBox.expand(f, f, f);
                        final MovingObjectPosition movingobjectposition2 = axisalignedbb.calculateIntercept(vec3, vec4);
                        if (movingobjectposition2 != null) {
                            entity = entity2;
                        }
                    }
                }
            }
            if (entity != null) {
                movingobjectposition = new MovingObjectPosition(entity);
            }
            if (movingobjectposition != null && this.ticksExisted >= 5) {
                this.onImpact(movingobjectposition);
            }
            final ArrayList<?> list2 = Lists.newArrayList(this.worldObj.loadedEntityList);
            if (!list2.isEmpty() && this.shootingEntity != null && this.shootingEntity instanceof EntityTitan && this.ticksExisted >= 5) {
                for (Object o : list2) {
                    final Entity entity3 = (Entity) o;
                    if (this.isEntityAlive() && entity3 instanceof EntityLivingBase && !(entity3 instanceof EntityTitan) && ((EntityTitan) this.shootingEntity).canAttackClass(entity3.getClass()) && this.getDistanceSqToEntity(entity3) <= this.width * this.width + entity3.width * entity3.width + 4.0) {
                        this.onImpact(new MovingObjectPosition(entity3));
                    }
                }
            }
            this.posX += this.motionX;
            this.posY += this.motionY;
            this.posZ += this.motionZ;
            final float f2 = MathHelper.sqrt_double(this.motionX * this.motionX + this.motionZ * this.motionZ);
            this.rotationYaw = (float)(Math.atan2(this.motionZ, this.motionX) * 180.0 / 3.141592653589793) + 90.0f;
            this.rotationPitch = (float)(Math.atan2(f2, this.motionY) * 180.0 / 3.141592653589793) - 90.0f;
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
            final float f3 = 0.99f;
            if (this.isInWater()) {
                for (int k = 0; k < 4; ++k) {
                    final float f4 = 0.25f;
                    this.worldObj.spawnParticle("bubble", this.posX - this.motionX * f4, this.posY - this.motionY * f4, this.posZ - this.motionZ * f4, this.motionX, this.motionY, this.motionZ);
                }
            }
            this.motionX += this.accelerationX;
            this.motionY += this.accelerationY;
            this.motionZ += this.accelerationZ;
            this.motionX *= f3;
            this.motionY *= f3;
            this.motionZ *= f3;
            this.worldObj.spawnParticle("explode", this.posX, this.posY + 1.5, this.posZ, 0.0, 0.0, 0.0);
            this.setPosition(this.posX, this.posY, this.posZ);
        }
    }
    
    public boolean canBeCollidedWith() {
        return false;
    }
    
    public boolean isBurning() {
        return false;
    }
    
    public boolean attackEntityFrom(final DamageSource source, final float amount) {
        return false;
    }
    
    public boolean isInWater() {
        return false;
    }
}
