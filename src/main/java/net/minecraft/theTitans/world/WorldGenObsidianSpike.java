// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.world;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.util.MathHelper;
import net.minecraft.init.Blocks;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

public class WorldGenObsidianSpike extends WorldGenerator
{
    public boolean generate(final World p_76484_1_, final Random p_76484_2_, final int p_76484_3_, int p_76484_4_, final int p_76484_5_) {
        while (p_76484_1_.isAirBlock(p_76484_3_, p_76484_4_, p_76484_5_) && p_76484_4_ > 0) {
            --p_76484_4_;
        }
        if (p_76484_1_.getBlock(p_76484_3_, p_76484_4_, p_76484_5_) != Blocks.obsidian) {
            return false;
        }
        int l = p_76484_2_.nextInt(15) + 5;
        final int i1 = l / 4 + p_76484_2_.nextInt(2);
        if (i1 > 1 && p_76484_2_.nextInt(50) == 0) {
            if (p_76484_2_.nextFloat() > 0.5f) {
                p_76484_4_ += 30 + p_76484_2_.nextInt(30);
            }
            else {
                l += 140;
            }
        }
        for (int j1 = 0; j1 < l; ++j1) {
            final float f = (1.0f - j1 / (float)l) * i1;
            for (int k1 = MathHelper.ceiling_float_int(f), l2 = -k1; l2 <= k1; ++l2) {
                final float f2 = MathHelper.abs_int(l2) - 0.25f;
                for (int i2 = -k1; i2 <= k1; ++i2) {
                    final float f3 = MathHelper.abs_int(i2) - 0.25f;
                    if (((l2 == 0 && i2 == 0) || f2 * f2 + f3 * f3 <= f * f) && ((l2 != -k1 && l2 != k1 && i2 != -k1 && i2 != k1) || p_76484_2_.nextFloat() <= 0.75f)) {
                        Block block = p_76484_1_.getBlock(p_76484_3_ + l2, p_76484_4_ + j1, p_76484_5_ + i2);
                        if (block.getMaterial() == Material.air || block == Blocks.obsidian) {
                            this.func_150515_a(p_76484_1_, p_76484_3_ + l2, p_76484_4_ + j1, p_76484_5_ + i2, Blocks.obsidian);
                        }
                        if (j1 != 0 && k1 > 1) {
                            block = p_76484_1_.getBlock(p_76484_3_ + l2, p_76484_4_ - j1, p_76484_5_ + i2);
                            if (block.getMaterial() == Material.air || block == Blocks.obsidian) {
                                this.func_150515_a(p_76484_1_, p_76484_3_ + l2, p_76484_4_ - j1, p_76484_5_ + i2, Blocks.obsidian);
                            }
                        }
                    }
                }
            }
        }
        int j1 = i1 - 1;
        if (j1 > 1) {
            j1 = 1;
        }
        for (int j2 = -j1; j2 <= j1; ++j2) {
            for (int k1 = -j1; k1 <= j1; ++k1) {
                int l2 = p_76484_4_ - 1;
                int k2 = 50;
                if (Math.abs(j2) == 1 && Math.abs(k1) == 1) {
                    k2 = p_76484_2_.nextInt(5);
                }
                while (l2 > 50) {
                    final Block block2 = p_76484_1_.getBlock(p_76484_3_ + j2, l2, p_76484_5_ + k1);
                    if (block2.getMaterial() != Material.air && block2 != Blocks.obsidian) {
                        break;
                    }
                    this.func_150515_a(p_76484_1_, p_76484_3_ + j2, l2, p_76484_5_ + k1, Blocks.obsidian);
                    --l2;
                    if (--k2 > 0) {
                        continue;
                    }
                    l2 -= p_76484_2_.nextInt(5) + 1;
                    k2 = p_76484_2_.nextInt(5);
                }
            }
        }
        return true;
    }
}
