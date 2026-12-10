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
import net.minecraft.entity.titan.minion.EntityCreeperMinion;
import net.minecraft.entity.titan.minion.IMinion;
import net.minecraft.theTitans.client.models.minions.ModelCreeperMinion;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.RenderLiving;

@SideOnly(Side.CLIENT)
public class RenderCreeperMinion extends RenderLiving
{
    private final ModelCreeperMinion charge;
    private final ModelCreeperMinion eyes;
    private final ModelCreeperMinion overlay;
    private final ModelCreeperMinion overlayShoes;
    private final ModelCreeperMinion overlayHerald;
    
    public RenderCreeperMinion() {
        super(new ModelCreeperMinion(), 0.5f);
        this.charge = new ModelCreeperMinion(2.0f);
        this.eyes = new ModelCreeperMinion(0.01f);
        this.overlay = new ModelCreeperMinion(0.15f);
        this.overlayShoes = new ModelCreeperMinion(0.15f);
        this.overlayHerald = new ModelCreeperMinion(0.151f);
        this.setRenderPassModel(new ModelCreeperMinion());
    }
    
    private void renderMinionOverlays(final IMinion mob, final EntityCreeperMinion p_77036_1_, final float p_77036_2_, final float p_77036_3_, final float p_77036_4_, final float p_77036_5_, final float p_77036_6_, final float p_77036_7_) {
        if (mob != null) {
            if (!p_77036_1_.isInvisible()) {
                if (mob.getMinionTypeInt() > 0) {
                    GL11.glPushMatrix();
                    TheTitans.applyMinionColoringRobes(mob);
                    this.bindTexture(new ResourceLocation(TheTitans.getTextures("textures/entities", "minions/overlay/creeper_overlay.png")));
                    this.overlay.render(p_77036_1_, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, p_77036_7_);
                    GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
                    GL11.glPopMatrix();
                    GL11.glPushMatrix();
                    TheTitans.applyMinionColoringShoes(mob);
                    this.bindTexture(new ResourceLocation(TheTitans.getTextures("textures/entities", "minions/overlay/creeper_overlay_shoes.png")));
                    this.overlayShoes.render(p_77036_1_, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, p_77036_7_);
                    GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
                    GL11.glPopMatrix();
                }
                if (mob.getMinionTypeInt() > 4) {
                    GL11.glPushMatrix();
                    this.bindTexture(new ResourceLocation(TheTitans.getTextures("textures/entities", "minions/overlay/creeper_overlay_herald.png")));
                    this.overlayHerald.render(p_77036_1_, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, p_77036_7_);
                    GL11.glPopMatrix();
                }
            }
            if (mob.getMinionTypeInt() > 4) {
                GL11.glPushMatrix();
                GL11.glEnable(3042);
                GL11.glDisable(2896);
                final float f1 = p_77036_1_.ticksExisted + p_77036_3_;
                GL11.glColor4f((p_77036_1_.getMinionTypeInt() == 8) ? (1.0f - MathHelper.cos(f1 * 0.05f) * 0.2f) : 0.0f, (p_77036_1_.getMinionTypeInt() == 8) ? (1.0f - MathHelper.cos(f1 * 0.05f) * 0.2f) : (0.5f + MathHelper.cos(f1 * 0.01f) * 0.2f), 1.0f - MathHelper.cos(f1 * 0.05f) * 0.2f, 1.0f);
                this.setRenderPassModel(this.eyes);
                this.bindTexture(new ResourceLocation(TheTitans.getTextures("textures/entities", "minions/glow/creeper.png")));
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
    
    protected void renderModel(final EntityCreeperMinion p_77036_1_, final float p_77036_2_, final float p_77036_3_, final float p_77036_4_, final float p_77036_5_, final float p_77036_6_, final float p_77036_7_) {
        this.renderMinionOverlays(p_77036_1_, p_77036_1_, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, p_77036_7_);
    }
    
    protected void renderModel(final EntityLivingBase p_77036_1_, final float p_77036_2_, final float p_77036_3_, final float p_77036_4_, final float p_77036_5_, final float p_77036_6_, final float p_77036_7_) {
        super.renderModel(p_77036_1_, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, p_77036_7_);
        this.renderModel((EntityCreeperMinion)p_77036_1_, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, p_77036_7_);
    }
    
    protected void preRenderCallback(final EntityCreeperMinion p_77041_1_, final float p_77041_2_) {
        if (p_77041_1_.getMinionType() == EnumMinionType.LORD) {
            GL11.glScalef(1.05f, 1.05f, 1.05f);
        }
        float f1 = p_77041_1_.getCreeperFlashIntensity(p_77041_2_);
        final float f2 = 1.0f + MathHelper.sin(f1 * 100.0f) * f1 * 0.01f;
        if (f1 < 0.0f) {
            f1 = 0.0f;
        }
        if (f1 > 1.0f) {
            f1 = 1.0f;
        }
        f1 *= f1;
        f1 *= f1;
        final float f3 = (1.0f + f1 * 0.4f) * f2;
        final float f4 = (1.0f + f1 * 0.1f) / f2;
        GL11.glScalef(f3, f4, f3);
    }
    
    protected int getColorMultiplier(final EntityCreeperMinion p_77030_1_, final float p_77030_2_, final float p_77030_3_) {
        final float f2 = p_77030_1_.getCreeperFlashIntensity(p_77030_3_);
        if ((int)(f2 * 10.0f) % 2 == 0) {
            return 0;
        }
        int i = (int)(f2 * 0.2f * 255.0f);
        if (i < 0) {
            i = 0;
        }
        if (i > 255) {
            i = 255;
        }
        final short short1 = 255;
        final short short2 = 255;
        final short short3 = 255;
        return i << 24 | short1 << 16 | short2 << 8 | short3;
    }
    
    protected ResourceLocation getEntityTexture(final EntityCreeperMinion entity) {
        return new ResourceLocation("textures/entity/creeper/creeper.png");
    }
    
    protected int shouldRenderPass(final EntityCreeperMinion p_77032_1_, final int p_77032_2_, final float p_77032_3_) {
        if (p_77032_1_.getPowered()) {
            GL11.glDepthMask(!p_77032_1_.isInvisible());
            if (p_77032_2_ == 1) {
                final float f1 = p_77032_1_.ticksExisted + p_77032_3_;
                this.bindTexture(new ResourceLocation("textures/entity/creeper/creeper_armor.png"));
                GL11.glMatrixMode(5890);
                GL11.glLoadIdentity();
                final float f2 = f1 * 0.01f;
                final float f3 = f1 * 0.01f;
                GL11.glTranslatef(f2, f3, 0.0f);
                this.setRenderPassModel(this.charge);
                GL11.glMatrixMode(5888);
                GL11.glEnable(3042);
                final float f4 = 0.5f + p_77032_1_.getMinionTypeInt() * 0.05f;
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
    
    protected int inheritRenderPass(final EntityCreeperMinion p_77035_1_, final int p_77035_2_, final float p_77035_3_) {
        return -1;
    }
    
    protected int shouldRenderPass(final EntityLivingBase p_77032_1_, final int p_77032_2_, final float p_77032_3_) {
        return this.shouldRenderPass((EntityCreeperMinion)p_77032_1_, p_77032_2_, p_77032_3_);
    }
    
    protected void preRenderCallback(final EntityLivingBase p_77041_1_, final float p_77041_2_) {
        this.preRenderCallback((EntityCreeperMinion)p_77041_1_, p_77041_2_);
    }
    
    protected int getColorMultiplier(final EntityLivingBase p_77030_1_, final float p_77030_2_, final float p_77030_3_) {
        return this.getColorMultiplier((EntityCreeperMinion)p_77030_1_, p_77030_2_, p_77030_3_);
    }
    
    protected ResourceLocation getEntityTexture(final Entity entity) {
        return this.getEntityTexture((EntityCreeperMinion)entity);
    }
}
