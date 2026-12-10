// 
// Decompiled by Procyon v0.6.0
// 

package thehippomaster.AnimationAPI.client;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class Transform
{
    public float rotX;
    public float rotY;
    public float rotZ;
    public float offsetX;
    public float offsetY;
    public float offsetZ;
    
    public Transform() {
        final float rotX = 0.0f;
        this.rotZ = rotX;
        this.rotY = rotX;
        this.rotX = rotX;
        final float offsetX = 0.0f;
        this.offsetZ = offsetX;
        this.offsetY = offsetX;
        this.offsetX = offsetX;
    }
    
    public Transform(final float rx, final float ry, final float rz) {
        this.rotX = rx;
        this.rotY = ry;
        this.rotZ = rz;
        final float offsetX = 0.0f;
        this.offsetZ = offsetX;
        this.offsetY = offsetX;
        this.offsetX = offsetX;
    }
    
    public Transform(final float x, final float y, final float z, final float rx, final float ry, final float rz) {
        this(rx, ry, rz);
        this.offsetX = x;
        this.offsetY = y;
        this.offsetZ = z;
    }
    
    public void addRot(final float x, final float y, final float z) {
        this.rotX += x;
        this.rotY += y;
        this.rotZ += z;
    }
    
    public void addOffset(final float x, final float y, final float z) {
        this.offsetX += x;
        this.offsetY += y;
        this.offsetZ += z;
    }
}
