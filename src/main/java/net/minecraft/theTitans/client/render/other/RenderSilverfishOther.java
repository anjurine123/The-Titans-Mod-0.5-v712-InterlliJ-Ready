// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render.other;

import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.misc.EntitySilverfishOther;
import net.minecraft.client.model.ModelSilverfish;
import net.minecraft.util.ResourceLocation;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.RenderLiving;

@SideOnly(Side.CLIENT)
public class RenderSilverfishOther extends RenderLiving
{
    public static final ResourceLocation[] SILVERFISH_TEXTURE_LIST;
    
    public RenderSilverfishOther() {
        super(new ModelSilverfish(), 0.3f);
    }
    
    protected float getDeathMaxRotation(final EntitySilverfishOther p_77037_1_) {
        return 180.0f;
    }
    
    protected ResourceLocation getEntityTexture(final EntitySilverfishOther mob) {
        return RenderSilverfishOther.SILVERFISH_TEXTURE_LIST[mob.getMobType()];
    }
    
    protected float getDeathMaxRotation(final EntityLivingBase p_77037_1_) {
        return this.getDeathMaxRotation((EntitySilverfishOther)p_77037_1_);
    }
    
    protected ResourceLocation getEntityTexture(final Entity p_110775_1_) {
        return this.getEntityTexture((EntitySilverfishOther)p_110775_1_);
    }
    
    static {
        SILVERFISH_TEXTURE_LIST = new ResourceLocation[] { new ResourceLocation(TheTitans.getTextures("textures/entities", "mobs/poisonfish.png")), new ResourceLocation("textures/entity/silverfish.png"), new ResourceLocation("textures/entity/silverfish.png"), new ResourceLocation("textures/entity/silverfish.png"), new ResourceLocation("textures/entity/silverfish.png"), new ResourceLocation(TheTitans.getTextures("textures/entities", "mobs/ender_silverfish.png")), new ResourceLocation(TheTitans.getTextures("textures/entities", "mobs/endermite.png")), new ResourceLocation(TheTitans.getTextures("textures/entities", "mobs/dustworm.png")) };
    }
}
