// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.world;

import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

public class WorldGeneratorBase extends WorldGenerator
{
    public final int separation;
    
    public WorldGeneratorBase() {
        this.separation = 250;
    }
    
    public boolean generate(final World worldObj, final Random rand, final int posX, final int posY, final int posZ) {
        return false;
    }
}
