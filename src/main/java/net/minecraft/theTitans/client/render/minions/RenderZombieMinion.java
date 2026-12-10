// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render.minions;

import net.minecraft.entity.titan.minion.EnumMinionType;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.tileentity.TileEntitySkullRenderer;
import com.mojang.authlib.GameProfile;
import net.minecraft.util.StringUtils;
import net.minecraft.nbt.NBTUtil;
import net.minecraft.init.Items;
import net.minecraft.client.renderer.RenderBlocks;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.client.MinecraftForgeClient;
import net.minecraftforge.client.IItemRenderer;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.theTitans.TheTitans;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.titan.minion.EntityZombieMinion;
import net.minecraft.entity.titan.minion.IMinion;
import net.minecraft.theTitans.client.models.minions.ModelZombieMinion;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.entity.RenderBiped;

@SideOnly(Side.CLIENT)
public class RenderZombieMinion extends RenderBiped
{
    private final ModelZombieMinion model;
    private final ModelZombieMinion eyes;
    private final ModelZombieMinion overlay;
    private final ModelZombieMinion overlayShoes;
    private final ModelZombieMinion overlayHerald;
    
    public RenderZombieMinion() {
        super(new ModelZombieMinion(), 0.5f, 1.0f);
        this.eyes = new ModelZombieMinion(0.01f, true);
        this.overlay = new ModelZombieMinion(0.15f, true);
        this.overlayShoes = new ModelZombieMinion(0.15f, true);
        this.overlayHerald = new ModelZombieMinion(0.151f, true);
        this.model = (ModelZombieMinion)this.mainModel;
        this.modelBipedMain = new ModelZombieMinion();
        this.field_82423_g = new ModelZombieMinion(1.0f, true);
        this.field_82425_h = new ModelZombieMinion(0.5f, true);
        this.setRenderPassModel(this.mainModel);
    }
    
