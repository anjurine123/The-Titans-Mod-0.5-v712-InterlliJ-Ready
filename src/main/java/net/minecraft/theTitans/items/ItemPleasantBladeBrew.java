// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import net.minecraft.item.EnumAction;
import net.minecraft.init.Items;
import net.minecraft.potion.Potion;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public class ItemPleasantBladeBrew extends ItemBase
{
    public ItemPleasantBladeBrew() {
        super("pleasant_blade_brew");
    }
    
    public ItemStack onEaten(final ItemStack p_77654_1_, final World p_77654_2_, final EntityPlayer p_77654_3_) {
        if (!p_77654_3_.capabilities.isCreativeMode) {
            --p_77654_1_.stackSize;
        }
        if (!p_77654_2_.isRemote) {
            p_77654_3_.removePotionEffect(Potion.poison.id);
            p_77654_3_.removePotionEffect(Potion.hunger.id);
            p_77654_3_.removePotionEffect(Potion.confusion.id);
            p_77654_3_.removePotionEffect(Potion.wither.id);
        }
        return (p_77654_1_.stackSize <= 0) ? new ItemStack(Items.glass_bottle) : p_77654_1_;
    }
    
    public int getMaxItemUseDuration(final ItemStack p_77626_1_) {
        return 32;
    }
    
    public EnumAction getItemUseAction(final ItemStack p_77661_1_) {
        return EnumAction.drink;
    }
    
    public ItemStack onItemRightClick(final ItemStack p_77659_1_, final World p_77659_2_, final EntityPlayer p_77659_3_) {
        p_77659_3_.setItemInUse(p_77659_1_, this.getMaxItemUseDuration(p_77659_1_));
        return p_77659_1_;
    }
}
