// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render;

import net.minecraft.entity.Entity;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.titan.EntitySlimeTitan;
import net.minecraft.client.model.ModelBase;
import net.minecraft.util.ResourceLocation;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.RenderLiving;

@SideOnly(Side.CLIENT)
public class RenderSlimeTitan extends RenderLiving
{
    private static final ResourceLocation slimeTextures;
    private final ModelBase scaleAmount;
    
    public RenderSlimeTitan(final ModelBase p_i1267_1_, final ModelBase p_i1267_2_, final float p_i1267_3_) {
        super(p_i1267_1_, p_i1267_3_);
        this.scaleAmount = p_i1267_2_;
    }
    
    protected int shouldRenderPass(final EntitySlimeTitan p_77032_1_, final int p_77032_2_, final float p_77032_3_) {
        if (p_77032_1_.isInvisible()) {
            return 0;
        }
        if (p_77032_2_ == 0) {
            this.setRenderPassModel(this.scaleAmount);
            GL11.glEnable(2977);
            GL11.glEnable(3042);
            GL11.glBlendFunc(770, 771);
            return 1;
        }
        if (p_77032_2_ == 1) {
            GL11.glDisable(3042);
            GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        }
        return -1;
    }
    
    protected int shouldRenderPass(final EntityLivingBase p_77032_1_, final int p_77032_2_, final float p_77032_3_) {
        return this.shouldRenderPass((EntitySlimeTitan)p_77032_1_, p_77032_2_, p_77032_3_);
    }
    
    public void doRender(final EntitySlimeTitan p_177124_1_, final double p_177124_2_, final double p_177124_4_, final double p_177124_6_, final float p_177124_8_, final float p_177124_9_) {
        this.shadowSize = 0.25f * p_177124_1_.getSlimeSize();
        super.doRender(p_177124_1_, p_177124_2_, p_177124_4_, p_177124_6_, p_177124_8_, p_177124_9_);
    }
    
    protected void rotateCorpse(final EntityLivingBase p_77043_1_, final float p_77043_2_, final float p_77043_3_, final float p_77043_4_) {
        GL11.glRotatef(180.0f - p_77043_3_, 0.0f, 1.0f, 0.0f);
        if (p_77043_1_.deathTime > 0) {
            float f3 = (p_77043_1_.deathTime + p_77043_4_ - 1.0f) / 20.0f * 1.6f;
            f3 = MathHelper.sqrt_float(f3);
            if (f3 > 1.0f) {
                f3 = 1.0f;
            }
            GL11.glScalef(1.0f + f3 * 2.0f, 1.0f - f3 * 0.99f, 1.0f + f3 * 2.0f);
        }
    }
    
    protected void preRenderCallback(final EntitySlimeTitan p_77041_1_, final float p_77041_2_) {
        final float f1 = (float)p_77041_1_.getSlimeSize();
        final float f2 = (p_77041_1_.prevSquishFactor + (p_77041_1_.squishFactor - p_77041_1_.prevSquishFactor) * p_77041_2_) / (f1 * 0.5f + 1.0f);
        final float f3 = 1.0f / (f2 + 1.0f);
        GL11.glScalef(f3 * f1, 1.0f / f3 * f1, f3 * f1);
        final float fl = p_77041_1_.getTitanSizeMultiplier();
        GL11.glScalef(fl, fl, fl);
        final float f4 = 0.025f + (p_77041_1_.getTitanHealth() - p_77041_1_.getTitanMaxHealth()) / p_77041_1_.getTitanMaxHealth() * 0.5f;
        final float f5 = 1.0f + MathHelper.cos((p_77041_1_.ticksExisted + p_77041_1_.getEntityId() + p_77041_2_) * f4) * f4;
        final float f6 = 1.0f + MathHelper.sin((p_77041_1_.ticksExisted + p_77041_1_.getEntityId() + p_77041_2_) * f4 + 0.785f) * f4;
        if (p_77041_1_.deathTime <= 0) {
            GL11.glScalef(f5, f6, f5);
        }
        GL11.glTranslatef(0.0f, 0.0075f, 0.0f);
    }
    
    protected ResourceLocation getEntityTexture(final EntitySlimeTitan entity) {
        return RenderSlimeTitan.slimeTextures;
    }
    
    public void doRender(final EntityLiving entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.doRender((EntitySlimeTitan)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    protected void preRenderCallback(final EntityLivingBase p_77041_1_, final float p_77041_2_) {
        this.preRenderCallback((EntitySlimeTitan)p_77041_1_, p_77041_2_);
    }
    
    public void doRender(final EntityLivingBase entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.doRender((EntitySlimeTitan)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    protected ResourceLocation getEntityTexture(final Entity entity) {
        return this.getEntityTexture((EntitySlimeTitan)entity);
    }
    
    public void doRender(final Entity entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.doRender((EntitySlimeTitan)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    static {
        slimeTextures = new ResourceLocation("textures/entity/slime/slime.png");
    }
}
