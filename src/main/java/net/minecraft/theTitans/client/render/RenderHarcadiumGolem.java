// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render;

import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.Entity;
import net.minecraft.entity.misc.EntityHarcadiumGolem;
import net.minecraft.util.ResourceLocation;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.RenderIronGolem;

@SideOnly(Side.CLIENT)
public class RenderHarcadiumGolem extends RenderIronGolem
{
    private static final ResourceLocation harcadiumGolemTextures;
    
    protected ResourceLocation getEntityTexture(final EntityHarcadiumGolem entity) {
        return RenderHarcadiumGolem.harcadiumGolemTextures;
    }
    
    protected ResourceLocation getEntityTexture(final Entity entity) {
        return this.getEntityTexture((EntityHarcadiumGolem)entity);
    }
    
    static {
        harcadiumGolemTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "mobs/harcadium_golem.png"));
    }
}
