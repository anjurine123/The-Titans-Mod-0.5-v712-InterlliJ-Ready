// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render;

import net.minecraft.block.Block;
import net.minecraft.client.renderer.RenderBlocks;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.entity.Entity;
import net.minecraft.entity.misc.EntityItemBomb;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL12;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class RenderItemBomb extends Render
{
    public void doRender(final EntityItemBomb p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        final ItemStack stack = p_76986_1_.getEntityItem();
        final Item item = stack.getItem();
        if (item == null) {
            return;
        }
        final boolean wildCard = p_76986_1_.getWildCard();
        final IIcon iicon = wildCard ? Items.filled_map.getIconFromDamage(0) : item.getIconFromDamage(stack.getItemDamage());
        if (iicon == null) {
            return;
        }
        final boolean isBlock = !wildCard && item instanceof ItemBlock;
        final Block block = isBlock ? Block.getBlockFromItem(item) : null;

        GL11.glPushMatrix();
        GL11.glTranslatef((float)p_76986_2_, (float)p_76986_4_, (float)p_76986_6_);
        GL11.glEnable(GL12.GL_RESCALE_NORMAL);
        final float f9 = p_76986_1_.width * 2.0f;
        GL11.glScalef(f9, f9, f9);
        this.bindTexture(isBlock ? TextureMap.locationBlocksTexture : TextureMap.locationItemsTexture);
        final Tessellator tessellator = Tessellator.instance;
        GL11.glTranslatef(0.0f, MathHelper.sin((p_76986_1_.ticksExisted + p_76986_9_) / 20.0f) * 0.1f + 0.1f, 0.0f);
        GL11.glRotatef((float)(((float)p_76986_1_.ticksExisted + p_76986_4_) / 40.0 * 57.2957763671875), 0.0f, 1.0f, 0.0f);
        if (!isBlock) {
            GL11.glScalef(1.25f, 1.25f, 1.25f);
            GL11.glTranslatef(-0.5f, -0.05f, 0.0f);
            this.renderItemIn2D(tessellator, iicon);
        }
        else if (this.canBatchBlock(block)) {
            GL11.glTranslatef(0.0f, 0.5f, 0.0f);
            this.renderBlockAsItem(tessellator, block);
        }
        else {
            GL11.glTranslatef(0.0f, 0.5f, 0.0f);
            this.field_147909_c.renderBlockAsItem(block, 0, 1.0f);
        }
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glDisable(GL12.GL_RESCALE_NORMAL);
        GL11.glPopMatrix();
    }

    private void renderItemIn2D(final Tessellator tessellator, final IIcon icon) {
        final float maxU = icon.getMaxU();
        final float minV = icon.getMinV();
        final float minU = icon.getMinU();
        final float maxV = icon.getMaxV();
        final int width = icon.getIconWidth();
        final int height = icon.getIconHeight();
        final float thickness = 0.0625f;
        tessellator.startDrawingQuads();
        tessellator.setNormal(0.0f, 0.0f, 1.0f);
        tessellator.addVertexWithUV(0.0, 0.0, 0.0, (double)maxU, (double)maxV);
        tessellator.addVertexWithUV(1.0, 0.0, 0.0, (double)minU, (double)maxV);
        tessellator.addVertexWithUV(1.0, 1.0, 0.0, (double)minU, (double)minV);
        tessellator.addVertexWithUV(0.0, 1.0, 0.0, (double)maxU, (double)minV);
        tessellator.setNormal(0.0f, 0.0f, -1.0f);
        tessellator.addVertexWithUV(0.0, 1.0, (double)(0.0f - thickness), (double)maxU, (double)minV);
        tessellator.addVertexWithUV(1.0, 1.0, (double)(0.0f - thickness), (double)minU, (double)minV);
        tessellator.addVertexWithUV(1.0, 0.0, (double)(0.0f - thickness), (double)minU, (double)maxV);
        tessellator.addVertexWithUV(0.0, 0.0, (double)(0.0f - thickness), (double)maxU, (double)maxV);
        final float f5 = 0.5f * (maxU - minU) / (float)width;
        final float f6 = 0.5f * (maxV - minV) / (float)height;
        tessellator.setNormal(-1.0f, 0.0f, 0.0f);
        for (int k = 0; k < width; ++k) {
            final float f7 = (float)k / (float)width;
            final float f8 = maxU + (minU - maxU) * f7 - f5;
            tessellator.addVertexWithUV((double)f7, 0.0, (double)(0.0f - thickness), (double)f8, (double)maxV);
            tessellator.addVertexWithUV((double)f7, 0.0, 0.0, (double)f8, (double)maxV);
            tessellator.addVertexWithUV((double)f7, 1.0, 0.0, (double)f8, (double)minV);
            tessellator.addVertexWithUV((double)f7, 1.0, (double)(0.0f - thickness), (double)f8, (double)minV);
        }
        tessellator.setNormal(1.0f, 0.0f, 0.0f);
        for (int k = 0; k < width; ++k) {
            final float f7 = (float)k / (float)width;
            final float f8 = maxU + (minU - maxU) * f7 - f5;
            final float f9 = f7 + 1.0f / (float)width;
            tessellator.addVertexWithUV((double)f9, 1.0, (double)(0.0f - thickness), (double)f8, (double)minV);
            tessellator.addVertexWithUV((double)f9, 1.0, 0.0, (double)f8, (double)minV);
            tessellator.addVertexWithUV((double)f9, 0.0, 0.0, (double)f8, (double)maxV);
            tessellator.addVertexWithUV((double)f9, 0.0, (double)(0.0f - thickness), (double)f8, (double)maxV);
        }
        tessellator.setNormal(0.0f, 1.0f, 0.0f);
        for (int k = 0; k < height; ++k) {
            final float f7 = (float)k / (float)height;
            final float f8 = maxV + (minV - maxV) * f7 - f6;
            final float f9 = f7 + 1.0f / (float)height;
            tessellator.addVertexWithUV(0.0, (double)f9, 0.0, (double)maxU, (double)f8);
            tessellator.addVertexWithUV(1.0, (double)f9, 0.0, (double)minU, (double)f8);
            tessellator.addVertexWithUV(1.0, (double)f9, (double)(0.0f - thickness), (double)minU, (double)f8);
            tessellator.addVertexWithUV(0.0, (double)f9, (double)(0.0f - thickness), (double)maxU, (double)f8);
        }
        tessellator.setNormal(0.0f, -1.0f, 0.0f);
        for (int k = 0; k < height; ++k) {
            final float f7 = (float)k / (float)height;
            final float f8 = maxV + (minV - maxV) * f7 - f6;
            tessellator.addVertexWithUV(1.0, (double)f7, 0.0, (double)minU, (double)f8);
            tessellator.addVertexWithUV(0.0, (double)f7, 0.0, (double)maxU, (double)f8);
            tessellator.addVertexWithUV(0.0, (double)f7, (double)(0.0f - thickness), (double)maxU, (double)f8);
            tessellator.addVertexWithUV(1.0, (double)f7, (double)(0.0f - thickness), (double)minU, (double)f8);
        }
        tessellator.draw();
    }

    private boolean canBatchBlock(final Block block) {
        final int renderType = block.getRenderType();
        return renderType == 0 || renderType == 16 || renderType == 26 || renderType == 31 || renderType == 39;
    }

    private void renderBlockAsItem(final Tessellator tessellator, final Block block) {
        final RenderBlocks renderBlocks = this.field_147909_c;
        final boolean useInventoryTint = renderBlocks.useInventoryTint;
        int metadata = (block == Blocks.dispenser || block == Blocks.dropper || block == Blocks.furnace) ? 3 : 0;
        // Vanilla computes the inventory tint before forcing metadata 1 for render type 16.
        final int color = (block == Blocks.grass) ? 16777215 : block.getRenderColor(metadata);
        if (block.getRenderType() == 16) {
            metadata = 1;
        }
        block.setBlockBoundsForItemRender();
        renderBlocks.setRenderBoundsFromBlock(block);
        if (useInventoryTint) {
            GL11.glColor4f((color >> 16 & 255) / 255.0f, (color >> 8 & 255) / 255.0f, (color & 255) / 255.0f, 1.0f);
        }
        GL11.glRotatef(90.0f, 0.0f, 1.0f, 0.0f);
        GL11.glTranslatef(-0.5f, -0.5f, -0.5f);
        tessellator.startDrawingQuads();
        // Grass uses a separate tint for its top face in the vanilla item renderer.
        final boolean grass = block == Blocks.grass && useInventoryTint;
        if (grass) {
            tessellator.setColorOpaque_F(1.0f, 1.0f, 1.0f);
        }
        tessellator.setNormal(0.0f, -1.0f, 0.0f);
        renderBlocks.renderFaceYNeg(block, 0.0, 0.0, 0.0, renderBlocks.getBlockIconFromSideAndMetadata(block, 0, metadata));
        if (grass) {
            final int topColor = block.getRenderColor(metadata);
            tessellator.setColorOpaque_F((topColor >> 16 & 255) / 255.0f, (topColor >> 8 & 255) / 255.0f, (topColor & 255) / 255.0f);
        }
        tessellator.setNormal(0.0f, 1.0f, 0.0f);
        renderBlocks.renderFaceYPos(block, 0.0, 0.0, 0.0, renderBlocks.getBlockIconFromSideAndMetadata(block, 1, metadata));
        if (grass) {
            tessellator.setColorOpaque_F(1.0f, 1.0f, 1.0f);
        }
        tessellator.setNormal(0.0f, 0.0f, -1.0f);
        renderBlocks.renderFaceZNeg(block, 0.0, 0.0, 0.0, renderBlocks.getBlockIconFromSideAndMetadata(block, 2, metadata));
        tessellator.setNormal(0.0f, 0.0f, 1.0f);
        renderBlocks.renderFaceZPos(block, 0.0, 0.0, 0.0, renderBlocks.getBlockIconFromSideAndMetadata(block, 3, metadata));
        tessellator.setNormal(-1.0f, 0.0f, 0.0f);
        renderBlocks.renderFaceXNeg(block, 0.0, 0.0, 0.0, renderBlocks.getBlockIconFromSideAndMetadata(block, 4, metadata));
        tessellator.setNormal(1.0f, 0.0f, 0.0f);
        renderBlocks.renderFaceXPos(block, 0.0, 0.0, 0.0, renderBlocks.getBlockIconFromSideAndMetadata(block, 5, metadata));
        tessellator.draw();
        GL11.glTranslatef(0.5f, 0.5f, 0.5f);
    }
    
    protected ResourceLocation getEntityTexture(final EntityItemBomb p_110775_1_) {
        return (p_110775_1_.getWildCard() || !(p_110775_1_.getEntityItem().getItem() instanceof ItemBlock)) ? TextureMap.locationItemsTexture : TextureMap.locationBlocksTexture;
    }
    
    protected ResourceLocation getEntityTexture(final Entity p_110775_1_) {
        return this.getEntityTexture((EntityItemBomb)p_110775_1_);
    }
    
    public void doRender(final Entity p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        this.doRender((EntityItemBomb)p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
    }
}
