// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.titan.EnumTitanFaction;
import net.minecraft.item.EnumAction;
import net.minecraft.item.ItemStack;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.util.StatCollector;
import net.minecraft.world.World;

public class ItemNormalToken extends ItemBase
{
    private final int color;
    private final String iconname;
    private final String tokenName;
    private final EnumTitanFaction tokenFaction;

    public ItemNormalToken(final EnumTitanFaction faction) {
        this("token", faction);
    }

    public ItemNormalToken(final String icon, final EnumTitanFaction faction) {
        super("token" + faction.id);
        this.color = faction.color;
        this.iconname = icon;
        this.tokenName = faction.name;
        this.tokenFaction = faction;
        this.setCreativeTab(TheTitans.titansTab);
    }

    public String getItemStackDisplayName(final ItemStack stack) {
        return StatCollector.translateToLocal("token." + tokenName) + "'s Token";
    }
    
    @SideOnly(Side.CLIENT)
    public int getColorFromItemStack(final ItemStack stack, final int i) {
        return (this.color == -1) ? super.getColorFromItemStack(stack, i) : this.color;
    }
    
    public void registerIcons(final IIconRegister iconRegister) {
        if (this.color != -1) {
            this.itemIcon = iconRegister.registerIcon(TheTitans.getTextures("custom_" + this.iconname));
        }
    }

    public int getTokenId() {
        return tokenFaction.id;
    }

    @Override
    public EnumAction getItemUseAction(ItemStack p_77661_1_) {
        return EnumAction.block;
    }

    @Override
    public int getMaxItemUseDuration(ItemStack p_77626_1_) {
        return 72000;
    }

    public ItemStack onItemRightClick(ItemStack p_77659_1_, World p_77659_2_, EntityPlayer p_77659_3_)
    {
        p_77659_3_.setItemInUse(p_77659_1_, this.getMaxItemUseDuration(p_77659_1_));
        return p_77659_1_;
    }
}
