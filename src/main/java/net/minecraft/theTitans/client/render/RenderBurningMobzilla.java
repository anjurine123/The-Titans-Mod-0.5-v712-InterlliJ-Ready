// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render;

import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MathHelper;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.orespawnaddon.EntityBurningMobzilla;
import net.minecraft.util.ResourceLocation;
import danger.orespawn.ModelGodzilla;
import net.minecraft.client.renderer.entity.RenderLiving;

import java.util.Objects;

public class RenderBurningMobzilla extends RenderLiving
{
    protected ModelGodzilla model;
    private float scale;
    private static final ResourceLocation burningMobzillaMeltdownTexture;
    private static final ResourceLocation burningMobzillaTexture;
    
    public RenderBurningMobzilla() {
        super(new ModelGodzilla(0.2f), 4.0f);
        this.scale = 1.0f;
        this.model = (ModelGodzilla)this.mainModel;
        this.scale = 2.05f;
    }
    
    public void renderGodzilla(final EntityBurningMobzilla par1EntityGodzilla, final double par2, final double par4, final double par6, final float par8, final float par9) {
        super.doRender(par1EntityGodzilla, par2, par4, par6, par8, par9);
    }
    
    public void doRender(final EntityLiving par1EntityLiving, final double par2, final double par4, final double par6, final float par8, final float par9) {
        this.renderGodzilla((EntityBurningMobzilla)par1EntityLiving, par2, par4, par6, par8, par9);
    }
    
    public void doRender(final Entity par1Entity, final double par2, final double par4, final double par6, final float par8, final float par9) {
        this.renderGodzilla((EntityBurningMobzilla)par1Entity, par2, par4, par6, par8, par9);
    }
    
    protected void preRenderScale(final EntityBurningMobzilla par1Entity, final float par2) {
        if (par1Entity != null && par1Entity.getPlayNicely() != 0) {
            GL11.glScalef(this.scale / 4.0f, this.scale / 4.0f, this.scale / 4.0f);
            return;
        }
        GL11.glScalef(this.scale, this.scale, this.scale);
        float f1 = Objects.requireNonNull(par1Entity).preventMeltDown * par2 / 100.0f;
        final float f2 = 1.0f + MathHelper.sin(f1 * 100.0f) * f1 * 0.01f;
        if (f1 < 0.0f) {
            f1 = 0.0f;
        }
        if (f1 > 1.0f) {
            f1 = 1.0f;
        }
        f1 *= f1;
        f1 *= f1;
        final float f3 = (1.0f + f1 * 0.4f) * f2;
        final float f4 = (1.0f + f1 * 0.1f) / f2;
        GL11.glScalef(f3, f4, f3);
    }
    
    protected void preRenderCallback(final EntityLivingBase par1EntityLiving, final float par2) {
        this.preRenderScale((EntityBurningMobzilla)par1EntityLiving, par2);
    }
    
    protected ResourceLocation getEntityTexture(final EntityBurningMobzilla entity) {
        return (entity.getHealth() > 1000.0f) ? RenderBurningMobzilla.burningMobzillaTexture : RenderBurningMobzilla.burningMobzillaMeltdownTexture;
    }
    
    protected ResourceLocation getEntityTexture(final Entity entity) {
        return this.getEntityTexture((EntityBurningMobzilla)entity);
    }
    
    static {
        burningMobzillaMeltdownTexture = new ResourceLocation(TheTitans.getTextures("textures/entities", "Godzillaburningtexturemelt.png"));
        burningMobzillaTexture = new ResourceLocation(TheTitans.getTextures("textures/entities", "Godzillaburningtexture.png"));
    }
}
