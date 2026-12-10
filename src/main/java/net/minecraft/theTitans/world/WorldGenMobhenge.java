// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.world;

import net.minecraft.world.IBlockAccess;
import net.minecraft.block.material.Material;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.theTitans.TheTitans;
import java.util.Random;
import net.minecraft.world.World;

public class WorldGenMobhenge extends WorldGeneratorBase
{
    @Override
    public boolean generate(final World world, final Random rand, final int x, final int y, final int z) {
        if (!world.isRemote && !world.getBlock(x, y, z).isOpaqueCube() && !world.getBlock(x, y, z).getMaterial().isLiquid() && world.getBlock(x, y - 1, z).isOpaqueCube() && world.checkChunksExist(x, y, z, x, y, z)) {
            try {
                this.generate_r0(world, rand, x, y, z);
                TheTitans.debug("Mobhenge at " + x + ", " + y + ", " + z);
                return true;
            }
            catch (final Exception e) {
                TheTitans.debug("Failed to generate Mobhenge at " + x + ", " + y + ", " + z);
                return false;
            }
        }
        return false;
    }
    
    public boolean generate_r0(final World world, final Random rand, final int x, final int y, final int z) {
        String mob = "thetitans.ZombieMinion";
        switch (rand.nextInt(8)) {
            case 1: {
                mob = "thetitans.SkeletonMinion";
                break;
            }
            case 2: {
                mob = "thetitans.SpiderMinion";
                break;
            }
            case 3: {
                mob = "thetitans.CaveSpiderMinion";
                break;
            }
            case 4: {
                mob = "thetitans.CreeperMinion";
                break;
            }
            case 5: {
                mob = "thetitans.ZombieMinion";
                break;
            }
            case 6: {
                mob = "thetitans.EndermanMinion";
                break;
            }
            case 7: {
                mob = "thetitans.PigZombieMinion";
                break;
            }
            default: {
                mob = "thetitans.SilverfishMinion";
                break;
            }
        }
        this.genColumn(world, rand, x + 4, world.getTopSolidOrLiquidBlock(x + 4, z), z, 4, true, false, mob);
        this.genColumn(world, rand, x - 4, world.getTopSolidOrLiquidBlock(x - 4, z), z, 4, true, false, mob);
        this.genColumn(world, rand, x, world.getTopSolidOrLiquidBlock(x, z + 4), z + 4, 3, false, false, mob);
        this.genColumn(world, rand, x, world.getTopSolidOrLiquidBlock(x, z - 4), z - 4, 3, false, false, mob);
        this.genColumn(world, rand, x + 4, world.getTopSolidOrLiquidBlock(x + 4, z + 7), z + 7, 2, false, true, mob);
        this.genColumn(world, rand, x + 4, world.getTopSolidOrLiquidBlock(x + 4, z - 7), z - 7, 2, false, true, mob);
        this.genColumn(world, rand, x - 4, world.getTopSolidOrLiquidBlock(x - 4, z + 7), z + 7, 2, false, true, mob);
        this.genColumn(world, rand, x - 4, world.getTopSolidOrLiquidBlock(x - 4, z - 7), z - 7, 2, false, true, mob);
        this.genColumn(world, rand, x + 7, world.getTopSolidOrLiquidBlock(x + 7, z + 4), z + 4, 2, true, true, mob);
        this.genColumn(world, rand, x + 7, world.getTopSolidOrLiquidBlock(x + 7, z - 4), z - 4, 2, true, true, mob);
        this.genColumn(world, rand, x - 7, world.getTopSolidOrLiquidBlock(x - 7, z + 4), z + 4, 2, true, true, mob);
        this.genColumn(world, rand, x - 7, world.getTopSolidOrLiquidBlock(x - 7, z - 4), z - 4, 2, true, true, mob);
        this.genColumn(world, rand, x + 8, world.getTopSolidOrLiquidBlock(x + 8, z), z, 2, true, true, mob);
        this.genColumn(world, rand, x - 8, world.getTopSolidOrLiquidBlock(x - 8, z), z, 2, true, true, mob);
        this.genColumn(world, rand, x, world.getTopSolidOrLiquidBlock(x, z + 8), z + 8, 2, false, true, mob);
        this.genColumn(world, rand, x, world.getTopSolidOrLiquidBlock(x, z - 8), z - 8, 2, false, true, mob);
        Block block = Blocks.cobblestone;
        if (mob.equals("thetitans.SilverfishMinion")) {
            block = Blocks.monster_egg;
        }
        if (mob.equals("thetitans.PigZombieMinion")) {
            block = Blocks.quartz_block;
        }
        if (mob.equals("thetitans.EndermanMinion")) {
            block = Blocks.stonebrick;
        }
        world.setBlock(x + 12, world.getTopSolidOrLiquidBlock(x + 12, z), z, block, (block == Blocks.monster_egg) ? 1 : 0, 2);
        world.setBlock(x - 12, world.getTopSolidOrLiquidBlock(x - 12, z), z, block, (block == Blocks.monster_egg) ? 1 : 0, 2);
        world.setBlock(x, world.getTopSolidOrLiquidBlock(x, z + 12), z + 12, block, (block == Blocks.monster_egg) ? 1 : 0, 2);
        world.setBlock(x, world.getTopSolidOrLiquidBlock(x, z - 12), z - 12, block, (block == Blocks.monster_egg) ? 1 : 0, 2);
        world.setBlock(x + 11, world.getTopSolidOrLiquidBlock(x + 11, z + 5), z + 5, block, (block == Blocks.monster_egg) ? 1 : 0, 2);
        world.setBlock(x + 9, world.getTopSolidOrLiquidBlock(x + 9, z + 9), z + 9, block, (block == Blocks.monster_egg) ? 1 : 0, 2);
        world.setBlock(x + 5, world.getTopSolidOrLiquidBlock(x + 5, z + 11), z + 11, block, (block == Blocks.monster_egg) ? 1 : 0, 2);
        world.setBlock(x - 11, world.getTopSolidOrLiquidBlock(x - 11, z + 5), z + 5, block, (block == Blocks.monster_egg) ? 1 : 0, 2);
        world.setBlock(x - 9, world.getTopSolidOrLiquidBlock(x - 9, z + 9), z + 9, block, (block == Blocks.monster_egg) ? 1 : 0, 2);
        world.setBlock(x - 5, world.getTopSolidOrLiquidBlock(x - 5, z + 11), z + 11, block, (block == Blocks.monster_egg) ? 1 : 0, 2);
        world.setBlock(x - 11, world.getTopSolidOrLiquidBlock(x - 11, z - 5), z - 5, block, (block == Blocks.monster_egg) ? 1 : 0, 2);
        world.setBlock(x - 9, world.getTopSolidOrLiquidBlock(x - 9, z - 9), z - 9, block, (block == Blocks.monster_egg) ? 1 : 0, 2);
        world.setBlock(x - 5, world.getTopSolidOrLiquidBlock(x - 5, z - 11), z - 11, block, (block == Blocks.monster_egg) ? 1 : 0, 2);
        world.setBlock(x + 11, world.getTopSolidOrLiquidBlock(x + 11, z - 5), z - 5, block, (block == Blocks.monster_egg) ? 1 : 0, 2);
        world.setBlock(x + 9, world.getTopSolidOrLiquidBlock(x + 9, z - 9), z - 9, block, (block == Blocks.monster_egg) ? 1 : 0, 2);
        world.setBlock(x + 5, world.getTopSolidOrLiquidBlock(x + 5, z - 11), z - 11, block, (block == Blocks.monster_egg) ? 1 : 0, 2);
        for (int dy = 1; dy <= 10; ++dy) {
            world.setBlock(x, world.getTopSolidOrLiquidBlock(x, z - (12 + dy * 6)), z - (12 + dy * 6), block, (block == Blocks.monster_egg) ? 1 : 0, 2);
            world.setBlock(x, world.getTopSolidOrLiquidBlock(x, z + (12 + dy * 6)), z + (12 + dy * 6), block, (block == Blocks.monster_egg) ? 1 : 0, 2);
        }
        TheTitans.generateChest(world, "dungeonChest", x, world.getTopSolidOrLiquidBlock(x, z - 3), z - 3, 0);
        TheTitans.generateChest(world, "dungeonChest", x, world.getTopSolidOrLiquidBlock(x, z + 3), z + 3, 2);
        TheTitans.generateChest(world, "dungeonChest", x + 3, world.getTopSolidOrLiquidBlock(x + 3, z), z, 4);
        TheTitans.generateChest(world, "dungeonChest", x - 3, world.getTopSolidOrLiquidBlock(x - 3, z), z, 5);
        return true;
    }
    
