// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.util.StatCollector;
import net.minecraft.item.ItemStack;
import net.minecraft.theTitans.TheTitans;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.util.IIcon;
import net.minecraft.item.ItemPickaxe;

public class ItemNormalPickaxe extends ItemPickaxe
{
    @SideOnly(Side.CLIENT)
    private IIcon headIcon;
    @SideOnly(Side.CLIENT)
    private IIcon handleIcon;
    private final int primaryColor;
    private final int secondaryColor;
    private final String mat;
    
    public ItemNormalPickaxe(final String unlocalizedName, final ToolMaterial material, final int firstcolor, final int secondcolor) {
        super(material);
        this.mat = unlocalizedName;
        this.setTextureName(TheTitans.getTextures(unlocalizedName + "_pickaxe"));
        this.setUnlocalizedName("pickaxe." + unlocalizedName);
        this.setCreativeTab(TheTitans.titanToolsTab);
        this.primaryColor = firstcolor;
        this.secondaryColor = secondcolor;
    }
    
    public String getItemStackDisplayName(final ItemStack stack) {
        return StatCollector.translateToLocal("material." + this.mat) + StatCollector.translateToLocal("dura.pickaxe");
    }
    
    @SideOnly(Side.CLIENT)
    public int getColorFromItemStack(final ItemStack stack, final int i) {
        return (this.primaryColor == -1) ? super.getColorFromItemStack(stack, i) : ((i == 0) ? this.primaryColor : this.secondaryColor);
    }
    
    @SideOnly(Side.CLIENT)
    public boolean requiresMultipleRenderPasses() {
        return this.primaryColor != -1;
    }
    
    @SideOnly(Side.CLIENT)
    public IIcon getIconFromDamageForRenderPass(final int par1, final int par2) {
        return (this.primaryColor == -1) ? super.getIconFromDamageForRenderPass(par1, par2) : ((par2 == 0) ? this.headIcon : this.handleIcon);
    }
    
    public void registerIcons(final IIconRegister iconRegister) {
        super.registerIcons(iconRegister);
        if (this.primaryColor != -1) {
            this.headIcon = iconRegister.registerIcon(TheTitans.getTextures("custom_pickaxe_head"));
            this.handleIcon = iconRegister.registerIcon(TheTitans.getTextures("custom_pickaxe_handle"));
        }
    }
}
