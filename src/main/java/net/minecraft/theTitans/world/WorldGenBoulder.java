// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.world;

import net.minecraft.block.Block;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.world.biome.BiomeGenHills;
import net.minecraft.world.biome.BiomeGenMesa;
import net.minecraft.world.biome.BiomeGenDesert;
import net.minecraft.world.biome.BiomeGenTaiga;
import net.minecraft.init.Blocks;
import java.util.Random;
import net.minecraft.world.World;

public class WorldGenBoulder extends WorldGeneratorBase
{
    @Override
    public boolean generate(final World world, final Random rand, final int x, final int y, final int z) {
        if (!world.isRemote && !world.getBlock(x, y, z).isOpaqueCube() && !world.getBlock(x + 1, y, z).isOpaqueCube() && !world.getBlock(x - 1, y, z).isOpaqueCube() && !world.getBlock(x, y, z + 1).isOpaqueCube() && !world.getBlock(x, y, z - 1).isOpaqueCube() && world.getBlock(x, y - 1, z).isOpaqueCube() && world.getBlock(x + 1, y - 1, z).isOpaqueCube() && world.getBlock(x - 1, y - 1, z).isOpaqueCube() && world.getBlock(x, y - 1, z + 1).isOpaqueCube() && world.getBlock(x, y - 1, z - 1).isOpaqueCube() && world.checkChunksExist(x, y, z, x, y, z)) {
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
        Block rock = Blocks.cobblestone;
        if (biomegenbase instanceof BiomeGenTaiga) {
            rock = Blocks.mossy_cobblestone;
        }
        if (biomegenbase instanceof BiomeGenDesert) {
            rock = Blocks.sandstone;
        }
        if (biomegenbase instanceof BiomeGenMesa) {
            rock = Blocks.hardened_clay;
        }
        if (biomegenbase instanceof BiomeGenHills) {
            rock = Blocks.stone;
        }
        if (rand.nextInt(15) == 0 && biomegenbase instanceof BiomeGenHills) {
            rock = Blocks.monster_egg;
        }
        for (int dx = -1; dx <= 1; ++dx) {
            for (int dz = -1; dz <= 1; ++dz) {
                for (int dy = -1; dy <= 1; ++dy) {
                    world.setBlock(x + dx, y + dy, z + dz, rock, 0, 2);
                }
            }
        }
        if (rand.nextInt(2) == 0) {
            for (int dx = -1; dx <= 1; ++dx) {
                for (int dy2 = -1; dy2 <= 1; ++dy2) {
                    world.setBlock(x + dx, y + dy2, z + 2, rock, 0, 2);
                    world.setBlock(x + dx, y + dy2, z - 2, rock, 0, 2);
                    world.setBlock(x + 2, y + dy2, z + dx, rock, 0, 2);
                    world.setBlock(x - 2, y + dy2, z + dx, rock, 0, 2);
                }
                for (int dz = -1; dz <= 1; ++dz) {
                    world.setBlock(x + dx, y + 2, z + dz, rock, 0, 2);
                    world.setBlock(x + dx, y - 2, z + dz, rock, 0, 2);
                }
            }
            TheTitans.generateMobCage(world, (rock == Blocks.monster_egg) ? "Silverfish" : "Zombie", x, y, z);
        }
        return true;
    }
}
