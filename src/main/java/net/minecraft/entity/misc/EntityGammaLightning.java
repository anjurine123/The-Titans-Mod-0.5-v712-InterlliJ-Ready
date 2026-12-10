// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.misc;

import net.minecraft.nbt.NBTTagCompound;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.List;
import net.minecraft.theTitans.common.api.DamageSourceExtra;
import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.titan.EntityTitan;
import net.minecraft.entity.titan.EntityTitanPart;
import net.minecraft.entity.Entity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.init.Blocks;
import net.minecraft.block.material.Material;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import net.minecraft.entity.effect.EntityLightningBolt;

public class EntityGammaLightning extends EntityLightningBolt
{
    private int lightningState;
    public long boltVertex;
    private int boltLivingTime;
    
    public EntityGammaLightning(final World p_i1703_1_, final float red, final float green, final float blue) {
        super(p_i1703_1_, red, green, blue);
        this.setSize(3.0f, 3.0f);
        this.setRed(red);
        this.setGreen(green);
        this.setBlue(blue);
        this.lightningState = 2;
        this.boltVertex = this.rand.nextLong();
        this.boltLivingTime = this.rand.nextInt(3) + 1;
    }
    
    public EntityGammaLightning(final World p_i1703_1_, final double p_i1703_2_, final double p_i1703_4_, final double p_i1703_6_, final float red, final float green, final float blue) {
        this(p_i1703_1_, red, green, blue);
        this.setPosition(p_i1703_2_, p_i1703_4_, p_i1703_6_);
    }
    
    public void setPosition(final double p_70107_1_, final double p_70107_3_, final double p_70107_5_) {
        super.setPosition(p_70107_1_, p_70107_3_, p_70107_5_);
        if (this.worldObj.isRemote) {
            this.serverPosX = (int)p_70107_1_;
            this.serverPosY = (int)p_70107_3_;
            this.serverPosZ = (int)p_70107_5_;
        }
    }
    
