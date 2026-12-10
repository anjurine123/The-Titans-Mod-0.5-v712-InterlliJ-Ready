// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.models;

import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;

@SideOnly(Side.CLIENT)
public class ModelSlimeTitan extends ModelBase
{
    ModelRenderer slimeBodies;
    ModelRenderer slimeRightEye;
    ModelRenderer slimeLeftEye;
    ModelRenderer slimeMouth;
    
    public ModelSlimeTitan(final int p_i1157_1_) {
        (this.slimeBodies = new ModelRenderer(this, 0, p_i1157_1_)).addBox(-4.0f, 16.0f, -4.0f, 8, 8, 8);
        if (p_i1157_1_ > 0) {
            (this.slimeBodies = new ModelRenderer(this, 0, p_i1157_1_)).addBox(-3.0f, 17.0f, -3.0f, 6, 6, 6);
            (this.slimeRightEye = new ModelRenderer(this, 32, 0)).addBox(-1.0f, -1.0f, -1.0f, 2, 2, 2);
            this.slimeRightEye.setRotationPoint(-2.25f, 19.0f, -2.5f);
            (this.slimeLeftEye = new ModelRenderer(this, 32, 4)).addBox(-1.0f, -1.0f, -1.0f, 2, 2, 2);
            this.slimeLeftEye.setRotationPoint(2.25f, 19.0f, -2.5f);
            (this.slimeMouth = new ModelRenderer(this, 32, 8)).addBox(0.0f, 21.0f, -3.5f, 1, 1, 1);
        }
    }
    
    public void render(final Entity p_78088_1_, final float p_78088_2_, final float p_78088_3_, final float p_78088_4_, final float p_78088_5_, final float p_78088_6_, final float p_78088_7_) {
        this.setRotationAngles(p_78088_2_, p_78088_3_, p_78088_4_, p_78088_5_, p_78088_6_, p_78088_7_, p_78088_1_);
        this.slimeBodies.render(p_78088_7_);
        if (this.slimeRightEye != null) {
            this.slimeRightEye.render(p_78088_7_);
            this.slimeLeftEye.render(p_78088_7_);
            this.slimeMouth.render(p_78088_7_);
        }
    }
    
    public void setRotationAngles(final float p_78087_1_, final float p_78087_2_, final float p_78087_3_, final float p_78087_4_, final float p_78087_5_, final float p_78087_6_, final Entity p_78087_7_) {
        if (this.slimeRightEye != null) {
            this.slimeRightEye.rotateAngleY = p_78087_4_ / 57.295776f;
            this.slimeRightEye.rotateAngleX = p_78087_5_ / 57.295776f;
        }
        if (this.slimeLeftEye != null) {
            this.slimeLeftEye.rotateAngleY = p_78087_4_ / 57.295776f;
            this.slimeLeftEye.rotateAngleX = p_78087_5_ / 57.295776f;
        }
    }
}
