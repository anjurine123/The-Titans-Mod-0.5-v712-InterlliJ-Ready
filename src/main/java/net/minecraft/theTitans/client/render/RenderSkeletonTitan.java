// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render;

import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.util.MathHelper;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.titan.EntitySkeletonTitan;
import net.minecraft.client.model.ModelBase;
import net.minecraft.theTitans.client.models.ModelSkeletonTitan;
import net.minecraft.util.ResourceLocation;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.RenderLiving;

@SideOnly(Side.CLIENT)
public class RenderSkeletonTitan extends RenderLiving
{
    private static final ResourceLocation skeletonTitanTextures;
    private static final ResourceLocation skeletonTitanPull1Textures;
    private static final ResourceLocation skeletonTitanPull2Textures;
    private static final ResourceLocation skeletonTitanPull3Textures;
    private static final ResourceLocation skeletonTitan2Textures;
    private static final ResourceLocation skeletonTitan2Pull1Textures;
    private static final ResourceLocation skeletonTitan2Pull2Textures;
    private static final ResourceLocation skeletonTitan2Pull3Textures;
    private static final ResourceLocation skeletonTitan3Textures;
    private static final ResourceLocation skeletonTitan4Textures;
    private static final ResourceLocation skeletonTitan4Pull1Textures;
    private static final ResourceLocation skeletonTitan4Pull2Textures;
    private static final ResourceLocation skeletonTitan4Pull3Textures;
    private static final ResourceLocation skeletonTitan5Textures;
    private static final ResourceLocation skeletonTitan5Pull1Textures;
    private static final ResourceLocation skeletonTitan5Pull2Textures;
    private static final ResourceLocation skeletonTitan5Pull3Textures;
    private static final ResourceLocation witherSkeletonTextures;
    private static final ResourceLocation witherSkeleton2Textures;
    private static final ResourceLocation witherSkeleton2OverlayTextures;
    private static final ResourceLocation witherSkeleton3Textures;
    private final ModelSkeletonTitan skeletonModel;
    private final ModelBase overlayingModel;
    
    public RenderSkeletonTitan() {
        super(new ModelSkeletonTitan(), 0.5f);
        this.overlayingModel = new ModelSkeletonTitan(0.1f);
        this.skeletonModel = (ModelSkeletonTitan)this.mainModel;
    }
    
