// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.world;

import net.minecraft.world.biome.WorldChunkManager;
import net.minecraft.util.ChunkCoordinates;
import java.util.ArrayList;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.titan.EntityWitherzilla;
import net.minecraft.entity.Entity;
import com.google.common.collect.Lists;
import scala.util.Random;
import net.minecraft.util.Vec3;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.biome.WorldChunkManagerHell;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.world.WorldProvider;

public class WorldProviderVoid extends WorldProvider
{
    public void registerWorldChunkManager() {
        this.worldChunkMgr = new WorldChunkManagerHell(TheTitans.voidland, 0.0f);
        this.worldChunkMgr.getBiomeGenAt(0, 0).setDisableRain().setTemperatureRainfall(2.0f, 0.0f);
        this.dimensionId = 200;
        this.hasNoSky = true;
        this.isHellWorld = true;
    }
    
    public IChunkProvider createChunkGenerator() {
        return new ChunkProviderVoid(this.worldObj, this.worldObj.getSeed());
    }
    
    public float calculateCelestialAngle(final long p_76563_1_, final float p_76563_3_) {
        return 0.5f;
    }
    
    @SideOnly(Side.CLIENT)
    public float[] calcSunriseSunsetColors(final float p_76560_1_, final float p_76560_2_) {
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    public Vec3 getFogColor(final float p_76562_1, final float p_76562_2) {
        double black = 0.0;
        new Random();
        final ArrayList<?> allPlayerList = Lists.newArrayList(this.worldObj.loadedEntityList);
        if (!allPlayerList.isEmpty()) {
            for (Object o : allPlayerList) {
                final Entity entity = (Entity) o;
                if (entity instanceof EntityWitherzilla && entity.worldObj.provider == this) {
                    EntityWitherzilla.theGod = (EntityWitherzilla) entity;
                    black = 0.2 + MathHelper.cos(entity.ticksExisted * 0.1f) * 0.2;
                }
            }
        }
        return Vec3.createVectorHelper(black, black, black);
    }
    
    protected void generateLightBrightnessTable() {
        final float f = 1.0f;
        for (int i = 0; i <= 15; ++i) {
            final float f2 = 1.0f - i / 15.0f;
            this.lightBrightnessTable[i] = (1.0f - f2) / (f2 * 3.0f + 1.0f) * (1.0f - f) + f;
        }
    }
    
    @SideOnly(Side.CLIENT)
    public boolean isSkyColored() {
        return true;
    }
    
    public boolean canRespawnHere() {
        return false;
    }
    
    public boolean isSurfaceWorld() {
        return false;
    }
    
    public boolean canBlockFreeze(final int x, final int y, final int z, final boolean byWater) {
        return false;
    }
    
    public boolean canSnowAt(final int x, final int y, final int z, final boolean checkLight) {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public float getCloudHeight() {
        return 128.0f;
    }
    
    public boolean canCoordinateBeSpawn(final int p_76566_1_, final int p_76566_2_) {
        return this.worldObj.getTopBlock(p_76566_1_, p_76566_2_).getMaterial().blocksMovement();
    }
    
    public ChunkCoordinates getEntrancePortalLocation() {
        return new ChunkCoordinates(100, 50, 0);
    }
    
    public int getAverageGroundLevel() {
        return 50;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean doesXZShowFog(final int p_76568_1_, final int p_76568_2_) {
        return false;
    }
    
    public String getDimensionName() {
        return "The VOID";
    }
    
    public String getInternalNameSuffix() {
        return "_void";
    }
    
    public String getWelcomeMessage() {
        return "Entering your DOOM!";
    }
    
    public String getDepartMessage() {
        return "Leaving The VOID.";
    }
}
