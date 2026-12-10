// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.misc;

import net.minecraft.util.StatCollector;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAIAttackOnCollide;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.world.World;
import net.minecraft.entity.monster.EntitySpider;

public class EntitySpiderOther extends EntitySpider
{
    public EntitySpiderOther(final World p_i1743_1_) {
        super(p_i1743_1_);
        this.tasks.addTask(0, new EntityAISwimming(this));
        this.tasks.addTask(2, new EntityAIAttackOnCollide(this, 1.0, false));
        this.tasks.addTask(7, new EntityAIWander(this, 1.0));
        this.tasks.addTask(8, new EntityAIWatchClosest(this, EntityPlayer.class, 8.0f));
        this.tasks.addTask(8, new EntityAILookIdle(this));
        this.targetTasks.addTask(1, new EntityAIHurtByTarget(this, true));
        this.targetTasks.addTask(2, new EntityAINearestAttackableTarget(this, EntityPlayer.class, 0, true));
    }
    
    public boolean isAIEnabled() {
        return true;
    }
    
    public void writeEntityToNBT(final NBTTagCompound tagCompound) {
        super.writeEntityToNBT(tagCompound);
        tagCompound.setInteger("Type", this.getMobType());
    }
    
    public void readEntityFromNBT(final NBTTagCompound tagCompund) {
        super.readEntityFromNBT(tagCompund);
        this.setMobType(tagCompund.getInteger("Type"));
    }
    
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(19, 0);
    }
    
    public int getMobType() {
        return this.dataWatcher.getWatchableObjectInt(19);
    }
    
    public void setMobType(final int miniontype) {
        this.dataWatcher.updateObject(19, miniontype);
        switch (this.getMobType()) {
            case 1: {
                this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(80.0);
                this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(7.0);
                this.heal(80.0f);
            }
            case 2: {
                this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(50.0);
                this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(4.0);
                this.heal(50.0f);
            }
            case 3: {
                this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(12.0);
                this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(2.0);
                this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.275);
                this.heal(12.0f);
            }
            case 4: {
                this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(24.0);
                this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(3.0);
                this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.225);
                this.heal(24.0f);
            }
            case 5: {
                this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(30.0);
                this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(5.0);
                this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.2375);
                this.heal(30.0f);
                break;
            }
        }
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(20.0);
        this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(3.0);
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.23000000417232513);
        this.heal(20.0f);
    }
    
    public int getTotalArmorValue() {
        int i = super.getTotalArmorValue() + ((this.getMobType() == 4) ? 10 : 0);
        if (i > 20) {
            i = 20;
        }
        return i;
    }
    
    public String getCommandSenderName() {
        switch (this.getMobType()) {
            case 1: {
                return StatCollector.translateToLocal("entity.SpiderGiant.name");
            }
            case 2: {
                return StatCollector.translateToLocal("entity.SpiderLarge.name");
            }
            case 3: {
                return StatCollector.translateToLocal("entity.SpiderSmall.name");
            }
            case 4: {
                return StatCollector.translateToLocal("entity.SpiderArmored.name");
            }
            case 5: {
                return StatCollector.translateToLocal("entity.SpiderOrb.name");
            }
            default: {
                return StatCollector.translateToLocal("entity.SpiderUndead.name");
            }
        }
    }
}
