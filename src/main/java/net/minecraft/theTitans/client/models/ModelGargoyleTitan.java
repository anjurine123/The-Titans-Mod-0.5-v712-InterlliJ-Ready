// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.models;

import net.minecraft.util.MathHelper;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.titan.EntityGargoyleTitan;
import net.minecraft.entity.Entity;
import thehippomaster.AnimationAPI.client.Animator;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelGargoyleTitan extends ModelBase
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
    public final ModelRenderer RightHorn1;
    public final ModelRenderer Nose;
    public final ModelRenderer LeftHorn1;
    public final ModelRenderer RightHorn2;
    public final ModelRenderer RightHorn3;
    public final ModelRenderer LeftHorn2;
    public final ModelRenderer LeftHorn3;
    public final ModelRenderer RightArmShoulder;
    public final ModelRenderer RightForearm;
    public final ModelRenderer LeftArmShoulder;
    public final ModelRenderer LeftForearm;
    public final ModelRenderer RightWing2;
    public final ModelRenderer RightWingSkin1;
    public final ModelRenderer RightWingSkin2;
    public final ModelRenderer LeftWing2;
    public final ModelRenderer LeftWingSkin1;
    public final ModelRenderer LeftWingSkin2;
    public final ModelRenderer LeftFoot;
    public final ModelRenderer RightFoot;
    private final Animator animator;
    
    public ModelGargoyleTitan() {
        this.textureWidth = 128;
        this.textureHeight = 128;
        this.LeftForearm = new ModelRenderer(this, 68, 16);
        this.LeftForearm.mirror = true;
        this.LeftForearm.setRotationPoint(2.0f, 8.0f, 0.0f);
        this.LeftForearm.addBox(-3.0f, 0.0f, -3.0f, 6, 10, 6, 0.0f);
        (this.RightHorn3 = new ModelRenderer(this, 0, 0)).setRotationPoint(0.0f, -3.0f, -0.5f);
        this.RightHorn3.addBox(-1.0f, -4.0f, -1.5f, 2, 4, 2, 0.0f);
        this.setRotateAngle(this.RightHorn3, -0.8651597f, 0.0f, -0.091106184f);
        this.LeftLeg = new ModelRenderer(this, 46, 0);
        this.LeftLeg.mirror = true;
        this.LeftLeg.setRotationPoint(5.0f, 0.0f, 0.0f);
        this.LeftLeg.addBox(-3.0f, 0.0f, -3.0f, 6, 7, 5, 0.0f);
        (this.Head = new ModelRenderer(this, 0, 0)).setRotationPoint(0.0f, -10.0f, -2.0f);
        this.Head.addBox(-4.0f, -8.0f, -4.0f, 8, 8, 8, 0.0f);
        this.LeftArmShoulder = new ModelRenderer(this, 68, 0);
        this.LeftArmShoulder.mirror = true;
        this.LeftArmShoulder.setRotationPoint(0.0f, 0.0f, 0.0f);
        this.LeftArmShoulder.addBox(-3.0f, -3.0f, -3.0f, 6, 6, 6, 0.0f);
        this.setRotateAngle(this.LeftArmShoulder, 0.0f, -1.0471976f, -1.0471976f);
        (this.Torso = new ModelRenderer(this, 0, 36)).setRotationPoint(0.0f, 10.0f, 0.0f);
        this.Torso.addBox(-5.0f, -5.0f, -3.0f, 10, 5, 6, 0.5f);
        (this.RightArm = new ModelRenderer(this, 68, 0)).setRotationPoint(-9.0f, -7.0f, 0.0f);
        this.RightArm.addBox(-5.0f, -2.0f, -3.0f, 6, 10, 6, 0.0f);
        (this.Nose = new ModelRenderer(this, 0, 0)).setRotationPoint(0.0f, 0.0f, 0.0f);
        this.Nose.addBox(-1.0f, -3.0f, -6.0f, 2, 4, 2, 0.0f);
        (this.Body = new ModelRenderer(this, 0, 16)).setRotationPoint(0.0f, -5.0f, 0.0f);
        this.Body.addBox(-9.0f, -10.0f, -5.0f, 18, 10, 10, 0.0f);
        this.LeftWing2 = new ModelRenderer(this, 0, 47);
        this.LeftWing2.mirror = true;
        this.LeftWing2.setRotationPoint(-18.0f, 0.0f, 0.0f);
        this.LeftWing2.addBox(-18.0f, -1.5f, -1.5f, 18, 3, 3, 0.0f);
        this.setRotateAngle(this.LeftWing2, 0.0f, 0.0f, -0.17453292f);
        this.LeftFoot = new ModelRenderer(this, 46, 12);
        this.LeftFoot.mirror = true;
        this.LeftFoot.setRotationPoint(0.0f, 7.0f, 0.0f);
        this.LeftFoot.addBox(-3.0f, 0.0f, -3.0f, 6, 7, 5, 0.0f);
        (this.RightHorn1 = new ModelRenderer(this, 0, 0)).setRotationPoint(-2.0f, -7.5f, -1.5f);
        this.RightHorn1.addBox(-1.0f, -4.0f, -1.5f, 2, 4, 2, 0.0f);
        this.setRotateAngle(this.RightHorn1, 0.22759093f, 0.0f, -0.27314404f);
        this.RightWingSkin1 = new ModelRenderer(this, 0, 53);
        this.RightWingSkin1.mirror = true;
        this.RightWingSkin1.setRotationPoint(0.0f, 0.0f, 0.0f);
        this.RightWingSkin1.addBox(-18.0f, 0.0f, 0.0f, 18, 12, 0, 0.0f);
        this.LeftWingSkin2 = new ModelRenderer(this, 0, 65);
        this.LeftWingSkin2.mirror = true;
        this.LeftWingSkin2.setRotationPoint(0.0f, 0.0f, 0.0f);
        this.LeftWingSkin2.addBox(-18.0f, 0.0f, 0.0f, 18, 12, 0, 0.0f);
        (this.RightForearm = new ModelRenderer(this, 68, 16)).setRotationPoint(-2.0f, 8.0f, 0.0f);
        this.RightForearm.addBox(-3.0f, 0.0f, -3.0f, 6, 10, 6, 0.0f);
        this.LeftHorn1 = new ModelRenderer(this, 0, 0);
        this.LeftHorn1.mirror = true;
        this.LeftHorn1.setRotationPoint(2.0f, -7.5f, -1.5f);
        this.LeftHorn1.addBox(-1.0f, -4.0f, -1.5f, 2, 4, 2, 0.0f);
        this.setRotateAngle(this.LeftHorn1, 0.22759093f, 0.0f, 0.27314404f);
        (this.RightWing2 = new ModelRenderer(this, 0, 47)).setRotationPoint(-18.0f, 0.0f, 0.0f);
        this.RightWing2.addBox(-18.0f, -1.5f, -1.5f, 18, 3, 3, 0.0f);
        this.setRotateAngle(this.RightWing2, 0.0f, 0.0f, -0.17453292f);
        this.LeftWingSkin1 = new ModelRenderer(this, 0, 53);
        this.LeftWingSkin1.mirror = true;
        this.LeftWingSkin1.setRotationPoint(0.0f, 0.0f, 0.0f);
        this.LeftWingSkin1.addBox(-18.0f, 0.0f, 0.0f, 18, 12, 0, 0.0f);
        (this.RightLeg = new ModelRenderer(this, 46, 0)).setRotationPoint(-5.0f, 0.0f, 0.0f);
        this.RightLeg.addBox(-3.0f, 0.0f, -3.0f, 6, 7, 5, 0.0f);
        this.LeftWing1 = new ModelRenderer(this, 0, 47);
        this.LeftWing1.mirror = true;
        this.LeftWing1.setRotationPoint(6.0f, -8.0f, 3.0f);
        this.LeftWing1.addBox(-18.0f, -1.5f, -1.5f, 18, 3, 3, 0.0f);
        this.setRotateAngle(this.LeftWing1, -0.34906584f, 2.7925267f, -0.34906584f);
        (this.RightFoot = new ModelRenderer(this, 46, 12)).setRotationPoint(0.0f, 7.0f, 0.0f);
        this.RightFoot.addBox(-3.0f, 0.0f, -3.0f, 6, 7, 5, 0.0f);
        this.LeftArm = new ModelRenderer(this, 68, 0);
        this.LeftArm.mirror = true;
        this.LeftArm.setRotationPoint(9.0f, -7.0f, 0.0f);
        this.LeftArm.addBox(-1.0f, -2.0f, -3.0f, 6, 10, 6, 0.0f);
        (this.RightWing1 = new ModelRenderer(this, 0, 47)).setRotationPoint(-6.0f, -8.0f, 3.0f);
        this.RightWing1.addBox(-18.0f, -1.5f, -1.5f, 18, 3, 3, 0.0f);
        this.setRotateAngle(this.RightWing1, 0.34906584f, 0.34906584f, 0.34906584f);
        (this.RightHorn2 = new ModelRenderer(this, 0, 0)).setRotationPoint(0.0f, -3.0f, -0.5f);
        this.RightHorn2.addBox(-1.0f, -4.0f, -1.5f, 2, 4, 2, 0.0f);
        this.setRotateAngle(this.RightHorn2, -0.68294734f, 0.0f, -0.091106184f);
        (this.RightArmShoulder = new ModelRenderer(this, 68, 0)).setRotationPoint(0.0f, 0.0f, 0.0f);
        this.RightArmShoulder.addBox(-3.0f, -3.0f, -3.0f, 6, 6, 6, 0.0f);
        this.setRotateAngle(this.RightArmShoulder, -0.0f, 1.0471976f, 1.0471976f);
        this.LeftHorn2 = new ModelRenderer(this, 0, 0);
        this.LeftHorn2.mirror = true;
        this.LeftHorn2.setRotationPoint(0.0f, -3.0f, -0.5f);
        this.LeftHorn2.addBox(-1.0f, -4.0f, -1.5f, 2, 4, 2, 0.0f);
        this.setRotateAngle(this.LeftHorn2, -0.68294734f, 0.0f, 0.091106184f);
        this.LeftHorn3 = new ModelRenderer(this, 0, 0);
        this.LeftHorn3.mirror = true;
        this.LeftHorn3.setRotationPoint(0.0f, -3.0f, -0.5f);
        this.LeftHorn3.addBox(-1.0f, -4.0f, -1.5f, 2, 4, 2, 0.0f);
        this.setRotateAngle(this.LeftHorn3, -0.8651597f, 0.0f, 0.091106184f);
        this.RightWingSkin2 = new ModelRenderer(this, 0, 65);
        this.RightWingSkin2.mirror = true;
        this.RightWingSkin2.setRotationPoint(0.0f, 0.0f, 0.0f);
        this.RightWingSkin2.addBox(-18.0f, 0.0f, 0.0f, 18, 12, 0, 0.0f);
        this.LeftArm.addChild(this.LeftForearm);
        this.RightHorn2.addChild(this.RightHorn3);
        this.Torso.addChild(this.LeftLeg);
        this.Body.addChild(this.Head);
        this.LeftArm.addChild(this.LeftArmShoulder);
        this.Body.addChild(this.RightArm);
        this.Head.addChild(this.Nose);
        this.Torso.addChild(this.Body);
        this.LeftWing1.addChild(this.LeftWing2);
        this.LeftLeg.addChild(this.LeftFoot);
        this.Head.addChild(this.RightHorn1);
        this.RightWing1.addChild(this.RightWingSkin1);
        this.LeftWing2.addChild(this.LeftWingSkin2);
        this.RightArm.addChild(this.RightForearm);
        this.Head.addChild(this.LeftHorn1);
        this.RightWing1.addChild(this.RightWing2);
        this.LeftWing1.addChild(this.LeftWingSkin1);
        this.Torso.addChild(this.RightLeg);
        this.Body.addChild(this.LeftWing1);
        this.RightLeg.addChild(this.RightFoot);
        this.Body.addChild(this.LeftArm);
        this.Body.addChild(this.RightWing1);
        this.RightHorn1.addChild(this.RightHorn2);
        this.RightArm.addChild(this.RightArmShoulder);
        this.LeftHorn1.addChild(this.LeftHorn2);
        this.LeftHorn2.addChild(this.LeftHorn3);
        this.RightWing2.addChild(this.RightWingSkin2);
        this.animator = new Animator(this);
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
    
    public void setAngles() {
        this.Torso.setRotationPoint(0.0f, 10.0f, 0.0f);
        this.RightLeg.setRotationPoint(-5.0f, 0.0f, 0.0f);
        this.LeftLeg.setRotationPoint(5.0f, 0.0f, 0.0f);
        this.setRotateAngle(this.LeftArmShoulder, 0.0f, -1.0471976f, -1.0471976f);
        this.setRotateAngle(this.RightArmShoulder, -0.0f, 1.0471976f, 1.0471976f);
        this.setRotateAngle(this.RightWing1, 0.34906584f, 0.34906584f, 0.34906584f);
        this.setRotateAngle(this.LeftWing1, -0.34906584f, 2.7925267f, -0.34906584f);
        this.setRotateAngle(this.RightWing2, 0.0f, 0.0f, -0.17453292f);
        this.setRotateAngle(this.LeftWing2, 0.0f, 0.0f, -0.17453292f);
        this.setRotateAngle(this.RightHorn1, 0.22759093f, 0.0f, -0.27314404f);
        this.setRotateAngle(this.RightHorn2, -0.68294734f, 0.0f, -0.091106184f);
        this.setRotateAngle(this.RightHorn3, -0.8651597f, 0.0f, -0.091106184f);
        this.setRotateAngle(this.LeftHorn1, 0.22759093f, 0.0f, 0.27314404f);
        this.setRotateAngle(this.LeftHorn2, -0.68294734f, 0.0f, 0.091106184f);
        this.setRotateAngle(this.LeftHorn3, -0.8651597f, 0.0f, 0.091106184f);
    }
    
    public void setRotationAngles(final float p_78087_1_, final float p_78087_2_, final float p_78087_3_, final float p_78087_4_, final float p_78087_5_, final float p_78087_6_, final Entity p_78087_7_) {
        final EntityGargoyleTitan entitytitan = (EntityGargoyleTitan)p_78087_7_;
        this.animator.update(entitytitan);
        this.setAngles();
        if (TheTitans.isApril1st(entitytitan.worldObj)) {
            this.RightArm.rotateAngleZ = 1.5707964f;
            this.LeftArm.rotateAngleZ = -1.5707964f;
        }
        else if (entitytitan.deathTicks <= 0) {
            this.Head.rotateAngleY = p_78087_4_ / 57.295776f;
            this.Head.rotateAngleX = p_78087_5_ / 57.295776f;
            if (entitytitan.getAnimID() == 0) {
                final ModelRenderer rightWing1 = this.RightWing1;
                rightWing1.rotateAngleY += MathHelper.cos(p_78087_3_ * 0.05f) * 0.125f;
                final ModelRenderer leftWing1 = this.LeftWing1;
                leftWing1.rotateAngleY -= MathHelper.cos(p_78087_3_ * 0.05f) * 0.125f;
                final ModelRenderer rightWing2 = this.RightWing2;
                rightWing2.rotateAngleY += MathHelper.cos(p_78087_3_ * 0.05f - 0.2f) * 0.25f;
                final ModelRenderer leftWing2 = this.LeftWing2;
                leftWing2.rotateAngleY -= MathHelper.cos(p_78087_3_ * 0.05f - 0.2f) * 0.25f;
                final ModelRenderer rightWing3 = this.RightWing1;
                rightWing3.rotateAngleY += MathHelper.cos(p_78087_3_ * 0.3331f) * 0.2f * p_78087_2_;
                final ModelRenderer leftWing3 = this.LeftWing1;
                leftWing3.rotateAngleY -= MathHelper.cos(p_78087_3_ * 0.3331f) * 0.2f * p_78087_2_;
                final ModelRenderer rightWing4 = this.RightWing2;
                rightWing4.rotateAngleY += MathHelper.cos(p_78087_3_ * 0.3331f - 0.2f) * 0.2f * p_78087_2_;
                final ModelRenderer leftWing4 = this.LeftWing2;
                leftWing4.rotateAngleY -= MathHelper.cos(p_78087_3_ * 0.3331f - 0.2f) * 0.2f * p_78087_2_;
                this.RightLeg.rotateAngleX = MathHelper.cos(p_78087_1_ * 0.3331f - 0.5f) * 1.25f * p_78087_2_;
                this.LeftLeg.rotateAngleX = MathHelper.cos(p_78087_1_ * 0.3331f + 2.6415927f) * 1.25f * p_78087_2_;
                this.RightFoot.rotateAngleX = MathHelper.cos(p_78087_1_ * 0.3331f + 3.1415927f) * 1.25f * p_78087_2_;
                this.LeftFoot.rotateAngleX = MathHelper.cos(p_78087_1_ * 0.3331f) * 1.25f * p_78087_2_;
                this.RightArm.rotateAngleX = MathHelper.cos(p_78087_1_ * 0.25f + 3.1415927f) * 1.0f * p_78087_2_;
                this.LeftArm.rotateAngleX = MathHelper.cos(p_78087_1_ * 0.25f) * 1.0f * p_78087_2_;
                this.RightForearm.rotateAngleX = MathHelper.cos(p_78087_1_ * 0.25f + 2.1415927f) * 1.0f * p_78087_2_;
                this.LeftForearm.rotateAngleX = MathHelper.cos(p_78087_1_ * 0.25f - 1.0f) * 1.0f * p_78087_2_;
            }
            if (this.RightFoot.rotateAngleX < 0.0f) {
                this.RightFoot.rotateAngleX = 0.0f;
            }
            if (this.LeftFoot.rotateAngleX < 0.0f) {
                this.LeftFoot.rotateAngleX = 0.0f;
            }
            if (this.RightForearm.rotateAngleX > 0.0f) {
                this.RightForearm.rotateAngleX = 0.0f;
            }
            if (this.LeftForearm.rotateAngleX > 0.0f) {
                this.LeftForearm.rotateAngleX = 0.0f;
            }
            if (!entitytitan.onGround) {
                final ModelRenderer rightWing5 = this.RightWing1;
                rightWing5.rotateAngleY += MathHelper.cos(p_78087_3_ * 0.2f);
                final ModelRenderer leftWing5 = this.LeftWing1;
                leftWing5.rotateAngleY -= MathHelper.cos(p_78087_3_ * 0.2f);
                final ModelRenderer rightWing6 = this.RightWing2;
                rightWing6.rotateAngleY += MathHelper.cos(p_78087_3_ * 0.2f - 2.0f);
                final ModelRenderer leftWing6 = this.LeftWing2;
                leftWing6.rotateAngleY -= MathHelper.cos(p_78087_3_ * 0.2f - 2.0f);
                final ModelRenderer torso = this.Torso;
                ++torso.rotateAngleX;
                final ModelRenderer head = this.Head;
                --head.rotateAngleX;
                this.RightArm.rotateAngleX = -0.5f;
                this.LeftArm.rotateAngleX = -0.5f;
                this.RightForearm.rotateAngleX = -0.5f;
                this.LeftForearm.rotateAngleX = -0.5f;
                this.RightLeg.rotateAngleX = 0.5f;
                this.LeftLeg.rotateAngleX = 0.5f;
                this.RightFoot.rotateAngleX = 0.5f;
                this.LeftFoot.rotateAngleX = 0.5f;
            }
            this.RightArm.rotateAngleZ = 0.0f;
            this.LeftArm.rotateAngleZ = 0.0f;
            this.animateAntiTitanAttack();
            this.animateWingBuffet();
            this.animateSlam();
            this.animateMeteor();
            this.animateWaterSpout();
            this.animateLavaSpit();
            this.animateStomp();
            this.animateSwat();
            this.animatePunch();
        }
        else {
            this.RightArm.rotateAngleZ = 1.5707964f;
            this.LeftArm.rotateAngleZ = -1.5707964f;
        }
    }
    
    private void animateAntiTitanAttack() {
        this.animator.setAnim(1);
        this.animator.startPhase(10);
        this.animator.rotate(this.RightWing1, 0.0f, 1.0f, 0.5f);
        this.animator.rotate(this.LeftWing1, 0.0f, -1.0f, -0.5f);
        this.animator.rotate(this.RightWing2, 0.0f, 1.0f, 0.0f);
        this.animator.rotate(this.LeftWing2, 0.0f, -1.0f, 0.0f);
        this.animator.rotate(this.Head, -1.0f, 0.0f, 0.0f);
        this.animator.rotate(this.Body, 1.0f, 0.0f, 0.0f);
        this.animator.rotate(this.RightArm, 2.0f, 0.0f, 0.0f);
        this.animator.rotate(this.LeftArm, 2.0f, 0.0f, 0.0f);
        this.animator.endPhase();
        this.animator.startPhase(10);
        this.animator.rotate(this.RightWing1, 0.0f, -1.0f, -1.0f);
        this.animator.rotate(this.LeftWing1, 0.0f, 1.0f, 1.0f);
        this.animator.rotate(this.RightWing2, 0.0f, -1.0f, 0.0f);
        this.animator.rotate(this.LeftWing2, 0.0f, 1.0f, 0.0f);
        this.animator.rotate(this.Head, 0.0f, 0.0f, 0.0f);
        this.animator.rotate(this.Body, -1.0f, 0.0f, 0.0f);
        this.animator.rotate(this.RightArm, -2.0f, 0.0f, 0.0f);
        this.animator.rotate(this.LeftArm, -2.0f, 0.0f, 0.0f);
        this.animator.endPhase();
        this.animator.resetPhase(10);
    }
    
    private void animateWingBuffet() {
        this.animator.setAnim(2);
        this.animator.startPhase(10);
        this.animator.rotate(this.RightWing1, 0.0f, 1.0f, 0.0f);
        this.animator.rotate(this.LeftWing1, 0.0f, -1.0f, 0.0f);
        this.animator.rotate(this.RightWing2, 0.0f, 1.0f, 0.0f);
        this.animator.rotate(this.LeftWing2, 0.0f, -1.0f, 0.0f);
        this.animator.rotate(this.Head, -1.0f, 0.0f, 0.0f);
        this.animator.rotate(this.Body, 0.5f, 0.0f, 0.0f);
        this.animator.rotate(this.RightArm, -1.0f, 0.5f, 0.5f);
        this.animator.rotate(this.LeftArm, -1.0f, -0.5f, -0.5f);
        this.animator.rotate(this.RightForearm, -1.0f, 0.0f, 0.0f);
        this.animator.rotate(this.LeftForearm, -1.0f, 0.0f, 0.0f);
        this.animator.endPhase();
        this.animator.startPhase(10);
        this.animator.rotate(this.RightWing1, -0.25f, -1.0f, 0.5f);
        this.animator.rotate(this.LeftWing1, 0.25f, 1.0f, -0.5f);
        this.animator.rotate(this.RightWing2, 0.0f, -1.0f, 0.0f);
        this.animator.rotate(this.LeftWing2, 0.0f, 1.0f, 0.0f);
        this.animator.rotate(this.Head, -1.0f, 0.0f, 0.0f);
        this.animator.rotate(this.Body, 0.5f, 0.0f, 0.0f);
        this.animator.rotate(this.RightArm, -1.0f, 0.5f, 0.5f);
        this.animator.rotate(this.LeftArm, -1.0f, -0.5f, -0.5f);
        this.animator.rotate(this.RightForearm, -1.0f, 0.0f, 0.0f);
        this.animator.rotate(this.LeftForearm, -1.0f, 0.0f, 0.0f);
        this.animator.endPhase();
        this.animator.setStationaryPhase(20);
        this.animator.startPhase(10);
        this.animator.rotate(this.RightWing1, 0.0f, -0.75f, -0.5f);
        this.animator.rotate(this.LeftWing1, 0.0f, 0.75f, 0.5f);
        this.animator.rotate(this.RightWing2, 0.0f, -0.75f, 0.0f);
        this.animator.rotate(this.LeftWing2, 0.0f, 0.75f, 0.0f);
        this.animator.rotate(this.Head, -1.0f, 0.0f, 0.0f);
        this.animator.rotate(this.Body, 0.5f, 0.0f, 0.0f);
        this.animator.rotate(this.RightArm, 0.8f, 0.5f, 0.5f);
        this.animator.rotate(this.LeftArm, 0.8f, -0.5f, -0.5f);
        this.animator.rotate(this.RightForearm, -1.6f, 0.0f, 0.0f);
        this.animator.rotate(this.LeftForearm, -1.6f, 0.0f, 0.0f);
        this.animator.endPhase();
        this.animator.startPhase(10);
        this.animator.rotate(this.RightWing1, 0.0f, 0.5f, 0.5f);
        this.animator.rotate(this.LeftWing1, 0.0f, -0.5f, -0.5f);
        this.animator.rotate(this.RightWing2, 0.0f, 0.5f, 0.0f);
        this.animator.rotate(this.LeftWing2, 0.0f, -0.5f, 0.0f);
        this.animator.rotate(this.Head, 0.0f, -0.5f, 0.0f);
        this.animator.rotate(this.Body, 0.0f, 0.5f, 0.0f);
        this.animator.rotate(this.RightArm, -2.0f, 0.0f, 0.0f);
        this.animator.rotate(this.RightForearm, 0.0f, 0.0f, 0.0f);
        this.animator.endPhase();
        this.animator.setStationaryPhase(60);
        this.animator.resetPhase(20);
    }
    
    private void animateSlam() {
        this.animator.setAnim(3);
        this.animator.startPhase(10);
        this.animator.move(this.Torso, 0.0f, 1.0f, 0.0f);
        this.animator.rotate(this.RightWing1, -0.25f, 0.0f, 0.0f);
        this.animator.rotate(this.LeftWing1, -0.25f, 0.0f, 0.0f);
        this.animator.rotate(this.RightLeg, -0.25f, 0.0f, 0.0f);
        this.animator.rotate(this.LeftLeg, -0.25f, 0.0f, 0.0f);
        this.animator.rotate(this.RightFoot, 0.5f, 0.0f, 0.0f);
        this.animator.rotate(this.LeftFoot, 0.5f, 0.0f, 0.0f);
        this.animator.rotate(this.Head, -1.0f, 0.0f, 0.0f);
        this.animator.rotate(this.Body, 0.5f, 0.0f, 0.0f);
        this.animator.rotate(this.RightArm, 0.8f, 0.5f, 0.5f);
        this.animator.rotate(this.LeftArm, 0.8f, -0.5f, -0.5f);
        this.animator.rotate(this.RightForearm, -1.6f, 0.0f, 0.0f);
        this.animator.rotate(this.LeftForearm, -1.6f, 0.0f, 0.0f);
        this.animator.endPhase();
        this.animator.startPhase(15);
        this.animator.move(this.Torso, 0.0f, -1.0f, 0.0f);
        this.animator.rotate(this.RightWing1, 0.0f, -0.5f, 0.25f);
        this.animator.rotate(this.LeftWing1, 0.0f, 0.5f, -0.25f);
        this.animator.rotate(this.RightWing2, 0.0f, -0.5f, 0.0f);
        this.animator.rotate(this.LeftWing2, 0.0f, 0.5f, 0.0f);
        this.animator.rotate(this.RightLeg, -1.6f, 0.2f, 0.0f);
        this.animator.rotate(this.LeftLeg, 0.0f, 0.2f, 0.0f);
        this.animator.rotate(this.RightFoot, 0.9f, 0.0f, 0.0f);
        this.animator.rotate(this.LeftFoot, 0.1f, 0.0f, 0.0f);
        this.animator.rotate(this.Head, 0.75f, 0.0f, 0.0f);
        this.animator.rotate(this.Body, -0.75f, 0.0f, 0.0f);
        this.animator.rotate(this.RightArm, -2.5f, 0.0f, 0.0f);
        this.animator.rotate(this.LeftArm, -2.5f, 0.0f, 0.0f);
        this.animator.rotate(this.RightForearm, -1.0f, 0.0f, 0.0f);
        this.animator.rotate(this.LeftForearm, -1.0f, 0.0f, 0.0f);
        this.animator.endPhase();
        this.animator.startPhase(15);
        this.animator.move(this.Torso, 0.0f, 4.0f, -1.0f);
        this.animator.rotate(this.RightWing1, 0.0f, 0.5f, -0.5f);
        this.animator.rotate(this.LeftWing1, 0.0f, -0.5f, 0.5f);
        this.animator.rotate(this.RightWing2, 0.0f, 0.5f, 0.0f);
        this.animator.rotate(this.LeftWing2, 0.0f, -0.5f, 0.0f);
        this.animator.rotate(this.RightLeg, -1.25f, 0.0f, 0.0f);
        this.animator.rotate(this.LeftLeg, -1.25f, 0.0f, 0.0f);
        this.animator.rotate(this.RightFoot, 0.5f, 0.0f, 0.0f);
        this.animator.rotate(this.LeftFoot, 0.5f, 0.0f, 0.0f);
        this.animator.rotate(this.Head, -2.0f, 0.0f, 0.0f);
        this.animator.rotate(this.Body, 1.0f, 0.0f, 0.0f);
        this.animator.rotate(this.Torso, 1.0f, 0.0f, 0.0f);
        this.animator.rotate(this.RightArm, -1.5f, 0.0f, 0.0f);
        this.animator.rotate(this.LeftArm, -1.5f, 0.0f, 0.0f);
        this.animator.rotate(this.RightForearm, -0.5f, 0.0f, -0.5f);
        this.animator.rotate(this.LeftForearm, -0.5f, 0.0f, 0.5f);
        this.animator.endPhase();
        this.animator.resetPhase(30);
    }
    
    private void animateMeteor() {
        this.animator.setAnim(4);
        this.animator.startPhase(10);
        this.animator.rotate(this.RightWing1, 0.0f, -0.75f, -0.5f);
        this.animator.rotate(this.LeftWing1, 0.0f, 0.75f, 0.5f);
        this.animator.rotate(this.RightWing2, 0.0f, -0.75f, 0.0f);
        this.animator.rotate(this.LeftWing2, 0.0f, 0.75f, 0.0f);
        this.animator.rotate(this.Head, -1.0f, 0.0f, 0.0f);
        this.animator.rotate(this.Body, 0.5f, 0.0f, 0.0f);
        this.animator.rotate(this.RightArm, 0.8f, 0.5f, 0.5f);
        this.animator.rotate(this.LeftArm, 0.8f, -0.5f, -0.5f);
        this.animator.rotate(this.RightForearm, -1.6f, 0.0f, 0.0f);
        this.animator.rotate(this.LeftForearm, -1.6f, 0.0f, 0.0f);
        this.animator.endPhase();
        this.animator.startPhase(10);
        this.animator.rotate(this.RightWing1, 0.0f, 0.5f, 0.5f);
        this.animator.rotate(this.LeftWing1, 0.0f, -0.5f, -0.5f);
        this.animator.rotate(this.RightWing2, 0.0f, 0.5f, 0.0f);
        this.animator.rotate(this.LeftWing2, 0.0f, -0.5f, 0.0f);
        this.animator.rotate(this.Head, 0.0f, -0.5f, 0.0f);
        this.animator.rotate(this.Body, 0.0f, 0.5f, 0.0f);
        this.animator.rotate(this.RightArm, -2.0f, 0.0f, 0.0f);
        this.animator.rotate(this.RightForearm, 0.0f, 0.0f, 0.0f);
        this.animator.endPhase();
        this.animator.setStationaryPhase(60);
        this.animator.resetPhase(20);
    }
    
    private void animateWaterSpout() {
        this.animator.setAnim(5);
        this.animator.startPhase(20);
        this.animator.rotate(this.RightWing1, 0.0f, -0.75f, -0.5f);
        this.animator.rotate(this.LeftWing1, 0.0f, 0.75f, 0.5f);
        this.animator.rotate(this.RightWing2, 0.0f, -0.75f, 0.0f);
        this.animator.rotate(this.LeftWing2, 0.0f, 0.75f, 0.0f);
        this.animator.rotate(this.Head, -1.0f, 0.0f, 0.0f);
        this.animator.rotate(this.Body, 0.5f, 0.0f, 0.0f);
        this.animator.rotate(this.RightArm, 0.8f, 0.5f, 0.5f);
        this.animator.rotate(this.LeftArm, 0.8f, -0.5f, -0.5f);
        this.animator.rotate(this.RightForearm, -1.6f, 0.0f, 0.0f);
        this.animator.rotate(this.LeftForearm, -1.6f, 0.0f, 0.0f);
        this.animator.endPhase();
        this.animator.startPhase(20);
        this.animator.rotate(this.RightWing1, 0.0f, 0.5f, 0.5f);
        this.animator.rotate(this.LeftWing1, 0.0f, -0.5f, -0.5f);
        this.animator.rotate(this.RightWing2, 0.0f, 0.5f, 0.0f);
        this.animator.rotate(this.LeftWing2, 0.0f, -0.5f, 0.0f);
        this.animator.rotate(this.Nose, -1.0f, 0.0f, 0.0f);
        this.animator.rotate(this.Head, -1.0f, 0.0f, 0.0f);
        this.animator.rotate(this.Body, 1.5f, 0.0f, 0.0f);
        this.animator.rotate(this.RightArm, 0.5f, 0.5f, 0.5f);
        this.animator.rotate(this.LeftArm, 0.5f, -0.5f, -0.5f);
        this.animator.rotate(this.RightForearm, -1.0f, 0.0f, 0.0f);
        this.animator.rotate(this.LeftForearm, -1.0f, 0.0f, 0.0f);
        this.animator.endPhase();
        this.animator.resetPhase(20);
    }
    
    private void animateLavaSpit() {
        this.animator.setAnim(6);
        this.animator.startPhase(20);
        this.animator.rotate(this.RightWing1, 0.0f, -0.75f, -0.5f);
        this.animator.rotate(this.LeftWing1, 0.0f, 0.75f, 0.5f);
        this.animator.rotate(this.RightWing2, 0.0f, -0.75f, 0.0f);
        this.animator.rotate(this.LeftWing2, 0.0f, 0.75f, 0.0f);
        this.animator.rotate(this.Head, -1.0f, 0.0f, 0.0f);
        this.animator.rotate(this.Body, 0.5f, 0.0f, 0.0f);
        this.animator.rotate(this.RightArm, 0.8f, 0.5f, 0.5f);
        this.animator.rotate(this.LeftArm, 0.8f, -0.5f, -0.5f);
        this.animator.rotate(this.RightForearm, -1.6f, 0.0f, 0.0f);
        this.animator.rotate(this.LeftForearm, -1.6f, 0.0f, 0.0f);
        this.animator.endPhase();
        this.animator.startPhase(5);
        this.animator.rotate(this.RightWing1, 0.0f, -0.75f, -0.5f);
        this.animator.rotate(this.LeftWing1, 0.0f, 0.75f, 0.5f);
        this.animator.rotate(this.RightWing2, 0.0f, -0.75f, 0.0f);
        this.animator.rotate(this.LeftWing2, 0.0f, 0.75f, 0.0f);
        this.animator.rotate(this.Head, -1.0f, 0.0f, 0.0f);
        this.animator.rotate(this.Body, 0.75f, 0.0f, 0.0f);
        this.animator.rotate(this.RightArm, 0.8f, 0.5f, 0.5f);
        this.animator.rotate(this.LeftArm, 0.8f, -0.5f, -0.5f);
        this.animator.rotate(this.RightForearm, -1.6f, 0.0f, 0.0f);
        this.animator.rotate(this.LeftForearm, -1.6f, 0.0f, 0.0f);
        this.animator.endPhase();
        this.animator.startPhase(5);
        this.animator.rotate(this.RightWing1, 0.0f, -0.75f, -0.5f);
        this.animator.rotate(this.LeftWing1, 0.0f, 0.75f, 0.5f);
        this.animator.rotate(this.RightWing2, 0.0f, -0.75f, 0.0f);
        this.animator.rotate(this.LeftWing2, 0.0f, 0.75f, 0.0f);
        this.animator.rotate(this.Head, -1.0f, 0.0f, 0.0f);
        this.animator.rotate(this.Body, 0.5f, 0.0f, 0.0f);
        this.animator.rotate(this.RightArm, 0.8f, 0.5f, 0.5f);
        this.animator.rotate(this.LeftArm, 0.8f, -0.5f, -0.5f);
        this.animator.rotate(this.RightForearm, -1.6f, 0.0f, 0.0f);
        this.animator.rotate(this.LeftForearm, -1.6f, 0.0f, 0.0f);
        this.animator.endPhase();
        this.animator.setStationaryPhase(10);
        this.animator.resetPhase(20);
    }
    
    private void animateStomp() {
        this.animator.setAnim(7);
        this.animator.startPhase(25);
        this.animator.rotate(this.RightLeg, -0.25f, 0.0f, 0.0f);
        this.animator.rotate(this.LeftLeg, -0.25f, 0.0f, 0.0f);
        this.animator.rotate(this.RightFoot, 0.5f, 0.0f, 0.0f);
        this.animator.rotate(this.LeftFoot, 0.5f, 0.0f, 0.0f);
        this.animator.rotate(this.Head, -1.0f, 0.0f, 0.0f);
        this.animator.rotate(this.Body, 1.0f, 0.0f, 0.0f);
        this.animator.rotate(this.RightArm, 0.8f, 0.5f, 0.5f);
        this.animator.rotate(this.LeftArm, 0.8f, -0.5f, -0.5f);
        this.animator.rotate(this.RightForearm, -1.6f, 0.0f, 0.0f);
        this.animator.rotate(this.LeftForearm, -1.6f, 0.0f, 0.0f);
        this.animator.endPhase();
        this.animator.startPhase(25);
        this.animator.rotate(this.RightLeg, -2.0f, 0.2f, 0.75f);
        this.animator.rotate(this.LeftLeg, 0.0f, 0.2f, 0.0f);
        this.animator.rotate(this.RightFoot, 1.5f, 0.0f, -0.5f);
        this.animator.rotate(this.LeftFoot, 0.0f, 0.0f, 0.0f);
        this.animator.rotate(this.Head, 1.0f, 0.0f, 0.5f);
        this.animator.rotate(this.Body, -1.0f, 0.0f, 0.25f);
        this.animator.rotate(this.RightArm, -0.75f, 0.0f, 0.5f);
        this.animator.rotate(this.LeftArm, -0.75f, 0.0f, -0.5f);
        this.animator.rotate(this.RightForearm, -0.3f, 0.0f, 0.0f);
        this.animator.rotate(this.LeftForearm, -0.3f, 0.0f, 0.0f);
        this.animator.endPhase();
        this.animator.startPhase(20);
        this.animator.rotate(this.RightWing1, -0.25f, -1.0f, 0.5f);
        this.animator.rotate(this.LeftWing1, 0.25f, 1.0f, -0.5f);
        this.animator.rotate(this.RightWing2, 0.0f, -1.0f, 0.0f);
        this.animator.rotate(this.LeftWing2, 0.0f, 1.0f, 0.0f);
        this.animator.rotate(this.RightLeg, -0.5f, 0.5f, 0.0f);
        this.animator.rotate(this.LeftLeg, 0.0f, 0.0f, 0.0f);
        this.animator.rotate(this.RightFoot, 0.5f, 0.0f, 0.0f);
        this.animator.rotate(this.LeftFoot, 0.1f, 0.0f, 0.0f);
        this.animator.rotate(this.Head, 0.5f, 0.0f, 0.5f);
        this.animator.rotate(this.Body, 0.5f, 0.0f, -0.4f);
        this.animator.rotate(this.RightArm, -0.75f, 0.0f, 0.5f);
        this.animator.rotate(this.LeftArm, -0.75f, 0.0f, -0.5f);
        this.animator.rotate(this.RightForearm, -0.3f, 0.0f, 0.0f);
        this.animator.rotate(this.LeftForearm, -0.3f, 0.0f, 0.0f);
        this.animator.endPhase();
        this.animator.setStationaryPhase(5);
        this.animator.startPhase(20);
        this.animator.rotate(this.RightLeg, 0.0f, 0.0f, 0.0f);
        this.animator.rotate(this.LeftLeg, -2.0f, 0.0f, -0.75f);
        this.animator.rotate(this.RightFoot, 0.0f, 0.0f, 0.0f);
        this.animator.rotate(this.LeftFoot, 1.5f, 0.0f, 0.5f);
        this.animator.rotate(this.Head, 1.0f, 0.0f, -0.5f);
        this.animator.rotate(this.Body, -1.0f, 0.0f, -0.25f);
        this.animator.rotate(this.RightArm, 0.8f, 0.0f, 0.5f);
        this.animator.rotate(this.LeftArm, 0.8f, 0.0f, -0.5f);
        this.animator.rotate(this.RightForearm, -0.8f, 0.0f, 0.0f);
        this.animator.rotate(this.LeftForearm, -0.8f, 0.0f, 0.0f);
        this.animator.endPhase();
        this.animator.startPhase(20);
        this.animator.rotate(this.RightWing1, -0.25f, -1.0f, 0.5f);
        this.animator.rotate(this.LeftWing1, 0.25f, 1.0f, -0.5f);
        this.animator.rotate(this.RightWing2, 0.0f, -1.0f, 0.0f);
        this.animator.rotate(this.LeftWing2, 0.0f, 1.0f, 0.0f);
        this.animator.rotate(this.RightLeg, 0.0f, 0.0f, 0.0f);
        this.animator.rotate(this.LeftLeg, -0.5f, -0.5f, 0.0f);
        this.animator.rotate(this.RightFoot, 0.0f, 0.0f, 0.0f);
        this.animator.rotate(this.LeftFoot, 0.5f, 0.0f, 0.0f);
        this.animator.rotate(this.Head, 0.5f, 0.0f, -0.5f);
        this.animator.rotate(this.Body, 0.5f, 0.0f, 0.4f);
        this.animator.rotate(this.RightArm, 0.75f, 0.0f, 0.5f);
        this.animator.rotate(this.LeftArm, 0.75f, 0.0f, -0.5f);
        this.animator.rotate(this.RightForearm, -0.75f, 0.0f, 0.0f);
        this.animator.rotate(this.LeftForearm, -0.75f, 0.0f, 0.0f);
        this.animator.endPhase();
        this.animator.setStationaryPhase(20);
        this.animator.resetPhase(20);
    }
    
    private void animateSwat() {
        this.animator.setAnim(8);
        this.animator.startPhase(20);
        this.animator.move(this.Torso, 0.0f, 2.0f, 0.0f);
        this.animator.rotate(this.RightLeg, -0.5f, 0.25f, 0.0f);
        this.animator.rotate(this.LeftLeg, -0.5f, -0.25f, 0.0f);
        this.animator.rotate(this.RightFoot, 1.0f, 0.0f, 0.0f);
        this.animator.rotate(this.LeftFoot, 1.0f, 0.0f, 0.0f);
        this.animator.rotate(this.Head, -1.5f, 1.0f, 0.0f);
        this.animator.rotate(this.LeftArm, -2.0f, 0.75f, 1.5f);
        this.animator.rotate(this.LeftForearm, 0.0f, 0.0f, 0.0f);
        this.animator.rotate(this.Body, 1.5f, -1.0f, 0.0f);
        this.animator.endPhase();
        this.animator.startPhase(20);
        this.animator.move(this.Torso, 0.0f, 6.0f, 0.0f);
        this.animator.rotate(this.RightLeg, -1.0f, 0.5f, 0.0f);
        this.animator.rotate(this.LeftLeg, -1.0f, -0.5f, 0.0f);
        this.animator.rotate(this.RightFoot, 2.0f, 0.0f, 0.0f);
        this.animator.rotate(this.LeftFoot, 2.0f, 0.0f, 0.0f);
        this.animator.rotate(this.Head, -2.0f, 0.0f, 0.0f);
        this.animator.rotate(this.LeftArm, -2.0f, -1.25f, -1.5f);
        this.animator.rotate(this.LeftForearm, -1.0f, 0.0f, 0.0f);
        this.animator.rotate(this.Body, 2.25f, 1.0f, 0.0f);
        this.animator.endPhase();
        this.animator.resetPhase(20);
    }
    
    private void animatePunch() {
        this.animator.setAnim(9);
        this.animator.startPhase(20);
        this.animator.rotate(this.Head, 0.5f, 0.0f, 0.0f);
        this.animator.rotate(this.Body, 0.6f, 0.0f, 0.0f);
        this.animator.endPhase();
        this.animator.startPhase(20);
        this.animator.rotate(this.Body, 0.0f, 0.0f, 0.5f);
        this.animator.rotate(this.Head, 0.5f, 0.0f, 0.0f);
        this.animator.rotate(this.LeftArm, -2.5f, 0.0f, 0.5f);
        this.animator.rotate(this.LeftForearm, -1.0f, 0.0f, 0.0f);
        this.animator.rotate(this.RightArm, 0.75f, 0.0f, 0.0f);
        this.animator.rotate(this.RightForearm, -1.5f, 0.0f, 0.0f);
        this.animator.endPhase();
        this.animator.startPhase(20);
        this.animator.move(this.Torso, 0.0f, 4.0f, 0.0f);
        this.animator.rotate(this.RightLeg, -1.0f, 0.5f, 0.0f);
        this.animator.rotate(this.LeftLeg, -1.0f, -0.5f, 0.0f);
        this.animator.rotate(this.RightFoot, 2.0f, 0.0f, 0.0f);
        this.animator.rotate(this.LeftFoot, 2.0f, 0.0f, 0.0f);
        this.animator.rotate(this.Head, -1.0f, 0.0f, 0.0f);
        this.animator.rotate(this.Body, 2.0f, 0.0f, 0.0f);
        this.animator.rotate(this.RightArm, -2.0f, 0.0f, 0.0f);
        this.animator.rotate(this.RightForearm, 0.0f, 0.0f, 0.0f);
        this.animator.rotate(this.LeftArm, -1.5f, 0.0f, 0.0f);
        this.animator.rotate(this.LeftForearm, -0.5f, 0.0f, 0.5f);
        this.animator.endPhase();
        this.animator.setStationaryPhase(20);
        this.animator.resetPhase(20);
    }
}
