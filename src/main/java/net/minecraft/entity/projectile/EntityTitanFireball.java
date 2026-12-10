// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.projectile;

import net.minecraft.entity.deity.EntityDeity;
import net.minecraft.entity.titan.EntityGargoyleTitan;
import net.minecraft.entity.titan.EntitySnowGolemTitan;
import net.minecraft.entity.titan.EntityIronGolemTitan;
import net.minecraft.entity.titan.EntityEnderColossus;
import net.minecraft.entity.titan.EntityPigZombieTitan;
import net.minecraft.entity.titan.EntityBlazeTitan;
import net.minecraft.entity.titan.EntityCreeperTitan;
import net.minecraft.entity.titan.EntityGhastTitan;
import net.minecraft.nbt.NBTTagCompound;
import java.util.List;
import net.minecraft.init.Blocks;
import net.minecraft.block.material.Material;
import net.minecraft.util.MathHelper;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.titan.EntityTitanPart;
import net.minecraft.entity.orespawnaddon.EntityBurningMobzilla;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.orespawnaddon.EntityOverlordScorpion;
import net.minecraft.entity.titan.EntityTitan;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.Entity;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;

public class EntityTitanFireball extends EntityFireball
{
    public float explosionRadius;
    public float impactDamage;
    public boolean canCauseFires;
    
    public EntityTitanFireball(final World worldIn) {
        super(worldIn);
    }
    
    public EntityTitanFireball(final World worldIn, final EntityLivingBase p_i1771_2_, final double p_i1771_3_, final double p_i1771_5_, final double p_i1771_7_) {
        super(worldIn, p_i1771_2_, p_i1771_3_, p_i1771_5_, p_i1771_7_);
    }
    
    public EntityTitanFireball(final World worldIn, final double p_i1772_2_, final double p_i1772_4_, final double p_i1772_6_, final double p_i1772_8_, final double p_i1772_10_, final double p_i1772_12_) {
        super(worldIn, p_i1772_2_, p_i1772_4_, p_i1772_6_, p_i1772_8_, p_i1772_10_, p_i1772_12_);
    }
    
    public EntityTitanFireball(final World worldIn, final EntityLivingBase p_i1771_2_, final double p_i1771_3_, final double p_i1771_5_, final double p_i1771_7_, final int id) {
        this(worldIn, p_i1771_2_, p_i1771_3_, p_i1771_5_, p_i1771_7_);
        this.setFireballID(id);
    }
    
    public void onImpactPublic(final EntityLivingBase movingObject) {
        this.onImpact(new MovingObjectPosition(movingObject));
    }
    
    public void onImpactPublic(final Entity movingObject) {
        this.onImpact(new MovingObjectPosition(movingObject));
    }
    
