// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.theTitans.client.ClientProxy;
import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;
import net.minecraft.util.StatCollector;
import net.minecraft.item.ItemStack;
import net.minecraft.theTitans.TheTitans;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.util.IIcon;
import net.minecraft.item.ItemArmor;

public class ItemNormalArmor extends ItemArmor
{
    private final String materialName;
    private final String[] types;
    private final int type;
    @SideOnly(Side.CLIENT)
    private IIcon headIcon;
    @SideOnly(Side.CLIENT)
    private IIcon handleIcon;
    private final int primaryColor;
    private final int secondaryColor;
    
    public ItemNormalArmor(final String materialName, final ArmorMaterial material, final int type) {
        this(materialName, material, type, -1);
    }
    
    public ItemNormalArmor(final String materialName, final ArmorMaterial material, final int type, final int firstcolor) {
        this(materialName, material, type, firstcolor, 16777215);
    }
    
    public ItemNormalArmor(String materialName, final ArmorMaterial material, final int type, final int firstcolor, final int secondcolor) {
        super(material, 0, type);
        this.types = new String[] { "helmet", "chestplate", "leggings", "boots" };
        this.type = type;
        this.materialName = materialName;
        materialName = materialName + "_" + this.types[type];
        this.setUnlocalizedName(materialName);
        this.setTextureName(TheTitans.getTextures(materialName));
        this.setCreativeTab(TheTitans.titanArmorsTab);
        this.primaryColor = firstcolor;
        this.secondaryColor = secondcolor;
    }
    
    public String getItemStackDisplayName(final ItemStack stack) {
        return StatCollector.translateToLocal("material." + this.materialName) + StatCollector.translateToLocal("dura." + this.types[this.type]);
    }
    
    public String getArmorTexture(final ItemStack stack, final Entity entity, final int slot, final String type) {
        return TheTitans.getTextures("textures/models", "armor/" + this.materialName + "_layer_" + ((this.armorType == 2) ? "2" : "1") + ".png");
    }
    
    public void onArmorTick(final World world, final EntityPlayer player, final ItemStack itemStack) {
        if (TheTitans.equippedAll(player, TitanItems.leadArmorSet)) {
            player.removePotionEffect(ClientProxy.creeperTitanRadiation.id);
        }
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
            this.headIcon = iconRegister.registerIcon(TheTitans.getTextures("custom_" + this.types[this.type]));
            this.handleIcon = iconRegister.registerIcon(TheTitans.getTextures("custom_" + this.types[this.type] + "_glint"));
        }
    }
}
