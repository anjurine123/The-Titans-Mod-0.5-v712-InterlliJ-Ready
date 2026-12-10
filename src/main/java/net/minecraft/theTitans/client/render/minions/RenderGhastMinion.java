// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render.minions;

import net.minecraft.entity.titan.minion.EnumMinionType;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.theTitans.TheTitans;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.titan.minion.EntityGhastMinion;
import net.minecraft.entity.titan.minion.IMinion;
import net.minecraft.theTitans.client.models.minions.ModelGhastMinion;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.RenderLiving;

@SideOnly(Side.CLIENT)
public class RenderGhastMinion extends RenderLiving
{
    private ModelGhastMinion model;
    private final ModelGhastMinion eyes;
    private final ModelGhastMinion overlay;
    private final ModelGhastMinion overlayHerald;
    
    public RenderGhastMinion() {
        super(new ModelGhastMinion(), 3.0f);
        this.eyes = new ModelGhastMinion(0.01f);
        this.overlay = new ModelGhastMinion(0.15f);
        this.overlayHerald = new ModelGhastMinion(0.151f);
        this.setRenderPassModel(new ModelGhastMinion());
    }
    
    private void renderMinionOverlays(final IMinion mob, final EntityGhastMinion p_77036_1_, final float p_77036_2_, final float p_77036_3_, final float p_77036_4_, final float p_77036_5_, final float p_77036_6_, final float p_77036_7_) {
        if (mob != null) {
            if (!p_77036_1_.isInvisible()) {
                if (mob.getMinionTypeInt() > 0) {
                    GL11.glPushMatrix();
                    TheTitans.applyMinionColoringRobes(mob);
                    this.bindTexture(new ResourceLocation(TheTitans.getTextures("textures/entities", "minions/overlay/ghast_overlay.png")));
                    this.overlay.render(p_77036_1_, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, p_77036_7_);
                    GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
                    GL11.glPopMatrix();
                }
                if (mob.getMinionTypeInt() > 4) {
                    GL11.glPushMatrix();
                    this.bindTexture(new ResourceLocation(TheTitans.getTextures("textures/entities", "minions/overlay/ghast_overlay_herald.png")));
                    this.overlayHerald.render(p_77036_1_, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, p_77036_7_);
                    GL11.glPopMatrix();
                }
            }
            if (mob.getMinionTypeInt() > 4 && p_77036_1_.func_110182_bF()) {
                GL11.glPushMatrix();
                GL11.glEnable(3042);
                GL11.glDisable(2896);
                final float f1 = p_77036_1_.ticksExisted + p_77036_3_;
                GL11.glColor4f((p_77036_1_.getMinionTypeInt() == 8) ? 1.0f : 0.0f, (p_77036_1_.getMinionTypeInt() == 8) ? 1.0f : 0.5f, 1.0f, 1.0f);
                this.setRenderPassModel(this.eyes);
                this.bindTexture(new ResourceLocation(TheTitans.getTextures("textures/entities", "minions/glow/ghast.png")));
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
    
    protected void renderModel(final EntityGhastMinion p_77036_1_, final float p_77036_2_, final float p_77036_3_, final float p_77036_4_, final float p_77036_5_, final float p_77036_6_, final float p_77036_7_) {
        this.renderMinionOverlays(p_77036_1_, p_77036_1_, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, p_77036_7_);
    }
    
    protected void renderModel(final EntityLivingBase p_77036_1_, final float p_77036_2_, final float p_77036_3_, final float p_77036_4_, final float p_77036_5_, final float p_77036_6_, final float p_77036_7_) {
        super.renderModel(p_77036_1_, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, p_77036_7_);
        this.renderModel((EntityGhastMinion)p_77036_1_, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, p_77036_7_);
    }
    
    protected ResourceLocation func_180576_a(final EntityGhastMinion minion) {
        return minion.func_110182_bF() ? new ResourceLocation("textures/entity/ghast/ghast_shooting.png") : new ResourceLocation("textures/entity/ghast/ghast.png");
    }
    
    protected void preRenderCallback(final EntityGhastMinion p_77041_1_, final float p_77041_2_) {
        if (p_77041_1_.getMinionType() == EnumMinionType.LORD) {
            GL11.glScalef(1.05f, 1.05f, 1.05f);
        }
        float f1 = (p_77041_1_.prevAttackCounter + (p_77041_1_.attackCounter - p_77041_1_.prevAttackCounter) * p_77041_2_) / 20.0f;
        if (f1 < 0.0f) {
            f1 = 0.0f;
        }
        f1 = 1.0f / (f1 * f1 * f1 * f1 * f1 * 2.0f + 1.0f);
        final float f2 = (8.0f + f1) / 2.0f;
        final float f3 = (8.0f + 1.0f / f1) / 2.0f;
        GL11.glScalef(f3, f2, f3);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glTranslatef(0.0f, 0.5f, 0.0f);
    }
    
    protected void preRenderCallback(final EntityLivingBase p_77041_1_, final float p_77041_2_) {
        this.preRenderCallback((EntityGhastMinion)p_77041_1_, p_77041_2_);
    }
    
    protected ResourceLocation getEntityTexture(final Entity entity) {
        return this.func_180576_a((EntityGhastMinion)entity);
    }
}
