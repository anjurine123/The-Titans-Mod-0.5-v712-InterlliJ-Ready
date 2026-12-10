// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.StatCollector;
import net.minecraft.item.ItemStack;
import net.minecraft.theTitans.TheTitans;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.util.IIcon;
import net.minecraft.item.ItemSword;

public class ItemNormalSword extends ItemSword
{
    protected final float damage;
    protected float multiplier;
    @SideOnly(Side.CLIENT)
    private IIcon bladeIcon;
    @SideOnly(Side.CLIENT)
    private IIcon hiltIcon;
    @SideOnly(Side.CLIENT)
    private IIcon buttIcon;
    @SideOnly(Side.CLIENT)
    private IIcon handleIcon;
    private final int primaryColor;
    private final int secondaryColor;
    private final String mat;
    
    public ItemNormalSword(final String unlocalizedName, final ToolMaterial material, final int firstcolor, final int secondcolor) {
        super(material);
        this.multiplier = 0.0f;
        this.damage = material.getDamageVsEntity() + 4.0f;
        this.mat = unlocalizedName;
        this.setTextureName(TheTitans.getTextures(unlocalizedName + "_sword"));
        this.setUnlocalizedName("sword." + unlocalizedName);
        this.setCreativeTab(TheTitans.titanWeaponsTab);
        this.primaryColor = firstcolor;
        this.secondaryColor = secondcolor;
    }
    
    public String getItemStackDisplayName(final ItemStack stack) {
        return StatCollector.translateToLocal("material." + this.mat) + StatCollector.translateToLocal("dura.sword");
    }
    
    public boolean hitEntity(final ItemStack item, final EntityLivingBase victim, final EntityLivingBase attacker) {
        item.damageItem(1, attacker);
        if (this.isSpecialty(victim)) {
            victim.attackEntityFrom(DamageSource.causeMobDamage(attacker), this.damage + this.damage * this.multiplier * ((attacker.motionY < 0.0) ? 1.5f : 1.0f));
        }
        return true;
    }
    
    public ItemNormalSword setDamageMultiplier(final float multiplier) {
        this.multiplier = multiplier;
        return this;
    }
    
    public float getDamageMultiplier() {
        return this.multiplier;
    }
    
    public boolean isSpecialty(final Entity entity) {
        return false;
    }
    
    public int getRenderPasses(final int metadata) {
        return this.requiresMultipleRenderPasses() ? 4 : 1;
    }
    
    @SideOnly(Side.CLIENT)
    public int getColorFromItemStack(final ItemStack stack, final int i) {
        return (this.primaryColor == -1) ? super.getColorFromItemStack(stack, i) : ((i != 1) ? this.primaryColor : this.secondaryColor);
    }
    
    @SideOnly(Side.CLIENT)
    public boolean requiresMultipleRenderPasses() {
        return this.primaryColor != -1;
    }
    
    @SideOnly(Side.CLIENT)
    public IIcon getIconFromDamageForRenderPass(final int par1, final int par2) {
        if (this.primaryColor == -1) {
            return super.getIconFromDamageForRenderPass(par1, par2);
        }
        switch (par2) {
            case 1: {
                return this.handleIcon;
            }
            case 2: {
                return this.hiltIcon;
            }
            case 3: {
                return this.buttIcon;
            }
            default: {
                return this.bladeIcon;
            }
        }
    }
    
    public void registerIcons(final IIconRegister iconRegister) {
        super.registerIcons(iconRegister);
        if (this.primaryColor != -1) {
            this.bladeIcon = iconRegister.registerIcon(TheTitans.getTextures("custom_sword_blade"));
            this.handleIcon = iconRegister.registerIcon(TheTitans.getTextures("custom_sword_handle"));
            this.hiltIcon = iconRegister.registerIcon(TheTitans.getTextures("custom_sword_hilt"));
            this.buttIcon = iconRegister.registerIcon(TheTitans.getTextures("custom_sword_butt"));
        }
    }
}
