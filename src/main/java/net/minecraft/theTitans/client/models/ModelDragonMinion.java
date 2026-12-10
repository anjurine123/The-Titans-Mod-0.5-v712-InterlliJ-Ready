// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.models;

import net.minecraft.entity.titan.minion.EntityDragonMinion;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.model.ModelRenderer;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;

@SideOnly(Side.CLIENT)
public class ModelDragonMinion extends ModelBase
{
    private final ModelRenderer head;
    private final ModelRenderer spine;
    private final ModelRenderer jaw;
    private final ModelRenderer body;
    private final ModelRenderer rearLeg;
    private final ModelRenderer frontLeg;
    private final ModelRenderer rearLegTip;
    private final ModelRenderer frontLegTip;
    private final ModelRenderer rearFoot;
    private final ModelRenderer frontFoot;
    private final ModelRenderer wing;
    private final ModelRenderer wingTip;
    private float partialTicks;
    
    public ModelDragonMinion(final float p_i1169_1_) {
        this.textureWidth = 256;
        this.textureHeight = 256;
        this.setTextureOffset("body.body", 0, 0);
        this.setTextureOffset("wing.skin", -56, 88);
        this.setTextureOffset("wingtip.skin", -56, 144);
        this.setTextureOffset("rearleg.main", 0, 0);
        this.setTextureOffset("rearfoot.main", 112, 0);
        this.setTextureOffset("rearlegtip.main", 196, 0);
        this.setTextureOffset("head.upperhead", 112, 30);
        this.setTextureOffset("wing.bone", 112, 88);
        this.setTextureOffset("head.upperlip", 176, 44);
        this.setTextureOffset("jaw.jaw", 176, 65);
        this.setTextureOffset("frontleg.main", 112, 104);
        this.setTextureOffset("wingtip.bone", 112, 136);
        this.setTextureOffset("frontfoot.main", 144, 104);
        this.setTextureOffset("neck.box", 192, 104);
        this.setTextureOffset("frontlegtip.main", 226, 138);
        this.setTextureOffset("body.scale", 220, 53);
        this.setTextureOffset("head.scale", 0, 0);
        this.setTextureOffset("neck.scale", 48, 0);
        this.setTextureOffset("head.nostril", 112, 0);
        final float f1 = -16.0f;
        (this.head = new ModelRenderer(this, "head")).addBox("upperlip", -6.0f, -1.0f, -8.0f + f1, 12, 5, 16);
        this.head.addBox("upperhead", -8.0f, -8.0f, 6.0f + f1, 16, 16, 16);
        this.head.mirror = true;
        this.head.addBox("scale", -5.0f, -12.0f, 12.0f + f1, 2, 4, 6);
        this.head.addBox("nostril", -5.0f, -3.0f, -6.0f + f1, 2, 2, 4);
        this.head.mirror = false;
        this.head.addBox("scale", 3.0f, -12.0f, 12.0f + f1, 2, 4, 6);
        this.head.addBox("nostril", 3.0f, -3.0f, -6.0f + f1, 2, 2, 4);
        (this.jaw = new ModelRenderer(this, "jaw")).setRotationPoint(0.0f, 4.0f, 8.0f + f1);
        this.jaw.addBox("jaw", -6.0f, 0.0f, -16.0f, 12, 4, 16);
        this.head.addChild(this.jaw);
        (this.spine = new ModelRenderer(this, "neck")).addBox("box", -5.0f, -5.0f, -5.0f, 10, 10, 10);
        this.spine.addBox("scale", -1.0f, -9.0f, -3.0f, 2, 4, 6);
        (this.body = new ModelRenderer(this, "body")).setRotationPoint(0.0f, 4.0f, 8.0f);
        this.body.addBox("body", -12.0f, 0.0f, -16.0f, 24, 24, 64);
        this.body.addBox("scale", -1.0f, -6.0f, -10.0f, 2, 6, 12);
        this.body.addBox("scale", -1.0f, -6.0f, 10.0f, 2, 6, 12);
        this.body.addBox("scale", -1.0f, -6.0f, 30.0f, 2, 6, 12);
        (this.wing = new ModelRenderer(this, "wing")).setRotationPoint(-12.0f, 5.0f, 2.0f);
        this.wing.addBox("bone", -56.0f, -4.0f, -4.0f, 56, 8, 8);
        this.wing.addBox("skin", -56.0f, 0.0f, 2.0f, 56, 0, 56);
        (this.wingTip = new ModelRenderer(this, "wingtip")).setRotationPoint(-56.0f, 0.0f, 0.0f);
        this.wingTip.addBox("bone", -56.0f, -2.0f, -2.0f, 56, 4, 4);
        this.wingTip.addBox("skin", -56.0f, 0.0f, 2.0f, 56, 0, 56);
        this.wing.addChild(this.wingTip);
        (this.frontLeg = new ModelRenderer(this, "frontleg")).setRotationPoint(-12.0f, 20.0f, 2.0f);
        this.frontLeg.addBox("main", -4.0f, -4.0f, -4.0f, 8, 24, 8);
        (this.frontLegTip = new ModelRenderer(this, "frontlegtip")).setRotationPoint(0.0f, 20.0f, -1.0f);
        this.frontLegTip.addBox("main", -3.0f, -1.0f, -3.0f, 6, 24, 6);
        this.frontLeg.addChild(this.frontLegTip);
        (this.frontFoot = new ModelRenderer(this, "frontfoot")).setRotationPoint(0.0f, 23.0f, 0.0f);
        this.frontFoot.addBox("main", -4.0f, 0.0f, -12.0f, 8, 4, 16);
        this.frontLegTip.addChild(this.frontFoot);
        (this.rearLeg = new ModelRenderer(this, "rearleg")).setRotationPoint(-16.0f, 16.0f, 42.0f);
        this.rearLeg.addBox("main", -8.0f, -4.0f, -8.0f, 16, 32, 16);
        (this.rearLegTip = new ModelRenderer(this, "rearlegtip")).setRotationPoint(0.0f, 32.0f, -4.0f);
        this.rearLegTip.addBox("main", -6.0f, -2.0f, 0.0f, 12, 32, 12);
        this.rearLeg.addChild(this.rearLegTip);
        (this.rearFoot = new ModelRenderer(this, "rearfoot")).setRotationPoint(0.0f, 31.0f, 4.0f);
        this.rearFoot.addBox("main", -9.0f, 0.0f, -20.0f, 18, 6, 24);
        this.rearLegTip.addChild(this.rearFoot);
    }
    
