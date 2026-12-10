// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render.blocks;

import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.theTitans.init.TitanRenders;
import net.minecraft.client.Minecraft;
import net.minecraft.world.IBlockAccess;
import net.minecraft.theTitans.blocks.BlockNormalOre;
import net.minecraft.client.renderer.RenderBlocks;
import net.minecraft.block.Block;
import cpw.mods.fml.client.registry.ISimpleBlockRenderingHandler;

public class RenderBlockOre implements ISimpleBlockRenderingHandler
{
    public void renderInventoryBlock(final Block block, final int metadata, final int modelId, final RenderBlocks renderer) {
        this.render(block, renderer);
        renderer.setOverrideBlockTexture(((BlockNormalOre)block).getTexture(1));
        this.render(block, renderer);
        renderer.clearOverrideBlockTexture();
    }
    
    public boolean renderWorldBlock(final IBlockAccess world, final int x, final int y, final int z, final Block block, final int modelId, final RenderBlocks renderer) {
        if (renderer != null && world != null && block != null && modelId == this.getRenderId()) {
            Minecraft.getMinecraft().theWorld.theProfiler.startSection("onRenderBlockOre");
            ((BlockNormalOre)block).renderItem = true;
            renderer.renderStandardBlock(block, x, y, z);
            renderer.setOverrideBlockTexture(((BlockNormalOre)block).getTexture(1));
            renderer.renderStandardBlock(block, x, y, z);
            renderer.clearOverrideBlockTexture();
            ((BlockNormalOre)block).renderItem = false;
            Minecraft.getMinecraft().theWorld.theProfiler.endSection();
            return true;
        }
        return false;
    }
    
    public boolean shouldRender3DInInventory(final int modelId) {
        return true;
    }
    
    public int getRenderId() {
        return TitanRenders.RENDERBLOCKOREID;
    }
    
    protected void setRenderBoundsFromBlock(final Block block, final RenderBlocks renderer) {
        double addition = 0.0;
        if (renderer.hasOverrideBlockTexture()) {
            addition = 0.0001;
        }
        if (!renderer.lockBlockBounds) {
            renderer.renderMinX = block.getBlockBoundsMinX() - addition;
            renderer.renderMaxX = block.getBlockBoundsMaxX() + addition;
            renderer.renderMinY = block.getBlockBoundsMinY() - addition;
            renderer.renderMaxY = block.getBlockBoundsMaxY() + addition;
            renderer.renderMinZ = block.getBlockBoundsMinZ() - addition;
            renderer.renderMaxZ = block.getBlockBoundsMaxZ() + addition;
            renderer.partialRenderBounds = (renderer.minecraftRB.gameSettings.ambientOcclusion >= 2 && (renderer.renderMinX > 0.0 || renderer.renderMaxX < 1.0 || renderer.renderMinY > 0.0 || renderer.renderMaxY < 1.0 || renderer.renderMinZ > 0.0 || renderer.renderMaxZ < 1.0));
        }
    }
    
    protected void render(final Block block, final RenderBlocks renderer) {
        final Tessellator tessellator = Tessellator.instance;
        tessellator.setColorOpaque_F(1.0f, 1.0f, 1.0f);
        block.setBlockBoundsForItemRender();
        this.setRenderBoundsFromBlock(block, renderer);
        GL11.glRotatef(90.0f, 0.0f, 1.0f, 0.0f);
        GL11.glTranslatef(-0.5f, -0.5f, -0.5f);
        tessellator.startDrawingQuads();
        tessellator.setNormal(0.0f, -1.0f, 0.0f);
        renderer.renderFaceYNeg(block, 0.0, 0.0, 0.0, renderer.getBlockIconFromSideAndMetadata(block, 0, 0));
        tessellator.draw();
        tessellator.startDrawingQuads();
        tessellator.setNormal(0.0f, 1.0f, 0.0f);
        renderer.renderFaceYPos(block, 0.0, 0.0, 0.0, renderer.getBlockIconFromSideAndMetadata(block, 1, 0));
        tessellator.draw();
        if (renderer.useInventoryTint) {
            GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        }
        tessellator.startDrawingQuads();
        tessellator.setNormal(0.0f, 0.0f, -1.0f);
        renderer.renderFaceZNeg(block, 0.0, 0.0, 0.0, renderer.getBlockIconFromSideAndMetadata(block, 2, 0));
        tessellator.draw();
        tessellator.startDrawingQuads();
        tessellator.setNormal(0.0f, 0.0f, 1.0f);
        renderer.renderFaceZPos(block, 0.0, 0.0, 0.0, renderer.getBlockIconFromSideAndMetadata(block, 3, 0));
        tessellator.draw();
        tessellator.startDrawingQuads();
        tessellator.setNormal(-1.0f, 0.0f, 0.0f);
        renderer.renderFaceXNeg(block, 0.0, 0.0, 0.0, renderer.getBlockIconFromSideAndMetadata(block, 4, 0));
        tessellator.draw();
        tessellator.startDrawingQuads();
        tessellator.setNormal(1.0f, 0.0f, 0.0f);
        renderer.renderFaceXPos(block, 0.0, 0.0, 0.0, renderer.getBlockIconFromSideAndMetadata(block, 5, 0));
        tessellator.draw();
        GL11.glTranslatef(0.5f, 0.5f, 0.5f);
    }
}
