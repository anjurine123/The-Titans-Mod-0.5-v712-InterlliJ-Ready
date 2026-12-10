// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render;

import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.Entity;
import net.minecraft.util.Vec3;
import net.minecraft.util.MathHelper;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.titan.EntityEnderColossus;
import net.minecraft.theTitans.client.models.ModelEnderColossus;
import net.minecraft.util.ResourceLocation;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.RenderLiving;

@SideOnly(Side.CLIENT)
public class RenderEnderColossus extends RenderLiving
{
    private static final ResourceLocation endermanEyeBeamTexture;
    private static final ResourceLocation endermanEyesTexture;
    private static final ResourceLocation endermanTextures;
    private static final ResourceLocation endermanEyesDeadTexture;
    private static final ResourceLocation endermanDeadTextures;
    private static final ResourceLocation enderman2EyesTexture;
    private static final ResourceLocation enderman2Textures;
    private static final ResourceLocation enderman2EyesDeadTexture;
    private static final ResourceLocation enderman2DeadTextures;
    private static final ResourceLocation enderman3EyesTexture;
    private static final ResourceLocation enderman3Textures;
    private static final ResourceLocation enderman3EyesDeadTexture;
    private static final ResourceLocation enderman3DeadTextures;
    private final ModelEnderColossus endermanModel;
    
    public RenderEnderColossus() {
        super(new ModelEnderColossus(), 0.5f);
        this.setRenderPassModel(this.endermanModel = (ModelEnderColossus)this.mainModel);
    }
    
    protected void func_180592_a(final EntityEnderColossus p_180592_1_, final float p_180592_2_) {
        final float f1 = p_180592_1_.getTitanSizeMultiplier();
        GL11.glScalef(f1, f1, f1);
        GL11.glTranslatef(0.0f, 0.015f, 0.0f);
        if (p_180592_1_.ridingEntity != null) {
            GL11.glTranslatef(0.0f, 0.1f, 0.0f);
            GL11.glRotatef(180.0f, 0.0f, 1.0f, 0.0f);
        }
    }
    
    protected void preRenderCallback(final EntityLivingBase p_77041_1_, final float p_77041_2_) {
        this.func_180592_a((EntityEnderColossus)p_77041_1_, p_77041_2_);
    }
    
