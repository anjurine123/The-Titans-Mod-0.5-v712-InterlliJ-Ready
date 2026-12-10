// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.ench;

import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.util.ResourceLocation;
import net.minecraft.enchantment.Enchantment;

public class EnchantmentShurakin extends Enchantment
{
    public EnchantmentShurakin(final int p_i45768_1_, final ResourceLocation p_i45768_2_, final int p_i45768_3_, final EnumEnchantmentType weapon) {
        super(p_i45768_1_, p_i45768_3_, weapon);
        this.setName("shurakin");
    }
    
    public int getMinEnchantability(final int enchantmentLevel) {
        return 20;
    }
    
    public int getMaxEnchantability(final int enchantmentLevel) {
        return 50;
    }
    
    public int getMaxLevel() {
        return 1;
    }
    
    public String getName() {
        return "enchantment.turretshurakin";
    }
    
    public float calcDamageByCreature(final int level, final EnumCreatureAttribute creatureType) {
        return level * 1.5f;
    }
}
