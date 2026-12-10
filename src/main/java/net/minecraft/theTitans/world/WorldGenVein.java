// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.world;

import net.minecraft.util.MathHelper;

import java.util.Arrays;
import java.util.Random;
import net.minecraft.world.World;
import java.util.ArrayList;
import net.minecraft.init.Blocks;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.world.gen.feature.WorldGenerator;

public class WorldGenVein extends WorldGenerator
{
    private final Block ore;
    private final int amount;
    private final List<Block> bases;
    private int mineableBlockMeta;
    
    public WorldGenVein(final Block ore, final int amount) {
        this(ore, amount, new Block[] { Blocks.stone });
    }
    
    public WorldGenVein(final Block ore, final int amount, final Block... bases) {
        this.bases = new ArrayList<>();
        this.ore = ore;
        this.amount = amount;
        this.bases.addAll(Arrays.asList(bases));
    }
    
    public WorldGenVein(final Block block, final int meta, final int amount, final Block... bases) {
        this(block, amount, bases);
        this.mineableBlockMeta = meta;
    }
    
    public Block getOre() {
        return this.ore;
    }
    
    public boolean generate(final World worldObj, final Random rand, final int posX, final int posY, final int posZ) {
        final float f = rand.nextFloat() * 3.1415927f;
        final double d0 = posX + 8 + MathHelper.sin(f) * this.amount / 8.0f;
        final double d2 = posX + 8 - MathHelper.sin(f) * this.amount / 8.0f;
        final double d3 = posZ + 8 + MathHelper.cos(f) * this.amount / 8.0f;
        final double d4 = posZ + 8 - MathHelper.cos(f) * this.amount / 8.0f;
        final double d5 = posY + rand.nextInt(3) - 2;
        final double d6 = posY + rand.nextInt(3) - 2;
        for (int l = 0; l <= this.amount; ++l) {
            final double d7 = d0 + (d2 - d0) * l / this.amount;
            final double d8 = d5 + (d6 - d5) * l / this.amount;
            final double d9 = d3 + (d4 - d3) * l / this.amount;
            final double d10 = rand.nextDouble() * this.amount / 16.0;
            final double d11 = (MathHelper.sin(l * 3.1415927f / this.amount) + 1.0f) * d10 + 1.0;
            final double d12 = (MathHelper.sin(l * 3.1415927f / this.amount) + 1.0f) * d10 + 1.0;
            final int i1 = MathHelper.floor_double(d7 - d11 / 2.0);
            final int j1 = MathHelper.floor_double(d8 - d12 / 2.0);
            final int k1 = MathHelper.floor_double(d9 - d11 / 2.0);
            final int l2 = MathHelper.floor_double(d7 + d11 / 2.0);
            final int i2 = MathHelper.floor_double(d8 + d12 / 2.0);
            final int j2 = MathHelper.floor_double(d9 + d11 / 2.0);
            for (int k2 = i1; k2 <= l2; ++k2) {
                final double d13 = (k2 + 0.5 - d7) / (d11 / 2.0);
                if (d13 * d13 < 1.0) {
                    for (int l3 = j1; l3 <= i2; ++l3) {
                        final double d14 = (l3 + 0.5 - d8) / (d12 / 2.0);
                        if (d13 * d13 + d14 * d14 < 1.0) {
                            for (int i3 = k1; i3 <= j2; ++i3) {
                                final double d15 = (i3 + 0.5 - d9) / (d11 / 2.0);
                                for (final Block base : this.bases) {
                                    if (d13 * d13 + d14 * d14 + d15 * d15 < 1.0 && worldObj.getBlock(k2, l3, i3).isReplaceableOreGen(worldObj, k2, l3, i3, base)) {
                                        worldObj.setBlock(k2, l3, i3, this.ore, this.mineableBlockMeta, 2);
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return true;
    }
}
