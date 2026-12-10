// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.misc;

import net.minecraft.item.Item;
import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.init.Items;
import net.minecraft.block.Block;
import net.minecraft.theTitans.init.TitansAchievments;
import net.minecraft.util.DamageSource;
import net.minecraft.util.StatCollector;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.Potion;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.theTitans.world.WorldProviderNowhere;
import net.minecraft.theTitans.common.events.EventData;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.world.WorldProviderHell;
import net.minecraft.world.WorldProviderEnd;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.monster.EntityGolem;
import net.minecraft.entity.ai.EntityAIAttackOnCollide;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.world.World;
import net.minecraft.entity.monster.EntityZombie;

public class EntityUndeadOther extends EntityZombie implements IVariedMob
{
    public EntityUndeadOther(final World p_i1745_1_) {
        super(p_i1745_1_);
        this.targetTasks.addTask(0, new EntityAIHurtByTarget(this, true));
        this.tasks.addTask(2, new EntityAIAttackOnCollide(this, 1.0, false));
        this.targetTasks.addTask(2, new EntityAINearestAttackableTarget(this, EntityGolem.class, 0, false));
    }
    
    protected void entityInit() {
        super.entityInit();
        this.dataWatcher.addObject(31, 0);
    }
    
    public int getMobType() {
        return this.dataWatcher.getWatchableObjectInt(31);
    }
    
    public void setMobType(final int miniontype) {
        this.dataWatcher.updateObject(31, miniontype);
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(this.getMobHealth());
        this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(this.getMobAttack());
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(this.getMobSpeed());
        this.setHealth(this.getMaxHealth());
    }
    
    public String getVarientNames() {
        switch (this.getMobType()) {
            case 1: {
                return "GoldenGuard";
            }
            case 2: {
                return "ZombieGray";
            }
            case 3: {
                return "ZombieGrunt";
            }
            case 4: {
                return "ZombieStar";
            }
            case 5: {
                return "ZombieScoffer";
            }
            case 6: {
                return "ZombieMorge";
            }
            case 7: {
                return "ZombieFresh";
            }
            case 8: {
                return "ZombieRotting";
            }
            case 9: {
                return "ZombieBrat";
            }
            case 10: {
                return "ZombieMutilated";
            }
            case 11: {
                return "ZombieHeadless";
            }
            case 12: {
                return "ZombieGhoul";
            }
            case 13: {
                return "ZombieWight";
            }
            case 14: {
                return "ZombieEnd";
            }
            default: {
                return "Zombie";
            }
        }
    }
    
    public double getMobHealth() {
        switch (this.getMobType()) {
            case 1: {
                return 80.0;
            }
            case 2: {
                return 25.0;
            }
            case 3: {
                return 35.0;
            }
            case 4: {
                return 14.0;
            }
            case 5: {
                return 22.0;
            }
            case 6: {
                return 25.0;
            }
            case 7: {
                return 30.0;
            }
            case 8: {
                return 10.0;
            }
            case 9: {
                return 16.0;
            }
            case 10: {
                return 16.0;
            }
            case 11: {
                return 60.0;
            }
            case 12: {
                return 400.0;
            }
            case 13: {
                return 3000.0;
            }
            case 14: {
                return 40.0;
            }
            default: {
                return 20.0;
            }
        }
    }
    
    public double getMobAttack() {
        switch (this.getMobType()) {
            case 1: {
                return 6.0;
            }
            case 2: {
                return 4.0;
            }
            case 3: {
                return 5.0;
            }
            case 4: {
                return 2.0;
            }
            case 5: {
                return 3.0;
            }
            case 6: {
                return 3.0;
            }
            case 7: {
                return 4.0;
            }
            case 8: {
                return 1.0;
            }
            case 9: {
                return 2.0;
            }
            case 10: {
                return 2.0;
            }
            case 11: {
                return 8.0;
            }
            case 12: {
                return 30.0;
            }
            case 13: {
                return 200.0;
            }
            case 14: {
                return 6.0;
            }
            default: {
                return 3.0;
            }
        }
    }
    
    public double getMobSpeed() {
        switch (this.getMobType()) {
            case 1: {
                return 0.25;
            }
            case 4: {
                return 0.3;
            }
            case 11: {
                return 0.235;
            }
            case 12: {
                return 0.3;
            }
            case 13: {
                return 0.25;
            }
            default: {
                return 0.23;
            }
        }
    }
    
