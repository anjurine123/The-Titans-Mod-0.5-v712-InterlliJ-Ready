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
import net.minecraft.entity.titan.EntitySpiderTitan;
import net.minecraft.theTitans.client.models.ModelSpiderTitan;
import net.minecraft.client.model.ModelBase;
import net.minecraft.util.ResourceLocation;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.RenderLiving;

@SideOnly(Side.CLIENT)
public class RenderSpiderTitan extends RenderLiving
{
    private static final ResourceLocation spiderEyesTextures;
    private static final ResourceLocation spiderTextures;
    private static final ResourceLocation spider2EyesTextures;
    private static final ResourceLocation spider2Textures;
    private static final ResourceLocation spider3EyesTextures;
    private static final ResourceLocation spider3Textures;
    private static final ResourceLocation spider4EyesTextures;
    private static final ResourceLocation spider4Textures;
    private static final ResourceLocation spider5EyesTextures;
    private static final ResourceLocation spider5Textures;
    private final ModelBase overlayingModel;
    
    public RenderSpiderTitan() {
        super(new ModelSpiderTitan(), 1.0f);
        this.overlayingModel = new ModelSpiderTitan(0.1f);
        this.setRenderPassModel(new ModelSpiderTitan());
    }
    
    protected float getDeathMaxRotation(final EntitySpiderTitan p_77037_1_) {
        return 180.0f;
    }
    
    protected ResourceLocation getEntityTexture(final EntitySpiderTitan entity) {
        switch (entity.getTitanVariant()) {
            case 1: {
                return RenderSpiderTitan.spider2Textures;
            }
            case 2: {
                return RenderSpiderTitan.spider3Textures;
            }
            case 3: {
                return RenderSpiderTitan.spider4Textures;
            }
            case 4: {
                return RenderSpiderTitan.spider5Textures;
            }
            default: {
                return RenderSpiderTitan.spiderTextures;
            }
        }
    }
    
    protected int shouldRenderPass(final EntitySpiderTitan p_77032_1_, final int p_77032_2_, final float p_77032_3_) {
        if (p_77032_1_.isArmored() && p_77032_1_.isEntityAlive()) {
            GL11.glDepthMask(!p_77032_1_.isInvisible());
            if (p_77032_2_ == 1) {
                final float f1 = p_77032_1_.ticksExisted + p_77032_3_;
                this.bindTexture(TheTitans.genericTitanWhiteTexture64x64);
                GL11.glMatrixMode(5890);
                GL11.glLoadIdentity();
                final float f2 = MathHelper.cos(f1 * 0.02f) * 5.0f;
                final float f3 = f1 * 0.01f;
                GL11.glTranslatef(MathHelper.cos(f1 * 0.2f), f3, f2);
                this.setRenderPassModel(this.overlayingModel);
                GL11.glMatrixMode(5888);
                GL11.glEnable(3042);
                GL11.glColor4f(0.6f + MathHelper.cos(f1 * 0.05f) * 0.3f, 0.0f, 0.0f, 1.0f);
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
        if (p_77032_2_ != 0) {
            return -1;
        }
        switch (p_77032_1_.getTitanVariant()) {
            case 1: {
                this.bindTexture(RenderSpiderTitan.spider2EyesTextures);
                break;
            }
            case 2: {
                this.bindTexture(RenderSpiderTitan.spider3EyesTextures);
                break;
            }
            case 3: {
                this.bindTexture(RenderSpiderTitan.spider4EyesTextures);
                break;
            }
            case 4: {
                this.bindTexture(RenderSpiderTitan.spider5EyesTextures);
                break;
            }
            default: {
                this.bindTexture(RenderSpiderTitan.spiderEyesTextures);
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
    
    protected int shouldRenderPass(final EntityLivingBase p_77032_1_, final int p_77032_2_, final float p_77032_3_) {
        return this.shouldRenderPass((EntitySpiderTitan)p_77032_1_, p_77032_2_, p_77032_3_);
    }
    
    protected float getDeathMaxRotation(final EntityLivingBase p_77037_1_) {
        return this.getDeathMaxRotation((EntitySpiderTitan)p_77037_1_);
    }
    
    protected ResourceLocation getEntityTexture(final Entity entity) {
        return this.getEntityTexture((EntitySpiderTitan)entity);
    }
    
    protected void func_180592_a(final EntitySpiderTitan p_180592_1_, final float p_180592_2_) {
        final float f1 = p_180592_1_.getTitanSizeMultiplier();
        GL11.glScalef(f1, f1, f1);
    }
    
    protected void preRenderCallback(final EntityLivingBase p_77041_1_, final float p_77041_2_) {
        this.func_180592_a((EntitySpiderTitan)p_77041_1_, p_77041_2_);
    }
    
    public void func_180579_a(final EntitySpiderTitan p_180579_1_, final double p_180579_2_, final double p_180579_4_, final double p_180579_6_, final float p_180579_8_, final float p_180579_9_) {
        super.doRender(p_180579_1_, p_180579_2_, p_180579_4_, p_180579_6_, p_180579_8_, p_180579_9_);
    }
    
    public void doRender(final EntityLiving entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.func_180579_a((EntitySpiderTitan)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    public void doRender(final EntityLivingBase entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.func_180579_a((EntitySpiderTitan)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    public void doRender(final Entity entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.func_180579_a((EntitySpiderTitan)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    static {
        spiderEyesTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/spider_titan/spider_titan_eyes.png"));
        spiderTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/spider_titan/spider_titan.png"));
        spider2EyesTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/spider_titan/test_spider_titan_eyes.png"));
        spider2Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/spider_titan/test_spider_titan.png"));
        spider3EyesTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/spider_titan/mycelium_spider_titan_eyes.png"));
        spider3Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/spider_titan/mycelium_spider_titan.png"));
        spider4EyesTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/spider_titan/lunar_spider_titan_eyes.png"));
        spider4Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/spider_titan/lunar_spider_titan.png"));
        spider5EyesTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/spider_titan/void_spider_titan_eyes.png"));
        spider5Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/spider_titan/void_spider_titan.png"));
    }
}
