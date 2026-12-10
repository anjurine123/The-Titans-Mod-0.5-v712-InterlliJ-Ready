// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.misc;

import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S04PacketEntityEquipment;
import net.minecraft.world.WorldServer;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.common.ForgeHooks;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.monster.EntityCreeper;

public class EntityCreeperOther extends EntityCreeper
{
    private final ItemStack[] previousEquipment;
    private int timeSinceIgnited;
    private final int fuseTime;
    private final int explosionRadius;
    
    public EntityCreeperOther(final World p_i1733_1_) {
        super(p_i1733_1_);
        this.previousEquipment = new ItemStack[5];
        this.fuseTime = 30;
        this.explosionRadius = 3;
    }
    
    public boolean isAIEnabled() {
        return true;
    }
    
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(19, 0);
    }
    
    public void readEntityFromNBT(final NBTTagCompound tagCompund) {
        super.readEntityFromNBT(tagCompund);
        this.setMobType(tagCompund.getInteger("Type"));
    }
    
    public void writeEntityToNBT(final NBTTagCompound tagCompound) {
        super.writeEntityToNBT(tagCompound);
        tagCompound.setInteger("Type", this.getMobType());
    }
    
    public int getMobType() {
        return this.dataWatcher.getWatchableObjectInt(19);
    }
    
    public void setMobType(final int miniontype) {
        this.dataWatcher.updateObject(19, miniontype);
    }
    
    protected String getHurtSound() {
        return "mob.creeper.say";
    }
    
    protected String getDeathSound() {
        return "mob.creeper.death";
    }
    
    private void explode() {
        if (!this.worldObj.isRemote) {
            final boolean flag = this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing");
            if (this.getPowered()) {
                this.worldObj.createExplosion(this, this.posX, this.posY, this.posZ, (float)(this.explosionRadius * 2), flag);
            }
            else {
                this.worldObj.createExplosion(this, this.posX, this.posY, this.posZ, (float)this.explosionRadius, flag);
            }
            this.setDead();
        }
    }
    
    public void onUpdate() {
        if (ForgeHooks.onLivingUpdate(this)) {
            return;
        }
        this.onEntityUpdate();
        if (this.isEntityAlive()) {
            if (this.func_146078_ca()) {
                this.setCreeperState(1);
            }
            final int i = this.getCreeperState();
            if (i > 0 && this.timeSinceIgnited == 0) {
                this.playSound("creeper.primed", 1.0f, 0.5f);
            }
            this.timeSinceIgnited += i;
            if (this.timeSinceIgnited < 0) {
                this.timeSinceIgnited = 0;
            }
            if (this.timeSinceIgnited >= this.fuseTime) {
                this.timeSinceIgnited = this.fuseTime;
                this.explode();
            }
        }
        if (!this.worldObj.isRemote && this.worldObj.difficultySetting == EnumDifficulty.PEACEFUL) {
            this.setDead();
        }
        if (!this.worldObj.isRemote) {
            this.updateLeashedState();
        }
        if (!this.worldObj.isRemote) {
            final int i = this.getArrowCountInEntity();
            if (i > 0) {
                if (this.arrowHitTimer <= 0) {
                    this.arrowHitTimer = 20 * (30 - i);
                }
                --this.arrowHitTimer;
                if (this.arrowHitTimer <= 0) {
                    this.setArrowCountInEntity(i - 1);
                }
            }
            for (int j = 0; j < 5; ++j) {
                final ItemStack itemstack = this.previousEquipment[j];
                final ItemStack itemstack2 = this.getEquipmentInSlot(j);
                if (!ItemStack.areItemStacksEqual(itemstack2, itemstack)) {
                    ((WorldServer)this.worldObj).getEntityTracker().func_151247_a(this, new S04PacketEntityEquipment(this.getEntityId(), j, itemstack2));
                    if (itemstack != null) {
                        this.getAttributeMap().removeAttributeModifiers(itemstack.getAttributeModifiers());
                    }
                    if (itemstack2 != null) {
                        this.getAttributeMap().applyAttributeModifiers(itemstack2.getAttributeModifiers());
                    }
                    this.previousEquipment[j] = ((itemstack2 == null) ? null : itemstack2.copy());
                }
            }
            if (this.ticksExisted % 20 == 0) {
                this.func_110142_aN().func_94549_h();
            }
        }
        this.onLivingUpdate();
        final double d0 = this.posX - this.prevPosX;
        final double d2 = this.posZ - this.prevPosZ;
        final float f = (float)(d0 * d0 + d2 * d2);
        float f2 = this.renderYawOffset;
        float f3 = 0.0f;
        this.field_70768_au = this.field_110154_aX;
        float f4 = 0.0f;
        if (f > 0.0025000002f) {
            f4 = 1.0f;
            f3 = (float)Math.sqrt(f) * 3.0f;
            f2 = (float)Math.atan2(d2, d0) * 180.0f / 3.1415927f - 90.0f;
        }
        if (this.swingProgress > 0.0f) {
            f2 = this.rotationYaw;
        }
        if (!this.onGround) {
            f4 = 0.0f;
        }
        this.field_110154_aX += (f4 - this.field_110154_aX) * 0.3f;
        this.worldObj.theProfiler.startSection("headTurn");
        f3 = this.func_110146_f(f2, f3);
        this.worldObj.theProfiler.endSection();
        this.worldObj.theProfiler.startSection("rangeChecks");
        while (this.rotationYaw - this.prevRotationYaw < -180.0f) {
            this.prevRotationYaw -= 360.0f;
        }
        while (this.rotationYaw - this.prevRotationYaw >= 180.0f) {
            this.prevRotationYaw += 360.0f;
        }
        while (this.renderYawOffset - this.prevRenderYawOffset < -180.0f) {
            this.prevRenderYawOffset -= 360.0f;
        }
        while (this.renderYawOffset - this.prevRenderYawOffset >= 180.0f) {
            this.prevRenderYawOffset += 360.0f;
        }
        while (this.rotationPitch - this.prevRotationPitch < -180.0f) {
            this.prevRotationPitch -= 360.0f;
        }
        while (this.rotationPitch - this.prevRotationPitch >= 180.0f) {
            this.prevRotationPitch += 360.0f;
        }
        while (this.rotationYawHead - this.prevRotationYawHead < -180.0f) {
            this.prevRotationYawHead -= 360.0f;
        }
        while (this.rotationYawHead - this.prevRotationYawHead >= 180.0f) {
            this.prevRotationYawHead += 360.0f;
        }
        this.worldObj.theProfiler.endSection();
        this.field_70764_aw += f3;
    }
}
