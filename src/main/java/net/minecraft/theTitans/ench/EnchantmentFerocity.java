// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.ench;

import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.util.ResourceLocation;
import net.minecraft.enchantment.Enchantment;

public class EnchantmentFerocity extends Enchantment
{
    public EnchantmentFerocity(final int p_i45768_1_, final ResourceLocation p_i45768_2_, final int p_i45768_3_, final EnumEnchantmentType weapon) {
        super(p_i45768_1_, p_i45768_3_, weapon);
        this.setName("ferocity");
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
        return "enchantment.turretferocity";
    }
    
    public float func_152376_a(final int level, final EnumCreatureAttribute creatureType) {
        return level * 2.0f;
    }
}
