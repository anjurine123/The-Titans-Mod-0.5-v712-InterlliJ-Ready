// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.blocks;

import net.minecraft.entity.Entity;
import net.minecraft.world.IBlockAccess;
import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.block.Block;

public class BlockAdamantiumOre extends BlockNormalOre
{
    public BlockAdamantiumOre(final String name) {
        this(null, name);
    }
    
    public BlockAdamantiumOre(final Block base, final String name) {
        super(base, name, 0, -1.0f, 1.0E9f);
        this.setItemDropped(TitanItems.adamantium);
        this.setExpDrop(20000, 100000);
    }
    
    public boolean canEntityDestroy(final IBlockAccess world, final int x, final int y, final int z, final Entity entity) {
        return false;
    }
}