    public void genColumn(final World world, final Random rand, final int x, final int y, final int z, final int height, final boolean direction, final boolean topslabs, final String mob) {
        Block block = Blocks.cobblestone;
        if (mob.equals("thetitans.SilverfishMinion")) {
            block = Blocks.monster_egg;
        }
        if (mob.equals("thetitans.PigZombieMinion")) {
            block = Blocks.quartz_block;
        }
        if (mob.equals("thetitans.EndermanMinion")) {
            block = Blocks.stonebrick;
        }
        int slab = 3;
        if (mob.equals("thetitans.EndermanMinion")) {
            slab = 5;
        }
        if (mob.equals("thetitans.PigZombieMinion")) {
            slab = 7;
        }
        if (direction) {
            TheTitans.generateMobCage(world, mob, x, world.getTopSolidOrLiquidBlock(x, z + (topslabs ? 1 : 2)) - 1, z + (topslabs ? 1 : 2));
            TheTitans.generateMobCage(world, mob, x, world.getTopSolidOrLiquidBlock(x, z - (topslabs ? 1 : 2)) - 1, z - (topslabs ? 1 : 2));
            for (int dy = 1; dy <= 100; ++dy) {
                if (world.getBlock(x, y - dy, z + (topslabs ? 1 : 2)) != Blocks.mob_spawner && !world.getBlock(x, y - dy, z + (topslabs ? 1 : 2)).isOpaqueCube()) {
                    world.setBlock(x, y - dy, z + (topslabs ? 1 : 2), block, (block == Blocks.monster_egg) ? 1 : 0, 2);
                }
                if (world.getBlock(x, y - dy, z - (topslabs ? 1 : 2)) != Blocks.mob_spawner && !world.getBlock(x, y - dy, z - (topslabs ? 1 : 2)).isOpaqueCube()) {
                    world.setBlock(x, y - dy, z - (topslabs ? 1 : 2), block, (block == Blocks.monster_egg) ? 1 : 0, 2);
                }
                if (world.getBlock(x, y - dy, z - (topslabs ? 1 : 2)).isOpaqueCube() && world.getBlock(x, y - dy, z + (topslabs ? 1 : 2)).isOpaqueCube()) {
                    break;
                }
            }
            for (int dy = 0; dy <= height; ++dy) {
                world.setBlock(x, y + dy, z + (topslabs ? 1 : 2), block, (block == Blocks.monster_egg) ? 1 : 0, 2);
                world.setBlock(x, y + dy, z - (topslabs ? 1 : 2), block, (block == Blocks.monster_egg) ? 1 : 0, 2);
            }
            for (int dy = -(height / 2 + (topslabs ? 0 : 1)); dy <= height / 2 + (topslabs ? 0 : 1); ++dy) {
                world.setBlock(x, y + 1 + height, z + dy, topslabs ? Blocks.stone_slab : block, topslabs ? slab : ((block == Blocks.monster_egg) ? 1 : 0), 2);
            }
        }
        else {
            TheTitans.generateMobCage(world, mob, x + (topslabs ? 1 : 2), world.getTopSolidOrLiquidBlock(x + (topslabs ? 1 : 2), z) - 1, z);
            TheTitans.generateMobCage(world, mob, x - (topslabs ? 1 : 2), world.getTopSolidOrLiquidBlock(x - (topslabs ? 1 : 2), z) - 1, z);
            for (int dy = 1; dy <= 100; ++dy) {
                if (world.getBlock(x + (topslabs ? 1 : 2), y - dy, z) != Blocks.mob_spawner && !world.getBlock(x + (topslabs ? 1 : 2), y - dy, z).isOpaqueCube()) {
                    world.setBlock(x + (topslabs ? 1 : 2), y - dy, z, block, (block == Blocks.monster_egg) ? 1 : 0, 2);
                }
                if (world.getBlock(x - (topslabs ? 1 : 2), y - dy, z) != Blocks.mob_spawner && !world.getBlock(x - (topslabs ? 1 : 2), y - dy, z).isOpaqueCube()) {
                    world.setBlock(x - (topslabs ? 1 : 2), y - dy, z, block, (block == Blocks.monster_egg) ? 1 : 0, 2);
                }
                if (world.getBlock(x + (topslabs ? 1 : 2), y - dy, z).isOpaqueCube() && world.getBlock(x - (topslabs ? 1 : 2), y - dy, z).isOpaqueCube()) {
                    break;
                }
            }
            for (int dy = 0; dy <= height; ++dy) {
                world.setBlock(x + (topslabs ? 1 : 2), y + dy, z, block, (block == Blocks.monster_egg) ? 1 : 0, 2);
                world.setBlock(x - (topslabs ? 1 : 2), y + dy, z, block, (block == Blocks.monster_egg) ? 1 : 0, 2);
            }
            for (int dy = -(height / 2 + (topslabs ? 0 : 1)); dy <= height / 2 + (topslabs ? 0 : 1); ++dy) {
                world.setBlock(x + dy, y + 1 + height, z, topslabs ? Blocks.stone_slab : block, topslabs ? slab : ((block == Blocks.monster_egg) ? 1 : 0), 2);
            }
        }
    }
    
    public int getTopBlock(final World world, final int x, final int z) {
        return -1;
    }
}
