// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render;

import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.init.Blocks;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.OpenGlHelper;
import org.lwjgl.opengl.GL11;
import java.util.Random;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.titan.EntityWitherzilla;
import net.minecraft.theTitans.client.models.ModelWitherzilla;
import net.minecraft.util.ResourceLocation;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.RenderLiving;

@SideOnly(Side.CLIENT)
public class RenderWitherzilla extends RenderLiving
{
    private static final ResourceLocation theTruthAboutTheUniverseLaysIn1sAnd0s;
    private static final ResourceLocation witherzillaSheild;
    private static final ResourceLocation witherzillaOmegaTextures;
    private static final ResourceLocation witherzillaTextures;
    private int field_82419_a;

    public RenderWitherzilla() {
        super(new ModelWitherzilla(), 1.0f);
        this.field_82419_a = ((ModelWitherzilla)this.mainModel).func_82903_a();
    }

    protected void renderEquippedItems(final EntityWitherzilla p_77029_1_, final float p_77029_2_) {
        super.renderEquippedItems(p_77029_1_, p_77029_2_);
        final Random random11 = new Random(432L);
        GL11.glEnable(32826);
        GL11.glPushMatrix();
        GL11.glTranslatef(0.0f, -2.0f, 0.0f);
        GL11.glScalef(0.025f, 0.025f, 0.025f);
        final int i = p_77029_1_.getBrightnessForRender(p_77029_2_);
        final int j = i % 65536;
        final int k = i / 65536;
        OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, j, k);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        this.bindTexture(TextureMap.locationBlocksTexture);
        this.field_147909_c.renderBlockAsItem(Blocks.glowstone, 0, 1.0f);
        GL11.glRotatef((float)p_77029_1_.ticksExisted, 1.0f, 1.0f, 1.0f);
        GL11.glPopMatrix();
        GL11.glDisable(32826);
        final Tessellator tessellator = Tessellator.instance;
        if (p_77029_1_.affectTicks > 0) {
            RenderHelper.disableStandardItemLighting();
            final float f111 = (p_77029_1_.affectTicks + p_77029_2_) / 1000.0f;
            float f112 = 0.0f;
            if (f111 > 0.8f) {
                f112 = (f111 - 0.8f) / 0.2f;
            }
            GL11.glDisable(3553);
            GL11.glShadeModel(7425);
            GL11.glEnable(3042);
            GL11.glBlendFunc(770, 1);
            GL11.glDisable(3008);
            GL11.glEnable(2884);
            GL11.glDepthMask(false);
            GL11.glTranslatef(0.0f, -2.0f, 0.0f);
            GL11.glPushMatrix();
            for (int i2 = 0; i2 < (f111 + f111 * f111) / 2.0f * 100.0f; ++i2) {
                GL11.glRotatef(random11.nextFloat() * 360.0f, 1.0f, 0.0f, 0.0f);
                GL11.glRotatef(random11.nextFloat() * 360.0f, 0.0f, 1.0f, 0.0f);
                GL11.glRotatef(random11.nextFloat() * 360.0f, 0.0f, 0.0f, 1.0f);
                GL11.glRotatef(random11.nextFloat() * 360.0f, 1.0f, 0.0f, 0.0f);
                GL11.glRotatef(random11.nextFloat() * 360.0f, 0.0f, 1.0f, 0.0f);
                GL11.glRotatef(random11.nextFloat() * 360.0f + f111 * 90.0f, 0.0f, 0.0f, 1.0f);
                tessellator.startDrawing(6);
                final float f113 = random11.nextFloat() * 10.0f + 5.0f + f112 * 20.0f;
                final float f114 = random11.nextFloat() * 2.0f + 1.0f + f112 * 2.0f;
                tessellator.setColorRGBA_I(14809319, (int)(255.0f * (1.0f - f112)));
                tessellator.addVertex(0.0, 0.0, 0.0);
                tessellator.setColorRGBA_I(14809319, 0);
                tessellator.addVertex(-0.866 * f114, f113, -0.5f * f114);
                tessellator.addVertex(0.866 * f114, f113, -0.5f * f114);
                tessellator.addVertex(0.0, f113, f114);
                tessellator.addVertex(-0.866 * f114, f113, -0.5f * f114);
                tessellator.draw();
            }
            GL11.glPopMatrix();
            GL11.glDepthMask(true);
            GL11.glDisable(2884);
            GL11.glDisable(3042);
            GL11.glShadeModel(7424);
            GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
            GL11.glEnable(3553);
            GL11.glEnable(3008);
            RenderHelper.enableStandardItemLighting();
        }
        else if (p_77029_1_.deathTicks > 0) {
            RenderHelper.disableStandardItemLighting();
            final float f111 = (p_77029_1_.deathTicks + p_77029_2_) / 300.0f;
            float f112 = 0.0f;
            if (f111 > 0.8f) {
                f112 = (f111 - 0.8f) / 0.2f;
            }
            GL11.glDisable(3553);
            GL11.glShadeModel(7425);
            GL11.glEnable(3042);
            GL11.glBlendFunc(770, 1);
            GL11.glDisable(3008);
            GL11.glEnable(2884);
            GL11.glDepthMask(false);
            GL11.glPushMatrix();
            for (int i2 = 0; i2 < (f111 + f111 * f111) / 2.0f * 800.0f; ++i2) {
                GL11.glRotatef(random11.nextFloat() * 360.0f, 1.0f, 0.0f, 0.0f);
                GL11.glRotatef(random11.nextFloat() * 360.0f, 0.0f, 1.0f, 0.0f);
                GL11.glRotatef(random11.nextFloat() * 360.0f, 0.0f, 0.0f, 1.0f);
                GL11.glRotatef(random11.nextFloat() * 360.0f, 1.0f, 0.0f, 0.0f);
                GL11.glRotatef(random11.nextFloat() * 360.0f, 0.0f, 1.0f, 0.0f);
                GL11.glRotatef(random11.nextFloat() * 360.0f + f111 * 90.0f, 0.0f, 0.0f, 1.0f);
                tessellator.startDrawing(6);
                final float f113 = random11.nextFloat() * 2.0f + 1.0f + f112 * 20.0f;
                final float f114 = random11.nextFloat() * 4.0f + 2.0f + f112 * 4.0f;
                tessellator.setColorRGBA_I(14809319, (int)(255.0f * (1.0f - f112)));
                tessellator.addVertex(0.0, 0.0, 0.0);
                tessellator.setColorRGBA_I(14809319, 0);
                tessellator.addVertex(-0.866 * f114, f113, -0.5f * f114);
                tessellator.addVertex(0.866 * f114, f113, -0.5f * f114);
                tessellator.addVertex(0.0, f113, f114);
                tessellator.addVertex(-0.866 * f114, f113, -0.5f * f114);
                tessellator.draw();
            }
            GL11.glPopMatrix();
            GL11.glDepthMask(true);
            GL11.glDisable(2884);
            GL11.glDisable(3042);
            GL11.glShadeModel(7424);
            GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
            GL11.glEnable(3553);
            GL11.glEnable(3008);
            RenderHelper.enableStandardItemLighting();
        }
    }

    protected void renderEquippedItems(final EntityLivingBase p_77029_1_, final float p_77029_2_) {
        this.renderEquippedItems((EntityWitherzilla)p_77029_1_, p_77029_2_);
    }

    protected int shouldRenderPass(final EntityWitherzilla p_77032_1_, final int p_77032_2_, final float p_77032_3_) {
        if (p_77032_1_.isArmored() || p_77032_1_.isInOmegaForm()) {
            GL11.glDepthMask(!p_77032_1_.isInvisible());
            if (p_77032_2_ == 1) {
                final float f1 = p_77032_1_.ticksExisted + p_77032_3_;
                this.bindTexture(RenderWitherzilla.witherzillaSheild);
                GL11.glMatrixMode(5890);
                GL11.glLoadIdentity();
                final float f2 = f1 * 0.015f;
                final float f3 = f1 * 0.01f;
                GL11.glTranslatef(f2, f3, 0.0f);
                this.setRenderPassModel(this.mainModel);
                GL11.glMatrixMode(5888);
                GL11.glEnable(3042);
                final float f4 = 0.5f;
                GL11.glColor4f(f4, f4, f4, 1.0f);
                GL11.glDisable(2896);
                GL11.glBlendFunc(1, 1);
                return 1;
            }
            if (p_77032_2_ == 2) {
                GL11.glMatrixMode(5890);
                GL11.glLoadIdentity();
                GL11.glMatrixMode(5888);
                GL11.glEnable(2896);
                GL11.glDisable(3042);
            }
        }
        return -1;
    }

    protected int inheritRenderPass(final EntityWitherzilla p_77035_1_, final int p_77035_2_, final float p_77035_3_) {
        return -1;
    }

    protected int shouldRenderPass(final EntityLivingBase p_77032_1_, final int p_77032_2_, final float p_77032_3_) {
        return this.shouldRenderPass((EntityWitherzilla)p_77032_1_, p_77032_2_, p_77032_3_);
    }

    protected int inheritRenderPass(final EntityLivingBase p_77035_1_, final int p_77035_2_, final float p_77035_3_) {
        return this.inheritRenderPass((EntityWitherzilla)p_77035_1_, p_77035_2_, p_77035_3_);
    }

    protected void renderModel(final EntityWitherzilla p_77036_1_, final float p_77036_2_, final float p_77036_3_, final float p_77036_4_, final float p_77036_5_, final float p_77036_6_, final float p_77036_7_) {
        this.bindEntityTexture(p_77036_1_);
        GL11.glPushMatrix();
        GL11.glTranslatef(0.0f, 0.7f, 0.6f);
        this.mainModel.render(p_77036_1_, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, p_77036_7_);

    }

    protected void renderModel(final EntityLivingBase p_77036_1_, final float p_77036_2_, final float p_77036_3_, final float p_77036_4_, final float p_77036_5_, final float p_77036_6_, final float p_77036_7_) {
        this.renderModel((EntityWitherzilla)p_77036_1_, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, p_77036_7_);
    }

    public void func_180591_a(final EntityWitherzilla p_180591_1_, final double p_180591_2_, final double p_180591_4_, final double p_180591_6_, final float p_180591_8_, final float p_180591_9_) {
        final int i = ((ModelWitherzilla)this.mainModel).func_82903_a();
        if (i != this.field_82419_a) {
            this.field_82419_a = i;
            this.mainModel = new ModelWitherzilla();
        }
        super.doRender(p_180591_1_, p_180591_2_, p_180591_4_, p_180591_6_, p_180591_8_, p_180591_9_);
    }

    protected ResourceLocation getEntityTexture(final EntityWitherzilla entity) {
        return entity.isArmored() ? RenderWitherzilla.theTruthAboutTheUniverseLaysIn1sAnd0s : ((entity.isEntityInvulnerable() || entity.isInOmegaForm()) ? RenderWitherzilla.witherzillaOmegaTextures : RenderWitherzilla.witherzillaTextures);
    }

    protected void func_180592_a(final EntityWitherzilla p_180592_1_, final float p_180592_2_) {
        final float f1 = p_180592_1_.getTitanSizeMultiplier() * 2.0f;
        GL11.glRotatef(30.0f, 1.0f, 0.0f, 0.0f);
        GL11.glScalef(f1 * 4, f1 * 4, f1 * 4);
        if (p_180592_1_.hurtTime > 0) {
            GL11.glDepthFunc(514);
            GL11.glDisable(3553);
            GL11.glEnable(3042);
            GL11.glBlendFunc(770, 771);
            GL11.glColor4f(1.0f, 0.0f, 0.0f, 0.5f);
            GL11.glEnable(3553);
            GL11.glDisable(3042);
            GL11.glDepthFunc(515);
        }
    }

    protected void passSpecialRender(EntityLivingBase p_77033_1_, double p_77033_2_, double p_77033_4_, double p_77033_6_)
    {
        GL11.glPopMatrix();
        super.passSpecialRender(p_77033_1_, p_77033_2_, p_77033_4_, p_77033_6_);
    }

    public void doRender(final EntityLiving entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.func_180591_a((EntityWitherzilla)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    protected void preRenderCallback(final EntityLivingBase p_77041_1_, final float p_77041_2_) {
        this.func_180592_a((EntityWitherzilla)p_77041_1_, p_77041_2_);
    }
    
    public void doRender(final EntityLivingBase entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.func_180591_a((EntityWitherzilla)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    protected ResourceLocation getEntityTexture(final Entity entity) {
        return this.getEntityTexture((EntityWitherzilla)entity);
    }
    
    public void doRender(final Entity entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.func_180591_a((EntityWitherzilla)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    static {
        theTruthAboutTheUniverseLaysIn1sAnd0s = new ResourceLocation(TheTitans.getTextures("textures/entities", "binary.png"));
        witherzillaSheild = new ResourceLocation(TheTitans.getTextures("textures/entities", "wither_aura.png"));
        witherzillaOmegaTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/god_titans/witherzilla_omega.png"));
        witherzillaTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/god_titans/witherzilla.png"));
    }
}
