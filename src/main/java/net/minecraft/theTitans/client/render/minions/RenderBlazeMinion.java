// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render.minions;

import net.minecraft.entity.titan.minion.EnumMinionType;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.theTitans.TheTitans;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.titan.minion.EntityBlazeMinion;
import net.minecraft.entity.titan.minion.IMinion;
import net.minecraft.theTitans.client.models.minions.ModelBlazeMinion;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.RenderLiving;

@SideOnly(Side.CLIENT)
public class RenderBlazeMinion extends RenderLiving
{
    private int field_77068_a;
    private final ModelBlazeMinion eyes;
    private final ModelBlazeMinion overlay;
    private final ModelBlazeMinion overlayHerald;
    
    public RenderBlazeMinion() {
        super(new ModelBlazeMinion(), 0.5f);
        this.eyes = new ModelBlazeMinion(0.01f);
        this.overlay = new ModelBlazeMinion(0.1f);
        this.overlayHerald = new ModelBlazeMinion(0.11f);
        this.field_77068_a = ((ModelBlazeMinion)this.mainModel).func_78104_a();
    }
    
    private void renderMinionOverlays(final IMinion mob, final EntityBlazeMinion p_77036_1_, final float p_77036_2_, final float p_77036_3_, final float p_77036_4_, final float p_77036_5_, final float p_77036_6_, final float p_77036_7_) {
        if (mob != null) {
            if (!p_77036_1_.isInvisible()) {
                if (mob.getMinionTypeInt() > 0) {
                    GL11.glPushMatrix();
                    TheTitans.applyMinionColoringRobes(mob);
                    this.bindTexture(new ResourceLocation(TheTitans.getTextures("textures/entities", "minions/overlay/blaze_overlay.png")));
                    this.overlay.render(p_77036_1_, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, p_77036_7_);
                    GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
                    GL11.glPopMatrix();
                }
                if (mob.getMinionTypeInt() > 4) {
                    GL11.glPushMatrix();
                    this.bindTexture(new ResourceLocation(TheTitans.getTextures("textures/entities", "minions/overlay/blaze_overlay_herald.png")));
                    this.overlayHerald.render(p_77036_1_, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, p_77036_7_);
                    GL11.glPopMatrix();
                }
            }
            if (mob.getMinionTypeInt() > 4) {
                GL11.glPushMatrix();
                GL11.glEnable(3042);
                GL11.glDisable(2896);
                final float f1 = p_77036_1_.ticksExisted + p_77036_3_;
                GL11.glColor4f((p_77036_1_.getMinionTypeInt() == 8) ? (1.0f - MathHelper.cos(f1 * 0.1f) * 0.2f) : 0.0f, (p_77036_1_.getMinionTypeInt() == 8) ? (1.0f - MathHelper.cos(f1 * 0.1f) * 0.2f) : (0.5f + MathHelper.cos(f1 * 0.1f) * 0.2f), 1.0f - MathHelper.cos(f1 * 0.1f) * 0.2f, 1.0f);
                this.setRenderPassModel(this.eyes);
                this.bindTexture(new ResourceLocation(TheTitans.getTextures("textures/entities", "minions/glow/blaze.png")));
                int c0 = 15728880;
                int j = c0 % 65536;
                int k = c0 / 65536;
                OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, j, k);
                this.eyes.render(p_77036_1_, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, p_77036_7_);
                c0 = p_77036_1_.getBrightnessForRender(0.0f);
                j = c0 % 65536;
                k = c0 / 65536;
                OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, j, k);
                GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
                GL11.glEnable(2896);
                GL11.glDisable(3042);
                GL11.glPopMatrix();
            }
        }
    }
    
    protected void renderModel(final EntityBlazeMinion p_77036_1_, final float p_77036_2_, final float p_77036_3_, final float p_77036_4_, final float p_77036_5_, final float p_77036_6_, final float p_77036_7_) {
        this.renderMinionOverlays(p_77036_1_, p_77036_1_, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, p_77036_7_);
    }
    
    protected void renderModel(final EntityLivingBase p_77036_1_, final float p_77036_2_, final float p_77036_3_, final float p_77036_4_, final float p_77036_5_, final float p_77036_6_, final float p_77036_7_) {
        super.renderModel(p_77036_1_, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, p_77036_7_);
        this.renderModel((EntityBlazeMinion)p_77036_1_, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, p_77036_7_);
    }
    
    protected ResourceLocation getEntityTexture(final EntityBlazeMinion minion) {
        return new ResourceLocation("textures/entity/blaze.png");
    }
    
    public void doRender(final EntityBlazeMinion p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        final int i = ((ModelBlazeMinion)this.mainModel).func_78104_a();
        if (i != this.field_77068_a) {
            this.field_77068_a = i;
            this.mainModel = new ModelBlazeMinion();
        }
        super.doRender(p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
    }
    
    public void doRender(final EntityLiving p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        this.doRender((EntityBlazeMinion)p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
    }
    
    public void doRender(final EntityLivingBase p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        this.doRender((EntityBlazeMinion)p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
    }
    
    protected ResourceLocation getEntityTexture(final Entity p_110775_1_) {
        return this.getEntityTexture((EntityBlazeMinion)p_110775_1_);
    }
    
    public void doRender(final Entity p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        this.doRender((EntityBlazeMinion)p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
    }
    
    protected void preRenderCallback(final EntityBlazeMinion p_77041_1_, final float p_77041_2_) {
        if (p_77041_1_.getMinionType() == EnumMinionType.LORD) {
            GL11.glScalef(1.05f, 1.05f, 1.05f);
        }
    }
    
    protected void preRenderCallback(final EntityLivingBase p_77041_1_, final float p_77041_2_) {
        this.preRenderCallback((EntityBlazeMinion)p_77041_1_, p_77041_2_);
    }
}
