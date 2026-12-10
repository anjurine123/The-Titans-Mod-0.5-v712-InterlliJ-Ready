// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render;

import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import java.util.Random;
import net.minecraft.client.renderer.Tessellator;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.misc.EntityGammaLightning;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.RenderLightningBolt;

@SideOnly(Side.CLIENT)
public class RenderUrLightning extends RenderLightningBolt
{
    public RenderUrLightning() {
        this.shadowSize = 0.0f;
    }
    
    public void doRender(final EntityGammaLightning p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        GL11.glPushMatrix();
        GL11.glTranslatef((float)p_76986_2_, (float)p_76986_4_, (float)p_76986_6_);
        final Tessellator tessellator = Tessellator.instance;
        GL11.glDisable(3553);
        GL11.glDisable(2896);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 1);
        final double[] adouble = new double[8];
        final double[] adouble2 = new double[8];
        double d3 = 0.0;
        double d4 = 0.0;
        final Random random = new Random(p_76986_1_.boltVertex);
        for (int i = 7; i >= 0; --i) {
            adouble[i] = d3;
            adouble2[i] = d4;
            d3 += random.nextInt(11) - 5;
            d4 += random.nextInt(11) - 5;
        }
        for (int k1 = 0; k1 < 4; ++k1) {
            final Random random2 = new Random(p_76986_1_.boltVertex);
            for (int j = 0; j < 3; ++j) {
                int l = 7;
                int m = 0;
                if (j > 0) {
                    l = 7 - j;
                }
                if (j > 0) {
                    m = l - 2;
                }
                double d5 = adouble[l] - d3;
                double d6 = adouble2[l] - d4;
                for (int i2 = l; i2 >= m; --i2) {
                    final double d7 = d5;
                    final double d8 = d6;
                    if (j == 0) {
                        d5 += random2.nextInt(11) - 5;
                        d6 += random2.nextInt(11) - 5;
                    }
                    else {
                        d5 += random2.nextInt(31) - 15;
                        d6 += random2.nextInt(31) - 15;
                    }
                    tessellator.startDrawing(5);
                    tessellator.setColorRGBA_F(new Random().nextFloat(), new Random().nextFloat(), new Random().nextFloat(), 1.0f);
                    double d9 = 0.1 + k1 * 0.2;
                    if (j == 0) {
                        d9 *= i2 * 0.1 + 1.0;
                    }
                    double d10 = 0.1 + k1 * 0.2;
                    if (j == 0) {
                        d10 *= (i2 - 1) * 0.1 + 1.0;
                    }
                    for (int j2 = 0; j2 < 5; ++j2) {
                        double d11 = p_76986_2_ + 0.5 - d9;
                        double d12 = p_76986_6_ + 0.5 - d9;
                        if (j2 == 1 || j2 == 2) {
                            d11 += d9 * 10.0;
                        }
                        if (j2 == 2 || j2 == 3) {
                            d12 += d9 * 10.0;
                        }
                        double d13 = p_76986_2_ + 0.5 - d10;
                        double d14 = p_76986_6_ + 0.5 - d10;
                        if (j2 == 1 || j2 == 2) {
                            d13 += d10 * 2.0;
                        }
                        if (j2 == 2 || j2 == 3) {
                            d14 += d10 * 2.0;
                        }
                        tessellator.addVertex(d13 + d5, p_76986_4_ + i2 * 16, d14 + d6);
                        tessellator.addVertex(d11 + d7, p_76986_4_ + (i2 + 1) * 16, d12 + d8);
                    }
                    tessellator.draw();
                }
            }
        }
        GL11.glDisable(3042);
        GL11.glEnable(2896);
        GL11.glEnable(3553);
        GL11.glPopMatrix();
    }
    
    protected ResourceLocation getEntityTexture(final EntityGammaLightning p_110775_1_) {
        return null;
    }
    
    protected ResourceLocation getEntityTexture(final Entity p_110775_1_) {
        return this.getEntityTexture((EntityGammaLightning)p_110775_1_);
    }
    
    public void doRender(final Entity p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        this.doRender((EntityGammaLightning)p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
    }
}
