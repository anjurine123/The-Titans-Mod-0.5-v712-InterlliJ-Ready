// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render;

import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.IIcon;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.init.Items;
import net.minecraft.entity.Entity;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.projectile.EntityFireball;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.Render;

@SideOnly(Side.CLIENT)
public class RenderLightningBall extends Render
{
    private final float field_77002_a;
    
    public RenderLightningBall(final float p_i1254_1_) {
        this.field_77002_a = p_i1254_1_;
    }
    
    public void doRender(final EntityFireball p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        GL11.glPushMatrix();
        this.bindEntityTexture(p_76986_1_);
        GL11.glTranslatef((float)p_76986_2_, (float)p_76986_4_, (float)p_76986_6_);
        GL11.glEnable(32826);
        final float f2 = this.field_77002_a;
        GL11.glScalef(f2, f2, f2);
        final IIcon iicon = Items.snowball.getIconFromDamage(0);
        final Tessellator tessellator = Tessellator.instance;
        final float f3 = iicon.getMinU();
        final float f4 = iicon.getMaxU();
        final float f5 = iicon.getMinV();
        final float f6 = iicon.getMaxV();
        final float f7 = 1.0f;
        final float f8 = 0.5f;
        final float f9 = 0.25f;
        GL11.glRotatef(180.0f - this.renderManager.playerViewY, 0.0f, 1.0f, 0.0f);
        GL11.glRotatef(-this.renderManager.playerViewX, 1.0f, 0.0f, 0.0f);
        tessellator.startDrawingQuads();
        tessellator.setNormal(0.0f, 1.0f, 0.0f);
        tessellator.addVertexWithUV(0.0f - f8, 0.0f - f9, 0.0, f3, f6);
        tessellator.addVertexWithUV(f7 - f8, 0.0f - f9, 0.0, f4, f6);
        tessellator.addVertexWithUV(f7 - f8, 1.0f - f9, 0.0, f4, f5);
        tessellator.addVertexWithUV(0.0f - f8, 1.0f - f9, 0.0, f3, f5);
        tessellator.draw();
        GL11.glDisable(32826);
        GL11.glPopMatrix();
    }
    
    protected ResourceLocation getEntityTexture(final EntityFireball p_110775_1_) {
        return TextureMap.locationItemsTexture;
    }
    
    protected ResourceLocation getEntityTexture(final Entity p_110775_1_) {
        return this.getEntityTexture((EntityFireball)p_110775_1_);
    }
    
    public void doRender(final Entity p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        this.doRender((EntityFireball)p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
    }
}
