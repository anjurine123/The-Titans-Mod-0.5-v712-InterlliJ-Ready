// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.blocks;

import net.minecraft.world.World;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.material.Material;
import net.minecraft.block.Block;

public class BlockOreEgg extends Block
{
    public BlockOreEgg(final String name) {
        super(Material.ground);
        this.setHardness(0.5f);
        this.setResistance(1.0f);
        this.setStepSound(Block.soundTypeGravel);
        this.setCreativeTab(CreativeTabs.tabBlock);
        this.setBlockName(name);
        this.setBlockTextureName(TheTitans.getTextures(name));
    }
    
    public void dropBlockAsItemWithChance(final World par1World, final int par2, final int par3, final int par4, final int par5, final float par6, final int par7) {
        super.dropBlockAsItemWithChance(par1World, par2, par3, par4, par5, par6, par7);
        final int j1 = 5 + par1World.rand.nextInt(3) + par1World.rand.nextInt(3);
        if (par1World.rand.nextInt(2) == 1) {
            this.dropXpOnBlockBreak(par1World, par2, par3, par4, j1);
        }
    }
    
    public boolean isOpaqueCube() {
        return true;
    }
    
    public boolean renderAsNormalBlock() {
        return true;
    }
}
