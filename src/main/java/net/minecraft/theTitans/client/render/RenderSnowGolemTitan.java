// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.RenderBlocks;
import net.minecraft.block.Block;
import net.minecraftforge.client.MinecraftForgeClient;
import net.minecraftforge.client.IItemRenderer;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import java.util.Calendar;
import net.minecraft.entity.titan.EntitySnowGolemTitan;
import net.minecraft.util.MathHelper;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.model.ModelSnowMan;
import net.minecraft.util.ResourceLocation;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.RenderLiving;

@SideOnly(Side.CLIENT)
public class RenderSnowGolemTitan extends RenderLiving
{
    private static final ResourceLocation snowManTextures;
    private final ModelSnowMan snowmanModel;
    
    public RenderSnowGolemTitan() {
        super(new ModelSnowMan(), 0.5f);
        this.setRenderPassModel(this.snowmanModel = (ModelSnowMan)this.mainModel);
    }
    
    protected void rotateCorpse(final EntityLivingBase p_77043_1_, final float p_77043_2_, final float p_77043_3_, final float p_77043_4_) {
        GL11.glRotatef(180.0f - p_77043_3_, 0.0f, 1.0f, 0.0f);
        if (p_77043_1_.deathTime > 0) {
            float f3 = (p_77043_1_.deathTime + p_77043_4_ - 1.0f) / 20.0f * 1.6f;
            f3 = MathHelper.sqrt_float(f3);
            if (f3 > 1.0f) {
                f3 = 1.0f;
            }
            GL11.glScalef(1.0f + f3 * 1.05f, 1.0f - f3 * 0.5f, 1.0f + f3 * 1.05f);
        }
    }
    
    protected void renderEquippedItems(final EntitySnowGolemTitan p_77029_1_, final float p_77029_2_) {
        super.renderEquippedItems(p_77029_1_, p_77029_2_);
        GL11.glEnable(32826);
        final Calendar calendar = Calendar.getInstance();
        ItemStack itemstack;
        if (calendar.get(Calendar.MONTH) + 1 == 10 && calendar.get(Calendar.DATE) >= 29) {
            itemstack = new ItemStack((p_77029_1_.getHealth() <= p_77029_1_.getMaxHealth() / 2.0f) ? Blocks.end_portal_frame : Blocks.ender_chest, 1);
        }
        else {
            itemstack = new ItemStack((p_77029_1_.getHealth() <= p_77029_1_.getMaxHealth() / 2.0f) ? Blocks.pumpkin : Blocks.lit_pumpkin, 1);
        }
        if (itemstack.getItem() instanceof ItemBlock) {
            GL11.glPushMatrix();
            if (p_77029_1_.getHealth() > p_77029_1_.getMaxHealth() / 2.0f) {
                OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, 240.0f, 240.0f);
                GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
                this.setRenderPassModel(this.mainModel);
            }
            this.snowmanModel.head.postRender(0.0625f);
            final IItemRenderer customRenderer = MinecraftForgeClient.getItemRenderer(itemstack, IItemRenderer.ItemRenderType.EQUIPPED);
            final boolean is3D = customRenderer != null && customRenderer.shouldUseRenderHelper(IItemRenderer.ItemRenderType.EQUIPPED, itemstack, IItemRenderer.ItemRendererHelper.BLOCK_3D);
            if (is3D || RenderBlocks.renderItemIn3d(Block.getBlockFromItem(itemstack.getItem()).getRenderType())) {
                final float f1 = 0.625f;
                GL11.glTranslatef(0.0f, -0.3437f, 0.0f);
                GL11.glRotatef(90.0f, 0.0f, 1.0f, 0.0f);
                GL11.glScalef(f1, -f1, f1);
            }
            if (p_77029_1_.getHealth() > p_77029_1_.getMaxHealth() / 4.0f) {
                this.renderManager.itemRenderer.renderItem(p_77029_1_, itemstack, 0);
            }
            GL11.glPopMatrix();
        }
    }
    
    protected void renderEquippedItems(final EntityLivingBase p_77029_1_, final float p_77029_2_) {
        this.renderEquippedItems((EntitySnowGolemTitan)p_77029_1_, p_77029_2_);
    }
    
    protected ResourceLocation func_180587_a(final EntitySnowGolemTitan p_180587_1_) {
        return RenderSnowGolemTitan.snowManTextures;
    }
    
    protected ResourceLocation getEntityTexture(final Entity entity) {
        return this.func_180587_a((EntitySnowGolemTitan)entity);
    }
    
    protected void func_180592_a(final EntitySnowGolemTitan p_180592_1_, final float p_180592_2_) {
        final float f1 = p_180592_1_.getTitanSizeMultiplier();
        GL11.glScalef(f1, f1, f1);
        GL11.glTranslatef(0.0f, 0.039f, 0.0f);
    }
    
    protected void preRenderCallback(final EntityLivingBase p_77041_1_, final float p_77041_2_) {
        this.func_180592_a((EntitySnowGolemTitan)p_77041_1_, p_77041_2_);
    }
    
    public void func_180579_a(final EntitySnowGolemTitan p_180579_1_, final double p_180579_2_, final double p_180579_4_, final double p_180579_6_, final float p_180579_8_, final float p_180579_9_) {
        super.doRender(p_180579_1_, p_180579_2_, p_180579_4_, p_180579_6_, p_180579_8_, p_180579_9_);
    }
    
    public void doRender(final EntityLiving entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.func_180579_a((EntitySnowGolemTitan)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    public void doRender(final EntityLivingBase entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.func_180579_a((EntitySnowGolemTitan)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    public void doRender(final Entity entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.func_180579_a((EntitySnowGolemTitan)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    static {
        snowManTextures = new ResourceLocation("textures/entity/snowman.png");
    }
}
