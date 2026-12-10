// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.world;

import net.minecraft.entity.Entity;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.init.Blocks;
import net.minecraft.world.biome.BiomeGenMesa;
import net.minecraft.world.biome.BiomeGenSavanna;
import net.minecraft.world.biome.BiomeGenJungle;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.biome.BiomeGenDesert;
import net.minecraft.world.biome.BiomeGenTaiga;
import net.minecraft.theTitans.TheTitans;
import java.util.Random;
import net.minecraft.world.World;

public class WorldGenSurvivalDome extends WorldGeneratorBase
{
    @Override
    public boolean generate(final World world, final Random rand, final int x, final int y, final int z) {
        if (!world.isRemote && !world.getBlock(x, y, z).isOpaqueCube() && !world.getBlock(x, y, z).getMaterial().isLiquid() && world.getBlock(x, y - 1, z).isOpaqueCube() && world.checkChunksExist(x, y, z, x, y, z)) {
            try {
                this.generate_r0(world, rand, x, y, z);
                TheTitans.debug("Suvival House at " + x + ", " + y + ", " + z);
                return true;
            }
            catch (final Exception e) {
                TheTitans.debug("Failed to generate Survival House at " + x + ", " + y + ", " + z);
                return false;
            }
        }
        return false;
    }
    
