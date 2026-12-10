// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.models;

import net.minecraft.entity.misc.EntityWraith;
import net.minecraft.util.MathHelper;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelZombie;

public class ModelWraith extends ModelZombie
{
    public final ModelRenderer bipedLowerBody;
    
    public ModelWraith() {
        this(0.0f);
    }
    
    public ModelWraith(final float p_i1148_1_) {
        this(p_i1148_1_, 0.0f, 64, 32);
    }
    
    public ModelWraith(final float p_i1149_1_, final float p_i1149_2_, final int p_i1149_3_, final int p_i1149_4_) {
        super(p_i1149_1_, 0.0f, 64, 64);
        (this.bipedLowerBody = new ModelRenderer(this, 16, 32)).addBox(-4.0f, 0.0f, -2.0f, 8, 12, 4);
        this.bipedLowerBody.setRotationPoint(0.0f, 10.0f, 0.0f);
    }
    
    public void render(final Entity p_78088_1_, final float p_78088_2_, final float p_78088_3_, final float p_78088_4_, final float p_78088_5_, final float p_78088_6_, final float p_78088_7_) {
        this.setRotationAngles(p_78088_2_, p_78088_3_, p_78088_4_, p_78088_5_, p_78088_6_, p_78088_7_, p_78088_1_);
        GL11.glPushMatrix();
        GL11.glTranslatef(0.0f, 0.25f, 0.0f);
        this.bipedHead.render(p_78088_7_);
        this.bipedBody.render(p_78088_7_);
        this.bipedLowerBody.render(p_78088_7_);
        this.bipedRightArm.render(p_78088_7_);
        this.bipedLeftArm.render(p_78088_7_);
        this.bipedHeadwear.render(p_78088_7_);
        GL11.glPopMatrix();
    }
    
    public void setRotationAngles(final float p_78087_1_, final float p_78087_2_, final float p_78087_3_, final float p_78087_4_, final float p_78087_5_, final float p_78087_6_, final Entity p_78087_7_) {
        super.setRotationAngles(p_78087_1_, p_78087_2_, p_78087_3_, p_78087_4_, p_78087_5_, p_78087_6_, p_78087_7_);
        final float f6 = MathHelper.cos(p_78087_3_ * 0.1f);
        this.bipedBody.rotateAngleX = (0.0165f + 0.05f * f6) * 3.1415927f;
        this.bipedLowerBody.setRotationPoint(0.0f, 0.0f + MathHelper.cos(this.bipedBody.rotateAngleX) * 11.0f, 0.0f + MathHelper.sin(this.bipedBody.rotateAngleX) * 11.0f);
        this.bipedLowerBody.rotateAngleX = (0.065f + 0.1f * f6) * 3.1415927f;
        this.bipedLowerBody.rotateAngleY = 0.0f;
        this.bipedLowerBody.rotateAngleZ = 0.0f;
        if (p_78087_7_ instanceof EntityWraith) {
            final EntityWraith zombie = (EntityWraith)p_78087_7_;
            this.isChild = zombie.isChild();
            final float f7 = zombie.limbSwingAmount;
            final ModelRenderer bipedLowerBody = this.bipedLowerBody;
            bipedLowerBody.rotateAngleX += f7;
        }
    }
}
