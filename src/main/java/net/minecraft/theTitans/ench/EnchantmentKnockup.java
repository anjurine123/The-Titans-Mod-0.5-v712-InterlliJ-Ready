// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.ench;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.util.ResourceLocation;
import net.minecraft.enchantment.Enchantment;

public class EnchantmentKnockup extends Enchantment
{
    public EnchantmentKnockup(final int p_i45768_1_, final ResourceLocation p_i45768_2_, final int p_i45768_3_) {
        super(p_i45768_1_, p_i45768_3_, EnumEnchantmentType.weapon);
    }
    
    public String getName() {
        return "enchantment.knockup";
    }
    
    public int getMinEnchantability(final int enchantmentLevel) {
        return 5 + 20 * (enchantmentLevel - 1);
    }
    
    public int getMaxEnchantability(final int enchantmentLevel) {
        return super.getMinEnchantability(enchantmentLevel) + 50;
    }
    
    public int getMaxLevel() {
        return 2;
    }
    
    public void func_151368_a(final EntityLivingBase user, final Entity target, final int level) {
        target.motionY += 1.0f * level;
    }
}
