// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render;

import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.orespawnaddon.EntityOverlordScorpion;
import net.minecraft.util.ResourceLocation;
import danger.orespawn.ModelEmperorScorpion;
import net.minecraft.client.renderer.entity.RenderLiving;

public class RenderOverlordScorpion extends RenderLiving
{
    protected ModelEmperorScorpion model;
    private static final ResourceLocation texture;
    
    public RenderOverlordScorpion() {
        super(new ModelEmperorScorpion(0.22f), 1.75f);
        this.model = (ModelEmperorScorpion)this.mainModel;
    }
    
    protected void preRenderScale(final EntityOverlordScorpion par1Entity, final float par2) {
        GL11.glScalef(3.0f, 3.0f, 3.0f);
    }
    
    protected void preRenderCallback(final EntityLivingBase par1EntityLiving, final float par2) {
        this.preRenderScale((EntityOverlordScorpion)par1EntityLiving, par2);
    }
    
    protected ResourceLocation getEntityTexture(final Entity entity) {
        return RenderOverlordScorpion.texture;
    }
    
    static {
        texture = new ResourceLocation(TheTitans.getTextures("textures/entities", "overlordscorpion.png"));
    }
}
