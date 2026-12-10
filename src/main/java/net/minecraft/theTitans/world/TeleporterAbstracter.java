// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.world;

import java.util.Iterator;
import net.minecraft.util.Direction;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.Entity;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.LongHashMap;
import java.util.Random;
import net.minecraft.world.WorldServer;
import net.minecraft.world.Teleporter;

public class TeleporterAbstracter extends Teleporter
{
    private final WorldServer worldServerInstance;
    private final Random random;
    private final LongHashMap destinationCoordinateCache;
    private final List<Long> destinationCoordinateKeys;
    
    public TeleporterAbstracter(final WorldServer par1WorldServer) {
        super(par1WorldServer);
        this.destinationCoordinateCache = new LongHashMap();
        this.destinationCoordinateKeys = new ArrayList<>();
        this.worldServerInstance = par1WorldServer;
        this.random = new Random(par1WorldServer.getSeed());
    }
    
    public void placeInPortal(final Entity par1Entity, final double par2, final double par4, final double par6, final float par8) {
        if (this.worldServerInstance.provider.dimensionId != 1) {
            if (!this.placeInExistingPortal(par1Entity, par2, par4, par6, par8)) {
                this.makePortal(par1Entity);
                this.placeInExistingPortal(par1Entity, par2, par4, par6, par8);
            }
        }
        else {
            final int i = MathHelper.floor_double(par1Entity.posX);
            final int j = MathHelper.floor_double(par1Entity.posY) - 1;
            final int k = MathHelper.floor_double(par1Entity.posZ);
            for (int l = -2; l <= 2; ++l) {
                for (int i2 = -2; i2 <= 2; ++i2) {
                    for (int j2 = -1; j2 < 3; ++j2) {}
                }
            }
            par1Entity.setLocationAndAngles(i, j, k, par1Entity.rotationYaw, 0.0f);
            final double motionX = 0.0;
            par1Entity.motionZ = motionX;
            par1Entity.motionY = motionX;
            par1Entity.motionX = motionX;
        }
    }
    
    public boolean placeInExistingPortal(final Entity par1Entity, final double par2, final double par4, final double par6, final float par8) {
        final short short1 = 128;
        double d3 = -1.0;
        int i = 0;
        int j = 0;
        int k = 0;
        final int l = MathHelper.floor_double(par1Entity.posX);
        final int i2 = MathHelper.floor_double(par1Entity.posZ);
        final long j2 = ChunkCoordIntPair.chunkXZ2Int(l, i2);
        boolean flag = true;
        if (this.destinationCoordinateCache.containsItem(j2)) {
            final PortalPosition portalposition = (PortalPosition)this.destinationCoordinateCache.getValueByKey(j2);
            d3 = 0.0;
            i = portalposition.posX;
            j = portalposition.posY;
            k = portalposition.posZ;
            portalposition.lastUpdateTime = this.worldServerInstance.getTotalWorldTime();
            flag = false;
        }
        else {
            for (int k2 = l - short1; k2 <= l + short1; ++k2) {
                for (int l2 = i2 - short1; l2 <= i2 + short1; ++l2) {
                    for (int i3 = this.worldServerInstance.getActualHeight() - 1; i3 >= 0; --i3) {}
                }
            }
        }
        if (d3 >= 0.0) {
            double d4 = i + 0.5;
            final double d5 = j + 0.5;
            double d6 = k + 0.5;
            int j3 = -1;
            final int k3 = par1Entity.getTeleportDirection();
            final double motionX = 0.0;
            par1Entity.motionZ = motionX;
            par1Entity.motionY = motionX;
            par1Entity.motionX = motionX;
            par1Entity.setLocationAndAngles(d4, d5, d6, par1Entity.rotationYaw, par1Entity.rotationPitch);
            return true;
        }
        return false;
    }
    
