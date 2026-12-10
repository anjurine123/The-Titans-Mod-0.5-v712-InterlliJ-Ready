// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.titan.minion.EntityGhastGuard;
import net.minecraft.theTitans.client.models.minions.ModelGhastMinion;
import net.minecraft.util.ResourceLocation;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.RenderLiving;

@SideOnly(Side.CLIENT)
public class RenderGhastGuard extends RenderLiving
{
    private static final ResourceLocation ghastTextures;
    private static final ResourceLocation ghastShootingTextures;
    
    public RenderGhastGuard() {
        super(new ModelGhastMinion(), 3.0f);
    }
    
    protected ResourceLocation func_180576_a(final EntityGhastGuard p_180576_1_) {
        return p_180576_1_.func_110182_bF() ? RenderGhastGuard.ghastShootingTextures : RenderGhastGuard.ghastTextures;
    }
    
    protected void preRenderCallback(final EntityGhastGuard p_77041_1_, final float p_77041_2_) {
        float f1 = (p_77041_1_.prevAttackCounter + (p_77041_1_.attackCounter - p_77041_1_.prevAttackCounter) * p_77041_2_) / 20.0f;
        if (f1 < 0.0f) {
            f1 = 0.0f;
        }
        f1 = 1.0f / (f1 * f1 * f1 * f1 * f1 * 2.0f + 1.0f);
        final float f2 = (8.0f + f1) / 2.0f;
        final float f3 = (8.0f + 1.0f / f1) / 2.0f;
        GL11.glScalef(f3, f2, f3);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glTranslatef(0.0f, 0.5f, 0.0f);
    }
    
    protected void preRenderCallback(final EntityLivingBase p_77041_1_, final float p_77041_2_) {
        this.preRenderCallback((EntityGhastGuard)p_77041_1_, p_77041_2_);
    }
    
    protected ResourceLocation getEntityTexture(final Entity entity) {
        return this.func_180576_a((EntityGhastGuard)entity);
    }
    
    static {
        ghastTextures = new ResourceLocation("textures/entity/ghast/ghast.png");
        ghastShootingTextures = new ResourceLocation("textures/entity/ghast/ghast_shooting.png");
    }
}
