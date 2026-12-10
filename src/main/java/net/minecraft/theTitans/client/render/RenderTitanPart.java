// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render;

import net.minecraft.entity.titan.EntityTitan;
import net.minecraft.world.World;
import net.minecraft.block.material.Material;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.EntityLiving;
import net.minecraft.block.Block;
import net.minecraft.util.IIcon;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.init.Blocks;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.titan.EntityTitanPart;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.Render;

@SideOnly(Side.CLIENT)
public class RenderTitanPart extends Render
{
    public RenderTitanPart() {
        this.shadowSize = 0.1f;
    }
    
    protected ResourceLocation getTextures(final EntityTitanPart p_180554_1_) {
        return null;
    }
    
    protected ResourceLocation getEntityTexture(final Entity entity) {
        return this.getTextures((EntityTitanPart)entity);
    }
    
    private void renderEntityOnFire(final Entity p_76977_1_, final double p_76977_2_, final double p_76977_4_, final double p_76977_6_, final float p_76977_8_) {
        GL11.glDisable(2896);
        final IIcon iicon = Blocks.fire.getFireIcon(0);
        final IIcon iicon2 = Blocks.fire.getFireIcon(1);
        GL11.glPushMatrix();
        GL11.glTranslatef((float)p_76977_2_, (float)p_76977_4_, (float)p_76977_6_);
        final float f1 = p_76977_1_.width * 1.4f;
        GL11.glScalef(f1, f1, f1);
        final Tessellator tessellator = Tessellator.instance;
        float f2 = 0.5f;
        final float f3 = 0.0f;
        float f4 = p_76977_1_.height / f1;
        float f5 = (float)(p_76977_1_.posY - p_76977_1_.boundingBox.minY);
        GL11.glRotatef(-this.renderManager.playerViewY, 0.0f, 1.0f, 0.0f);
        GL11.glTranslatef(0.0f, 0.0f, -0.3f + (int)f4 * 0.02f);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        float f6 = 0.0f;
        int i = 0;
        tessellator.startDrawingQuads();
        while (f4 > 0.0f) {
            final IIcon iicon3 = (i % 2 == 0) ? iicon : iicon2;
            this.bindTexture(TextureMap.locationBlocksTexture);
            float f7 = iicon3.getMinU();
            final float f8 = iicon3.getMinV();
            float f9 = iicon3.getMaxU();
            final float f10 = iicon3.getMaxV();
            if (i / 2 % 2 == 0) {
                final float f11 = f9;
                f9 = f7;
                f7 = f11;
            }
            tessellator.addVertexWithUV(f2 - f3, 0.0f - f5, f6, f9, f10);
            tessellator.addVertexWithUV(-f2 - f3, 0.0f - f5, f6, f7, f10);
            tessellator.addVertexWithUV(-f2 - f3, 1.4f - f5, f6, f7, f8);
            tessellator.addVertexWithUV(f2 - f3, 1.4f - f5, f6, f9, f8);
            f4 -= 0.45f;
            f5 -= 0.45f;
            f2 *= 0.9f;
            f6 += 0.03f;
            ++i;
        }
        tessellator.draw();
        GL11.glPopMatrix();
        GL11.glEnable(2896);
    }
    
    private void func_147907_a(final Block p_147907_1_, final double p_147907_2_, final double p_147907_4_, final double p_147907_6_, final int p_147907_8_, final int p_147907_9_, final int p_147907_10_, final float p_147907_11_, final float p_147907_12_, final double p_147907_13_, final double p_147907_15_, final double p_147907_17_) {
        final Tessellator tessellator = Tessellator.instance;
        if (p_147907_1_.renderAsNormalBlock()) {
            double d6 = (p_147907_11_ - (p_147907_4_ - (p_147907_9_ + p_147907_15_)) / 2.0) * 0.5 * this.renderManager.worldObj.getLightBrightness(p_147907_8_, p_147907_9_, p_147907_10_);
            if (d6 >= 0.0) {
                if (d6 > 1.0) {
                    d6 = 1.0;
                }
                tessellator.setColorRGBA_F(1.0f, 1.0f, 1.0f, (float)d6);
                final double d7 = p_147907_8_ + p_147907_1_.getBlockBoundsMinX() + p_147907_13_;
                final double d8 = p_147907_8_ + p_147907_1_.getBlockBoundsMaxX() + p_147907_13_;
                final double d9 = p_147907_9_ + p_147907_1_.getBlockBoundsMinY() + p_147907_15_ + 0.015625;
                final double d10 = p_147907_10_ + p_147907_1_.getBlockBoundsMinZ() + p_147907_17_;
                final double d11 = p_147907_10_ + p_147907_1_.getBlockBoundsMaxZ() + p_147907_17_;
                final float f2 = (float)((p_147907_2_ - d7) / 2.0 / p_147907_12_ + 0.5);
                final float f3 = (float)((p_147907_2_ - d8) / 2.0 / p_147907_12_ + 0.5);
                final float f4 = (float)((p_147907_6_ - d10) / 2.0 / p_147907_12_ + 0.5);
                final float f5 = (float)((p_147907_6_ - d11) / 2.0 / p_147907_12_ + 0.5);
                tessellator.addVertexWithUV(d7, d9, d10, f2, f4);
                tessellator.addVertexWithUV(d7, d9, d11, f2, f5);
                tessellator.addVertexWithUV(d8, d9, d11, f3, f5);
                tessellator.addVertexWithUV(d8, d9, d10, f3, f4);
            }
        }
    }
    
