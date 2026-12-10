// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.misc;

import net.minecraft.world.World;
import net.minecraft.client.particle.EntitySmokeFX;

public class EntityGiantSmokeFX extends EntitySmokeFX
{
    public EntityGiantSmokeFX(final World parWorld, final double parX, final double parY, final double parZ, final double parMotionX, final double parMotionY, final double parMotionZ) {
        super(parWorld, parX, parY, parZ, parMotionX, parMotionY, parMotionZ);
        this.particleScale = 16.0f;
    }
}
