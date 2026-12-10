// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.blocks;

import net.minecraft.entity.Entity;
import net.minecraft.world.IBlockAccess;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.block.material.Material;
import net.minecraft.block.Block;

public class BlockCompactBedrock extends Block
{
    public BlockCompactBedrock(final Material materialIn, final String name) {
        super(materialIn);
        this.setHarvestLevel("pickaxe", 10000000);
        this.setHardness(90000.0f);
        this.setResistance(5.4E7f);
        this.setCreativeTab(TheTitans.titanBlocksTab);
        this.setBlockName(name);
        this.setBlockTextureName(TheTitans.getTextures(name));
        this.setStepSound(BlockCompactBedrock.soundTypeStone);
    }
    
    public boolean canEntityDestroy(final IBlockAccess world, final int x, final int y, final int z, final Entity entity) {
        return false;
    }
}
