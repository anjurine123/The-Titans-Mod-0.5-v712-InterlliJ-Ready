// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.ench;

import net.minecraft.item.ItemArmor;
import java.util.Random;
import net.minecraft.item.ItemStack;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.util.ResourceLocation;
import net.minecraft.enchantment.Enchantment;

public class EnchantmentDurability extends Enchantment
{
    public EnchantmentDurability(final int p_i45768_1_, final ResourceLocation p_i45768_2_, final int p_i45768_3_, final EnumEnchantmentType weapon) {
        super(p_i45768_1_, p_i45768_3_, weapon);
        this.setName("durability");
    }
    
    public int getMinEnchantability(final int enchantmentLevel) {
        return 5 + (enchantmentLevel - 1) * 8;
    }
    
    public int getMaxEnchantability(final int enchantmentLevel) {
        return super.getMinEnchantability(enchantmentLevel) + 50;
    }
    
    public int getMaxLevel() {
        return 5;
    }
    
    public String getName() {
        return "enchantment.turretdurability";
    }
    
    public static boolean negateDamage(final ItemStack p_92097_0_, final int p_92097_1_, final Random p_92097_2_) {
        return !(p_92097_0_.getItem() instanceof ItemArmor) || p_92097_2_.nextFloat() >= 0.6f;
    }
}
