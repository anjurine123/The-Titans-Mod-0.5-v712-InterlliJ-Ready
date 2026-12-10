// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.projectile;

import java.util.List;
import net.minecraft.util.MathHelper;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.Potion;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.theTitans.common.api.DamageSourceExtra;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.boss.EntityDragonPart;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.titan.EntityTitan;
import net.minecraft.util.MovingObjectPosition;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;

public class EntityHomingWitherSkull extends EntityWitherSkull
{
    public int lifetime;
    public int explosivePower;
    public int extraDamage;
    public float speedFactor;
    public Entity assginedEntity;
    
    public EntityHomingWitherSkull(final World worldIn) {
        super(worldIn);
        this.setSize(0.5f, 0.5f);
    }
    
    public EntityHomingWitherSkull(final World worldIn, final EntityLivingBase p_i1794_2_, final double p_i1794_3_, final double p_i1794_5_, final double p_i1794_7_) {
        super(worldIn, p_i1794_2_, p_i1794_3_, p_i1794_5_, p_i1794_7_);
        this.setSize(0.5f, 0.5f);
    }
    
    @SideOnly(Side.CLIENT)
    public EntityHomingWitherSkull(final World worldIn, final double p_i1795_2_, final double p_i1795_4_, final double p_i1795_6_, final double p_i1795_8_, final double p_i1795_10_, final double p_i1795_12_) {
        super(worldIn, p_i1795_2_, p_i1795_4_, p_i1795_6_, p_i1795_8_, p_i1795_10_, p_i1795_12_);
        this.setSize(0.5f, 0.5f);
    }
    
    protected void onImpact(final MovingObjectPosition movingObject) {
        if (!this.worldObj.isRemote) {
            if (movingObject.entityHit != null) {
                if (this.shootingEntity != null) {
                    if (movingObject.entityHit instanceof EntityLivingBase) {
                        ((EntityLivingBase)movingObject.entityHit).setRevengeTarget(this.shootingEntity);
                        movingObject.entityHit.hurtResistantTime = 5;
                        if ((movingObject.entityHit.height >= 6.0f || ((EntityLivingBase)movingObject.entityHit).getTotalArmorValue() > 24) && !(movingObject.entityHit instanceof EntityTitan) && !(movingObject.entityHit instanceof EntityDragon) && !(movingObject.entityHit instanceof EntityDragonPart) && !(movingObject.entityHit instanceof EntityPlayer)) {
                            movingObject.entityHit.attackEntityFrom(DamageSourceExtra.destroy, Float.MAX_VALUE);
                        }
                    }
                    if (movingObject.entityHit instanceof EntityDragon || movingObject.entityHit instanceof EntityDragonPart) {
                        if (movingObject.entityHit.height >= 6.0f) {
                            movingObject.entityHit.attackEntityFrom(DamageSourceExtra.causeHomingSkullDamageVSEnderDragon(this.shootingEntity), 60000.0f + this.extraDamage * 30);
                            movingObject.entityHit.playSound("thetitans:titanpunch", 10.0f, 1.0f);
                        }
                        else {
                            movingObject.entityHit.attackEntityFrom(DamageSourceExtra.causeHomingSkullDamageVSEnderDragon(this.shootingEntity), 6000.0f + this.extraDamage);
                        }
                    }
                    else if (movingObject.entityHit instanceof EntityLivingBase && ((EntityLivingBase)movingObject.entityHit).getCreatureAttribute() == EnumCreatureAttribute.UNDEAD) {
                        if (movingObject.entityHit.height >= 6.0f || ((EntityLivingBase)movingObject.entityHit).getTotalArmorValue() > 24) {
                            movingObject.entityHit.attackEntityFrom(DamageSourceExtra.radiation, 60000.0f + this.extraDamage * 30);
                            movingObject.entityHit.playSound("thetitans:titanpunch", 10.0f, 1.0f);
                        }
                        else {
                            movingObject.entityHit.attackEntityFrom(DamageSourceExtra.radiation, 6000.0f + this.extraDamage);
                        }
                    }
                    else if (movingObject.entityHit.height >= 6.0f) {
                        movingObject.entityHit.attackEntityFrom(DamageSourceExtra.causeHomingSkullDamage(this.shootingEntity), 60000.0f + this.extraDamage * 30);
                        movingObject.entityHit.playSound("thetitans:titanpunch", 10.0f, 1.0f);
                    }
                    else {
                        movingObject.entityHit.attackEntityFrom(DamageSourceExtra.causeHomingSkullDamage(this.shootingEntity), 6000.0f + this.extraDamage);
                    }
                }
                else {
                    movingObject.entityHit.attackEntityFrom(DamageSource.magic, 6000.0f);
                }
                if (movingObject.entityHit instanceof EntityLivingBase) {
                    byte b0 = 20;
                    if (this.worldObj.difficultySetting == EnumDifficulty.NORMAL) {
                        b0 = 40;
                    }
                    else if (this.worldObj.difficultySetting == EnumDifficulty.HARD) {
                        b0 = 80;
                    }
                    ((EntityLivingBase) movingObject.entityHit).addPotionEffect(new PotionEffect(Potion.wither.id, 20 * b0, 1));
                }
            }
            this.setDead();
        }
    }
    
