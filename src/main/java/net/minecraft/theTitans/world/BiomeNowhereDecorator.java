// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.world;

import net.minecraft.block.Block;
import java.util.Random;
import net.minecraft.world.gen.feature.WorldGenSpikes;
import net.minecraft.init.Blocks;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeDecorator;

public class BiomeNowhereDecorator extends BiomeDecorator
{
    protected World worldObj;
    
    protected void genDecorations(final BiomeGenBase p_150513_1_) {
        this.generateOres();
        if (this.randomGenerator.nextInt(4) == 0) {
            final int i = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
            final int j = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
            final int k = this.currentWorld.getTopSolidOrLiquidBlock(i, j);
            new WorldGenSpikes(Blocks.obsidian).generate(this.currentWorld, this.randomGenerator, i, k, j);
        }
        if (this.randomGenerator.nextInt(4) == 0) {
            final int i = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
            final int j = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
            final int k = this.currentWorld.getTopSolidOrLiquidBlock(i, j);
            new WorldGenObsidianSpike().generate(this.currentWorld, this.randomGenerator, i, k, j);
        }
        if (this.randomGenerator.nextInt(10) == 0) {
            final int i = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
            final int j = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
            final int k = this.currentWorld.getTopSolidOrLiquidBlock(i, j);
            this.generateMelons(this.currentWorld, this.randomGenerator, i, k, j);
        }
        if (this.randomGenerator.nextInt(10) == 0) {
            final int i = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
            final int j = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
            final int k = this.currentWorld.getTopSolidOrLiquidBlock(i, j);
            this.generatePumpkins(this.currentWorld, this.randomGenerator, i, k, j);
        }
        if (this.randomGenerator.nextInt(1000) == 0) {
            final int i = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
            final int j = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
            final int k = this.currentWorld.getTopSolidOrLiquidBlock(i, j);
            this.generateDesertWell(this.currentWorld, this.randomGenerator, i, k, j);
        }
    }
    
    public boolean generateMelons(final World p_76484_1_, final Random p_76484_2_, final int p_76484_3_, final int p_76484_4_, final int p_76484_5_) {
        for (int l = 0; l < 64; ++l) {
            final int i1 = p_76484_3_ + p_76484_2_.nextInt(8) - p_76484_2_.nextInt(8);
            final int j1 = p_76484_4_ + p_76484_2_.nextInt(4) - p_76484_2_.nextInt(4);
            final int k1 = p_76484_5_ + p_76484_2_.nextInt(8) - p_76484_2_.nextInt(8);
            if (p_76484_1_.isAirBlock(i1, j1, k1) && Blocks.melon_block.canPlaceBlockAt(p_76484_1_, i1, j1, k1) && p_76484_1_.getBlock(i1, j1 - 1, k1).getMaterial().isSolid()) {
                p_76484_1_.setBlock(i1, j1, k1, Blocks.melon_block, 0, 2);
            }
        }
        return true;
    }
    
    public boolean generatePumpkins(final World p_76484_1_, final Random p_76484_2_, final int p_76484_3_, final int p_76484_4_, final int p_76484_5_) {
        for (int l = 0; l < 64; ++l) {
            final int i1 = p_76484_3_ + p_76484_2_.nextInt(8) - p_76484_2_.nextInt(8);
            final int j1 = p_76484_4_ + p_76484_2_.nextInt(4) - p_76484_2_.nextInt(4);
            final int k1 = p_76484_5_ + p_76484_2_.nextInt(8) - p_76484_2_.nextInt(8);
            if (p_76484_1_.isAirBlock(i1, j1, k1) && Blocks.pumpkin.canPlaceBlockAt(p_76484_1_, i1, j1, k1) && p_76484_1_.getBlock(i1, j1 - 1, k1).getMaterial().isSolid()) {
                p_76484_1_.setBlock(i1, j1, k1, Blocks.pumpkin, p_76484_2_.nextInt(4), 2);
            }
        }
        return true;
    }
    
