// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.world;

import net.minecraft.world.ChunkPosition;
import java.util.List;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.util.IProgressUpdate;
import net.minecraft.entity.titan.EntityEnderColossus;
import net.minecraft.entity.Entity;
import org.apache.logging.log4j.LogManager;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.titan.EntityZombieTitan;
import net.minecraft.world.gen.feature.WorldGenDungeons;
import net.minecraftforge.event.terraingen.PopulateChunkEvent;
import net.minecraft.block.BlockFalling;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.block.material.Material;
import cpw.mods.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.terraingen.ChunkProviderEvent;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import net.minecraft.util.MathHelper;
import net.minecraft.world.gen.NoiseGenerator;
import net.minecraftforge.event.terraingen.TerrainGen;
import net.minecraftforge.event.terraingen.InitMapGenEvent;
import net.minecraft.world.gen.structure.MapGenMineshaft;
import net.minecraft.world.gen.structure.MapGenNetherBridge;
import net.minecraft.world.gen.structure.MapGenVillage;
import net.minecraft.world.gen.MapGenBase;
import net.minecraft.world.WorldType;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.World;
import net.minecraft.world.gen.NoiseGeneratorOctaves;
import java.util.Random;
import net.minecraft.world.chunk.IChunkProvider;

public class ChunkProviderNowhere implements IChunkProvider
{
    private final Random voidRNG;
    private NoiseGeneratorOctaves noiseGen1;
    private NoiseGeneratorOctaves noiseGen2;
    private NoiseGeneratorOctaves noiseGen3;
    public NoiseGeneratorOctaves noiseGen4;
    public NoiseGeneratorOctaves noiseGen5;
    public NoiseGeneratorOctaves noiseGen6;
    private final World voidWorld;
    private double[] densities;
    private BiomeGenBase[] biomesForGeneration;
    private final float[] parabolicField;
    double[] noiseData1;
    double[] noiseData2;
    double[] noiseData3;
    double[] noiseData4;
    double[] noiseData5;
    double[] field_147427_d;
    double[] field_147428_e;
    double[] field_147425_f;
    double[] field_147426_g;
    final int[][] field_73219_j;
    private WorldType field_147435_p;
    private MapGenBase caveGenerator;
    private MapGenVillage villageGenerator;
    private MapGenBase ravineGenerator;
    public MapGenNetherBridge genNetherBridge;
    private MapGenMineshaft mineshaftGenerator;
    
    public ChunkProviderNowhere(final World p_i2007_1_, final long p_i2007_2_) {
        this.field_73219_j = new int[32][32];
        this.caveGenerator = new MapGenCavesNowhere();
        this.villageGenerator = new MapGenVillage();
        this.ravineGenerator = new MapGenRavineNowhere();
        this.genNetherBridge = new MapGenNetherBridge();
        this.mineshaftGenerator = new MapGenMineshaft();
        this.genNetherBridge = (MapGenNetherBridge)TerrainGen.getModdedMapGen(this.genNetherBridge, InitMapGenEvent.EventType.NETHER_BRIDGE);
        this.caveGenerator = TerrainGen.getModdedMapGen(this.caveGenerator, InitMapGenEvent.EventType.CAVE);
        this.villageGenerator = (MapGenVillage)TerrainGen.getModdedMapGen(this.villageGenerator, InitMapGenEvent.EventType.VILLAGE);
        this.mineshaftGenerator = (MapGenMineshaft)TerrainGen.getModdedMapGen(this.mineshaftGenerator, InitMapGenEvent.EventType.MINESHAFT);
        this.ravineGenerator = TerrainGen.getModdedMapGen(this.ravineGenerator, InitMapGenEvent.EventType.RAVINE);
        this.voidWorld = p_i2007_1_;
        this.voidRNG = new Random(p_i2007_2_);
        this.densities = new double[825];
        this.noiseGen1 = new NoiseGeneratorOctaves(this.voidRNG, 16);
        this.noiseGen2 = new NoiseGeneratorOctaves(this.voidRNG, 16);
        this.noiseGen3 = new NoiseGeneratorOctaves(this.voidRNG, 8);
        this.noiseGen4 = new NoiseGeneratorOctaves(this.voidRNG, 4);
        this.noiseGen5 = new NoiseGeneratorOctaves(this.voidRNG, 10);
        this.noiseGen6 = new NoiseGeneratorOctaves(this.voidRNG, 16);
        this.densities = new double[825];
        NoiseGenerator[] noiseGens = {this.noiseGen1, this.noiseGen2, this.noiseGen3, this.noiseGen4, this.noiseGen5, this.noiseGen6};
        noiseGens = TerrainGen.getModdedNoiseGenerators(p_i2007_1_, this.voidRNG, noiseGens);
        this.noiseGen1 = (NoiseGeneratorOctaves)noiseGens[0];
        this.noiseGen2 = (NoiseGeneratorOctaves)noiseGens[1];
        this.noiseGen3 = (NoiseGeneratorOctaves)noiseGens[2];
        this.noiseGen4 = (NoiseGeneratorOctaves)noiseGens[3];
        this.noiseGen5 = (NoiseGeneratorOctaves)noiseGens[4];
        this.noiseGen6 = (NoiseGeneratorOctaves)noiseGens[5];
        this.parabolicField = new float[25];
        for (int j = -2; j <= 2; ++j) {
            for (int k = -2; k <= 2; ++k) {
                final float f = 10.0f / MathHelper.sqrt_float(j * j + k * k + 0.2f);
                this.parabolicField[j + 2 + (k + 2) * 5] = f;
            }
        }
    }
    
