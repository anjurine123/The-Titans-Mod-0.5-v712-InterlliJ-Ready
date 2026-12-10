// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.render.items;

import net.minecraft.theTitans.TheTitans;
import net.minecraft.entity.Entity;
import net.minecraft.client.Minecraft;
import org.lwjgl.opengl.GL11;
import net.minecraft.item.ItemStack;
import net.minecraft.theTitans.client.models.ModelTitanSpawnEgg;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.IItemRenderer;

public class RenderBlazeTitanSpawnEgg implements IItemRenderer
{
    public static final ResourceLocation[] EGG_TEXTURE_LIST;
    ModelTitanSpawnEgg eggmodel;
    
    public RenderBlazeTitanSpawnEgg() {
        this.eggmodel = new ModelTitanSpawnEgg();
    }
    
    public void renderItem(final ItemRenderType type, final ItemStack item, final Object... data) {
        this.eggmodel.Fire.isHidden = (item.getItemDamage() != 0);
        switch (type) {
            case EQUIPPED: {
                GL11.glPushMatrix();
                GL11.glScalef(2.0f, 2.0f, 2.0f);
                Minecraft.getMinecraft().renderEngine.bindTexture(RenderBlazeTitanSpawnEgg.EGG_TEXTURE_LIST[item.getItemDamage()]);
                GL11.glRotatef(90.0f, 1.0f, 0.0f, 0.0f);
                GL11.glRotatef(90.0f, 0.0f, 1.0f, 0.0f);
                GL11.glRotatef(90.0f, 0.0f, 0.0f, 1.0f);
                GL11.glTranslatef(0.0f, -0.1f, 0.2f);
                this.eggmodel.render(2, (Entity)data[1], 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
                GL11.glPopMatrix();
                break;
            }
            case EQUIPPED_FIRST_PERSON: {
                GL11.glPushMatrix();
                GL11.glScalef(2.0f, 2.0f, 2.0f);
                Minecraft.getMinecraft().renderEngine.bindTexture(RenderBlazeTitanSpawnEgg.EGG_TEXTURE_LIST[item.getItemDamage()]);
                GL11.glRotatef(90.0f, 1.0f, 0.0f, 0.0f);
                GL11.glRotatef(125.0f, 0.0f, 1.0f, 0.0f);
                GL11.glRotatef(90.0f, 0.0f, 0.0f, 1.0f);
                GL11.glTranslatef(-0.45f, -0.2f, 0.5f);
                this.eggmodel.render(2, (Entity)data[1], 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
                GL11.glPopMatrix();
                break;
            }
            case ENTITY: {
                GL11.glPushMatrix();
                GL11.glScalef(3.0f, 3.0f, 3.0f);
                Minecraft.getMinecraft().renderEngine.bindTexture(RenderBlazeTitanSpawnEgg.EGG_TEXTURE_LIST[item.getItemDamage()]);
                GL11.glRotatef(90.0f, 1.0f, 0.0f, 0.0f);
                GL11.glRotatef(90.0f, 0.0f, 1.0f, 0.0f);
                GL11.glRotatef(90.0f, 0.0f, 0.0f, 1.0f);
                GL11.glTranslatef(0.02f, -0.15f, 0.02f);
                this.eggmodel.render(2, (Entity)data[1], 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
                GL11.glPopMatrix();
                break;
            }
            case INVENTORY: {
                GL11.glPushMatrix();
                GL11.glScalef(2.0f, 2.0f, 2.0f);
                Minecraft.getMinecraft().renderEngine.bindTexture(RenderBlazeTitanSpawnEgg.EGG_TEXTURE_LIST[item.getItemDamage()]);
                GL11.glRotatef(180.0f, 1.0f, 0.0f, 0.0f);
                this.eggmodel.render(0.0625f, 2);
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
        EGG_TEXTURE_LIST = new ResourceLocation[] { new ResourceLocation(TheTitans.getTextures("textures/entities", "eggs/blazetitan/blaze_titan_egg.png")), new ResourceLocation(TheTitans.getTextures("textures/entities", "eggs/blazetitan/frost_titan_egg.png")), new ResourceLocation(TheTitans.getTextures("textures/entities", "eggs/blazetitan/acid_titan_egg.png")), new ResourceLocation(TheTitans.getTextures("textures/entities", "eggs/blazetitan/dirt_titan_egg.png")), new ResourceLocation(TheTitans.getTextures("textures/entities", "eggs/blazetitan/void_titan_egg.png")) };
    }
}
