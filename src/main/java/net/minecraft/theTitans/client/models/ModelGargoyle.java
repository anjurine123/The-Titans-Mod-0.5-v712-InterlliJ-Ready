// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.models;

import net.minecraft.entity.titan.EntityGargoyle;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelGargoyle extends ModelBase
{
    public final ModelRenderer Torso;
    public final ModelRenderer Body;
    public final ModelRenderer LeftLeg;
    public final ModelRenderer RightLeg;
    public final ModelRenderer Head;
    public final ModelRenderer RightArm;
    public final ModelRenderer LeftArm;
    public final ModelRenderer RightWing1;
    public final ModelRenderer LeftWing1;
    public final ModelRenderer RightHorn;
    public final ModelRenderer LeftHorn;
    public final ModelRenderer Nose;
    public final ModelRenderer RightArmShoulder;
    public final ModelRenderer LeftArm_1;
    public final ModelRenderer RightWing2;
    public final ModelRenderer RightWingSkin1;
    public final ModelRenderer RightWingSkin2;
    public final ModelRenderer LeftWing2;
    public final ModelRenderer LeftWingSkin1;
    public final ModelRenderer LeftWingSkin2;
    
    public ModelGargoyle() {
        this.textureWidth = 128;
        this.textureHeight = 128;
        (this.RightArm = new ModelRenderer(this, 68, 0)).setRotationPoint(-9.0f, -7.0f, 0.0f);
        this.RightArm.addBox(-5.0f, -2.0f, -3.0f, 6, 20, 6, 0.0f);
        this.LeftArm = new ModelRenderer(this, 68, 0);
        this.LeftArm.mirror = true;
        this.LeftArm.setRotationPoint(9.0f, -7.0f, 0.0f);
        this.LeftArm.addBox(-1.0f, -2.0f, -3.0f, 6, 20, 6, 0.0f);
        (this.RightWing1 = new ModelRenderer(this, 0, 47)).setRotationPoint(-6.0f, -8.0f, 3.0f);
        this.RightWing1.addBox(-12.0f, -1.5f, -1.5f, 12, 3, 3, 0.0f);
        this.setRotateAngle(this.RightWing1, 0.34906584f, 0.34906584f, 0.34906584f);
        (this.RightArmShoulder = new ModelRenderer(this, 68, 0)).setRotationPoint(0.0f, 0.0f, 0.0f);
        this.RightArmShoulder.addBox(-3.0f, -3.0f, -3.0f, 6, 6, 6, 0.0f);
        this.setRotateAngle(this.RightArmShoulder, -0.0f, 1.0471976f, 1.0471976f);
        this.LeftArm_1 = new ModelRenderer(this, 68, 0);
        this.LeftArm_1.mirror = true;
        this.LeftArm_1.setRotationPoint(0.0f, 0.0f, 0.0f);
        this.LeftArm_1.addBox(-3.0f, -3.0f, -3.0f, 6, 6, 6, 0.0f);
        this.setRotateAngle(this.LeftArm_1, 0.0f, -1.0471976f, -1.0471976f);
        this.LeftWingSkin2 = new ModelRenderer(this, 0, 61);
        this.LeftWingSkin2.mirror = true;
        this.LeftWingSkin2.setRotationPoint(0.0f, 0.0f, 0.0f);
        this.LeftWingSkin2.addBox(-12.0f, 0.0f, 0.0f, 12, 8, 0, 0.0f);
        (this.Torso = new ModelRenderer(this, 0, 36)).setRotationPoint(0.0f, 10.0f, 0.0f);
        this.Torso.addBox(-5.0f, -5.0f, -3.0f, 10, 5, 6, 0.5f);
        this.RightWingSkin2 = new ModelRenderer(this, 0, 61);
        this.RightWingSkin2.mirror = true;
        this.RightWingSkin2.setRotationPoint(0.0f, 0.0f, 0.0f);
        this.RightWingSkin2.addBox(-12.0f, 0.0f, 0.0f, 12, 8, 0, 0.0f);
        this.LeftLeg = new ModelRenderer(this, 46, 0);
        this.LeftLeg.mirror = true;
        this.LeftLeg.setRotationPoint(5.0f, 0.0f, 0.0f);
        this.LeftLeg.addBox(-3.0f, 0.0f, -3.0f, 6, 14, 5, 0.0f);
        (this.RightWing2 = new ModelRenderer(this, 0, 47)).setRotationPoint(-12.0f, 0.0f, 0.0f);
        this.RightWing2.addBox(-12.0f, -1.5f, -1.5f, 12, 3, 3, 0.0f);
        this.setRotateAngle(this.RightWing2, 0.0f, 0.0f, -0.17453292f);
        (this.LeftHorn = new ModelRenderer(this, 0, 0)).setRotationPoint(0.0f, 0.0f, 0.0f);
        this.LeftHorn.addBox(1.0f, -12.0f, -3.0f, 2, 4, 2, 0.0f);
        this.RightWingSkin1 = new ModelRenderer(this, 0, 53);
        this.RightWingSkin1.mirror = true;
        this.RightWingSkin1.setRotationPoint(0.0f, 0.0f, 0.0f);
        this.RightWingSkin1.addBox(-12.0f, 0.0f, 0.0f, 12, 8, 0, 0.0f);
        (this.RightLeg = new ModelRenderer(this, 46, 0)).setRotationPoint(-5.0f, 0.0f, 0.0f);
        this.RightLeg.addBox(-3.0f, 0.0f, -3.0f, 6, 14, 5, 0.0f);
        (this.Nose = new ModelRenderer(this, 0, 0)).setRotationPoint(0.0f, 0.0f, 0.0f);
        this.Nose.addBox(-1.0f, -3.0f, -6.0f, 2, 4, 2, 0.0f);
        this.LeftWingSkin1 = new ModelRenderer(this, 0, 53);
        this.LeftWingSkin1.mirror = true;
        this.LeftWingSkin1.setRotationPoint(0.0f, 0.0f, 0.0f);
        this.LeftWingSkin1.addBox(-12.0f, 0.0f, 0.0f, 12, 8, 0, 0.0f);
        (this.Body = new ModelRenderer(this, 0, 16)).setRotationPoint(0.0f, -5.0f, 0.0f);
        this.Body.addBox(-9.0f, -10.0f, -5.0f, 18, 10, 10, 0.0f);
        (this.RightHorn = new ModelRenderer(this, 0, 0)).setRotationPoint(0.0f, 0.0f, 0.0f);
        this.RightHorn.addBox(-3.0f, -12.0f, -3.0f, 2, 4, 2, 0.0f);
        this.LeftWing1 = new ModelRenderer(this, 0, 47);
        this.LeftWing1.mirror = true;
        this.LeftWing1.setRotationPoint(6.0f, -8.0f, 3.0f);
        this.LeftWing1.addBox(-12.0f, -1.5f, -1.5f, 12, 3, 3, 0.0f);
        this.setRotateAngle(this.LeftWing1, -0.34906584f, 2.7925267f, -0.34906584f);
        (this.Head = new ModelRenderer(this, 0, 0)).setRotationPoint(0.0f, -10.0f, -2.0f);
        this.Head.addBox(-4.0f, -8.0f, -4.0f, 8, 8, 8, 0.0f);
        this.LeftWing2 = new ModelRenderer(this, 0, 47);
        this.LeftWing2.mirror = true;
        this.LeftWing2.setRotationPoint(-12.0f, 0.0f, 0.0f);
        this.LeftWing2.addBox(-12.0f, -1.5f, -1.5f, 12, 3, 3, 0.0f);
        this.setRotateAngle(this.LeftWing2, 0.0f, 0.0f, -0.17453292f);
        this.Body.addChild(this.RightArm);
        this.Body.addChild(this.LeftArm);
        this.Body.addChild(this.RightWing1);
        this.RightArm.addChild(this.RightArmShoulder);
        this.LeftArm.addChild(this.LeftArm_1);
        this.LeftWing2.addChild(this.LeftWingSkin2);
        this.RightWing2.addChild(this.RightWingSkin2);
        this.Torso.addChild(this.LeftLeg);
        this.RightWing1.addChild(this.RightWing2);
        this.Head.addChild(this.LeftHorn);
        this.RightWing1.addChild(this.RightWingSkin1);
        this.Torso.addChild(this.RightLeg);
        this.Head.addChild(this.Nose);
        this.LeftWing1.addChild(this.LeftWingSkin1);
        this.Torso.addChild(this.Body);
        this.Head.addChild(this.RightHorn);
        this.Body.addChild(this.LeftWing1);
        this.Body.addChild(this.Head);
        this.LeftWing1.addChild(this.LeftWing2);
    }
    
    public void render(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
        this.setRotationAngles(f, f1, f2, f3, f4, f5, entity);
        this.Torso.render(f5);
    }
    
    public void setRotateAngle(final ModelRenderer modelRenderer, final float x, final float y, final float z) {
        modelRenderer.rotateAngleX = x;
        modelRenderer.rotateAngleY = y;
        modelRenderer.rotateAngleZ = z;
    }
    
    public void setLivingAnimations(final EntityLivingBase p_78086_1_, final float p_78086_2_, final float p_78086_3_, final float p_78086_4_) {
    }
    
    public void setRotationAngles(final float p_78087_1_, final float p_78087_2_, final float p_78087_3_, final float p_78087_4_, final float p_78087_5_, final float p_78087_6_, final Entity p_78087_7_) {
        this.Torso.setRotationPoint(0.0f, 10.0f, 0.0f);
        this.setRotateAngle(this.RightWing1, 0.34906584f, 0.34906584f, 0.34906584f);
        this.setRotateAngle(this.LeftWing1, -0.34906584f, 2.7925267f, -0.34906584f);
        this.setRotateAngle(this.RightWing2, 0.0f, 0.0f, -0.17453292f);
        this.setRotateAngle(this.LeftWing2, 0.0f, 0.0f, -0.17453292f);
        final float f6 = MathHelper.sin(this.onGround * 3.1415927f);
        final float f7 = MathHelper.sin((1.0f - (1.0f - this.onGround) * (1.0f - this.onGround)) * 3.1415927f);
        this.Head.rotateAngleY = p_78087_4_ / 57.295776f;
        this.Head.rotateAngleX = p_78087_5_ / 57.295776f;
        this.RightArm.rotateAngleZ = 0.0f;
        this.LeftArm.rotateAngleZ = 0.0f;
        this.RightArm.rotateAngleX = 0.0f;
        this.LeftArm.rotateAngleX = 0.0f;
        this.RightLeg.rotateAngleX = -1.5f * this.func_78172_a(p_78087_1_, 13.0f) * p_78087_2_;
        this.LeftLeg.rotateAngleX = 1.5f * this.func_78172_a(p_78087_1_, 13.0f) * p_78087_2_;
        final EntityGargoyle entityirongolem = (EntityGargoyle)p_78087_7_;
        final int i = entityirongolem.getAttackTimer();
        final boolean flag = entityirongolem.worldObj.getBlock(MathHelper.floor_double(entityirongolem.posX), MathHelper.floor_double(entityirongolem.boundingBox.minY - 0.5), MathHelper.floor_double(entityirongolem.posZ)) == entityirongolem.getFavoriteBlockToPerch();
        if (i > 0) {
            this.RightArm.rotateAngleX = -2.0f + 1.5f * this.func_78172_a((float)i, 10.0f);
            this.LeftArm.rotateAngleX = -2.0f + 1.5f * this.func_78172_a((float)i, 10.0f);
        }
        else if (entityirongolem.onGround && !entityirongolem.getAggressive()) {
            this.RightArm.rotateAngleX = (-0.2f + 1.5f * this.func_78172_a(p_78087_1_, 13.0f)) * p_78087_2_;
            this.LeftArm.rotateAngleX = (-0.2f - 1.5f * this.func_78172_a(p_78087_1_, 13.0f)) * p_78087_2_;
        }
        this.RightLeg.rotateAngleY = 0.0f;
        this.LeftLeg.rotateAngleY = 0.0f;
        if (!entityirongolem.onGround || entityirongolem.getAggressive()) {
            final ModelRenderer rightWing1 = this.RightWing1;
            rightWing1.rotateAngleY += MathHelper.cos(p_78087_3_ * 0.5f) * 0.5f;
            final ModelRenderer leftWing1 = this.LeftWing1;
            leftWing1.rotateAngleY -= MathHelper.cos(p_78087_3_ * 0.5f) * 0.5f;
            final ModelRenderer rightWing2 = this.RightWing2;
            rightWing2.rotateAngleY += MathHelper.cos(p_78087_3_ * 0.5f - 1.5f);
            final ModelRenderer leftWing2 = this.LeftWing2;
            leftWing2.rotateAngleY -= MathHelper.cos(p_78087_3_ * 0.5f - 1.5f);
            final ModelRenderer head = this.Head;
            head.rotateAngleX -= 1.25f;
            final ModelRenderer rightArm = this.RightArm;
            rightArm.rotateAngleX -= 2.5f - (f6 * 1.2f - f7 * 0.4f);
            final ModelRenderer leftArm = this.LeftArm;
            leftArm.rotateAngleX -= 2.5f - (f6 * 1.2f - f7 * 0.4f);
            this.RightLeg.rotateAngleX = 0.0f;
            this.LeftLeg.rotateAngleX = 0.0f;
        }
        if (flag) {
            final ModelRenderer rightWing3 = this.RightWing1;
            rightWing3.rotateAngleY += 0.5f;
            final ModelRenderer leftWing3 = this.LeftWing1;
            leftWing3.rotateAngleY -= 0.5f;
            final ModelRenderer rightWing4 = this.RightWing2;
            rightWing4.rotateAngleY -= 1.5f;
            final ModelRenderer leftWing4 = this.LeftWing2;
            leftWing4.rotateAngleY += 1.5f;
            final ModelRenderer rightArm2 = this.RightArm;
            rightArm2.rotateAngleX -= 0.75f;
            final ModelRenderer leftArm2 = this.LeftArm;
            leftArm2.rotateAngleX -= 0.75f;
            final ModelRenderer rightArm3 = this.RightArm;
            rightArm3.rotateAngleZ -= 0.5f;
            final ModelRenderer leftArm3 = this.LeftArm;
            leftArm3.rotateAngleZ += 0.5f;
            this.RightLeg.rotateAngleX = -0.75f;
            this.LeftLeg.rotateAngleX = -0.75f;
            this.Torso.rotationPointY = 18.0f;
            this.Torso.rotateAngleX = 1.25f;
            final ModelRenderer head2 = this.Head;
            head2.rotateAngleX -= 1.25f;
        }
        else {
            this.Torso.rotateAngleX = 0.0f;
        }
    }
    
    private float func_78172_a(final float p_78172_1_, final float p_78172_2_) {
        return (Math.abs(p_78172_1_ % p_78172_2_ - p_78172_2_ * 0.5f) - p_78172_2_ * 0.25f) / (p_78172_2_ * 0.25f);
    }
}
