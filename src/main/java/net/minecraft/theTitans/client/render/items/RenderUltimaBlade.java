// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render.items;

import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.Entity;
import net.minecraft.client.Minecraft;
import org.lwjgl.opengl.GL11;
import net.minecraft.item.ItemStack;
import net.minecraft.theTitans.client.models.ModelUltimaBlade;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.IItemRenderer;

public class RenderUltimaBlade implements IItemRenderer
{
    private static final ResourceLocation ultimaBladeTextures;
    ModelUltimaBlade swordmodel;
    
    public RenderUltimaBlade() {
        this.swordmodel = new ModelUltimaBlade();
    }
    
    public void renderItem(final ItemRenderType type, final ItemStack item, final Object... data) {
        switch (type) {
            case EQUIPPED: {
                GL11.glPushMatrix();
                GL11.glScalef(2.0f, 2.0f, 2.0f);
                Minecraft.getMinecraft().renderEngine.bindTexture(RenderUltimaBlade.ultimaBladeTextures);
                GL11.glRotatef(80.0f, 1.0f, 0.0f, 0.0f);
                GL11.glRotatef(-20.0f, 0.0f, 1.0f, 0.0f);
                GL11.glRotatef(-80.0f, 0.0f, 0.0f, 1.0f);
                GL11.glTranslatef(0.0f, -1.0f, -0.3f);
                this.swordmodel.render((Entity)data[1], 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
                GL11.glPopMatrix();
                break;
            }
            case EQUIPPED_FIRST_PERSON: {
                GL11.glPushMatrix();
                GL11.glScalef(2.0f, 2.0f, 2.0f);
                Minecraft.getMinecraft().renderEngine.bindTexture(RenderUltimaBlade.ultimaBladeTextures);
                GL11.glRotatef(-30.0f, 1.0f, 0.0f, 0.0f);
                GL11.glRotatef(-60.0f, 0.0f, 1.0f, 0.0f);
                GL11.glRotatef(-240.0f, 0.0f, 0.0f, 1.0f);
                GL11.glTranslatef(-0.75f, -1.5f, -0.25f);
                this.swordmodel.render((Entity)data[1], 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
                GL11.glPopMatrix();
                break;
            }
            case ENTITY: {
                GL11.glPushMatrix();
                GL11.glScalef(4.0f, 4.0f, 4.0f);
                Minecraft.getMinecraft().renderEngine.bindTexture(RenderUltimaBlade.ultimaBladeTextures);
                GL11.glRotatef(180.0f, 1.0f, 0.0f, 0.0f);
                GL11.glRotatef(90.0f, 0.0f, 1.0f, 0.0f);
                GL11.glTranslatef(0.0f, -1.5f, 0.0f);
                this.swordmodel.render((Entity)data[1], 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
                GL11.glPopMatrix();
                break;
            }
            case INVENTORY: {
                GL11.glPushMatrix();
                GL11.glScalef(0.175f, 0.175f, 0.175f);
                Minecraft.getMinecraft().renderEngine.bindTexture(RenderUltimaBlade.ultimaBladeTextures);
                GL11.glRotatef(180.0f, 1.0f, 0.0f, 0.0f);
                GL11.glRotatef(75.0f, 0.0f, 1.0f, 0.0f);
                GL11.glRotatef(-30.0f, 0.0f, 0.0f, 1.0f);
                GL11.glRotatef(-30.0f, 1.0f, 0.0f, 0.0f);
                GL11.glTranslatef(0.0f, 4.0f, 0.0f);
                this.swordmodel.render(0.0625f);
                GL11.glPopMatrix();
                break;
            }
        }
    }
    
    public boolean handleRenderType(final ItemStack item, final ItemRenderType type) {
        return true;
    }
    
    public boolean shouldUseRenderHelper(final ItemRenderType type, final ItemStack item, final ItemRendererHelper helper) {
        switch (type) {
            case ENTITY:
            case INVENTORY: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    static {
        ultimaBladeTextures = new ResourceLocation(TheTitans.getTextures("textures/entities", "ultima_blade.png"));
    }
}
