// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.models;

import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelWitherMortar extends ModelBase
{
    public final ModelRenderer support;
    public final ModelRenderer Head;
    public final ModelRenderer backTripodLeg;
    public final ModelRenderer rightFrontTripodLeg;
    public final ModelRenderer leftFrontTripodLeg;
    public final ModelRenderer backTripodLegTip;
    public final ModelRenderer handle;
    
    public ModelWitherMortar() {
        this.textureWidth = 64;
        this.textureHeight = 64;
        (this.handle = new ModelRenderer(this, 24, 22)).setRotationPoint(0.0f, 12.0f, 0.0f);
        this.handle.addBox(-5.5f, -1.0f, -1.0f, 11, 2, 2, 0.0f);
        (this.Head = new ModelRenderer(this, 0, 0)).setRotationPoint(0.0f, 4.0f, 0.0f);
        this.Head.addBox(-4.0f, -4.0f, -4.0f, 8, 8, 8, 0.0f);
        (this.backTripodLeg = new ModelRenderer(this, 0, 22)).setRotationPoint(0.0f, 16.0f, 0.0f);
        this.backTripodLeg.addBox(-1.5f, 0.0f, -1.5f, 3, 10, 3, 0.0f);
        this.setRotateAngle(this.backTripodLeg, 1.3089969f, 0.0f, 0.0f);
        (this.support = new ModelRenderer(this, 0, 22)).setRotationPoint(0.0f, 8.0f, 0.0f);
        this.support.addBox(-1.5f, 0.0f, -1.5f, 3, 10, 3, 0.0f);
        (this.backTripodLegTip = new ModelRenderer(this, 12, 22)).setRotationPoint(0.0f, 18.0f, 9.0f);
        this.backTripodLegTip.addBox(-1.5f, 0.0f, -1.5f, 3, 6, 3, 0.0f);
        this.rightFrontTripodLeg = new ModelRenderer(this, 24, 22);
        this.rightFrontTripodLeg.mirror = true;
        this.rightFrontTripodLeg.setRotationPoint(0.0f, 16.0f, 0.0f);
        this.rightFrontTripodLeg.addBox(0.0f, -1.0f, -1.0f, 11, 2, 2, 0.0f);
        this.setRotateAngle(this.rightFrontTripodLeg, -0.61086524f, 2.6179938f, -0.87266463f);
        (this.leftFrontTripodLeg = new ModelRenderer(this, 24, 22)).setRotationPoint(0.0f, 16.0f, 0.0f);
        this.leftFrontTripodLeg.addBox(-11.0f, -1.0f, -1.0f, 11, 2, 2, 0.0f);
        this.setRotateAngle(this.leftFrontTripodLeg, -0.61086524f, -2.6179938f, 0.87266463f);
    }
    
    public void render(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
        super.render(entity, f, f1, f2, f3, f4, f5);
        this.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
        this.handle.render(f5);
        this.Head.render(f5);
        this.backTripodLeg.render(f5);
        this.support.render(f5);
        this.backTripodLegTip.render(f5);
        this.rightFrontTripodLeg.render(f5);
        this.leftFrontTripodLeg.render(f5);
    }
    
    public void setRotateAngle(final ModelRenderer modelRenderer, final float x, final float y, final float z) {
        modelRenderer.rotateAngleX = x;
        modelRenderer.rotateAngleY = y;
        modelRenderer.rotateAngleZ = z;
    }
    
    public void setRotationAngles(final float f, final float f1, final float f2, final float f3, final float f4, final float f5, final Entity entity) {
        super.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
        this.Head.rotateAngleY = f3 / 57.295776f;
        this.Head.rotateAngleX = f4 / 57.295776f;
    }
}
