// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.blocks;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;
import net.minecraft.world.IBlockAccess;
import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.block.Block;
import java.util.Random;

public class BlockWithreniumOre extends BlockNormalOre
{

    public BlockWithreniumOre(final String name) {
        this(null, name);
    }
    
    public BlockWithreniumOre(final Block base, final String name) {
        super(base, name, 12, 50.0f, 2000.0f);
        Random rand = new Random();
        this.setExpDrop(200, 500);
        this.setItemDropped(TitanItems.withrenium);
        this.setLightLevel(0.6f);
        this.setStepSound(BlockWithreniumOre.soundTypeStone);
    }
    
    public boolean canEntityDestroy(final IBlockAccess world, final int x, final int y, final int z, final Entity entity) {
        return false;
    }
    
    public int tickRate(final World p_149738_1_) {
        return 30;
    }
    
    public void updateTick(final World p_149674_1_, final int p_149674_2_, final int p_149674_3_, final int p_149674_4_, final Random p_149674_5_) {
        if (this.getItemDropped(0, p_149674_5_, 0) != null) {
            this.randomDisplayTick(p_149674_1_, p_149674_2_, p_149674_3_, p_149674_4_, p_149674_5_);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void randomDisplayTick(final World p_149734_1_, final int p_149734_2_, final int p_149734_3_, final int p_149734_4_, final Random p_149734_5_) {
        this.func_150186_m(p_149734_1_, p_149734_2_, p_149734_3_, p_149734_4_);
        if (p_149734_5_.nextInt(20) == 0) {
            p_149734_1_.playSound(p_149734_2_ + 0.5f, p_149734_3_ + 0.5f, p_149734_4_ + 0.5f, "thetitans:harcadiumHum", 1.0f, 0.8f, false);
        }
    }
    
    private void func_150186_m(final World p_150186_1_, final int p_150186_2_, final int p_150186_3_, final int p_150186_4_) {
        final Random random = p_150186_1_.rand;
        final double d0 = 0.0625;
        for (int l = 0; l < 6; ++l) {
            double d2 = p_150186_2_ + random.nextFloat();
            double d3 = p_150186_3_ + random.nextFloat();
            double d4 = p_150186_4_ + random.nextFloat();
            if (l == 0 && !p_150186_1_.getBlock(p_150186_2_, p_150186_3_ + 1, p_150186_4_).isOpaqueCube()) {
                d3 = p_150186_3_ + 1 + d0;
            }
            if (l == 1 && !p_150186_1_.getBlock(p_150186_2_, p_150186_3_ - 1, p_150186_4_).isOpaqueCube()) {
                d3 = p_150186_3_ - d0;
            }
            if (l == 2 && !p_150186_1_.getBlock(p_150186_2_, p_150186_3_, p_150186_4_ + 1).isOpaqueCube()) {
                d4 = p_150186_4_ + 1 + d0;
            }
            if (l == 3 && !p_150186_1_.getBlock(p_150186_2_, p_150186_3_, p_150186_4_ - 1).isOpaqueCube()) {
                d4 = p_150186_4_ - d0;
            }
            if (l == 4 && !p_150186_1_.getBlock(p_150186_2_ + 1, p_150186_3_, p_150186_4_).isOpaqueCube()) {
                d2 = p_150186_2_ + 1 + d0;
            }
            if (l == 5 && !p_150186_1_.getBlock(p_150186_2_ - 1, p_150186_3_, p_150186_4_).isOpaqueCube()) {
                d2 = p_150186_2_ - d0;
            }
            if (d2 < p_150186_2_ || d2 > p_150186_2_ + 1 || d3 < 0.0 || d3 > p_150186_3_ + 1 || d4 < p_150186_4_ || d4 > p_150186_4_ + 1) {
                p_150186_1_.spawnParticle("flame", d2, d3, d4, 0.0, 0.0, 0.0);
            }
        }
    }
}
