// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render;

import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.IIcon;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import net.minecraft.client.renderer.ItemRenderer;
import net.minecraft.util.MathHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.entity.Entity;
import org.lwjgl.opengl.GL11;
import net.minecraft.init.Items;
import net.minecraft.entity.misc.EntityItemBomb;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.Render;

@SideOnly(Side.CLIENT)
public class RenderItemBomb extends Render
{
    public void doRender(final EntityItemBomb p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        final Item item = p_76986_1_.getEntityItem().getItem();
        final IIcon iicon = p_76986_1_.getWildCard() ? Items.filled_map.getIconFromDamage(0) : item.getIconFromDamage(p_76986_1_.getEntityItem().getItemDamage());
        if (item != null && iicon != null) {
            GL11.glPushMatrix();
            GL11.glTranslatef((float)p_76986_2_, (float)p_76986_4_, (float)p_76986_6_);
            GL11.glEnable(32826);
            final float f9 = p_76986_1_.width * 2.0f;
            GL11.glScalef(f9, f9, f9);
            this.bindEntityTexture(p_76986_1_);
            final Tessellator tessellator = Tessellator.instance;
            GL11.glTranslatef(0.0f, MathHelper.sin((p_76986_1_.ticksExisted + p_76986_9_) / 20.0f) * 0.1f + 0.1f, 0.0f);
            GL11.glRotatef((float)(((float)p_76986_1_.ticksExisted + p_76986_4_) / 40.0 * 57.2957763671875), 0.0f, 1.0f, 0.0f);
            if (p_76986_1_.getWildCard()) {
                GL11.glScalef(1.25f, 1.25f, 1.25f);
                GL11.glTranslatef(-0.5f, -0.05f, 0.0f);
                ItemRenderer.renderItemIn2D(tessellator, iicon.getMaxU(), iicon.getMinV(), iicon.getMinU(), iicon.getMaxV(), iicon.getIconWidth(), iicon.getIconHeight(), 0.0625f);
            }
            else if (item instanceof ItemBlock) {
                GL11.glTranslatef(0.0f, 0.5f, 0.0f);
                this.field_147909_c.renderBlockAsItem(Block.getBlockFromItem(item), 0, 1.0f);
            }
            else {
                GL11.glScalef(1.25f, 1.25f, 1.25f);
                GL11.glTranslatef(-0.5f, -0.05f, 0.0f);
                ItemRenderer.renderItemIn2D(tessellator, iicon.getMaxU(), iicon.getMinV(), iicon.getMinU(), iicon.getMaxV(), iicon.getIconWidth(), iicon.getIconHeight(), 0.0625f);
            }
            GL11.glDisable(32826);
            GL11.glPopMatrix();
        }
    }
    
    protected ResourceLocation getEntityTexture(final EntityItemBomb p_110775_1_) {
        return (p_110775_1_.getEntityItem().getItem() instanceof ItemBlock) ? TextureMap.locationBlocksTexture : TextureMap.locationItemsTexture;
    }
    
    protected ResourceLocation getEntityTexture(final Entity p_110775_1_) {
        return this.getEntityTexture((EntityItemBomb)p_110775_1_);
    }
    
    public void doRender(final Entity p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        this.doRender((EntityItemBomb)p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
    }
}
