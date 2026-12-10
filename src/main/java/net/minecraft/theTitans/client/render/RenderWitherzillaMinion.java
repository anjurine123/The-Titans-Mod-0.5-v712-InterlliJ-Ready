// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MathHelper;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.titan.minion.EntityWitherzillaMinion;
import net.minecraft.theTitans.client.models.ModelWitherzillaMinion;
import net.minecraft.util.ResourceLocation;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.RenderLiving;

@SideOnly(Side.CLIENT)
public class RenderWitherzillaMinion extends RenderLiving
{
    private static final ResourceLocation invulnerableWitherTextures;
    private static final ResourceLocation witherTextures;
    private int field_82419_a;
    
    public RenderWitherzillaMinion() {
        super(new ModelWitherzillaMinion(), 1.0f);
        this.field_82419_a = ((ModelWitherzillaMinion)this.mainModel).func_82903_a();
    }
    
    public void doRender(final EntityWitherzillaMinion p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        final int i = ((ModelWitherzillaMinion)this.mainModel).func_82903_a();
        if (i != this.field_82419_a) {
            this.field_82419_a = i;
            this.mainModel = new ModelWitherzillaMinion();
        }
        super.doRender(p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
    }
    
    protected ResourceLocation getEntityTexture(final EntityWitherzillaMinion p_110775_1_) {
        final int i = p_110775_1_.getInvulTime();
        return (i > 0 && (i > 80 || i / 5 % 2 != 1)) ? RenderWitherzillaMinion.invulnerableWitherTextures : RenderWitherzillaMinion.witherTextures;
    }
    
    protected void preRenderCallback(final EntityWitherzillaMinion p_77041_1_, final float p_77041_2_) {
        final int i = p_77041_1_.getInvulTime();
        if (i > 0) {
            final float f1 = 2.0f - (i - p_77041_2_) / 220.0f * 0.5f;
            GL11.glScalef(f1, f1, f1);
        }
        else {
            GL11.glScalef(2.0f, 2.0f, 2.0f);
        }
    }
    
    protected int shouldRenderPass(final EntityWitherzillaMinion p_77032_1_, final int p_77032_2_, final float p_77032_3_) {
        if (p_77032_1_.isArmored()) {
            GL11.glDepthMask(!p_77032_1_.isInvisible());
            if (p_77032_2_ == 1) {
                final float f1 = p_77032_1_.ticksExisted + p_77032_3_;
                this.bindTexture(RenderWitherzillaMinion.invulnerableWitherTextures);
                GL11.glMatrixMode(5890);
                GL11.glLoadIdentity();
                final float f2 = MathHelper.cos(f1 * 0.02f) * 3.0f;
                final float f3 = f1 * 0.01f;
                GL11.glTranslatef(f2, f3, 0.0f);
                this.setRenderPassModel(this.mainModel);
                GL11.glMatrixMode(5888);
                GL11.glEnable(3042);
                final float f4 = 0.5f;
                GL11.glColor4f(f4, f4, f4, 1.0f);
                GL11.glDisable(2896);
                GL11.glBlendFunc(1, 1);
                GL11.glTranslatef(0.0f, -0.01f, 0.0f);
                GL11.glScalef(1.1f, 1.1f, 1.1f);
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
    
    protected int inheritRenderPass(final EntityWitherzillaMinion p_77035_1_, final int p_77035_2_, final float p_77035_3_) {
        return -1;
    }
    
    public void doRender(final EntityLiving p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        this.doRender((EntityWitherzillaMinion)p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
    }
    
    protected void preRenderCallback(final EntityLivingBase p_77041_1_, final float p_77041_2_) {
        this.preRenderCallback((EntityWitherzillaMinion)p_77041_1_, p_77041_2_);
    }
    
    protected int shouldRenderPass(final EntityLivingBase p_77032_1_, final int p_77032_2_, final float p_77032_3_) {
        return this.shouldRenderPass((EntityWitherzillaMinion)p_77032_1_, p_77032_2_, p_77032_3_);
    }
    
    protected int inheritRenderPass(final EntityLivingBase p_77035_1_, final int p_77035_2_, final float p_77035_3_) {
        return this.inheritRenderPass((EntityWitherzillaMinion)p_77035_1_, p_77035_2_, p_77035_3_);
    }
    
    public void doRender(final EntityLivingBase p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        this.doRender((EntityWitherzillaMinion)p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
    }
    
    protected ResourceLocation getEntityTexture(final Entity p_110775_1_) {
        return this.getEntityTexture((EntityWitherzillaMinion)p_110775_1_);
    }
    
    public void doRender(final Entity p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        this.doRender((EntityWitherzillaMinion)p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
    }
    
    static {
        invulnerableWitherTextures = new ResourceLocation("textures/entity/wither/wither_invulnerable.png");
        witherTextures = new ResourceLocation("textures/entity/wither/wither.png");
    }
}
