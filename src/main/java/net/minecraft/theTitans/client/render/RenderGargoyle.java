// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render;

import net.minecraft.theTitans.TheTitans;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.theTitans.client.models.ModelBeam;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.Entity;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.titan.EntityGargoyle;
import net.minecraft.client.model.ModelBase;
import net.minecraft.theTitans.client.models.ModelGargoyle;
import net.minecraft.util.ResourceLocation;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.RenderLiving;

@SideOnly(Side.CLIENT)
public class RenderGargoyle extends RenderLiving
{
    private static final ResourceLocation stoneGargoyleTextures;
    private static final ResourceLocation sandstoneGargoyleTextures;
    private static final ResourceLocation obsidianGargoyleTextures;
    private static final ResourceLocation goldenGargoyleTextures;
    private static final ResourceLocation ironGargoyleTextures;
    private static final ResourceLocation endstoneGargoyleTextures;
    private static final ResourceLocation nethraticGargoyleTextures;
    private static final ResourceLocation gargoyleBeamTextures;
    
    public RenderGargoyle() {
        super(new ModelGargoyle(), 0.8f);
    }
    
    protected ResourceLocation getEntityTexture(final EntityGargoyle entity) {
        switch (entity.getGargoyleType()) {
            default: {
                return RenderGargoyle.stoneGargoyleTextures;
            }
            case 1: {
                return RenderGargoyle.sandstoneGargoyleTextures;
            }
            case 2: {
                return RenderGargoyle.obsidianGargoyleTextures;
            }
            case 3: {
                return RenderGargoyle.goldenGargoyleTextures;
            }
            case 4: {
                return RenderGargoyle.ironGargoyleTextures;
            }
            case 5: {
                return RenderGargoyle.endstoneGargoyleTextures;
            }
            case 6: {
                return RenderGargoyle.nethraticGargoyleTextures;
            }
        }
    }
    
    protected void func_180588_a(final EntityGargoyle p_180588_1_, final float p_180588_2_, final float p_180588_3_, final float p_180588_4_) {
        super.rotateCorpse(p_180588_1_, p_180588_2_, p_180588_3_, p_180588_4_);
        if (!p_180588_1_.onGround || p_180588_1_.getAggressive()) {
            GL11.glRotatef(75.0f, -1.0f, 0.0f, 0.0f);
            GL11.glTranslatef(0.0f, -1.0f, 1.0f);
        }
        if (p_180588_1_.getGargoyleType() == 1) {
            GL11.glScalef(0.75f, 1.0f, 0.75f);
        }
        if (p_180588_1_.getGargoyleType() == 2) {
            GL11.glScalef(1.25f, 1.0f, 1.25f);
        }
        if (p_180588_1_.getGargoyleType() == 3) {
            GL11.glScalef(1.1f, 1.0f, 1.1f);
        }
        if (p_180588_1_.getGargoyleType() == 4) {
            GL11.glScalef(1.2f, 1.0f, 1.2f);
        }
        if (p_180588_1_.getGargoyleType() == 5) {
            GL11.glScalef(1.1f, 1.1f, 1.1f);
        }
        if (p_180588_1_.getGargoyleType() == 6) {
            GL11.glScalef(1.05f, 0.95f, 1.05f);
        }
    }
    
    protected void rotateCorpse(final EntityLivingBase p_77043_1_, final float p_77043_2_, final float p_77043_3_, final float p_77043_4_) {
        this.func_180588_a((EntityGargoyle)p_77043_1_, p_77043_2_, p_77043_3_, p_77043_4_);
    }
    
    protected ResourceLocation getEntityTexture(final Entity entity) {
        return this.getEntityTexture((EntityGargoyle)entity);
    }
    
    protected int shouldRenderPass(final EntityGargoyle p_77032_1_, final int p_77032_2_, final float p_77032_3_) {
        final int i1 = MathHelper.floor_double(p_77032_1_.posX);
        final int j = MathHelper.floor_double(p_77032_1_.boundingBox.minY - 0.5);
        final int k = MathHelper.floor_double(p_77032_1_.posZ);
        final boolean flag = p_77032_1_.worldObj.getBlock(i1, j, k) == p_77032_1_.getFavoriteBlockToPerch();
        if (p_77032_1_.getGargoyleType() == 3) {
            GL11.glDepthMask(!p_77032_1_.isInvisible());
            if (p_77032_2_ == 1) {
                final ModelBase modelmatter = new ModelBeam();
                ((ModelGargoyle)this.mainModel).Torso.postRender(0.020833334f);
                ((ModelGargoyle)this.mainModel).Body.postRender(0.020833334f);
                ((ModelGargoyle)this.mainModel).Head.postRender(0.020833334f);
                final float f1 = p_77032_1_.ticksExisted + p_77032_3_;
                this.bindTexture(RenderGargoyle.gargoyleBeamTextures);
                GL11.glTranslatef(0.0f, -0.5f, 0.0f);
                if (!p_77032_1_.onGround) {
                    GL11.glTranslatef(0.0f, 0.25f, 0.0f);
                }
                if (flag) {
                    GL11.glTranslatef(0.0f, 0.3f, -0.65f);
                }
                GL11.glRotatef(90.0f, 1.0f, 0.0f, 0.0f);
                GL11.glScalef(0.75f, 10.0f, 0.4f);
                GL11.glMatrixMode(5890);
                GL11.glLoadIdentity();
                final float f2 = f1 * 0.01f;
                GL11.glTranslatef(0.0f, f2, 0.0f);
                this.setRenderPassModel(modelmatter);
                GL11.glMatrixMode(5888);
                GL11.glEnable(3042);
                final float f3 = 0.5f;
                GL11.glColor4f(f3, f3, f3, f3);
                modelmatter.render(p_77032_1_, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
                GL11.glDisable(2896);
                GL11.glBlendFunc(1, 1);
                GL11.glEnable(3042);
                GL11.glDisable(3008);
                GL11.glBlendFunc(1, 1);
                GL11.glDisable(2896);
                final char c0 = '\uf0f0';
                final int j2 = c0 % 65536;
                final int k2 = c0 / 65536;
                OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, j2, k2);
                GL11.glEnable(2896);
                GL11.glColor4f(1.0f, 1.0f, 1.0f, 2.0f);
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
    
    protected int shouldRenderPass(final EntityLivingBase p_77032_1_, final int p_77032_2_, final float p_77032_3_) {
        return this.shouldRenderPass((EntityGargoyle)p_77032_1_, p_77032_2_, p_77032_3_);
    }
    
    static {
        stoneGargoyleTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "gargoyle1.png"));
        sandstoneGargoyleTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "gargoyle2.png"));
        obsidianGargoyleTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "gargoyle3.png"));
        goldenGargoyleTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "gargoyle4.png"));
        ironGargoyleTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "gargoyle5.png"));
        endstoneGargoyleTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "gargoyle6.png"));
        nethraticGargoyleTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "gargoyle7.png"));
        gargoyleBeamTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "gargoyle_beam.png"));
    }
}
