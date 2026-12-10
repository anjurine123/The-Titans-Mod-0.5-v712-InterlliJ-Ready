// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.models;

import net.minecraft.client.model.ModelRenderer;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.misc.EntityMagicUser;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelBiped;

public class ModelSpellcaster extends ModelBiped
{
    public boolean castingSpell;
    
    public ModelSpellcaster() {
        super(0.0f);
    }
    
    public void setRotationAngles(final float p_78087_1_, final float p_78087_2_, final float p_78087_3_, final float p_78087_4_, final float p_78087_5_, final float p_78087_6_, final Entity p_78087_7_) {
        final EntityMagicUser entity = (EntityMagicUser)p_78087_7_;
        this.castingSpell = entity.isCastingSpell();
        if (entity.getMobType() == 1) {
            this.aimedBow = true;
        }
        super.setRotationAngles(p_78087_1_, p_78087_2_, p_78087_3_, p_78087_4_, p_78087_5_, p_78087_6_, p_78087_7_);
        if (entity.getMobType() == 0) {
            final float f6 = MathHelper.sin(this.onGround * 3.1415927f);
            final float f7 = MathHelper.sin((1.0f - (1.0f - this.onGround) * (1.0f - this.onGround)) * 3.1415927f);
            this.bipedRightArm.rotateAngleZ = 0.0f;
            this.bipedLeftArm.rotateAngleZ = 0.0f;
            this.bipedRightArm.rotateAngleY = -(0.1f - f6 * 0.6f);
            this.bipedLeftArm.rotateAngleY = 0.1f - f6 * 0.6f;
            this.bipedRightArm.rotateAngleX = -1.5707964f;
            this.bipedLeftArm.rotateAngleX = -1.5707964f;
            final ModelRenderer bipedRightArm = this.bipedRightArm;
            bipedRightArm.rotateAngleX -= f6 * 1.2f - f7 * 0.4f;
            final ModelRenderer bipedLeftArm = this.bipedLeftArm;
            bipedLeftArm.rotateAngleX -= f6 * 1.2f - f7 * 0.4f;
            final ModelRenderer bipedRightArm2 = this.bipedRightArm;
            bipedRightArm2.rotateAngleZ += MathHelper.cos(p_78087_3_ * 0.09f) * 0.05f + 0.05f;
            final ModelRenderer bipedLeftArm2 = this.bipedLeftArm;
            bipedLeftArm2.rotateAngleZ -= MathHelper.cos(p_78087_3_ * 0.09f) * 0.05f + 0.05f;
            final ModelRenderer bipedRightArm3 = this.bipedRightArm;
            bipedRightArm3.rotateAngleX += MathHelper.sin(p_78087_3_ * 0.067f) * 0.05f;
            final ModelRenderer bipedLeftArm3 = this.bipedLeftArm;
            bipedLeftArm3.rotateAngleX -= MathHelper.sin(p_78087_3_ * 0.067f) * 0.05f;
        }
        if (this.castingSpell) {
            MathHelper.cos(p_78087_3_ * 0.1f);
            this.bipedRightArm.rotateAngleX = MathHelper.cos(p_78087_3_ * 0.6662f) * 0.25f;
            this.bipedLeftArm.rotateAngleX = MathHelper.cos(p_78087_3_ * 0.6662f) * 0.25f;
            this.bipedRightArm.rotateAngleZ = 2.3561945f;
            this.bipedLeftArm.rotateAngleZ = -2.3561945f;
            this.bipedRightArm.rotateAngleY = 0.0f;
            this.bipedLeftArm.rotateAngleY = 0.0f;
        }
    }
}
