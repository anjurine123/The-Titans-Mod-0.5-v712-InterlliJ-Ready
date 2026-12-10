// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.blocks;

import net.minecraft.world.IBlockAccess;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.block.material.MapColor;
import net.minecraft.theTitans.common.api.interfaces.IBurnable;
import net.minecraft.theTitans.common.api.interfaces.IReloadable;
import net.minecraft.block.BlockCompressed;

public class BlockNormalCompressed extends BlockCompressed implements IReloadable, IBurnable
{
    private int burnTime;
    
    public BlockNormalCompressed(final MapColor color, final String name) {
        super(color);
        this.setHardness(3.0f);
        this.setResistance(5.0f);
        this.setStepSound(BlockNormalCompressed.soundTypePiston);
        this.setCreativeTab(TheTitans.titanBlocksTab);
        this.setBlockName(name);
        this.setBlockTextureName(TheTitans.getTextures(name));
    }
    
    public boolean isBeaconBase(final IBlockAccess worldObj, final int x, final int y, final int z, final int beaconX, final int beaconY, final int beaconZ) {
        return true;
    }
    
    public void refreshTextures() {
        this.setBlockTextureName(TheTitans.getTextures(this.getUnlocalizedName().substring(5)));
    }
    
    public void setBurnTime(final int burnTime) {
        this.burnTime = burnTime;
    }
    
    public int getBurnTime() {
        return this.burnTime;
    }
}