    public boolean generate_r0(final World world, final Random rand, final int x, final int y, final int z) {
        final BiomeGenBase biomegenbase = world.getBiomeGenForCoords(x, z);
        final boolean hasbricks = rand.nextInt(3) == 0;
        final boolean longabandoned = rand.nextInt(3) == 0;
        final boolean verylongabandoned = longabandoned && rand.nextInt(3) == 0;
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
        if (biomegenbase instanceof BiomeGenSavanna || biomegenbase instanceof BiomeGenMesa) {
            planktype = 4;
        }
        if (biomegenbase == BiomeGenBase.roofedForest) {
            planktype = 5;
        }
        if (hasbricks) {
            planktype = 0;
        }
        for (int dx = -4; dx <= 4; ++dx) {
            for (int dz = -4; dz <= 4; ++dz) {
                for (int dy = -1; dy <= 4; ++dy) {
                    if (dy == -1 || dy == 4 || dx >= 4 || dx <= -4 || dz >= 4 || dz <= -4) {
                        if (dy == 1) {
                            world.setBlock(x + dx, y + dy, z + dz, (rand.nextInt(15) == 0 && longabandoned) ? Blocks.air : Blocks.glass, 0, 2);
                            if ((dx == 4 && dz == 4) || (dx == -4 && dz == 4) || (dx == -4 && dz == -4) || (dx == 4 && dz == -4)) {
                                world.setBlock(x + dx, y + dy, z + dz, hasbricks ? Blocks.brick_block : Blocks.planks, planktype, 2);
                            }
                            if (dx == 4 && dz == 0 || dx == -4 && dz == 0 || dx == 0 && dz == -4 || dx == 0) {
                                world.setBlock(x + dx, y + dy, z + dz, hasbricks ? Blocks.brick_block : Blocks.planks, planktype, 2);
                            }
                        }
                        else {
                            world.setBlock(x + dx, y + dy, z + dz, hasbricks ? Blocks.brick_block : Blocks.planks, planktype, 2);
                            if (verylongabandoned && dy >= 2 && (rand.nextInt(6 - dy) == 0 || dy == 4)) {
                                world.setBlock(x + dx, y + dy, z + dz, Blocks.air, 0, 2);
                            }
                        }
                    }
                    else {
                        world.setBlock(x + dx, y + dy, z + dz, Blocks.air, 0, 2);
                        if (rand.nextInt(5) == 0 && dy > 2 && (world.getBlock(x + dx, y + 1 + dy, z + dz).isOpaqueCube() || world.getBlock(x + 1 + dx, y + dy, z + dz).isOpaqueCube() || world.getBlock(x - 1 + dx, y + dy, z + dz).isOpaqueCube() || world.getBlock(x + dx, y + dy, z + 1 + dz).isOpaqueCube() || world.getBlock(x + dx, y + dy, z - 1 + dz).isOpaqueCube() || world.getBlock(x + dx, y + 1 + dy, z + dz) == Blocks.web || world.getBlock(x + 1 + dx, y + dy, z + dz) == Blocks.web || world.getBlock(x - 1 + dx, y + dy, z + dz) == Blocks.web || world.getBlock(x + dx, y + dy, z + 1 + dz) == Blocks.web || world.getBlock(x + dx, y + dy, z - 1 + dz) == Blocks.web) && (longabandoned || verylongabandoned)) {
                            world.setBlock(x + dx, y + dy, z + dz, Blocks.web, 0, 2);
                        }
                    }
                }
            }
        }
        for (int dx = -4; dx <= 4; ++dx) {
            for (int dz = -4; dz <= 4; ++dz) {
                for (int dy = 2; dy <= 12; ++dy) {
                    if (world.getBlock(x + dx, y - dy, z + dz) != Blocks.mob_spawner && !world.getBlock(x + dx, y - dy, z + dz).isOpaqueCube()) {
                        world.setBlock(x + dx, y - dy, z + dz, (biomegenbase instanceof BiomeGenDesert) ? Blocks.sandstone : Blocks.dirt, 0, 3);
                    }
                }
            }
        }
        TheTitans.generateChest(world, "dungeonChest", x - 3, y, z + 3, 2);
        TheTitans.generateChest(world, "villageBlacksmith", x - 2, y, z + 3, 2);
        world.setBlock(x - 1, y, z + 3, Blocks.crafting_table, 0, 2);
        world.setBlock(x - 1, y + 1, z + 3, Blocks.brewing_stand, 0, 2);
        TheTitans.generateFurnace(world, x, y, z + 3, 2);
        world.setBlock(x + 1, y, z + 3, Blocks.anvil, 0, 2);
        TheTitans.generateChest(world, "strongholdLibrary", x + 2, y, z + 3, 2);
        TheTitans.generateChest(world, "bonusChest", x + 3, y, z + 3, 2);
        if (longabandoned || verylongabandoned) {
            TheTitans.generateMobCage(world, (rand.nextInt(2) == 0) ? "Skeleton" : "Zombie", x - 1, y - 1, z + 3);
            TheTitans.generateMobCage(world, (rand.nextInt(2) == 0) ? "CaveSpider" : "Spider", x, y - 1, z + 3);
            if (!verylongabandoned) {
                TheTitans.generateMobCage(world, "Bat", x, y + 3, z);
            }
            switch (rand.nextInt(3)) {
                case 1: {
                    world.setBlock(x + 4, y, z, Blocks.air, 0, 2);
                    world.setBlock(x + 4, y + 1, z, Blocks.air, 0, 2);
                    break;
                }
                case 2: {
                    world.setBlock(x, y, z - 4, Blocks.air, 0, 2);
                    world.setBlock(x, y + 1, z - 4, Blocks.air, 0, 2);
                    break;
                }
                default: {
                    world.setBlock(x - 4, y, z, Blocks.air, 0, 2);
                    world.setBlock(x - 4, y + 1, z, Blocks.air, 0, 2);
                    break;
                }
            }
        }
        else {
            world.setBlock(x, y + 3, z, Blocks.glowstone, 0, 2);
            world.notifyBlockChange(x, y + 3, z, Blocks.glowstone);
            switch (rand.nextInt(3)) {
                case 1: {
                    TheTitans.generateDoor(world, Blocks.wooden_door, x + 4, y, z, 2);
                    for (int dy2 = 0; dy2 <= 4; ++dy2) {
                        world.setBlock(x + 5, y + dy2, z, Blocks.air, 0, 2);
                    }
                    for (int dy2 = 1; dy2 <= 4; ++dy2) {
                        world.setBlock(x + 5, y + dy2, z + 1, Blocks.air, 0, 2);
                        world.setBlock(x + 5, y + dy2, z - 1, Blocks.air, 0, 2);
                    }
                    for (int dy2 = 2; dy2 <= 4; ++dy2) {
                        world.setBlock(x + 5, y + dy2, z + 2, Blocks.air, 0, 2);
                        world.setBlock(x + 5, y + dy2, z - 2, Blocks.air, 0, 2);
                    }
                    for (int dy2 = 3; dy2 <= 4; ++dy2) {
                        world.setBlock(x + 5, y + dy2, z + 3, Blocks.air, 0, 2);
                        world.setBlock(x + 5, y + dy2, z - 3, Blocks.air, 0, 2);
                    }
                    break;
                }
                case 2: {
                    TheTitans.generateDoor(world, Blocks.wooden_door, x, y, z - 4, 1);
                    for (int dy2 = 0; dy2 <= 4; ++dy2) {
                        world.setBlock(x, y + dy2, z - 5, Blocks.air, 0, 2);
                    }
                    for (int dy2 = 1; dy2 <= 4; ++dy2) {
                        world.setBlock(x + 1, y + dy2, z - 5, Blocks.air, 0, 2);
                        world.setBlock(x - 1, y + dy2, z - 5, Blocks.air, 0, 2);
                    }
                    for (int dy2 = 2; dy2 <= 4; ++dy2) {
                        world.setBlock(x + 2, y + dy2, z - 5, Blocks.air, 0, 2);
                        world.setBlock(x - 2, y + dy2, z - 5, Blocks.air, 0, 2);
                    }
                    for (int dy2 = 3; dy2 <= 4; ++dy2) {
                        world.setBlock(x + 3, y + dy2, z - 5, Blocks.air, 0, 2);
                        world.setBlock(x - 3, y + dy2, z - 5, Blocks.air, 0, 2);
                    }
                    break;
                }
                default: {
                    TheTitans.generateDoor(world, Blocks.wooden_door, x - 4, y, z, 0);
                    for (int dy2 = 0; dy2 <= 4; ++dy2) {
                        world.setBlock(x - 5, y + dy2, z, Blocks.air, 0, 2);
                    }
                    for (int dy2 = 1; dy2 <= 4; ++dy2) {
                        world.setBlock(x - 5, y + dy2, z + 1, Blocks.air, 0, 2);
                        world.setBlock(x - 5, y + dy2, z - 1, Blocks.air, 0, 2);
                    }
                    for (int dy2 = 2; dy2 <= 4; ++dy2) {
                        world.setBlock(x - 5, y + dy2, z + 2, Blocks.air, 0, 2);
                        world.setBlock(x - 5, y + dy2, z - 2, Blocks.air, 0, 2);
                    }
                    for (int dy2 = 3; dy2 <= 4; ++dy2) {
                        world.setBlock(x - 5, y + dy2, z + 3, Blocks.air, 0, 2);
                        world.setBlock(x - 5, y + dy2, z - 3, Blocks.air, 0, 2);
                    }
                    break;
                }
            }
            if (rand.nextInt(2) == 0) {
                final EntityVillager inhabitant = new EntityVillager(world);
                inhabitant.setLocationAndAngles(x, y, z, 0.0f, 0.0f);
                inhabitant.setProfession(2);
                inhabitant.func_110163_bv();
                inhabitant.setCustomNameTag("Lone Cleric");
                if (rand.nextInt(2) == 0) {
                    final EntityIronGolem protector = new EntityIronGolem(world);
                    protector.setLocationAndAngles(x, y, z, 0.0f, 0.0f);
                    protector.func_110163_bv();
                    world.spawnEntityInWorld(protector);
                    TheTitans.debug(protector.getCommandSenderName() + " at " + x + ", " + y + ", " + z);
                }
                world.spawnEntityInWorld(inhabitant);
                TheTitans.debug(inhabitant.getCommandSenderName() + " at " + x + ", " + y + ", " + z);
            }
        }
        return true;
    }
}
