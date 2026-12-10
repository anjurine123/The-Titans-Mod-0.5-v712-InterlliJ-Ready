// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render;

import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EntityLiving;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.titan.minion.EntityEnderColossusCrystal;
import net.minecraft.theTitans.client.models.ModelEnderColossusCrystal;
import net.minecraft.client.model.ModelBase;
import net.minecraft.util.ResourceLocation;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.Render;

@SideOnly(Side.CLIENT)
public class RenderEnderColossusCrystal extends Render
{
    private static final ResourceLocation enderColossusCrystalBeamTextures;
    private static final ResourceLocation enderCrystalTextures;
    private final ModelBase field_76995_b;
    
    public RenderEnderColossusCrystal() {
        this.shadowSize = 1.0f;
        this.field_76995_b = new ModelEnderColossusCrystal(0.0f, true);
    }
    
    public void doRender(final EntityEnderColossusCrystal entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        final float f2 = entity.innerRotation + partialTicks;
        GL11.glPushMatrix();
        GL11.glTranslatef((float)x, (float)y, (float)z);
        this.bindTexture(RenderEnderColossusCrystal.enderCrystalTextures);
        float f3 = MathHelper.sin(f2 * 0.2f) / 2.0f + 0.5f;
        f3 += f3 * f3;
        this.field_76995_b.render(entity, 0.0f, f2 * 3.0f, f3 * 0.2f, 0.0f, 0.0f, 0.0625f);
        if (entity.hurtTime > 0 || !entity.isEntityAlive()) {
            GL11.glDepthFunc(514);
            GL11.glDisable(3553);
            GL11.glEnable(3042);
            GL11.glBlendFunc(770, 771);
            GL11.glColor4f(1.0f, 0.0f, 0.0f, 0.5f);
            this.field_76995_b.render(entity, 0.0f, f2 * 3.0f, f3 * 0.2f, 0.0f, 0.0f, 0.0625f);
            GL11.glEnable(3553);
            GL11.glDisable(3042);
            GL11.glDepthFunc(515);
        }
        GL11.glPopMatrix();
        if (entity.owner != null && !entity.owner.isStunned && entity.isEntityAlive()) {
            final float f4 = entity.ticksExisted + partialTicks;
            final float f5 = (float)(entity.owner.body.posX - entity.posX - (entity.prevPosX - entity.posX) * (1.0f - partialTicks));
            final float f6 = (float)(entity.owner.body.posY - entity.posY + entity.owner.body.height * 0.5f + f3 - (entity.prevPosY - entity.posY) * (1.0f - partialTicks));
            final float f7 = (float)(entity.owner.body.posZ - entity.posZ - (entity.prevPosZ - entity.posZ) * (1.0f - partialTicks));
            final float f8 = MathHelper.sqrt_float(f5 * f5 + f7 * f7);
            final float f9 = MathHelper.sqrt_float(f5 * f5 + f6 * f6 + f7 * f7);
            GL11.glPushMatrix();
            GL11.glTranslatef((float)x, (float)y + 1.0f, (float)z);
            GL11.glRotatef((float)(-Math.atan2(f7, f5)) * 180.0f / 3.1415927f - 90.0f, 0.0f, 1.0f, 0.0f);
            GL11.glRotatef((float)(-Math.atan2(f8, f6)) * 180.0f / 3.1415927f - 90.0f, 1.0f, 0.0f, 0.0f);
            final Tessellator tessellator = Tessellator.instance;
            RenderHelper.disableStandardItemLighting();
            GL11.glDisable(2884);
            this.bindTexture(RenderEnderColossusCrystal.enderColossusCrystalBeamTextures);
            GL11.glShadeModel(7425);
            final float f10 = f4 * 0.005f;
            final float f11 = MathHelper.sqrt_float(f5 * f5 + f6 * f6 + f7 * f7) / 32.0f - f10;
            tessellator.startDrawing(5);
            final byte b0 = 64;
            final int c0 = 15728880;
            final int j = c0 % 65536;
            final int k = c0 / 65536;
            OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, j, k);
            GL11.glEnable(2896);
            GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
            for (int i = 0; i <= b0; ++i) {
                final float f12 = MathHelper.sin(i % b0 * 3.1415927f * 2.0f / b0) * 0.75f;
                final float f13 = MathHelper.cos(i % b0 * 3.1415927f * 2.0f / b0) * 0.75f;
                final float f14 = i % b0 * 1.0f / b0;
                tessellator.setColorOpaque_I(0);
                tessellator.addVertexWithUV(f12 * 0.2f, f13 * 0.2f, 0.0, f14, f11);
                tessellator.setColorOpaque_I(16777215);
                tessellator.addVertexWithUV(f12, f13, f9, f14, f10);
            }
            tessellator.draw();
            GL11.glEnable(2884);
            GL11.glShadeModel(7424);
            RenderHelper.enableStandardItemLighting();
            GL11.glPopMatrix();
        }
    }
    
    protected ResourceLocation getEntityTexture(final EntityEnderColossusCrystal p_110775_1_) {
        return RenderEnderColossusCrystal.enderCrystalTextures;
    }
    
    protected ResourceLocation getEntityTexture(final Entity p_110775_1_) {
        return this.getEntityTexture((EntityEnderColossusCrystal)p_110775_1_);
    }
    
    public void doRender(final EntityLiving entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.doRender((EntityEnderColossusCrystal)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    public void doRender(final EntityLivingBase entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.doRender((EntityEnderColossusCrystal)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    public void doRender(final Entity p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        this.doRender((EntityEnderColossusCrystal)p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
    }
    
    static {
        enderColossusCrystalBeamTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "endercrystal_beam.png"));
        enderCrystalTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "crystal.png"));
    }
}
