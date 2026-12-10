// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render.minions;

import net.minecraft.entity.titan.minion.EnumMinionType;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.entity.EntityLiving;
import net.minecraft.block.material.Material;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.theTitans.TheTitans;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.titan.minion.EntityEndermanMinion;
import net.minecraft.entity.titan.minion.IMinion;

import java.util.Random;
import net.minecraft.theTitans.client.models.minions.ModelEndermanMinion;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.RenderLiving;

@SideOnly(Side.CLIENT)
public class RenderEndermanMinion extends RenderLiving
{
    private final ModelEndermanMinion model;
    private final ModelEndermanMinion eyes;
    private final ModelEndermanMinion overlay;
    private final ModelEndermanMinion overlayHerald;
    private final Random rnd;
    
    public RenderEndermanMinion() {
        super(new ModelEndermanMinion(0.0f), 0.5f);
        this.eyes = new ModelEndermanMinion(0.01f);
        this.overlay = new ModelEndermanMinion(0.15f);
        this.overlayHerald = new ModelEndermanMinion(0.151f);
        this.rnd = new Random();
        this.model = (ModelEndermanMinion)this.mainModel;
        this.setRenderPassModel(this.mainModel);
    }
    
    private void renderMinionOverlays(final IMinion mob, final EntityEndermanMinion p_77036_1_, final float p_77036_2_, final float p_77036_3_, final float p_77036_4_, final float p_77036_5_, final float p_77036_6_, final float p_77036_7_) {
        if (mob != null) {
            if (!p_77036_1_.isInvisible()) {
                if (mob.getMinionTypeInt() > 0) {
                    GL11.glPushMatrix();
                    TheTitans.applyMinionColoringRobes(mob);
                    this.bindTexture(new ResourceLocation(TheTitans.getTextures("textures/entities", "minions/overlay/enderman_overlay.png")));
                    this.overlay.render(p_77036_1_, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, p_77036_7_);
                    GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
                    GL11.glPopMatrix();
                }
                if (mob.getMinionTypeInt() > 4) {
                    GL11.glPushMatrix();
                    this.bindTexture(new ResourceLocation(TheTitans.getTextures("textures/entities", "minions/overlay/enderman_overlay_herald.png")));
                    this.overlayHerald.render(p_77036_1_, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, p_77036_7_);
                    GL11.glPopMatrix();
                }
            }
            GL11.glPushMatrix();
            GL11.glEnable(3042);
            GL11.glDisable(2896);
            final float f1 = p_77036_1_.ticksExisted + p_77036_3_;
            final boolean flag = TheTitans.isHeraldLevel(mob.getMinionType());
            if (flag) {
                GL11.glColor4f((p_77036_1_.getMinionTypeInt() == 8) ? (1.0f - MathHelper.cos(f1 * 0.05f) * 0.2f) : 0.0f, (p_77036_1_.getMinionTypeInt() == 8) ? (1.0f - MathHelper.cos(f1 * 0.05f) * 0.2f) : (0.5f + MathHelper.cos(f1 * 0.01f) * 0.2f), 1.0f - MathHelper.cos(f1 * 0.05f) * 0.2f, 1.0f);
            }
            this.setRenderPassModel(this.eyes);
            this.bindTexture(flag ? new ResourceLocation(TheTitans.getTextures("textures/entities", "minions/glow/enderman.png")) : new ResourceLocation("textures/entity/enderman/enderman_eyes.png"));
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
    
    protected void renderModel(final EntityEndermanMinion p_77036_1_, final float p_77036_2_, final float p_77036_3_, final float p_77036_4_, final float p_77036_5_, final float p_77036_6_, final float p_77036_7_) {
        this.renderMinionOverlays(p_77036_1_, p_77036_1_, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, p_77036_7_);
    }
    
    protected void renderModel(final EntityLivingBase p_77036_1_, final float p_77036_2_, final float p_77036_3_, final float p_77036_4_, final float p_77036_5_, final float p_77036_6_, final float p_77036_7_) {
        super.renderModel(p_77036_1_, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, p_77036_7_);
        this.renderModel((EntityEndermanMinion)p_77036_1_, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, p_77036_7_);
    }
    
    public void doRender(final EntityEndermanMinion entity, double x, final double y, double z, final float p_76986_8_, final float partialTicks) {
        final boolean carrying = entity.func_146080_bZ().getMaterial() != Material.air;
        final boolean attacking = entity.isScreaming() || entity.getAITarget() != null || entity.getAttackTarget() != null;
        this.model.isCarrying = carrying;
        this.model.isAttacking = attacking;
        this.eyes.isCarrying = this.model.isCarrying;
        this.eyes.isAttacking = this.model.isAttacking;
        this.overlay.isCarrying = this.model.isCarrying;
        this.overlay.isAttacking = this.model.isAttacking;
        this.overlayHerald.isCarrying = this.model.isCarrying;
        this.overlayHerald.isAttacking = this.model.isAttacking;
        final double d3 = 0.01;
        if (this.model.isAttacking) {
            x += this.rnd.nextGaussian() * d3;
            z += this.rnd.nextGaussian() * d3;
        }
        super.doRender(entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    protected ResourceLocation func_180573_a(final EntityEndermanMinion minion) {
        return new ResourceLocation("textures/entity/enderman/enderman.png");
    }
    
    protected void renderEquippedItems(final EntityEndermanMinion p_77029_1_, final float p_77029_2_) {
        super.renderEquippedItems(p_77029_1_, p_77029_2_);
        if (p_77029_1_.func_146080_bZ().getMaterial() != Material.air) {
            GL11.glEnable(32826);
            GL11.glPushMatrix();
            float f1 = 0.5f;
            GL11.glTranslatef(0.0f, 0.6875f, -0.75f);
            f1 *= 1.0f;
            GL11.glRotatef(20.0f, 1.0f, 0.0f, 0.0f);
            GL11.glRotatef(45.0f, 0.0f, 1.0f, 0.0f);
            GL11.glScalef(-f1, -f1, f1);
            final int i = p_77029_1_.getBrightnessForRender(p_77029_2_);
            final int j = i % 65536;
            final int k = i / 65536;
            OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, j, k);
            GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
            this.bindTexture(TextureMap.locationBlocksTexture);
            this.field_147909_c.renderBlockAsItem(p_77029_1_.func_146080_bZ(), p_77029_1_.getCarryingData(), 1.0f);
            GL11.glPopMatrix();
            GL11.glDisable(32826);
        }
    }
    
    public void doRender(final EntityLiving p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        this.doRender((EntityEndermanMinion)p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
    }
    
    protected void renderEquippedItems(final EntityLivingBase p_77029_1_, final float p_77029_2_) {
        this.renderEquippedItems((EntityEndermanMinion)p_77029_1_, p_77029_2_);
    }
    
    public void doRender(final EntityLivingBase entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.doRender((EntityEndermanMinion)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    protected ResourceLocation getEntityTexture(final Entity entity) {
        return this.func_180573_a((EntityEndermanMinion)entity);
    }
    
    public void doRender(final Entity entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.doRender((EntityEndermanMinion)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    protected void preRenderCallback(final EntityEndermanMinion p_77041_1_, final float p_77041_2_) {
        if (p_77041_1_.getMinionType() == EnumMinionType.LORD) {
            GL11.glScalef(1.05f, 1.05f, 1.05f);
        }
    }
    
    protected void preRenderCallback(final EntityLivingBase p_77041_1_, final float p_77041_2_) {
        this.preRenderCallback((EntityEndermanMinion)p_77041_1_, p_77041_2_);
    }
}