    public void writeEntityToNBT(final NBTTagCompound tagCompound) {
        super.writeEntityToNBT(tagCompound);
        tagCompound.setInteger("Type", this.getMobType());
    }
    
    public void readEntityFromNBT(final NBTTagCompound tagCompund) {
        super.readEntityFromNBT(tagCompund);
        this.setMobType(tagCompund.getInteger("Type"));
    }
    
    public boolean getCanSpawnHere() {
        if (this.worldObj.provider instanceof WorldProviderEnd) {
            return this.rand.nextInt(10) == 0 && super.getCanSpawnHere();
        }
        if (this.worldObj.provider instanceof WorldProviderHell) {
            return this.rand.nextInt(2) == 0 && super.getCanSpawnHere();
        }
        return super.getCanSpawnHere();
    }
    
    public IEntityLivingData onSpawnWithEgg(final IEntityLivingData p_110161_1_) {
        final IEntityLivingData old = super.onSpawnWithEgg(p_110161_1_);
        this.setMobType(2 + this.rand.nextInt(10));
        if (this.rand.nextInt(10) == 0 && EventData.getBool(this.worldObj, "PostWither")) {
            this.setMobType(1);
        }
        if (this.getMobType() != 1 && this.rand.nextInt(10) == 0 && EventData.getBool(this.worldObj, "PostWither")) {
            this.setMobType(12);
        }
        if (this.getMobType() != 1 && this.getMobType() != 12 && this.rand.nextInt(5) == 0 && EventData.getBool(this.worldObj, "PostDragon")) {
            this.setMobType(14);
        }
        if (this.getMobType() != 1 && this.getMobType() != 12 && this.getMobType() != 14 && this.rand.nextInt(20) == 0 && EventData.getBool(this.worldObj, "PostDragon")) {
            this.setMobType(13);
        }
        this.getEntityAttribute(EntityUndeadOther.field_110186_bp).setBaseValue(this.rand.nextDouble());
        if (this.getMobType() >= 12 || this.getMobType() == 1) {
            this.func_146070_a(true);
        }
        if (this.worldObj.provider instanceof WorldProviderHell) {
            this.setMobType(1);
        }
        if (this.worldObj.provider instanceof WorldProviderEnd || this.worldObj.provider instanceof WorldProviderNowhere) {
            this.setMobType(14);
        }
        return old;
    }
    
    public boolean attackEntityAsMob(final Entity p_70652_1_) {
        final boolean flag = super.attackEntityAsMob(p_70652_1_);
        if (flag) {
            this.worldObj.difficultySetting.getDifficultyId();
            if (this.getMobType() == 12 && p_70652_1_ instanceof EntityLivingBase) {
                byte b0 = 0;
                if (this.worldObj.difficultySetting == EnumDifficulty.EASY) {
                    b0 = 5;
                }
                else if (this.worldObj.difficultySetting == EnumDifficulty.NORMAL) {
                    b0 = 15;
                }
                else if (this.worldObj.difficultySetting == EnumDifficulty.HARD) {
                    b0 = 40;
                }
                if (b0 > 0) {
                    ((EntityLivingBase)p_70652_1_).addPotionEffect(new PotionEffect(Potion.moveSlowdown.id, b0 * 20, 3));
                    ((EntityLivingBase)p_70652_1_).addPotionEffect(new PotionEffect(Potion.blindness.id, b0 * 20, 0));
                }
            }
            if (this.getMobType() == 13 && p_70652_1_ instanceof EntityLivingBase) {
                byte b0 = 0;
                if (this.worldObj.difficultySetting == EnumDifficulty.EASY) {
                    b0 = 5;
                }
                else if (this.worldObj.difficultySetting == EnumDifficulty.NORMAL) {
                    b0 = 15;
                }
                else if (this.worldObj.difficultySetting == EnumDifficulty.HARD) {
                    b0 = 40;
                }
                if (b0 > 0) {
                    ((EntityLivingBase)p_70652_1_).addPotionEffect(new PotionEffect(Potion.moveSlowdown.id, b0 * 20, 11));
                    ((EntityLivingBase)p_70652_1_).addPotionEffect(new PotionEffect(Potion.digSlowdown.id, b0 * 20, 11));
                    ((EntityLivingBase)p_70652_1_).addPotionEffect(new PotionEffect(Potion.blindness.id, b0 * 20, 0));
                    ((EntityLivingBase)p_70652_1_).addPotionEffect(new PotionEffect(Potion.confusion.id, b0 * 20, 0));
                    ((EntityLivingBase)p_70652_1_).addPotionEffect(new PotionEffect(Potion.hunger.id, b0 * 20, 0));
                }
            }
            return true;
        }
        return false;
    }
    
