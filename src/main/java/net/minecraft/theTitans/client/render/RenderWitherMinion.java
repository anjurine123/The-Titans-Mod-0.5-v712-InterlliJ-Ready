// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render;

import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import org.lwjgl.opengl.GL11;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.titan.minion.EntityWitherMinion;
import net.minecraft.theTitans.client.models.ModelWitherMinion;
import net.minecraft.util.ResourceLocation;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.RenderLiving;

@SideOnly(Side.CLIENT)
public class RenderWitherMinion extends RenderLiving
{
    private static final ResourceLocation witherEmpowermentBeamTextures;
    private static final ResourceLocation invulnerableWitherTextures;
    private static final ResourceLocation witherTextures;
    private int field_82419_a;
    
    public RenderWitherMinion() {
        super(new ModelWitherMinion(), 1.0f);
        this.field_82419_a = ((ModelWitherMinion)this.mainModel).func_82903_a();
    }
    
    public void doRender(final EntityWitherMinion entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        final int e = ((ModelWitherMinion)this.mainModel).func_82903_a();
        if (e != this.field_82419_a) {
            this.field_82419_a = e;
            this.mainModel = new ModelWitherMinion();
        }
        super.doRender(entity, x, y, z, p_76986_8_, partialTicks);
        if (entity.master != null && entity.isEntityAlive()) {
            final float f1 = entity.ticksExisted + partialTicks;
            final float f2 = (float)(entity.master.posX - entity.posX - (entity.prevPosX - entity.posX) * (1.0f - partialTicks));
            final float f3 = (float)(entity.master.posY - entity.getEyeHeight() + entity.master.getEyeHeight() - entity.posY - (entity.prevPosY - entity.posY) * (1.0f - partialTicks));
            final float f4 = (float)(entity.master.posZ - entity.posZ - (entity.prevPosZ - entity.posZ) * (1.0f - partialTicks));
            final float f5 = MathHelper.sqrt_float(f2 * f2 + f4 * f4);
            final float f6 = MathHelper.sqrt_float(f2 * f2 + f3 * f3 + f4 * f4);
            GL11.glPushMatrix();
            GL11.glTranslatef((float)x, (float)y + entity.getEyeHeight(), (float)z);
            GL11.glRotatef((float)(-Math.atan2(f4, f2)) * 180.0f / 3.1415927f - 90.0f, 0.0f, 1.0f, 0.0f);
            GL11.glRotatef((float)(-Math.atan2(f5, f3)) * 180.0f / 3.1415927f - 90.0f, 1.0f, 0.0f, 0.0f);
            final Tessellator tessellator = Tessellator.instance;
            RenderHelper.disableStandardItemLighting();
            GL11.glDisable(2884);
            this.bindTexture(RenderWitherMinion.witherEmpowermentBeamTextures);
            GL11.glShadeModel(7425);
            final float f7 = f1 * 0.005f;
            final float f8 = MathHelper.sqrt_float(f2 * f2 + f3 * f3 + f4 * f4) / 32.0f + f7;
            tessellator.startDrawing(5);
            final byte b0 = 64;
            final int c0 = 15728880;
            final int j = c0 % 65536;
            final int k = c0 / 65536;
            OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, j, k);
            GL11.glEnable(2896);
            GL11.glColor4f(1.0f, 1.0f, 1.0f, 2.0f);
            for (int i = 0; i <= b0; ++i) {
                final float f9 = MathHelper.sin(i % b0 * 3.1415927f * 2.0f / b0) * 0.75f;
                final float f10 = MathHelper.cos(i % b0 * 3.1415927f * 2.0f / b0) * 0.75f;
                final float f11 = i % b0 * 1.0f / b0;
                tessellator.setColorOpaque_I(0);
                tessellator.addVertexWithUV(f9 * 0.2f, f10 * 0.2f, 0.0, f11, f8);
                tessellator.setColorOpaque_I(16777215);
                tessellator.addVertexWithUV(f9, f10, f6, f11, f7);
            }
            tessellator.draw();
            GL11.glEnable(2884);
            GL11.glShadeModel(7424);
            RenderHelper.enableStandardItemLighting();
            GL11.glPopMatrix();
        }
    }
    
    protected ResourceLocation getEntityTexture(final EntityWitherMinion entity) {
        final int i = entity.getInvulTime();
        return (i > 0 && (i > 80 || i / 5 % 2 != 1)) ? RenderWitherMinion.invulnerableWitherTextures : RenderWitherMinion.witherTextures;
    }
    
    protected void preRenderCallback(final EntityWitherMinion p_180592_1_, final float p_180592_2_) {
        float f1 = 2.0f;
        final int i = p_180592_1_.getInvulTime();
        if (i > 0) {
            f1 -= (i - p_180592_2_) / 220.0f * 0.5f;
        }
        GL11.glScalef(f1, f1, f1);
    }
    
    protected int shouldRenderPass(final EntityWitherMinion p_77032_1_, final int p_77032_2_, final float p_77032_3_) {
        if (p_77032_1_.isArmored()) {
            GL11.glDepthMask(!p_77032_1_.isInvisible());
            if (p_77032_2_ == 1) {
                final float f1 = p_77032_1_.ticksExisted + p_77032_3_;
                this.bindTexture(RenderWitherMinion.invulnerableWitherTextures);
                GL11.glMatrixMode(5890);
                GL11.glLoadIdentity();
                final float f2 = MathHelper.cos(f1 * 0.02f) * 3.0f;
                final float f3 = f1 * 0.01f;
                GL11.glTranslatef(f2, f3, 0.0f);
                this.setRenderPassModel(this.mainModel);
                GL11.glMatrixMode(5888);
                GL11.glEnable(3042);
                final float f4 = 0.5f;
                GL11.glColor4f(f4, f4, f4, 1.0f);
                GL11.glDisable(2896);
                GL11.glBlendFunc(1, 1);
                GL11.glTranslatef(0.0f, -0.01f, 0.0f);
                GL11.glScalef(1.1f, 1.1f, 1.1f);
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
    
    protected int inheritRenderPass(final EntityWitherMinion p_77035_1_, final int p_77035_2_, final float p_77035_3_) {
        return -1;
    }
    
    public void doRender(final EntityLiving p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        this.doRender((EntityWitherMinion)p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
    }
    
    protected void preRenderCallback(final EntityLivingBase p_77041_1_, final float p_77041_2_) {
        this.preRenderCallback((EntityWitherMinion)p_77041_1_, p_77041_2_);
    }
    
    protected int shouldRenderPass(final EntityLivingBase p_77032_1_, final int p_77032_2_, final float p_77032_3_) {
        return this.shouldRenderPass((EntityWitherMinion)p_77032_1_, p_77032_2_, p_77032_3_);
    }
    
    protected int inheritRenderPass(final EntityLivingBase p_77035_1_, final int p_77035_2_, final float p_77035_3_) {
        return this.inheritRenderPass((EntityWitherMinion)p_77035_1_, p_77035_2_, p_77035_3_);
    }
    
    public void doRender(final EntityLivingBase p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        this.doRender((EntityWitherMinion)p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
    }
    
    protected ResourceLocation getEntityTexture(final Entity p_110775_1_) {
        return this.getEntityTexture((EntityWitherMinion)p_110775_1_);
    }
    
    public void doRender(final Entity p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        this.doRender((EntityWitherMinion)p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
    }
    
    static {
        witherEmpowermentBeamTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "wither_empowerment_beam.png"));
        invulnerableWitherTextures = new ResourceLocation("textures/entity/wither/wither_invulnerable.png");
        witherTextures = new ResourceLocation("textures/entity/wither/wither.png");
    }
}
