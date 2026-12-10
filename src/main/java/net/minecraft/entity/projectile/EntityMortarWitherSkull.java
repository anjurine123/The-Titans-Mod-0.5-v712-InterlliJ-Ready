// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.projectile;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.Potion;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.theTitans.common.api.DamageSourceExtra;
import net.minecraft.entity.boss.EntityDragonPart;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.util.DamageSource;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.entity.misc.EntityWitherTurretMortar;
import net.minecraft.entity.misc.EntityWitherTurretGround;
import net.minecraft.entity.misc.EntityWitherTurret;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import net.minecraft.world.Explosion;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;

public class EntityMortarWitherSkull extends EntityWitherSkull
{
    public int lifetime;
    public int explosivePower;
    public int extraDamage;
    public float speedFactor;
    
    public boolean isInvulnerable() {
        return true;
    }
    
    public EntityMortarWitherSkull(final World worldIn) {
        super(worldIn);
        this.setSize(0.5f, 0.5f);
    }
    
    public EntityMortarWitherSkull(final World worldIn, final EntityLivingBase p_i1794_2_, final double p_i1794_3_, final double p_i1794_5_, final double p_i1794_7_) {
        super(worldIn, p_i1794_2_, p_i1794_3_, p_i1794_5_, p_i1794_7_);
        this.setSize(0.5f, 0.5f);
    }
    
    @SideOnly(Side.CLIENT)
    public EntityMortarWitherSkull(final World worldIn, final double p_i1795_2_, final double p_i1795_4_, final double p_i1795_6_, final double p_i1795_8_, final double p_i1795_10_, final double p_i1795_12_) {
        super(worldIn, p_i1795_2_, p_i1795_4_, p_i1795_6_, p_i1795_8_, p_i1795_10_, p_i1795_12_);
        this.setSize(0.5f, 0.5f);
    }
    
    public float func_145772_a(final Explosion p_145772_1_, final World p_145772_2_, final int p_145772_3_, final int p_145772_4_, final int p_145772_5_, final Block p_145772_6_) {
        float f = super.func_145772_a(p_145772_1_, p_145772_2_, p_145772_3_, p_145772_4_, p_145772_5_, p_145772_6_);
        if (this.isInvulnerable() && p_145772_6_ != Blocks.bedrock && p_145772_6_ != Blocks.end_portal && p_145772_6_ != Blocks.end_portal_frame && p_145772_6_ != Blocks.command_block) {
            f = Math.min(0.0f, f);
        }
        return f;
    }
    
    protected void onImpact(final MovingObjectPosition movingObject) {
        if (!this.worldObj.isRemote) {
            if (movingObject.entityHit != null) {
                if (!(movingObject.entityHit instanceof EntityWitherTurret) && !(movingObject.entityHit instanceof EntityWitherTurretGround) && !(movingObject.entityHit instanceof EntityWitherTurretMortar)) {
                    this.doDamage(movingObject.entityHit);
                    this.setDead();
                }
            }
            else {
                this.setDead();
            }
        }
    }
    
    public void setDead() {
        super.setDead();
        final List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(12.0, 12.0, 12.0));
        if (list != null && !list.isEmpty()) {
            for (Object o : list) {
                final Entity entity = (Entity) o;
                this.doDamage(entity);
            }
        }
        this.worldObj.newExplosion((this.shootingEntity != null) ? this.shootingEntity : this, this.posX, this.posY, this.posZ, 21.0f, false, this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing"));
        this.worldObj.playSoundEffect(this.posX, this.posY, this.posZ, "random.explode", 4.0f, (1.0f + (this.worldObj.rand.nextFloat() - this.worldObj.rand.nextFloat()) * 0.2f) * 0.6f);
        this.worldObj.playSoundEffect(this.posX, this.posY, this.posZ, "thetitans:mortarHit", 0.5f, 1.0f);
        this.worldObj.playSoundEffect(this.posX, this.posY, this.posZ, "thetitans:mortarHit", 2.0f, 1.0f);
    }
    
    public boolean canBeCollidedWith() {
        return false;
    }
    
