// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.world;

import net.minecraft.theTitans.blocks.BlockNormalOre;
import java.util.ArrayList;
import java.util.List;

import net.minecraft.theTitans.TheTitans;
import net.minecraft.world.gen.feature.WorldGenSpikes;
import net.minecraft.block.Block;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.World;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.theTitans.init.TitanBlocks;
import java.util.HashMap;
import net.mrbt0907.utils.Maths;
import java.util.Map;
import cpw.mods.fml.common.IWorldGenerator;

public class WorldGenStuffs implements IWorldGenerator
{
    private final Map<WorldGeneratorBase, Maths.Vec3> lastStructure;
    private final GenOre[] ores;
    
    public WorldGenStuffs() {
        this.lastStructure = new HashMap<>();
        this.ores = new GenOre[] { new GenOre(TitanBlocks.jadeite_ore, 4, 1, 20, false).addDimension(200), new GenOre(TitanBlocks.molten_fuel_ore, 10, 10, 128, false).addDimension(200), new GenOre(TitanBlocks.pig_iron_ore, 9, 10, 64, false).addDimension(200), new GenOre(TitanBlocks.ruby_ore, 4, 1, 12, false).addDimension(200), new GenOre(TitanBlocks.onyx_ore, 7, 1, 18, false).addDimension(200), new GenOre(TitanBlocks.sapphire_ore, 7, 1, 24, false).addDimension(200), new GenOre(TitanBlocks.copper_ore, 20, 20, 128, false).addDimension(200), new GenOre(TitanBlocks.tin_ore, 10, 20, 128, false).addDimension(200), new GenOre(TitanBlocks.chromium_ore, 9, 10, 56, false).addDimension(200), new GenOre(TitanBlocks.nickel_ore, 9, 10, 56, false).addDimension(200), new GenOre(TitanBlocks.lead_ore, 9, 10, 48, false).addDimension(200), new GenOre(TitanBlocks.silver_ore, 8, 8, 32, false).addDimension(200), new GenOre(TitanBlocks.platinum_ore, 7, 1, 24, false).addDimension(200), new GenOre(TitanBlocks.titanium_ore, 5, 1, 16, false).addDimension(200), new GenOre(TitanBlocks.coal_ore, 16, 20, 128, true).addDimension(-1, 1, 201), new GenOre(TitanBlocks.iron_ore, 14, 20, 64, true).addDimension(-1, 1, 201).addYOffset(-1, 128), new GenOre(TitanBlocks.redstone_ore, 8, 8, 16, true).addDimension(-1, 1, 201).addYOffset(-1, 64), new GenOre(TitanBlocks.gold_ore, 16, 1, 32, true).addDimension(-1, 1, 201).addYOffset(-1, 128), new GenOre(TitanBlocks.emerald_ore, 2, 2, 32, true).addDimension(-1, 1, 201), new GenOre(TitanBlocks.diamond_ore, 7, 1, 16, true).addDimension(-1, 1, 201), new GenOre(Blocks.coal_ore, 20, 1, 128, true).addDimension(0, 200).addYOffset(201, 64), new GenOre(Blocks.iron_ore, 4, 1, 63, true).addDimension(0, 200).addYOffset(201, 64), new GenOre(Blocks.gold_ore, 4, 1, 32, true).addDimension(0, 200).addYOffset(201, 64), new GenOre(Blocks.diamond_ore, 2, 1, 32, true).addDimension(0, 200).addYOffset(201, 64), new GenOre(Blocks.emerald_ore, 2, 1, 16, true).addDimension(0, 200).addYOffset(201, 64), new GenOre(Blocks.redstone_ore, 6, 1, 32, true).addDimension(0, 200).addYOffset(201, 64), new GenOre(Blocks.lapis_ore, 16, 1, 24, true).addDimension(0, 200).addYOffset(201, 64), new GenOre(Blocks.coal_block, 8, 1, 128, false).addDimension(200), new GenOre(Blocks.iron_block, 6, 1, 64, false).addDimension(200).addYOffset(-1, 128), new GenOre(Blocks.gold_block, 4, 1, 32, false).addDimension(200).addYOffset(-1, 128), new GenOre(Blocks.diamond_block, 1, 1, 16, false).addDimension(200), new GenOre(Blocks.emerald_block, 1, 1, 16, false).addDimension(200), new GenOre(Blocks.redstone_block, 7, 1, 32, false).addDimension(200).addYOffset(-1, 64), new GenOre(Blocks.lapis_block, 6, 1, 16, false).addDimension(200).addYOffset(-1, 64), new GenOre(TitanBlocks.netherite, 48, 50, 256, true).addDimension(-1) };
    }
    
