// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render;

import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.EntityLiving;
import net.minecraft.theTitans.client.models.ModelBeam;
import net.minecraft.entity.Entity;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.titan.EntityGargoyleTitan;
import net.minecraft.client.model.ModelBase;
import net.minecraft.theTitans.client.models.ModelGargoyleTitan;
import net.minecraft.util.ResourceLocation;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.RenderLiving;

@SideOnly(Side.CLIENT)
public class RenderGargoyleTitan extends RenderLiving
{
    private static final ResourceLocation ironGolemTextures;
    
    public RenderGargoyleTitan() {
        super(new ModelGargoyleTitan(), 1.0f);
    }
    
    protected ResourceLocation getEntityTexture(final EntityGargoyleTitan entity) {
        return RenderGargoyleTitan.ironGolemTextures;
    }
    
    protected void func_180588_a(final EntityGargoyleTitan p_180588_1_, final float p_180588_2_, final float p_180588_3_, final float p_180588_4_) {
        super.rotateCorpse(p_180588_1_, p_180588_2_, p_180588_3_, p_180588_4_);
        if (p_180588_1_.limbSwingAmount >= 0.01) {
            final float f3 = 13.0f;
            final float f4 = p_180588_1_.limbSwing - p_180588_1_.limbSwingAmount * (1.0f - p_180588_4_) + 6.0f;
            final float f5 = (Math.abs(f4 / 2.0f % f3 - f3 * 0.5f) - f3 * 0.25f) / (f3 * 0.25f);
            GL11.glRotatef(3.5f * f5, 0.0f, 0.0f, 1.0f);
        }
    }
    
    protected void rotateCorpse(final EntityLivingBase p_77043_1_, final float p_77043_2_, final float p_77043_3_, final float p_77043_4_) {
        this.func_180588_a((EntityGargoyleTitan)p_77043_1_, p_77043_2_, p_77043_3_, p_77043_4_);
    }
    
    protected ResourceLocation getEntityTexture(final Entity entity) {
        return this.getEntityTexture((EntityGargoyleTitan)entity);
    }
    
    protected int shouldRenderPass(final EntityGargoyleTitan p_77032_1_, final int p_77032_2_, final float p_77032_3_) {
        if (p_77032_1_.getAnimID() == 5 && p_77032_1_.getAnimTick() > 24 && p_77032_1_.getAnimTick() < 36) {
            GL11.glDepthMask(!p_77032_1_.isInvisible());
            if (p_77032_2_ == 1) {
                final ModelBase modelmatter = new ModelBeam();
                ((ModelGargoyleTitan)this.mainModel).Torso.postRender(0.020833334f);
                ((ModelGargoyleTitan)this.mainModel).Body.postRender(0.020833334f);
                ((ModelGargoyleTitan)this.mainModel).Head.postRender(0.020833334f);
                final float f1 = p_77032_1_.ticksExisted + p_77032_3_;
                this.bindTexture(new ResourceLocation("textures/blocks/water_still.png"));
                GL11.glRotatef(90.0f, 1.0f, 0.0f, 0.0f);
                GL11.glScalef(0.5f, 10.0f, 0.5f);
                GL11.glTranslatef(0.0f, -0.035f, 0.35f);
                GL11.glMatrixMode(5890);
                GL11.glLoadIdentity();
                final float f2 = f1 * 0.01f;
                GL11.glTranslatef(0.0f, f2, 0.0f);
                this.setRenderPassModel(modelmatter);
                GL11.glMatrixMode(5888);
                GL11.glEnable(3042);
                final float f3 = 0.9f;
                GL11.glColor4f(f3, f3, f3, f3);
                modelmatter.render(p_77032_1_, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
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
                return -1;
            }
        }
        return -1;
    }
    
    protected int shouldRenderPass(final EntityLivingBase p_77032_1_, final int p_77032_2_, final float p_77032_3_) {
        return this.shouldRenderPass((EntityGargoyleTitan)p_77032_1_, p_77032_2_, p_77032_3_);
    }
    
    protected void func_180592_a(final EntityGargoyleTitan p_180592_1_, final float p_180592_2_) {
        final float f1 = p_180592_1_.getTitanSizeMultiplier();
        GL11.glScalef(f1, f1, f1);
        GL11.glTranslatef(0.0f, 0.0275f, 0.0f);
    }
    
    protected void preRenderCallback(final EntityLivingBase p_77041_1_, final float p_77041_2_) {
        this.func_180592_a((EntityGargoyleTitan)p_77041_1_, p_77041_2_);
    }
    
    public void func_180579_a(final EntityGargoyleTitan p_180579_1_, final double p_180579_2_, final double p_180579_4_, final double p_180579_6_, final float p_180579_8_, final float p_180579_9_) {
        super.doRender(p_180579_1_, p_180579_2_, p_180579_4_, p_180579_6_, p_180579_8_, p_180579_9_);
    }
    
    public void doRender(final EntityLiving entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.func_180579_a((EntityGargoyleTitan)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    public void doRender(final EntityLivingBase entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.func_180579_a((EntityGargoyleTitan)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    public void doRender(final Entity entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.func_180579_a((EntityGargoyleTitan)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    static {
        ironGolemTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/golem_titans/gargoyle_titan.png"));
    }
}