    private void func_147423_a(final int p_147423_1_, final int p_147423_2_, final int p_147423_3_) {
        this.field_147426_g = this.noiseGen6.generateNoiseOctaves(this.field_147426_g, p_147423_1_, p_147423_3_, 5, 5, 200.0, 200.0, 0.5);
        this.field_147427_d = this.noiseGen3.generateNoiseOctaves(this.field_147427_d, p_147423_1_, p_147423_2_, p_147423_3_, 5, 33, 5, 8.555150000000001, 4.277575000000001, 8.555150000000001);
        this.field_147428_e = this.noiseGen1.generateNoiseOctaves(this.field_147428_e, p_147423_1_, p_147423_2_, p_147423_3_, 5, 33, 5, 684.412, 684.412, 684.412);
        this.field_147425_f = this.noiseGen2.generateNoiseOctaves(this.field_147425_f, p_147423_1_, p_147423_2_, p_147423_3_, 5, 33, 5, 684.412, 684.412, 684.412);
        int l = 0;
        int i1 = 0;
        for (int j1 = 0; j1 < 5; ++j1) {
            for (int k1 = 0; k1 < 5; ++k1) {
                float f = 0.0f;
                float f2 = 0.0f;
                float f3 = 0.0f;
                final byte b0 = 2;
                final BiomeGenBase biomegenbase = this.biomesForGeneration[j1 + 2 + (k1 + 2) * 10];
                for (int l2 = -b0; l2 <= b0; ++l2) {
                    for (int i2 = -b0; i2 <= b0; ++i2) {
                        final BiomeGenBase biomegenbase2 = this.biomesForGeneration[j1 + l2 + 2 + (k1 + i2 + 2) * 10];
                        float f4 = biomegenbase2.rootHeight;
                        float f5 = biomegenbase2.heightVariation;
                        if (this.field_147435_p == WorldType.AMPLIFIED && f4 > 0.0f) {
                            f4 = 1.0f + f4 * 2.0f;
                            f5 = 1.0f + f5 * 4.0f;
                        }
                        float f6 = this.parabolicField[l2 + 2 + (i2 + 2) * 5] / (f4 + 2.0f);
                        if (biomegenbase2.rootHeight > biomegenbase.rootHeight) {
                            f6 /= 2.0f;
                        }
                        f += f5 * f6;
                        f2 += f4 * f6;
                        f3 += f6;
                    }
                }
                f /= f3;
                f2 /= f3;
                f = f * 0.9f + 0.1f;
                f2 = (f2 * 4.0f - 1.0f) / 8.0f;
                double d12 = this.field_147426_g[i1] / 8000.0;
                if (d12 < 0.0) {
                    d12 = -d12 * 0.3;
                }
                d12 = d12 * 3.0 - 2.0;
                if (d12 < 0.0) {
                    d12 /= 2.0;
                    if (d12 < -1.0) {
                        d12 = -1.0;
                    }
                    d12 /= 1.4;
                    d12 /= 2.0;
                }
                else {
                    if (d12 > 1.0) {
                        d12 = 1.0;
                    }
                    d12 /= 8.0;
                }
                ++i1;
                double d13 = f2;
                final double d14 = f;
                d13 += d12 * 0.2;
                d13 = d13 * 8.5 / 8.0;
                final double d15 = 8.5 + d13 * 4.0;
                for (int j2 = 0; j2 < 33; ++j2) {
                    double d16 = (j2 - d15) * 12.0 * 128.0 / 256.0 / d14;
                    if (d16 < 0.0) {
                        d16 *= 4.0;
                    }
                    final double d17 = this.field_147428_e[l] / 512.0;
                    final double d18 = this.field_147425_f[l] / 512.0;
                    final double d19 = (this.field_147427_d[l] / 10.0 + 1.0) / 2.0;
                    double d20 = MathHelper.denormalizeClamp(d17, d18, d19) - d16;
                    if (j2 > 29) {
                        final double d21 = (j2 - 29) / 3.0f;
                        d20 = d20 * (1.0 - d21) + -10.0 * d21;
                    }
                    this.densities[l] = d20;
                    ++l;
                }
            }
        }
    }
    
