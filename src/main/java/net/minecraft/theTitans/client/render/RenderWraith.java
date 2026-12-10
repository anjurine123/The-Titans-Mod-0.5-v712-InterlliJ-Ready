// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render;

import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.Entity;
import net.minecraft.entity.misc.EntityWraith;
import net.minecraft.theTitans.client.models.ModelWraith;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.entity.RenderLiving;

public class RenderWraith extends RenderLiving
{
    public static final ResourceLocation entityWraith;
    
    public RenderWraith() {
        super(new ModelWraith(), 0.5f);
    }
    
    protected ResourceLocation getEntityTexture(final EntityWraith entity) {
        return RenderWraith.entityWraith;
    }
    
    protected ResourceLocation getEntityTexture(final Entity entity) {
        return this.getEntityTexture((EntityWraith)entity);
    }
    
    static {
        entityWraith = new ResourceLocation(TheTitans.getTextures("textures/entities", "mobs/wraith.png"));
    }
}
