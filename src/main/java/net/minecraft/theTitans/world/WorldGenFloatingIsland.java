// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.world;

import net.minecraft.world.gen.feature.WorldGenDoublePlant;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.world.gen.feature.WorldGenTrees;
import net.minecraft.world.biome.BiomeGenSwamp;
import net.minecraft.block.BlockGrass;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.world.biome.BiomeGenJungle;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.biome.BiomeGenDesert;
import net.minecraft.world.biome.BiomeGenTaiga;
import java.util.Random;
import net.minecraft.world.World;

public class WorldGenFloatingIsland extends WorldGeneratorBase
{
    @Override
    public boolean generate(final World world, final Random rand, final int x, final int y, final int z) {
        if (!world.isRemote && world.isAirBlock(x, y, z) && y >= world.provider.getCloudHeight() - 24.0f && world.checkChunksExist(x, y, z, x, y, z)) {
            try {
                this.generate_r0(world, rand, x, y, z);
                return true;
            }
            catch (final Exception e) {
                return false;
            }
        }
        return false;
    }
    
    public boolean generate_r0(final World world, final Random rand, final int x, final int y, final int z) {
        final BiomeGenBase biomegenbase = world.getBiomeGenForCoords(x, z);
        int planktype = 0;
        if (biomegenbase instanceof BiomeGenTaiga) {
            planktype = 1;
        }
        if (biomegenbase instanceof BiomeGenDesert || biomegenbase == BiomeGenBase.birchForest || biomegenbase == BiomeGenBase.birchForestHills) {
            planktype = 2;
        }
        if (biomegenbase instanceof BiomeGenJungle) {
            planktype = 3;
        }
        final int size = rand.nextInt(8);
        final int area = 8 + size;
        for (int dx = -area; dx <= area; ++dx) {
            for (int dz = -area; dz <= area; ++dz) {
                world.setBlock(x + dx, y, z + dz, Blocks.grass, 0, 2);
                world.setBlock(x + dx, y - 1, z + dz, Blocks.dirt, 0, 2);
                if (world.getBlock(x + dx, y, z + dz) instanceof BlockGrass && rand.nextInt(30) == 0) {
                    new WorldGenTrees(true, 4 + rand.nextInt(2), planktype, planktype, biomegenbase instanceof BiomeGenSwamp).generate(world, rand, x + dx, y + 1, z + dz);
                    TheTitans.generateMobCage(world, (rand.nextInt(2) == 0) ? "Cow" : ((rand.nextInt(2) == 0) ? "Pig" : "Chicken"), x + dx, y, z + dz);
                }
                if (world.getBlock(x + dx, y, z + dz) instanceof BlockGrass && rand.nextInt(20) == 0) {
                    final WorldGenDoublePlant sunflowers = new WorldGenDoublePlant();
                    sunflowers.func_150548_a(rand.nextInt(5));
                    sunflowers.generate(world, rand, x + dx, y, z + dz);
                }
                if (world.getBlock(x + dx, y, z + dz) instanceof BlockGrass && rand.nextInt(15) == 0) {
                    ((BlockGrass)world.getBlock(x + dx, y, z + dz)).func_149853_b(world, rand, x + dx, y, z + dz);
                }
            }
        }
        for (int layer = 0; layer <= area - 2; ++layer) {
            for (int dx2 = -area + layer; dx2 <= area - layer; ++dx2) {
                for (int dz2 = -area + layer; dz2 <= area - layer; ++dz2) {
                    world.setBlock(x - dx2, y - 2 - layer, z - dz2, Blocks.stone, 0, 2);
                }
            }
        }
        return true;
    }
}