    public void generate(final Random random, final int chunkX, final int chunkZ, final World world, final IChunkProvider chunkGenerator, final IChunkProvider chunkProvider) {
        world.theProfiler.startSection("genTitanStuffs");
        final int dimensionId = world.provider.dimensionId;
        if (dimensionId == 1 && (chunkX > 7 || chunkX < -7 || chunkZ > 7 || chunkZ < -7)) {
            this.generateOre(random, world, chunkX, chunkZ, Blocks.end_stone, Blocks.air, 12 + random.nextInt(12), 1 + random.nextInt(5), 64);
            if (random.nextInt(20) == 0) {
                this.generateOre(random, world, chunkX, chunkZ, Blocks.end_stone, Blocks.air, 64 + random.nextInt(64), 1 + random.nextInt(2), 32);
            }
            if (random.nextInt(200) == 0) {
                final Block[] ablock = new Block[65536];
                this.generateOre(random, world, chunkX, chunkZ, Blocks.end_stone, Blocks.air, 512, 1, 40);
                if (random.nextInt(2) == 0) {
                    new MapGenRavineNowhere().func_151539_a(world.getChunkProvider(), world, chunkX, chunkZ, ablock);
                }
            }
            this.generateOre(random, world, chunkX, chunkZ, Blocks.air, Blocks.end_stone, 32 + random.nextInt(32), 4 + random.nextInt(4), 64);
            new WorldGenSpikes(Blocks.end_stone).generate(world, random, chunkX, 56 + random.nextInt(10), chunkZ);
        }
        for (GenOre ore : this.ores) {
            this.generateOre(random, world, chunkX, chunkZ, dimensionId, ore);
        }
        switch (dimensionId) {
            case -1: {
                if (random.nextInt(3) == 0) {
                    this.generateOre(random, world, chunkX, chunkZ, TitanBlocks.demontium_ore[2], Blocks.netherrack, 9, 1, 32);
                }
                if (random.nextInt(8) == 0) {
                    this.generateOre(random, world, chunkX, chunkZ, TitanBlocks.withrenium_ore[2], Blocks.netherrack, 6, 1, 24);
                }
                if (random.nextInt(3) == 0) {
                    this.generateOre(random, world, chunkX, chunkZ, TitanBlocks.demontium_ore[5], TitanBlocks.netherite, 9, 1, 64);
                }
                if (random.nextInt(8) == 0) {
                    this.generateOre(random, world, chunkX, chunkZ, TitanBlocks.withrenium_ore[5], TitanBlocks.netherite, 6, 1, 32);
                    break;
                }
                break;
            }
            case 1: {
                if (random.nextInt(2) == 0) {
                    this.generateOre(random, world, chunkX, chunkZ, TitanBlocks.demontium_ore[1], Blocks.end_stone, 9, 1, 128);
                }
                if (random.nextInt(5) == 0) {
                    this.generateOre(random, world, chunkX, chunkZ, TitanBlocks.harcadium_ore[1], Blocks.end_stone, 8, 1, 128);
                }
                if (random.nextInt(10) == 0) {
                    this.generateOre(random, world, chunkX, chunkZ, TitanBlocks.titanus_ore[1], Blocks.end_stone, 6, 1, 128);
                }
                if (random.nextInt(15) == 0) {
                    this.generateOre(random, world, chunkX, chunkZ, TitanBlocks.void_ore[1], Blocks.end_stone, 5, 1, 128);
                    break;
                }
                break;
            }
            case 201: {
                if (random.nextInt(2) == 0) {
                    this.generateOre(random, world, chunkX, chunkZ, TitanBlocks.demontium_ore[3], Blocks.obsidian, 12, 1, 128);
                }
                if (random.nextInt(4) == 0) {
                    this.generateOre(random, world, chunkX, chunkZ, TitanBlocks.harcadium_ore[3], Blocks.obsidian, 9, 1, 128);
                }
                if (random.nextInt(6) == 0) {
                    this.generateOre(random, world, chunkX, chunkZ, TitanBlocks.titanus_ore[3], Blocks.obsidian, 8, 1, 128);
                }
                if (random.nextInt(10) == 0) {
                    this.generateOre(random, world, chunkX, chunkZ, TitanBlocks.void_ore[3], Blocks.obsidian, 6, 1, 128);
                    break;
                }
                break;
            }
            case 200: {
                if (random.nextInt(2) == 0) {
                    this.generateOre(random, world, chunkX, chunkZ, Blocks.bedrock, Blocks.air, 64, 1, 64);
                }
                this.generateOre(random, world, chunkX, chunkZ, TitanBlocks.bedrock_block, Blocks.bedrock, 32, 20, 256);
                this.generateOre(random, world, chunkX, chunkZ, TitanBlocks.corminium, Blocks.bedrock, 9, 10, 256);
                break;
            }
            default: {
                final int x = chunkX * 16 + random.nextInt(16);
                final int z = chunkZ * 16 + random.nextInt(16);
                Label_0968: {
                    if (random.nextFloat() <= 0.1f) {
                        switch (random.nextInt(5)) {
                            case 1: {
                                if (random.nextFloat() <= 0.06f) {
                                    new WorldGenSurvivalDome().generate(world, random, x, world.getTopSolidOrLiquidBlock(x, z), z);
                                    break Label_0968;
                                }
                            }
                            case 2: {
                                if (random.nextFloat() <= 0.02f) {
                                    new WorldGenMobhenge().generate(world, random, x, world.getTopSolidOrLiquidBlock(x, z), z);
                                    break Label_0968;
                                }
                                break;
                            }
                        }
                        new WorldGenBoulder().generate(world, random, x, world.getTopSolidOrLiquidBlock(x, z), z);
                    }
                }
                if (random.nextFloat() <= 0.001f) {
                    new WorldGenFloatingIsland().generate(world, random, x, (int)world.provider.getCloudHeight() - 24 + random.nextInt(96), z);
                }
                if (random.nextInt(5) == 0) {
                    this.generateOre(random, world, chunkX, chunkZ, TitanBlocks.demontium_ore[0], Blocks.stone, 9, 1, 24);
                }
                if (random.nextInt(10) == 0) {
                    this.generateOre(random, world, chunkX, chunkZ, TitanBlocks.harcadium_ore[0], Blocks.stone, 7, 1, 14);
                }
                if (random.nextInt(15) == 0) {
                    this.generateOre(random, world, chunkX, chunkZ, TitanBlocks.titanus_ore[0], Blocks.stone, 5, 1, 12);
                }
                if (random.nextInt(20) == 0) {
                    this.generateOre(random, world, chunkX, chunkZ, TitanBlocks.void_ore[0], Blocks.stone, 4, 1, 8);
                    break;
                }
                break;
            }
        }
        world.theProfiler.endSection();
    }
    
