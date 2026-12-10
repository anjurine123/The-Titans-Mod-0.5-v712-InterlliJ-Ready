// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.misc.EntityWitherTurretMortar;
import net.minecraft.util.ResourceLocation;
import net.minecraft.theTitans.client.models.ModelWitherMortar;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.RenderLiving;

@SideOnly(Side.CLIENT)
public class RenderWitherTurretMortar extends RenderLiving
{
    protected ModelWitherMortar model;
    private static final ResourceLocation witherTextures;
    
    public RenderWitherTurretMortar() {
        super(new ModelWitherMortar(), 1.25f);
        this.model = (ModelWitherMortar)this.mainModel;
    }
    
    protected void func_180592_a(final EntityWitherTurretMortar p_180592_1_, final float p_180592_2_) {
        GL11.glScalef(2.5f, 2.5f, 2.5f);
    }
    
    protected void preRenderCallback(final EntityLivingBase p_77041_1_, final float p_77041_2_) {
        this.func_180592_a((EntityWitherTurretMortar)p_77041_1_, p_77041_2_);
    }
    
    protected ResourceLocation getEntityTexture(final EntityWitherTurretMortar entity) {
        return RenderWitherTurretMortar.witherTextures;
    }
    
    protected ResourceLocation getEntityTexture(final Entity entity) {
        return this.getEntityTexture((EntityWitherTurretMortar)entity);
    }
    
    public int shouldRenderPass(final EntityWitherTurretMortar par1EntityLiving, final int par2, final float par3) {
        if (par2 == 3 && par1EntityLiving.isEnchanted()) {
            this.setRenderPassModel(this.model);
            GL11.glColor3f(1.0f, 1.0f, 1.0f);
            return 31;
        }
        return -1;
    }
    
    public int shouldRenderPass(final EntityLivingBase par1EntityLiving, final int par2, final float par3) {
        return this.shouldRenderPass((EntityWitherTurretMortar)par1EntityLiving, par2, par3);
    }
    
    static {
        witherTextures = new ResourceLocation("textures/entity/wither/wither.png");
    }
}
