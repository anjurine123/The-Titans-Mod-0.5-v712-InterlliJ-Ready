// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.Potion;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.EnumRarity;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemFood;

public class ItemFoodMalgrum extends ItemFood
{
    public ItemFoodMalgrum(final int p_i45341_1_, final float p_i45341_2_, final boolean p_i45341_3_) {
        super(p_i45341_1_, p_i45341_2_, p_i45341_3_);
    }
    
    @SideOnly(Side.CLIENT)
    public boolean hasEffect(final ItemStack p_77636_1_) {
        return true;
    }
    
    public EnumRarity getRarity(final ItemStack p_77613_1_) {
        return EnumRarity.epic;
    }
    
    protected void onFoodEaten(final ItemStack p_77849_1_, final World p_77849_2_, final EntityPlayer p_77849_3_) {
        if (!p_77849_2_.isRemote) {
            final EntityXPOrb orb = new EntityXPOrb(p_77849_2_, p_77849_3_.posX, p_77849_3_.posY + 0.5, p_77849_3_.posZ, 5 + p_77849_3_.getRNG().nextInt(10) + (int)p_77849_3_.getEntityAttribute(SharedMonsterAttributes.maxHealth).getBaseValue());
            p_77849_2_.spawnEntityInWorld(orb);
            p_77849_3_.addPotionEffect(new PotionEffect(Potion.field_76444_x.id, 6000, (p_77849_3_.isPotionActive(Potion.field_76444_x) && p_77849_3_.getActivePotionEffect(Potion.field_76444_x).getAmplifier() > 9) ? (p_77849_3_.getActivePotionEffect(Potion.field_76444_x).getAmplifier() + 9) : 9));
            p_77849_3_.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(p_77849_3_.getEntityAttribute(SharedMonsterAttributes.maxHealth).getBaseValue() + 40.0);
            p_77849_3_.addPotionEffect(new PotionEffect(Potion.regeneration.id, 2400, 9));
            p_77849_3_.addPotionEffect(new PotionEffect(Potion.fireResistance.id, 18000, 0));
            if (p_77849_3_.getEntityAttribute(SharedMonsterAttributes.maxHealth).getBaseValue() > 100.0) {
                p_77849_3_.addPotionEffect(new PotionEffect(Potion.resistance.id, 18000, 1));
            }
            if (p_77849_3_.getEntityAttribute(SharedMonsterAttributes.maxHealth).getBaseValue() > 200.0) {
                p_77849_3_.addPotionEffect(new PotionEffect(Potion.nightVision.id, 18000, 0));
            }
            if (p_77849_3_.getEntityAttribute(SharedMonsterAttributes.maxHealth).getBaseValue() > 300.0) {
                p_77849_3_.addPotionEffect(new PotionEffect(Potion.moveSpeed.id, 18000, 3));
            }
            if (p_77849_3_.getEntityAttribute(SharedMonsterAttributes.maxHealth).getBaseValue() > 400.0) {
                p_77849_3_.addPotionEffect(new PotionEffect(Potion.jump.id, 18000, 1));
            }
            if (p_77849_3_.getEntityAttribute(SharedMonsterAttributes.maxHealth).getBaseValue() > 600.0) {
                p_77849_3_.addPotionEffect(new PotionEffect(Potion.digSpeed.id, 18000, 1));
            }
            if (p_77849_3_.getEntityAttribute(SharedMonsterAttributes.maxHealth).getBaseValue() > 800.0) {
                p_77849_3_.addPotionEffect(new PotionEffect(Potion.waterBreathing.id, 18000, 1));
            }
            if (p_77849_3_.getEntityAttribute(SharedMonsterAttributes.maxHealth).getBaseValue() > 1000.0) {
                p_77849_3_.addPotionEffect(new PotionEffect(Potion.damageBoost.id, 18000, 1));
            }
            if (p_77849_3_.getEntityAttribute(SharedMonsterAttributes.maxHealth).getBaseValue() > 1500.0) {
                p_77849_3_.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(p_77849_3_.getEntityAttribute(SharedMonsterAttributes.attackDamage).getBaseValue() + 1.0);
                p_77849_3_.addPotionEffect(new PotionEffect(Potion.resistance.id, 18000, 3));
                p_77849_3_.addPotionEffect(new PotionEffect(Potion.regeneration.id, 18000, 99));
                p_77849_3_.addPotionEffect(new PotionEffect(Potion.damageBoost.id, 18000, 99));
            }
        }
    }
}
