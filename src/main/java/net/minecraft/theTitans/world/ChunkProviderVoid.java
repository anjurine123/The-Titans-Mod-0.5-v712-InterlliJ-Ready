// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.world;

import net.minecraft.world.ChunkPosition;
import java.util.List;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.util.IProgressUpdate;
import net.minecraftforge.event.terraingen.PopulateChunkEvent;
import net.minecraft.block.BlockFalling;
import net.minecraft.util.MathHelper;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.block.material.Material;
import cpw.mods.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.terraingen.ChunkProviderEvent;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import net.minecraftforge.event.terraingen.TerrainGen;
import net.minecraft.world.gen.NoiseGenerator;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.World;
import net.minecraft.world.gen.NoiseGeneratorOctaves;
import java.util.Random;
import net.minecraft.world.chunk.IChunkProvider;

public class ChunkProviderVoid implements IChunkProvider
{
    private final Random voidRNG;
    private NoiseGeneratorOctaves noiseGen1;
    private NoiseGeneratorOctaves noiseGen2;
    private NoiseGeneratorOctaves noiseGen3;
    public NoiseGeneratorOctaves noiseGen4;
    public NoiseGeneratorOctaves noiseGen5;
    private final World voidWorld;
    private double[] densities;
    private BiomeGenBase[] biomesForGeneration;
    double[] noiseData1;
    double[] noiseData2;
    double[] noiseData3;
    double[] noiseData4;
    double[] noiseData5;
    final int[][] field_73203_h;
    
    public ChunkProviderVoid(final World p_i2007_1_, final long p_i2007_2_) {
        this.field_73203_h = new int[32][32];
        this.voidWorld = p_i2007_1_;
        this.voidRNG = new Random(p_i2007_2_);
        this.noiseGen1 = new NoiseGeneratorOctaves(this.voidRNG, 16);
        this.noiseGen2 = new NoiseGeneratorOctaves(this.voidRNG, 16);
        this.noiseGen3 = new NoiseGeneratorOctaves(this.voidRNG, 8);
        this.noiseGen4 = new NoiseGeneratorOctaves(this.voidRNG, 10);
        this.noiseGen5 = new NoiseGeneratorOctaves(this.voidRNG, 16);
        NoiseGenerator[] noiseGens = {this.noiseGen1, this.noiseGen2, this.noiseGen3, this.noiseGen4, this.noiseGen5};
        noiseGens = TerrainGen.getModdedNoiseGenerators(p_i2007_1_, this.voidRNG, noiseGens);
        this.noiseGen1 = (NoiseGeneratorOctaves)noiseGens[0];
        this.noiseGen2 = (NoiseGeneratorOctaves)noiseGens[1];
        this.noiseGen3 = (NoiseGeneratorOctaves)noiseGens[2];
        this.noiseGen4 = (NoiseGeneratorOctaves)noiseGens[3];
        this.noiseGen5 = (NoiseGeneratorOctaves)noiseGens[4];
    }
    
