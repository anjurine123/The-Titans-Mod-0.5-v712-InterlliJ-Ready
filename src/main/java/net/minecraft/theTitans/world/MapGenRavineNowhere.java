// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.world;

import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;
import net.minecraft.util.MathHelper;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.world.gen.MapGenBase;

public class MapGenRavineNowhere extends MapGenBase
{
    private final float[] field_75046_d;
    
    public MapGenRavineNowhere() {
        this.field_75046_d = new float[1024];
    }
    
    protected void func_151540_a(final long p_151540_1_, final int p_151540_3_, final int p_151540_4_, final Block[] p_151540_5_, double p_151540_6_, double p_151540_8_, double p_151540_10_, final float p_151540_12_, float p_151540_13_, float p_151540_14_, int p_151540_15_, int p_151540_16_, final double p_151540_17_) {
        final Random random = new Random(p_151540_1_);
        final double d4 = p_151540_3_ * 16 + 8;
        final double d5 = p_151540_4_ * 16 + 8;
        float f3 = 0.0f;
        float f4 = 0.0f;
        if (p_151540_16_ <= 0) {
            final int j1 = this.range * 16 - 16;
            p_151540_16_ = j1 - random.nextInt(j1 / 4);
        }
        boolean flag1 = false;
        if (p_151540_15_ == -1) {
            p_151540_15_ = p_151540_16_ / 2;
            flag1 = true;
        }
        float f5 = 1.0f;
        for (int k1 = 0; k1 < 256; ++k1) {
            if (k1 == 0 || random.nextInt(3) == 0) {
                f5 = 1.0f + random.nextFloat() * random.nextFloat() * 1.0f;
            }
            this.field_75046_d[k1] = f5 * f5;
        }
        while (p_151540_15_ < p_151540_16_) {
            double d6 = 1.5 + MathHelper.sin(p_151540_15_ * 3.1415927f / p_151540_16_) * p_151540_12_ * 1.0f;
            double d7 = d6 * p_151540_17_;
            d6 *= random.nextFloat() * 0.25 + 0.75;
            d7 *= random.nextFloat() * 0.25 + 0.75;
            final float f6 = MathHelper.cos(p_151540_14_);
            final float f7 = MathHelper.sin(p_151540_14_);
            p_151540_6_ += MathHelper.cos(p_151540_13_) * f6;
            p_151540_8_ += f7;
            p_151540_10_ += MathHelper.sin(p_151540_13_) * f6;
            p_151540_14_ *= 0.7f;
            p_151540_14_ += f4 * 0.05f;
            p_151540_13_ += f3 * 0.05f;
            f4 *= 0.8f;
            f3 *= 0.5f;
            f4 += (random.nextFloat() - random.nextFloat()) * random.nextFloat() * 2.0f;
            f3 += (random.nextFloat() - random.nextFloat()) * random.nextFloat() * 4.0f;
            if (flag1 || random.nextInt(4) != 0) {
                final double d8 = p_151540_6_ - d4;
                final double d9 = p_151540_10_ - d5;
                final double d10 = p_151540_16_ - p_151540_15_;
                final double d11 = p_151540_12_ + 2.0f + 16.0f;
                if (d8 * d8 + d9 * d9 - d10 * d10 > d11 * d11) {
                    return;
                }
                if (p_151540_6_ >= d4 - 16.0 - d6 * 2.0 && p_151540_10_ >= d5 - 16.0 - d6 * 2.0 && p_151540_6_ <= d4 + 16.0 + d6 * 2.0 && p_151540_10_ <= d5 + 16.0 + d6 * 2.0) {
                    int i4 = MathHelper.floor_double(p_151540_6_ - d6) - p_151540_3_ * 16 - 1;
                    int l1 = MathHelper.floor_double(p_151540_6_ + d6) - p_151540_3_ * 16 + 1;
                    int j2 = MathHelper.floor_double(p_151540_8_ - d7) - 1;
                    int i5 = MathHelper.floor_double(p_151540_8_ + d7) + 1;
                    int k2 = MathHelper.floor_double(p_151540_10_ - d6) - p_151540_4_ * 16 - 1;
                    int j3 = MathHelper.floor_double(p_151540_10_ + d6) - p_151540_4_ * 16 + 1;
                    if (i4 < 0) {
                        i4 = 0;
                    }
                    if (l1 > 16) {
                        l1 = 16;
                    }
                    if (j2 < 1) {
                        j2 = 1;
                    }
                    if (i5 > 248) {
                        i5 = 248;
                    }
                    if (k2 < 0) {
                        k2 = 0;
                    }
                    if (j3 > 16) {
                        j3 = 16;
                    }
                    boolean flag2 = false;
                    for (int k3 = i4; !flag2 && k3 < l1; ++k3) {
                        for (int l2 = k2; !flag2 && l2 < j3; ++l2) {
                            for (int i6 = i5 + 1; !flag2 && i6 >= j2 - 1; --i6) {
                                final int j4 = (k3 * 16 + l2) * 256 + i6;
                                if (i6 < 256) {
                                    if (this.isOceanBlock(p_151540_5_, j4, k3, i6, l2, p_151540_3_, p_151540_4_)) {
                                        flag2 = true;
                                    }
                                    if (i6 != j2 - 1 && k3 != i4 && k3 != l1 - 1 && l2 != k2 && l2 != j3 - 1) {
                                        i6 = j2;
                                    }
                                }
                            }
                        }
                    }
                    if (!flag2) {
                        for (int k3 = i4; k3 < l1; ++k3) {
                            final double d12 = (k3 + p_151540_3_ * 16 + 0.5 - p_151540_6_) / d6;
                            for (int j4 = k2; j4 < j3; ++j4) {
                                final double d13 = (j4 + p_151540_4_ * 16 + 0.5 - p_151540_10_) / d6;
                                int k4 = (k3 * 16 + j4) * 256 + i5;
                                boolean flag3 = false;
                                if (d12 * d12 + d13 * d13 < 1.0) {
                                    for (int l3 = i5 - 1; l3 >= j2; --l3) {
                                        final double d14 = (l3 + 0.5 - p_151540_8_) / d7;
                                        if ((d12 * d12 + d13 * d13) * this.field_75046_d[l3] + d14 * d14 / 6.0 < 1.0) {
                                            if (this.isTopBlock(p_151540_5_, k4, k3, l3, j4, p_151540_3_, p_151540_4_)) {
                                                flag3 = true;
                                            }
                                            this.digBlock(p_151540_5_, k4, k3, l3, j4, p_151540_3_, p_151540_4_, flag3);
                                        }
                                        --k4;
                                    }
                                }
                            }
                        }
                        if (flag1) {
                            break;
                        }
                    }
                }
            }
            ++p_151540_15_;
        }
    }
    