    private void generateOre(final Random random, final World world, final int chunkX, final int chunkZ, final int dimensionID, final GenOre gen) {
        if (gen != null && gen.isAllowed(dimensionID)) {
            switch (dimensionID) {
                case -1: {
                    this.generateOre(random, world, chunkX, chunkZ, gen.getOre(Blocks.netherrack), Blocks.netherrack, gen.veinSize, gen.veinsPerChunk, gen.getMaxY(dimensionID));
                    break;
                }
                case 1: {
                    this.generateOre(random, world, chunkX, chunkZ, gen.getOre(Blocks.end_stone), Blocks.end_stone, gen.veinSize, gen.veinsPerChunk, gen.getMaxY(dimensionID));
                    break;
                }
                case 200: {
                    this.generateOre(random, world, chunkX, chunkZ, gen.getOre(Blocks.bedrock), Blocks.bedrock, gen.veinSize, gen.veinsPerChunk, gen.getMaxY(dimensionID));
                    break;
                }
                case 201: {
                    this.generateOre(random, world, chunkX, chunkZ, gen.getOre(Blocks.obsidian), Blocks.obsidian, gen.veinSize, gen.veinsPerChunk, gen.getMaxY(dimensionID));
                    break;
                }
                default: {
                    this.generateOre(random, world, chunkX, chunkZ, gen.getOre(Blocks.stone), Blocks.stone, gen.veinSize, gen.veinsPerChunk, gen.getMaxY(dimensionID));
                    break;
                }
            }
        }
    }
    
    private void generateOre(final Random random, final World world, final int chunkX, final int chunkZ, final Block state, final Block generateIn, final int veinSize, final int veinsPerChunk, final int maxY) {
        if (state == null && generateIn == null) {
            TheTitans.warn("Failed to generate ore because state and generateIn was null");
            return;
        }
        if (state == null) {
            TheTitans.warn("Failed to generate ore in block " + generateIn.getUnlocalizedName().substring(5) + " because state was null");
            return;
        }
        if (generateIn == null) {
            TheTitans.warn("Failed to generate ore " + state.getUnlocalizedName().substring(5) + " because generateIn was null");
            return;
        }
        for (int vein = 0; vein < veinsPerChunk; ++vein) {
            final int randPosX = chunkX * 16 + random.nextInt(16);
            final int randPosY = random.nextInt(maxY);
            final int randPosZ = chunkZ * 16 + random.nextInt(16);
            final WorldGenVein gen = new WorldGenVein(state, veinSize, new Block[] { generateIn });
            gen.generate(world, random, randPosX, randPosY, randPosZ);
        }
    }
    
