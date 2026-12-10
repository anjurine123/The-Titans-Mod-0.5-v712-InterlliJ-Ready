// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render;

import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.IIcon;
import net.minecraft.item.Item;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.entity.Entity;
import org.lwjgl.opengl.GL11;
import net.minecraft.init.Items;
import net.minecraft.entity.projectile.EntityTitanFireball;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.Render;

@SideOnly(Side.CLIENT)
public class RenderTitanFireball extends Render
{
    public void doRender(final EntityTitanFireball fireball, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        Item item = Items.fire_charge;
        IIcon iicon = item.getIconFromDamage(0);
        switch (fireball.getFireballID()) {
            case 1: {
                item = Items.gunpowder;
                iicon = item.getIconFromDamage(0);
                break;
            }
            case 2: {
                item = Items.blaze_powder;
                iicon = item.getIconFromDamage(0);
                break;
            }
            case 3: {
                item = Items.rotten_flesh;
                iicon = item.getIconFromDamage(0);
                break;
            }
            case 4: {
                item = Items.ender_pearl;
                iicon = item.getIconFromDamage(0);
                break;
            }
            case 5: {
                item = Items.iron_ingot;
                iicon = item.getIconFromDamage(0);
                break;
            }
            case 6: {
                item = Items.snowball;
                iicon = item.getIconFromDamage(0);
                break;
            }
            default: {
                item = Items.fire_charge;
                iicon = item.getIconFromDamage(0);
                break;
            }
        }
        if (iicon != null) {
            GL11.glPushMatrix();
            GL11.glTranslatef((float)p_76986_2_, (float)p_76986_4_, (float)p_76986_6_);
            GL11.glEnable(32826);
            final float f1 = fireball.width * 2.0f;
            GL11.glScalef(f1, f1, f1);
            this.bindEntityTexture(fireball);
            final Tessellator tessellator = Tessellator.instance;
            this.func_77026_a(tessellator, iicon);
            GL11.glDisable(32826);
            GL11.glPopMatrix();
        }
    }
    
    public void doRender(final Entity p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        this.doRender((EntityTitanFireball)p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
    }
    
    protected ResourceLocation getEntityTexture(final Entity p_110775_1_) {
        return TextureMap.locationItemsTexture;
    }
    
    private void func_77026_a(final Tessellator p_77026_1_, final IIcon p_77026_2_) {
        final float f = p_77026_2_.getMinU();
        final float f2 = p_77026_2_.getMaxU();
        final float f3 = p_77026_2_.getMinV();
        final float f4 = p_77026_2_.getMaxV();
        final float f5 = 1.0f;
        final float f6 = 0.5f;
        final float f7 = 0.25f;
        GL11.glRotatef(180.0f - this.renderManager.playerViewY, 0.0f, 1.0f, 0.0f);
        GL11.glRotatef(-this.renderManager.playerViewX, 1.0f, 0.0f, 0.0f);
        p_77026_1_.startDrawingQuads();
        p_77026_1_.setNormal(0.0f, 1.0f, 0.0f);
        p_77026_1_.addVertexWithUV(0.0f - f6, 0.0f - f7, 0.0, f, f4);
        p_77026_1_.addVertexWithUV(f5 - f6, 0.0f - f7, 0.0, f2, f4);
        p_77026_1_.addVertexWithUV(f5 - f6, f5 - f7, 0.0, f2, f3);
        p_77026_1_.addVertexWithUV(0.0f - f6, f5 - f7, 0.0, f, f3);
        p_77026_1_.draw();
    }
}
