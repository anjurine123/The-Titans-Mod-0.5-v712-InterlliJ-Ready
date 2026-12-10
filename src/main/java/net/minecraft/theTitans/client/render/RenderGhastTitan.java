// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render;

import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.titan.EntityGhastTitan;
import net.minecraft.theTitans.client.models.ModelGhastTitan;
import net.minecraft.util.ResourceLocation;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.RenderLiving;

@SideOnly(Side.CLIENT)
public class RenderGhastTitan extends RenderLiving
{
    private static final ResourceLocation ghastTextures;
    private static final ResourceLocation ghastShootingTextures;
    private static final ResourceLocation ghast2Textures;
    private static final ResourceLocation ghast2ShootingTextures;
    private static final ResourceLocation ghast3Textures;
    private static final ResourceLocation ghast3ShootingTextures;
    
    public RenderGhastTitan() {
        super(new ModelGhastTitan(), 4.0f);
    }
    
    protected ResourceLocation func_180576_a(final EntityGhastTitan entity) {
        switch (entity.getTitanVariant()) {
            case 1: {
                return entity.func_110182_bF() ? RenderGhastTitan.ghast2ShootingTextures : RenderGhastTitan.ghast2Textures;
            }
            case 2: {
                return entity.func_110182_bF() ? RenderGhastTitan.ghast3ShootingTextures : RenderGhastTitan.ghast3Textures;
            }
            default: {
                return entity.func_110182_bF() ? RenderGhastTitan.ghastShootingTextures : RenderGhastTitan.ghastTextures;
            }
        }
    }
    
    protected void preRenderCallback(final EntityGhastTitan p_77041_1_, final float p_77041_2_) {
        float f1 = (p_77041_1_.prevAttackCounter + (p_77041_1_.attackCounter - p_77041_1_.prevAttackCounter) * p_77041_2_) / 20.0f;
        if (f1 < 0.0f) {
            f1 = 0.0f;
        }
        f1 = 1.0f / (f1 * f1 * f1 * f1 * f1 * 2.0f + 1.0f);
        final float f2 = (8.0f + f1) / 2.0f;
        final float f3 = (8.0f + 1.0f / f1) / 2.0f;
        GL11.glScalef(f3, f2, f3);
        final float f4 = p_77041_1_.getTitanSizeMultiplier();
        GL11.glScalef(f4, f4, f4);
        if (p_77041_1_.hurtTime > 0) {
            GL11.glDepthFunc(514);
            GL11.glDisable(3553);
            GL11.glEnable(3042);
            GL11.glBlendFunc(770, 771);
            GL11.glColor4f(1.0f, 0.0f, 0.0f, 0.5f);
            GL11.glEnable(3553);
            GL11.glDisable(3042);
            GL11.glDepthFunc(515);
        }
    }
    
    protected void preRenderCallback(final EntityLivingBase p_77041_1_, final float p_77041_2_) {
        this.preRenderCallback((EntityGhastTitan)p_77041_1_, p_77041_2_);
    }
    
    protected ResourceLocation getEntityTexture(final Entity entity) {
        return this.func_180576_a((EntityGhastTitan)entity);
    }
    
    public void func_180579_a(final EntityGhastTitan p_180579_1_, final double p_180579_2_, final double p_180579_4_, final double p_180579_6_, final float p_180579_8_, final float p_180579_9_) {
        super.doRender(p_180579_1_, p_180579_2_, p_180579_4_, p_180579_6_, p_180579_8_, p_180579_9_);
    }
    
    public void doRender(final EntityLiving entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.func_180579_a((EntityGhastTitan)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    public void doRender(final EntityLivingBase entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.func_180579_a((EntityGhastTitan)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    public void doRender(final Entity entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.func_180579_a((EntityGhastTitan)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    static {
        ghastTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/ghast_titan/ghast_titan.png"));
        ghastShootingTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/ghast_titan/ghast_titan_shooting.png"));
        ghast2Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/ghast_titan/lightning_ghast_titan.png"));
        ghast2ShootingTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/ghast_titan/lightning_ghast_titan_shooting.png"));
        ghast3Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/ghast_titan/obsidian_ghast_titan.png"));
        ghast3ShootingTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/ghast_titan/obsidian_ghast_titan_shooting.png"));
    }
}