    public void onLivingUpdate() {
        super.onLivingUpdate();
        if (this.getMobType() < 0) {
            this.setMobType(0);
        }
        this.isImmuneToFire = (this.getMobType() == 1);
        this.experienceValue = (int)(this.getMaxHealth() * 0.25);
    }
    
    public void onKillEntity(final EntityLivingBase p_70074_1_) {
        super.onKillEntity(p_70074_1_);
        if (this.worldObj.difficultySetting == EnumDifficulty.HARD && p_70074_1_.getClass() == EntityVillager.class) {
            final EntityUndeadOther entityzombie = new EntityUndeadOther(this.worldObj);
            entityzombie.copyLocationAndAnglesFrom(p_70074_1_);
            this.worldObj.removeEntity(p_70074_1_);
            entityzombie.onSpawnWithEgg(null);
            entityzombie.setMobType(this.getMobType());
            if (p_70074_1_.isChild()) {
                entityzombie.setChild(true);
            }
            this.worldObj.spawnEntityInWorld(entityzombie);
            this.worldObj.playAuxSFXAtEntity(null, 1016, (int)this.posX, (int)this.posY, (int)this.posZ, 0);
        }
    }
    
    public int getTotalArmorValue() {
        switch (this.getMobType()) {
            case 1: {
                return super.getTotalArmorValue() + 8;
            }
            case 3: {
                return super.getTotalArmorValue() + 6;
            }
            case 11: {
                return super.getTotalArmorValue() + 8;
            }
            case 12: {
                return super.getTotalArmorValue() + 10;
            }
            case 13: {
                return super.getTotalArmorValue() + 14;
            }
            default: {
                return super.getTotalArmorValue() + 2;
            }
        }
    }
    
    public String getCommandSenderName() {
        return StatCollector.translateToLocal("entity." + this.getVarientNames() + ".name");
    }
    
    public void onDeath(final DamageSource p_70645_1_) {
        super.onDeath(p_70645_1_);
        if (p_70645_1_.getEntity() instanceof EntityPlayer && this.getMobType() > 0) {
            final EntityPlayer entityplayer = (EntityPlayer)p_70645_1_.getEntity();
            switch (this.getMobType()) {
                case 1: {
                    entityplayer.triggerAchievement(TitansAchievments.slaygoldguard);
                    break;
                }
                case 12: {
                    entityplayer.triggerAchievement(TitansAchievments.slayghoul);
                    break;
                }
                case 13: {
                    entityplayer.triggerAchievement(TitansAchievments.slaywight);
                    break;
                }
            }
            entityplayer.triggerAchievement(TitansAchievments.slayotherzombie);
        }
    }
    
    protected String getLivingSound() {
        switch (this.getMobType()) {
            case 1: {
                return "mob.blaze.breathe";
            }
            case 12: {
                return "thetitans:ghoulLiving";
            }
            case 13: {
                return "thetitans:wightLiving";
            }
            default: {
                return "mob.zombie.say";
            }
        }
    }
    
    protected String getHurtSound() {
        switch (this.getMobType()) {
            case 1: {
                return "mob.irongolem.hit";
            }
            case 12: {
                return "thetitans:ghoulGrunt";
            }
            case 13: {
                return "thetitans:wightGrunt";
            }
            default: {
                return "mob.zombie.hurt";
            }
        }
    }
    
    protected String getDeathSound() {
        switch (this.getMobType()) {
            case 1: {
                return "mob.irongolem.death";
            }
            case 12: {
                return "thetitans:ghoulDeath";
            }
            case 13: {
                return "thetitans:wightDeath";
            }
            default: {
                return "mob.zombie.death";
            }
        }
    }
    