    public void func_147420_a(final int p_147420_1_, final int p_147420_2_, final Block[] p_147420_3_, final BiomeGenBase[] p_147420_4_) {
        final byte b0 = 2;
        final int k = b0 + 1;
        final byte b2 = 33;
        final int l = b0 + 1;
        this.densities = this.initializeNoiseField(this.densities, p_147420_1_ * b0, 0, p_147420_2_ * b0, k, b2, l);
        for (int i1 = 0; i1 < b0; ++i1) {
            for (int j1 = 0; j1 < b0; ++j1) {
                for (int k2 = 0; k2 < 32; ++k2) {
                    final double d0 = 0.25;
                    double d2 = this.densities[((i1) * l + j1) * b2 + k2];
                    double d3 = this.densities[((i1) * l + j1 + 1) * b2 + k2];
                    double d4 = this.densities[((i1 + 1) * l + j1) * b2 + k2];
                    double d5 = this.densities[((i1 + 1) * l + j1 + 1) * b2 + k2];
                    final double d6 = (this.densities[((i1) * l + j1) * b2 + k2 + 1] - d2) * d0;
                    final double d7 = (this.densities[((i1) * l + j1 + 1) * b2 + k2 + 1] - d3) * d0;
                    final double d8 = (this.densities[((i1 + 1) * l + j1) * b2 + k2 + 1] - d4) * d0;
                    final double d9 = (this.densities[((i1 + 1) * l + j1 + 1) * b2 + k2 + 1] - d5) * d0;
                    for (int l2 = 0; l2 < 4; ++l2) {
                        final double d10 = 0.25;
                        double d11 = d2;
                        double d12 = d3;
                        final double d13 = (d4 - d2) * d10;
                        final double d14 = (d5 - d3) * d10;
                        for (int i2 = 0; i2 < 8; ++i2) {
                            int j2 = i2 + i1 * 8 << 11 | j1 * 8 << 7 | k2 * 4 + l2;
                            final short short1 = 128;
                            final double d15 = 0.25;
                            double d16 = d11;
                            final double d17 = (d12 - d11) * d15;
                            for (int k3 = 0; k3 < 8; ++k3) {
                                Block block = null;
                                if (d16 > 0.0) {
                                    block = Blocks.bedrock;
                                }
                                p_147420_3_[j2] = block;
                                j2 += short1;
                                d16 += d17;
                            }
                            d11 += d13;
                            d12 += d14;
                        }
                        d2 += d6;
                        d3 += d7;
                        d4 += d8;
                        d5 += d9;
                    }
                }
            }
        }
    }
    
    @Deprecated
    public void func_147421_b(final int p_147421_1_, final int p_147421_2_, final Block[] p_147421_3_, final BiomeGenBase[] p_147421_4_) {
        this.replaceBiomeBlocks(p_147421_1_, p_147421_2_, p_147421_3_, p_147421_4_, new byte[p_147421_3_.length]);
    }
    
    public void replaceBiomeBlocks(final int p_147421_1_, final int p_147421_2_, final Block[] p_147421_3_, final BiomeGenBase[] p_147421_4_, final byte[] meta) {
        final ChunkProviderEvent.ReplaceBiomeBlocks event = new ChunkProviderEvent.ReplaceBiomeBlocks(this, p_147421_1_, p_147421_2_, p_147421_3_, meta, p_147421_4_, this.voidWorld);
        MinecraftForge.EVENT_BUS.post(event);
        if (event.getResult() == Event.Result.DENY) {
            return;
        }
        for (int k = 0; k < 16; ++k) {
            for (int l = 0; l < 16; ++l) {
                final byte b0 = 1;
                int i1 = -1;
                Block block = Blocks.bedrock;
                Block block2 = Blocks.bedrock;
                for (int j1 = 127; j1 >= 0; --j1) {
                    final int k2 = (l * 16 + k) * 128 + j1;
                    final Block block3 = p_147421_3_[k2];
                    if (block3 != null && block3.getMaterial() != Material.air) {
                        if (block3 == Blocks.stone) {
                            if (i1 == -1) {
                                i1 = b0;
                                p_147421_3_[k2] = block;
                            }
                            else if (i1 > 0) {
                                --i1;
                                p_147421_3_[k2] = block2;
                            }
                        }
                    }
                    else {
                        i1 = -1;
                    }
                }
            }
        }
    }
    
    public Chunk loadChunk(final int p_73158_1_, final int p_73158_2_) {
        return this.provideChunk(p_73158_1_, p_73158_2_);
    }
    
