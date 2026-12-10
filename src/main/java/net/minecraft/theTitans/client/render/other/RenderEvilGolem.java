// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render.other;

import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.Entity;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.misc.EntityEvilGolem;
import net.minecraft.theTitans.client.models.ModelEvilGolem;
import net.minecraft.util.ResourceLocation;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.RenderLiving;

@SideOnly(Side.CLIENT)
public class RenderEvilGolem extends RenderLiving
{
    public static final ResourceLocation[] EVIL_GOLEM_TEXTURE_LIST;
    private final ModelEvilGolem ironGolemModel;
    
    public RenderEvilGolem() {
        super(new ModelEvilGolem(0.0f, -7.0f), 0.75f);
        this.ironGolemModel = (ModelEvilGolem)this.mainModel;
    }
    
    protected ResourceLocation getEntityTexture(final EntityEvilGolem mob) {
        return RenderEvilGolem.EVIL_GOLEM_TEXTURE_LIST[mob.getMobType()];
    }
    
    protected void rotateCorpse(final EntityEvilGolem p_77043_1_, final float p_77043_2_, final float p_77043_3_, final float p_77043_4_) {
        super.rotateCorpse(p_77043_1_, p_77043_2_, p_77043_3_, p_77043_4_);
        this.ironGolemModel.hasSmallerHead = (p_77043_1_.getMobType() == 0 || p_77043_1_.getMobType() == 3 || p_77043_1_.getMobType() == 4);
        if (p_77043_1_.limbSwingAmount >= 0.01) {
            final float f3 = 13.0f;
            final float f4 = p_77043_1_.limbSwing - p_77043_1_.limbSwingAmount * (1.0f - p_77043_4_) + 6.0f;
            final float f5 = (Math.abs(f4 % f3 - f3 * 0.5f) - f3 * 0.25f) / (f3 * 0.25f);
            GL11.glRotatef(6.5f * f5, 0.0f, 0.0f, 1.0f);
        }
        GL11.glScalef(1.2f, 1.2f, 1.2f);
    }
    
    protected void rotateCorpse(final EntityLivingBase p_77043_1_, final float p_77043_2_, final float p_77043_3_, final float p_77043_4_) {
        this.rotateCorpse((EntityEvilGolem)p_77043_1_, p_77043_2_, p_77043_3_, p_77043_4_);
    }
    
    protected ResourceLocation getEntityTexture(final Entity p_110775_1_) {
        return this.getEntityTexture((EntityEvilGolem)p_110775_1_);
    }
    
    public void doRender(final EntityEvilGolem p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        super.doRender(p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
    }
    
    public void doRender(final EntityLiving p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        this.doRender((EntityEvilGolem)p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
    }
    
    public void doRender(final EntityLivingBase p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        this.doRender((EntityEvilGolem)p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
    }
    
    public void doRender(final Entity p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        this.doRender((EntityEvilGolem)p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
    }
    
    static {
        EVIL_GOLEM_TEXTURE_LIST = new ResourceLocation[] { new ResourceLocation(TheTitans.getTextures("textures/entities", "mobs/big_zombie.png")), new ResourceLocation(TheTitans.getTextures("textures/entities", "mobs/wither_golem.png")), new ResourceLocation(TheTitans.getTextures("textures/entities", "mobs/gold_golem.png")), new ResourceLocation(TheTitans.getTextures("textures/entities", "mobs/big_enderman.png")), new ResourceLocation(TheTitans.getTextures("textures/entities", "mobs/spider_golem.png")) };
    }
}
