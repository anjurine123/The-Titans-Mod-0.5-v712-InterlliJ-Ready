// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render.minions;

import net.minecraft.entity.titan.minion.EnumMinionType;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.theTitans.TheTitans;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.titan.minion.EntityCaveSpiderMinion;
import net.minecraft.entity.titan.minion.IMinion;
import net.minecraft.theTitans.client.models.minions.ModelSpiderMinion;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.RenderLiving;

@SideOnly(Side.CLIENT)
public class RenderCaveSpiderMinion extends RenderLiving
{
    private final ModelSpiderMinion eyes;
    private final ModelSpiderMinion overlay;
    private final ModelSpiderMinion overlayHerald;
    
    public RenderCaveSpiderMinion() {
        super(new ModelSpiderMinion(), 0.7f);
        this.eyes = new ModelSpiderMinion(0.01f);
        this.overlay = new ModelSpiderMinion(0.15f);
        this.overlayHerald = new ModelSpiderMinion(0.151f);
        this.setRenderPassModel(new ModelSpiderMinion());
    }
    
    private void renderMinionOverlays(final IMinion mob, final EntityCaveSpiderMinion p_77036_1_, final float p_77036_2_, final float p_77036_3_, final float p_77036_4_, final float p_77036_5_, final float p_77036_6_, final float p_77036_7_) {
        if (mob != null) {
            if (!p_77036_1_.isInvisible()) {
                if (mob.getMinionTypeInt() > 0) {
                    GL11.glPushMatrix();
                    TheTitans.applyMinionColoringRobes(mob);
                    this.bindTexture(new ResourceLocation(TheTitans.getTextures("textures/entities", "minions/overlay/spider_overlay.png")));
                    this.overlay.render(p_77036_1_, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, p_77036_7_);
                    GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
                    GL11.glPopMatrix();
                }
                if (mob.getMinionTypeInt() > 4) {
                    GL11.glPushMatrix();
                    this.bindTexture(new ResourceLocation(TheTitans.getTextures("textures/entities", "minions/overlay/cave_spider_overlay_herald.png")));
                    this.overlayHerald.render(p_77036_1_, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, p_77036_7_);
                    GL11.glPopMatrix();
                }
            }
            GL11.glPushMatrix();
            GL11.glEnable(3042);
            GL11.glDisable(2896);
            final float f1 = p_77036_1_.ticksExisted + p_77036_3_;
            if (mob.getMinionTypeInt() > 4) {
                GL11.glColor4f((p_77036_1_.getMinionTypeInt() == 8) ? (1.0f - MathHelper.cos(f1 * 0.1f) * 0.2f) : 0.0f, (p_77036_1_.getMinionTypeInt() == 8) ? (1.0f - MathHelper.cos(f1 * 0.1f) * 0.2f) : (0.5f + MathHelper.cos(f1 * 0.1f) * 0.2f), 1.0f - MathHelper.cos(f1 * 0.1f) * 0.2f, 1.0f);
            }
            this.setRenderPassModel(this.eyes);
            this.bindTexture((mob.getMinionTypeInt() > 4) ? new ResourceLocation(TheTitans.getTextures("textures/entities", "minions/glow/spider.png")) : new ResourceLocation(TheTitans.getTextures("textures/entities", "minions/glow/spider_normal.png")));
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
    
    protected void renderModel(final EntityCaveSpiderMinion p_77036_1_, final float p_77036_2_, final float p_77036_3_, final float p_77036_4_, final float p_77036_5_, final float p_77036_6_, final float p_77036_7_) {
        this.renderMinionOverlays(p_77036_1_, p_77036_1_, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, p_77036_7_);
    }
    
    protected void renderModel(final EntityLivingBase p_77036_1_, final float p_77036_2_, final float p_77036_3_, final float p_77036_4_, final float p_77036_5_, final float p_77036_6_, final float p_77036_7_) {
        super.renderModel(p_77036_1_, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, p_77036_7_);
        this.renderModel((EntityCaveSpiderMinion)p_77036_1_, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, p_77036_7_);
    }
    
    protected void preRenderCallback(final EntityCaveSpiderMinion p_77041_1_, final float p_77041_2_) {
        if (p_77041_1_.getMinionType() == EnumMinionType.LORD) {
            GL11.glScalef(1.05f, 1.05f, 1.05f);
        }
        GL11.glScalef(0.7f, 0.7f, 0.7f);
    }
    
    protected float getDeathMaxRotation(final EntityCaveSpiderMinion p_77037_1_) {
        return 180.0f;
    }
    
    protected float getDeathMaxRotation(final EntityLivingBase p_77037_1_) {
        return this.getDeathMaxRotation((EntityCaveSpiderMinion)p_77037_1_);
    }
    
    protected void preRenderCallback(final EntityLivingBase p_77041_1_, final float p_77041_2_) {
        this.preRenderCallback((EntityCaveSpiderMinion)p_77041_1_, p_77041_2_);
    }
    
    protected ResourceLocation getEntityTexture(final EntityCaveSpiderMinion minion) {
        return new ResourceLocation("textures/entity/spider/cave_spider.png");
    }
    
    protected ResourceLocation getEntityTexture(final Entity entity) {
        return this.getEntityTexture((EntityCaveSpiderMinion)entity);
    }
}