    public Chunk provideChunk(final int p_73154_1_, final int p_73154_2_) {
        this.voidRNG.setSeed(p_73154_1_ * 341873128712L + p_73154_2_ * 132897987541L);
        final Block[] ablock = new Block[32768];
        final byte[] meta = new byte[ablock.length];
        this.func_147420_a(p_73154_1_, p_73154_2_, ablock, this.biomesForGeneration = this.voidWorld.getWorldChunkManager().loadBlockGeneratorData(this.biomesForGeneration, p_73154_1_ * 16, p_73154_2_ * 16, 16, 16));
        this.replaceBiomeBlocks(p_73154_1_, p_73154_2_, ablock, this.biomesForGeneration, meta);
        final Chunk chunk = new Chunk(this.voidWorld, ablock, meta, p_73154_1_, p_73154_2_);
        final byte[] abyte = chunk.getBiomeArray();
        for (int k = 0; k < abyte.length; ++k) {
            abyte[k] = (byte)this.biomesForGeneration[k].biomeID;
        }
        chunk.generateSkylightMap();
        return chunk;
    }
    
    private double[] initializeNoiseField(double[] p_73187_1_, final int p_73187_2_, final int p_73187_3_, final int p_73187_4_, final int p_73187_5_, final int p_73187_6_, final int p_73187_7_) {
        final ChunkProviderEvent.InitNoiseField event = new ChunkProviderEvent.InitNoiseField(this, p_73187_1_, p_73187_2_, p_73187_3_, p_73187_4_, p_73187_5_, p_73187_6_, p_73187_7_);
        MinecraftForge.EVENT_BUS.post(event);
        if (event.getResult() == Event.Result.DENY) {
            return event.noisefield;
        }
        if (p_73187_1_ == null) {
            p_73187_1_ = new double[p_73187_5_ * p_73187_6_ * p_73187_7_];
        }
        double d0 = 684.412;
        final double d2 = 684.412;
        this.noiseData4 = this.noiseGen4.generateNoiseOctaves(this.noiseData4, p_73187_2_, p_73187_4_, p_73187_5_, p_73187_7_, 1.121, 1.121, 0.5);
        this.noiseData5 = this.noiseGen5.generateNoiseOctaves(this.noiseData5, p_73187_2_, p_73187_4_, p_73187_5_, p_73187_7_, 200.0, 200.0, 0.5);
        d0 *= 2.0;
        this.noiseData1 = this.noiseGen3.generateNoiseOctaves(this.noiseData1, p_73187_2_, p_73187_3_, p_73187_4_, p_73187_5_, p_73187_6_, p_73187_7_, d0 / 80.0, d2 / 160.0, d0 / 80.0);
        this.noiseData2 = this.noiseGen1.generateNoiseOctaves(this.noiseData2, p_73187_2_, p_73187_3_, p_73187_4_, p_73187_5_, p_73187_6_, p_73187_7_, d0, d2, d0);
        this.noiseData3 = this.noiseGen2.generateNoiseOctaves(this.noiseData3, p_73187_2_, p_73187_3_, p_73187_4_, p_73187_5_, p_73187_6_, p_73187_7_, d0, d2, d0);
        int k1 = 0;
        int l1 = 0;
        for (int i2 = 0; i2 < p_73187_5_; ++i2) {
            for (int j2 = 0; j2 < p_73187_7_; ++j2) {
                double d3 = (this.noiseData4[l1] + 256.0) / 512.0;
                if (d3 > 1.0) {
                    d3 = 1.0;
                }
                double d4 = this.noiseData5[l1] / 8000.0;
                if (d4 < 0.0) {
                    d4 = -d4 * 0.3;
                }
                d4 = d4 * 3.0 - 2.0;
                final float f = (i2 + p_73187_2_);
                final float f2 = (j2 + p_73187_4_);
                float f3 = 100.0f - MathHelper.sqrt_float(f * f + f2 * f2) * 8.0f;
                if (f3 > 80.0f) {
                    f3 = 80.0f;
                }
                if (f3 < -100.0f) {
                    f3 = -100.0f;
                }
                if (d4 > 1.0) {
                    d4 = 1.0;
                }
                d4 /= 8.0;
                d4 = 0.0;
                if (d3 < 0.0) {
                    d3 = 0.0;
                }
                d3 += 0.5;
                d4 = d4 * p_73187_6_ / 16.0;
                ++l1;
                final double d5 = p_73187_6_ / 2.0;
                for (int k2 = 0; k2 < p_73187_6_; ++k2) {
                    double d6 = 0.0;
                    double d7 = (k2 - d5) * 8.0 / d3;
                    if (d7 < 0.0) {
                        d7 *= -1.0;
                    }
                    final double d8 = this.noiseData2[k1] / 512.0;
                    final double d9 = this.noiseData3[k1] / 512.0;
                    final double d10 = (this.noiseData1[k1] / 10.0 + 1.0) / 2.0;
                    if (d10 < 0.0) {
                        d6 = d8;
                    }
                    else if (d10 > 1.0) {
                        d6 = d9;
                    }
                    else {
                        d6 = d8 + (d9 - d8) * d10;
                    }
                    d6 -= 8.0;
                    d6 += f3;
                    byte b0 = 2;
                    if (k2 > p_73187_6_ / 2 - b0) {
                        double d11 = (k2 - ((double) p_73187_6_ / 2 - b0)) / 64.0f;
                        if (d11 < 0.0) {
                            d11 = 0.0;
                        }
                        if (d11 > 1.0) {
                            d11 = 1.0;
                        }
                        d6 = d6 * (1.0 - d11) + -3000.0 * d11;
                    }
                    b0 = 8;
                    if (k2 < b0) {
                        final double d11 = (b0 - k2) / (b0 - 1.0f);
                        d6 = d6 * (1.0 - d11) + -30.0 * d11;
                    }
                    p_73187_1_[k1] = d6;
                    ++k1;
                }
            }
        }
        return p_73187_1_;
    }
    
