// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render;

import net.minecraft.init.Blocks;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.OpenGlHelper;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.projectile.EntityGargoyleTitanFireball;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.Render;

@SideOnly(Side.CLIENT)
public class RenderGargoyleTitanFireball extends Render
{
    public RenderGargoyleTitanFireball() {
        this.shadowSize = 0.0f;
    }
    
    protected ResourceLocation getTextures(final EntityGargoyleTitanFireball p_180554_1_) {
        return null;
    }
    
    protected ResourceLocation getEntityTexture(final Entity entity) {
        return this.getTextures((EntityGargoyleTitanFireball)entity);
    }
    
    public void doRender(final EntityGargoyleTitanFireball p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        GL11.glEnable(32826);
        GL11.glPushMatrix();
        GL11.glTranslatef((float)p_76986_2_, (float)p_76986_4_ + 1.5f, (float)p_76986_6_);
        GL11.glScalef(3.0f, 3.0f, 3.0f);
        GL11.glRotatef((p_76986_1_.ticksExisted + p_76986_9_) * 10.0f, 1.0f, 1.0f, 1.0f);
        final int i = 15728880;
        final int j = i % 65536;
        final int k = i / 65536;
        OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, j, k);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        this.bindTexture(TextureMap.locationBlocksTexture);
        switch (p_76986_1_.getModelVarient()) {
            case 0: {
                this.renderBlock(p_76986_1_);
                this.renderBlock(p_76986_1_);
                GL11.glTranslatef(0.5f, -0.25f, -0.5f);
                GL11.glRotatef(30.0f, 1.0f, 1.0f, 1.0f);
                this.renderBlock(p_76986_1_);
                GL11.glTranslatef(-0.5f, 0.0f, 0.25f);
                this.renderBlock(p_76986_1_);
                GL11.glTranslatef(-0.25f, 0.5f, 0.0f);
                GL11.glRotatef(-40.0f, 1.0f, 1.0f, 1.0f);
                this.renderBlock(p_76986_1_);
                GL11.glTranslatef(0.0f, -0.25f, 0.5f);
                GL11.glRotatef(-50.0f, 1.0f, 1.0f, 1.0f);
                break;
            }
            case 1: {
                this.renderBlock(p_76986_1_);
                this.renderBlock(p_76986_1_);
                GL11.glTranslatef(-0.5f, 0.25f, -0.5f);
                GL11.glRotatef(60.0f, 1.0f, 1.0f, 1.0f);
                this.renderBlock(p_76986_1_);
                GL11.glTranslatef(-0.5f, 1.0f, 0.25f);
                this.renderBlock(p_76986_1_);
                GL11.glTranslatef(-0.25f, -0.5f, 0.0f);
                GL11.glRotatef(-40.0f, 1.0f, 1.0f, 1.0f);
                this.renderBlock(p_76986_1_);
                GL11.glTranslatef(0.25f, -0.25f, -0.5f);
                GL11.glRotatef(-50.0f, 1.0f, 1.0f, 1.0f);
                break;
            }
            case 2: {
                this.renderBlock(p_76986_1_);
                this.renderBlock(p_76986_1_);
                GL11.glTranslatef(0.5f, 0.5f, -0.25f);
                GL11.glRotatef(15.0f, 1.0f, 1.0f, 1.0f);
                this.renderBlock(p_76986_1_);
                GL11.glTranslatef(0.5f, -1.0f, -1.0f);
                this.renderBlock(p_76986_1_);
                GL11.glTranslatef(-0.5f, 0.5f, 0.5f);
                GL11.glRotatef(30.0f, 1.0f, 1.0f, 1.0f);
                this.renderBlock(p_76986_1_);
                GL11.glTranslatef(0.0f, -0.25f, -1.5f);
                GL11.glRotatef(60.0f, 1.0f, 1.0f, 1.0f);
                break;
            }
            case 3: {
                this.renderBlock(p_76986_1_);
                this.renderBlock(p_76986_1_);
                GL11.glTranslatef(-0.5f, 0.25f, 0.5f);
                GL11.glRotatef(-30.0f, 1.0f, 1.0f, 1.0f);
                this.renderBlock(p_76986_1_);
                GL11.glTranslatef(0.5f, 0.0f, -0.25f);
                this.renderBlock(p_76986_1_);
                GL11.glTranslatef(-0.25f, 0.5f, 0.0f);
                GL11.glRotatef(40.0f, 1.0f, 1.0f, 1.0f);
                this.renderBlock(p_76986_1_);
                GL11.glTranslatef(0.0f, 0.25f, -0.5f);
                GL11.glRotatef(50.0f, 1.0f, 1.0f, 1.0f);
                break;
            }
            case 4: {
                this.renderBlock(p_76986_1_);
                this.renderBlock(p_76986_1_);
                GL11.glTranslatef(1.5f, -0.25f, -0.5f);
                GL11.glRotatef(30.0f, 1.0f, 1.0f, 1.0f);
                this.renderBlock(p_76986_1_);
                GL11.glTranslatef(-1.5f, 0.5f, 0.25f);
                this.renderBlock(p_76986_1_);
                GL11.glTranslatef(-0.25f, 0.5f, 0.0f);
                GL11.glRotatef(80.0f, 1.0f, 1.0f, 1.0f);
                this.renderBlock(p_76986_1_);
                GL11.glTranslatef(0.0f, -0.25f, 0.5f);
                GL11.glRotatef(30.0f, 1.0f, 1.0f, 1.0f);
                break;
            }
            case 5: {
                this.renderBlock(p_76986_1_);
                this.renderBlock(p_76986_1_);
                GL11.glTranslatef(0.5f, -0.75f, 0.5f);
                GL11.glRotatef(30.0f, 1.0f, 1.0f, 1.0f);
                this.renderBlock(p_76986_1_);
                GL11.glTranslatef(-0.5f, 0.0f, -0.25f);
                this.renderBlock(p_76986_1_);
                GL11.glTranslatef(-0.25f, -0.5f, 0.0f);
                GL11.glRotatef(-40.0f, 1.0f, 1.0f, 1.0f);
                this.renderBlock(p_76986_1_);
                GL11.glTranslatef(-0.25f, -0.25f, 0.5f);
                GL11.glRotatef(-50.0f, 1.0f, 1.0f, 1.0f);
                break;
            }
            case 6: {
                this.renderBlock(p_76986_1_);
                this.renderBlock(p_76986_1_);
                GL11.glTranslatef(0.5f, -0.25f, -0.5f);
                GL11.glRotatef(-60.0f, 1.0f, 1.0f, 1.0f);
                this.renderBlock(p_76986_1_);
                GL11.glTranslatef(-0.5f, 0.0f, 0.25f);
                this.renderBlock(p_76986_1_);
                GL11.glTranslatef(-0.25f, 0.5f, 0.0f);
                GL11.glRotatef(90.0f, 1.0f, 1.0f, 1.0f);
                this.renderBlock(p_76986_1_);
                GL11.glTranslatef(0.0f, -0.25f, 0.5f);
                GL11.glRotatef(-30.0f, 1.0f, 1.0f, 1.0f);
                break;
            }
        }
        GL11.glPopMatrix();
    }
    
    private void renderBlock(final EntityGargoyleTitanFireball p_76986_1_) {
        switch (p_76986_1_.getBlockType()) {
            case 0: {
                this.field_147909_c.renderBlockAsItem(Blocks.stone, 0, 1.0f);
                break;
            }
            case 1: {
                this.field_147909_c.renderBlockAsItem(Blocks.coal_ore, 0, 1.0f);
                break;
            }
            case 2: {
                this.field_147909_c.renderBlockAsItem(Blocks.iron_ore, 0, 1.0f);
                break;
            }
            case 3: {
                this.field_147909_c.renderBlockAsItem(Blocks.redstone_ore, 0, 1.0f);
                break;
            }
            case 4: {
                this.field_147909_c.renderBlockAsItem(Blocks.gold_ore, 0, 1.0f);
                break;
            }
            case 5: {
                this.field_147909_c.renderBlockAsItem(Blocks.diamond_ore, 0, 1.0f);
                break;
            }
            case 6: {
                this.field_147909_c.renderBlockAsItem(Blocks.emerald_ore, 0, 1.0f);
                break;
            }
        }
    }
    
    public void doRender(final Entity p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        this.doRender((EntityGargoyleTitanFireball)p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
    }
}
