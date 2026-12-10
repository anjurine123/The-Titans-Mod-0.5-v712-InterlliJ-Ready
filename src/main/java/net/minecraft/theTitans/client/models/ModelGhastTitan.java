// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.models;

import net.minecraft.util.MathHelper;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelGhastTitan extends ModelBase
{
    public final ModelRenderer body;
    public final ModelRenderer tentacle1;
    public final ModelRenderer tentacle2;
    public final ModelRenderer tentacle3;
    public final ModelRenderer tentacle4;
    public final ModelRenderer tentacle5;
    public final ModelRenderer tentacle6;
    public final ModelRenderer tentacle7;
    public final ModelRenderer tentacle8;
    public final ModelRenderer tentacle9;
    public final ModelRenderer tentacle11;
    public final ModelRenderer tentacle111;
    public final ModelRenderer tentacle22;
    public final ModelRenderer tentacle222;
    public final ModelRenderer tentacle2222;
    public final ModelRenderer tentacle33;
    public final ModelRenderer tentacle333;
    public final ModelRenderer tentacle44;
    public final ModelRenderer tentacle444;
    public final ModelRenderer tentacle55;
    public final ModelRenderer tentacle555;
    public final ModelRenderer tentacle66;
    public final ModelRenderer tentacle666;
    public final ModelRenderer tentacle77;
    public final ModelRenderer tentacle777;
    public final ModelRenderer tentacle7777;
    public final ModelRenderer tentacle88;
    public final ModelRenderer tentacle888;
    public final ModelRenderer tentacle99;
    public final ModelRenderer tentacle999;
    public final ModelRenderer tentacle9999;
    
    public ModelGhastTitan() {
        this.textureWidth = 64;
        this.textureHeight = 32;
        (this.tentacle55 = new ModelRenderer(this, 0, 3)).setRotationPoint(0.0f, 3.0f, 0.0f);
        this.tentacle55.addBox(-1.0f, 0.0f, -1.0f, 2, 3, 2, 0.0f);
        (this.tentacle666 = new ModelRenderer(this, 0, 6)).setRotationPoint(0.0f, 3.0f, 0.0f);
        this.tentacle666.addBox(-1.0f, 0.0f, -1.0f, 2, 4, 2, 0.0f);
        (this.tentacle2222 = new ModelRenderer(this, 0, 10)).setRotationPoint(0.0f, 4.0f, 0.0f);
        this.tentacle2222.addBox(-1.0f, 0.0f, -1.0f, 2, 4, 2, 0.0f);
        (this.tentacle111 = new ModelRenderer(this, 0, 6)).setRotationPoint(0.0f, 3.0f, 0.0f);
        this.tentacle111.addBox(-1.0f, 0.0f, -1.0f, 2, 4, 2, 0.0f);
        (this.tentacle9999 = new ModelRenderer(this, 0, 10)).setRotationPoint(0.0f, 4.0f, 0.0f);
        this.tentacle9999.addBox(-1.0f, 0.0f, -1.0f, 2, 4, 2, 0.0f);
        (this.tentacle4 = new ModelRenderer(this, 0, 0)).setRotationPoint(-5.0f, 7.0f, 0.0f);
        this.tentacle4.addBox(-1.0f, 0.0f, -1.0f, 2, 3, 2, 0.0f);
        (this.tentacle7777 = new ModelRenderer(this, 0, 10)).setRotationPoint(0.0f, 4.0f, 0.0f);
        this.tentacle7777.addBox(-1.0f, 0.0f, -1.0f, 2, 4, 2, 0.0f);
        (this.tentacle333 = new ModelRenderer(this, 0, 6)).setRotationPoint(0.0f, 3.0f, 0.0f);
        this.tentacle333.addBox(-1.0f, 0.0f, -1.0f, 2, 3, 2, 0.0f);
        (this.tentacle77 = new ModelRenderer(this, 0, 3)).setRotationPoint(0.0f, 3.0f, 0.0f);
        this.tentacle77.addBox(-1.0f, 0.0f, -1.0f, 2, 3, 2, 0.0f);
        (this.tentacle66 = new ModelRenderer(this, 0, 3)).setRotationPoint(0.0f, 3.0f, 0.0f);
        this.tentacle66.addBox(-1.0f, 0.0f, -1.0f, 2, 3, 2, 0.0f);
        (this.tentacle555 = new ModelRenderer(this, 0, 6)).setRotationPoint(0.0f, 3.0f, 0.0f);
        this.tentacle555.addBox(-1.0f, 0.0f, -1.0f, 2, 4, 2, 0.0f);
        (this.tentacle88 = new ModelRenderer(this, 0, 3)).setRotationPoint(0.0f, 3.0f, 0.0f);
        this.tentacle88.addBox(-1.0f, 0.0f, -1.0f, 2, 3, 2, 0.0f);
        (this.tentacle6 = new ModelRenderer(this, 0, 0)).setRotationPoint(5.0f, 7.0f, 0.0f);
        this.tentacle6.addBox(-1.0f, 0.0f, -1.0f, 2, 3, 2, 0.0f);
        (this.tentacle1 = new ModelRenderer(this, 0, 0)).setRotationPoint(5.0f, 7.0f, -5.0f);
        this.tentacle1.addBox(-1.0f, 0.0f, -1.0f, 2, 3, 2, 0.0f);
        (this.tentacle11 = new ModelRenderer(this, 0, 3)).setRotationPoint(0.0f, 3.0f, 0.0f);
        this.tentacle11.addBox(-1.0f, 0.0f, -1.0f, 2, 3, 2, 0.0f);
        (this.tentacle444 = new ModelRenderer(this, 0, 6)).setRotationPoint(0.0f, 3.0f, 0.0f);
        this.tentacle444.addBox(-1.0f, 0.0f, -1.0f, 2, 4, 2, 0.0f);
        (this.body = new ModelRenderer(this, 0, 0)).setRotationPoint(0.0f, 16.0f, 0.0f);
        this.body.addBox(-8.0f, -8.0f, -8.0f, 16, 16, 16, 0.0f);
        (this.tentacle777 = new ModelRenderer(this, 0, 6)).setRotationPoint(0.0f, 3.0f, 0.0f);
        this.tentacle777.addBox(-1.0f, 0.0f, -1.0f, 2, 4, 2, 0.0f);
        (this.tentacle7 = new ModelRenderer(this, 0, 0)).setRotationPoint(5.0f, 7.0f, 5.0f);
        this.tentacle7.addBox(-1.0f, 0.0f, -1.0f, 2, 3, 2, 0.0f);
        (this.tentacle8 = new ModelRenderer(this, 0, 0)).setRotationPoint(0.0f, 7.0f, 5.0f);
        this.tentacle8.addBox(-1.0f, 0.0f, -1.0f, 2, 3, 2, 0.0f);
        (this.tentacle888 = new ModelRenderer(this, 0, 6)).setRotationPoint(0.0f, 3.0f, 0.0f);
        this.tentacle888.addBox(-1.0f, 0.0f, -1.0f, 2, 4, 2, 0.0f);
        (this.tentacle222 = new ModelRenderer(this, 0, 6)).setRotationPoint(0.0f, 3.0f, 0.0f);
        this.tentacle222.addBox(-1.0f, 0.0f, -1.0f, 2, 4, 2, 0.0f);
        (this.tentacle33 = new ModelRenderer(this, 0, 3)).setRotationPoint(0.0f, 3.0f, 0.0f);
        this.tentacle33.addBox(-1.0f, 0.0f, -1.0f, 2, 3, 2, 0.0f);
        (this.tentacle2 = new ModelRenderer(this, 0, 0)).setRotationPoint(0.0f, 7.0f, -5.0f);
        this.tentacle2.addBox(-1.0f, 0.0f, -1.0f, 2, 3, 2, 0.0f);
        (this.tentacle3 = new ModelRenderer(this, 0, 0)).setRotationPoint(-5.0f, 7.0f, -5.0f);
        this.tentacle3.addBox(-1.0f, 0.0f, -1.0f, 2, 3, 2, 0.0f);
        (this.tentacle44 = new ModelRenderer(this, 0, 3)).setRotationPoint(0.0f, 3.0f, 0.0f);
        this.tentacle44.addBox(-1.0f, 0.0f, -1.0f, 2, 3, 2, 0.0f);
        (this.tentacle22 = new ModelRenderer(this, 0, 3)).setRotationPoint(0.0f, 3.0f, 0.0f);
        this.tentacle22.addBox(-1.0f, 0.0f, -1.0f, 2, 3, 2, 0.0f);
        (this.tentacle99 = new ModelRenderer(this, 0, 3)).setRotationPoint(0.0f, 3.0f, 0.0f);
        this.tentacle99.addBox(-1.0f, 0.0f, -1.0f, 2, 3, 2, 0.0f);
        (this.tentacle5 = new ModelRenderer(this, 0, 0)).setRotationPoint(0.0f, 7.0f, 0.0f);
        this.tentacle5.addBox(-1.0f, 0.0f, -1.0f, 2, 3, 2, 0.0f);
        (this.tentacle9 = new ModelRenderer(this, 0, 0)).setRotationPoint(-5.0f, 7.0f, 5.0f);
        this.tentacle9.addBox(-1.0f, 0.0f, -1.0f, 2, 3, 2, 0.0f);
        (this.tentacle999 = new ModelRenderer(this, 0, 6)).setRotationPoint(0.0f, 3.0f, 0.0f);
        this.tentacle999.addBox(-1.0f, 0.0f, -1.0f, 2, 4, 2, 0.0f);
        this.tentacle5.addChild(this.tentacle55);
        this.tentacle66.addChild(this.tentacle666);
        this.tentacle222.addChild(this.tentacle2222);
        this.tentacle11.addChild(this.tentacle111);
        this.tentacle999.addChild(this.tentacle9999);
        this.body.addChild(this.tentacle4);
        this.tentacle777.addChild(this.tentacle7777);
        this.tentacle33.addChild(this.tentacle333);
        this.tentacle7.addChild(this.tentacle77);
        this.tentacle6.addChild(this.tentacle66);
        this.tentacle55.addChild(this.tentacle555);
        this.tentacle8.addChild(this.tentacle88);
        this.body.addChild(this.tentacle6);
        this.body.addChild(this.tentacle1);
        this.tentacle1.addChild(this.tentacle11);
        this.tentacle44.addChild(this.tentacle444);
        this.tentacle77.addChild(this.tentacle777);
        this.body.addChild(this.tentacle7);
        this.body.addChild(this.tentacle8);
        this.tentacle88.addChild(this.tentacle888);
        this.tentacle22.addChild(this.tentacle222);
        this.tentacle3.addChild(this.tentacle33);
        this.body.addChild(this.tentacle2);
        this.body.addChild(this.tentacle3);
        this.tentacle4.addChild(this.tentacle44);
        this.tentacle2.addChild(this.tentacle22);
        this.tentacle9.addChild(this.tentacle99);
        this.body.addChild(this.tentacle5);
        this.body.addChild(this.tentacle9);
        this.tentacle99.addChild(this.tentacle999);
    }
    
    public void render(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
        this.body.render(f5);
        this.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
    }
    
    public void setRotationAngles(final float p_78087_1_, final float p_78087_2_, final float p_78087_3_, final float p_78087_4_, final float p_78087_5_, final float p_78087_6_, final Entity p_78087_7_) {
        final float swing = 0.025f;
        this.body.rotateAngleY = p_78087_4_ / 57.295776f;
        this.body.rotateAngleX = p_78087_5_ / 57.295776f;
        this.tentacle1.rotateAngleX = 0.1f * MathHelper.sin(p_78087_3_ * swing - 1.0f) + 0.5f;
        this.tentacle11.rotateAngleX = 0.2f * MathHelper.sin(p_78087_3_ * swing - 2.0f) + 0.2f;
        this.tentacle111.rotateAngleX = 0.2f * MathHelper.sin(p_78087_3_ * swing - 3.0f) + 0.2f;
        this.tentacle2.rotateAngleX = 0.1f * MathHelper.sin(p_78087_3_ * swing - 1.5f) + 0.5f;
        this.tentacle22.rotateAngleX = 0.2f * MathHelper.sin(p_78087_3_ * swing - 2.5f) + 0.2f;
        this.tentacle222.rotateAngleX = 0.2f * MathHelper.sin(p_78087_3_ * swing - 3.5f) + 0.2f;
        this.tentacle2222.rotateAngleX = 0.2f * MathHelper.sin(p_78087_3_ * swing - 4.5f) + 0.2f;
        this.tentacle3.rotateAngleX = 0.1f * MathHelper.sin(p_78087_3_ * swing - 2.0f) + 0.5f;
        this.tentacle33.rotateAngleX = 0.2f * MathHelper.sin(p_78087_3_ * swing - 3.0f) + 0.2f;
        this.tentacle333.rotateAngleX = 0.2f * MathHelper.sin(p_78087_3_ * swing - 4.0f) + 0.2f;
        this.tentacle4.rotateAngleX = 0.1f * MathHelper.sin(p_78087_3_ * swing - 2.5f) + 0.5f;
        this.tentacle44.rotateAngleX = 0.2f * MathHelper.sin(p_78087_3_ * swing - 3.5f) + 0.2f;
        this.tentacle444.rotateAngleX = 0.2f * MathHelper.sin(p_78087_3_ * swing - 4.5f) + 0.2f;
        this.tentacle5.rotateAngleX = 0.1f * MathHelper.sin(p_78087_3_ * swing - 3.0f) + 0.5f;
        this.tentacle55.rotateAngleX = 0.2f * MathHelper.sin(p_78087_3_ * swing - 4.0f) + 0.2f;
        this.tentacle555.rotateAngleX = 0.2f * MathHelper.sin(p_78087_3_ * swing - 5.0f) + 0.2f;
        this.tentacle6.rotateAngleX = 0.1f * MathHelper.sin(p_78087_3_ * swing - 3.5f) + 0.5f;
        this.tentacle66.rotateAngleX = 0.2f * MathHelper.sin(p_78087_3_ * swing - 4.5f) + 0.2f;
        this.tentacle666.rotateAngleX = 0.2f * MathHelper.sin(p_78087_3_ * swing - 5.5f) + 0.2f;
        this.tentacle7.rotateAngleX = 0.1f * MathHelper.sin(p_78087_3_ * swing - 4.0f) + 0.5f;
        this.tentacle77.rotateAngleX = 0.2f * MathHelper.sin(p_78087_3_ * swing - 5.0f) + 0.2f;
        this.tentacle777.rotateAngleX = 0.2f * MathHelper.sin(p_78087_3_ * swing - 6.0f) + 0.2f;
        this.tentacle7777.rotateAngleX = 0.2f * MathHelper.sin(p_78087_3_ * swing - 7.0f) + 0.2f;
        this.tentacle8.rotateAngleX = 0.1f * MathHelper.sin(p_78087_3_ * swing - 4.5f) + 0.5f;
        this.tentacle88.rotateAngleX = 0.2f * MathHelper.sin(p_78087_3_ * swing - 5.5f) + 0.2f;
        this.tentacle888.rotateAngleX = 0.2f * MathHelper.sin(p_78087_3_ * swing - 6.5f) + 0.2f;
        this.tentacle9.rotateAngleX = 0.1f * MathHelper.sin(p_78087_3_ * swing - 5.0f) + 0.5f;
        this.tentacle99.rotateAngleX = 0.2f * MathHelper.sin(p_78087_3_ * swing - 6.0f) + 0.2f;
        this.tentacle999.rotateAngleX = 0.2f * MathHelper.sin(p_78087_3_ * swing - 7.0f) + 0.2f;
        this.tentacle9999.rotateAngleX = 0.2f * MathHelper.sin(p_78087_3_ * swing - 8.0f) + 0.2f;
    }
}
