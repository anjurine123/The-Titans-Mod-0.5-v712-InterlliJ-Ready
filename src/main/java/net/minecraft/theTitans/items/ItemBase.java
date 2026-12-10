// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import net.minecraft.entity.misc.EntityImmortalItem;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.theTitans.TheTitans;
import java.util.ArrayList;
import net.minecraft.stats.StatBase;
import java.util.List;
import net.minecraft.theTitans.common.api.interfaces.IBurnable;
import net.minecraft.theTitans.common.api.interfaces.IReloadable;
import net.minecraft.item.Item;

public class ItemBase extends Item implements IReloadable, IBurnable
{
    private final List<String> information;
    protected StatBase achievement;
    public boolean mustBeCrafted;
    private int burnTime;
    public boolean isIndestructible;
    
    public ItemBase(final String unlocalizedName, final StatBase achievement, final String... information) {
        this.information = new ArrayList<>();
        this.setTextureName(TheTitans.getTextures(unlocalizedName.endsWith("void") ? unlocalizedName.replace("void", "void_essence") : unlocalizedName));
        this.setUnlocalizedName(unlocalizedName);
        this.setCreativeTab(TheTitans.titanMaterialsTab);
        this.addInfo(information);
        this.setAchievement(achievement);
        this.mustBeCrafted = true;
        this.burnTime = 0;
    }
    
    public ItemBase(final String unlocalizedName, final StatBase achievement) {
        this(unlocalizedName, achievement, new String[] { null });
    }
    
    public ItemBase(final String unlocalizedName) {
        this(unlocalizedName, null, new String[] { null });
    }
    
    @SideOnly(Side.CLIENT)
    public void addInformation(final ItemStack p_77624_1_, final EntityPlayer p_77624_2_, final List p_77624_3_, final boolean p_77624_4_) {
        super.addInformation(p_77624_1_, p_77624_2_, p_77624_3_, p_77624_4_);
        p_77624_3_.addAll(this.information);
    }
    
    public boolean hasCustomEntity(final ItemStack stack) {
        return this.isIndestructible;
    }
    
    public Entity createEntity(final World world, final Entity location, final ItemStack itemstack) {
        return this.isIndestructible ? new EntityImmortalItem(world, location, itemstack) : super.createEntity(world, location, itemstack);
    }
    
    public ItemBase addInfo(final String... information) {
        if (information.length > 0) {
            for (String s : information) {
                if (s != null) {
                    this.information.add(s);
                }
            }
        }
        return this;
    }
    
    public ItemBase makeUnkillable() {
        this.isIndestructible = true;
        return this;
    }
    
    public ItemBase setMustBeCrafted() {
        this.mustBeCrafted = true;
        return this;
    }
    
    public ItemBase setAchievement(final StatBase achievement) {
        this.achievement = achievement;
        return this;
    }
    
    public StatBase getAchievement() {
        return this.achievement;
    }
    
    public void onCreated(final ItemStack stack, final World world, final EntityPlayer player) {
        if (this.getAchievement() != null && this.mustBeCrafted) {
            player.triggerAchievement(this.getAchievement());
        }
        super.onCreated(stack, world, player);
    }
    
    public void onUpdate(final ItemStack stack, final World world, final Entity entity, final int itemSlot, final boolean isSelected) {
        if (this.getAchievement() != null && entity instanceof EntityPlayer && !this.mustBeCrafted) {
            ((EntityPlayer)entity).triggerAchievement(this.getAchievement());
        }
        super.onUpdate(stack, world, entity, itemSlot, isSelected);
    }
    
    public void refreshTextures() {
        this.setTextureName(TheTitans.getTextures(this.getUnlocalizedName().contains("void") ? this.getUnlocalizedName().substring(5).replace("void", "void_essence_animated") : this.getUnlocalizedName().substring(5)));
    }
    
    public void setBurnTime(final int burnTime) {
        this.burnTime = burnTime;
    }
    
    public int getBurnTime() {
        return this.burnTime;
    }
}
