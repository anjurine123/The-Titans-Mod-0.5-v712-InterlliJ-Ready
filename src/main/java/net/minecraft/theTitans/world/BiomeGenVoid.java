// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.world;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.init.Blocks;
import net.minecraft.entity.titan.minion.EntityWitherzillaMinion;
import net.minecraft.world.biome.BiomeGenBase;

public class BiomeGenVoid extends BiomeGenBase
{
    public BiomeGenVoid(final int p_i1990_1_) {
        super(p_i1990_1_);
        this.spawnableMonsterList.clear();
        this.spawnableCreatureList.clear();
        this.spawnableWaterCreatureList.clear();
        this.spawnableCaveCreatureList.clear();
        this.spawnableMonsterList.add(new SpawnListEntry(EntityWitherzillaMinion.class, 100, 12, 12));
        this.theBiomeDecorator = new BiomeVoidDecorator();
        this.topBlock = Blocks.bedrock;
        this.fillerBlock = Blocks.bedrock;
    }
    
    @SideOnly(Side.CLIENT)
    public int getSkyColorByTemp(final float p_76731_1_) {
        return 0;
    }
}
