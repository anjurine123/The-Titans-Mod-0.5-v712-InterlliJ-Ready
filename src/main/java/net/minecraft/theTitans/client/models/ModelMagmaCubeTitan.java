// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.models;

import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EntityMagmaCubeTitan;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.model.ModelRenderer;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;

@SideOnly(Side.CLIENT)
public class ModelMagmaCubeTitan extends ModelBase
{
    final ModelRenderer[] segments;
    final ModelRenderer core;
    
    public ModelMagmaCubeTitan() {
        this.segments = new ModelRenderer[8];
        for (int i = 0; i < this.segments.length; ++i) {
            byte b0 = 0;
            int j;
            if ((j = i) == 2) {
                b0 = 24;
                j = 10;
            }
            else if (i == 3) {
                b0 = 24;
                j = 19;
            }
            (this.segments[i] = new ModelRenderer(this, b0, j)).addBox(-4.0f, (float)(16 + i), -4.0f, 8, 1, 8);
        }
        (this.core = new ModelRenderer(this, 0, 16)).addBox(-2.0f, 18.0f, -2.0f, 4, 4, 4);
    }
    
    public void setLivingAnimations(final EntityLivingBase p_78086_1_, final float p_78086_2_, final float p_78086_3_, final float p_78086_4_) {
        final EntityMagmaCubeTitan entitymagmacube = (EntityMagmaCubeTitan)p_78086_1_;
        float f3 = entitymagmacube.prevSquishFactor + (entitymagmacube.squishFactor - entitymagmacube.prevSquishFactor) * p_78086_4_;
        if (f3 < 0.0f) {
            f3 = 0.0f;
        }
        for (int i = 0; i < this.segments.length; ++i) {
            this.segments[i].rotationPointY = -(4 - i) * f3 * 1.7f;
        }
    }
    
    public void render(final Entity p_78088_1_, final float p_78088_2_, final float p_78088_3_, final float p_78088_4_, final float p_78088_5_, final float p_78088_6_, final float p_78088_7_) {
        this.setRotationAngles(p_78088_2_, p_78088_3_, p_78088_4_, p_78088_5_, p_78088_6_, p_78088_7_, p_78088_1_);
        this.core.render(p_78088_7_);
        for (ModelRenderer segment : this.segments) {
            segment.render(p_78088_7_);
        }
    }
}