    public boolean canBeCollidedWith() {
        return false;
    }
    
    public void onUpdate() {
        ++this.lifetime;
        if (this.assginedEntity != null && this.assginedEntity.isEntityAlive()) {
            final double d0 = this.assginedEntity.posX - this.posX;
            final double d2 = this.assginedEntity.posY + ((this.assginedEntity instanceof EntityTitan) ? (this.assginedEntity.height * 0.5) : this.assginedEntity.getEyeHeight()) - this.posY;
            final double d3 = this.assginedEntity.posZ - this.posZ;
            final float f2 = MathHelper.sqrt_double(d0 * d0 + d2 * d2 + d3 * d3);
            this.motionX = d0 / f2 * (this.getMotionFactor() * 0.75f) * (this.getMotionFactor() * 0.75f) + this.motionX * 0.75;
            this.motionY = d2 / f2 * (this.getMotionFactor() * 0.75f) * (this.getMotionFactor() * 0.75f) + this.motionY * 0.75;
            this.motionZ = d3 / f2 * (this.getMotionFactor() * 0.75f) * (this.getMotionFactor() * 0.75f) + this.motionZ * 0.75;
            if (this.getDistanceSq(this.assginedEntity.posX, this.assginedEntity.posY + ((this.assginedEntity instanceof EntityTitan) ? (this.assginedEntity.height * 0.5) : this.assginedEntity.getEyeHeight()), this.assginedEntity.posZ) < 9.0) {
                this.onImpact(new MovingObjectPosition(this.assginedEntity));
                this.worldObj.newExplosion(this, this.posX, this.posY, this.posZ, 2.0f + this.explosivePower, false, false);
                final List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(6.0, 6.0, 6.0));
                if (list != null && !list.isEmpty()) {
                    for (Object o : list) {
                        final Entity entity = (Entity) o;
                        this.onImpact(new MovingObjectPosition(entity));
                    }
                }
                this.setDead();
            }
        }
        if (this.lifetime >= 200) {
            this.worldObj.newExplosion(this, this.posX, this.posY, this.posZ, 2.0f + this.explosivePower, false, this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing"));
            this.setDead();
        }
        super.onUpdate();
        this.motionX += this.accelerationX;
        this.motionY += this.accelerationY;
        this.motionZ += this.accelerationZ;
        this.motionX *= this.getMotionFactor();
        this.motionY *= this.getMotionFactor();
        this.motionZ *= this.getMotionFactor();
        this.worldObj.spawnParticle("smoke", this.posX, this.posY + 0.5, this.posZ, 0.0, 0.0, 0.0);
        this.setPosition(this.posX, this.posY, this.posZ);
    }
}
