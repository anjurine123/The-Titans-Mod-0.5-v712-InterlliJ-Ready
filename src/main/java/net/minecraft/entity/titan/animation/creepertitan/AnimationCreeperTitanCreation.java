// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.animation.creepertitan;

import net.minecraft.entity.titan.EntityCreeperTitan;
import thehippomaster.AnimationAPI.AIAnimation;

public class AnimationCreeperTitanCreation extends AIAnimation
{

    public AnimationCreeperTitanCreation(final EntityCreeperTitan test) {
        super(test);
    }
    
    @Override
    public int getAnimID() {
        return 13;
    }
    
    @Override
    public boolean isAutomatic() {
        return true;
    }
    
    @Override
    public int getDuration() {
        return 480;
    }
}
