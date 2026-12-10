// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import net.minecraft.util.DamageSource;
import net.minecraft.entity.misc.EntityWraith;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;

public class ItemSilverSword extends ItemNormalSword
{
    public ItemSilverSword(final String unlocalizedName, final ToolMaterial material, final int firstcolor, final int secondcolor) {
        super(unlocalizedName, material, firstcolor, secondcolor);
    }
    
    @Override
    public boolean isSpecialty(final Entity entity) {
        return entity instanceof EntityLivingBase && ((EntityLivingBase)entity).isEntityUndead();
    }
    
    @SideOnly(Side.CLIENT)
    public void addInformation(final ItemStack p_77624_1_, final EntityPlayer p_77624_2_, final List p_77624_3_, final boolean p_77624_4_) {
        p_77624_3_.add("Deals bonus damage to the Undead");
        p_77624_3_.add(this.multiplier + " times more damage");
        p_77624_3_.add(this.multiplier * 2.0f + " times damage to Wraiths");
    }
    
    @Override
    public boolean hitEntity(final ItemStack item, final EntityLivingBase victim, final EntityLivingBase attacker) {
        item.damageItem(1, attacker);
        float wraithDamage = 1.0f;
        if (victim instanceof EntityWraith) {
            ++wraithDamage;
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
