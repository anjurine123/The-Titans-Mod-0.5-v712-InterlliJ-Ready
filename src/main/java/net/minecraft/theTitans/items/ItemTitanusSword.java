// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

public class ItemTitanusSword extends ItemTitanSword
{
    public ItemTitanusSword(final String unlocalizedName, final ToolMaterial material, final int firstcolor, final int secondcolor) {
        super(unlocalizedName, material, firstcolor, secondcolor);
    }
    
    @Override
    protected double getRange() {
        return 8.0;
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
        return 6;
    }
}
