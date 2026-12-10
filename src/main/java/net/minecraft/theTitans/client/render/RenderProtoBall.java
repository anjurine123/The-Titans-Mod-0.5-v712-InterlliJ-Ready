// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render;

import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.projectile.EntityProtoBall;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.Render;

@SideOnly(Side.CLIENT)
public class RenderProtoBall extends Render
{
    public RenderProtoBall() {
        this.shadowSize = 1.0f;
    }
    
    protected ResourceLocation getTextures(final EntityProtoBall p_180554_1_) {
        return null;
    }
    
    protected ResourceLocation getEntityTexture(final Entity entity) {
        return this.getTextures((EntityProtoBall)entity);
    }
    
    public void doRender(final Entity p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
    }
}
