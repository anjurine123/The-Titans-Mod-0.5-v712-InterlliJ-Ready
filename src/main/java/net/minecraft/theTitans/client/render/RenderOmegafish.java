// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.util.MathHelper;
import net.minecraft.theTitans.TheTitans;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.titan.EntitySilverfishTitan;
import net.minecraft.theTitans.client.models.ModelOmegafish;
import net.minecraft.util.ResourceLocation;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.RenderLiving;

@SideOnly(Side.CLIENT)
public class RenderOmegafish extends RenderLiving
{
    private static final ResourceLocation silverfishTextures;
    private static final ResourceLocation silverfish2Textures;
    private static final ResourceLocation silverfish3Textures;
    private static final ResourceLocation silverfish4Textures;
    private static final ResourceLocation silverfish5Textures;
    private static final ResourceLocation silverfish6Textures;
    private static final ResourceLocation silverfish6OverlayTextures;
    private static final ResourceLocation silverfish7Textures;
    private static final ResourceLocation silverfish7OverlayTextures;
    
    public RenderOmegafish() {
        super(new ModelOmegafish(), 0.3f);
    }
    
    protected float func_180584_a(final EntitySilverfishTitan p_180584_1_) {
        return 180.0f;
    }
    
    protected ResourceLocation getEntityTexture(final EntitySilverfishTitan entity) {
        switch (entity.getTitanVariant()) {
            case 1: {
                return RenderOmegafish.silverfish2Textures;
            }
            case 2: {
                return RenderOmegafish.silverfish3Textures;
            }
            case 3: {
                return RenderOmegafish.silverfish4Textures;
            }
            case 4: {
                return RenderOmegafish.silverfish5Textures;
            }
            case 5: {
                return RenderOmegafish.silverfish6Textures;
            }
            case 6: {
                return RenderOmegafish.silverfish7Textures;
            }
            default: {
                return RenderOmegafish.silverfishTextures;
            }
        }
    }
    
    protected int shouldRenderPass(final EntitySilverfishTitan p_77032_1_, final int p_77032_2_, final float p_77032_3_) {
        if (p_77032_1_.isArmored() && p_77032_1_.isEntityAlive()) {
            GL11.glDepthMask(!p_77032_1_.isInvisible());
            if (p_77032_2_ == 1) {
                final float f1 = p_77032_1_.ticksExisted + p_77032_3_;
                this.bindTexture(TheTitans.genericTitanWhiteTexture32x64);
                GL11.glMatrixMode(5890);
                GL11.glLoadIdentity();
                final float f2 = MathHelper.cos(f1 * 0.05f) * 3.0f;
                final float f3 = f1 * 0.01f;
                GL11.glTranslatef(f2, f3, 0.0f);
                this.setRenderPassModel(this.mainModel);
                GL11.glMatrixMode(5888);
                GL11.glEnable(3042);
                GL11.glColor4f(0.5f, 0.5f, 0.5f, 1.0f);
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
        if (p_77032_1_.getTitanVariant() != 5 && p_77032_1_.getTitanVariant() != 6) {
            return -1;
        }
        if (p_77032_2_ != 0) {
            return -1;
        }
        switch (p_77032_1_.getTitanVariant()) {
            case 6: {
                this.bindTexture(RenderOmegafish.silverfish7OverlayTextures);
                break;
            }
            default: {
                this.bindTexture(RenderOmegafish.silverfish6OverlayTextures);
                break;
            }
        }
        GL11.glEnable(3042);
        GL11.glDisable(3008);
        GL11.glBlendFunc(1, 1);
        GL11.glDepthMask(!p_77032_1_.isInvisible());
        final int c0 = 15728880;
        final int j = c0 % 65536;
        final int k = c0 / 65536;
        OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, j, k);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        this.setRenderPassModel(this.mainModel);
        if (p_77032_1_.getAnimID() == 10 && p_77032_1_.deathTicks > 200) {
            GL11.glColor4f(0.0f, 0.0f, 0.0f, 0.0f);
        }
        return 1;
    }
    
    protected int inheritRenderPass(final EntitySilverfishTitan p_77035_1_, final int p_77035_2_, final float p_77035_3_) {
        return -1;
    }
    
    protected int shouldRenderPass(final EntityLivingBase p_77032_1_, final int p_77032_2_, final float p_77032_3_) {
        return this.shouldRenderPass((EntitySilverfishTitan)p_77032_1_, p_77032_2_, p_77032_3_);
    }
    
    protected int inheritRenderPass(final EntityLivingBase p_77035_1_, final int p_77035_2_, final float p_77035_3_) {
        return this.inheritRenderPass((EntitySilverfishTitan)p_77035_1_, p_77035_2_, p_77035_3_);
    }
    
    protected float getDeathMaxRotation(final EntityLivingBase p_77037_1_) {
        return this.func_180584_a((EntitySilverfishTitan)p_77037_1_);
    }
    
    protected ResourceLocation getEntityTexture(final Entity entity) {
        return this.getEntityTexture((EntitySilverfishTitan)entity);
    }
    
    protected void func_180592_a(final EntitySilverfishTitan p_180592_1_, final float p_180592_2_) {
        final float f1 = p_180592_1_.getTitanSizeMultiplier();
        if (p_180592_1_.isBurrowing) {
            GL11.glTranslatef(0.0f, 8.0f, 0.0f);
        }
        GL11.glScalef(f1, f1, f1);
        GL11.glTranslatef(0.0f, 0.01f, 0.0f);
    }
    
    protected void preRenderCallback(final EntityLivingBase p_77041_1_, final float p_77041_2_) {
        this.func_180592_a((EntitySilverfishTitan)p_77041_1_, p_77041_2_);
    }
    
    public void func_180579_a(final EntitySilverfishTitan p_180579_1_, final double p_180579_2_, final double p_180579_4_, final double p_180579_6_, final float p_180579_8_, final float p_180579_9_) {
        super.doRender(p_180579_1_, p_180579_2_, p_180579_4_, p_180579_6_, p_180579_8_, p_180579_9_);
    }
    
    public void doRender(final EntityLiving entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.func_180579_a((EntitySilverfishTitan)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    public void doRender(final EntityLivingBase entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.func_180579_a((EntitySilverfishTitan)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    public void doRender(final Entity entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.func_180579_a((EntitySilverfishTitan)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    static {
        silverfishTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/omegafish/omegafish.png"));
        silverfish2Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/omegafish/omegaworm.png"));
        silverfish3Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/omegafish/frostfish.png"));
        silverfish4Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/omegafish/seafish.png"));
        silverfish5Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/omegafish/poisonfish.png"));
        silverfish6Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/omegafish/magmafish.png"));
        silverfish6OverlayTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/omegafish/magmafish_eyes.png"));
        silverfish7Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/omegafish/voidfish.png"));
        silverfish7OverlayTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/omegafish/voidfish_eyes.png"));
    }
}
