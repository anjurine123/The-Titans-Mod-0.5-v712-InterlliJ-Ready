// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import net.minecraft.theTitans.init.TitansAchievments;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public class ItemVoidSword extends ItemTitanSword
{
    public ItemVoidSword(final String unlocalizedName, final ToolMaterial material, final int firstcolor, final int secondcolor) {
        super(unlocalizedName, material, firstcolor, secondcolor);
    }
    
    @Override
    public void onUpdate(final ItemStack stack, final World worldIn, final Entity entityIn, final int itemSlot, final boolean isSelected) {
        if (entityIn instanceof EntityPlayer) {
            ((EntityPlayer)entityIn).triggerAchievement(TitansAchievments.voidSword);
        }
        super.onUpdate(stack, worldIn, entityIn, itemSlot, isSelected);
    }
    
    @Override
    protected double getRange() {
        return 9.0;
    }
    
    @Override
    protected double getDashSpeed() {
        return 5.0;
    }
    
    public int getUseTime() {
        return 10;
    }
    
    public int getHurtTime() {
        return 10;
    }
    
    @Override
    protected int getMaxUses() {
        return 7;
    }
}
