// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render;

import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.init.Blocks;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.MathHelper;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.projectile.EntityFireball;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.Render;

@SideOnly(Side.CLIENT)
public class RenderWebShot extends Render
{
    private final float field_77002_a;
    
    public RenderWebShot(final float p_i1254_1_) {
        this.field_77002_a = p_i1254_1_;
    }
    
    public void doRender(final EntityFireball p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        GL11.glEnable(32826);
        GL11.glPushMatrix();
        GL11.glTranslatef((float)p_76986_2_, (float)p_76986_4_ + 1.5f, (float)p_76986_6_);
        GL11.glScalef(this.field_77002_a, this.field_77002_a, this.field_77002_a);
        GL11.glRotatef((p_76986_1_.ticksExisted + p_76986_9_) * (MathHelper.cos(p_76986_9_ * 0.05f) * 10.0f), 0.0f, 1.0f, 0.0f);
        this.bindTexture(TextureMap.locationBlocksTexture);
        this.field_147909_c.renderBlockAsItem(Blocks.web, 0, 1.0f);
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
