// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.world;

import net.minecraft.world.biome.WorldChunkManager;
import net.minecraft.util.ChunkCoordinates;
import net.minecraft.util.Vec3;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.world.WorldProvider;

public class WorldProviderNowhere extends WorldProvider
{
    public void registerWorldChunkManager() {
        this.worldChunkMgr = new WorldChuckNowhere(TheTitans.nowhere, 0.0f);
        this.worldChunkMgr.getBiomeGenAt(0, 0).setDisableRain().setTemperatureRainfall(0.0f, 0.0f);
        this.dimensionId = 201;
        this.hasNoSky = true;
    }
    
    public IChunkProvider createChunkGenerator() {
        return new ChunkProviderNowhere(this.worldObj, this.worldObj.getSeed());
    }
    
    public float calculateCelestialAngle(final long p_76563_1_, final float p_76563_3_) {
        return 0.0f;
    }
    
    @SideOnly(Side.CLIENT)
    public float[] calcSunriseSunsetColors(final float p_76560_1_, final float p_76560_2_) {
        return null;
    }
    
    public boolean canBlockFreeze(final int x, final int y, final int z, final boolean byWater) {
        return false;
    }
    
    public boolean canSnowAt(final int x, final int y, final int z, final boolean checkLight) {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public Vec3 getFogColor(final float p_76562_1, final float p_76562_2) {
        return Vec3.createVectorHelper(0.196078431372549, 0.0196078431372549, 0.196078431372549);
    }
    
    @SideOnly(Side.CLIENT)
    public boolean isSkyColored() {
        return false;
    }
    
    public boolean canRespawnHere() {
        return false;
    }
    
    public boolean isSurfaceWorld() {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public float getCloudHeight() {
        return 8.0f;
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
        return true;
    }
    
    public String getDimensionName() {
        return "The Nowhere";
    }
    
    public String getInternalNameSuffix() {
        return "_nowhere";
    }
    
    public String getWelcomeMessage() {
        return "Entering your DEATH!";
    }
    
    public String getDepartMessage() {
        return "Leaving the Nowhere.";
    }
}
