// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan;

import net.minecraft.entity.Entity;
import net.minecraft.util.DamageSource;

public interface IEntityMultiPartTitan
{
    boolean attackEntityFromPart(final EntityTitanPart p0, final DamageSource p1, final float p2);
    
    Entity[] getArray();
}
