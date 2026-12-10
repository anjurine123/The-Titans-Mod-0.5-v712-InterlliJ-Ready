// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.ench;

import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.Potion;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.util.ResourceLocation;
import net.minecraft.enchantment.Enchantment;

public class EnchantmentManiac extends Enchantment
{
    public EnchantmentManiac(final int p_i45768_1_, final ResourceLocation p_i45768_2_, final int p_i45768_3_, final EnumEnchantmentType weapon) {
        super(p_i45768_1_, p_i45768_3_, weapon);
        this.setName("maniac");
    }
    
    public int getMinEnchantability(final int enchantmentLevel) {
        return 12 + (enchantmentLevel - 1) * 20;
    }
    
    public int getMaxEnchantability(final int enchantmentLevel) {
        return super.getMinEnchantability(enchantmentLevel) + 50;
    }
    
    public int getMaxLevel() {
        return 3;
    }
    
    public String getName() {
        return "enchantment.turretmaniac";
    }
    
    public float func_152376_a(final int level, final EnumCreatureAttribute creatureType) {
        return level * 3.0f;
    }
    
    public void func_151368_a(final EntityLivingBase user, final Entity target, final int level) {
        user.addPotionEffect(new PotionEffect(Potion.moveSpeed.id, 20 * (10 * level), level));
        user.addPotionEffect(new PotionEffect(Potion.digSpeed.id, 20 * (10 * level), level));
    }
}
