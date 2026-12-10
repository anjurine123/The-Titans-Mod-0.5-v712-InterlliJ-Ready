// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.models;

import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelUltimaBlade extends ModelBase
{
    public final ModelRenderer Handle;
    public final ModelRenderer Guard;
    public final ModelRenderer BladeLower;
    public final ModelRenderer BladeTip;
    
    public ModelUltimaBlade() {
        this.textureWidth = 128;
        this.textureHeight = 128;
        (this.BladeTip = new ModelRenderer(this, 16, 48)).setRotationPoint(0.0f, -72.0f, 0.0f);
        this.BladeTip.addBox(0.0f, -72.0f, -4.0f, 0, 72, 8, 0.0f);
        this.setRotateAngle(this.BladeTip, -0.017453292f, 0.0f, 0.0f);
        (this.Guard = new ModelRenderer(this, 48, 0)).setRotationPoint(0.0f, -48.0f, 0.0f);
        this.Guard.addBox(-10.0f, -2.0f, -10.0f, 20, 2, 20, 0.0f);
        (this.Handle = new ModelRenderer(this, 0, 0)).setRotationPoint(0.0f, 24.0f, 0.0f);
        this.Handle.addBox(-4.0f, -48.0f, -4.0f, 8, 48, 8, 0.0f);
        (this.BladeLower = new ModelRenderer(this, 0, 48)).setRotationPoint(0.0f, 0.0f, 0.0f);
        this.BladeLower.addBox(0.0f, -72.0f, -4.0f, 0, 72, 8, 0.0f);
        this.BladeLower.addChild(this.BladeTip);
        this.Handle.addChild(this.Guard);
        this.Guard.addChild(this.BladeLower);
    }
    
    public void render(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
        this.Handle.render(f5);
    }
    
    public void render(final float f5) {
        this.Handle.render(f5);
    }
    
    public void setRotateAngle(final ModelRenderer modelRenderer, final float x, final float y, final float z) {
        modelRenderer.rotateAngleX = x;
        modelRenderer.rotateAngleY = y;
        modelRenderer.rotateAngleZ = z;
    }
}
