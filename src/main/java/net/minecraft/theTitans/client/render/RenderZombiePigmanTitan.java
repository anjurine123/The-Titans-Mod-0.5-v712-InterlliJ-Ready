// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render;

import net.minecraft.util.MathHelper;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.EntityLivingBase;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.titan.EntityPigZombieTitan;
import net.minecraft.theTitans.client.models.ModelPigZombieTitan;
import net.minecraft.client.model.ModelBase;
import net.minecraft.util.ResourceLocation;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.RenderLiving;

@SideOnly(Side.CLIENT)
public class RenderZombiePigmanTitan extends RenderLiving
{
    private static final ResourceLocation zombiePigmanTitanTextures;
    private static final ResourceLocation zombiePigman2TitanTextures;
    private static final ResourceLocation zombiePigman3TitanTextures;
    private static final ResourceLocation zombiePigman4TitanTextures;
    private static final ResourceLocation zombiePigman5TitanTextures;
    private final ModelBase overlayingModel;
    
    public RenderZombiePigmanTitan() {
        super(new ModelPigZombieTitan(), 0.5f);
        this.overlayingModel = new ModelPigZombieTitan(0.1f);
    }
    
    protected ResourceLocation func_177119_a(final EntityPigZombieTitan entity) {
        switch (entity.getTitanVariant()) {
            case 1: {
                return RenderZombiePigmanTitan.zombiePigman2TitanTextures;
            }
            case 2: {
                return RenderZombiePigmanTitan.zombiePigman3TitanTextures;
            }
            case 3: {
                return RenderZombiePigmanTitan.zombiePigman4TitanTextures;
            }
            case 4: {
                return RenderZombiePigmanTitan.zombiePigman5TitanTextures;
            }
            default: {
                return RenderZombiePigmanTitan.zombiePigmanTitanTextures;
            }
        }
    }
    
    protected ResourceLocation getEntityTexture(final EntityLiving entity) {
        return this.func_177119_a((EntityPigZombieTitan)entity);
    }
    
    protected ResourceLocation getEntityTexture(final Entity entity) {
        return this.func_177119_a((EntityPigZombieTitan)entity);
    }
    
    protected void func_180592_a(final EntityPigZombieTitan p_180592_1_, final float p_180592_2_) {
        final float f1 = p_180592_1_.getTitanSizeMultiplier();
        GL11.glScalef(f1, f1, f1);
        GL11.glTranslatef(0.0f, 0.01f, 0.0f);
    }
    
    protected void preRenderCallback(final EntityLivingBase p_77041_1_, final float p_77041_2_) {
        this.func_180592_a((EntityPigZombieTitan)p_77041_1_, p_77041_2_);
    }
    
    protected int shouldRenderPass(final EntityPigZombieTitan p_77032_1_, final int p_77032_2_, final float p_77032_3_) {
        if (p_77032_1_.isArmored() && p_77032_1_.isEntityAlive()) {
            GL11.glDepthMask(!p_77032_1_.isInvisible());
            if (p_77032_2_ == 1) {
                final float f1 = p_77032_1_.ticksExisted + p_77032_3_;
                this.bindTexture(TheTitans.genericTitanWhiteTexture64x64);
                GL11.glMatrixMode(5890);
                GL11.glLoadIdentity();
                final float f2 = MathHelper.cos(f1 * 0.02f) * 5.0f;
                final float f3 = f1 * 0.01f;
                GL11.glTranslatef(MathHelper.cos(f1 * 0.2f), f3, f2);
                this.setRenderPassModel(this.overlayingModel);
                ((ModelPigZombieTitan)this.overlayingModel).HeldItem.showModel = false;
                GL11.glMatrixMode(5888);
                GL11.glEnable(3042);
                GL11.glColor4f(0.7f + MathHelper.cos(f1 * 0.05f) * 0.2f, 0.2f + MathHelper.cos(f1 * 0.05f) * 0.2f, 0.0f, 1.0f);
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
    
    protected int inheritRenderPass(final EntityPigZombieTitan p_77035_1_, final int p_77035_2_, final float p_77035_3_) {
        return -1;
    }
    
    protected int shouldRenderPass(final EntityLivingBase p_77032_1_, final int p_77032_2_, final float p_77032_3_) {
        return this.shouldRenderPass((EntityPigZombieTitan)p_77032_1_, p_77032_2_, p_77032_3_);
    }
    
    protected int inheritRenderPass(final EntityLivingBase p_77035_1_, final int p_77035_2_, final float p_77035_3_) {
        return this.inheritRenderPass((EntityPigZombieTitan)p_77035_1_, p_77035_2_, p_77035_3_);
    }
    
    public void func_180579_a(final EntityPigZombieTitan p_180579_1_, final double p_180579_2_, final double p_180579_4_, final double p_180579_6_, final float p_180579_8_, final float p_180579_9_) {
        super.doRender(p_180579_1_, p_180579_2_, p_180579_4_, p_180579_6_, p_180579_8_, p_180579_9_);
    }
    
    public void doRender(final EntityLiving entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.func_180579_a((EntityPigZombieTitan)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    public void doRender(final EntityLivingBase entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.func_180579_a((EntityPigZombieTitan)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    public void doRender(final Entity entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.func_180579_a((EntityPigZombieTitan)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    static {
        zombiePigmanTitanTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/zombie_titan/pigzombie_titan/zombie_pigman_titan.png"));
        zombiePigman2TitanTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/zombie_titan/pigzombie_titan/king_pigman_titan.png"));
        zombiePigman3TitanTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/zombie_titan/pigzombie_titan/wither_zombie_pigman_titan.png"));
        zombiePigman4TitanTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/zombie_titan/pigzombie_titan/count_pigvampire_titan.png"));
        zombiePigman5TitanTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/zombie_titan/pigzombie_titan/void_pigman_titan.png"));
    }
}