    private void renderShadow(final Entity p_76975_1_, final double p_76975_2_, final double p_76975_4_, final double p_76975_6_, final float p_76975_8_, final float p_76975_9_) {
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        this.renderManager.renderEngine.bindTexture(new ResourceLocation("textures/misc/shadow.png"));
        final World world = this.renderManager.worldObj;
        GL11.glDepthMask(false);
        float f2 = this.shadowSize;
        if (p_76975_1_ instanceof EntityLiving) {
            final EntityLiving entityliving = (EntityLiving)p_76975_1_;
            f2 *= entityliving.getRenderSizeModifier();
            if (entityliving.isChild()) {
                f2 *= 0.5f;
            }
        }
        final double d8 = p_76975_1_.lastTickPosX + (p_76975_1_.posX - p_76975_1_.lastTickPosX) * p_76975_9_;
        final double d9 = p_76975_1_.lastTickPosY + (p_76975_1_.posY - p_76975_1_.lastTickPosY) * p_76975_9_ + p_76975_1_.getShadowSize();
        final double d10 = p_76975_1_.lastTickPosZ + (p_76975_1_.posZ - p_76975_1_.lastTickPosZ) * p_76975_9_;
        final int i = MathHelper.floor_double(d8 - f2);
        final int j = MathHelper.floor_double(d8 + f2);
        final int k = MathHelper.floor_double(d9 - f2);
        final int l = MathHelper.floor_double(d9);
        final int i2 = MathHelper.floor_double(d10 - f2);
        final int j2 = MathHelper.floor_double(d10 + f2);
        final double d11 = p_76975_2_ - d8;
        final double d12 = p_76975_4_ - d9;
        final double d13 = p_76975_6_ - d10;
        final Tessellator tessellator = Tessellator.instance;
        tessellator.startDrawingQuads();
        for (int k2 = i; k2 <= j; ++k2) {
            for (int l2 = k; l2 <= l; ++l2) {
                for (int i3 = i2; i3 <= j2; ++i3) {
                    final Block block = world.getBlock(k2, l2 - 1, i3);
                    if (block.getMaterial() != Material.air) {
                        this.func_147907_a(block, p_76975_2_, p_76975_4_ + p_76975_1_.getShadowSize(), p_76975_6_, k2, l2, i3, p_76975_8_, f2, d11, d12 + p_76975_1_.getShadowSize(), d13);
                    }
                }
            }
        }
        tessellator.draw();
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glDisable(3042);
        GL11.glDepthMask(true);
    }
    
    public void doRenderShadowAndFire(final Entity p_76979_1_, final double p_76979_2_, final double p_76979_4_, final double p_76979_6_, final float p_76979_8_, final float p_76979_9_) {
        if (this.shadowSize > 0.0f && !p_76979_1_.isInvisible()) {
            final double d3 = this.renderManager.getDistanceToCamera(p_76979_1_.posX, p_76979_1_.posY, p_76979_1_.posZ);
            final float f2 = (float)(1.0 - d3 / 40000.0);
            if (f2 > 0.0f) {
                this.renderShadow(p_76979_1_, p_76979_2_, p_76979_4_, p_76979_6_, f2, p_76979_9_);
            }
        }
        if (p_76979_1_.canRenderOnFire() && !p_76979_1_.isInvisible()) {
            this.renderEntityOnFire(p_76979_1_, p_76979_2_, p_76979_4_, p_76979_6_, p_76979_9_);
        }
    }
    
    public void doRender(final EntityTitanPart entity, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        this.shadowSize = ((entity.getParent() != null && entity.getParent() instanceof EntityTitan && ((EntityTitan)entity.getParent()).getWaiting()) ? 0.0f : (1.0f + entity.width / 2.0f));
    }
    
    public void doRender(final Entity p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        this.doRender((EntityTitanPart)p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
    }
}