    private void generateStructure(final Random rand, final World world, final int chunkX, final int chunkZ, final int maxY, final float chance, final WorldGeneratorBase... gens) {
        if (gens.length == 0) {
            return;
        }
        Maths.updateRandom(rand);
        WorldGeneratorBase gen = null;
        final Maths.Vec3 vectors = new Maths.Vec3(chunkX * 16, 0, chunkZ * 16);
        for (int attempts = 0; attempts < 5; gen = null, ++attempts) {
            gen = gens[Maths.random(gens.length - 1)];
            if (Maths.chance(chance * 0.01f) && gen != null) {
                for (final Maths.Vec3 last : this.lastStructure.values()) {
                    if (vectors.distance(last) < gen.separation) {
                        return;
                    }
                }
                vectors.vecY = Math.min(world.getTopSolidOrLiquidBlock((int)vectors.vecX, (int)vectors.vecZ), maxY);
                gen.generate(world, rand, (int)vectors.vecX, (int)vectors.vecY, (int)vectors.vecZ);
                this.lastStructure.put(gen, vectors);
                break;
            }
        }
        Maths.updateRandom();
    }
    
    private static class GenOre
    {
        private final List<Block> ores;
        private final List<Integer> dimensionIDs;
        private final Map<Integer, Integer> maxYs;
        private final boolean isWhitelist;
        public final int veinSize;
        public final int veinsPerChunk;
        
        public GenOre(final Block ore, final int veinSize, final int veinsPerChunk, final int maxY, final boolean isWhitelist) {
            this.ores = new ArrayList<>();
            this.dimensionIDs = new ArrayList<>();
            this.maxYs = new HashMap<>();
            if (ore != null && TitanBlocks.exists(ore)) {
                this.ores.add(ore);
            }
            this.maxYs.put(0, maxY);
            this.veinSize = veinSize;
            this.veinsPerChunk = veinsPerChunk;
            this.isWhitelist = isWhitelist;
        }
        
        public GenOre(final Block[] ores, final int veinSize, final int veinsPerChunk, final int maxY, final boolean isWhitelist) {
            this.ores = new ArrayList<>();
            this.dimensionIDs = new ArrayList<>();
            this.maxYs = new HashMap<>();
            for (Block ore : ores) {
                if (ore != null && TitanBlocks.exists(ore)) {
                    this.ores.add(ore);
                }
            }
            this.maxYs.put(0, maxY);
            this.veinSize = veinSize;
            this.veinsPerChunk = veinsPerChunk;
            this.isWhitelist = isWhitelist;
        }
        
        public Block getOre(final Block base) {
            for (Block ore : this.ores) {
                if (ore != null && ore instanceof BlockNormalOre && ((BlockNormalOre) ore).baseBlock.equals(base)) {
                    return ore;
                }
            }
            return this.ores.isEmpty() ? null : this.ores.get(0);
        }
        
        public GenOre addYOffset(final int dimensionID, final int yOffset) {
            if (!this.maxYs.containsKey(dimensionID)) {
                this.maxYs.put(dimensionID, yOffset);
            }
            return this;
        }
        
        public GenOre addDimension(final int... dimensionIDs) {
            for (int dimensionID : dimensionIDs) {
                if (!this.dimensionIDs.contains(dimensionID)) {
                    this.dimensionIDs.add(dimensionID);
                }
            }
            return this;
        }
        
        public boolean isBlacklist() {
            return !this.isWhitelist;
        }
        
        public boolean isWhitelist() {
            return this.isWhitelist;
        }
        
        public int getMaxY(final int dimensionID) {
            if (this.maxYs.containsKey(dimensionID)) {
                return this.maxYs.get(dimensionID);
            }
            return this.maxYs.get(0);
        }
        
        public boolean isAllowed(final int dimensionID) {
            if (this.ores.size() <= 0) {
                return false;
            }
            if (this.isWhitelist) {
                return !this.dimensionIDs.isEmpty() && this.dimensionIDs.contains(dimensionID);
            }
            return this.dimensionIDs.isEmpty() || !this.dimensionIDs.contains(dimensionID);
        }
    }
}