    public void func_147424_a(final int p_147424_1_, final int p_147424_2_, final Block[] p_147424_3_, final BiomeGenBase[] biomesForGeneration2) {
        this.func_147423_a(p_147424_1_ * 4, 0, p_147424_2_ * 4);
        for (int k = 0; k < 4; ++k) {
            final int l = k * 5;
            final int i1 = (k + 1) * 5;
            for (int j1 = 0; j1 < 4; ++j1) {
                final int k2 = (l + j1) * 33;
                final int l2 = (l + j1 + 1) * 33;
                final int i2 = (i1 + j1) * 33;
                final int j2 = (i1 + j1 + 1) * 33;
                for (int k3 = 0; k3 < 32; ++k3) {
                    final double d0 = 0.125;
                    double d2 = this.densities[k2 + k3];
                    double d3 = this.densities[l2 + k3];
                    double d4 = this.densities[i2 + k3];
                    double d5 = this.densities[j2 + k3];
                    final double d6 = (this.densities[k2 + k3 + 1] - d2) * d0;
                    final double d7 = (this.densities[l2 + k3 + 1] - d3) * d0;
                    final double d8 = (this.densities[i2 + k3 + 1] - d4) * d0;
                    final double d9 = (this.densities[j2 + k3 + 1] - d5) * d0;
                    for (int l3 = 0; l3 < 8; ++l3) {
                        final double d10 = 0.25;
                        double d11 = d2;
                        double d12 = d3;
                        final double d13 = (d4 - d2) * d10;
                        final double d14 = (d5 - d3) * d10;
                        for (int i3 = 0; i3 < 4; ++i3) {
                            int j3 = i3 + k * 4 << 12 | j1 * 4 << 8 | k3 * 8 + l3;
                            final short short1 = 256;
                            j3 -= short1;
                            final double d15 = 0.25;
                            final double d16 = (d12 - d11) * d15;
                            double d17 = d11 - d16;
                            for (int k4 = 0; k4 < 4; ++k4) {
                                if ((d17 += d16) > 0.0) {
                                    p_147424_3_[j3 += short1] = Blocks.obsidian;
                                }
                                else {
                                    p_147424_3_[j3 += short1] = null;
                                }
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
                Block block = Blocks.obsidian;
                Block block2 = Blocks.obsidian;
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
        final Block[] ablock = new Block[65536];
        final byte[] abyte = new byte[65536];
        this.func_147424_a(p_73154_1_, p_73154_2_, ablock, this.biomesForGeneration = this.voidWorld.getWorldChunkManager().loadBlockGeneratorData(this.biomesForGeneration, p_73154_1_ * 16, p_73154_2_ * 16, 16, 16));
        this.caveGenerator.func_151539_a(this, this.voidWorld, p_73154_1_, p_73154_2_, ablock);
        this.ravineGenerator.func_151539_a(this, this.voidWorld, p_73154_1_, p_73154_2_, ablock);
        this.genNetherBridge.func_151539_a(this, this.voidWorld, p_73154_1_, p_73154_2_, ablock);
        this.villageGenerator.func_151539_a(this, this.voidWorld, p_73154_1_, p_73154_2_, ablock);
        this.mineshaftGenerator.func_151539_a(this, this.voidWorld, p_73154_1_, p_73154_2_, ablock);
        this.replaceBiomeBlocks(p_73154_1_, p_73154_2_, ablock, this.biomesForGeneration, abyte);
        final Chunk chunk = new Chunk(this.voidWorld, ablock, abyte, p_73154_1_, p_73154_2_);
        final byte[] abyte2 = chunk.getBiomeArray();
        for (int k = 0; k < abyte2.length; ++k) {
            abyte2[k] = (byte)this.biomesForGeneration[k].biomeID;
        }
        chunk.generateSkylightMap();
        return chunk;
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
        this.voidRNG.setSeed(this.voidWorld.getSeed());
        final long i1 = this.voidRNG.nextLong() / 2L * 2L + 1L;
        final long j1 = this.voidRNG.nextLong() / 2L * 2L + 1L;
        this.voidRNG.setSeed(p_73153_2_ * i1 + p_73153_3_ * j1 ^ this.voidWorld.getSeed());
        this.villageGenerator.generateStructuresInChunk(this.voidWorld, this.voidRNG, p_73153_2_, p_73153_3_);
        this.genNetherBridge.generateStructuresInChunk(this.voidWorld, this.voidRNG, p_73153_2_, p_73153_3_);
        this.mineshaftGenerator.generateStructuresInChunk(this.voidWorld, this.voidRNG, p_73153_2_, p_73153_3_);
        biomegenbase.decorate(this.voidWorld, this.voidRNG, k, l);
        for (int k2 = 0; k2 < 100; ++k2) {
            final int l2 = k + this.voidRNG.nextInt(16) + 8;
            final int i2 = this.voidRNG.nextInt(256);
            final int j2 = l + this.voidRNG.nextInt(16) + 8;
            new WorldGenNowhereDungeon().generate(this.voidWorld, this.voidRNG, l2, i2, j2);
        }
        for (int k2 = 0; k2 < 800; ++k2) {
            final int l2 = k + this.voidRNG.nextInt(16) + 8;
            final int i2 = this.voidRNG.nextInt(256);
            final int j2 = l + this.voidRNG.nextInt(16) + 8;
            new WorldGenDungeons().generate(this.voidWorld, this.voidRNG, l2, i2, j2);
        }
        if (this.voidRNG.nextInt(2000) == 0) {
            final int l2 = k + this.voidRNG.nextInt(16) + 8;
            final int j2 = l + this.voidRNG.nextInt(16) + 8;
            final int i2 = this.voidWorld.getTopSolidOrLiquidBlock(l2, j2);
            final EntityZombieTitan witherzilla = new EntityZombieTitan(this.voidWorld);
            witherzilla.onSpawnWithEgg(null);
            witherzilla.setLocationAndAngles(l2, i2, j2, 0.0f, 0.0f);
            LogManager.getLogger(TheTitans.class).info("Found a succesfully spawned Void Zombie Titan at " + l2 + ", " + i2 + ", " + j2 + ", spawning.");
            this.voidWorld.spawnEntityInWorld(witherzilla);
        }
        if (this.voidRNG.nextInt(50000) == 0) {
            final int l2 = k + this.voidRNG.nextInt(16) + 8;
            final int j2 = l + this.voidRNG.nextInt(16) + 8;
            final int i2 = this.voidWorld.getTopSolidOrLiquidBlock(l2, j2);
            final EntityEnderColossus witherzilla2 = new EntityEnderColossus(this.voidWorld);
            witherzilla2.setLocationAndAngles(l2, i2, j2, 0.0f, 0.0f);
            LogManager.getLogger(TheTitans.class).info("Found a succesfully spawned Ender Colossus at " + l2 + ", " + i2 + ", " + j2 + ", spawning.");
            this.voidWorld.spawnEntityInWorld(witherzilla2);
        }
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
        if (p_73155_1_ == EnumCreatureType.monster) {
            if (this.genNetherBridge.hasStructureAt(p_73155_2_, p_73155_3_, p_73155_4_)) {
                return this.genNetherBridge.getSpawnList();
            }
            if (this.genNetherBridge.func_142038_b(p_73155_2_, p_73155_3_, p_73155_4_) && this.voidWorld.getBlock(p_73155_2_, p_73155_3_ - 1, p_73155_4_) == Blocks.nether_brick) {
                return this.genNetherBridge.getSpawnList();
            }
        }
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
        this.villageGenerator.func_151539_a(this, this.voidWorld, p_82695_1_, p_82695_2_, null);
        this.genNetherBridge.func_151539_a(this, this.voidWorld, p_82695_1_, p_82695_2_, null);
        this.mineshaftGenerator.func_151539_a(this, this.voidWorld, p_82695_1_, p_82695_2_, null);
    }
}
