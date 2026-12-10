// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.models;

import net.minecraft.entity.titan.EntityWitherzilla;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;

@SideOnly(Side.CLIENT)
public class ModelWitherzilla extends ModelBase
{
    private final ModelRenderer[] spine;
    public final ModelRenderer[] heads;
    
    public ModelWitherzilla() {
        this.textureWidth = 64;
        this.textureHeight = 64;
        this.spine = new ModelRenderer[3];
        (this.spine[0] = new ModelRenderer(this, 0, 16)).addBox(-10.0f, 3.9f, -0.5f, 20, 3, 3);
        (this.spine[1] = new ModelRenderer(this).setTextureSize(this.textureWidth, this.textureHeight)).setRotationPoint(-2.0f, 6.9f, -0.5f);
        this.spine[1].setTextureOffset(0, 22).addBox(0.0f, 0.0f, 0.0f, 3, 10, 3);
        this.spine[1].setTextureOffset(24, 22).addBox(-4.0f, 1.5f, 0.5f, 11, 2, 2);
        this.spine[1].setTextureOffset(24, 22).addBox(-4.0f, 4.0f, 0.5f, 11, 2, 2);
        this.spine[1].setTextureOffset(24, 22).addBox(-4.0f, 6.5f, 0.5f, 11, 2, 2);
        (this.spine[2] = new ModelRenderer(this, 12, 22)).addBox(0.0f, 0.0f, 0.0f, 3, 6, 3);
        this.heads = new ModelRenderer[3];
        (this.heads[0] = new ModelRenderer(this, 0, 0)).addBox(-4.0f, -4.0f, -4.0f, 8, 8, 8);
        (this.heads[1] = new ModelRenderer(this, 32, 0)).addBox(-3.0f, -3.0f, -3.0f, 6, 6, 6);
        (this.heads[2] = new ModelRenderer(this, 32, 0)).addBox(-3.0f, -3.0f, -3.0f, 6, 6, 6);
    }
    
    public int func_82903_a() {
        return 32;
    }
    
    public void render(final Entity p_78088_1_, final float p_78088_2_, final float p_78088_3_, final float p_78088_4_, final float p_78088_5_, final float p_78088_6_, final float p_78088_7_) {
        this.setRotationAngles(p_78088_2_, p_78088_3_, p_78088_4_, p_78088_5_, p_78088_6_, p_78088_7_, p_78088_1_);
        for (final ModelRenderer modelrenderer : this.heads) {
            modelrenderer.render(p_78088_7_);
        }
        for (final ModelRenderer modelrenderer : this.spine) {
            modelrenderer.render(p_78088_7_);
        }
    }
    
    public void setRotationAngles(final float p_78087_1_, final float p_78087_2_, final float p_78087_3_, final float p_78087_4_, final float p_78087_5_, final float p_78087_6_, final Entity p_78087_7_) {
        this.heads[0].setRotationPoint(0.0f, 3.0f, 0.0f);
        this.heads[1].setRotationPoint(-10.0f, 7.0f, 0.0f);
        this.heads[2].setRotationPoint(10.0f, 7.0f, 0.0f);
        this.spine[0].setRotationPoint(0.0f, 3.0f, 0.0f);
        this.spine[1].setRotationPoint(-2.0f, 9.9f, -0.5f);
        float f6 = MathHelper.cos(p_78087_3_ * 0.05f);
        this.spine[1].rotateAngleX = (0.065f + 0.025f * f6) * 3.1415927f;
        this.spine[2].setRotationPoint(-2.0f, 9.9f + MathHelper.cos(this.spine[1].rotateAngleX) * 10.0f, -0.5f + MathHelper.sin(this.spine[1].rotateAngleX) * 10.0f);
        f6 = MathHelper.cos(p_78087_3_ * 0.05f - 1.0f);
        this.spine[2].rotateAngleX = (0.265f + 0.1f * f6) * 3.1415927f;
        this.heads[0].rotateAngleY = p_78087_4_ / 57.295776f;
        this.heads[0].rotateAngleX = p_78087_5_ / 57.295776f;
    }
    
    public void setLivingAnimations(final EntityLivingBase p_78086_1_, final float p_78086_2_, final float p_78086_3_, final float p_78086_4_) {
        final EntityWitherzilla entitywither = (EntityWitherzilla)p_78086_1_;
        for (int i = 1; i < 3; ++i) {
            this.heads[i].rotateAngleY = (entitywither.func_82207_a(i - 1) - p_78086_1_.renderYawOffset) / 57.295776f;
            this.heads[i].rotateAngleX = entitywither.func_82210_r(i - 1) / 57.295776f;
        }
    }
}
