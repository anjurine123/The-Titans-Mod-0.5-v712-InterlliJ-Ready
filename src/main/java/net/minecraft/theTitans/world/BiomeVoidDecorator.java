// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.world;

import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EntityWitherzilla;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.init.Blocks;
import net.minecraft.world.gen.feature.WorldGenerator;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeDecorator;

public class BiomeVoidDecorator extends BiomeDecorator
{
    protected World worldObj;
    protected final WorldGenerator turretGen;
    protected final WorldGenerator turretGen2;
    protected final WorldGenerator turretGen3;
    
    public BiomeVoidDecorator() {
        this.turretGen = new WorldGenTurretTowers(Blocks.bedrock);
        this.turretGen2 = new WorldGenGroundTurretTowers(Blocks.bedrock);
        this.turretGen3 = new WorldGenMortarTurretTowers(Blocks.bedrock);
    }
    
    protected void genDecorations(final BiomeGenBase p_150513_1_) {
        this.generateOres();
        if (this.randomGenerator.nextInt(2) == 0) {
            final int i = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
            final int j = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
            final int k = this.currentWorld.getTopSolidOrLiquidBlock(i, j);
            this.turretGen.generate(this.currentWorld, this.randomGenerator, i, k, j);
        }
        if (this.randomGenerator.nextInt(2) == 0) {
            final int i = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
            final int j = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
            final int k = this.currentWorld.getTopSolidOrLiquidBlock(i, j);
            this.turretGen2.generate(this.currentWorld, this.randomGenerator, i, k, j);
        }
        if (this.randomGenerator.nextInt(5) == 0) {
            final int i = this.chunk_X + this.randomGenerator.nextInt(16) + 8;
            final int j = this.chunk_Z + this.randomGenerator.nextInt(16) + 8;
            final int k = this.currentWorld.getTopSolidOrLiquidBlock(i, j);
            this.turretGen3.generate(this.currentWorld, this.randomGenerator, i, k, j);
        }
        if (this.chunk_X == 0 && this.chunk_Z == 0) {
            final EntityWitherzilla witherzilla = new EntityWitherzilla(this.currentWorld);
            witherzilla.setLocationAndAngles(0.0, 200.0, 0.0, this.randomGenerator.nextFloat() * 360.0f, 0.0f);
            this.currentWorld.spawnEntityInWorld(witherzilla);
        }
    }
}
