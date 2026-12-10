package net.minecraft.entity.misc;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public abstract class EntityGiantBomb extends EntityThrowable
{
    private final List collisionBoxes = new ArrayList(512);
    private final AxisAlignedBB sweptBox = AxisAlignedBB.getBoundingBox(0.0D, 0.0D, 0.0D, 0.0D, 0.0D, 0.0D);

    protected EntityGiantBomb(final World p_i1773_1_) {
        super(p_i1773_1_);
    }

    @Override
    public void onEntityUpdate() {
        this.worldObj.theProfiler.startSection("entityBaseTick");

        if (this.ridingEntity != null && this.ridingEntity.isDead) {
            this.ridingEntity = null;
        }

        this.prevDistanceWalkedModified = this.distanceWalkedModified;
        this.prevPosX = this.posX;
        this.prevPosY = this.posY;
        this.prevPosZ = this.posZ;
        this.prevRotationPitch = this.rotationPitch;
        this.prevRotationYaw = this.rotationYaw;

        this.inWater = false;

        if (this.posY < -64.0D) {
            this.kill();
        }

        this.firstUpdate = false;
        this.worldObj.theProfiler.endSection();
    }

    @Override
    public void moveEntity(final double p_70091_1_, final double p_70091_3_, final double p_70091_5_) {
        double dx = p_70091_1_;
        double dy = p_70091_3_;
        double dz = p_70091_5_;

        if (this.noClip) {
            this.boundingBox.offset(dx, dy, dz);
            this.posX = (this.boundingBox.minX + this.boundingBox.maxX) / 2.0D;
            this.posY = this.boundingBox.minY + (double)this.yOffset - (double)this.ySize;
            this.posZ = (this.boundingBox.minZ + this.boundingBox.maxZ) / 2.0D;
            return;
        }

        this.worldObj.theProfiler.startSection("move");
        this.ySize *= 0.4F;

        if (this.isInWeb) {
            this.isInWeb = false;
            dx *= 0.25D;
            dy *= 0.05000000074505806D;
            dz *= 0.25D;
            this.motionX = 0.0D;
            this.motionY = 0.0D;
            this.motionZ = 0.0D;
        }

        final double movedX = dx;
        final double movedY = dy;
        final double movedZ = dz;

        final AxisAlignedBB swept = this.sweptBox;
        swept.minX = this.boundingBox.minX + Math.min(dx, 0.0D);
        swept.maxX = this.boundingBox.maxX + Math.max(dx, 0.0D);
        swept.minY = this.boundingBox.minY + Math.min(dy, 0.0D);
        swept.maxY = this.boundingBox.maxY + Math.max(dy, 0.0D);
        swept.minZ = this.boundingBox.minZ + Math.min(dz, 0.0D);
        swept.maxZ = this.boundingBox.maxZ + Math.max(dz, 0.0D);

        final List boxes = this.collisionBoxes;
        boxes.clear();
        this.collectCollisionBoxes(swept, boxes);

        for (int i = 0; i < boxes.size(); ++i) {
            dy = ((AxisAlignedBB)boxes.get(i)).calculateYOffset(this.boundingBox, dy);
        }

        this.boundingBox.offset(0.0D, dy, 0.0D);

        if (!this.field_70135_K && movedY != dy) {
            dz = 0.0D;
            dy = 0.0D;
            dx = 0.0D;
        }

        for (int i = 0; i < boxes.size(); ++i) {
            dx = ((AxisAlignedBB)boxes.get(i)).calculateXOffset(this.boundingBox, dx);
        }

        this.boundingBox.offset(dx, 0.0D, 0.0D);

        if (!this.field_70135_K && movedX != dx) {
            dz = 0.0D;
            dy = 0.0D;
            dx = 0.0D;
        }

        for (int i = 0; i < boxes.size(); ++i) {
            dz = ((AxisAlignedBB)boxes.get(i)).calculateZOffset(this.boundingBox, dz);
        }

        this.boundingBox.offset(0.0D, 0.0D, dz);

        if (!this.field_70135_K && movedZ != dz) {
            dz = 0.0D;
            dy = 0.0D;
            dx = 0.0D;
        }

        this.worldObj.theProfiler.endSection();
        this.worldObj.theProfiler.startSection("rest");

        this.posX = (this.boundingBox.minX + this.boundingBox.maxX) / 2.0D;
        this.posY = this.boundingBox.minY + (double)this.yOffset - (double)this.ySize;
        this.posZ = (this.boundingBox.minZ + this.boundingBox.maxZ) / 2.0D;

        this.isCollidedHorizontally = movedX != dx || movedZ != dz;
        this.isCollidedVertically = movedY != dy;
        this.onGround = movedY != dy && movedY < 0.0D;
        this.isCollided = this.isCollidedHorizontally || this.isCollidedVertically;
        this.updateFallState(dy, this.onGround);

        if (movedX != dx) {
            this.motionX = 0.0D;
        }

        if (movedY != dy) {
            this.motionY = 0.0D;
        }

        if (movedZ != dz) {
            this.motionZ = 0.0D;
        }

        this.worldObj.theProfiler.endSection();
    }

    @Override
    protected boolean func_145771_j(final double p_145771_1_, final double p_145771_3_, final double p_145771_5_) {
        final int i = MathHelper.floor_double(p_145771_1_);
        final int j = MathHelper.floor_double(this.boundingBox.minY + 0.001D);
        final int k = MathHelper.floor_double(p_145771_5_);

        if (!this.worldObj.func_147469_q(i, j, k)) {
            return false;
        }

        final double d3 = p_145771_1_ - (double)i;
        final double d4 = this.boundingBox.minY + 0.001D - (double)j;
        final double d5 = p_145771_5_ - (double)k;
        final boolean flag = !this.worldObj.func_147469_q(i - 1, j, k);
        final boolean flag1 = !this.worldObj.func_147469_q(i + 1, j, k);
        final boolean flag2 = !this.worldObj.func_147469_q(i, j - 1, k);
        final boolean flag3 = !this.worldObj.func_147469_q(i, j + 1, k);
        final boolean flag4 = !this.worldObj.func_147469_q(i, j, k - 1);
        final boolean flag5 = !this.worldObj.func_147469_q(i, j, k + 1);
        byte b0 = 3;
        double d6 = 9999.0D;

        if (flag && d3 < d6) {
            d6 = d3;
            b0 = 0;
        }

        if (flag1 && 1.0D - d3 < d6) {
            d6 = 1.0D - d3;
            b0 = 1;
        }

        if (flag3 && 1.0D - d4 < d6) {
            d6 = 1.0D - d4;
            b0 = 3;
        }

        if (flag4 && d5 < d6) {
            d6 = d5;
            b0 = 4;
        }

        if (flag5 && 1.0D - d5 < d6) {
            d6 = 1.0D - d5;
            b0 = 5;
        }

        final float f = this.rand.nextFloat() * 0.2F + 0.1F;

        if (b0 == 0) {
            this.motionX = (double)(-f);
        }

        if (b0 == 1) {
            this.motionX = (double)f;
        }

        if (b0 == 2) {
            this.motionY = (double)(-f);
        }

        if (b0 == 3) {
            this.motionY = (double)f;
        }

        if (b0 == 4) {
            this.motionZ = (double)(-f);
        }

        if (b0 == 5) {
            this.motionZ = (double)f;
        }

        return true;
    }

    @Override
    protected boolean canTriggerWalking() {
        return false;
    }

    private void collectCollisionBoxes(final AxisAlignedBB swept, final List boxes) {
        final AxisAlignedBB bb = this.boundingBox;

        if (swept.minY < bb.minY) {
            this.collectBlocks(swept, boxes,
                    MathHelper.floor_double(bb.minX), MathHelper.floor_double(bb.maxX),
                    MathHelper.floor_double(swept.minY), MathHelper.floor_double(bb.minY) - 1,
                    MathHelper.floor_double(bb.minZ), MathHelper.floor_double(bb.maxZ));
        } else if (swept.maxY > bb.maxY) {
            this.collectBlocks(swept, boxes,
                    MathHelper.floor_double(bb.minX), MathHelper.floor_double(bb.maxX),
                    MathHelper.floor_double(bb.maxY), MathHelper.floor_double(swept.maxY),
                    MathHelper.floor_double(bb.minZ), MathHelper.floor_double(bb.maxZ));
        }

        if (swept.minX < bb.minX) {
            this.collectBlocks(swept, boxes,
                    MathHelper.floor_double(swept.minX), MathHelper.floor_double(bb.minX) - 1,
                    MathHelper.floor_double(swept.minY), MathHelper.floor_double(swept.maxY),
                    MathHelper.floor_double(bb.minZ), MathHelper.floor_double(bb.maxZ));
        } else if (swept.maxX > bb.maxX) {
            this.collectBlocks(swept, boxes,
                    MathHelper.floor_double(bb.maxX), MathHelper.floor_double(swept.maxX),
                    MathHelper.floor_double(swept.minY), MathHelper.floor_double(swept.maxY),
                    MathHelper.floor_double(bb.minZ), MathHelper.floor_double(bb.maxZ));
        }

        if (swept.minZ < bb.minZ) {
            this.collectBlocks(swept, boxes,
                    MathHelper.floor_double(swept.minX), MathHelper.floor_double(swept.maxX),
                    MathHelper.floor_double(swept.minY), MathHelper.floor_double(swept.maxY),
                    MathHelper.floor_double(swept.minZ), MathHelper.floor_double(bb.minZ) - 1);
        } else if (swept.maxZ > bb.maxZ) {
            this.collectBlocks(swept, boxes,
                    MathHelper.floor_double(swept.minX), MathHelper.floor_double(swept.maxX),
                    MathHelper.floor_double(swept.minY), MathHelper.floor_double(swept.maxY),
                    MathHelper.floor_double(bb.maxZ), MathHelper.floor_double(swept.maxZ));
        }
    }

    private void collectBlocks(final AxisAlignedBB swept, final List boxes, final int x0, final int x1, final int y0, final int y1, final int z0, final int z1) {
        final World world = this.worldObj;

        for (int x = x0; x <= x1; ++x) {
            for (int z = z0; z <= z1; ++z) {
                if (!world.blockExists(x, 64, z)) {
                    continue;
                }

                for (int y = y0; y <= y1; ++y) {
                    final Block block = world.getBlock(x, y, z);

                    if (block.getMaterial() != Material.air) {
                        block.addCollisionBoxesToList(world, x, y, z, swept, boxes, this);
                    }
                }
            }
        }
    }
}
