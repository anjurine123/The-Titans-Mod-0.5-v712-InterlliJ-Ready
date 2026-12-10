// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.common.events;

import net.minecraft.util.MathHelper;
import net.minecraft.entity.Entity;
import net.minecraft.world.WorldServer;
import net.minecraft.world.Teleporter;

public class TeleporterNull extends Teleporter
{
    public TeleporterNull(final WorldServer p_i1963_1_) {
        super(p_i1963_1_);
    }
    
    public void placeInPortal(final Entity p_77185_1_, final double p_77185_2_, final double p_77185_4_, final double p_77185_6_, final float p_77185_8_) {
        final int i = MathHelper.floor_double(p_77185_1_.posX);
        final int j = MathHelper.floor_double(p_77185_1_.posY) - 1;
        final int k = MathHelper.floor_double(p_77185_1_.posZ);
        p_77185_1_.setLocationAndAngles(i, j, k, p_77185_1_.rotationYaw, 0.0f);
        final double motionX = 0.0;
        p_77185_1_.motionZ = motionX;
        p_77185_1_.motionY = motionX;
        p_77185_1_.motionX = motionX;
    }
    
    public boolean placeInExistingPortal(final Entity p_77184_1_, final double p_77184_2_, final double p_77184_4_, final double p_77184_6_, final float p_77184_8_) {
        final int i = MathHelper.floor_double(p_77184_1_.posX);
        final int j = MathHelper.floor_double(p_77184_1_.posY) - 1;
        final int k = MathHelper.floor_double(p_77184_1_.posZ);
        p_77184_1_.setLocationAndAngles(i, j, k, p_77184_1_.rotationYaw, 0.0f);
        final double motionX = 0.0;
        p_77184_1_.motionZ = motionX;
        p_77184_1_.motionY = motionX;
        p_77184_1_.motionX = motionX;
        return true;
    }
    
    public boolean makePortal(final Entity p_85188_1_) {
        return true;
    }
    
    public void removeStalePortalLocations(final long p_85189_1_) {
    }
}
