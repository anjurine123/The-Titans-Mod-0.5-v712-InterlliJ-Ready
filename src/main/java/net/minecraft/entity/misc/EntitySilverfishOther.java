// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.misc;

import net.minecraft.util.Vec3;
import net.minecraft.entity.ai.RandomPositionGenerator;
import net.minecraft.util.StatCollector;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.Potion;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAIAttackOnCollide;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.world.World;
import net.minecraft.entity.monster.EntitySilverfish;

public class EntitySilverfishOther extends EntitySilverfish
{
    public EntitySilverfishOther(final World p_i1740_1_) {
        super(p_i1740_1_);
        this.setSize(0.3f, 0.3f);
        this.tasks.addTask(0, new EntityAISwimming(this));
        this.tasks.addTask(2, new EntityAIAttackOnCollide(this, 1.0, false));
        this.tasks.addTask(7, new EntityAIWander(this, 1.0));
        this.targetTasks.addTask(1, new EntityAIHurtByTarget(this, true));
        this.targetTasks.addTask(2, new EntityAINearestAttackableTarget(this, EntityPlayer.class, 0, true));
    }
    
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(12.0);
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.23000000417232513);
    }
    
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(19, 0);
    }
    
    public void writeEntityToNBT(final NBTTagCompound tagCompound) {
        super.writeEntityToNBT(tagCompound);
        tagCompound.setInteger("Type", this.getMobType());
    }
    
    public void readEntityFromNBT(final NBTTagCompound tagCompund) {
        super.readEntityFromNBT(tagCompund);
        this.setMobType(tagCompund.getInteger("Type"));
    }
    
    public int getMobType() {
        return this.dataWatcher.getWatchableObjectInt(19);
    }
    
    public void setMobType(final int miniontype) {
        this.dataWatcher.updateObject(19, miniontype);
    }
    
    public boolean attackEntityAsMob(final Entity p_70652_1_) {
        if (super.attackEntityAsMob(p_70652_1_)) {
            if (p_70652_1_ instanceof EntityLivingBase && this.getMobType() == 0) {
                byte b0 = 0;
                if (this.worldObj.difficultySetting == EnumDifficulty.NORMAL) {
                    b0 = 7;
                }
                else if (this.worldObj.difficultySetting == EnumDifficulty.HARD) {
                    b0 = 15;
                }
                if (b0 > 0) {
                    ((EntityLivingBase)p_70652_1_).addPotionEffect(new PotionEffect(Potion.poison.id, b0 * 20, 0));
                }
            }
            return true;
        }
        return false;
    }
    
    public boolean isAIEnabled() {
        return true;
    }
    
    public void onUpdate() {
        this.renderYawOffset = this.rotationYaw;
        super.onUpdate();
    }
    
    public boolean isPotionApplicable(final PotionEffect p_70687_1_) {
        return (p_70687_1_.getPotionID() != Potion.poison.id || this.getMobType() != 0) && super.isPotionApplicable(p_70687_1_);
    }
    
    public IEntityLivingData onSpawnWithEgg(final IEntityLivingData p_110161_1_) {
        final IEntityLivingData p_110161_1_2 = super.onSpawnWithEgg(p_110161_1_);
        if (this.worldObj.rand.nextInt(25) == 0) {
            final EntityZombie entityskeleton = new EntityZombie(this.worldObj);
            entityskeleton.setLocationAndAngles(this.posX, this.posY, this.posZ, this.rotationYaw, 0.0f);
            entityskeleton.onSpawnWithEgg(null);
            this.worldObj.spawnEntityInWorld(entityskeleton);
            entityskeleton.setChild(true);
            entityskeleton.mountEntity(this);
        }
        return p_110161_1_2;
    }
    
    public String getCommandSenderName() {
        switch (this.getMobType()) {
            case 1: {
                return StatCollector.translateToLocal("entity.Gigafish.name");
            }
            case 2: {
                return StatCollector.translateToLocal("entity.Ironfish.name");
            }
            case 3: {
                return StatCollector.translateToLocal("entity.Scalefish.name");
            }
            case 4: {
                return StatCollector.translateToLocal("entity.Motherfish.name");
            }
            case 5: {
                return StatCollector.translateToLocal("entity.Enderfish.name");
            }
            case 6: {
                return StatCollector.translateToLocal("entity.Endermite.name");
            }
            case 7: {
                return StatCollector.translateToLocal("entity.Dustworm.name");
            }
            default: {
                return StatCollector.translateToLocal("entity.Poisonfish.name");
            }
        }
    }
    
    public static class EntityAIWander extends EntityAIBase
    {
        private final EntityCreature entity;
        private double xPosition;
        private double yPosition;
        private double zPosition;
        private final double speed;
        
        public EntityAIWander(final EntityCreature p_i1648_1_, final double p_i1648_2_) {
            this.entity = p_i1648_1_;
            this.speed = p_i1648_2_;
            this.setMutexBits(1);
        }
        
        public boolean shouldExecute() {
            if (this.entity.getAge() >= 100) {
                return false;
            }
            if (this.entity.getRNG().nextInt(10) != 0) {
                return false;
            }
            final Vec3 vec3 = RandomPositionGenerator.findRandomTarget(this.entity, 10, 7);
            if (vec3 == null) {
                return false;
            }
            this.xPosition = vec3.xCoord;
            this.yPosition = vec3.yCoord;
            this.zPosition = vec3.zCoord;
            return true;
        }
        
        public boolean continueExecuting() {
            return !this.entity.getNavigator().noPath();
        }
        
        public void startExecuting() {
            this.entity.getNavigator().tryMoveToXYZ(this.xPosition, this.yPosition, this.zPosition, this.speed);
        }
    }
}
