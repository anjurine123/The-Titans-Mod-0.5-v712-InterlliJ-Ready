// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render;

import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.Entity;
import net.minecraft.entity.misc.EntityVoidGolem;
import net.minecraft.util.ResourceLocation;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.RenderIronGolem;

@SideOnly(Side.CLIENT)
public class RenderVoidGolem extends RenderIronGolem
{
    private static final ResourceLocation voidGolemTextures;
    
    protected ResourceLocation getEntityTexture(final EntityVoidGolem entity) {
        return RenderVoidGolem.voidGolemTextures;
    }
    
    protected ResourceLocation getEntityTexture(final Entity entity) {
        return this.getEntityTexture((EntityVoidGolem)entity);
    }
    
    static {
        voidGolemTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "mobs/void_golem.png"));
    }
}
