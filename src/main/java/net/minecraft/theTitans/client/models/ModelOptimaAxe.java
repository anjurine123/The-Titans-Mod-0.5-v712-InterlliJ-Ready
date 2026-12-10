// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.models;

import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelOptimaAxe extends ModelBase
{
    public final ModelRenderer Grip;
    public final ModelRenderer Handle;
    public final ModelRenderer Blade1;
    public final ModelRenderer Blade2;
    
    public ModelOptimaAxe() {
        this.textureWidth = 128;
        this.textureHeight = 128;
        (this.Grip = new ModelRenderer(this, 0, 0)).setRotationPoint(0.0f, 24.0f, 0.0f);
        this.Grip.addBox(-8.0f, -48.0f, -8.0f, 16, 48, 16, 0.0f);
        (this.Handle = new ModelRenderer(this, 96, 0)).setRotationPoint(0.0f, -48.0f, 0.0f);
        this.Handle.addBox(-4.0f, -120.0f, -4.0f, 8, 120, 8, 0.0f);
        this.Blade2 = new ModelRenderer(this, 0, 16);
        this.Blade2.mirror = true;
        this.Blade2.setRotationPoint(0.0f, -116.0f, 0.0f);
        this.Blade2.addBox(0.0f, -32.0f, 4.0f, 0, 64, 48, 0.0f);
        this.setRotateAngle(this.Blade2, 0.0f, 3.1415927f, 0.0f);
        (this.Blade1 = new ModelRenderer(this, 0, 16)).setRotationPoint(0.0f, -116.0f, 0.0f);
        this.Blade1.addBox(0.0f, -32.0f, 4.0f, 0, 64, 48, 0.0f);
        this.Grip.addChild(this.Handle);
        this.Handle.addChild(this.Blade2);
        this.Handle.addChild(this.Blade1);
    }
    
    public void render(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
        this.Grip.render(f5);
    }
    
    public void render(final float f5) {
        this.Grip.render(f5);
    }
    
    public void setRotateAngle(final ModelRenderer modelRenderer, final float x, final float y, final float z) {
        modelRenderer.rotateAngleX = x;
        modelRenderer.rotateAngleY = y;
        modelRenderer.rotateAngleZ = z;
    }
}
