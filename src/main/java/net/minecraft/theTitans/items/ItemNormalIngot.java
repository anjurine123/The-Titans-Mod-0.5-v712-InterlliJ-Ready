// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import net.minecraft.theTitans.TheTitans;
import net.minecraft.client.renderer.texture.IIconRegister;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.util.StatCollector;
import net.minecraft.item.ItemStack;

public class ItemNormalIngot extends ItemBase
{
    private final int color;
    private final String iconname;
    private final String mat;
    
    public ItemNormalIngot(final String unlocalizedName) {
        this(unlocalizedName, -1);
    }
    
    public ItemNormalIngot(final String unlocalizedName, final int maincolor) {
        this(unlocalizedName, maincolor, "ingot");
    }
    
    public ItemNormalIngot(final String unlocalizedName, final int maincolor, final String icon) {
        super(unlocalizedName);
        this.color = maincolor;
        this.iconname = icon;
        this.mat = unlocalizedName;
    }
    
    public String getItemStackDisplayName(final ItemStack stack) {
        return StatCollector.translateToLocal("material." + this.mat) + ((this.iconname.equals("ingot")) ? StatCollector.translateToLocal("dura.ingot") : "");
    }
    
    @SideOnly(Side.CLIENT)
    public int getColorFromItemStack(final ItemStack stack, final int i) {
        return (this.color == -1) ? super.getColorFromItemStack(stack, i) : this.color;
    }
    
    public void registerIcons(final IIconRegister iconRegister) {
        if (this.color != -1) {
            if (this.iconname.equals("ingot")) {
                this.itemIcon = iconRegister.registerIcon("iron_ingot");
            }
            else {
                this.itemIcon = iconRegister.registerIcon(TheTitans.getTextures("custom_" + this.iconname));
            }
        }
    }
}