    public void setLivingAnimations(final EntityLivingBase p_78086_1_, final float p_78086_2_, final float p_78086_3_, final float p_78086_4_) {
        this.partialTicks = p_78086_4_;
    }
    
    public void render(final Entity p_78088_1_, final float p_78088_2_, final float p_78088_3_, final float p_78088_4_, final float p_78088_5_, final float p_78088_6_, final float p_78088_7_) {
        GL11.glPushMatrix();
        final EntityDragonMinion entitydragon = (EntityDragonMinion)p_78088_1_;
        final float f6 = entitydragon.prevAnimTime + (entitydragon.animTime - entitydragon.prevAnimTime) * this.partialTicks;
        this.jaw.rotateAngleX = (float)(Math.sin(f6 * 3.1415927f * 2.0f) + 1.0) * 0.2f;
        float f7 = (float)(Math.sin(f6 * 3.1415927f * 2.0f - 1.0f) + 1.0);
        f7 = (f7 * f7 * 1.0f + f7 * 2.0f) * 0.05f;
        GL11.glTranslatef(0.0f, f7 - 2.0f, -3.0f);
        GL11.glRotatef(f7 * 2.0f, 1.0f, 0.0f, 0.0f);
        float f8 = -30.0f;
        float f9 = 0.0f;
        final float f10 = 1.5f;
        double[] adouble = entitydragon.getMovementOffsets(6, this.partialTicks);
        final float f11 = this.updateRotations(entitydragon.getMovementOffsets(5, this.partialTicks)[0] - entitydragon.getMovementOffsets(10, this.partialTicks)[0]);
        final float f12 = this.updateRotations(entitydragon.getMovementOffsets(5, this.partialTicks)[0] + f11 / 2.0f);
        f8 += 2.0f;
        float f13 = f6 * 3.1415927f * 2.0f;
        f8 = 20.0f;
        float f14 = -12.0f;
        for (int i = 0; i < 5; ++i) {
            final double[] adouble2 = entitydragon.getMovementOffsets(5 - i, this.partialTicks);
            final float f15 = (float)Math.cos(i * 0.45f + f13) * 0.15f;
            this.spine.rotateAngleY = this.updateRotations(adouble2[0] - adouble[0]) * 3.1415927f / 180.0f * f10;
            this.spine.rotateAngleX = f15 + (float)(adouble2[1] - adouble[1]) * 3.1415927f / 180.0f * f10 * 5.0f;
            this.spine.rotateAngleZ = -this.updateRotations(adouble2[0] - f12) * 3.1415927f / 180.0f * f10;
            this.spine.rotationPointY = f8;
            this.spine.rotationPointZ = f14;
            this.spine.rotationPointX = f9;
            f8 += (float)(Math.sin(this.spine.rotateAngleX) * 10.0);
            f14 -= (float)(Math.cos(this.spine.rotateAngleY) * Math.cos(this.spine.rotateAngleX) * 10.0);
            f9 -= (float)(Math.sin(this.spine.rotateAngleY) * Math.cos(this.spine.rotateAngleX) * 10.0);
            this.spine.render(p_78088_7_);
        }
        this.head.rotationPointY = f8;
        this.head.rotationPointZ = f14;
        this.head.rotationPointX = f9;
        double[] adouble3 = entitydragon.getMovementOffsets(0, this.partialTicks);
        this.head.rotateAngleY = this.updateRotations(adouble3[0] - adouble[0]) * 3.1415927f / 180.0f;
        this.head.rotateAngleZ = -this.updateRotations(adouble3[0] - f12) * 3.1415927f / 180.0f;
        this.head.render(p_78088_7_);
        GL11.glPushMatrix();
        GL11.glTranslatef(0.0f, 1.0f, 0.0f);
        GL11.glRotatef(-f11 * f10 * 1.0f, 0.0f, 0.0f, 1.0f);
        GL11.glTranslatef(0.0f, -1.0f, 0.0f);
        this.body.rotateAngleZ = 0.0f;
        this.body.render(p_78088_7_);
        for (int j = 0; j < 2; ++j) {
            GL11.glEnable(2884);
            final float f15 = f6 * 3.1415927f * 2.0f;
            this.wing.rotateAngleX = 0.125f - (float)Math.cos(f15) * 0.2f;
            this.wing.rotateAngleY = 0.25f;
            this.wing.rotateAngleZ = (float)(Math.sin(f15) + 0.125) * 0.8f;
            this.wingTip.rotateAngleZ = -(float)(Math.sin(f15 + 2.0f) + 0.5) * 0.75f;
            this.rearLeg.rotateAngleX = 1.0f + f7 * 0.1f;
            this.rearLegTip.rotateAngleX = 0.5f + f7 * 0.1f;
            this.rearFoot.rotateAngleX = 0.75f + f7 * 0.1f;
            this.frontLeg.rotateAngleX = 1.3f + f7 * 0.1f;
            this.frontLegTip.rotateAngleX = -0.5f - f7 * 0.1f;
            this.frontFoot.rotateAngleX = 0.75f + f7 * 0.1f;
            this.wing.render(p_78088_7_);
            this.frontLeg.render(p_78088_7_);
            this.rearLeg.render(p_78088_7_);
            GL11.glScalef(-1.0f, 1.0f, 1.0f);
            if (j == 0) {
                GL11.glCullFace(1028);
            }
        }
        GL11.glPopMatrix();
        GL11.glCullFace(1029);
        GL11.glDisable(2884);
        float f16 = -(float)Math.sin(f6 * 3.1415927f * 2.0f) * 0.0f;
        f13 = f6 * 3.1415927f * 2.0f;
        f8 = 10.0f;
        f14 = 60.0f;
        f9 = 0.0f;
        adouble = entitydragon.getMovementOffsets(11, this.partialTicks);
        for (int k = 0; k < 12; ++k) {
            adouble3 = entitydragon.getMovementOffsets(12 + k, this.partialTicks);
            f16 += (float)(Math.sin(k * 0.45f + f13) * 0.05000000074505806);
            this.spine.rotateAngleY = (this.updateRotations(adouble3[0] - adouble[0]) * f10 + 180.0f) * 3.1415927f / 180.0f;
            this.spine.rotateAngleX = f16 + (float)(adouble3[1] - adouble[1]) * 3.1415927f / 180.0f * f10 * 5.0f;
            this.spine.rotateAngleZ = this.updateRotations(adouble3[0] - f12) * 3.1415927f / 180.0f * f10;
            this.spine.rotationPointY = f8;
            this.spine.rotationPointZ = f14;
            this.spine.rotationPointX = f9;
            f8 += (float)(Math.sin(this.spine.rotateAngleX) * 10.0);
            f14 -= (float)(Math.cos(this.spine.rotateAngleY) * Math.cos(this.spine.rotateAngleX) * 10.0);
            f9 -= (float)(Math.sin(this.spine.rotateAngleY) * Math.cos(this.spine.rotateAngleX) * 10.0);
            this.spine.render(p_78088_7_);
        }
        GL11.glPopMatrix();
    }
    
    private float updateRotations(double p_78214_1_) {
        while (p_78214_1_ >= 180.0) {
            p_78214_1_ -= 360.0;
        }
        while (p_78214_1_ < -180.0) {
            p_78214_1_ += 360.0;
        }
        return (float)p_78214_1_;
    }
}