    public void doRender(final EntityEnderColossus entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.endermanModel.isAttacking = entity.isScreaming();
        super.doRender(entity, x, y, z, p_76986_8_, partialTicks);
        if (entity.getEyeLaserTime() >= 0 && entity.getHealth() > 0.0f) {
            final Tessellator tessellator = Tessellator.instance;
            this.bindTexture(RenderEnderColossus.endermanEyeBeamTexture);
            GL11.glTexParameterf(3553, 10242, 10497.0f);
            GL11.glTexParameterf(3553, 10243, 10497.0f);
            GL11.glDisable(2896);
            GL11.glDisable(2884);
            GL11.glDisable(3042);
            GL11.glDepthMask(true);
            OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, 240.0f, 240.0f);
            OpenGlHelper.glBlendFunc(770, 1, 1, 0);
            final float f4 = entity.worldObj.getTotalWorldTime() + partialTicks;
            final float f5 = f4 * 0.5f % 1.0f;
            final float f6 = entity.getEyeHeight();
            GL11.glPushMatrix();
            final float f7 = entity.rotationYawHead * 3.1415927f / 180.0f;
            MathHelper.sin(f7);
            MathHelper.cos(f7);
            GL11.glTranslatef((float)x, (float)y + f6 + (0.02f + 0.02f * MathHelper.cos(partialTicks * 0.05f)) * 3.1415927f, (float)z);
            GL11.glScalef(entity.getTitanSizeMultiplier(), entity.getTitanSizeMultiplier(), entity.getTitanSizeMultiplier());
            final Vec3 vec3 = this.func_177110_b(entity, f6, partialTicks);
            final Vec3 vec4 = this.func_177110_a(entity, f6, partialTicks);
            Vec3 vec5 = vec3.subtract(vec4);
            final double d3 = vec5.lengthVector() + 0.1;
            vec5 = vec5.normalize();
            final float f8 = (float)Math.acos(vec5.yCoord);
            final float f9 = (float)Math.atan2(vec5.zCoord, vec5.xCoord);
            GL11.glRotatef((1.5707964f - f9) * 57.295776f, 0.0f, 1.0f, 0.0f);
            GL11.glRotatef(f8 * 57.295776f, 1.0f, 0.0f, 0.0f);
            final double d4 = f4 * 0.005 * -1.5;
            tessellator.startDrawingQuads();
            tessellator.setColorRGBA(255, 0, 255, 255);
            final double d5 = Math.cos(d4 * 0.0 + 3.141592653589793) * 0.2;
            final double d6 = Math.sin(d4 * 0.0 + 3.141592653589793) * 0.2;
            final double d7 = Math.cos(d4 * 0.0 + 0.0) * 0.2;
            final double d8 = Math.sin(d4 * 0.0 + 0.0) * 0.2;
            final double d9 = -1.0f + f5;
            final double d10 = d3 * 2.5 + d9;
            tessellator.addVertexWithUV(d5, -d3, d6, 0.5, d10);
            tessellator.addVertexWithUV(d5, 0.0, d6, 0.5, d9);
            tessellator.addVertexWithUV(d7, 0.0, d8, 0.0, d9);
            tessellator.addVertexWithUV(d7, -d3, d8, 0.0, d10);
            tessellator.draw();
            GL11.glPopMatrix();
        }
    }
    
    private Vec3 func_177110_a(final EntityLivingBase p_177110_1_, final double p_177110_2_, final float p_177110_4_) {
        final double d1 = p_177110_1_.lastTickPosX + (p_177110_1_.posX - p_177110_1_.lastTickPosX) * p_177110_4_;
        final double d2 = p_177110_2_ + p_177110_1_.lastTickPosY + (p_177110_1_.posY - p_177110_1_.lastTickPosY) * p_177110_4_;
        final double d3 = p_177110_1_.lastTickPosZ + (p_177110_1_.posZ - p_177110_1_.lastTickPosZ) * p_177110_4_;
        return Vec3.createVectorHelper(d1, d2, d3);
    }
    
    private Vec3 func_177110_b(final EntityLivingBase p_177110_1_, final double p_177110_2_, final float p_177110_4_) {
        final Vec3 vec3 = p_177110_1_.getLookVec();
        final double dx = vec3.xCoord * 300.0;
        final double dy = vec3.yCoord * 300.0;
        final double dz = vec3.zCoord * 300.0;
        final double d1 = p_177110_1_.lastTickPosX + (p_177110_1_.posX + dx - p_177110_1_.lastTickPosX) * p_177110_4_;
        final double d2 = p_177110_2_ + p_177110_1_.lastTickPosY + (p_177110_1_.posY + dy - p_177110_1_.lastTickPosY) * p_177110_4_;
        final double d3 = p_177110_1_.lastTickPosZ + (p_177110_1_.posZ + dz - p_177110_1_.lastTickPosZ) * p_177110_4_;
        return Vec3.createVectorHelper(d1, d2, d3);
    }
    
    protected int shouldRenderPass(final EntityEnderColossus p_77032_1_, final int p_77032_2_, final float p_77032_3_) {
        if (p_77032_2_ != 0) {
            return -1;
        }
        if (p_77032_1_.getEyeLaserTime() >= 0 || (p_77032_1_.getAnimID() == 10 && p_77032_1_.deathTicks > 160)) {
            switch (p_77032_1_.getTitanVariant()) {
                case 1: {
                    this.bindTexture(RenderEnderColossus.enderman2EyesDeadTexture);
                    break;
                }
                case 2: {
                    this.bindTexture(RenderEnderColossus.enderman3EyesDeadTexture);
                    break;
                }
                default: {
                    this.bindTexture(RenderEnderColossus.endermanEyesDeadTexture);
                    break;
                }
            }
        }
        else {
            switch (p_77032_1_.getTitanVariant()) {
                case 1: {
                    this.bindTexture(RenderEnderColossus.enderman2EyesTexture);
                    break;
                }
                case 2: {
                    this.bindTexture(RenderEnderColossus.enderman3EyesTexture);
                    break;
                }
                default: {
                    this.bindTexture(RenderEnderColossus.endermanEyesTexture);
                    break;
                }
            }
        }
        GL11.glEnable(3042);
        GL11.glDisable(3008);
        GL11.glBlendFunc(1, 1);
        GL11.glDisable(2896);
        GL11.glDepthMask(!p_77032_1_.isInvisible());
        final int c0 = 15728880;
        final int j = c0 % 65536;
        final int k = c0 / 65536;
        OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, j, k);
        GL11.glEnable(2896);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        return 1;
    }
    
    protected int shouldRenderPass(final EntityLivingBase p_77032_1_, final int p_77032_2_, final float p_77032_3_) {
        return this.shouldRenderPass((EntityEnderColossus)p_77032_1_, p_77032_2_, p_77032_3_);
    }
    
    protected ResourceLocation func_180573_a(final EntityEnderColossus p_180573_1_) {
        if (p_180573_1_.getAnimID() == 10 && p_180573_1_.deathTicks > 200) {
            switch (p_180573_1_.getTitanVariant()) {
                case 1: {
                    return RenderEnderColossus.enderman2DeadTextures;
                }
                case 2: {
                    return RenderEnderColossus.enderman3DeadTextures;
                }
                default: {
                    return RenderEnderColossus.endermanDeadTextures;
                }
            }
        }
        else {
            switch (p_180573_1_.getTitanVariant()) {
                case 1: {
                    return RenderEnderColossus.enderman2Textures;
                }
                case 2: {
                    return RenderEnderColossus.enderman3Textures;
                }
                default: {
                    return RenderEnderColossus.endermanTextures;
                }
            }
        }
    }
    
    public void doRender(final EntityLiving entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.doRender((EntityEnderColossus)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    public void doRender(final EntityLivingBase entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.doRender((EntityEnderColossus)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    protected ResourceLocation getEntityTexture(final Entity entity) {
        return this.func_180573_a((EntityEnderColossus)entity);
    }
    
    public void doRender(final Entity entity, final double x, final double y, final double z, final float p_76986_8_, final float partialTicks) {
        this.doRender((EntityEnderColossus)entity, x, y, z, p_76986_8_, partialTicks);
    }
    
    static {
        endermanEyeBeamTexture = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/ender_colossus/ender_colossus_beam.png"));
        endermanEyesTexture = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/ender_colossus/ender_colossus_eyes.png"));
        endermanTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/ender_colossus/ender_colossus.png"));
        endermanEyesDeadTexture = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/ender_colossus/ender_colossus_eyes_dead.png"));
        endermanDeadTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/ender_colossus/ender_colossus_dead.png"));
        enderman2EyesTexture = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/ender_colossus/holy_ender_colossus_eyes.png"));
        enderman2Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/ender_colossus/holy_ender_colossus.png"));
        enderman2EyesDeadTexture = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/ender_colossus/holy_ender_colossus_eyes_dead.png"));
        enderman2DeadTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/ender_colossus/holy_ender_colossus_dead.png"));
        enderman3EyesTexture = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/ender_colossus/icey_ender_colossus_eyes.png"));
        enderman3Textures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/ender_colossus/icey_ender_colossus.png"));
        enderman3EyesDeadTexture = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/ender_colossus/icey_ender_colossus_eyes_dead.png"));
        enderman3DeadTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "titans/ender_colossus/icey_ender_colossus_dead.png"));
    }
}
