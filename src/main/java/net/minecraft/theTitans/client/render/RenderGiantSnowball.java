// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render;

import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.IIcon;
import net.minecraft.potion.PotionHelper;
import net.minecraft.entity.projectile.EntityPotion;
import net.minecraft.item.ItemPotion;
import net.minecraft.client.renderer.Tessellator;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.Entity;
import net.minecraft.item.Item;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.Render;

@SideOnly(Side.CLIENT)
public class RenderGiantSnowball extends Render
{
    private final Item field_94151_a;
    private final int field_94150_f;
    private final float field_77002_a;
    
    public RenderGiantSnowball(final Item p_i1259_1_, final int p_i1259_2_, final float p_i1259_3_) {
        this.field_94151_a = p_i1259_1_;
        this.field_94150_f = p_i1259_2_;
        this.field_77002_a = p_i1259_3_;
    }
    
    public RenderGiantSnowball(final Item p_i1260_1_) {
        this(p_i1260_1_, 0, 4.0f);
    }
    
    public void doRender(final Entity p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        final IIcon iicon = this.field_94151_a.getIconFromDamage(this.field_94150_f);
        if (iicon != null) {
            GL11.glPushMatrix();
            GL11.glTranslatef((float)p_76986_2_, (float)p_76986_4_, (float)p_76986_6_);
            GL11.glEnable(32826);
            final float f1 = this.field_77002_a;
            GL11.glScalef(f1, f1, f1);
            this.bindEntityTexture(p_76986_1_);
            final Tessellator tessellator = Tessellator.instance;
            if (iicon == ItemPotion.func_94589_d("bottle_splash")) {
                final int i = PotionHelper.func_77915_a(((EntityPotion)p_76986_1_).getPotionDamage(), false);
                final float f2 = (i >> 16 & 0xFF) / 255.0f;
                final float f3 = (i >> 8 & 0xFF) / 255.0f;
                final float f4 = (i & 0xFF) / 255.0f;
                GL11.glColor3f(f2, f3, f4);
                GL11.glPushMatrix();
                this.func_77026_a(tessellator, ItemPotion.func_94589_d("overlay"));
                GL11.glPopMatrix();
                GL11.glColor3f(1.0f, 1.0f, 1.0f);
            }
            this.func_77026_a(tessellator, iicon);
            GL11.glDisable(32826);
            GL11.glPopMatrix();
        }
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