    public boolean makePortal(final Entity par1Entity) {
        final byte b0 = 16;
        double d0 = -1.0;
        final int i = MathHelper.floor_double(par1Entity.posX);
        final int j = MathHelper.floor_double(par1Entity.posY);
        final int k = MathHelper.floor_double(par1Entity.posZ);
        int l = i;
        int i2 = j;
        int j2 = k;
        int k2 = 0;
        final int l2 = this.random.nextInt(4);
        for (int i3 = i - b0; i3 <= i + b0; ++i3) {
            final double d2 = i3 + 0.5 - par1Entity.posX;
            for (int j3 = k - b0; j3 <= k + b0; ++j3) {
                final double d3 = j3 + 0.5 - par1Entity.posZ;
            Label_0433:
                for (int k3 = this.worldServerInstance.getActualHeight() - 1; k3 >= 0; --k3) {
                    if (this.worldServerInstance.isAirBlock(i3, k3, j3)) {
                        while (k3 > 0 && this.worldServerInstance.isAirBlock(i3, k3 - 1, j3)) {
                            --k3;
                        }
                        for (int i4 = l2; i4 < l2 + 4; ++i4) {
                            int l3 = i4 % 2;
                            int k4 = 1 - l3;
                            if (i4 % 4 >= 2) {
                                l3 = -l3;
                                k4 = -k4;
                            }
                            for (int j4 = 0; j4 < 3; ++j4) {
                                for (int i5 = 0; i5 < 4; ++i5) {
                                    for (int l4 = -1; l4 < 4; ++l4) {
                                        final int k5 = i3 + (i5 - 1) * l3 + j4 * k4;
                                        final int j5 = k3 + l4;
                                        final int l5 = j3 + (i5 - 1) * k4 - j4 * l3;
                                        if (l4 < 0 && !this.worldServerInstance.getBlock(k5, j5, l5).getMaterial().isSolid()) {
                                            continue Label_0433;
                                        }
                                        if (l4 >= 0 && !this.worldServerInstance.isAirBlock(k5, j5, l5)) {
                                            continue Label_0433;
                                        }
                                    }
                                }
                            }
                            final double d4 = k3 + 0.5 - par1Entity.posY;
                            final double d5 = d2 * d2 + d4 * d4 + d3 * d3;
                            if (d0 < 0.0 || d5 < d0) {
                                d0 = d5;
                                l = i3;
                                i2 = k3;
                                j2 = j3;
                                k2 = i4 % 4;
                            }
                        }
                    }
                }
            }
        }
        if (d0 < 0.0) {
            for (int i3 = i - b0; i3 <= i + b0; ++i3) {
                final double d2 = i3 + 0.5 - par1Entity.posX;
                for (int j3 = k - b0; j3 <= k + b0; ++j3) {
                    final double d3 = j3 + 0.5 - par1Entity.posZ;
                Label_0786:
                    for (int k3 = this.worldServerInstance.getActualHeight() - 1; k3 >= 0; --k3) {
                        if (this.worldServerInstance.isAirBlock(i3, k3, j3)) {
                            while (k3 > 0 && this.worldServerInstance.isAirBlock(i3, k3 - 1, j3)) {
                                --k3;
                            }
                            for (int i4 = l2; i4 < l2 + 2; ++i4) {
                                final int l3 = i4 % 2;
                                final int k4 = 1 - l3;
                                for (int j4 = 0; j4 < 4; ++j4) {
                                    for (int i5 = -1; i5 < 4; ++i5) {
                                        final int l4 = i3 + (j4 - 1) * l3;
                                        final int k5 = k3 + i5;
                                        final int j5 = j3 + (j4 - 1) * k4;
                                        if (i5 < 0 && !this.worldServerInstance.getBlock(l4, k5, j5).getMaterial().isSolid()) {
                                            continue Label_0786;
                                        }
                                        if (i5 >= 0 && !this.worldServerInstance.isAirBlock(l4, k5, j5)) {
                                            continue Label_0786;
                                        }
                                    }
                                }
                                final double d4 = k3 + 0.5 - par1Entity.posY;
                                final double d5 = d2 * d2 + d4 * d4 + d3 * d3;
                                if (d0 < 0.0 || d5 < d0) {
                                    d0 = d5;
                                    l = i3;
                                    i2 = k3;
                                    j2 = j3;
                                    k2 = i4 % 2;
                                }
                            }
                        }
                    }
                }
            }
        }
        final int i6 = l;
        int j6 = i2;
        int j3 = j2;
        int k6 = k2 % 2;
        int l6 = 1 - k6;
        if (k2 % 4 >= 2) {
            k6 = -k6;
            l6 = -l6;
        }
        if (d0 < 0.0) {
            if (i2 < 70) {
                i2 = 70;
            }
            if (i2 > this.worldServerInstance.getActualHeight() - 10) {
                i2 = this.worldServerInstance.getActualHeight() - 10;
            }
            j6 = i2;
            for (int k3 = -1; k3 <= 1; ++k3) {
                for (int i4 = 1; i4 < 3; ++i4) {
                    for (int l3 = -1; l3 < 3; ++l3) {
                        final int k4 = i6 + (i4 - 1) * k6 + k3 * l6;
                        final int j4 = j6 + l3;
                        final int i5 = j3 + (i4 - 1) * l6 - k3 * k6;
                    }
                }
            }
        }
        for (int k3 = 0; k3 < 4; ++k3) {
            for (int i4 = 0; i4 < 4; ++i4) {
                for (int l3 = -1; l3 < 4; ++l3) {
                    final int k4 = i6 + (i4 - 1) * k6;
                    final int j4 = j6 + l3;
                    final int i5 = j3 + (i4 - 1) * l6;
                }
            }
            for (int i4 = 0; i4 < 4; ++i4) {
                for (int l3 = -1; l3 < 4; ++l3) {
                    final int k4 = i6 + (i4 - 1) * k6;
                    final int j4 = j6 + l3;
                    final int i5 = j3 + (i4 - 1) * l6;
                }
            }
        }
        return true;
    }
    
    public void removeStalePortalLocations(final long par1) {
        if (par1 % 100L == 0L) {
            final Iterator<Long> iterator = this.destinationCoordinateKeys.iterator();
            final long j = par1 - 600L;
            while (iterator.hasNext()) {
                final Long olong = iterator.next();
                final PortalPosition portalposition = (PortalPosition)this.destinationCoordinateCache.getValueByKey(olong);
                if (portalposition == null || portalposition.lastUpdateTime < j) {
                    iterator.remove();
                    this.destinationCoordinateCache.remove(olong);
                }
            }
        }
    }
}
