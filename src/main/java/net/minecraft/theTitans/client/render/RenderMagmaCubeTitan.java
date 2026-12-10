// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.titan.EntityMagmaCubeTitan;
import net.minecraft.theTitans.client.models.ModelMagmaCubeTitan;
import net.minecraft.util.ResourceLocation;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.RenderLiving;

@SideOnly(Side.CLIENT)
public class RenderMagmaCubeTitan extends RenderLiving
{
    private static final ResourceLocation magmaCubeTextures;
    
    public RenderMagmaCubeTitan() {
        super(new ModelMagmaCubeTitan(), 0.25f);
    }
    
    protected ResourceLocation getEntityTexture(final EntityMagmaCubeTitan entity) {
        return RenderMagmaCubeTitan.magmaCubeTextures;
    }
    
    protected void preRenderCallback(final EntityMagmaCubeTitan p_77041_1_, final float p_77041_2_) {
        final int i = p_77041_1_.getSlimeSize();
        final float f1 = (p_77041_1_.prevSquishFactor + (p_77041_1_.squishFactor - p_77041_1_.prevSquishFactor) * p_77041_2_) / (i * 0.5f + 1.0f);
        final float f2 = 1.0f / (f1 + 1.0f);
        final float f3 = (float)i;
        GL11.glScalef(f2 * f3, 1.0f / f2 * f3, f2 * f3);
        final float fl = p_77041_1_.getTitanSizeMultiplier();
        GL11.glScalef(fl, fl, fl);
        GL11.glTranslatef(0.0f, 0.0275f, 0.0f);
    }
    
    protected void preRenderCallback(final EntityLivingBase p_77041_1_, final float p_77041_2_) {
        this.preRenderCallback((EntityMagmaCubeTitan)p_77041_1_, p_77041_2_);
    }
    
    protected ResourceLocation getEntityTexture(final Entity entity) {
        return this.getEntityTexture((EntityMagmaCubeTitan)entity);
    }
    
    public void doRender(final EntityMagmaCubeTitan p_177124_1_, final double p_177124_2_, final double p_177124_4_, final double p_177124_6_, final float p_177124_8_, final float p_177124_9_) {
        this.shadowSize = 0.25f * p_177124_1_.getSlimeSize();
        super.doRender(p_177124_1_, p_177124_2_, p_177124_4_, p_177124_6_, p_177124_8_, p_177124_9_);
    }
    
    public void doRender(final EntityLiving entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.doRender((EntityMagmaCubeTitan)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    public void doRender(final EntityLivingBase entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.doRender((EntityMagmaCubeTitan)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    public void doRender(final Entity entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.doRender((EntityMagmaCubeTitan)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    static {
        magmaCubeTextures = new ResourceLocation("textures/entity/slime/magmacube.png");
    }
}
