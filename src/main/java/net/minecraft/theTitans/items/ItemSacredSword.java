// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import net.minecraft.util.DamageSource;
import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.minion.EntityWitherMinion;
import net.minecraft.entity.titan.minion.EntityWitherzillaMinion;
import net.minecraft.entity.boss.EntityWither;
import net.minecraft.entity.misc.EntityWraith;
import net.minecraft.entity.EntityLivingBase;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.item.ItemStack;

public class ItemSacredSword extends ItemSilverSword
{
    public ItemSacredSword(final String unlocalizedName, final ToolMaterial material) {
        super(unlocalizedName, material, -1, -1);
    }
    
    @SideOnly(Side.CLIENT)
    public boolean hasEffect(final ItemStack stack) {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addInformation(final ItemStack p_77624_1_, final EntityPlayer p_77624_2_, final List p_77624_3_, final boolean p_77624_4_) {
        p_77624_3_.add("A Silver Sword encrused with gems and alloyed with gold and steel.");
        p_77624_3_.add("It has greatly enhanced Undead killing abilities.");
        p_77624_3_.add(this.multiplier + " times more damage");
        p_77624_3_.add(this.multiplier * 2.0f + " times damage to Wraiths");
        p_77624_3_.add(this.multiplier * 4.0f + " times damage to Withers");
    }
    
    @Override
    public boolean hitEntity(final ItemStack item, final EntityLivingBase victim, final EntityLivingBase attacker) {
        item.damageItem(1, attacker);
        float wraithDamage = 1.0f;
        if (victim instanceof EntityWraith) {
            wraithDamage = 2.0f;
        }
        if (victim instanceof EntityWither || victim instanceof EntityWitherzillaMinion || victim instanceof EntityWitherMinion) {
            wraithDamage = 4.0f;
        }
        if (attacker.motionY <= 0.0) {
            wraithDamage *= 1.5f;
        }
        if (this.isSpecialty(victim)) {
            victim.hurtResistantTime = 0;
            victim.attackEntityFrom(DamageSource.causeMobDamage(attacker), this.damage + this.damage * (this.multiplier * wraithDamage));
        }
        return true;
    }
}
