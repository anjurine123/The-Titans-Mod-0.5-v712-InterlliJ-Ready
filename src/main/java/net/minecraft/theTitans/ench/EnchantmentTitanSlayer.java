// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.ench;

import net.minecraft.theTitans.common.events.EventData;
import net.minecraft.theTitans.common.api.DamageSourceExtra;
import net.minecraft.entity.titan.EntityTitan;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemStack;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.util.ResourceLocation;
import net.minecraft.enchantment.Enchantment;

public class EnchantmentTitanSlayer extends Enchantment
{
    public EnchantmentTitanSlayer(final int enchID, final ResourceLocation enchName, final int enchWeight) {
        super(enchID, enchWeight, EnumEnchantmentType.weapon);
    }
    
    public int getMinEnchantability(final int enchantmentLevel) {
        return 1 + (enchantmentLevel - 1) * 3;
    }
    
    public int getMaxEnchantability(final int enchantmentLevel) {
        return super.getMinEnchantability(enchantmentLevel) + 30;
    }
    
    public int getMaxLevel() {
        return 10;
    }
    
    public String getName() {
        return "enchantment.damage.titanSlayer";
    }
    
    public boolean canApply(final ItemStack stack) {
        return stack.getItem() instanceof ItemAxe || super.canApply(stack);
    }
    
    public float func_152376_a(final int level, final EnumCreatureAttribute creatureType) {
        return 25.0f;
    }
    
    public void func_151368_a(final EntityLivingBase user, final Entity target, final int level) {
        final float f = (float)user.getEntityAttribute(SharedMonsterAttributes.attackDamage).getAttributeValue();
        if (target instanceof EntityLivingBase) {
            final EntityLivingBase entitylivingbase1 = (EntityLivingBase)target;
            final float percentage = TheTitans.getBonusDamageVSGiantMobs(true) * (1 + level);
            if (target instanceof EntityTitan || target.getEyeHeight() >= 6.0f || TheTitans.isAnOreSpawnBoss(entitylivingbase1) || TheTitans.isMythicalCreaturesBoss(entitylivingbase1)) {
                EventData.damageEntity(entitylivingbase1, DamageSourceExtra.causeAntiTitanDamage(user), 25.0f * percentage);
                target.playSound("thetitans:titanpunch", (float)level, 2.0f - level * 0.1f);
            }
        }
    }
}
