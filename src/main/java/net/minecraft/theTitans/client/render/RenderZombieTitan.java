// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MathHelper;
import net.minecraft.theTitans.TheTitans;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.titan.EntityZombieTitan;
import net.minecraft.theTitans.client.models.ModelZombieTitan;
import net.minecraft.client.model.ModelBase;
import net.minecraft.util.ResourceLocation;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.RenderLiving;

@SideOnly(Side.CLIENT)
public class RenderZombieTitan extends RenderLiving
{
    private static final ResourceLocation zombieTitanTextures;
    private static final ResourceLocation zombieTitan2Textures;
    private static final ResourceLocation zombieTitan3Textures;
    private static final ResourceLocation zombieTitan4Textures;
    private static final ResourceLocation zombieTitan5Textures;
    private final ModelBase overlayingModel;
    
    public RenderZombieTitan() {
        super(new ModelZombieTitan(), 0.5f);
        this.overlayingModel = new ModelZombieTitan(0.1f);
    }
    
    protected int shouldRenderPass(final EntityZombieTitan p_77032_1_, final int p_77032_2_, final float p_77032_3_) {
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
                ((ModelZombieTitan)this.overlayingModel).HeldItem.showModel = false;
                GL11.glMatrixMode(5888);
                GL11.glEnable(3042);
                GL11.glColor4f(0.0f, 0.6f + MathHelper.cos(f1 * 0.05f) * 0.3f, 0.0f, 1.0f);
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
    
    protected int inheritRenderPass(final EntityZombieTitan p_77035_1_, final int p_77035_2_, final float p_77035_3_) {
        return -1;
    }
    
    protected int shouldRenderPass(final EntityLivingBase p_77032_1_, final int p_77032_2_, final float p_77032_3_) {
        return this.shouldRenderPass((EntityZombieTitan)p_77032_1_, p_77032_2_, p_77032_3_);
    }
    
    protected int inheritRenderPass(final EntityLivingBase p_77035_1_, final int p_77035_2_, final float p_77035_3_) {
        return this.inheritRenderPass((EntityZombieTitan)p_77035_1_, p_77035_2_, p_77035_3_);
    }
    
    protected void func_180592_a(final EntityZombieTitan p_180592_1_, final float p_180592_2_) {
        final float f1 = p_180592_1_.getTitanSizeMultiplier();
        GL11.glScalef(f1, f1, f1);
        GL11.glTranslatef(0.0f, 0.01f, 0.0f);
    }
    
    protected void preRenderCallback(final EntityLivingBase p_77041_1_, final float p_77041_2_) {
        this.func_180592_a((EntityZombieTitan)p_77041_1_, p_77041_2_);
    }
    
    public void func_180579_a(final EntityZombieTitan p_180579_1_, final double p_180579_2_, final double p_180579_4_, final double p_180579_6_, final float p_180579_8_, final float p_180579_9_) {
        super.doRender(p_180579_1_, p_180579_2_, p_180579_4_, p_180579_6_, p_180579_8_, p_180579_9_);
    }
    
    protected ResourceLocation func_180578_a(final EntityZombieTitan entity) {
        switch (entity.getTitanVariant()) {
            case 1: {
                return RenderZombieTitan.zombieTitan2Textures;
            }
            case 2: {
                return RenderZombieTitan.zombieTitan3Textures;
            }
            case 3: {
                return RenderZombieTitan.zombieTitan4Textures;
            }
            case 4: {
                return RenderZombieTitan.zombieTitan5Textures;
            }
            default: {
                return RenderZombieTitan.zombieTitanTextures;
            }
        }
    }
    
    protected ResourceLocation getEntityTexture(final EntityLiving entity) {
        return this.func_180578_a((EntityZombieTitan)entity);
    }
    
    public void doRender(final EntityLiving entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.func_180579_a((EntityZombieTitan)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    public void doRender(final EntityLivingBase entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.func_180579_a((EntityZombieTitan)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    protected ResourceLocation getEntityTexture(final Entity entity) {
        return this.func_180578_a((EntityZombieTitan)entity);
    }
    
    public void doRender(final Entity entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.func_180579_a((EntityZombieTitan)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    public void doRender(final EntityZombieTitan p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        super.doRender(p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
    }
    
    static {
        zombieTitanTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/zombie_titan/zombie_titan.png"));
        zombieTitan2Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/zombie_titan/jungle_zombie_titan.png"));
        zombieTitan3Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/zombie_titan/blood_zombie_titan.png"));
        zombieTitan4Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/zombie_titan/radiation_zombie_titan.png"));
        zombieTitan5Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/zombie_titan/void_zombie_titan.png"));
    }
}
