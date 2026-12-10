// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render;

import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import org.lwjgl.opengl.GL11;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.titan.EntityCreeperTitan;
import net.minecraft.theTitans.client.models.ModelCreeperTitan;
import net.minecraft.client.model.ModelBase;
import net.minecraft.util.ResourceLocation;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.RenderLiving;

@SideOnly(Side.CLIENT)
public class RenderCreeperTitan extends RenderLiving
{
    private static final ResourceLocation creeperTextures;
    private static final ResourceLocation creeper2Textures;
    private static final ResourceLocation creeper3Textures;
    private static final ResourceLocation creeper4Textures;
    private static final ResourceLocation creeper5Textures;
    private static final ResourceLocation armoredCreeperTextures;
    private static final ResourceLocation armoredCreeper2Textures;
    private static final ResourceLocation armoredCreeper3Textures;
    private static final ResourceLocation armoredCreeper4Textures;
    private static final ResourceLocation armoredCreeper5Textures;
    private final ModelBase creeperModel;
    
    public RenderCreeperTitan() {
        super(new ModelCreeperTitan(), 0.75f);
        this.creeperModel = new ModelCreeperTitan(1.6f);
    }
    
    protected void preRenderCallback(final EntityCreeperTitan p_180570_1_, final float p_180570_2_) {
        float f1 = p_180570_1_.getCreeperFlashIntensity(p_180570_2_);
        final float f2 = 1.0f + MathHelper.sin(f1 * 100.0f) * f1 * 0.01f;
        if (f1 < 0.0f) {
            f1 = 0.0f;
        }
        if (f1 > 1.0f) {
            f1 = 1.0f;
        }
        f1 *= f1;
        f1 *= f1;
        final float f3 = (1.0f + f1 * 0.5f) * f2;
        final float f4 = (1.0f + f1 * 0.15f) / f2;
        GL11.glScalef(f3, f4, f3);
        final float fl = p_180570_1_.getTitanSizeMultiplier();
        GL11.glScalef(fl, fl, fl);
    }
    
    protected int func_180571_a(final EntityCreeperTitan p_180571_1_, final float p_180571_2_, final float p_180571_3_) {
        final float f2 = p_180571_1_.getCreeperFlashIntensity(p_180571_3_);
        if ((int)(f2 * 10.0f) % 2 == 0) {
            return 0;
        }
        int i = (int)(f2 * 0.2f * 255.0f);
        if (i < 0) {
            i = 0;
        }
        if (i > 255) {
            i = 255;
        }
        final short short1 = 255;
        final short short2 = 255;
        final short short3 = 255;
        return i << 24 | short1 << 16 | short2 << 8 | short3;
    }
    
    protected ResourceLocation getEntityTexture(final EntityCreeperTitan entity) {
        switch (entity.getTitanVariant()) {
            case 1: {
                return RenderCreeperTitan.creeper2Textures;
            }
            case 2: {
                return RenderCreeperTitan.creeper3Textures;
            }
            case 3: {
                return RenderCreeperTitan.creeper4Textures;
            }
            case 4: {
                return RenderCreeperTitan.creeper5Textures;
            }
            default: {
                return RenderCreeperTitan.creeperTextures;
            }
        }
    }
    
    protected void preRenderCallback(final EntityLivingBase p_77041_1_, final float p_77041_2_) {
        this.preRenderCallback((EntityCreeperTitan)p_77041_1_, p_77041_2_);
    }
    
    protected int getColorMultiplier(final EntityLivingBase p_77030_1_, final float p_77030_2_, final float p_77030_3_) {
        return this.func_180571_a((EntityCreeperTitan)p_77030_1_, p_77030_2_, p_77030_3_);
    }
    
    protected ResourceLocation getEntityTexture(final Entity entity) {
        return this.getEntityTexture((EntityCreeperTitan)entity);
    }
    
    public void func_180579_a(final EntityCreeperTitan p_180579_1_, final double p_180579_2_, final double p_180579_4_, final double p_180579_6_, final float p_180579_8_, final float p_180579_9_) {
        super.doRender(p_180579_1_, p_180579_2_, p_180579_4_, p_180579_6_, p_180579_8_, p_180579_9_);
    }
    
    public void doRender(final EntityLiving entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.func_180579_a((EntityCreeperTitan)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    public void doRender(final EntityLivingBase entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.func_180579_a((EntityCreeperTitan)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    public void doRender(final Entity entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.func_180579_a((EntityCreeperTitan)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    protected int shouldRenderPass(final EntityCreeperTitan p_77032_1_, final int p_77032_2_, final float p_77032_3_) {
        if (p_77032_1_.getPowered()) {
            GL11.glDepthMask(!p_77032_1_.isInvisible());
            if (p_77032_2_ == 1) {
                final float f1 = p_77032_1_.ticksExisted + p_77032_3_;
                switch (p_77032_1_.getTitanVariant()) {
                    case 1: {
                        this.bindTexture(RenderCreeperTitan.armoredCreeper2Textures);
                        break;
                    }
                    case 2: {
                        this.bindTexture(RenderCreeperTitan.armoredCreeper3Textures);
                        break;
                    }
                    case 3: {
                        this.bindTexture(RenderCreeperTitan.armoredCreeper4Textures);
                        break;
                    }
                    case 4: {
                        this.bindTexture(RenderCreeperTitan.armoredCreeper5Textures);
                        break;
                    }
                    default: {
                        this.bindTexture(RenderCreeperTitan.armoredCreeperTextures);
                        break;
                    }
                }
                GL11.glMatrixMode(5890);
                GL11.glLoadIdentity();
                final float f2 = f1 * 0.01f;
                GL11.glTranslatef(0.0f, f2, f2);
                this.setRenderPassModel(this.creeperModel);
                GL11.glMatrixMode(5888);
                GL11.glEnable(3042);
                final float f3 = 0.75f;
                GL11.glColor4f(f3, f3, f3, 1.0f);
                GL11.glDisable(2896);
                GL11.glBlendFunc(1, 1);
                return 1;
            }
            if (p_77032_2_ == 2) {
                GL11.glMatrixMode(5890);
                GL11.glLoadIdentity();
                GL11.glMatrixMode(5888);
                GL11.glEnable(2896);
                GL11.glDisable(3042);
            }
        }
        return -1;
    }
    
    protected int shouldRenderPass(final EntityLivingBase p_77032_1_, final int p_77032_2_, final float p_77032_3_) {
        return this.shouldRenderPass((EntityCreeperTitan)p_77032_1_, p_77032_2_, p_77032_3_);
    }
    
    static {
        creeperTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/creeper_titan/creeper_titan.png"));
        creeper2Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/creeper_titan/hell_creeper_titan.png"));
        creeper3Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/creeper_titan/ghost_creeper_titan.png"));
        creeper4Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/creeper_titan/ender_creeper_titan.png"));
        creeper5Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/creeper_titan/void_creeper_titan.png"));
        armoredCreeperTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/creeper_titan/creeper_titan_charge.png"));
        armoredCreeper2Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/creeper_titan/hell_creeper_titan_charge.png"));
        armoredCreeper3Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/creeper_titan/ghost_creeper_titan_charge.png"));
        armoredCreeper4Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/creeper_titan/ender_creeper_titan_charge.png"));
        armoredCreeper5Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/creeper_titan/void_creeper_titan_charge.png"));
    }
}