    public void doRender(final EntitySkeletonTitan entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.skeletonModel.isWither = entity.getSkeletonType() == 1;
        super.doRender(entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    protected void preRenderCallback(final EntitySkeletonTitan p_77041_1_, final float p_77041_2_) {
        final float f1 = p_77041_1_.getTitanSizeMultiplier();
        GL11.glScalef(f1, f1, f1);
        GL11.glTranslatef(0.0f, 0.0075f, 0.0f);
    }
    
    protected ResourceLocation func_180577_a(final EntitySkeletonTitan entity) {
        if (entity.getSkeletonType() == 1) {
            switch (entity.getTitanVariant()) {
                case 1: {
                    return RenderSkeletonTitan.witherSkeleton2Textures;
                }
                case 2: {
                    return RenderSkeletonTitan.witherSkeleton3Textures;
                }
                default: {
                    return RenderSkeletonTitan.witherSkeletonTextures;
                }
            }
        }
        else {
            switch (entity.getTitanVariant()) {
                case 1: {
                    return entity.attackTimer >= 30 ? RenderSkeletonTitan.skeletonTitan2Pull3Textures : entity.attackTimer < 30 && entity.attackTimer >= 20 ? RenderSkeletonTitan.skeletonTitan2Pull2Textures : entity.attackTimer >= 10 ? RenderSkeletonTitan.skeletonTitan2Pull1Textures : RenderSkeletonTitan.skeletonTitan2Textures;
                }
                case 2: {
                    return RenderSkeletonTitan.skeletonTitan3Textures;
                }
                case 3: {
                    return entity.attackTimer >= 30 ? RenderSkeletonTitan.skeletonTitan4Pull3Textures : entity.attackTimer < 30 && entity.attackTimer >= 20 ? RenderSkeletonTitan.skeletonTitan4Pull2Textures : entity.attackTimer >= 10 ? RenderSkeletonTitan.skeletonTitan4Pull1Textures : RenderSkeletonTitan.skeletonTitan4Textures;
                }
                case 4: {
                    return entity.attackTimer >= 30 ? RenderSkeletonTitan.skeletonTitan5Pull3Textures : entity.attackTimer < 30 && entity.attackTimer >= 20 ? RenderSkeletonTitan.skeletonTitan5Pull2Textures : entity.attackTimer >= 10 ? RenderSkeletonTitan.skeletonTitan5Pull1Textures : RenderSkeletonTitan.skeletonTitan5Textures;
                }
                default: {
                    return entity.attackTimer >= 30 ? RenderSkeletonTitan.skeletonTitanPull3Textures : entity.attackTimer < 30 && entity.attackTimer >= 20 ? RenderSkeletonTitan.skeletonTitanPull2Textures : entity.attackTimer >= 10 ? RenderSkeletonTitan.skeletonTitanPull1Textures : RenderSkeletonTitan.skeletonTitanTextures;
                }
            }
        }
    }
    
    protected ResourceLocation getEntityTexture(final EntityLiving entity) {
        return this.func_180577_a((EntitySkeletonTitan)entity);
    }
    
    protected void preRenderCallback(final EntityLivingBase p_77041_1_, final float p_77041_2_) {
        this.preRenderCallback((EntitySkeletonTitan)p_77041_1_, p_77041_2_);
    }
    
    protected ResourceLocation getEntityTexture(final Entity entity) {
        return this.func_180577_a((EntitySkeletonTitan)entity);
    }
    
    protected int shouldRenderPass(final EntitySkeletonTitan p_77032_1_, final int p_77032_2_, final float p_77032_3_) {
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
                ((ModelSkeletonTitan)this.overlayingModel).HeldItem.showModel = false;
                ((ModelSkeletonTitan)this.overlayingModel).HeldItem2.showModel = false;
                GL11.glMatrixMode(5888);
                GL11.glEnable(3042);
                if (p_77032_1_.getSkeletonType() == 1) {
                    switch (p_77032_1_.getTitanVariant()) {
                        case 1: {
                            GL11.glColor4f(0.9f + MathHelper.cos(f1 * 0.05f) * 0.2f, 0.3f, 0.2f, 1.0f);
                            break;
                        }
                        case 2: {
                            GL11.glColor4f(0.2f, 0.2f, 0.3f, 1.0f);
                            break;
                        }
                        default: {
                            GL11.glColor4f(0.1f, 0.1f, 0.1f, 1.0f);
                            break;
                        }
                    }
                }
                else {
                    switch (p_77032_1_.getTitanVariant()) {
                        case 1: {
                            GL11.glColor4f(0.76f + MathHelper.cos(f1 * 0.05f) * 0.1f, 0.69f, 0.5f, 1.0f);
                            break;
                        }
                        case 2: {
                            GL11.glColor4f(0.7f + MathHelper.cos(f1 * 0.5f) * 0.3f, 0.0f, 0.7f + MathHelper.cos(f1 * 0.5f) * 0.3f, 1.0f);
                            break;
                        }
                        case 3: {
                            GL11.glColor4f(0.1f, 0.5f, 0.6f + MathHelper.cos(f1 * 0.05f) * 0.1f, 1.0f);
                            break;
                        }
                        case 4: {
                            GL11.glColor4f(0.4f, 0.0f, 0.4f, 1.0f);
                            break;
                        }
                        default: {
                            GL11.glColor4f(0.5f, 0.6f + MathHelper.cos(f1 * 0.05f) * 0.1f, 0.6f + MathHelper.cos(f1 * 0.05f) * 0.1f, 1.0f);
                            break;
                        }
                    }
                }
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
        if (p_77032_1_.getTitanVariant() != 1 || p_77032_1_.getSkeletonType() != 1) {
            return -1;
        }
        if (p_77032_2_ != 0) {
            return -1;
        }
        this.bindTexture(RenderSkeletonTitan.witherSkeleton2OverlayTextures);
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
    
    protected int inheritRenderPass(final EntitySkeletonTitan p_77035_1_, final int p_77035_2_, final float p_77035_3_) {
        return -1;
    }
    
    protected int shouldRenderPass(final EntityLivingBase p_77032_1_, final int p_77032_2_, final float p_77032_3_) {
        return this.shouldRenderPass((EntitySkeletonTitan)p_77032_1_, p_77032_2_, p_77032_3_);
    }
    
    protected int inheritRenderPass(final EntityLivingBase p_77035_1_, final int p_77035_2_, final float p_77035_3_) {
        return this.inheritRenderPass((EntitySkeletonTitan)p_77035_1_, p_77035_2_, p_77035_3_);
    }
    
    public void func_180579_a(final EntitySkeletonTitan p_180579_1_, final double p_180579_2_, final double p_180579_4_, final double p_180579_6_, final float p_180579_8_, final float p_180579_9_) {
        super.doRender(p_180579_1_, p_180579_2_, p_180579_4_, p_180579_6_, p_180579_8_, p_180579_9_);
    }
    
    public void doRender(final EntityLiving entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.func_180579_a((EntitySkeletonTitan)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    public void doRender(final EntityLivingBase entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.func_180579_a((EntitySkeletonTitan)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    public void doRender(final Entity entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.func_180579_a((EntitySkeletonTitan)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    static {
        skeletonTitanTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/skeleton_titan/skeleton_titan.png"));
        skeletonTitanPull1Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/skeleton_titan/skeleton_titan_pulling_0.png"));
        skeletonTitanPull2Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/skeleton_titan/skeleton_titan_pulling_1.png"));
        skeletonTitanPull3Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/skeleton_titan/skeleton_titan_pulling_2.png"));
        skeletonTitan2Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/skeleton_titan/sand_skeleton_titan.png"));
        skeletonTitan2Pull1Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/skeleton_titan/sand_skeleton_titan_pulling_0.png"));
        skeletonTitan2Pull2Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/skeleton_titan/sand_skeleton_titan_pulling_1.png"));
        skeletonTitan2Pull3Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/skeleton_titan/sand_skeleton_titan_pulling_2.png"));
        skeletonTitan3Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/skeleton_titan/guitar_skeleton_titan.png"));
        skeletonTitan4Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/skeleton_titan/sleepy_skeleton_titan.png"));
        skeletonTitan4Pull1Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/skeleton_titan/sleepy_skeleton_titan_pulling_0.png"));
        skeletonTitan4Pull2Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/skeleton_titan/sleepy_skeleton_titan_pulling_1.png"));
        skeletonTitan4Pull3Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/skeleton_titan/sleepy_skeleton_titan_pulling_2.png"));
        skeletonTitan5Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/skeleton_titan/void_skeleton_titan.png"));
        skeletonTitan5Pull1Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/skeleton_titan/void_skeleton_titan_pulling_0.png"));
        skeletonTitan5Pull2Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/skeleton_titan/void_skeleton_titan_pulling_1.png"));
        skeletonTitan5Pull3Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/skeleton_titan/void_skeleton_titan_pulling_2.png"));
        witherSkeletonTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/skeleton_titan/wither_skeleton_titan/wither_skeleton_titan.png"));
        witherSkeleton2Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/skeleton_titan/wither_skeleton_titan/solar_skeleton_titan.png"));
        witherSkeleton2OverlayTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/skeleton_titan/wither_skeleton_titan/solar_skeleton_titan_eyes.png"));
        witherSkeleton3Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/skeleton_titan/wither_skeleton_titan/reaper_skeleton_titan.png"));
    }
}