    protected void func_151538_a(final World p_151538_1_, final int p_151538_2_, final int p_151538_3_, final int p_151538_4_, final int p_151538_5_, final Block[] p_151538_6_) {
        if (this.rand.nextInt(50) == 0) {
            final double d0 = p_151538_2_ * 16 + this.rand.nextInt(16);
            final double d2 = this.rand.nextInt(this.rand.nextInt(40) + 8) + 20;
            final double d3 = p_151538_3_ * 16 + this.rand.nextInt(16);
            final byte b0 = 1;
            for (int i1 = 0; i1 < b0; ++i1) {
                final float f = this.rand.nextFloat() * 3.1415927f * 2.0f;
                final float f2 = (this.rand.nextFloat() - 0.5f) * 2.0f / 8.0f;
                final float f3 = (this.rand.nextFloat() * 2.0f + this.rand.nextFloat()) * 2.0f;
                this.func_151540_a(this.rand.nextLong(), p_151538_4_, p_151538_5_, p_151538_6_, d0, d2, d3, f3, f, f2, 0, 0, 3.0);
            }
        }
    }
    
    protected boolean isOceanBlock(final Block[] data, final int index, final int x, final int y, final int z, final int chunkX, final int chunkZ) {
        return data[index] == Blocks.water || data[index] == Blocks.flowing_water;
    }
    
    private boolean isExceptionBiome(final BiomeGenBase biome) {
        return biome == BiomeGenBase.mushroomIsland || biome == BiomeGenBase.beach || biome == BiomeGenBase.desert;
    }
    
    private boolean isTopBlock(final Block[] data, final int index, final int x, final int y, final int z, final int chunkX, final int chunkZ) {
        final BiomeGenBase biome = this.worldObj.getBiomeGenForCoords(x + chunkX * 16, z + chunkZ * 16);
        return this.isExceptionBiome(biome) ? (data[index] == Blocks.grass) : (data[index] == biome.topBlock);
    }
    
    protected void digBlock(final Block[] data, final int index, final int x, final int y, final int z, final int chunkX, final int chunkZ, final boolean foundTop) {
        final BiomeGenBase biome = this.worldObj.getBiomeGenForCoords(x + chunkX * 16, z + chunkZ * 16);
        final Block top = this.isExceptionBiome(biome) ? Blocks.grass : biome.topBlock;
        final Block filler = this.isExceptionBiome(biome) ? Blocks.dirt : biome.fillerBlock;
        final Block block = data[index];
        if (block == Blocks.end_stone || block == Blocks.obsidian || block == filler || block == top) {
            data[index] = null;
            if (foundTop && data[index - 1] == filler) {
                data[index - 1] = top;
            }
        }
    }
}
