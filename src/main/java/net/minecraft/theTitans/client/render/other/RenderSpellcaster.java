// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render.other;

import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.Entity;
import net.minecraft.entity.misc.EntityMagicUser;
import net.minecraft.util.ResourceLocation;
import net.minecraft.theTitans.client.models.ModelSpellcaster;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.RenderBiped;

@SideOnly(Side.CLIENT)
public class RenderSpellcaster extends RenderBiped
{
    private final ModelSpellcaster endermanModel;
    public static final ResourceLocation[] SPELLCASTER_TEXTURE_LIST;
    
    public RenderSpellcaster() {
        super(new ModelSpellcaster(), 0.5f);
        this.endermanModel = (ModelSpellcaster)super.mainModel;
        this.setRenderPassModel(this.mainModel);
    }
    
    protected ResourceLocation getEntityTexture(final EntityMagicUser mob) {
        return RenderSpellcaster.SPELLCASTER_TEXTURE_LIST[mob.getMobType()];
    }
    
    protected ResourceLocation getEntityTexture(final Entity p_110775_1_) {
        return this.getEntityTexture((EntityMagicUser)p_110775_1_);
    }
    
    public void doRender(final EntityMagicUser p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        this.endermanModel.castingSpell = p_76986_1_.isCastingSpell();
        super.doRender(p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
    }
    
    public void doRender(final EntityLiving p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        this.doRender((EntityMagicUser)p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
    }
    
    public void doRender(final EntityLivingBase p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        this.doRender((EntityMagicUser)p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
    }
    
    public void doRender(final Entity p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        this.doRender((EntityMagicUser)p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
    }
    
    static {
        SPELLCASTER_TEXTURE_LIST = new ResourceLocation[] { new ResourceLocation(TheTitans.getTextures("textures/entities", "mobs/magic_novice.png")), new ResourceLocation(TheTitans.getTextures("textures/entities", "mobs/magic_novice.png")), new ResourceLocation(TheTitans.getTextures("textures/entities", "mobs/magic_novice.png")), new ResourceLocation(TheTitans.getTextures("textures/entities", "mobs/magic_fire.png")), new ResourceLocation(TheTitans.getTextures("textures/entities", "mobs/magic_ice.png")), new ResourceLocation(TheTitans.getTextures("textures/entities", "mobs/magic_earth.png")), new ResourceLocation(TheTitans.getTextures("textures/entities", "mobs/magic_lightning.png")), new ResourceLocation(TheTitans.getTextures("textures/entities", "mobs/magic_void.png")), new ResourceLocation(TheTitans.getTextures("textures/entities", "mobs/magic_sniper.png")), new ResourceLocation(TheTitans.getTextures("textures/entities", "mobs/magic_healer.png")), new ResourceLocation(TheTitans.getTextures("textures/entities", "mobs/magic_barrage.png")), new ResourceLocation(TheTitans.getTextures("textures/entities", "mobs/magic_aether.png")), new ResourceLocation(TheTitans.getTextures("textures/entities", "mobs/magic_archmage.png")) };
    }
}
