// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.world;

import net.minecraft.world.gen.feature.WorldGenMinable;
import net.minecraft.block.Block;
import danger.orespawn.OreSpawnMain;
import net.minecraft.init.Blocks;
import net.minecraft.theTitans.init.TitanBlocks;
import cpw.mods.fml.common.Loader;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.World;
import java.util.Random;
import cpw.mods.fml.common.IWorldGenerator;

public class SpawnEggOreGeneration implements IWorldGenerator
{
    public void generate(final Random random, final int chunkX, final int chunkZ, final World world, final IChunkProvider chunkGenerator, final IChunkProvider chunkProvider) {
        final int dimensionId = world.provider.dimensionId;
        if (Loader.isModLoaded("OreSpawn") && dimensionId != -1 && dimensionId != 1 && dimensionId != 200 && dimensionId != 201 && TitanBlocks.MyOverlordScorpionPartSpawnBlock != null) {
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, TitanBlocks.MyOverlordScorpionPartSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, TitanBlocks.MyOverlordScorpionSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, TitanBlocks.MyMethuselahKrakenPartSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, TitanBlocks.MyMethuselahKrakenSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, TitanBlocks.MyBurningMobzillaPartSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, TitanBlocks.MyBurningMobzillaSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyBrutalflySpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyNastysaurusSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyPointysaurusSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyCricketSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyFrogSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MySpiderDriverSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyCrabSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MySpiderSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyBatSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyCowSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyPigSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MySquidSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyChickenSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyCreeperSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MySkeletonSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyZombieSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MySlimeSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyGhastSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyZombiePigmanSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyEndermanSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyCaveSpiderSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MySilverfishSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyMagmaCubeSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyWitchSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MySheepSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyWolfSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyMooshroomSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyOcelotSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyBlazeSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyWitherSkeletonSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyEnderDragonSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MySnowGolemSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyIronGolemSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyWitherBossSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyGirlfriendSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyRedCowSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyGoldCowSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyEnchantedCowSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyMOTHRASpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyAloSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyCryoSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyCamaSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyVeloSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyHydroSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyBasilSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyDragonflySpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyEmperorScorpionSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyScorpionSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyCaveFisherSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MySpyroSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyBaryonyxSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyGammaMetroidSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyCockateilSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyKyuubiSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyAlienSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyAttackSquidSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyWaterDragonSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyKrakenSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyLizardSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyCephadromeSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyDragonSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyBeeSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyHorseSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyTrooperBugSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MySpitBugSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyStinkBugSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyOstrichSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyGazelleSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyChipmunkSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyCreepingHorrorSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyTerribleTerrorSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyCliffRacerSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyTriffidSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyPitchBlackSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyLurkingTerrorSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyGodzillaPartSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyGodzillaSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MySmallWormSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyMediumWormSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyLargeWormSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyCassowarySpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyCloudSharkSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyGoldFishSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyLeafMonsterSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyTshirtSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyEnderKnightSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyEnderReaperSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyBeaverSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyTRexSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyHerculesSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyMantisSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyStinkySpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyBoyfriendSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyTheKingPartSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyTheKingSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyEasterBunnySpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyCaterKillerSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyMolenoidSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MySeaMonsterSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MySeaViperSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyLeonSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyHammerheadSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyRubberDuckySpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyVillagerSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyCriminalSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyTheQueenPartSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
            this.generateOre(random, world, chunkX * 16, chunkZ * 16, OreSpawnMain.MyTheQueenSpawnBlock, Blocks.stone, OreSpawnMain.SpawnOres_stats.clumpsize, 1, OreSpawnMain.SpawnOres_stats.maxdepth);
        }
    }
    
    private void generateOre(final Random rand, final World world, final int chunkX, final int chunkZ, final Block state, final Block generateIn, final int veinSize, final int veinsPerChunk, final int maxY) {
        for (int vein = 0; vein < veinsPerChunk; ++vein) {
            final int randPosX = chunkX + rand.nextInt(16);
            final int randPosY = rand.nextInt(maxY);
            final int randPosZ = chunkZ + rand.nextInt(16);
            final WorldGenMinable genMinable = new WorldGenMinable(state, veinSize, generateIn);
            genMinable.generate(world, rand, randPosX, randPosY, randPosZ);
        }
    }
}
