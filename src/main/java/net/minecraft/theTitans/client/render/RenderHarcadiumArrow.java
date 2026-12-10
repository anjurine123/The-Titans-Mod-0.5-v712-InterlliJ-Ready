// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render;

import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityHarcadiumArrow;
import net.minecraft.util.ResourceLocation;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.RenderArrow;

@SideOnly(Side.CLIENT)
public class RenderHarcadiumArrow extends RenderArrow
{
    private static final ResourceLocation arrowTextures;
    private static final ResourceLocation arrow2Textures;
    private static final ResourceLocation arrow3Textures;
    private static final ResourceLocation arrow4Textures;
    
    protected ResourceLocation getEntityTexture(final EntityHarcadiumArrow p_180550_1_) {
        switch (p_180550_1_.getArrowType()) {
            case 1: {
                return RenderHarcadiumArrow.arrow2Textures;
            }
            case 2: {
                return RenderHarcadiumArrow.arrow3Textures;
            }
            case 3: {
                return RenderHarcadiumArrow.arrow4Textures;
            }
            default: {
                return RenderHarcadiumArrow.arrowTextures;
            }
        }
    }
    
    protected ResourceLocation getEntityTexture(final EntityArrow p_110775_1_) {
        return this.getEntityTexture((EntityHarcadiumArrow)p_110775_1_);
    }
    
    protected ResourceLocation getEntityTexture(final Entity p_110775_1_) {
        return this.getEntityTexture((EntityArrow)p_110775_1_);
    }
    
    static {
        arrowTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "harcadium_arrow_entity.png"));
        arrow2Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "withrenium_arrow_entity.png"));
        arrow3Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "void_arrow_entity.png"));
        arrow4Textures = new ResourceLocation("textures/entity/arrow.png");
    }
}
