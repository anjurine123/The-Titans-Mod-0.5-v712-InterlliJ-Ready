// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.models;

import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelBeam extends ModelBase
{
    public final ModelRenderer shape1;
    
    public ModelBeam() {
        this.textureWidth = 32;
        this.textureHeight = 256;
        (this.shape1 = new ModelRenderer(this, 0, -8)).setRotationPoint(0.0f, 0.0f, 0.0f);
        this.shape1.addBox(-4.0f, -256.0f, -4.0f, 8, 256, 8, 0.0f);
    }
    
    public void render(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
        this.shape1.render(f5);
    }
    
    public void setRotateAngle(final ModelRenderer modelRenderer, final float x, final float y, final float z) {
        modelRenderer.rotateAngleX = x;
        modelRenderer.rotateAngleY = y;
        modelRenderer.rotateAngleZ = z;
    }
}