    public boolean generateDesertWell(final World p_76484_1_, final Random p_76484_2_, final int p_76484_3_, final int p_76484_4_, final int p_76484_5_) {
        for (int l = -2; l <= 2; ++l) {
            for (int i1 = -2; i1 <= 2; ++i1) {
                if (p_76484_1_.isAirBlock(p_76484_3_ + l, p_76484_4_ - 1, p_76484_5_ + i1) && p_76484_1_.isAirBlock(p_76484_3_ + l, p_76484_4_ - 2, p_76484_5_ + i1)) {
                    return false;
                }
            }
        }
        for (int l = -1; l <= 0; ++l) {
            for (int i1 = -2; i1 <= 2; ++i1) {
                for (int j1 = -2; j1 <= 2; ++j1) {
                    p_76484_1_.setBlock(p_76484_3_ + i1, p_76484_4_ + l, p_76484_5_ + j1, Blocks.sandstone, 0, 2);
                }
            }
        }
        p_76484_1_.setBlock(p_76484_3_, p_76484_4_, p_76484_5_, Blocks.flowing_water, 0, 2);
        p_76484_1_.setBlock(p_76484_3_ - 1, p_76484_4_, p_76484_5_, Blocks.flowing_water, 0, 2);
        p_76484_1_.setBlock(p_76484_3_ + 1, p_76484_4_, p_76484_5_, Blocks.flowing_water, 0, 2);
        p_76484_1_.setBlock(p_76484_3_, p_76484_4_, p_76484_5_ - 1, Blocks.flowing_water, 0, 2);
        p_76484_1_.setBlock(p_76484_3_, p_76484_4_, p_76484_5_ + 1, Blocks.flowing_water, 0, 2);
        for (int l = -2; l <= 2; ++l) {
            for (int i1 = -2; i1 <= 2; ++i1) {
                if (l == -2 || l == 2 || i1 == -2 || i1 == 2) {
                    p_76484_1_.setBlock(p_76484_3_ + l, p_76484_4_ + 1, p_76484_5_ + i1, Blocks.sandstone, 0, 2);
                }
            }
        }
        p_76484_1_.setBlock(p_76484_3_ + 2, p_76484_4_ + 1, p_76484_5_, Blocks.stone_slab, 1, 2);
        p_76484_1_.setBlock(p_76484_3_ - 2, p_76484_4_ + 1, p_76484_5_, Blocks.stone_slab, 1, 2);
        p_76484_1_.setBlock(p_76484_3_, p_76484_4_ + 1, p_76484_5_ + 2, Blocks.stone_slab, 1, 2);
        p_76484_1_.setBlock(p_76484_3_, p_76484_4_ + 1, p_76484_5_ - 2, Blocks.stone_slab, 1, 2);
        for (int l = -1; l <= 1; ++l) {
            for (int i1 = -1; i1 <= 1; ++i1) {
                if (l == 0 && i1 == 0) {
                    p_76484_1_.setBlock(p_76484_3_ + l, p_76484_4_ + 4, p_76484_5_ + i1, Blocks.sandstone, 0, 2);
                }
                else {
                    p_76484_1_.setBlock(p_76484_3_ + l, p_76484_4_ + 4, p_76484_5_ + i1, Blocks.stone_slab, 1, 2);
                }
            }
        }
        for (int l = 1; l <= 3; ++l) {
            p_76484_1_.setBlock(p_76484_3_ - 1, p_76484_4_ + l, p_76484_5_ - 1, Blocks.sandstone, 0, 2);
            p_76484_1_.setBlock(p_76484_3_ - 1, p_76484_4_ + l, p_76484_5_ + 1, Blocks.sandstone, 0, 2);
            p_76484_1_.setBlock(p_76484_3_ + 1, p_76484_4_ + l, p_76484_5_ - 1, Blocks.sandstone, 0, 2);
            p_76484_1_.setBlock(p_76484_3_ + 1, p_76484_4_ + l, p_76484_5_ + 1, Blocks.sandstone, 0, 2);
        }
        return true;
    }
}
