// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.world;

import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EntityTitan;
import net.minecraft.world.WorldProviderEnd;
import net.minecraft.theTitans.common.configs.TitanConfig;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.titan.EntitySlimeTitan;
import net.minecraft.entity.titan.EntityZombieTitan;
import net.minecraft.entity.titan.EntitySpiderTitan;
import net.minecraft.entity.titan.EntityCaveSpiderTitan;
import net.minecraft.entity.titan.EntitySilverfishTitan;
import net.minecraft.entity.titan.EntityPigZombieTitan;
import net.minecraft.entity.titan.EntitySkeletonTitan;
import net.minecraft.entity.titan.EntityMagmaCubeTitan;
import net.minecraft.entity.titan.EntityBlazeTitan;
import net.minecraft.entity.titan.EntityCreeperTitan;
import net.minecraft.entity.titan.EntityGhastTitan;
import net.minecraft.entity.titan.EntityEnderColossus;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.World;
import java.util.Random;
import java.util.HashMap;
import net.mrbt0907.utils.Maths;
import net.minecraft.entity.EntityLivingBase;
import java.util.Map;
import cpw.mods.fml.common.IWorldGenerator;

public class WorldGenMobs implements IWorldGenerator
{
    private final Map<EntityLivingBase, Maths.Vec3> lastSpawn;
    
    public WorldGenMobs() {
        this.lastSpawn = new HashMap<>();
    }
    
    public void generate(final Random random, final int chunkX, final int chunkZ, final World world, final IChunkProvider chunkGenerator, final IChunkProvider chunkProvider) {
        world.theProfiler.startSection("genTitanMobs");
        final int dimensionID = world.provider.dimensionId;
        switch (dimensionID) {
            case 1: {
                this.spawnTitan(random, world, chunkX, chunkZ, 20.0f, new EntityEnderColossus(world), new EntityGhastTitan(world), new EntityCreeperTitan(world), new EntityBlazeTitan(world));
                break;
            }
            case -1: {
                this.spawnTitan(random, world, chunkX, chunkZ, 60.0f, new EntityMagmaCubeTitan(world), new EntityGhastTitan(world), new EntitySkeletonTitan(world).setSkeletonType(1), new EntityBlazeTitan(world), new EntityPigZombieTitan(world));
                break;
            }
            case 201: {
                this.spawnTitan(random, world, chunkX, chunkZ, 60.0f, new EntityMagmaCubeTitan(world), new EntityGhastTitan(world), new EntitySkeletonTitan(world).setSkeletonType(1), new EntityBlazeTitan(world), new EntityPigZombieTitan(world), new EntitySilverfishTitan(world), new EntityCaveSpiderTitan(world), new EntitySpiderTitan(world), new EntityZombieTitan(world), new EntitySkeletonTitan(world), new EntityCreeperTitan(world));
                break;
            }
            case 200: {
                break;
            }
            default: {
                this.spawnTitan(random, world, chunkX, chunkZ, 40.0f, new EntitySilverfishTitan(world), new EntityCaveSpiderTitan(world), new EntitySpiderTitan(world), new EntityZombieTitan(world), new EntitySkeletonTitan(world), new EntityCreeperTitan(world), new EntitySlimeTitan(world));
                break;
            }
        }
        world.theProfiler.endSection();
    }
    
    public void removeEntity(final EntityLivingBase entity) {
        if (entity != null && !this.lastSpawn.isEmpty() && this.lastSpawn.containsKey(entity)) {
            this.lastSpawn.remove(entity);
            TheTitans.debug("Removed " + entity.getCommandSenderName() + " from the list");
        }
    }
    
    private void spawnTitan(final Random rand, final World world, final int chunkX, final int chunkZ, final float chance, final EntityLivingBase... entities) {
        if (entities.length == 0) {
            return;
        }
        Maths.updateRandom(rand);
        EntityLivingBase entity = null;
        final Maths.Vec3 vectors = new Maths.Vec3(chunkX * 16, 0, chunkZ * 16);
        int attempts = 0;
        for (final Maths.Vec3 last : this.lastSpawn.values()) {
            if (vectors.distance(last) < TitanConfig.spawnSeparation) {
                return;
            }
        }
        if (vectors.distance(0.0, 0.0, 0.0) < TitanConfig.spawnProtection && world.provider instanceof WorldProviderEnd) {
            return;
        }
        if (vectors.distance(world.getSpawnPoint().posX, world.getSpawnPoint().posY, world.getSpawnPoint().posZ) > TitanConfig.spawnProtection) {
            while (attempts < 5) {
                entity = entities[Maths.random(entities.length - 1)];
                if (Maths.chance(chance * 0.01f) && entity != null) {
                    vectors.vecY = world.getTopSolidOrLiquidBlock((int)vectors.vecX, (int)vectors.vecZ);
                    if (entity instanceof EntityTitan) {
                        ((EntityTitan)entity).destroyBlocksInAABBGriefingBypass(entity.boundingBox);
                        ((EntityTitan)entity).onSpawnWithEgg(null);
                    }
                    entity.setLocationAndAngles(vectors.vecX + 0.5 + Maths.random(16), vectors.vecY, vectors.vecZ + 0.5 + Maths.random(16), Maths.random(360.0f), 0.0f);
                    TheTitans.debug(entity.getCommandSenderName() + "[" + (this.lastSpawn.size() - 1) + "] [" + vectors.distance(world.getSpawnPoint().posX, world.getSpawnPoint().posY, world.getSpawnPoint().posZ) + "] spawned at X:" + entity.posX + ", Y:" + entity.posY + ", Z:" + entity.posZ);
                    world.spawnEntityInWorld(entity);
                    this.lastSpawn.put(entity, vectors);
                    break;
                }
                entity = null;
                ++attempts;
            }
        }
        Maths.updateRandom();
    }
}
