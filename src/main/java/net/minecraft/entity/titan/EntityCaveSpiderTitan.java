// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan;

import net.minecraft.util.MathHelper;
import net.minecraft.util.DamageSource;
import net.minecraft.item.ItemStack;
import thehippomaster.AnimationAPI.AnimationAPI;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.ChatComponentText;
import net.minecraft.init.Items;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.Potion;
import net.minecraft.entity.Entity;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.entity.titan.minion.EntityCaveSpiderMinion;
import net.minecraft.entity.projectile.EntityWebShot;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.titan.ai.EntityAINearestTargetTitan;
import net.minecraft.entity.deity.IDeity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.world.World;

public class EntityCaveSpiderTitan extends EntitySpiderTitan
{
    public boolean isSubdued;
    
    public EntityCaveSpiderTitan(final World worldIn) {
        super(worldIn);
        this.experienceValue = 9000 + this.getExtraPower() * 350;
    }
    
    @Override
    public float getTitanSizeMultiplier() {
        return super.getTitanSizeMultiplier() * 0.7f;
    }
    
    @Override
    protected void applyEntityAI() {
        this.targetTasks.addTask(1, new EntityAIHurtByTarget(this, true));
        if (TheTitans.TitansFFAMode) {
            this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IDeity.CaveSpiderTitanSorter));
        }
        else {
            this.targetTasks.addTask(0, new EntityAINearestTargetTitan(this, EntityLivingBase.class, 0, false, false, IDeity.SearchForAThingToKill));
        }
    }
    
    @Override
    public double getHealthValue() {
        return super.getHealthValue();
    }
    
    @Override
    public double getAttackValue(final double baseDamage) {
        return super.getAttackValue(baseDamage);
    }
    
    @Override
    public int getNameColor() {
        switch (this.getTitanVariant()) {
            case 1: {
                return 6083552;
            }
            case 2: {
                return 9811642;
            }
            case 3: {
                return 292141;
            }
            case 4: {
                return 8453119;
            }
            case 5: {
                return 1114898;
            }
            default: {
                return 3220116;
            }
        }
    }
    
    public void updateRiderPosition() {
        if (this.riddenByEntity != null) {
            this.riddenByEntity.setPosition(this.posX, this.posY + (8.8 + this.getExtraPower() * 0.1), this.posZ);
        }
    }
    
    protected boolean isMovementBlocked() {
        return (this.isSubdued && this.riddenByEntity == null) || super.isMovementBlocked();
    }
    
    @Override
    public void readEntityFromNBT(final NBTTagCompound tagCompund) {
        super.readEntityFromNBT(tagCompund);
        this.isSubdued = tagCompund.getBoolean("Subdued");
    }
    
    @Override
    public void writeEntityToNBT(final NBTTagCompound tagCompound) {
        super.writeEntityToNBT(tagCompound);
        tagCompound.setBoolean("Subdued", this.isSubdued);
    }
    
    @Override
    public boolean canBeCollidedWith() {
        return this.isStunned || this.isSubdued;
    }
    
    @Override
    public double getSpeed() {
        return ((this.getBonusID() == 1) ? 0.65 : 0.6) + this.getExtraPower() * 0.001;
    }
    
    @Override
    public boolean canAttackClass(final Class p_70686_1_) {
        return p_70686_1_ != this.head.getClass() && p_70686_1_ != this.thorax.getClass() && p_70686_1_ != this.abdomen.getClass() && p_70686_1_ != this.rightlegs.getClass() && p_70686_1_ != this.leftlegs.getClass() && p_70686_1_ != EntityWebShot.class && p_70686_1_ != EntityCaveSpiderMinion.class && p_70686_1_ != EntityCaveSpiderTitan.class;
    }
    
    @Override
    public boolean getCanSpawnHere() {
        return this.rand.nextInt(50) == 0 && this.worldObj.difficultySetting != EnumDifficulty.PEACEFUL && this.isValidLightLevel();
    }
    
    @Override
    public int getMinionSpawnRate() {
        return TheTitans.CaveSpiderTitanMinionSpawnrate;
    }
    
    @Override
    public void addAdditionAttackEffects(final Entity damagedEntity) {
        super.addAdditionAttackEffects(damagedEntity);
        if (damagedEntity instanceof EntityLivingBase) {
            ((EntityLivingBase)damagedEntity).addPotionEffect(new PotionEffect(Potion.poison.id, 800, 3));
        }
    }
    
    public boolean interact(final EntityPlayer p_70085_1_) {
        final ItemStack itemstack = p_70085_1_.inventory.getCurrentItem();
        p_70085_1_.swingItem();
        super.interact(p_70085_1_);
        if (this.isStunned && !this.isSubdued) {
            if (itemstack != null && itemstack.getItem() == Items.golden_apple) {
                this.isSubdued = true;
                this.worldObj.playSoundAtEntity(this, "random.levelup", 10.0f, 1.0f);
                p_70085_1_.addChatMessage(new ChatComponentText(this.getCustomNameTag() + " has been subdued by " + p_70085_1_.getCommandSenderName()));
                return true;
            }
        }
        else if (this.isSubdued) {
            if (itemstack == null && p_70085_1_.ridingEntity == null) {
                p_70085_1_.mountEntity(this);
            }
            else if (itemstack != null) {
                if (itemstack.getItem() == Items.cooked_chicken) {
                    AnimationAPI.sendAnimPacket(this, 3);
                    this.setAnimID(3);
                }
                if (itemstack.getItem() == Items.bone) {
                    AnimationAPI.sendAnimPacket(this, 9);
                    this.setAnimID(9);
                }
            }
        }
        return false;
    }
    
    @Override
    public boolean attackEntityFrom(final DamageSource source, final float amount) {
        return !this.isEntityInvulnerable() && super.attackEntityFrom(source, amount);
    }
    
    public void moveEntityWithHeading(float p_70612_1_, float p_70612_2_) {
        if (this.riddenByEntity != null && this.riddenByEntity instanceof EntityLivingBase && this.isSubdued) {
            this.setAttackTarget(null);
            this.rotationPitch = this.riddenByEntity.rotationPitch;
            this.rotationYawHead = ((EntityLivingBase)this.riddenByEntity).rotationYawHead;
            this.setRotation(this.rotationYaw, this.rotationPitch);
            p_70612_1_ = ((EntityLivingBase)this.riddenByEntity).moveStrafing;
            p_70612_2_ = ((EntityLivingBase)this.riddenByEntity).moveForward;
            if (((EntityLivingBase)this.riddenByEntity).moveForward > 0.0f) {
                this.addVelocity(-MathHelper.sin(((EntityLivingBase)this.riddenByEntity).rotationYawHead * 3.1415927f / 180.0f) * this.getSpeed(), 0.0, MathHelper.cos(((EntityLivingBase)this.riddenByEntity).rotationYawHead * 3.1415927f / 180.0f) * this.getSpeed());
            }
            if (((EntityLivingBase)this.riddenByEntity).moveForward < 0.0f) {
                this.addVelocity(-MathHelper.sin(((EntityLivingBase)this.riddenByEntity).rotationYawHead * 3.1415927f / 180.0f) * -this.getSpeed(), 0.0, MathHelper.cos(((EntityLivingBase)this.riddenByEntity).rotationYawHead * 3.1415927f / 180.0f) * -this.getSpeed());
            }
            if (this.onGround && this.riddenByEntity.rotationPitch < -80.0f) {
                this.jump();
            }
            if (!this.worldObj.isRemote) {
                super.moveEntityWithHeading(p_70612_1_, p_70612_2_);
            }
            this.prevLimbSwingAmount = this.limbSwingAmount;
            final double d1 = this.posX - this.prevPosX;
            final double d2 = this.posZ - this.prevPosZ;
            float f4 = MathHelper.sqrt_double(d1 * d1 + d2 * d2) * 4.0f;
            if (f4 > 1.0f) {
                f4 = 1.0f;
            }
            this.limbSwingAmount += (f4 - this.limbSwingAmount) * 0.4f;
            this.limbSwing += this.limbSwingAmount;
        }
        else {
            super.moveEntityWithHeading(p_70612_1_, p_70612_2_);
        }
    }
    
    @Override
    protected double cap() {
        return super.cap();
    }
}
