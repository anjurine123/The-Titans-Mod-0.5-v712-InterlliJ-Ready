// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.util.StatCollector;
import net.minecraft.item.ItemStack;
import net.minecraft.theTitans.TheTitans;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.util.IIcon;
import net.minecraft.item.ItemHoe;

public class ItemNormalHoe extends ItemHoe
{
    private final float field_150934_a;
    @SideOnly(Side.CLIENT)
    private IIcon headIcon;
    @SideOnly(Side.CLIENT)
    private IIcon handleIcon;
    private final int primaryColor;
    private final int secondaryColor;
    private final String mat;
    
    public ItemNormalHoe(final String unlocalizedName, final ToolMaterial material, final int firstcolor, final int secondcolor) {
        super(material);
        this.mat = unlocalizedName;
        this.setTextureName(TheTitans.getTextures(unlocalizedName + "_hoe"));
        this.setUnlocalizedName("hoe." + unlocalizedName);
        this.setCreativeTab(TheTitans.titanToolsTab);
        this.primaryColor = firstcolor;
        this.secondaryColor = secondcolor;
        this.field_150934_a = material.getDamageVsEntity();
    }
    
    public String getItemStackDisplayName(final ItemStack stack) {
        return StatCollector.translateToLocal("material." + this.mat) + StatCollector.translateToLocal("dura.hoe");
    }
    
    public Multimap<String, AttributeModifier> getItemAttributeModifiers() {
        final Multimap<String, AttributeModifier> multimap = (Multimap<String, AttributeModifier>)super.getItemAttributeModifiers();
        multimap.put(SharedMonsterAttributes.attackDamage.getAttributeUnlocalizedName(), new AttributeModifier(ItemNormalHoe.field_111210_e, "Weapon modifier", this.field_150934_a, 0));
        return multimap;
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
            this.headIcon = iconRegister.registerIcon(TheTitans.getTextures("custom_hoe_head"));
            this.handleIcon = iconRegister.registerIcon(TheTitans.getTextures("custom_hoe_handle"));
        }
    }
}