    private void renderMinionOverlays(final IMinion mob, final EntityZombieMinion p_77036_1_, final float p_77036_2_, final float p_77036_3_, final float p_77036_4_, final float p_77036_5_, final float p_77036_6_, final float p_77036_7_) {
        if (mob != null) {
            if (!p_77036_1_.isInvisible()) {
                if (mob.getMinionTypeInt() > 0) {
                    GL11.glPushMatrix();
                    TheTitans.applyMinionColoringRobes(mob);
                    this.bindTexture(new ResourceLocation(TheTitans.getTextures("textures/entities", "minions/overlay/biped_overlay.png")));
                    this.overlay.render(p_77036_1_, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, p_77036_7_);
                    GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
                    GL11.glPopMatrix();
                    GL11.glPushMatrix();
                    TheTitans.applyMinionColoringShoes(mob);
                    this.bindTexture(new ResourceLocation(TheTitans.getTextures("textures/entities", "minions/overlay/biped_overlay_shoes.png")));
                    this.overlayShoes.render(p_77036_1_, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, p_77036_7_);
                    GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
                    GL11.glPopMatrix();
                }
                if (mob.getMinionTypeInt() > 4) {
                    GL11.glPushMatrix();
                    this.bindTexture(new ResourceLocation(TheTitans.getTextures("textures/entities", "minions/overlay/zombie_overlay_herald.png")));
                    this.overlayHerald.render(p_77036_1_, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, p_77036_7_);
                    GL11.glPopMatrix();
                }
            }
            if (mob.getMinionTypeInt() > 4) {
                GL11.glPushMatrix();
                GL11.glEnable(3042);
                GL11.glDisable(2896);
                final float f1 = p_77036_1_.ticksExisted + p_77036_3_;
                GL11.glColor4f((p_77036_1_.getMinionTypeInt() == 8) ? (1.0f - MathHelper.cos(f1 * 0.05f) * 0.2f) : 0.0f, (p_77036_1_.getMinionTypeInt() == 8) ? (1.0f - MathHelper.cos(f1 * 0.05f) * 0.2f) : (0.5f + MathHelper.cos(f1 * 0.01f) * 0.2f), 1.0f - MathHelper.cos(f1 * 0.05f) * 0.2f, 1.0f);
                this.setRenderPassModel(this.eyes);
                this.bindTexture(new ResourceLocation(TheTitans.getTextures("textures/entities", "minions/glow/zombie.png")));
                int c0 = 15728880;
                int j = c0 % 65536;
                int k = c0 / 65536;
                OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, j, k);
                this.eyes.render(p_77036_1_, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, p_77036_7_);
                c0 = p_77036_1_.getBrightnessForRender(0.0f);
                j = c0 % 65536;
                k = c0 / 65536;
                OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.lightmapTexUnit, j, k);
                GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
                GL11.glEnable(2896);
                GL11.glDisable(3042);
                GL11.glPopMatrix();
            }
        }
    }
    
    protected void renderModel(final EntityZombieMinion p_77036_1_, final float p_77036_2_, final float p_77036_3_, final float p_77036_4_, final float p_77036_5_, final float p_77036_6_, final float p_77036_7_) {
        this.overlay.onGround = this.mainModel.onGround;
        this.renderMinionOverlays(p_77036_1_, p_77036_1_, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, p_77036_7_);
    }
    
    protected void renderModel(final EntityLivingBase p_77036_1_, final float p_77036_2_, final float p_77036_3_, final float p_77036_4_, final float p_77036_5_, final float p_77036_6_, final float p_77036_7_) {
        super.renderModel(p_77036_1_, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, p_77036_7_);
        this.renderModel((EntityZombieMinion)p_77036_1_, p_77036_2_, p_77036_3_, p_77036_4_, p_77036_5_, p_77036_6_, p_77036_7_);
    }
    
    public void doRender(final EntityZombieMinion p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        this.func_82427_a(p_76986_1_);
        super.doRender(p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
    }
    
    protected ResourceLocation getEntityTexture(final EntityZombieMinion minion) {
        return new ResourceLocation("textures/entity/zombie/zombie.png");
    }
    
    protected void renderEquippedItems(final EntityZombieMinion p_77029_1_, final float p_77029_2_) {
        GL11.glColor3f(1.0f, 1.0f, 1.0f);
        final ItemStack itemstack = p_77029_1_.getHeldItem();
        final ItemStack itemstack2 = p_77029_1_.func_130225_q(3);
        if (itemstack2 != null) {
            GL11.glPushMatrix();
            this.model.bipedHead.postRender(0.0625f);
            final Item item = itemstack2.getItem();
            final IItemRenderer customRenderer = MinecraftForgeClient.getItemRenderer(itemstack2, IItemRenderer.ItemRenderType.EQUIPPED);
            final boolean is3D = customRenderer != null && customRenderer.shouldUseRenderHelper(IItemRenderer.ItemRenderType.EQUIPPED, itemstack2, IItemRenderer.ItemRendererHelper.BLOCK_3D);
            if (item instanceof ItemBlock) {
                if (is3D || RenderBlocks.renderItemIn3d(Block.getBlockFromItem(item).getRenderType())) {
                    final float f1 = 0.625f;
                    GL11.glTranslatef(0.0f, -0.25f, 0.0f);
                    GL11.glRotatef(90.0f, 0.0f, 1.0f, 0.0f);
                    GL11.glScalef(f1, -f1, -f1);
                }
                this.renderManager.itemRenderer.renderItem(p_77029_1_, itemstack2, 0);
            }
            else if (item == Items.skull) {
                final float f1 = 1.0625f;
                GL11.glScalef(f1, -f1, -f1);
                GameProfile gameprofile = null;
                if (itemstack2.hasTagCompound()) {
                    final NBTTagCompound nbttagcompound = itemstack2.getTagCompound();
                    if (nbttagcompound.hasKey("SkullOwner", 10)) {
                        gameprofile = NBTUtil.func_152459_a(nbttagcompound.getCompoundTag("SkullOwner"));
                    }
                    else if (nbttagcompound.hasKey("SkullOwner", 8) && !StringUtils.isNullOrEmpty(nbttagcompound.getString("SkullOwner"))) {
                        gameprofile = new GameProfile(null, nbttagcompound.getString("SkullOwner"));
                    }
                }
                TileEntitySkullRenderer.field_147536_b.func_152674_a(-0.5f, 0.0f, -0.5f, 1, 180.0f, itemstack2.getItemDamage(), gameprofile);
            }
            GL11.glPopMatrix();
        }
        if (itemstack != null && itemstack.getItem() != null) {
            final Item item = itemstack.getItem();
            GL11.glPushMatrix();
            if (this.model.isChild) {
                final float f1 = 0.5f;
                GL11.glTranslatef(0.0f, 0.625f, 0.0f);
                GL11.glRotatef(-20.0f, -1.0f, 0.0f, 0.0f);
                GL11.glScalef(f1, f1, f1);
            }
            this.model.bipedRightArm.postRender(0.0625f);
            GL11.glTranslatef(-0.0625f, 0.4375f, 0.0625f);
            final IItemRenderer customRenderer = MinecraftForgeClient.getItemRenderer(itemstack, IItemRenderer.ItemRenderType.EQUIPPED);
            final boolean is3D = customRenderer != null && customRenderer.shouldUseRenderHelper(IItemRenderer.ItemRenderType.EQUIPPED, itemstack, IItemRenderer.ItemRendererHelper.BLOCK_3D);
            if (item instanceof ItemBlock && (is3D || RenderBlocks.renderItemIn3d(Block.getBlockFromItem(item).getRenderType()))) {
                float f1 = 0.5f;
                GL11.glTranslatef(0.0f, 0.1875f, -0.3125f);
                f1 *= 0.75f;
                GL11.glRotatef(20.0f, 1.0f, 0.0f, 0.0f);
                GL11.glRotatef(45.0f, 0.0f, 1.0f, 0.0f);
                GL11.glScalef(-f1, -f1, f1);
            }
            else if (item == Items.bow) {
                final float f1 = 0.625f;
                GL11.glTranslatef(0.0f, 0.125f, 0.3125f);
                GL11.glRotatef(-20.0f, 0.0f, 1.0f, 0.0f);
                GL11.glScalef(f1, -f1, f1);
                GL11.glRotatef(-100.0f, 1.0f, 0.0f, 0.0f);
                GL11.glRotatef(45.0f, 0.0f, 1.0f, 0.0f);
            }
            else if (item.isFull3D()) {
                final float f1 = 0.625f;
                if (item.shouldRotateAroundWhenRendering()) {
                    GL11.glRotatef(180.0f, 0.0f, 0.0f, 1.0f);
                    GL11.glTranslatef(0.0f, -0.125f, 0.0f);
                }
                this.func_82422_c();
                GL11.glScalef(f1, -f1, f1);
                GL11.glRotatef(-100.0f, 1.0f, 0.0f, 0.0f);
                GL11.glRotatef(45.0f, 0.0f, 1.0f, 0.0f);
            }
            else {
                final float f1 = 0.375f;
                GL11.glTranslatef(0.25f, 0.1875f, -0.1875f);
                GL11.glScalef(f1, f1, f1);
                GL11.glRotatef(60.0f, 0.0f, 0.0f, 1.0f);
                GL11.glRotatef(-90.0f, 1.0f, 0.0f, 0.0f);
                GL11.glRotatef(20.0f, 0.0f, 0.0f, 1.0f);
            }
            if (itemstack.getItem().requiresMultipleRenderPasses()) {
                for (int i = 0; i < itemstack.getItem().getRenderPasses(itemstack.getItemDamage()); ++i) {
                    final int j = itemstack.getItem().getColorFromItemStack(itemstack, i);
                    final float f2 = (j >> 16 & 0xFF) / 255.0f;
                    final float f3 = (j >> 8 & 0xFF) / 255.0f;
                    final float f4 = (j & 0xFF) / 255.0f;
                    GL11.glColor4f(f2, f3, f4, 1.0f);
                    this.renderManager.itemRenderer.renderItem(p_77029_1_, itemstack, i);
                }
            }
            else {
                final int i = itemstack.getItem().getColorFromItemStack(itemstack, 0);
                final float f5 = (i >> 16 & 0xFF) / 255.0f;
                final float f2 = (i >> 8 & 0xFF) / 255.0f;
                final float f3 = (i & 0xFF) / 255.0f;
                GL11.glColor4f(f5, f2, f3, 1.0f);
                this.renderManager.itemRenderer.renderItem(p_77029_1_, itemstack, 0);
            }
            GL11.glPopMatrix();
        }
    }
    
    protected void renderEquippedItems(final EntityLivingBase p_77029_1_, final float p_77029_2_) {
        this.renderEquippedItems((EntityZombieMinion)p_77029_1_, p_77029_2_);
    }
    
    private void func_82427_a(final EntityZombieMinion p_82427_1_) {
        this.modelBipedMain.isChild = p_82427_1_.isChild();
        this.modelBipedMain.isRiding = p_82427_1_.isRiding();
        this.modelBipedMain.isSneak = p_82427_1_.isSneaking();
    }
    
    protected void rotateCorpse(final EntityZombieMinion p_77043_1_, final float p_77043_2_, float p_77043_3_, final float p_77043_4_) {
        if (p_77043_1_.isConverting()) {
            p_77043_3_ += (float)(Math.cos(p_77043_1_.ticksExisted * 3.25) * 3.141592653589793 * 0.25);
        }
        super.rotateCorpse(p_77043_1_, p_77043_2_, p_77043_3_, p_77043_4_);
    }
    
    protected void renderEquippedItems(final EntityLiving p_77029_1_, final float p_77029_2_) {
        this.renderEquippedItems((EntityZombieMinion)p_77029_1_, p_77029_2_);
    }
    
    protected ResourceLocation getEntityTexture(final EntityLiving p_110775_1_) {
        return this.getEntityTexture((EntityZombieMinion)p_110775_1_);
    }
    
    public void doRender(final EntityLiving p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        this.doRender((EntityZombieMinion)p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
    }
    
    protected void rotateCorpse(final EntityLivingBase p_77043_1_, final float p_77043_2_, final float p_77043_3_, final float p_77043_4_) {
        this.rotateCorpse((EntityZombieMinion)p_77043_1_, p_77043_2_, p_77043_3_, p_77043_4_);
    }
    
    public void doRender(final EntityLivingBase p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        this.doRender((EntityZombieMinion)p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
    }
    
    protected ResourceLocation getEntityTexture(final Entity p_110775_1_) {
        return this.getEntityTexture((EntityZombieMinion)p_110775_1_);
    }
    
    public void doRender(final Entity p_76986_1_, final double p_76986_2_, final double p_76986_4_, final double p_76986_6_, final float p_76986_8_, final float p_76986_9_) {
        this.doRender((EntityZombieMinion)p_76986_1_, p_76986_2_, p_76986_4_, p_76986_6_, p_76986_8_, p_76986_9_);
    }
    
    protected void preRenderCallback(final EntityZombieMinion p_77041_1_, final float p_77041_2_) {
        if (p_77041_1_.getMinionType() == EnumMinionType.LORD) {
            GL11.glScalef(1.05f, 1.05f, 1.05f);
        }
    }
    
    protected void preRenderCallback(final EntityLivingBase p_77041_1_, final float p_77041_2_) {
        this.preRenderCallback((EntityZombieMinion)p_77041_1_, p_77041_2_);
    }
}
