// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

public class ItemWithreniumSword extends ItemTitanSword
{
    public ItemWithreniumSword(final String unlocalizedName, final ToolMaterial material, final int firstcolor, final int secondcolor) {
        super(unlocalizedName, material, firstcolor, secondcolor);
    }
    
    @Override
    protected double getRange() {
        return 8.0;
    }
    
    @Override
    protected double getDashSpeed() {
        return 4.5;
    }
    
    public int getHurtTime() {
        return 15;
    }
    
    @Override
    protected int getMaxUses() {
        return 6;
    }
}
