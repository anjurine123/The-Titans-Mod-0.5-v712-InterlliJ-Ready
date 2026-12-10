// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.ai;

import net.minecraft.theTitans.common.events.EventData;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.titan.minion.EntityCreeperMinion;
import net.minecraft.entity.titan.EntityCreeperTitan;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.titan.EntityGargoyleTitan;
import net.minecraft.entity.titan.EntityIronGolemTitan;
import net.minecraft.entity.titan.EntitySnowGolemTitan;
import net.minecraft.entity.titan.EntityTitan;
import java.util.List;
import java.util.Comparator;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.command.IEntitySelector;
import net.minecraft.entity.ai.EntityAITarget;

public class EntityAINearestTargetTitan extends EntityAITarget
{
    protected final Class<?> targetClass;
    protected final Sorter theNearestAttackableTargetSorter;
    protected final IEntitySelector targetEntitySelector;
    protected EntityLivingBase targetEntity;
    
    public EntityAINearestTargetTitan(final EntityCreature p_i1663_1_, final Class<?> p_i1663_2_, final int p_i1663_3_, final boolean p_i1663_4_) {
        this(p_i1663_1_, p_i1663_2_, p_i1663_3_, p_i1663_4_, false);
    }
    
    public EntityAINearestTargetTitan(final EntityCreature p_i1664_1_, final Class<?> p_i1664_2_, final int p_i1664_3_, final boolean p_i1664_4_, final boolean p_i1664_5_) {
        this(p_i1664_1_, p_i1664_2_, p_i1664_3_, p_i1664_4_, p_i1664_5_, null);
    }
    
    public EntityAINearestTargetTitan(final EntityCreature p_i1665_1_, final Class<?> p_i1665_2_, final int p_i1665_3_, final boolean p_i1665_4_, final boolean p_i1665_5_, final IEntitySelector p_i1665_6_) {
        super(p_i1665_1_, p_i1665_4_, p_i1665_5_);
        this.targetClass = p_i1665_2_;
        this.theNearestAttackableTargetSorter = new Sorter(p_i1665_1_);
        this.setMutexBits(1);
        this.targetEntitySelector = p_82704_1_ -> p_82704_1_ instanceof EntityLivingBase && (p_i1665_6_ == null || p_i1665_6_.isEntityApplicable(p_82704_1_)) && EntityAINearestTargetTitan.this.isSuitableTarget((EntityLivingBase)p_82704_1_, false);
    }
    
    public boolean shouldExecute() {
        final double d0 = this.getTargetDistance();
        final List<?> list = this.taskOwner.worldObj.selectEntitiesWithinAABB(this.targetClass, this.taskOwner.boundingBox.expand(d0, d0, d0), this.targetEntitySelector);
        list.sort(this.theNearestAttackableTargetSorter);
        if (list.isEmpty()) {
            return false;
        }
        if (!this.isSuitableTarget((EntityLivingBase)list.get(0), false)) {
            return false;
        }
        this.targetEntity = (EntityLivingBase)list.get(0);
        return true;
    }
    
    public void startExecuting() {
        if (!this.taskOwner.worldObj.isRemote && this.isSuitableTarget(this.targetEntity, false)) {
            this.taskOwner.setAttackTarget(this.targetEntity);
        }
        super.startExecuting();
    }
    
    protected boolean isSuitableTarget(final EntityLivingBase p_75296_1_, final boolean p_75296_2_) {
        return (p_75296_1_ instanceof EntityTitan && (this.taskOwner instanceof EntitySnowGolemTitan || this.taskOwner instanceof EntityIronGolemTitan || this.taskOwner instanceof EntityGargoyleTitan)) || (p_75296_1_ != null && p_75296_1_ != this.taskOwner && p_75296_1_.isEntityAlive() && !TheTitans.isADudEntity(p_75296_1_) && !TheTitans.isSameFaction(this.taskOwner, p_75296_1_) && ((!(this.taskOwner instanceof EntityCreeperTitan) && !(this.taskOwner instanceof EntityCreeperMinion)) || !(p_75296_1_ instanceof EntityPlayer) || !((EntityPlayer) p_75296_1_).getCommandSenderName().equals("Boom337317")) && (!(p_75296_1_ instanceof EntityPlayer) || !((EntityPlayer) p_75296_1_).getCommandSenderName().equals("Umbrella_Ghast")) && (!(this.taskOwner instanceof EntityTitan) || EventData.isTitanMode(this.taskOwner.worldObj) || ((EntityTitan)this.taskOwner).getMood() > -5) && (!(this.taskOwner instanceof EntityTitan) || this.taskOwner.getAITarget() == null) && super.isSuitableTarget(p_75296_1_, p_75296_2_));
    }
    
    public static class Sorter implements Comparator<Object>
    {
        private final Entity theEntity;
        
        public Sorter(final Entity p_i1662_1_) {
            this.theEntity = p_i1662_1_;
        }
        
        public int compare(final Entity p_compare_1_, final Entity p_compare_2_) {
            final double d0 = this.theEntity.getDistanceSqToEntity(p_compare_1_);
            final double d2 = this.theEntity.getDistanceSqToEntity(p_compare_2_);
            return Double.compare(d0, d2);
        }
        
        @Override
        public int compare(final Object p_compare_1_, final Object p_compare_2_) {
            return this.compare((Entity)p_compare_1_, (Entity)p_compare_2_);
        }
    }
}
