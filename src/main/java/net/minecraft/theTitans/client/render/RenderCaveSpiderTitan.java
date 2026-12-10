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
import net.minecraft.entity.titan.EntityCaveSpiderTitan;
import net.minecraft.theTitans.client.models.ModelSpiderTitan;
import net.minecraft.client.model.ModelBase;
import net.minecraft.util.ResourceLocation;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.RenderLiving;

@SideOnly(Side.CLIENT)
public class RenderCaveSpiderTitan extends RenderLiving
{
    private static final ResourceLocation spiderEyesTextures;
    private static final ResourceLocation caveSpiderTextures;
    private static final ResourceLocation caveSpider2Textures;
    private static final ResourceLocation caveSpider3Textures;
    private static final ResourceLocation caveSpider4Textures;
    private static final ResourceLocation caveSpider4EyesTextures;
    private static final ResourceLocation caveSpider5Textures;
    private static final ResourceLocation caveSpider5EyesTextures;
    private static final ResourceLocation spider2EyesTextures;
    private static final ResourceLocation spider2Textures;
    private final ModelBase overlayingModel;
    
    public RenderCaveSpiderTitan() {
        super(new ModelSpiderTitan(), 0.7f);
        this.overlayingModel = new ModelSpiderTitan(0.1f);
        this.setRenderPassModel(new ModelSpiderTitan());
    }
    
    protected float getDeathMaxRotation(final EntityCaveSpiderTitan p_77037_1_) {
        return 180.0f;
    }
    
    protected ResourceLocation getEntityTexture(final EntityCaveSpiderTitan entity) {
        switch (entity.getTitanVariant()) {
            case 1: {
                return RenderCaveSpiderTitan.caveSpider2Textures;
            }
            case 2: {
                return RenderCaveSpiderTitan.caveSpider3Textures;
            }
            case 3: {
                return RenderCaveSpiderTitan.caveSpider4Textures;
            }
            case 4: {
                return RenderCaveSpiderTitan.caveSpider5Textures;
            }
            case 5: {
                return RenderCaveSpiderTitan.spider2Textures;
            }
            default: {
                return RenderCaveSpiderTitan.caveSpiderTextures;
            }
        }
    }
    
    protected int shouldRenderPass(final EntityCaveSpiderTitan p_77032_1_, final int p_77032_2_, final float p_77032_3_) {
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
                GL11.glColor4f(0.6f + MathHelper.cos(f1 * 0.1f) * 0.3f, 0.0f, 0.0f, 1.0f);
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
        if (p_77032_1_.getTitanVariant() == 1) {
            return -1;
        }
        if (p_77032_2_ != 0) {
            return -1;
        }
        switch (p_77032_1_.getTitanVariant()) {
            case 3: {
                this.bindTexture(RenderCaveSpiderTitan.caveSpider4EyesTextures);
                break;
            }
            case 4: {
                this.bindTexture(RenderCaveSpiderTitan.caveSpider5EyesTextures);
                break;
            }
            case 5: {
                this.bindTexture(RenderCaveSpiderTitan.spider2EyesTextures);
                break;
            }
            default: {
                this.bindTexture(RenderCaveSpiderTitan.spiderEyesTextures);
                break;
            }
        }
        GL11.glEnable(3042);
        GL11.glDisable(3008);
        GL11.glBlendFunc(1, 1);
        GL11.glDepthMask(!p_77032_1_.isInvisible());
        final char c0 = '\uf0f0';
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
        return this.shouldRenderPass((EntityCaveSpiderTitan)p_77032_1_, p_77032_2_, p_77032_3_);
    }
    
    protected float getDeathMaxRotation(final EntityLivingBase p_77037_1_) {
        return this.getDeathMaxRotation((EntityCaveSpiderTitan)p_77037_1_);
    }
    
    protected ResourceLocation getEntityTexture(final Entity entity) {
        return this.getEntityTexture((EntityCaveSpiderTitan)entity);
    }
    
    protected void func_180592_a(final EntityCaveSpiderTitan p_180592_1_, final float p_180592_2_) {
        final float f1 = p_180592_1_.getTitanSizeMultiplier();
        GL11.glScalef(f1, f1, f1);
    }
    
    protected void preRenderCallback(final EntityLivingBase p_77041_1_, final float p_77041_2_) {
        this.func_180592_a((EntityCaveSpiderTitan)p_77041_1_, p_77041_2_);
    }
    
    public void func_180579_a(final EntityCaveSpiderTitan p_180579_1_, final double p_180579_2_, final double p_180579_4_, final double p_180579_6_, final float p_180579_8_, final float p_180579_9_) {
        super.doRender(p_180579_1_, p_180579_2_, p_180579_4_, p_180579_6_, p_180579_8_, p_180579_9_);
    }
    
    public void doRender(final EntityLiving entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.func_180579_a((EntityCaveSpiderTitan)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    public void doRender(final EntityLivingBase entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.func_180579_a((EntityCaveSpiderTitan)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    public void doRender(final Entity entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.func_180579_a((EntityCaveSpiderTitan)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    static {
        spiderEyesTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/spider_titan/spider_titan_eyes.png"));
        caveSpiderTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/spider_titan/cave_spider_titan/cave_spider_titan.png"));
        caveSpider2Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/spider_titan/cave_spider_titan/jesus_spider_titan.png"));
        caveSpider3Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/spider_titan/cave_spider_titan/ore_spider_titan.png"));
        caveSpider4Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/spider_titan/cave_spider_titan/venomous_spider_titan.png"));
        caveSpider4EyesTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/spider_titan/cave_spider_titan/venomous_spider_titan_eyes.png"));
        caveSpider5Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/spider_titan/cave_spider_titan/ice_spider_titan.png"));
        caveSpider5EyesTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/spider_titan/cave_spider_titan/ice_spider_titan_eyes.png"));
        spider2EyesTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/spider_titan/void_spider_titan_eyes.png"));
        spider2Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/spider_titan/void_spider_titan.png"));
    }
}
