// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.misc.EntityWitherTurretGround;
import net.minecraft.util.ResourceLocation;
import net.minecraft.theTitans.client.models.ModelWitherMachineGun;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.RenderLiving;

@SideOnly(Side.CLIENT)
public class RenderWitherTurretGround extends RenderLiving
{
    protected ModelWitherMachineGun model;
    private static final ResourceLocation witherTextures;
    
    public RenderWitherTurretGround() {
        super(new ModelWitherMachineGun(), 1.0f);
        this.model = (ModelWitherMachineGun)this.mainModel;
    }
    
    protected void func_180592_a(final EntityWitherTurretGround p_180592_1_, final float p_180592_2_) {
        GL11.glScalef(2.0f, 2.0f, 2.0f);
    }
    
    protected void preRenderCallback(final EntityLivingBase p_77041_1_, final float p_77041_2_) {
        this.func_180592_a((EntityWitherTurretGround)p_77041_1_, p_77041_2_);
    }
    
    protected ResourceLocation getEntityTexture(final EntityWitherTurretGround entity) {
        return RenderWitherTurretGround.witherTextures;
    }
    
    protected ResourceLocation getEntityTexture(final Entity entity) {
        return this.getEntityTexture((EntityWitherTurretGround)entity);
    }
    
    public int shouldRenderPass(final EntityWitherTurretGround par1EntityLiving, final int par2, final float par3) {
        if (par2 == 3 && par1EntityLiving.isEnchanted()) {
            this.setRenderPassModel(this.model);
            GL11.glColor3f(1.0f, 1.0f, 1.0f);
            return 31;
        }
        return -1;
    }
    
    public int shouldRenderPass(final EntityLivingBase par1EntityLiving, final int par2, final float par3) {
        return this.shouldRenderPass((EntityWitherTurretGround)par1EntityLiving, par2, par3);
    }
    
    static {
        witherTextures = new ResourceLocation("textures/entity/wither/wither.png");
    }
}
