// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.og;

import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.item.Item;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import net.minecraft.world.World;

public class EntityOgPigZombieTitan extends EntityOgZombieTitan
{
    public EntityOgPigZombieTitan(final World p_i1745_1_) {
        super(p_i1745_1_);
        this.setCurrentItemOrArmor(0, new ItemStack(Items.golden_sword));
    }
    
    @Override
    protected void applyEntityAttributes() {
        super.applyEntityAttributes();
        this.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(48.0);
        this.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(1.0);
        this.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(0.2);
        this.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(130.0);
        this.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(7000.0);
    }
    
    @Override
    public void onLivingUpdate() {
        super.onLivingUpdate();
        this.setVillager(false);
        if (this.ticksExisted % 20 == 0) {
            this.heal(50.0f);
        }
        if (this.rand.nextInt(40) == 0 && !this.worldObj.isRemote) {
            final double d1 = this.posX + (this.rand.nextDouble() * 2.0 - 1.0) * 30.0;
            final double d2 = this.posZ + (this.rand.nextDouble() * 2.0 - 1.0) * 30.0;
            final double d3 = this.worldObj.getTopSolidOrLiquidBlock((int)d1, (int)d2) - 1.5;
            final EntityPigZombie summon = new EntityPigZombie(this.worldObj);
            summon.copyLocationAndAnglesFrom(this);
            summon.setPosition(d1, d3, d2);
            this.worldObj.spawnEntityInWorld(summon);
            summon.playSound("thetitans:titansummonminion", 2.0f, 1.0f);
            summon.addVelocity(0.0, 0.9, 0.0);
            summon.onSpawnWithEgg(null);
        }
    }
    
    @Override
    protected String getLivingSound() {
        return "thetitans:titanPigZombieLiving";
    }
    
    @Override
    protected String getHurtSound() {
        return "thetitans:titanPigZombieGrunt";
    }
    
    @Override
    protected String getDeathSound() {
        return "thetitans:titanPigZombieDeath";
    }
    
    @Override
    protected Item getDropItem() {
        return Items.rotten_flesh;
    }
    
    @Override
    protected void dropFewItems(final boolean p_70628_1_, final int p_70628_2_) {
        final Item item = this.getDropItem();
        this.dropItem(item, 16);
        if (item != null) {
            for (int j = this.rand.nextInt(63), k = 0; k < j; ++k) {
                this.dropItem(item, 1 + p_70628_2_);
            }
            for (int j = this.rand.nextInt(63), k = 0; k < j; ++k) {
                this.dropItem(Items.gold_nugget, 1 + p_70628_2_);
            }
        }
        for (int j = 2 + this.rand.nextInt(8 + p_70628_2_), k = 0; k < j; ++k) {
            this.dropItem(Items.emerald, 1);
        }
        for (int j = 4 + this.rand.nextInt(16 + p_70628_2_), l = 0; l < j; ++l) {
            this.dropItem(Items.diamond, 1);
        }
        for (int j = 1 + this.rand.nextInt(6 + p_70628_2_), l = 0; l < j; ++l) {
            this.dropItem(TitanItems.ruby, 1);
        }
        for (int j = 2 + this.rand.nextInt(8 + p_70628_2_), l = 0; l < j; ++l) {
            this.dropItem(TitanItems.onyx, 1);
        }
    }
    
    @Override
    protected void dropRareDrop(final int p_70600_1_) {
        this.dropItem(Items.gold_ingot, 64);
    }
}
