// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import java.util.List;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.Potion;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.EnumRarity;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemFood;

public class ItemAppleDiamond extends ItemFood
{
    public ItemAppleDiamond(final int p_i45341_1_, final float p_i45341_2_, final boolean p_i45341_3_) {
        super(p_i45341_1_, p_i45341_2_, p_i45341_3_);
        this.setHasSubtypes(true);
    }
    
    @SideOnly(Side.CLIENT)
    public boolean hasEffect(final ItemStack p_77636_1_) {
        return p_77636_1_.getItemDamage() > 0;
    }
    
    public EnumRarity getRarity(final ItemStack p_77613_1_) {
        return (p_77613_1_.getItemDamage() == 0) ? EnumRarity.rare : EnumRarity.epic;
    }
    
    protected void onFoodEaten(final ItemStack p_77849_1_, final World p_77849_2_, final EntityPlayer p_77849_3_) {
        if (!p_77849_2_.isRemote) {
            p_77849_3_.addPotionEffect(new PotionEffect(Potion.field_76444_x.id, 6000, 9));
        }
        if (p_77849_1_.getItemDamage() > 0) {
            if (!p_77849_2_.isRemote) {
                p_77849_3_.addPotionEffect(new PotionEffect(Potion.regeneration.id, 1200, 9));
                p_77849_3_.addPotionEffect(new PotionEffect(Potion.damageBoost.id, 3000, 2));
                p_77849_3_.addPotionEffect(new PotionEffect(Potion.resistance.id, 6000, 2));
                p_77849_3_.addPotionEffect(new PotionEffect(Potion.fireResistance.id, 6000, 0));
                p_77849_3_.addPotionEffect(new PotionEffect(Potion.moveSpeed.id, 6000, 1));
                p_77849_3_.addPotionEffect(new PotionEffect(Potion.digSpeed.id, 6000, 1));
            }
        }
        else if (!p_77849_2_.isRemote) {
            p_77849_3_.addPotionEffect(new PotionEffect(Potion.regeneration.id, 100, 2));
            p_77849_3_.addPotionEffect(new PotionEffect(Potion.resistance.id, 2000, 0));
            p_77849_3_.addPotionEffect(new PotionEffect(Potion.fireResistance.id, 2000, 0));
            p_77849_3_.addPotionEffect(new PotionEffect(Potion.moveSpeed.id, 2000, 0));
            p_77849_3_.addPotionEffect(new PotionEffect(Potion.digSpeed.id, 2000, 0));
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void getSubItems(final Item p_150895_1_, final CreativeTabs p_150895_2_, final List p_150895_3_) {
        p_150895_3_.add(new ItemStack(p_150895_1_, 1, 0));
        p_150895_3_.add(new ItemStack(p_150895_1_, 1, 1));
    }
}
