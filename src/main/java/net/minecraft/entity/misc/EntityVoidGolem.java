// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.misc;

import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.titan.minion.IMinion;
import cpw.mods.fml.relauncher.ReflectionHelper;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.util.MathHelper;
import java.util.List;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.titan.EntityTitan;
import net.minecraft.util.DamageSource;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.titan.EntityIronGolemTitan;
import net.minecraft.world.World;
import net.minecraft.entity.monster.EntityIronGolem;

public class EntityVoidGolem extends EntityIronGolem
{
    public EntityVoidGolem(final World p_i1694_1_) {
        super(p_i1694_1_);
        EntityIronGolemTitan.addTitanTargetingTaskToEntity(this);
        this.isImmuneToFire = true;
    }
    
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(8.0E8);
        this.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(1.0);
        this.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(48.0);
    }
    
    public int getTotalArmorValue() {
        return 24;
    }
    
    public boolean isPotionApplicable(final PotionEffect effect) {
        return effect.getPotionID() == Potion.regeneration.id;
    }
    
    public boolean attackEntityFrom(final DamageSource p_70097_1_, float p_70097_2_) {
        if (p_70097_1_.isExplosion() || p_70097_1_.isMagicDamage() || p_70097_1_ == DamageSource.wither) {
            return false;
        }
        if (p_70097_1_.getEntity() != null) {
            if (p_70097_1_.getEntity() instanceof EntityTitan) {
                p_70097_2_ *= 1.0E-7f;
            }
            if (p_70097_1_.getSourceOfDamage() != null && p_70097_1_.getSourceOfDamage() instanceof EntityLivingBase) {
                p_70097_1_.getEntity().attackEntityFrom(DamageSource.outOfWorld, 4.0f);
            }
        }
        if (p_70097_2_ <= 100.0f) {
            p_70097_2_ -= 100.0f;
        }
        return p_70097_2_ > 0.0f && super.attackEntityFrom(p_70097_1_, p_70097_2_);
    }
    
    protected int decreaseAirSupply(final int p_70682_1_) {
        return p_70682_1_;
    }
    
    protected void collideWithEntity(final Entity p_82167_1_) {
        if (p_82167_1_ instanceof IMob) {
            this.setAttackTarget((EntityLivingBase)p_82167_1_);
            if (this.rand.nextInt(2) == 0) {
                final List<Entity> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(3.0, 3.0, 3.0));
                if (list != null && !list.isEmpty()) {
                    for (final Entity entity : list) {
                        if (entity instanceof IMob) {
                            this.attackEntityAsMob(entity);
                        }
                    }
                }
            }
        }
        p_82167_1_.attackEntityFrom(DamageSource.outOfWorld, 4.0f);
        super.collideWithEntity(p_82167_1_);
    }
    
    public void onLivingUpdate() {
        super.onLivingUpdate();
        this.clearActivePotions();
        if (this.getAttackTarget() != null && this.getAttackTarget().onGround) {
            this.getNavigator().tryMoveToEntityLiving(this.getAttackTarget(), 1.0);
        }
        this.heal(2.0f);
        if (this.ticksExisted % 10 == 0) {
            this.playSound("thetitans:harcadiumHum", 0.9f, 0.9f);
        }
        if (this.posY <= 0.0) {
            this.setPosition(this.posX, 0.0, this.posZ);
            this.onGround = true;
            this.isAirBorne = false;
            this.fallDistance = 0.0f;
            if (this.motionY < 0.0) {
                this.motionY = 0.0;
            }
        }
        if (this.motionY > 1.0) {
            this.motionY = 1.0;
        }
        if (this.motionX > 1.0) {
            this.motionX = 1.0;
        }
        if (this.motionZ > 1.0) {
            this.motionZ = 1.0;
        }
        if (this.motionX < -1.0) {
            this.motionX = -1.0;
        }
        if (this.motionZ < -1.0) {
            this.motionZ = -1.0;
        }
        if (this.motionX * this.motionX + this.motionZ * this.motionZ > 2.500000277905201E-7 && this.rand.nextInt(5) == 0) {
            final int i = MathHelper.floor_double(this.posX);
            final int j = MathHelper.floor_double(this.posY - 0.20000000298023224 - this.yOffset);
            final int k = MathHelper.floor_double(this.posZ);
            final Block block = this.worldObj.getBlock(i, j, k);
            if (block.getMaterial() != Material.air) {
                this.worldObj.spawnParticle("blockcrack_" + Block.getIdFromBlock(block) + "_" + this.worldObj.getBlockMetadata(i, j, k), this.posX + (this.rand.nextFloat() - 0.5) * this.width, this.boundingBox.minY + 0.1, this.posZ + (this.rand.nextFloat() - 0.5) * this.width, 4.0 * (this.rand.nextFloat() - 0.5), 0.5, (this.rand.nextFloat() - 0.5) * 4.0);
            }
        }
        if (this.getAttackTarget() != null) {
            final double d0 = this.getDistanceToEntity(this.getAttackTarget());
            final double d2 = this.width + this.getAttackTarget().width + 3.0;
            if (d0 <= d2) {
                this.attackEntityAsMob(this.getAttackTarget());
            }
        }
    }
    
    public boolean attackEntityAsMob(final Entity p_70652_1_) {
        this.worldObj.setEntityState(this, (byte)4);
        float damage = (float)(100000 + this.rand.nextInt(9900000));
        if (p_70652_1_ instanceof EntityLivingBase) {
            ((EntityLivingBase)p_70652_1_).setHealth(((EntityLivingBase)p_70652_1_).getHealth() - 4.0f);
        }
        if (p_70652_1_ instanceof EntityTitan) {
            damage *= 500.0f;
        }
        final boolean flag = p_70652_1_.attackEntityFrom(DamageSource.causeMobDamage(this), damage);
        if (flag) {
            if (this.isPlayerCreated()) {
                try {
                    ReflectionHelper.findField(EntityLivingBase.class, new String[] { "recentlyHit", "field_70718_bc" }).setInt(p_70652_1_, 100);
                }
                catch (final Exception e) {
                    p_70652_1_.hurtResistantTime = 0;
                }
            }
            if (p_70652_1_ instanceof IMinion && TheTitans.isHeraldLevel(((IMinion)p_70652_1_).getMinionType())) {
                p_70652_1_.motionY -= 0.8;
            }
            else {
                p_70652_1_.motionY += 0.8;
            }
        }
        this.playSound("mob.irongolem.throw", 1.0f, 1.0f);
        return flag;
    }
    
    protected float applyArmorCalculations(final DamageSource p_70655_1_, float p_70655_2_) {
        final int i = 25 - this.getTotalArmorValue();
        final float f1 = p_70655_2_ * i;
        this.damageArmor(p_70655_2_);
        p_70655_2_ = f1 / 25.0f;
        return p_70655_2_;
    }
    
    protected void func_145780_a(final int p_145780_1_, final int p_145780_2_, final int p_145780_3_, final Block p_145780_4_) {
        this.playSound("mob.irongolem.walk", 1.0f, 0.9f);
    }
    
    protected void dropFewItems(final boolean p_70628_1_, final int p_70628_2_) {
        for (int j = this.rand.nextInt(3), k = 0; k < j; ++k) {
            this.dropItem(TitanItems.malgrum, 1);
        }
        for (int k = 6 + this.rand.nextInt(6), l = 0; l < k; ++l) {
            this.dropItem(TitanItems.voidItem, 1);
        }
    }
}
