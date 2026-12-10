// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.blocks;

import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.item.Item;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.block.BlockCrops;

public class BlockMalgrumCrop extends BlockCrops
{
    public BlockMalgrumCrop() {
        this.setBlockName("malgrum");
        this.setBlockTextureName(TheTitans.getTextures("malgrum"));
        this.setBlockBounds(0.375f, 0.0f, 0.375f, 0.625f, 1.0f, 0.625f);
    }
    
    protected Item func_149866_i() {
        return TitanItems.malgrumSeeds;
    }
    
    protected Item func_149865_P() {
        return TitanItems.malgrum;
    }
    
    public int getRenderType() {
        return 1;
    }
    
    public void updateTick(final World p_149674_1_, final int p_149674_2_, final int p_149674_3_, final int p_149674_4_, final Random p_149674_5_) {
        super.updateTick(p_149674_1_, p_149674_2_, p_149674_3_, p_149674_4_, p_149674_5_);
        int l = p_149674_1_.getBlockMetadata(p_149674_2_, p_149674_3_, p_149674_4_);
        if (l < 7 && p_149674_5_.nextInt(2 * (1 + l)) == 0) {
            ++l;
            p_149674_1_.setBlockMetadataWithNotify(p_149674_2_, p_149674_3_, p_149674_4_, l, 2);
        }
    }
}
