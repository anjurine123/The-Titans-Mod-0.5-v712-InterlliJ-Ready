// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render;

import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.MathHelper;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.entity.Entity;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.misc.EntityXPBomb;
import net.minecraft.util.ResourceLocation;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.Render;

@SideOnly(Side.CLIENT)
public class RenderXPBomb extends Render
{
    private static final ResourceLocation experienceOrbTextures;
    
    public RenderXPBomb() {
        this.shadowSize = 4.0f;
    }
    
    public void doRender(final EntityXPBomb p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        GL11.glPushMatrix();
        GL11.glTranslatef((float)p_76986_2_, (float)p_76986_4_, (float)p_76986_6_);
        this.bindEntityTexture(p_76986_1_);
        final int i = 10;
        final float f2 = (i % 4 * 16) / 64.0f;
        final float f3 = (i % 4 * 16 + 16) / 64.0f;
        final float f4 = ((float) i / 4 * 16) / 64.0f;
        final float f5 = ((float) i / 4 * 16 + 16) / 64.0f;
        final float f6 = 1.0f;
        final float f7 = 0.5f;
        final float f8 = 0.125f;
        final int j = p_76986_1_.getBrightnessForRender(p_76986_9_);
        final int k = j % 65536;
        int l = j / 65536;
        OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, k, l);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        final float f9 = 255.0f;
        final float f10 = (p_76986_1_.xpColor + p_76986_9_) / 2.0f;
        l = (int)((MathHelper.sin(f10 + 0.0f) + 1.0f) * 0.5f * f9);
        final int i2 = (int)f9;
        final int j2 = (int)((MathHelper.sin(f10 + 4.1887903f) + 1.0f) * 0.1f * f9);
        final int k2 = l << 16 | i2 << 8 | j2;
        GL11.glRotatef(180.0f - this.renderManager.playerViewY, 0.0f, 1.0f, 0.0f);
        GL11.glRotatef(-this.renderManager.playerViewX, 1.0f, 0.0f, 0.0f);
        final float f11 = p_76986_1_.width * 1.5f;
        GL11.glScalef(f11, f11, f11);
        final Tessellator tessellator = Tessellator.instance;
        tessellator.startDrawingQuads();
        tessellator.setColorRGBA_I(k2, 128);
        tessellator.setNormal(0.0f, 1.0f, 0.0f);
        tessellator.addVertexWithUV(0.0f - f7, 0.0f - f8, 0.0, f2, f5);
        tessellator.addVertexWithUV(f6 - f7, 0.0f - f8, 0.0, f3, f5);
        tessellator.addVertexWithUV(f6 - f7, 1.0f - f8, 0.0, f3, f4);
        tessellator.addVertexWithUV(0.0f - f7, 1.0f - f8, 0.0, f2, f4);
        tessellator.draw();
        GL11.glDisable(3042);
        GL11.glDisable(32826);
        GL11.glPopMatrix();
    }
    
    protected ResourceLocation getEntityTexture(final EntityXPBomb p_110775_1_) {
        return RenderXPBomb.experienceOrbTextures;
    }
    
    protected ResourceLocation getEntityTexture(final Entity p_110775_1_) {
        return this.getEntityTexture((EntityXPBomb)p_110775_1_);
    }
    
    public void doRender(final Entity p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        this.doRender((EntityXPBomb)p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
    }
    
    static {
        experienceOrbTextures = new ResourceLocation("textures/entity/experience_orb.png");
    }
}
