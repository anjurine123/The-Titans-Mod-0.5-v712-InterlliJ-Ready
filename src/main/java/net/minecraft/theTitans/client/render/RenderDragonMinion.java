// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render;

import net.minecraft.client.renderer.OpenGlHelper;
import java.util.Random;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MathHelper;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.titan.minion.EntityDragonMinion;
import net.minecraft.theTitans.client.models.ModelDragonMinion;
import net.minecraft.util.ResourceLocation;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.RenderLiving;

@SideOnly(Side.CLIENT)
public class RenderDragonMinion extends RenderLiving
{
    private static final ResourceLocation enderDragonExplodingTextures;
    private static final ResourceLocation enderDragonCrystalBeamTextures;
    private static final ResourceLocation enderDragonEyesTextures;
    private static final ResourceLocation enderDragonTextures;
    protected ModelDragonMinion modelDragon;
    
    public RenderDragonMinion() {
        super(new ModelDragonMinion(0.0f), 8.0f);
        this.modelDragon = (ModelDragonMinion)this.mainModel;
        this.setRenderPassModel(this.mainModel);
    }
    
    protected void rotateCorpse(final EntityDragonMinion p_77043_1_, final float p_77043_2_, final float p_77043_3_, final float p_77043_4_) {
        final float f3 = (float)p_77043_1_.getMovementOffsets(7, p_77043_4_)[0];
        final float f4 = (float)(p_77043_1_.getMovementOffsets(5, p_77043_4_)[1] - p_77043_1_.getMovementOffsets(10, p_77043_4_)[1]);
        GL11.glRotatef(-f3, 0.0f, 1.0f, 0.0f);
        GL11.glRotatef(f4 * 10.0f, 1.0f, 0.0f, 0.0f);
        GL11.glTranslatef(0.0f, 0.0f, 1.0f);
        if (p_77043_1_.deathTime > 0) {
            float f5 = (p_77043_1_.deathTime + p_77043_4_ - 1.0f) / 20.0f * 1.6f;
            f5 = MathHelper.sqrt_float(f5);
            if (f5 > 1.0f) {
                f5 = 1.0f;
            }
            GL11.glRotatef(f5 * this.getDeathMaxRotation(p_77043_1_), 0.0f, 0.0f, 1.0f);
        }
    }
    
    protected void renderModel(final EntityDragonMinion p_77036_1_, final float p_77036_2_, final float p_77036_3_, final float p_77036_4_, final float p_77036_5_, final float p_77036_6_, final float p_77036_7_) {
        if (p_77036_1_.deathTicks > 0) {
            final float f6 = p_77036_1_.deathTicks / 200.0f;
            GL11.glDepthFunc(515);
            GL11.glEnable(3008);
            GL11.glAlphaFunc(516, f6);
            this.bindTexture(RenderDragonMinion.enderDragonExplodingTextures);
            this.mainModel.render(p_77036_1_, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, p_77036_7_);
            GL11.glAlphaFunc(516, 0.1f);
            GL11.glDepthFunc(514);
        }
        this.bindEntityTexture(p_77036_1_);
        this.mainModel.render(p_77036_1_, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, p_77036_7_);
        if (p_77036_1_.hurtTime > 0) {
            GL11.glDepthFunc(514);
            GL11.glDisable(3553);
            GL11.glEnable(3042);
            GL11.glBlendFunc(770, 771);
            GL11.glColor4f(1.0f, 0.0f, 0.0f, 0.5f);
            this.mainModel.render(p_77036_1_, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, p_77036_7_);
            GL11.glEnable(3553);
            GL11.glDisable(3042);
            GL11.glDepthFunc(515);
        }
    }
    
