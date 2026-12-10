// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.init;

import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import net.minecraft.theTitans.common.api.interfaces.IBurnable;
import java.util.List;
import cpw.mods.fml.common.IFuelHandler;

public class TitanFuels implements IFuelHandler
{
    private final List<IBurnable> fuels;
    
    public TitanFuels() {
        this.fuels = new ArrayList<>();
    }
    
    public int getBurnTime(final ItemStack fuel) {
        for (final IBurnable burnable : this.fuels) {
            if (burnable instanceof Item && fuel.getItem().equals(burnable)) {
                return burnable.getBurnTime();
            }
            if (burnable instanceof Block && fuel.getItem().equals(Item.getItemFromBlock((Block)burnable))) {
                return burnable.getBurnTime();
            }
        }
        return 0;
    }
    
    public void add(final Item... items) {
        for (final Item item : items) {
            if (item instanceof IBurnable) {
                this.fuels.add((IBurnable)item);
            }
        }
    }
    
    public void add(final Block... blocks) {
        for (final Block block : blocks) {
            if (block instanceof IBurnable) {
                this.fuels.add((IBurnable)block);
            }
        }
    }
}
