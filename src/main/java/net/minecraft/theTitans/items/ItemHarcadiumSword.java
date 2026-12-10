// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import net.minecraft.theTitans.init.TitansAchievments;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public class ItemHarcadiumSword extends ItemTitanSword
{
    public ItemHarcadiumSword(final String unlocalizedName, final ToolMaterial material, final int firstcolor, final int secondcolor) {
        super(unlocalizedName, material, firstcolor, secondcolor);
    }
    
    @Override
    public void onUpdate(final ItemStack stack, final World worldIn, final Entity entityIn, final int itemSlot, final boolean isSelected) {
        if (entityIn instanceof EntityPlayer) {
            ((EntityPlayer)entityIn).triggerAchievement(TitansAchievments.harcadiumSword);
        }
        super.onUpdate(stack, worldIn, entityIn, itemSlot, isSelected);
    }
}