    protected void func_145780_a(final int p_145780_1_, final int p_145780_2_, final int p_145780_3_, final Block p_145780_4_) {
        if (this.getMobType() == 1) {
            this.playSound("step.stone", 0.5f, 1.5f);
        }
        if (this.getMobType() == 12) {
            this.playSound("step.gravel", 0.5f, 1.0f);
        }
        if (this.getMobType() == 13) {
            this.playSound("step.snow", 0.5f, 1.0f);
        }
        if (this.getMobType() != 1) {
            this.playSound("mob.zombie.step", 0.15f, 1.0f);
        }
    }
    
    protected void dropFewItems(final boolean p_70628_1_, final int p_70628_2_) {
        final Item item = this.getDropItem();
        if (item != null) {
            int j = this.rand.nextInt(3 + p_70628_2_);
            if (this.getMobType() == 12) {
                ++j;
            }
            if (this.getMobType() == 13) {
                ++j;
                ++j;
            }
            if (this.getMobType() == 1) {
                j = 0;
            }
            for (int k = 0; k < j; ++k) {
                this.dropItem(item, 1);
            }
        }
        if (this.getMobType() == 1) {
            for (int j = 1 + this.rand.nextInt(4 + p_70628_2_), k = 0; k < j; ++k) {
                this.dropItem((this.rand.nextFloat() <= 0.1f) ? Items.gold_ingot : Items.gold_nugget, 1);
            }
        }
        if (this.getMobType() == 2) {
            for (int j = this.rand.nextInt(3 + p_70628_2_), k = 0; k < j; ++k) {
                this.dropItem(Items.clay_ball, 1);
            }
        }
        if (this.getMobType() == 3) {
            for (int j = this.rand.nextInt(3 + p_70628_2_), k = 0; k < j; ++k) {
                this.dropItem(Items.leather, 1);
            }
        }
        if (this.getMobType() == 8) {
            for (int j = this.rand.nextInt(3 + p_70628_2_), k = 0; k < j; ++k) {
                this.dropItem(Items.rotten_flesh, 1);
            }
        }
        if (this.getMobType() == 10) {
            for (int j = 1 + this.rand.nextInt(3 + p_70628_2_), k = 0; k < j; ++k) {
                this.dropItem(Items.bone, 1);
            }
        }
        if (this.getMobType() == 11) {
            for (int j = this.rand.nextInt(3 + p_70628_2_), k = 0; k < j; ++k) {
                this.dropItem(Items.apple, 1);
            }
        }
        if (this.getMobType() == 12) {
            for (int j = 4 + this.rand.nextInt(6 + p_70628_2_), k = 0; k < j; ++k) {
                this.dropItem(TitanItems.bronzeIngot, 1);
            }
            for (int j = 1 + this.rand.nextInt(3 + p_70628_2_), k = 0; k < j; ++k) {
                this.dropItem(TitanItems.chromiumIngot, 1);
                this.dropItem(TitanItems.nickelIngot, 1);
            }
            if (p_70628_1_ && (this.rand.nextInt(5) == 0 || this.rand.nextInt(1 + p_70628_2_) > 0)) {
                this.dropItem(Items.gold_ingot, 1);
            }
        }
        if (this.getMobType() == 13) {
            for (int j = 4 + this.rand.nextInt(6 + p_70628_2_), k = 0; k < j; ++k) {
                this.dropItem(Items.iron_ingot, 1);
            }
            final int j = 1 + this.rand.nextInt(3 + p_70628_2_);
            for (int k = 0; k < j; ++k) {
                this.dropItem(TitanItems.steelIngot, 1);
            }
            for (int k = 0; k < j; ++k) {
                this.dropItem(TitanItems.diamondString, 1);
            }
            if (p_70628_1_ && (this.rand.nextInt(5) == 0 || this.rand.nextInt(1 + p_70628_2_) > 0)) {
                this.dropItem(TitanItems.sapphire, 1);
            }
        }
        if (this.getMobType() == 14) {
            for (int j = this.rand.nextInt(2 + p_70628_2_), k = 0; k < j; ++k) {
                this.dropItem(Items.ender_eye, 1);
            }
        }
    }
}
