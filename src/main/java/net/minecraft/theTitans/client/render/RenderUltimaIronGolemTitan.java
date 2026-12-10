// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render;

import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.EntityLiving;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.titan.EntityIronGolemTitan;
import net.minecraft.theTitans.client.models.ModelIronGolemTitan;
import net.minecraft.util.ResourceLocation;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.RenderLiving;

@SideOnly(Side.CLIENT)
public class RenderUltimaIronGolemTitan extends RenderLiving
{
    private static final ResourceLocation ironGolemTextures;

    public RenderUltimaIronGolemTitan() {
        super(new ModelIronGolemTitan(), 1.0f);
        ModelIronGolemTitan golemModel;
        this.setRenderPassModel(golemModel = (ModelIronGolemTitan)this.mainModel);
    }
    
    protected ResourceLocation getEntityTexture(final EntityIronGolemTitan entity) {
        return RenderUltimaIronGolemTitan.ironGolemTextures;
    }
    
    protected void func_180588_a(final EntityIronGolemTitan p_180588_1_, final float p_180588_2_, final float p_180588_3_, final float p_180588_4_) {
        super.rotateCorpse(p_180588_1_, p_180588_2_, p_180588_3_, p_180588_4_);
    }
    
    protected void rotateCorpse(final EntityLivingBase p_77043_1_, final float p_77043_2_, final float p_77043_3_, final float p_77043_4_) {
        this.func_180588_a((EntityIronGolemTitan)p_77043_1_, p_77043_2_, p_77043_3_, p_77043_4_);
    }
    
    protected ResourceLocation getEntityTexture(final Entity entity) {
        return this.getEntityTexture((EntityIronGolemTitan)entity);
    }
    
    protected void func_180592_a(final EntityIronGolemTitan p_180592_1_, final float p_180592_2_) {
        final float fl = p_180592_1_.getTitanSizeMultiplier();
        GL11.glScalef(fl, fl, fl);
        GL11.glTranslatef(0.0f, 0.0275f, 0.0f);
    }
    
    protected void preRenderCallback(final EntityLivingBase p_77041_1_, final float p_77041_2_) {
        this.func_180592_a((EntityIronGolemTitan)p_77041_1_, p_77041_2_);
    }
    
    public void func_180579_a(final EntityIronGolemTitan p_180579_1_, final double p_180579_2_, final double p_180579_4_, final double p_180579_6_, final float p_180579_8_, final float p_180579_9_) {
        super.doRender(p_180579_1_, p_180579_2_, p_180579_4_, p_180579_6_, p_180579_8_, p_180579_9_);
    }
    
    public void doRender(final EntityLiving entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.func_180579_a((EntityIronGolemTitan)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    public void doRender(final EntityLivingBase entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.func_180579_a((EntityIronGolemTitan)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    public void doRender(final Entity entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.func_180579_a((EntityIronGolemTitan)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    static {
        ironGolemTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/golem_titans/iron_golem_titan.png"));
    }
}
