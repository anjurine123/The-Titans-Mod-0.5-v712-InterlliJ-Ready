// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.world;

import net.minecraft.block.material.Material;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraft.inventory.IInventory;
import net.minecraft.util.WeightedRandomChestContent;
import net.minecraftforge.common.ChestGenHooks;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

public class WorldGenNowhereDungeon extends WorldGenerator
{
    public boolean generate(final World p_76484_1_, final Random p_76484_2_, final int p_76484_3_, final int p_76484_4_, final int p_76484_5_) {
        final byte b0 = 6;
        final int l = 6;
        final int i1 = 6;
        int j1 = 0;
        for (int k1 = p_76484_3_ - l - 1; k1 <= p_76484_3_ + l + 1; ++k1) {
            for (int l2 = p_76484_4_ - 1; l2 <= p_76484_4_ + b0 + 1; ++l2) {
                for (int i2 = p_76484_5_ - i1 - 1; i2 <= p_76484_5_ + i1 + 1; ++i2) {
                    final Material material = p_76484_1_.getBlock(k1, l2, i2).getMaterial();
                    if (l2 == p_76484_4_ - 1 && !material.isSolid()) {
                        return false;
                    }
                    if (l2 == p_76484_4_ + b0 + 1 && !material.isSolid()) {
                        return false;
                    }
                    if ((k1 == p_76484_3_ - l - 1 || k1 == p_76484_3_ + l + 1 || i2 == p_76484_5_ - i1 - 1 || i2 == p_76484_5_ + i1 + 1) && l2 == p_76484_4_ && p_76484_1_.isAirBlock(k1, l2, i2) && p_76484_1_.isAirBlock(k1, l2 + 1, i2)) {
                        ++j1;
                    }
                }
            }
        }
        if (j1 >= 1 && j1 <= 5) {
            for (int k1 = p_76484_3_ - l - 1; k1 <= p_76484_3_ + l + 1; ++k1) {
                for (int l2 = p_76484_4_ + b0; l2 >= p_76484_4_ - 1; --l2) {
                    for (int i2 = p_76484_5_ - i1 - 1; i2 <= p_76484_5_ + i1 + 1; ++i2) {
                        if (k1 != p_76484_3_ - l - 1 && l2 != p_76484_4_ - 1 && i2 != p_76484_5_ - i1 - 1 && k1 != p_76484_3_ + l + 1 && l2 != p_76484_4_ + b0 + 1 && i2 != p_76484_5_ + i1 + 1) {
                            p_76484_1_.setBlockToAir(k1, l2, i2);
                        }
                        else if (l2 >= 0 && !p_76484_1_.getBlock(k1, l2 - 1, i2).getMaterial().isSolid()) {
                            p_76484_1_.setBlockToAir(k1, l2, i2);
                        }
                        else if (p_76484_1_.getBlock(k1, l2, i2).getMaterial().isSolid()) {
                            p_76484_1_.setBlock(k1, l2, i2, Blocks.obsidian, 0, 2);
                        }
                    }
                }
            }
            for (int k1 = 0; k1 < 2; ++k1) {
                for (int l2 = 0; l2 < 3; ++l2) {
                    final int i2 = p_76484_3_ + p_76484_2_.nextInt(l * 2 + 1) - l;
                    final int j2 = p_76484_5_ + p_76484_2_.nextInt(i1 * 2 + 1) - i1;
                    if (p_76484_1_.isAirBlock(i2, p_76484_4_, j2)) {
                        int k2 = 0;
                        if (p_76484_1_.getBlock(i2 - 1, p_76484_4_, j2).getMaterial().isSolid()) {
                            ++k2;
                        }
                        if (p_76484_1_.getBlock(i2 + 1, p_76484_4_, j2).getMaterial().isSolid()) {
                            ++k2;
                        }
                        if (p_76484_1_.getBlock(i2, p_76484_4_, j2 - 1).getMaterial().isSolid()) {
                            ++k2;
                        }
                        if (p_76484_1_.getBlock(i2, p_76484_4_, j2 + 1).getMaterial().isSolid()) {
                            ++k2;
                        }
                        if (p_76484_1_.getBlock(i2 - 1, p_76484_4_, j2 - 1).getMaterial().isSolid()) {
                            ++k2;
                        }
                        if (p_76484_1_.getBlock(i2 + 1, p_76484_4_, j2 - 1).getMaterial().isSolid()) {
                            ++k2;
                        }
                        if (p_76484_1_.getBlock(i2 - 1, p_76484_4_, j2 - 1).getMaterial().isSolid()) {
                            ++k2;
                        }
                        if (p_76484_1_.getBlock(i2 - 1, p_76484_4_, j2 + 1).getMaterial().isSolid()) {
                            ++k2;
                        }
                        if (p_76484_1_.getBlock(i2 - 1, p_76484_4_, j2 + 1).getMaterial().isSolid()) {
                            ++k2;
                        }
                        if (p_76484_1_.getBlock(i2 + 1, p_76484_4_, j2 + 1).getMaterial().isSolid()) {
                            ++k2;
                        }
                        if (p_76484_1_.getBlock(i2 + 1, p_76484_4_, j2 - 1).getMaterial().isSolid()) {
                            ++k2;
                        }
                        if (p_76484_1_.getBlock(i2 + 1, p_76484_4_, j2 + 1).getMaterial().isSolid()) {
                            ++k2;
                        }
                        if (k2 == 1) {
                            p_76484_1_.setBlock(i2, p_76484_4_, j2, Blocks.chest, 0, 2);
                            final TileEntityChest tileentitychest = (TileEntityChest)p_76484_1_.getTileEntity(i2, p_76484_4_, j2);
                            if (tileentitychest != null) {
                                WeightedRandomChestContent.generateChestContents(p_76484_2_, ChestGenHooks.getItems("pyramidDesertyChest", p_76484_2_), tileentitychest, ChestGenHooks.getCount("pyramidDesertyChest", p_76484_2_));
                                break;
                            }
                            break;
                        }
                    }
                }
            }
            p_76484_1_.setBlock(p_76484_3_, p_76484_4_, p_76484_5_, Blocks.mob_spawner, 0, 2);
            final TileEntityMobSpawner tileentitymobspawner = (TileEntityMobSpawner)p_76484_1_.getTileEntity(p_76484_3_, p_76484_4_, p_76484_5_);
            if (tileentitymobspawner != null) {
                tileentitymobspawner.func_145881_a().setEntityName("Enderman");
            }
            else {
                System.err.println("Failed to fetch mob spawner entity at (" + p_76484_3_ + ", " + p_76484_4_ + ", " + p_76484_5_ + ")");
            }
            p_76484_1_.setBlock(p_76484_3_, p_76484_4_ + 1, p_76484_5_, Blocks.mob_spawner, 0, 2);
            final TileEntityMobSpawner tileentitymobspawner2 = (TileEntityMobSpawner)p_76484_1_.getTileEntity(p_76484_3_, p_76484_4_ + 1, p_76484_5_);
            if (tileentitymobspawner2 != null) {
                tileentitymobspawner2.func_145881_a().setEntityName("Enderman");
            }
            else {
                System.err.println("Failed to fetch mob spawner entity at (" + p_76484_3_ + ", " + p_76484_4_ + 1 + ", " + p_76484_5_ + ")");
            }
            p_76484_1_.setBlock(p_76484_3_, p_76484_4_ + 2, p_76484_5_, Blocks.mob_spawner, 0, 2);
            final TileEntityMobSpawner tileentitymobspawner3 = (TileEntityMobSpawner)p_76484_1_.getTileEntity(p_76484_3_, p_76484_4_ + 2, p_76484_5_);
            if (tileentitymobspawner3 != null) {
                tileentitymobspawner3.func_145881_a().setEntityName("Enderman");
            }
            else {
                System.err.println("Failed to fetch mob spawner entity at (" + p_76484_3_ + ", " + p_76484_4_ + 2 + ", " + p_76484_5_ + ")");
            }
            return true;
        }
        return false;
    }
}
