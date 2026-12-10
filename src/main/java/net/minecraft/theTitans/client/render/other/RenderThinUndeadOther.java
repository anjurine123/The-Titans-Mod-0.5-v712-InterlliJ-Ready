// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render.other;

import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.Entity;
import net.minecraft.entity.misc.EntityThinUndeadOther;
import net.minecraft.client.model.ModelSkeleton;
import net.minecraft.util.ResourceLocation;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.RenderBiped;

@SideOnly(Side.CLIENT)
public class RenderThinUndeadOther extends RenderBiped
{
    public static final ResourceLocation[] UNDEAD_TEXTURE_LIST;
    
    public RenderThinUndeadOther() {
        super(new ModelSkeleton(), 0.5f);
        this.setRenderPassModel(this.mainModel);
    }
    
    protected ResourceLocation getEntityTexture(final EntityThinUndeadOther mob) {
        return RenderThinUndeadOther.UNDEAD_TEXTURE_LIST[mob.getMobType()];
    }
    
    protected ResourceLocation getEntityTexture(final Entity p_110775_1_) {
        return this.getEntityTexture((EntityThinUndeadOther)p_110775_1_);
    }
    
    static {
        UNDEAD_TEXTURE_LIST = new ResourceLocation[] { new ResourceLocation("textures/entity/skeleton/skeleton.png"), new ResourceLocation("textures/entity/skeleton/wither_skeleton.png"), new ResourceLocation(TheTitans.getTextures("textures/entities", "mobs/ash_skeleton.png")), new ResourceLocation(TheTitans.getTextures("textures/entities", "mobs/frail.png")), new ResourceLocation(TheTitans.getTextures("textures/entities", "mobs/frozen_skeleton.png")), new ResourceLocation(TheTitans.getTextures("textures/entities", "mobs/mailed_skeleton.png")), new ResourceLocation(TheTitans.getTextures("textures/entities", "mobs/skeleton1.png")), new ResourceLocation(TheTitans.getTextures("textures/entities", "mobs/skeleton2.png")), new ResourceLocation(TheTitans.getTextures("textures/entities", "mobs/skeleton3.png")), new ResourceLocation(TheTitans.getTextures("textures/entities", "mobs/skeleton4.png")), new ResourceLocation(TheTitans.getTextures("textures/entities", "mobs/skeleton5.png")), new ResourceLocation(TheTitans.getTextures("textures/entities", "mobs/skeleton6.png")), new ResourceLocation(TheTitans.getTextures("textures/entities", "mobs/skeleton7.png")), new ResourceLocation(TheTitans.getTextures("textures/entities", "mobs/skeleton8.png")), new ResourceLocation(TheTitans.getTextures("textures/entities", "mobs/skeleton9.png")), new ResourceLocation(TheTitans.getTextures("textures/entities", "mobs/skeleton10.png")) };
    }
}
