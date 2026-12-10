// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.ench;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.util.ResourceLocation;
import net.minecraft.enchantment.Enchantment;

public class EnchantmentUnstablility extends Enchantment
{
    public EnchantmentUnstablility(final int p_i45768_1_, final ResourceLocation p_i45768_2_, final int p_i45768_3_, final EnumEnchantmentType weapon) {
        super(p_i45768_1_, p_i45768_3_, weapon);
        this.setName("unstablility");
    }
    
    public int getMinEnchantability(final int enchantmentLevel) {
        return enchantmentLevel * 15;
    }
    
    public int getMaxEnchantability(final int enchantmentLevel) {
        return super.getMinEnchantability(enchantmentLevel) + 50;
    }
    
    public int getMaxLevel() {
        return 2;
    }
    
    public String getName() {
        return "enchantment.turretunstable";
    }
    
    public void func_151368_a(final EntityLivingBase user, final Entity target, final int level) {
        final boolean flag = user.worldObj.getGameRules().getGameRuleBooleanValue("mobGriefing");
        user.worldObj.createExplosion(user, target.posX, target.posY, target.posZ, 1.0f + 0.75f * level, flag);
    }
}
