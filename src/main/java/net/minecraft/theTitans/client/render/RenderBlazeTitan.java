// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MathHelper;
import net.minecraft.theTitans.TheTitans;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.Entity;
import net.minecraft.entity.titan.EntityBlazeTitan;
import net.minecraft.theTitans.client.models.ModelBlazeTitan;
import net.minecraft.client.model.ModelBase;
import net.minecraft.util.ResourceLocation;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.RenderLiving;

@SideOnly(Side.CLIENT)
public class RenderBlazeTitan extends RenderLiving
{
    private static final ResourceLocation blazeTextures;
    private static final ResourceLocation blaze2Textures;
    private static final ResourceLocation blaze3Textures;
    private static final ResourceLocation blaze4Textures;
    private static final ResourceLocation blaze5Textures;
    private final ModelBase overlayingModel;
    
    public RenderBlazeTitan() {
        super(new ModelBlazeTitan(), 0.5f);
        this.overlayingModel = new ModelBlazeTitan(0.1f);
    }
    
    protected ResourceLocation getEntityTexture(final EntityBlazeTitan entity) {
        switch (entity.getTitanVariant()) {
            case 1: {
                return RenderBlazeTitan.blaze2Textures;
            }
            case 2: {
                return RenderBlazeTitan.blaze3Textures;
            }
            case 3: {
                return RenderBlazeTitan.blaze4Textures;
            }
            case 4: {
                return RenderBlazeTitan.blaze5Textures;
            }
            default: {
                return RenderBlazeTitan.blazeTextures;
            }
        }
    }
    
    protected ResourceLocation getEntityTexture(final Entity entity) {
        return this.getEntityTexture((EntityBlazeTitan)entity);
    }
    
    protected int shouldRenderPass(final EntityBlazeTitan p_77032_1_, final int p_77032_2_, final float p_77032_3_) {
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
                GL11.glColor4f(0.5f + MathHelper.cos(f1 * 0.3f) * 0.2f, 0.3f + MathHelper.cos(f1 * 0.3f) * 0.2f, 0.0f, 1.0f);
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
    
    protected int inheritRenderPass(final EntityBlazeTitan p_77035_1_, final int p_77035_2_, final float p_77035_3_) {
        return -1;
    }
    
    protected int shouldRenderPass(final EntityLivingBase p_77032_1_, final int p_77032_2_, final float p_77032_3_) {
        return this.shouldRenderPass((EntityBlazeTitan)p_77032_1_, p_77032_2_, p_77032_3_);
    }
    
    protected int inheritRenderPass(final EntityLivingBase p_77035_1_, final int p_77035_2_, final float p_77035_3_) {
        return this.inheritRenderPass((EntityBlazeTitan)p_77035_1_, p_77035_2_, p_77035_3_);
    }
    
    protected void func_180592_a(final EntityBlazeTitan p_180592_1_, final float p_180592_2_) {
        final float f1 = p_180592_1_.getTitanSizeMultiplier();
        GL11.glScalef(f1, f1, f1);
        GL11.glTranslatef(0.0f, 1.26f, 0.0f);
    }
    
    protected void preRenderCallback(final EntityLivingBase p_77041_1_, final float p_77041_2_) {
        this.func_180592_a((EntityBlazeTitan)p_77041_1_, p_77041_2_);
    }
    
    public void func_180579_a(final EntityBlazeTitan p_180579_1_, final double p_180579_2_, final double p_180579_4_, final double p_180579_6_, final float p_180579_8_, final float p_180579_9_) {
        super.doRender(p_180579_1_, p_180579_2_, p_180579_4_, p_180579_6_, p_180579_8_, p_180579_9_);
    }
    
    public void doRender(final EntityLiving entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.func_180579_a((EntityBlazeTitan)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    public void doRender(final EntityLivingBase entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.func_180579_a((EntityBlazeTitan)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    public void doRender(final Entity entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.func_180579_a((EntityBlazeTitan)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    static {
        blazeTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/blaze_titan/blaze_titan.png"));
        blaze2Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/blaze_titan/frost_titan.png"));
        blaze3Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/blaze_titan/acid_titan.png"));
        blaze4Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/blaze_titan/dirt_titan.png"));
        blaze5Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/blaze_titan/void_titan.png"));
    }
}
