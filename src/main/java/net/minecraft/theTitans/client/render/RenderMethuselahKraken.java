// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render;

import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.EntityLivingBase;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.orespawnaddon.EntityMethuselahKraken;
import net.minecraft.util.ResourceLocation;
import danger.orespawn.ModelKraken;
import net.minecraft.client.renderer.entity.RenderLiving;

public class RenderMethuselahKraken extends RenderLiving
{
    protected ModelKraken model;
    private final float scale;
    private static final ResourceLocation texture;
    
    public RenderMethuselahKraken() {
        super(new ModelKraken(1.0f), 2.0f);
        this.scale = 2.0f;
        this.model = (ModelKraken)this.mainModel;
    }
    
    public void renderKraken(final EntityMethuselahKraken par1EntityKraken, final double par2, final double par4, final double par6, final float par8, final float par9) {
        super.doRender(par1EntityKraken, par2, par4, par6, par8, par9);
    }
    
    public void doRender(final EntityLiving par1EntityLiving, final double par2, final double par4, final double par6, final float par8, final float par9) {
        this.renderKraken((EntityMethuselahKraken)par1EntityLiving, par2, par4, par6, par8, par9);
    }
    
    public void doRender(final Entity par1Entity, final double par2, final double par4, final double par6, final float par8, final float par9) {
        this.renderKraken((EntityMethuselahKraken)par1Entity, par2, par4, par6, par8, par9);
    }
    
    protected void preRenderScale(final EntityMethuselahKraken par1Entity, final float par2) {
        if (par1Entity != null && par1Entity.getPlayNicely() != 0) {
            GL11.glScalef(this.scale / 3.0f, this.scale / 3.0f, this.scale / 3.0f);
            return;
        }
        GL11.glScalef(this.scale, this.scale, this.scale);
    }
    
    protected void preRenderCallback(final EntityLivingBase par1EntityLiving, final float par2) {
        this.preRenderScale((EntityMethuselahKraken)par1EntityLiving, par2);
    }
    
    protected ResourceLocation getEntityTexture(final Entity entity) {
        return RenderMethuselahKraken.texture;
    }
    
    static {
        texture = new ResourceLocation(TheTitans.getTextures("textures/entities", "methuselahkraken.png"));
    }
}
