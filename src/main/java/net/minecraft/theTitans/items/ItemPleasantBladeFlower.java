// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import net.minecraft.item.EnumAction;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.Potion;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.ItemStack;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.item.ItemFood;

public class ItemPleasantBladeFlower extends ItemFood
{
    public ItemPleasantBladeFlower(final int p_i45341_1_, final float p_i45341_2_, final boolean p_i45341_3_) {
        super(p_i45341_1_, p_i45341_2_, p_i45341_3_);
        this.setUnlocalizedName("pleasant_blade_flower");
        this.setTextureName(TheTitans.getTextures("pleasant_blade_flower"));
        this.setCreativeTab(TheTitans.titansTab);
    }
    
    public EnumRarity getRarity(final ItemStack p_77613_1_) {
        return EnumRarity.rare;
    }
    
    public ItemStack onEaten(final ItemStack p_77654_1_, final World p_77654_2_, final EntityPlayer p_77654_3_) {
        if (!p_77654_2_.isRemote) {
            p_77654_3_.removePotionEffect(Potion.blindness.id);
            p_77654_3_.removePotionEffect(Potion.confusion.id);
            p_77654_3_.removePotionEffect(Potion.moveSlowdown.id);
            p_77654_3_.addPotionEffect(new PotionEffect(Potion.regeneration.id, 1000, 1));
            p_77654_3_.heal(2.0f);
        }
        return super.onEaten(p_77654_1_, p_77654_2_, p_77654_3_);
    }
    
    public int getMaxItemUseDuration(final ItemStack p_77626_1_) {
        return 16;
    }
    
    public EnumAction getItemUseAction(final ItemStack p_77661_1_) {
        return EnumAction.eat;
    }
}