    public void doRender(final EntityDragonMinion p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        super.doRender(p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
        if (p_76986_1_.healingEnderCrystal != null) {
            final float f2 = p_76986_1_.healingEnderCrystal.innerRotation + p_76986_9_;
            float f3 = MathHelper.sin(f2 * 0.2f) / 2.0f + 0.5f;
            f3 = (f3 * f3 + f3) * 0.2f;
            final float f4 = (float)(p_76986_1_.healingEnderCrystal.posX - p_76986_1_.posX - (p_76986_1_.prevPosX - p_76986_1_.posX) * (1.0f - p_76986_9_));
            final float f5 = (float)(f3 + p_76986_1_.healingEnderCrystal.posY - 1.0 - p_76986_1_.posY - (p_76986_1_.prevPosY - p_76986_1_.posY) * (1.0f - p_76986_9_));
            final float f6 = (float)(p_76986_1_.healingEnderCrystal.posZ - p_76986_1_.posZ - (p_76986_1_.prevPosZ - p_76986_1_.posZ) * (1.0f - p_76986_9_));
            final float f7 = MathHelper.sqrt_float(f4 * f4 + f6 * f6);
            final float f8 = MathHelper.sqrt_float(f4 * f4 + f5 * f5 + f6 * f6);
            GL11.glPushMatrix();
            GL11.glTranslatef((float)p_76986_2_, (float)p_76986_4_ + 2.0f, (float)p_76986_6_);
            GL11.glRotatef((float)(-Math.atan2(f6, f4)) * 180.0f / 3.1415927f - 90.0f, 0.0f, 1.0f, 0.0f);
            GL11.glRotatef((float)(-Math.atan2(f7, f5)) * 180.0f / 3.1415927f - 90.0f, 1.0f, 0.0f, 0.0f);
            final Tessellator tessellator = Tessellator.instance;
            RenderHelper.disableStandardItemLighting();
            GL11.glDisable(2884);
            this.bindTexture(RenderDragonMinion.enderDragonCrystalBeamTextures);
            GL11.glShadeModel(7425);
            final float f9 = 0.0f - (p_76986_1_.ticksExisted + p_76986_9_) * 0.01f;
            final float f10 = MathHelper.sqrt_float(f4 * f4 + f5 * f5 + f6 * f6) / 32.0f - (p_76986_1_.ticksExisted + p_76986_9_) * 0.01f;
            tessellator.startDrawing(5);
            final byte b0 = 8;
            for (int i = 0; i <= b0; ++i) {
                final float f11 = MathHelper.sin(i % b0 * 3.1415927f * 2.0f / b0) * 0.75f;
                final float f12 = MathHelper.cos(i % b0 * 3.1415927f * 2.0f / b0) * 0.75f;
                final float f13 = i % b0 * 1.0f / b0;
                tessellator.setColorOpaque_I(0);
                tessellator.addVertexWithUV(f11 * 0.2f, f12 * 0.2f, 0.0, f13, f10);
                tessellator.setColorOpaque_I(16777215);
                tessellator.addVertexWithUV(f11, f12, f8, f13, f9);
            }
            tessellator.draw();
            GL11.glEnable(2884);
            GL11.glShadeModel(7424);
            RenderHelper.enableStandardItemLighting();
            GL11.glPopMatrix();
        }
    }
    
    protected ResourceLocation getEntityTexture(final EntityDragonMinion p_110775_1_) {
        return RenderDragonMinion.enderDragonTextures;
    }
    
    protected void renderEquippedItems(final EntityDragonMinion p_77029_1_, final float p_77029_2_) {
        super.renderEquippedItems(p_77029_1_, p_77029_2_);
        final Tessellator tessellator = Tessellator.instance;
        if (p_77029_1_.deathTicks > 0) {
            RenderHelper.disableStandardItemLighting();
            final float f1 = (p_77029_1_.deathTicks + p_77029_2_) / 200.0f;
            float f2 = 0.0f;
            if (f1 > 0.8f) {
                f2 = (f1 - 0.8f) / 0.2f;
            }
            final Random random = new Random(432L);
            GL11.glDisable(3553);
            GL11.glShadeModel(7425);
            GL11.glEnable(3042);
            GL11.glBlendFunc(770, 1);
            GL11.glDisable(3008);
            GL11.glEnable(2884);
            GL11.glDepthMask(false);
            GL11.glPushMatrix();
            GL11.glTranslatef(0.0f, -1.0f, -2.0f);
            for (int i = 0; i < (f1 + f1 * f1) / 2.0f * 60.0f; ++i) {
                GL11.glRotatef(random.nextFloat() * 360.0f, 1.0f, 0.0f, 0.0f);
                GL11.glRotatef(random.nextFloat() * 360.0f, 0.0f, 1.0f, 0.0f);
                GL11.glRotatef(random.nextFloat() * 360.0f, 0.0f, 0.0f, 1.0f);
                GL11.glRotatef(random.nextFloat() * 360.0f, 1.0f, 0.0f, 0.0f);
                GL11.glRotatef(random.nextFloat() * 360.0f, 0.0f, 1.0f, 0.0f);
                GL11.glRotatef(random.nextFloat() * 360.0f + f1 * 90.0f, 0.0f, 0.0f, 1.0f);
                tessellator.startDrawing(6);
                final float f3 = random.nextFloat() * 20.0f + 5.0f + f2 * 10.0f;
                final float f4 = random.nextFloat() * 2.0f + 1.0f + f2 * 2.0f;
                tessellator.setColorRGBA_I(16777215, (int)(255.0f * (1.0f - f2)));
                tessellator.addVertex(0.0, 0.0, 0.0);
                tessellator.setColorRGBA_I(16711935, 0);
                tessellator.addVertex(-0.866 * f4, f3, -0.5f * f4);
                tessellator.addVertex(0.866 * f4, f3, -0.5f * f4);
                tessellator.addVertex(0.0, f3, f4);
                tessellator.addVertex(-0.866 * f4, f3, -0.5f * f4);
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
    
    protected int shouldRenderPass(final EntityDragonMinion p_77032_1_, final int p_77032_2_, final float p_77032_3_) {
        if (p_77032_2_ == 1) {
            GL11.glDepthFunc(515);
        }
        if (p_77032_2_ != 0) {
            return -1;
        }
        this.bindTexture(RenderDragonMinion.enderDragonEyesTextures);
        GL11.glEnable(3042);
        GL11.glDisable(3008);
        GL11.glBlendFunc(1, 1);
        GL11.glDisable(2896);
        GL11.glDepthFunc(514);
        final char c0 = '\uf0f0';
        final int j = c0 % 65536;
        final int k = c0 / 65536;
        OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, j, k);
        GL11.glEnable(2896);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        return 1;
    }
    
    public void doRender(final EntityLiving p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        this.doRender((EntityDragonMinion)p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
    }
    
    protected int shouldRenderPass(final EntityLivingBase p_77032_1_, final int p_77032_2_, final float p_77032_3_) {
        return this.shouldRenderPass((EntityDragonMinion)p_77032_1_, p_77032_2_, p_77032_3_);
    }
    
    protected void renderEquippedItems(final EntityLivingBase p_77029_1_, final float p_77029_2_) {
        this.renderEquippedItems((EntityDragonMinion)p_77029_1_, p_77029_2_);
    }
    
    protected void rotateCorpse(final EntityLivingBase p_77043_1_, final float p_77043_2_, final float p_77043_3_, final float p_77043_4_) {
        this.rotateCorpse((EntityDragonMinion)p_77043_1_, p_77043_2_, p_77043_3_, p_77043_4_);
    }
    
    protected void renderModel(final EntityLivingBase p_77036_1_, final float p_77036_2_, final float p_77036_3_, final float p_77036_4_, final float p_77036_5_, final float p_77036_6_, final float p_77036_7_) {
        this.renderModel((EntityDragonMinion)p_77036_1_, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, p_77036_7_);
    }
    
    public void doRender(final EntityLivingBase p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        this.doRender((EntityDragonMinion)p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
    }
    
    protected ResourceLocation getEntityTexture(final Entity p_110775_1_) {
        return this.getEntityTexture((EntityDragonMinion)p_110775_1_);
    }
    
    public void doRender(final Entity p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        this.doRender((EntityDragonMinion)p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
    }
    
    static {
        enderDragonExplodingTextures = new ResourceLocation("textures/entity/enderdragon/dragon_exploding.png");
        enderDragonCrystalBeamTextures = new ResourceLocation("textures/entity/endercrystal/endercrystal_beam.png");
        enderDragonEyesTextures = new ResourceLocation("textures/entity/enderdragon/dragon_eyes.png");
        enderDragonTextures = new ResourceLocation("textures/entity/enderdragon/dragon.png");
    }
}
