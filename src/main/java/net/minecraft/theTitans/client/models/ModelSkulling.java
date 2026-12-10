// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.models;

import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelSkulling extends ModelBase
{
    public final ModelRenderer body;
    public final ModelRenderer leftclaw;
    public final ModelRenderer rightclaw;
    public final ModelRenderer rightleg1;
    public final ModelRenderer rightleg2;
    public final ModelRenderer rightleg3;
    public final ModelRenderer leftleg1;
    public final ModelRenderer leftleg2;
    public final ModelRenderer leftleg3;
    public final ModelRenderer skull;
    public final ModelRenderer lefteye;
    public final ModelRenderer righteye;
    
    public ModelSkulling() {
        this.textureWidth = 64;
        this.textureHeight = 32;
        (this.leftleg1 = new ModelRenderer(this, 0, 16)).setRotationPoint(1.0f, 21.0f, -2.0f);
        this.leftleg1.addBox(0.0f, 0.0f, 0.0f, 6, 1, 1, 0.0f);
        this.setRotateAngle(this.leftleg1, 0.0f, 0.59184116f, 0.3642502f);
        (this.righteye = new ModelRenderer(this, 0, 0)).setRotationPoint(-1.0f, 4.5f, -0.5f);
        this.righteye.addBox(-0.5f, -3.0f, -0.5f, 1, 3, 1, 0.0f);
        this.setRotateAngle(this.righteye, 2.268928f, 0.0f, 0.0f);
        (this.leftleg2 = new ModelRenderer(this, 0, 16)).setRotationPoint(1.0f, 21.0f, -1.0f);
        this.leftleg2.addBox(0.0f, 0.0f, 0.0f, 6, 1, 1, 0.0f);
        this.setRotateAngle(this.leftleg2, 0.0f, 0.13665928f, 0.3642502f);
        (this.rightleg3 = new ModelRenderer(this, 0, 16)).setRotationPoint(-1.0f, 21.0f, 0.0f);
        this.rightleg3.addBox(0.0f, -1.0f, 0.0f, 6, 1, 1, 0.0f);
        this.setRotateAngle(this.rightleg3, 0.0f, -0.4553564f, 2.7773426f);
        (this.lefteye = new ModelRenderer(this, 0, 0)).setRotationPoint(1.0f, 4.5f, -0.5f);
        this.lefteye.addBox(-0.5f, -3.0f, -0.5f, 1, 3, 1, 0.0f);
        this.setRotateAngle(this.lefteye, 2.268928f, 0.0f, 0.0f);
        (this.rightleg2 = new ModelRenderer(this, 0, 16)).setRotationPoint(-1.0f, 21.0f, -1.6f);
        this.rightleg2.addBox(0.0f, -1.0f, 0.0f, 6, 1, 1, 0.0f);
        this.setRotateAngle(this.rightleg2, 0.0f, 0.13665928f, 2.7773426f);
        (this.leftleg3 = new ModelRenderer(this, 0, 16)).setRotationPoint(1.0f, 21.0f, 0.0f);
        this.leftleg3.addBox(0.0f, 0.0f, 0.0f, 6, 1, 1, 0.0f);
        this.setRotateAngle(this.leftleg3, 0.0f, -0.3642502f, 0.3642502f);
        (this.rightclaw = new ModelRenderer(this, 0, 16)).setRotationPoint(-0.7f, 21.0f, -2.7f);
        this.rightclaw.addBox(0.0f, 0.0f, 0.0f, 6, 1, 1, 0.0f);
        this.setRotateAngle(this.rightclaw, 0.0f, 2.2310543f, 0.0f);
        (this.skull = new ModelRenderer(this, 0, 0)).setRotationPoint(0.0f, 0.0f, 0.0f);
        this.skull.addBox(-4.0f, -8.0f, -4.0f, 8, 8, 8, 0.0f);
        this.setRotateAngle(this.skull, 1.2292354f, 0.0f, 0.0f);
        (this.body = new ModelRenderer(this, 32, 0)).setRotationPoint(0.0f, 20.0f, 0.0f);
        this.body.addBox(-2.0f, -3.0f, -1.0f, 4, 8, 4, 0.0f);
        this.setRotateAngle(this.body, -1.8668041f, 0.0f, 0.0f);
        (this.leftclaw = new ModelRenderer(this, 0, 16)).setRotationPoint(0.0f, 21.0f, -3.5f);
        this.leftclaw.addBox(0.0f, 0.0f, 0.0f, 6, 1, 1, 0.0f);
        this.setRotateAngle(this.leftclaw, 0.0f, 0.7285004f, 0.0f);
        (this.rightleg1 = new ModelRenderer(this, 0, 16)).setRotationPoint(-1.0f, 21.0f, -2.5f);
        this.rightleg1.addBox(0.0f, -1.0f, 0.0f, 6, 1, 1, 0.0f);
        this.setRotateAngle(this.rightleg1, 0.0f, 0.59184116f, 2.7773426f);
        this.body.addChild(this.righteye);
        this.body.addChild(this.lefteye);
        this.body.addChild(this.skull);
    }
    
    public void render(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
        this.leftleg1.render(f5);
        this.leftleg2.render(f5);
        this.rightleg3.render(f5);
        this.rightleg2.render(f5);
        this.leftleg3.render(f5);
        this.rightclaw.render(f5);
        this.body.render(f5);
        this.leftclaw.render(f5);
        this.rightleg1.render(f5);
    }
    
    public void setRotateAngle(final ModelRenderer modelRenderer, final float x, final float y, final float z) {
        modelRenderer.rotateAngleX = x;
        modelRenderer.rotateAngleY = y;
        modelRenderer.rotateAngleZ = z;
    }
}