    public void onUpdate() {
        if (this.worldObj.isRemote) {
            this.serverPosX = (int)this.posX;
            this.serverPosY = (int)this.posY;
            this.serverPosZ = (int)this.posZ;
        }
        if (this.lightningState == 2) {
            final float volume = 0.5f + this.rand.nextFloat();
            this.worldObj.playSoundEffect(this.posX, this.posY, this.posZ, "ambient.weather.thunder", 10000.0f, volume);
            this.worldObj.playSoundEffect(this.posX, this.posY, this.posZ, "ambient.weather.thunder", 10000.0f, volume + 0.1f);
            this.worldObj.playSoundEffect(this.posX, this.posY, this.posZ, "ambient.weather.thunder", 10000.0f, volume + 0.2f);
            this.worldObj.playSoundEffect(this.posX, this.posY, this.posZ, "ambient.weather.thunder", 10000.0f, volume + 0.3f);
            this.worldObj.playSoundEffect(this.posX, this.posY, this.posZ, "random.explode", 10.0f, 0.7f);
        }
        --this.lightningState;
        if (this.lightningState < 0) {
            if (this.boltLivingTime == 0) {
                if (!this.worldObj.isRemote && this.worldObj.getGameRules().getGameRuleBooleanValue("doFireTick") && this.worldObj.doChunksNearChunkExist(MathHelper.floor_double(this.posX), MathHelper.floor_double(this.posY), MathHelper.floor_double(this.posZ), 10)) {
                    int i = MathHelper.floor_double(this.posX);
                    int j = MathHelper.floor_double(this.posY);
                    int k = MathHelper.floor_double(this.posZ);
                    if (this.worldObj.getBlock(i, j, k).getMaterial() == Material.air && Blocks.fire.canPlaceBlockAt(this.worldObj, i, j, k)) {
                        this.worldObj.setBlock(i, j, k, Blocks.fire);
                    }
                    for (i = 0; i < 16; ++i) {
                        j = MathHelper.floor_double(this.posX) + this.rand.nextInt(6) - 3;
                        k = MathHelper.floor_double(this.posY) + this.rand.nextInt(6) - 3;
                        final int l = MathHelper.floor_double(this.posZ) + this.rand.nextInt(6) - 3;
                        if (this.worldObj.getBlock(j, k, l).getMaterial() == Material.air && Blocks.fire.canPlaceBlockAt(this.worldObj, j, k, l)) {
                            this.worldObj.setBlock(j, k, l, Blocks.fire);
                        }
                    }
                }
                this.setDead();
            }
            else if (this.lightningState < -this.rand.nextInt(10)) {
                --this.boltLivingTime;
                this.lightningState = 1;
                this.boltVertex = this.rand.nextLong();
                if (!this.worldObj.isRemote && this.worldObj.getGameRules().getGameRuleBooleanValue("doFireTick") && this.worldObj.doChunksNearChunkExist(MathHelper.floor_double(this.posX), MathHelper.floor_double(this.posY), MathHelper.floor_double(this.posZ), 10)) {
                    final int i = MathHelper.floor_double(this.posX);
                    final int j = MathHelper.floor_double(this.posY);
                    final int k = MathHelper.floor_double(this.posZ);
                    if (this.worldObj.getBlock(i, j, k).getMaterial() == Material.air && Blocks.fire.canPlaceBlockAt(this.worldObj, i, j, k)) {
                        this.worldObj.setBlock(i, j, k, Blocks.fire);
                    }
                }
            }
        }
        if (this.lightningState >= 0) {
            this.worldObj.lastLightningBolt = 2;
            final double d0 = 10.0;
            final List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, AxisAlignedBB.getBoundingBox(this.posX - d0, this.posY - d0, this.posZ - d0, this.posX + d0, this.posY + d0, this.posZ + d0));
            for (Object o : list) {
                final Entity entity = (Entity) o;
                if (entity != null && !(entity instanceof EntityTitanPart) && !(entity instanceof EntityTitan) && !entity.isImmuneToFire()) {
                    if (!(entity instanceof EntityPlayer) || !((EntityPlayer) entity).inventory.hasItem(TitanItems.optimaAxe) && !((EntityPlayer) entity).inventory.hasItem(TitanItems.ultimaBlade)) {
                        entity.onStruckByLightning(null);
                        entity.setFire(1000);
                        entity.attackEntityFrom(DamageSourceExtra.lightningBolt, 200.0f);
                        entity.hurtResistantTime = 0;
                    }
                    if (entity instanceof EntityPlayer && (((EntityPlayer) entity).inventory.hasItem(TitanItems.optimaAxe) || ((EntityPlayer) entity).inventory.hasItem(TitanItems.ultimaBlade)) && ((EntityPlayer) entity).isBlocking()) {
                        entity.motionX = 0.0;
                        entity.motionY = 0.0;
                        entity.motionZ = 0.0;
                        entity.posX = entity.lastTickPosX;
                        entity.posY = entity.lastTickPosY;
                        entity.posZ = entity.lastTickPosZ;
                    }
                }
                if (entity != null && entity.getClass() == EntityLightningBolt.class) {
                    entity.setDead();
                }
            }
        }
        this.prevPosX = this.posX;
        this.prevPosY = this.posY;
        this.prevPosZ = this.posZ;
        this.onEntityUpdate();
    }
    
    @SideOnly(Side.CLIENT)
    public boolean isInRangeToRenderDist(final double p_70112_1_) {
        return true;
    }
    
    protected void entityInit() {
        this.dataWatcher.addObject(15, 0.0f);
        this.dataWatcher.addObject(16, 0.56f);
        this.dataWatcher.addObject(17, 0.0f);
    }
    
    public final float getRed() {
        return this.dataWatcher.getWatchableObjectFloat(15);
    }
    
    public void setRed(final float p_70606_1_) {
        this.dataWatcher.updateObject(15, MathHelper.clamp_float(p_70606_1_, 0.0f, 1.0f));
    }
    
    public final float getGreen() {
        return this.dataWatcher.getWatchableObjectFloat(16);
    }
    
    public void setGreen(final float p_70606_1_) {
        this.dataWatcher.updateObject(16, MathHelper.clamp_float(p_70606_1_, 0.0f, 1.0f));
    }
    
    public final float getBlue() {
        return this.dataWatcher.getWatchableObjectFloat(17);
    }
    
    public void setBlue(final float p_70606_1_) {
        this.dataWatcher.updateObject(17, MathHelper.clamp_float(p_70606_1_, 0.0f, 1.0f));
    }
    
    protected void readEntityFromNBT(final NBTTagCompound p_70037_1_) {
        this.setRed(p_70037_1_.getFloat("R"));
        this.setGreen(p_70037_1_.getFloat("G"));
        this.setBlue(p_70037_1_.getFloat("B"));
    }
    
    protected void writeEntityToNBT(final NBTTagCompound p_70014_1_) {
        p_70014_1_.setFloat("R", this.getRed());
        p_70014_1_.setFloat("G", this.getGreen());
        p_70014_1_.setFloat("B", this.getBlue());
    }
}
