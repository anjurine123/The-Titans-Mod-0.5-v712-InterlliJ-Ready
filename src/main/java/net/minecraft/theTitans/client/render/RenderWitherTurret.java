// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.misc.EntityWitherTurret;
import net.minecraft.util.ResourceLocation;
import net.minecraft.theTitans.client.models.ModelWitherTurret;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.RenderLiving;

@SideOnly(Side.CLIENT)
public class RenderWitherTurret extends RenderLiving
{
    protected ModelWitherTurret model;
    private static final ResourceLocation witherTextures;
    
    public RenderWitherTurret() {
        super(new ModelWitherTurret(0.0f), 1.0f);
        this.model = (ModelWitherTurret)this.mainModel;
    }
    
    protected void func_180592_a(final EntityWitherTurret p_180592_1_, final float p_180592_2_) {
        GL11.glScalef(2.0f, 2.0f, 2.0f);
    }
    
    protected void preRenderCallback(final EntityLivingBase p_77041_1_, final float p_77041_2_) {
        this.func_180592_a((EntityWitherTurret)p_77041_1_, p_77041_2_);
    }
    
    public int shouldRenderPass(final EntityWitherTurret par1EntityLiving, final int par2, final float par3) {
        if (par2 == 3 && par1EntityLiving.isEnchanted()) {
            this.setRenderPassModel(this.model);
            GL11.glColor3f(1.0f, 1.0f, 1.0f);
            return 31;
        }
        return -1;
    }
    
    public int shouldRenderPass(final EntityLivingBase par1EntityLiving, final int par2, final float par3) {
        return this.shouldRenderPass((EntityWitherTurret)par1EntityLiving, par2, par3);
    }
    
    protected ResourceLocation getEntityTexture(final EntityWitherTurret entity) {
        return RenderWitherTurret.witherTextures;
    }
    
    protected ResourceLocation getEntityTexture(final Entity entity) {
        return this.getEntityTexture((EntityWitherTurret)entity);
    }
    
    static {
        witherTextures = new ResourceLocation("textures/entity/wither/wither.png");
    }
}
