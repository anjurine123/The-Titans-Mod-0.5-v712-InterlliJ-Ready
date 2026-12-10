// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.world;

import java.util.List;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.biome.WorldChunkManagerHell;

public class WorldChuckNowhere extends WorldChunkManagerHell
{
    public WorldChuckNowhere(final BiomeGenBase p_i45374_1_, final float p_i45374_2_) {
        super(p_i45374_1_, p_i45374_2_);
    }
    
    public boolean areBiomesViable(final int p_76940_1_, final int p_76940_2_, final int p_76940_3_, final List p_76940_4_) {
        return true;
    }
}