    public boolean chunkExists(final int p_73149_1_, final int p_73149_2_) {
        return true;
    }
    
    public void populate(final IChunkProvider p_73153_1_, final int p_73153_2_, final int p_73153_3_) {
        BlockFalling.fallInstantly = true;
        MinecraftForge.EVENT_BUS.post(new PopulateChunkEvent.Pre(p_73153_1_, this.voidWorld, this.voidWorld.rand, p_73153_2_, p_73153_3_, false));
        final int k = p_73153_2_ * 16;
        final int l = p_73153_3_ * 16;
        final BiomeGenBase biomegenbase = this.voidWorld.getBiomeGenForCoords(k + 16, l + 16);
        biomegenbase.decorate(this.voidWorld, this.voidWorld.rand, k, l);
        MinecraftForge.EVENT_BUS.post(new PopulateChunkEvent.Post(p_73153_1_, this.voidWorld, this.voidWorld.rand, p_73153_2_, p_73153_3_, false));
        BlockFalling.fallInstantly = false;
    }
    
    public boolean saveChunks(final boolean p_73151_1_, final IProgressUpdate p_73151_2_) {
        return true;
    }
    
    public void saveExtraData() {
    }
    
    public boolean unloadQueuedChunks() {
        return false;
    }
    
    public boolean canSave() {
        return true;
    }
    
    public String makeString() {
        return "RandomLevelSource";
    }
    
    public List getPossibleCreatures(final EnumCreatureType p_73155_1_, final int p_73155_2_, final int p_73155_3_, final int p_73155_4_) {
        final BiomeGenBase biomegenbase = this.voidWorld.getBiomeGenForCoords(p_73155_2_, p_73155_4_);
        return biomegenbase.getSpawnableList(p_73155_1_);
    }
    
    public ChunkPosition func_147416_a(final World p_147416_1_, final String p_147416_2_, final int p_147416_3_, final int p_147416_4_, final int p_147416_5_) {
        return null;
    }
    
    public int getLoadedChunkCount() {
        return 0;
    }
    
    public void recreateStructures(final int p_82695_1_, final int p_82695_2_) {
    }
}
