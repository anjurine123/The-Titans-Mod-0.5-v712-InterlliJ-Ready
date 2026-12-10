// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.misc;

import net.minecraft.util.EntityDamageSourceIndirect;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.material.Material;
import net.minecraft.util.MathHelper;
import cpw.mods.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.event.entity.living.EnderTeleportEvent;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.world.World;
import net.minecraft.entity.passive.EntitySquid;

public class EntityEnderSquid extends EntitySquid
{
    public EntityEnderSquid(final World p_i1693_1_) {
        super(p_i1693_1_);
        this.experienceValue = 5;
    }
    
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(24.0);
    }
    
    public boolean getCanSpawnHere() {
        return this.worldObj.checkNoEntityCollision(this.boundingBox) && this.worldObj.getCollidingBoundingBoxes(this, this.boundingBox).isEmpty() && !this.worldObj.isAnyLiquid(this.boundingBox);
    }
    
    protected void dropFewItems(final boolean p_70628_1_, final int p_70628_2_) {
        for (int j = this.rand.nextInt(3 + p_70628_2_) + 1, k = 0; k < j; ++k) {
            this.entityDropItem(new ItemStack(Items.dye, 1, 0), 0.0f);
        }
        for (int j = this.rand.nextInt(2 + p_70628_2_) + 1, k = 0; k < j; ++k) {
            this.dropItem(Items.ender_pearl, 1);
        }
        if (p_70628_1_ && (this.rand.nextInt(3) == 0 || this.rand.nextInt(1 + p_70628_2_) > 0)) {
            this.dropItem(Items.ender_eye, 1);
        }
    }
    
    protected boolean teleportRandomly() {
        final double d0 = this.posX + (this.rand.nextDouble() - 0.5) * 16.0;
        final double d2 = this.posY + (this.rand.nextDouble() - 0.5) * 16.0;
        final double d3 = this.posZ + (this.rand.nextDouble() - 0.5) * 16.0;
        return this.teleportTo(d0, d2, d3);
    }
    
    protected boolean teleportTo(final double p_70825_1_, final double p_70825_3_, final double p_70825_5_) {
        final EnderTeleportEvent event = new EnderTeleportEvent(this, p_70825_1_, p_70825_3_, p_70825_5_, 0.0f);
        if (MinecraftForge.EVENT_BUS.post(event)) {
            return false;
        }
        final double d3 = this.posX;
        final double d4 = this.posY;
        final double d5 = this.posZ;
        this.posX = event.targetX;
        this.posY = event.targetY;
        this.posZ = event.targetZ;
        final int i = MathHelper.floor_double(this.posX);
        final int j = MathHelper.floor_double(this.posY);
        final int k = MathHelper.floor_double(this.posZ);
        if (this.worldObj.getBlock(i, j, k).isOpaqueCube()) {
            this.setPosition(this.posX, this.worldObj.getTopSolidOrLiquidBlock(i, k), this.posZ);
        }
        else {
            this.setPosition(this.posX, this.posY, this.posZ);
        }
        this.worldObj.playSoundEffect(d3, d4, d5, "mob.endermen.portal", 1.0f, 1.0f);
        this.playSound("mob.endermen.portal", 1.0f, 1.0f);
        return true;
    }
    
    public boolean isWet() {
        return this.worldObj.handleMaterialAcceleration(this.boundingBox.expand(0.0, -0.6000000238418579, 0.0), Material.water, this) || this.worldObj.canLightningStrikeAt(MathHelper.floor_double(this.posX), MathHelper.floor_double(this.posY), MathHelper.floor_double(this.posZ)) || this.worldObj.canLightningStrikeAt(MathHelper.floor_double(this.posX), MathHelper.floor_double(this.posY + this.height), MathHelper.floor_double(this.posZ));
    }
    
    public boolean isInWater() {
        return true;
    }
    
    protected int getExperiencePoints(final EntityPlayer p_70693_1_) {
        if (this.experienceValue > 0) {
            int i = this.experienceValue;
            final ItemStack[] aitemstack = this.getLastActiveItems();
            for (int j = 0; j < aitemstack.length; ++j) {
                if (aitemstack[j] != null && this.equipmentDropChances[j] <= 1.0f) {
                    i += 1 + this.rand.nextInt(3);
                }
            }
            return i + this.rand.nextInt(this.experienceValue);
        }
        return this.experienceValue;
    }
    
    public void onLivingUpdate() {
        this.inWater = this.isInWater();
        this.fallDistance = 0.0f;
        this.entityAge = 0;
        super.onLivingUpdate();
        if (this.isWet()) {
            this.attackEntityFrom(DamageSource.drown, 1.0f);
        }
        if (this.isWet() || this.isBurning() || this.isEntityInsideOpaqueBlock()) {
            this.teleportRandomly();
        }
        if (!this.worldObj.isRemote && this.worldObj.getClosestVulnerablePlayerToEntity(this, 4.0) != null) {
            this.teleportTo(this.posX + (this.rand.nextDouble() - 0.5) * 8.0, this.posY + 12.0, this.posX + (this.rand.nextDouble() - 0.5) * 8.0);
        }
    }
    
    public boolean attackEntityFrom(final DamageSource p_70097_1_, final float p_70097_2_) {
        if (this.isEntityInvulnerable()) {
            return false;
        }
        if (p_70097_1_ instanceof EntityDamageSourceIndirect) {
            for (int i = 0; i < 64; ++i) {
                if (this.teleportRandomly()) {
                    return false;
                }
            }
        }
        if (super.attackEntityFrom(p_70097_1_, p_70097_2_)) {
            if (this.rand.nextInt(10) == 0 || p_70097_2_ >= 5.0f) {
                this.teleportRandomly();
            }
            return true;
        }
        return false;
    }
}