    public void doDamage(final Entity hitEntity) {
        DamageSource source = DamageSource.magic;
        float damage = 5000.0f + 1000 * this.extraDamage;
        if (hitEntity.height >= 6.0f) {
            damage *= 30.0f;
        }
        damage /= ((this.getDistanceToEntity(hitEntity) <= 3.0f) ? 1.0f : (this.getDistanceToEntity(hitEntity) - 3.0f));
        if (this.shootingEntity != null) {
            if (hitEntity instanceof EntityLivingBase) {
                ((EntityLivingBase)hitEntity).setRevengeTarget(this.shootingEntity);
                hitEntity.hurtResistantTime = 0;
            }
            if (hitEntity instanceof EntityDragon || hitEntity instanceof EntityDragonPart) {
                if (hitEntity.height >= 6.0f) {
                    source = DamageSourceExtra.causeHomingSkullDamageVSEnderDragon(this.shootingEntity);
                    hitEntity.playSound("thetitans:titanpunch", 10.0f, 1.0f);
                }
                else {
                    source = DamageSourceExtra.causeHomingSkullDamageVSEnderDragon(this.shootingEntity);
                }
            }
            else if (hitEntity instanceof EntityLivingBase && ((EntityLivingBase)hitEntity).getCreatureAttribute() == EnumCreatureAttribute.UNDEAD) {
                if (hitEntity.height >= 6.0f || ((EntityLivingBase)hitEntity).getTotalArmorValue() > 24) {
                    source = DamageSource.generic;
                    hitEntity.playSound("thetitans:titanpunch", 10.0f, 0.9f);
                }
                else {
                    source = DamageSource.generic;
                }
            }
            else if (hitEntity.height >= 6.0f) {
                source = DamageSourceExtra.causeHomingSkullDamage(this.shootingEntity);
                hitEntity.playSound("thetitans:titanpunch", 10.0f, 0.9f);
            }
            else {
                source = DamageSourceExtra.causeHomingSkullDamage(this.shootingEntity);
            }
        }
        if (damage > 0.0f && hitEntity.attackEntityFrom(source, damage) && hitEntity instanceof EntityLivingBase) {
            byte b0 = 30;
            if (this.worldObj.difficultySetting == EnumDifficulty.NORMAL) {
                b0 = 60;
            }
            else if (this.worldObj.difficultySetting == EnumDifficulty.HARD) {
                b0 = 90;
            }
            ((EntityLivingBase) hitEntity).addPotionEffect(new PotionEffect(Potion.moveSlowdown.id, 120, 3));
            ((EntityLivingBase)hitEntity).addPotionEffect(new PotionEffect(Potion.wither.id, 40 * b0, 3));
            ((EntityLivingBase)hitEntity).addPotionEffect(new PotionEffect(Potion.blindness.id, 120, 0));
            ((EntityLivingBase)hitEntity).addPotionEffect(new PotionEffect(Potion.confusion.id, 120, 0));
        }
    }
    
    public void onUpdate() {
        super.onUpdate();
        final List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(3.0, 3.0, 3.0));
        if (list != null && !list.isEmpty()) {
            for (Object o : list) {
                final Entity entity = (Entity) o;
                if (entity.isEntityAlive() && entity instanceof EntityLivingBase && !(entity instanceof EntityPlayer) && !(entity instanceof EntityWitherTurret) && !(entity instanceof EntityWitherTurretGround) && !(entity instanceof EntityWitherTurretMortar)) {
                    this.copyLocationAndAnglesFrom(entity);
                    this.onImpact(new MovingObjectPosition(entity));
                }
            }
        }
        ++this.lifetime;
        if ((this.lifetime >= 400 && (this.rand.nextInt(100) == 0 || this.lifetime >= 1500)) || this.shootingEntity == null) {
            this.worldObj.newExplosion((this.shootingEntity != null) ? this.shootingEntity : this, this.posX, this.posY, this.posZ, 21.0f, false, this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing"));
            this.worldObj.playSoundEffect(this.posX, this.posY, this.posZ, "random.explode", 4.0f, (1.0f + (this.worldObj.rand.nextFloat() - this.worldObj.rand.nextFloat()) * 0.2f) * 0.6f);
            this.worldObj.playSoundEffect(this.posX, this.posY, this.posZ, "thetitans:mortarHit", 0.5f, 1.0f);
            this.worldObj.playSoundEffect(this.posX, this.posY, this.posZ, "thetitans:mortarHit", 2.0f, 1.0f);
            this.setDead();
            this.onImpact(new MovingObjectPosition(this));
        }
    }
}
