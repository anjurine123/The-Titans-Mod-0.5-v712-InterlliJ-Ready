// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.models;

import net.minecraft.entity.misc.EntityEvilGolem;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;

@SideOnly(Side.CLIENT)
public class ModelEvilGolem extends ModelBase
{
    public final ModelRenderer ironGolemHead;
    public final ModelRenderer ironGolemHead2;
    public final ModelRenderer ironGolemBody;
    public final ModelRenderer ironGolemRightArm;
    public final ModelRenderer ironGolemLeftArm;
    public final ModelRenderer ironGolemLeftLeg;
    public final ModelRenderer ironGolemRightLeg;
    public boolean hasSmallerHead;
    
    public ModelEvilGolem(final float p_i1162_1_, final float p_i1162_2_) {
        final short short1 = 128;
        final short short2 = 128;
        (this.ironGolemHead = new ModelRenderer(this).setTextureSize(short1, short2)).setRotationPoint(0.0f, 0.0f + p_i1162_2_, -2.0f);
        this.ironGolemHead.setTextureOffset(0, 0).addBox(-4.0f, -12.0f, -5.5f, 8, 10, 8, p_i1162_1_);
        this.ironGolemHead.setTextureOffset(24, 0).addBox(-1.0f, -5.0f, -7.5f, 2, 4, 2, p_i1162_1_);
        (this.ironGolemHead2 = new ModelRenderer(this).setTextureSize(short1, short2)).setRotationPoint(0.0f, 0.0f + p_i1162_2_, -2.0f);
        this.ironGolemHead2.setTextureOffset(0, 0).addBox(-4.0f, -10.0f, -5.5f, 8, 8, 8, p_i1162_1_);
        (this.ironGolemBody = new ModelRenderer(this).setTextureSize(short1, short2)).setRotationPoint(0.0f, 0.0f + p_i1162_2_, 0.0f);
        this.ironGolemBody.setTextureOffset(0, 40).addBox(-9.0f, -2.0f, -6.0f, 18, 12, 11, p_i1162_1_);
        this.ironGolemBody.setTextureOffset(0, 70).addBox(-4.5f, 10.0f, -3.0f, 9, 5, 6, p_i1162_1_ + 0.5f);
        (this.ironGolemRightArm = new ModelRenderer(this).setTextureSize(short1, short2)).setRotationPoint(0.0f, -7.0f, 0.0f);
        this.ironGolemRightArm.setTextureOffset(60, 21).addBox(-13.0f, -2.5f, -3.0f, 4, 30, 6, p_i1162_1_);
        (this.ironGolemLeftArm = new ModelRenderer(this).setTextureSize(short1, short2)).setRotationPoint(0.0f, -7.0f, 0.0f);
        this.ironGolemLeftArm.setTextureOffset(60, 58).addBox(9.0f, -2.5f, -3.0f, 4, 30, 6, p_i1162_1_);
        (this.ironGolemLeftLeg = new ModelRenderer(this, 0, 22).setTextureSize(short1, short2)).setRotationPoint(-4.0f, 18.0f + p_i1162_2_, 0.0f);
        this.ironGolemLeftLeg.setTextureOffset(37, 0).addBox(-3.5f, -3.0f, -3.0f, 6, 16, 5, p_i1162_1_);
        this.ironGolemRightLeg = new ModelRenderer(this, 0, 22).setTextureSize(short1, short2);
        this.ironGolemRightLeg.mirror = true;
        this.ironGolemRightLeg.setTextureOffset(60, 0).setRotationPoint(5.0f, 18.0f + p_i1162_2_, 0.0f);
        this.ironGolemRightLeg.addBox(-3.5f, -3.0f, -3.0f, 6, 16, 5, p_i1162_1_);
    }
    
    public void render(final Entity p_78088_1_, final float p_78088_2_, final float p_78088_3_, final float p_78088_4_, final float p_78088_5_, final float p_78088_6_, final float p_78088_7_) {
        this.setRotationAngles(p_78088_2_, p_78088_3_, p_78088_4_, p_78088_5_, p_78088_6_, p_78088_7_, p_78088_1_);
        this.ironGolemHead.render(p_78088_7_);
        this.ironGolemHead2.render(p_78088_7_);
        this.ironGolemBody.render(p_78088_7_);
        this.ironGolemLeftLeg.render(p_78088_7_);
        this.ironGolemRightLeg.render(p_78088_7_);
        this.ironGolemRightArm.render(p_78088_7_);
        this.ironGolemLeftArm.render(p_78088_7_);
    }
    
    public void setRotationAngles(final float p_78087_1_, final float p_78087_2_, final float p_78087_3_, final float p_78087_4_, final float p_78087_5_, final float p_78087_6_, final Entity p_78087_7_) {
        this.ironGolemHead.rotateAngleY = p_78087_4_ / 57.295776f;
        this.ironGolemHead.rotateAngleX = p_78087_5_ / 57.295776f;
        this.ironGolemHead2.rotateAngleY = p_78087_4_ / 57.295776f;
        this.ironGolemHead2.rotateAngleX = p_78087_5_ / 57.295776f;
        this.ironGolemLeftLeg.rotateAngleX = -1.5f * this.func_78172_a(p_78087_1_, 13.0f) * p_78087_2_;
        this.ironGolemRightLeg.rotateAngleX = 1.5f * this.func_78172_a(p_78087_1_, 13.0f) * p_78087_2_;
        this.ironGolemLeftLeg.rotateAngleY = 0.0f;
        this.ironGolemRightLeg.rotateAngleY = 0.0f;
        if (this.hasSmallerHead) {
            this.ironGolemHead.isHidden = true;
            this.ironGolemHead2.isHidden = false;
        }
        else {
            this.ironGolemHead2.isHidden = true;
            this.ironGolemHead.isHidden = false;
        }
    }
    
    public void setLivingAnimations(final EntityLivingBase p_78086_1_, final float p_78086_2_, final float p_78086_3_, final float p_78086_4_) {
        final EntityEvilGolem entityirongolem = (EntityEvilGolem)p_78086_1_;
        final int i = entityirongolem.getAttackTimer();
        if (i > 0) {
            this.ironGolemRightArm.rotateAngleX = -2.0f + 1.5f * this.func_78172_a(i - p_78086_4_, 10.0f);
            this.ironGolemLeftArm.rotateAngleX = -2.0f + 1.5f * this.func_78172_a(i - p_78086_4_, 10.0f);
        }
        else {
            this.ironGolemRightArm.rotateAngleX = (-0.2f + 1.5f * this.func_78172_a(p_78086_2_, 13.0f)) * p_78086_3_;
            this.ironGolemLeftArm.rotateAngleX = (-0.2f - 1.5f * this.func_78172_a(p_78086_2_, 13.0f)) * p_78086_3_;
        }
    }
    
    private float func_78172_a(final float p_78172_1_, final float p_78172_2_) {
        return (Math.abs(p_78172_1_ % p_78172_2_ - p_78172_2_ * 0.5f) - p_78172_2_ * 0.25f) / (p_78172_2_ * 0.25f);
    }
}
