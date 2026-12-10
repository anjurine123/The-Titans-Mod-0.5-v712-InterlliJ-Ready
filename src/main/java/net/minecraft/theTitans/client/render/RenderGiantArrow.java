// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render;

import net.minecraft.theTitans.TheTitans;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.entity.Entity;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.projectile.EntitySkeletonTitanGiantArrow;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.Render;

@SideOnly(Side.CLIENT)
public class RenderGiantArrow extends Render
{
    public void doRender(final EntitySkeletonTitanGiantArrow p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        if (!p_76986_1_.isInvisible()) {
            GL11.glPushMatrix();
            GL11.glEnable(2977);
            GL11.glEnable(3042);
            GL11.glBlendFunc(770, 771);
            this.bindEntityTexture(p_76986_1_);
            GL11.glTranslatef((float)p_76986_2_, (float)p_76986_4_, (float)p_76986_6_);
            GL11.glRotatef(p_76986_1_.prevRotationYaw + (p_76986_1_.rotationYaw - p_76986_1_.prevRotationYaw) * p_76986_9_ - 90.0f, 0.0f, 1.0f, 0.0f);
            GL11.glRotatef(p_76986_1_.prevRotationPitch + (p_76986_1_.rotationPitch - p_76986_1_.prevRotationPitch) * p_76986_9_, 0.0f, 0.0f, 1.0f);
            final Tessellator tessellator = Tessellator.instance;
            final byte b0 = 0;
            final float f2 = 0.0f;
            final float f3 = 0.5f;
            final float f4 = (0) / 32.0f;
            final float f5 = (5) / 32.0f;
            final float f6 = 0.0f;
            final float f7 = 0.15625f;
            final float f8 = (5) / 32.0f;
            final float f9 = (10) / 32.0f;
            final float f10 = 1.8f;
            GL11.glEnable(32826);
            GL11.glRotatef(45.0f, 1.0f, 0.0f, 0.0f);
            GL11.glScalef(f10, f10, f10);
            GL11.glTranslatef(-4.0f, 1.5f, -1.5f);
            GL11.glNormal3f(f10, 0.0f, 0.0f);
            tessellator.startDrawingQuads();
            tessellator.addVertexWithUV(-7.0, -2.0, -2.0, f6, f8);
            tessellator.addVertexWithUV(-7.0, -2.0, 2.0, f7, f8);
            tessellator.addVertexWithUV(-7.0, 2.0, 2.0, f7, f9);
            tessellator.addVertexWithUV(-7.0, 2.0, -2.0, f6, f9);
            tessellator.draw();
            GL11.glNormal3f(-f10, 0.0f, 0.0f);
            tessellator.startDrawingQuads();
            tessellator.addVertexWithUV(-7.0, 2.0, -2.0, f6, f8);
            tessellator.addVertexWithUV(-7.0, 2.0, 2.0, f7, f8);
            tessellator.addVertexWithUV(-7.0, -2.0, 2.0, f7, f9);
            tessellator.addVertexWithUV(-7.0, -2.0, -2.0, f6, f9);
            tessellator.draw();
            for (int i = 0; i < 4; ++i) {
                GL11.glRotatef(90.0f, 1.0f, 0.0f, 0.0f);
                GL11.glNormal3f(0.0f, 0.0f, f10);
                tessellator.startDrawingQuads();
                tessellator.addVertexWithUV(-8.0, -2.0, 0.0, f2, f4);
                tessellator.addVertexWithUV(8.0, -2.0, 0.0, f3, f4);
                tessellator.addVertexWithUV(8.0, 2.0, 0.0, f3, f5);
                tessellator.addVertexWithUV(-8.0, 2.0, 0.0, f2, f5);
                tessellator.draw();
            }
            GL11.glDisable(3042);
            GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
            GL11.glPopMatrix();
        }
    }
    
    protected ResourceLocation getEntityTexture(final EntitySkeletonTitanGiantArrow p_110775_1_) {
        switch (p_110775_1_.getArrowType()) {
            case 1: {
                return new ResourceLocation(TheTitans.getTextures("textures/entities", "harcadium_arrow_entity.png"));
            }
            case 2: {
                return new ResourceLocation(TheTitans.getTextures("textures/entities", "void_arrow_entity.png"));
            }
            default: {
                return new ResourceLocation("textures/entity/arrow.png");
            }
        }
    }
    
    protected ResourceLocation getEntityTexture(final Entity p_110775_1_) {
        return this.getEntityTexture((EntitySkeletonTitanGiantArrow)p_110775_1_);
    }
    
    public void doRender(final Entity p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        this.doRender((EntitySkeletonTitanGiantArrow)p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
    }
}
