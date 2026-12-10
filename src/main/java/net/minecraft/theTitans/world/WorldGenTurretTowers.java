// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.world;

import net.minecraft.entity.Entity;
import net.minecraft.entity.misc.EntityWitherTurret;
import net.minecraft.init.Blocks;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraft.world.gen.feature.WorldGenerator;

public class WorldGenTurretTowers extends WorldGenerator
{
    private final Block field_150520_a;
    
    public WorldGenTurretTowers(final Block p_i45464_1_) {
        this.field_150520_a = p_i45464_1_;
    }
    
    public boolean generate(final World p_76484_1_, final Random p_76484_2_, final int p_76484_3_, final int p_76484_4_, final int p_76484_5_) {
        if (p_76484_1_.isAirBlock(p_76484_3_, p_76484_4_, p_76484_5_) && p_76484_1_.getBlock(p_76484_3_, p_76484_4_ - 1, p_76484_5_) == this.field_150520_a) {
            final int l = p_76484_2_.nextInt(2) + 4;
            final int i1 = p_76484_2_.nextInt(1) + 1;
            for (int j1 = p_76484_3_ - i1; j1 <= p_76484_3_ + i1; ++j1) {
                for (int k1 = p_76484_5_ - i1; k1 <= p_76484_5_ + i1; ++k1) {
                    final int l2 = j1 - p_76484_3_;
                    final int i2 = k1 - p_76484_5_;
                    if (l2 * l2 + i2 * i2 <= i1 * i1 + 1 && p_76484_1_.getBlock(j1, p_76484_4_ - 1, k1) != this.field_150520_a) {
                        return false;
                    }
                }
            }
            for (int j1 = p_76484_4_; j1 < p_76484_4_ + l && j1 < 256; ++j1) {
                for (int k1 = p_76484_3_ - i1; k1 <= p_76484_3_ + i1; ++k1) {
                    for (int l2 = p_76484_5_ - i1; l2 <= p_76484_5_ + i1; ++l2) {
                        final int i2 = k1 - p_76484_3_;
                        final int j2 = l2 - p_76484_5_;
                        if (i2 * i2 + j2 * j2 <= i1 * i1 + 1) {
                            p_76484_1_.setBlock(k1, j1, l2, Blocks.bedrock, 0, 2);
                        }
                    }
                }
            }
            final EntityWitherTurret entityendercrystal = new EntityWitherTurret(p_76484_1_);
            entityendercrystal.setLocationAndAngles(p_76484_3_ + 0.5f, p_76484_4_ + l, p_76484_5_ + 0.5f, p_76484_2_.nextFloat() * 360.0f, 0.0f);
            p_76484_1_.spawnEntityInWorld(entityendercrystal);
            return true;
        }
        return false;
    }
}
