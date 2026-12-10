// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.misc;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.init.Blocks;
import net.minecraft.util.*;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;

public class EntityXPBomb extends EntityGiantBomb
{
    public int xpColor;
    private int xpMax;
    
    public EntityXPBomb(final World p_i1773_1_) {
        super(p_i1773_1_);
        this.xpMax = 0;
        this.rotationYaw = (float)(Math.random() * 360.0);
        this.motionX = (float)(Math.random() * 0.20000000298023224 - 0.10000000149011612) * 3.0f;
        this.motionY = (float)(Math.random() * 0.2) * 2.0f + 0.5;
        this.motionZ = (float)(Math.random() * 0.20000000298023224 - 0.10000000149011612) * 3.0f;
        this.setSize(16.0f, 16.0f);
    }
    
    public EntityXPBomb(final World p_i1775_1_, final double p_i1775_2_, final double p_i1775_4_, final double p_i1775_6_) {
        this(p_i1775_1_);
        this.setPosition(p_i1775_2_, p_i1775_4_, p_i1775_6_);
    }
    
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(20, 0);
    }
    
    public int getXPCount() {
        return this.dataWatcher.getWatchableObjectInt(20);
    }
    
    public void setXPCount(final int p_82215_1_) {
        this.dataWatcher.updateObject(20, p_82215_1_);
    }
    
    public void writeEntityToNBT(final NBTTagCompound p_70014_1_) {
        super.writeEntityToNBT(p_70014_1_);
        p_70014_1_.setShort("Value", (short)this.getXPCount());
    }
    
    public void readEntityFromNBT(final NBTTagCompound p_70037_1_) {
        super.readEntityFromNBT(p_70037_1_);
        this.setXPCount(p_70037_1_.getShort("Value"));
    }
    
    public boolean isBurning() {
        return false;
    }
    
    protected float getGravityVelocity() {
        return 0.05f;
    }
    
    protected void onImpact(final MovingObjectPosition movingObject) {
    }
    
    public boolean canBeCollidedWith() {
        return true;
    }
    
    protected void onCollide(final EntityPlayer player) {
        if (this.getXPCount() > 0) {
            player.addExperience(MathHelper.clamp_int(this.getXPCount() - 1000, 0, 1000));
            this.setXPCount(Math.max(this.getXPCount() - 1000, 0));
        }
        else {
            this.setDead();
        }
    }
    
    public boolean attackEntityFrom(final DamageSource source, final float amount) {
        if (this.isEntityInvulnerable()) {
            return false;
        }
        if (!this.worldObj.isRemote && !this.isDead && source.getEntity() != null && !source.isExplosion()) {
            for (int i1 = 0; i1 < 48; ++i1) {
                final int j = this.getXPCount() / 48;
                final EntityXPOrb entityXPOrb;
                final EntityXPOrb orb = entityXPOrb = new EntityXPOrb(this.worldObj, this.posX, this.posY + 1.0, this.posZ, j);
                entityXPOrb.motionY += 0.5;
                orb.xpValue = j;
                this.worldObj.spawnEntityInWorld(orb);
            }
            this.setDead();
        }
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public int getBrightnessForRender(final float p_70070_1_) {
        float f1 = 0.5f;
        final int i = super.getBrightnessForRender(p_70070_1_);
        int j = i & 0xFF;
        final int k = i >> 16 & 0xFF;
        j += (int)(f1 * 15.0f * 16.0f);
        if (j > 240) {
            j = 240;
        }
        return j | k << 16;
    }
    
    public void setDead() {
        super.setDead();
        this.playSound("random.explode", 5.0f, (1.0f + (this.worldObj.rand.nextFloat() - this.worldObj.rand.nextFloat()) * 0.2f) * 0.7f);
        this.playSound("random.orb", 5.0f, (1.0f + (this.worldObj.rand.nextFloat() - this.worldObj.rand.nextFloat()) * 0.2f) * 0.7f);
        this.worldObj.spawnParticle((this.getXPCount() >= 2000) ? "hugeexplosion" : "largeexplode", this.posX + (this.rand.nextDouble() - 0.5) * this.width, this.posY + 3.0 + (this.rand.nextDouble() - 0.5) * this.height, this.posZ + (this.rand.nextDouble() - 0.5) * this.width, 0.0, 0.0, 0.0);
    }
    
    public void onUpdate() {
        if (this.getXPCount() > this.xpMax) {
            this.xpMax = this.getXPCount();
        }
        EntityPlayer closestPlayer = this.worldObj.getClosestPlayerToEntity(this, 32.0);
        if (closestPlayer != null) {
            final double d1 = (closestPlayer.posX - this.posX) / 32.0;
            final double d2 = (closestPlayer.posY + closestPlayer.getEyeHeight() - this.posY) / 32.0;
            final double d3 = (closestPlayer.posZ - this.posZ) / 32.0;
            final double d4 = Math.sqrt(d1 * d1 + d2 * d2 + d3 * d3);
            double d5 = 1.0 - d4;
            if (d4 > 1.0E-4 && d5 > 0.0) {
                d5 *= d5;
                this.motionX += d1 / d4 * d5 * 0.1;
                this.motionY += d2 / d4 * d5 * 0.1;
                this.motionZ += d3 / d4 * d5 * 0.1;
            }
            closestPlayer = this.worldObj.getClosestPlayerToEntity(this, this.width);
            if (closestPlayer != null) {
                this.onCollide(closestPlayer);
            }
        }
        this.onEntityUpdate();
        this.prevPosX = this.posX;
        this.prevPosY = this.posY;
        this.prevPosZ = this.posZ;
        this.motionY -= 0.03999999910593033;
        this.noClip = this.func_145771_j(this.posX, (this.boundingBox.minY + this.boundingBox.maxY) / 2.0, this.posZ);
        this.moveEntity(this.motionX, this.motionY, this.motionZ);
        float f = 0.98f;
        if (this.onGround) {
            f = this.worldObj.getBlock(MathHelper.floor_double(this.posX), MathHelper.floor_double(this.boundingBox.minY) - 1, MathHelper.floor_double(this.posZ)).slipperiness * 0.98f;
        }
        this.motionX *= f;
        this.motionY *= 0.9800000190734863;
        this.motionZ *= f;
        if (this.onGround) {
            this.motionY *= -0.5;
            if (Math.abs(this.motionX) < 1.0E-4) {
                this.motionX = 0.0;
            }
            if (Math.abs(this.motionZ) < 1.0E-4) {
                this.motionZ = 0.0;
            }
        }
        ++this.xpColor;
    }
}
