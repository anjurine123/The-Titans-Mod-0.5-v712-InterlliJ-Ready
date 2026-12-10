// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.world;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.init.Blocks;
import net.minecraft.entity.monster.EntityMagmaCube;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.monster.EntityGhast;
import net.minecraft.entity.monster.EntityCaveSpider;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.monster.EntitySpider;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.misc.EntityEvilGolem;
import net.minecraft.entity.misc.EntityUndeadOther;
import net.minecraft.entity.titan.minion.EntityDragonMinion;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.world.biome.BiomeGenBase;

public class BiomeGenNowhere extends BiomeGenBase
{
    public BiomeGenNowhere(final int p_i1990_1_) {
        super(p_i1990_1_);
        this.spawnableMonsterList.clear();
        this.spawnableCreatureList.clear();
        this.spawnableWaterCreatureList.clear();
        this.spawnableCaveCreatureList.clear();
        this.spawnableMonsterList.add(new SpawnListEntry(EntityEnderman.class, 100, 12, 12));
        this.spawnableMonsterList.add(new SpawnListEntry(EntityDragonMinion.class, 10, 1, 1));
        this.spawnableMonsterList.add(new SpawnListEntry(EntityUndeadOther.class, 50, 4, 4));
        this.spawnableMonsterList.add(new SpawnListEntry(EntityEvilGolem.class, 10, 1, 2));
        this.spawnableMonsterList.add(new SpawnListEntry(EntityZombie.class, 1, 1, 1));
        this.spawnableMonsterList.add(new SpawnListEntry(EntityPigZombie.class, 1, 1, 1));
        this.spawnableMonsterList.add(new SpawnListEntry(EntitySkeleton.class, 1, 1, 1));
        this.spawnableMonsterList.add(new SpawnListEntry(EntitySpider.class, 1, 1, 1));
        this.spawnableMonsterList.add(new SpawnListEntry(EntityCreeper.class, 1, 1, 1));
        this.spawnableMonsterList.add(new SpawnListEntry(EntityCaveSpider.class, 1, 1, 1));
        this.spawnableMonsterList.add(new SpawnListEntry(EntityGhast.class, 1, 1, 1));
        this.spawnableMonsterList.add(new SpawnListEntry(EntitySlime.class, 1, 1, 1));
        this.spawnableMonsterList.add(new SpawnListEntry(EntityMagmaCube.class, 1, 1, 1));
        this.topBlock = Blocks.stone;
        this.fillerBlock = Blocks.stone;
        this.theBiomeDecorator = new BiomeNowhereDecorator();
    }
    
    @SideOnly(Side.CLIENT)
    public int getSkyColorByTemp(final float p_76731_1_) {
        return 0;
    }
}