    protected void onImpact(final MovingObjectPosition movingObject) {
        final float f = this.impactDamage;
        if (!this.worldObj.isRemote) {
            if (movingObject.entityHit != null && movingObject.entityHit instanceof EntityFireball) {
                return;
            }
            if (movingObject.entityHit != null) {
                if (this.shootingEntity != null && this.shootingEntity instanceof EntityLiving && ((EntityLiving)this.shootingEntity).canAttackClass(movingObject.entityHit.getClass())) {
                    if (this.shootingEntity instanceof EntityTitan) {
                        ((EntityTitan)this.shootingEntity).attackChoosenEntity(movingObject.entityHit, (float)((EntityTitan)this.shootingEntity).getAttackValue(this.impactDamage * 0.01f), 3);
                        ((EntityTitan)this.shootingEntity).destroyBlocksInAABB(this.boundingBox.expand(this.explosionRadius - this.width + 1.0, this.explosionRadius - this.width + 1.0, this.explosionRadius - this.width + 1.0));
                    }
                    else {
                        if (this.shootingEntity instanceof EntityOverlordScorpion && movingObject.entityHit.getClass() != EntityList.stringToClassMapping.get("Emperor Scorpion")) {
                            this.shootingEntity.attackEntityAsMob(movingObject.entityHit);
                        }
                        if (this.shootingEntity instanceof EntityBurningMobzilla && (movingObject.entityHit.getClass() != EntityList.stringToClassMapping.get("Mobzilla") || movingObject.entityHit.getClass() != EntityList.stringToClassMapping.get("MobzillaHead"))) {
                            this.shootingEntity.attackEntityAsMob(movingObject.entityHit);
                        }
                        if (movingObject.entityHit instanceof EntityTitanPart) {
                            movingObject.entityHit.attackEntityFrom(DamageSource.causeMobDamage(this.shootingEntity), f);
                        }
                    }
                    if (!(movingObject.entityHit instanceof EntityTitanPart) && !(movingObject.entityHit instanceof EntityTitan)) {
                        this.worldObj.newExplosion((this.shootingEntity != null) ? this.shootingEntity : this, this.posX, this.posY, this.posZ, this.explosionRadius, this.canCauseFires && this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing"), this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing"));
                    }
                    else {
                        this.playSound("random.explode", 4.0f, (1.0f + (this.worldObj.rand.nextFloat() - this.worldObj.rand.nextFloat()) * 0.2f) * 0.7f);
                    }
                    this.playSound("thetitans:funnyExplosion", this.explosionRadius, 1.0f);
                    this.setDead();
                }
            }
            else {
                if (this.shootingEntity != null && this.shootingEntity instanceof EntityTitan && this.getFireballID() != 6) {
                    ((EntityTitan)this.shootingEntity).destroyBlocksInAABB(this.boundingBox.expand(this.explosionRadius - this.width, this.explosionRadius - this.width, this.explosionRadius - this.width));
                }
                if (!this.worldObj.isRemote && this.getFireballID() == 6) {
                    for (int l = 0; l < 128; ++l) {
                        final int i = MathHelper.floor_double(this.posX + (this.rand.nextFloat() - 0.5) * this.width);
                        final int j = MathHelper.floor_double(this.posY);
                        final int k = MathHelper.floor_double(this.posZ + (this.rand.nextFloat() - 0.5) * this.width);
                        if (this.worldObj.getBlock(i, j, k).getMaterial() == Material.air && Blocks.snow_layer.canPlaceBlockAt(this.worldObj, i, j, k)) {
                            this.worldObj.setBlock(i, j, k, Blocks.snow_layer);
                        }
                    }
                }
                this.worldObj.newExplosion((this.shootingEntity != null) ? this.shootingEntity : this, this.posX, this.posY, this.posZ, this.explosionRadius, this.canCauseFires && this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing"), this.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing"));
                this.playSound("thetitans:funnyExplosion", this.explosionRadius, 1.0f);
                this.setDead();
            }
            final List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(this.explosionRadius, this.explosionRadius, this.explosionRadius));
            if (this.shootingEntity instanceof EntityTitan && list != null && !list.isEmpty()) {
                for (Object o : list) {
                    final Entity entity = (Entity) o;
                    if (entity.isEntityAlive() && !(entity instanceof EntityTitanFireball)) {
                        ((EntityTitan) this.shootingEntity).attackChoosenEntity(entity, f, 3);
                    }
                }
            }
        }
    }
    
    public boolean canBeCollidedWith() {
        return false;
    }
    
    public boolean attackEntityFrom(final DamageSource source, final float amount) {
        return false;
    }
    
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(21, 0);
    }
    
    public int getFireballID() {
        return this.dataWatcher.getWatchableObjectInt(21);
    }
    
    public void setFireballID(final int p_82215_1_) {
        this.dataWatcher.updateObject(21, p_82215_1_);
    }
    
    public void writeEntityToNBT(final NBTTagCompound p_70014_1_) {
        super.writeEntityToNBT(p_70014_1_);
        p_70014_1_.setInteger("FireballID", this.getFireballID());
    }
    
    public void readEntityFromNBT(final NBTTagCompound p_70037_1_) {
        super.readEntityFromNBT(p_70037_1_);
        if (p_70037_1_.hasKey("FireballID", 99)) {
            this.setFireballID(p_70037_1_.getInteger("FireballID"));
        }
    }
    
    public boolean isBurning() {
        return this.canCauseFires;
    }
    
    public void setFire(final int p_70015_1_) {
        if (this.canCauseFires) {
            super.setFire(p_70015_1_);
        }
    }
    
    public void onUpdate() {
        if (this.shootingEntity != null) {
            if (this.shootingEntity instanceof EntityGhastTitan) {
                this.setFireballID(0);
            }
            else if (this.shootingEntity instanceof EntityCreeperTitan) {
                this.setFireballID(1);
            }
            else if (this.shootingEntity instanceof EntityBlazeTitan) {
                this.setFireballID(2);
            }
            else if (this.shootingEntity instanceof EntityPigZombieTitan) {
                this.setFireballID(3);
            }
            else if (this.shootingEntity instanceof EntityEnderColossus) {
                this.setFireballID(4);
            }
            else if (this.shootingEntity instanceof EntityIronGolemTitan) {
                this.setFireballID(5);
            }
            else if (this.shootingEntity instanceof EntitySnowGolemTitan) {
                this.setFireballID(6);
            }
            else if (this.shootingEntity instanceof EntityGargoyleTitan) {
                this.setFireballID(7);
            }
            else {
                this.setFireballID(8);
            }
            final List<?> list = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(this.explosionRadius, this.explosionRadius, this.explosionRadius));
            if (list != null && !list.isEmpty()) {
                for (Object o : list) {
                    final Entity entity = (Entity) o;
                    if (entity.isEntityAlive() && entity instanceof EntityLivingBase && entity.getClass() != this.shootingEntity.getClass() && !(entity instanceof EntityDeity)) {
                        this.onImpact(new MovingObjectPosition(entity));
                    }
                }
            }
            if (this.ticksExisted >= 100 || this.getDistanceToEntity(this.shootingEntity) >= 200.0) {
                this.setDead();
            }
        }
        else if (!this.worldObj.isRemote) {
            this.setDead();
        }
        switch (this.getFireballID()) {
            case 0: {
                this.setSize(8.0f, 8.0f);
                this.impactDamage = 18.0f;
                this.canCauseFires = true;
                this.explosionRadius = 6.0f;
                break;
            }
            case 1: {
                this.setSize(8.0f, 8.0f);
                this.impactDamage = 2.0f;
                this.canCauseFires = false;
                this.explosionRadius = 4.0f;
                break;
            }
            case 2: {
                this.setSize(4.0f, 4.0f);
                this.impactDamage = 4.0f;
                this.canCauseFires = true;
                this.explosionRadius = 3.0f;
                break;
            }
            case 3: {
                this.setSize(3.0f, 3.0f);
                this.impactDamage = 3.0f;
                this.canCauseFires = true;
                this.explosionRadius = 3.0f;
                break;
            }
            case 4: {
                this.setSize(8.0f, 8.0f);
                this.impactDamage = 7.0f;
                this.canCauseFires = false;
                this.explosionRadius = 4.0f;
                break;
            }
            case 5: {
                this.setSize(8.0f, 8.0f);
                this.impactDamage = 18.0f;
                this.canCauseFires = false;
                this.explosionRadius = 4.0f;
                break;
            }
            case 6: {
                this.setSize(3.0f, 3.0f);
                this.impactDamage = 0.01f;
                this.canCauseFires = false;
                this.explosionRadius = 2.0f;
                break;
            }
            default: {
                this.setSize(3.0f, 3.0f);
                this.impactDamage = 1.0f;
                this.canCauseFires = true;
                this.explosionRadius = 2.0f;
                break;
            }
        }
        super.onUpdate();
    }
}
