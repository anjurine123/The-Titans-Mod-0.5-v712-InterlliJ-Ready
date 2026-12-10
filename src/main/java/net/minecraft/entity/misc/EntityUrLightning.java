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
import net.minecraft.entity.titan.EntityTitanSpirit;
import net.minecraft.entity.titan.EntityTitan;
import net.minecraft.entity.titan.EntityTitanPart;
import net.minecraft.entity.Entity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.init.Blocks;
import net.minecraft.block.material.Material;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import net.minecraft.entity.effect.EntityLightningBolt;

public class EntityUrLightning extends EntityLightningBolt
{
    private int lightningState;
    public final long boltVertex;
    private final int boltLivingTime;
    
    public EntityUrLightning(final World p_i1703_1_, final double p_i1703_2_, final double p_i1703_4_, final double p_i1703_6_) {
        super(p_i1703_1_, p_i1703_2_, p_i1703_4_, p_i1703_6_);
        this.setSize(6.0f, 6.0f);
        this.lightningState = 2;
        this.boltVertex = this.rand.nextLong();
        this.boltLivingTime = this.rand.nextInt(3) + 1;
    }
    
    public void onUpdate() {
        if (this.lightningState == 2) {
            final float volume = 0.5f + this.rand.nextFloat();
            this.worldObj.playSoundEffect(this.posX, this.posY, this.posZ, "ambient.weather.thunder", 10000.0f, volume);
            this.worldObj.playSoundEffect(this.posX, this.posY, this.posZ, "ambient.weather.thunder", 10000.0f, volume + 0.1f);
            this.worldObj.playSoundEffect(this.posX, this.posY, this.posZ, "ambient.weather.thunder", 10000.0f, volume + 0.2f);
            this.worldObj.playSoundEffect(this.posX, this.posY, this.posZ, "ambient.weather.thunder", 10000.0f, volume + 0.3f);
            this.worldObj.playSoundEffect(this.posX, this.posY, this.posZ, "ambient.weather.thunder", 10000.0f, volume - 0.1f);
            this.worldObj.playSoundEffect(this.posX, this.posY, this.posZ, "ambient.weather.thunder", 10000.0f, volume - 0.2f);
            this.worldObj.playSoundEffect(this.posX, this.posY, this.posZ, "ambient.weather.thunder", 10000.0f, volume - 0.3f);
            this.worldObj.playSoundEffect(this.posX, this.posY, this.posZ, "random.explode", 10.0f, 0.5f);
        }
        --this.lightningState;
        if (this.lightningState < 0 && this.boltLivingTime == 0) {
            if (!this.worldObj.isRemote && this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing") && this.worldObj.doChunksNearChunkExist(MathHelper.floor_double(this.posX), MathHelper.floor_double(this.posY), MathHelper.floor_double(this.posZ), 10)) {
                int i = MathHelper.floor_double(this.posX);
                int j = MathHelper.floor_double(this.posY);
                int k = MathHelper.floor_double(this.posZ);
                for (i = 0; i < 100; ++i) {
                    j = MathHelper.floor_double(this.posX) + this.rand.nextInt(10) - 5;
                    k = MathHelper.floor_double(this.posY) + this.rand.nextInt(10) - 5;
                    final int l = MathHelper.floor_double(this.posZ) + this.rand.nextInt(10) - 5;
                    if (this.worldObj.getBlock(j, k, l).getMaterial() != Material.air) {
                        this.worldObj.setBlock(j, k, l, Blocks.air);
                    }
                }
            }
            this.setDead();
        }
        if (this.lightningState >= 0) {
            this.worldObj.lastLightningBolt = 2;
            final double d0 = 20.0;
            final List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, AxisAlignedBB.getBoundingBox(this.posX - d0, this.posY - d0, this.posZ - d0, this.posX + d0, this.posY + d0, this.posZ + d0));
            for (Object o : list) {
                final Entity entity = (Entity) o;
                if (entity != null && !(entity instanceof EntityTitanPart) && !(entity instanceof EntityTitan) && !(entity instanceof EntityTitanSpirit)) {
                    if (!(entity instanceof EntityPlayer) || !((EntityPlayer) entity).inventory.hasItem(TitanItems.optimaAxe) && !((EntityPlayer) entity).inventory.hasItem(TitanItems.ultimaBlade)) {
                        entity.setFire(Integer.MAX_VALUE);
                        entity.attackEntityFrom(DamageSourceExtra.lightningBolt, 2000.0f);
                        entity.hurtResistantTime = 0;
                        if (!(entity instanceof EntityPlayer)) {
                            entity.isDead = true;
                        }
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
            }
        }
        this.prevPosX = this.posX;
        this.prevPosY = this.posY;
        this.prevPosZ = this.posZ;
        super.onUpdate();
    }
    
    @SideOnly(Side.CLIENT)
    public boolean isInRangeToRenderDist(final double p_70112_1_) {
        return true;
    }
    
    protected void entityInit() {
    }
    
    protected void readEntityFromNBT(final NBTTagCompound p_70037_1_) {
    }
    
    protected void writeEntityToNBT(final NBTTagCompound p_70014_1_) {
    }
}
