// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.gui;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.Minecraft;
import java.io.InputStream;
import java.awt.image.BufferedImage;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.client.renderer.texture.TextureManager;
import java.io.IOException;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.DynamicTexture;
import javax.imageio.ImageIO;
import org.lwjgl.opengl.GL11;
import cpw.mods.fml.client.IModGuiFactory;
import cpw.mods.fml.common.FMLLog;
import org.apache.logging.log4j.Level;
import net.minecraft.client.resources.I18n;
import com.google.common.base.Strings;
import cpw.mods.fml.common.Loader;
import cpw.mods.fml.client.FMLClientHandler;
import java.awt.Dimension;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.gui.GuiButton;
import java.util.ArrayList;
import cpw.mods.fml.common.ModContainer;
import net.minecraft.client.gui.GuiScreen;

public class GuiNewModList extends GuiScreen
{
    private final GuiScreen mainMenu;
    private GuiNewSlotModList modList;
    private int selected;
    private ModContainer selectedMod;
    private int listWidth;
    private final ArrayList<ModContainer> mods;
    private GuiButton configModButton;
    private GuiButton disableModButton;
    private ResourceLocation cachedLogo;
    private Dimension cachedLogoDimensions;
    
    public GuiNewModList(final GuiScreen mainMenu) {
        this.selected = -1;
        this.mainMenu = mainMenu;
        this.mods = new ArrayList<>();
        FMLClientHandler.instance().addSpecialModEntries(this.mods);
        for (final ModContainer mod : Loader.instance().getModList()) {
            if (mod.getMetadata() != null && mod.getMetadata().parentMod == null && !Strings.isNullOrEmpty(mod.getMetadata().parent)) {
                final String parentMod = mod.getMetadata().parent;
                final ModContainer parentContainer = Loader.instance().getIndexedModList().get(parentMod);
                if (parentContainer != null) {
                    mod.getMetadata().parentMod = parentContainer;
                    parentContainer.getMetadata().childMods.add(mod);
                    continue;
                }
            }
            else if (mod.getMetadata() != null && mod.getMetadata().parentMod != null) {
                continue;
            }
            this.mods.add(mod);
        }
    }
    
    public void initGui() {
        for (final ModContainer mod : this.mods) {
            this.listWidth = Math.max(this.listWidth, this.getFontRenderer().getStringWidth(mod.getName()) + 10);
            this.listWidth = Math.max(this.listWidth, this.getFontRenderer().getStringWidth(mod.getVersion()) + 10);
        }
        this.listWidth = Math.min(this.listWidth, 150);
        this.buttonList.add(new GuiButton(6, this.width / 2 - 75, this.height - 38, I18n.format("gui.done", new Object[0])));
        this.configModButton = new GuiButton(20, 10, this.height - 60, this.listWidth, 20, "Config");
        this.disableModButton = new GuiButton(21, 10, this.height - 38, this.listWidth, 20, "Disable");
        this.buttonList.add(this.configModButton);
        this.buttonList.add(this.disableModButton);
        (this.modList = new GuiNewSlotModList(this, this.mods, this.listWidth)).registerScrollButtons(this.buttonList, 7, 8);
    }
    
    protected void actionPerformed(final GuiButton button) {
        if (button.enabled) {
            switch (button.id) {
                case 6: {
                    this.mc.displayGuiScreen(this.mainMenu);
                    return;
                }
                case 20: {
                    try {
                        final IModGuiFactory guiFactory = FMLClientHandler.instance().getGuiFactoryFor(this.selectedMod);
                        final GuiScreen newScreen = guiFactory.mainConfigGuiClass().getConstructor(GuiScreen.class).newInstance(this);
                        this.mc.displayGuiScreen(newScreen);
                    }
                    catch (final Exception e) {
                        FMLLog.log(Level.ERROR, e, "There was a critical issue trying to build the config GUI for %s", new Object[] { this.selectedMod.getModId() });
                    }
                    return;
                }
            }
        }
        super.actionPerformed(button);
    }
    
    public int drawLine(final String line, final int offset, final int shifty) {
        this.fontRendererObj.drawString(line, offset, shifty, 14151146);
        return shifty + 10;
    }
    
    public void drawScreen(final int p_571_1_, final int p_571_2_, final float p_571_3_) {
        this.modList.drawScreen(p_571_1_, p_571_2_, p_571_3_);
        this.drawCenteredString(this.fontRendererObj, "Mod List", this.width / 2, 16, 16777215);
        int offset = this.listWidth + 20;
        if (this.selectedMod != null) {
            GL11.glEnable(3042);
            if (!this.selectedMod.getMetadata().autogenerated) {
                this.configModButton.visible = true;
                this.disableModButton.visible = true;
                this.disableModButton.packedFGColour = 16724855;
                this.configModButton.enabled = false;
                int shifty = 35;
                final String logoFile = this.selectedMod.getMetadata().logoFile;
                if (!logoFile.isEmpty()) {
                    GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
                    final TextureManager tm = this.mc.getTextureManager();
                    final IResourcePack pack = FMLClientHandler.instance().getResourcePackFor(this.selectedMod.getModId());
                    try {
                        if (this.cachedLogo == null) {
                            BufferedImage logo = null;
                            if (pack != null) {
                                logo = pack.getPackImage();
                            }
                            else {
                                final InputStream logoResource = this.getClass().getResourceAsStream(logoFile);
                                if (logoResource != null) {
                                    logo = ImageIO.read(logoResource);
                                }
                            }
                            if (logo != null) {
                                this.cachedLogo = tm.getDynamicTextureLocation("modlogo", new DynamicTexture(logo));
                                this.cachedLogoDimensions = new Dimension(logo.getWidth(), logo.getHeight());
                            }
                        }
                        if (this.cachedLogo != null) {
                            this.mc.renderEngine.bindTexture(this.cachedLogo);
                            final double scaleX = this.cachedLogoDimensions.width / 200.0;
                            final double scaleY = this.cachedLogoDimensions.height / 65.0;
                            double scale = 1.0;
                            if (scaleX > 1.0 || scaleY > 1.0) {
                                scale = 1.0 / Math.max(scaleX, scaleY);
                            }
                            final Dimension cachedLogoDimensions = this.cachedLogoDimensions;
                            cachedLogoDimensions.width *= (int)scale;
                            final Dimension cachedLogoDimensions2 = this.cachedLogoDimensions;
                            cachedLogoDimensions2.height *= (int)scale;
                            final int top = 32;
                            final Tessellator tess = Tessellator.instance;
                            tess.startDrawingQuads();
                            tess.addVertexWithUV(offset, top + this.cachedLogoDimensions.height, this.zLevel, 0.0, 1.0);
                            tess.addVertexWithUV(offset + this.cachedLogoDimensions.width, top + this.cachedLogoDimensions.height, this.zLevel, 1.0, 1.0);
                            tess.addVertexWithUV(offset + this.cachedLogoDimensions.width, top, this.zLevel, 1.0, 0.0);
                            tess.addVertexWithUV(offset, top, this.zLevel, 0.0, 0.0);
                            tess.draw();
                            shifty += 65;
                        }
                    }
                    catch (final IOException ex) {}
                }
                this.fontRendererObj.drawStringWithShadow(this.selectedMod.getMetadata().name, offset, shifty, 16777215);
                shifty += 12;
                shifty = this.drawLine(String.format("Version: %s (%s)", this.selectedMod.getDisplayVersion(), this.selectedMod.getVersion()), offset, shifty);
                shifty = this.drawLine(String.format("Mod ID: '%s' Mod State: %s", this.selectedMod.getModId(), Loader.instance().getModState(this.selectedMod)), offset, shifty);
                if (!this.selectedMod.getMetadata().credits.isEmpty()) {
                    shifty = this.drawLine(String.format("Credits: %s", this.selectedMod.getMetadata().credits), offset, shifty);
                }
                shifty = this.drawLine(String.format("Authors: %s", this.selectedMod.getMetadata().getAuthorList()), offset, shifty);
                shifty = this.drawLine(String.format("URL: %s", this.selectedMod.getMetadata().url), offset, shifty);
                shifty = this.drawLine(this.selectedMod.getMetadata().childMods.isEmpty() ? "No child mods for this mod" : String.format("Child mods: %s", this.selectedMod.getMetadata().getChildModList()), offset, shifty);
                final int rightSide = this.width - offset - 20;
                if (rightSide > 20) {
                    this.getFontRenderer().drawSplitString(this.selectedMod.getMetadata().description, offset, shifty + 10, rightSide, 14540253);
                }
                final ModContainer.Disableable disableable = this.selectedMod.canBeDisabled();
                if (disableable == ModContainer.Disableable.RESTART) {
                    this.disableModButton.enabled = true;
                    this.disableModButton.visible = true;
                    this.disableModButton.packedFGColour = 16724855;
                }
                else if (disableable == ModContainer.Disableable.YES) {
                    this.disableModButton.enabled = true;
                    this.disableModButton.visible = true;
                    this.disableModButton.packedFGColour = 0;
                }
                else {
                    this.disableModButton.packedFGColour = 0;
                    this.disableModButton.visible = true;
                    this.disableModButton.enabled = false;
                }
                final IModGuiFactory guiFactory = FMLClientHandler.instance().getGuiFactoryFor(this.selectedMod);
                if (guiFactory == null || guiFactory.mainConfigGuiClass() == null) {
                    this.configModButton.visible = true;
                    this.configModButton.enabled = false;
                }
                else {
                    this.configModButton.visible = true;
                    this.configModButton.enabled = true;
                }
            }
            else {
                offset = (this.listWidth + this.width) / 2;
                this.drawCenteredString(this.fontRendererObj, this.selectedMod.getName(), offset, 35, 16777215);
                this.drawCenteredString(this.fontRendererObj, String.format("Version: %s", this.selectedMod.getVersion()), offset, 45, 16777215);
                this.drawCenteredString(this.fontRendererObj, String.format("Mod State: %s", Loader.instance().getModState(this.selectedMod)), offset, 55, 16777215);
                this.drawCenteredString(this.fontRendererObj, "No mod information found", offset, 65, 14540253);
                this.drawCenteredString(this.fontRendererObj, "Ask your mod author to provide a mod mcmod.info file", offset, 75, 14540253);
                this.configModButton.visible = false;
                this.disableModButton.visible = false;
            }
            GL11.glDisable(3042);
        }
        else {
            this.configModButton.visible = false;
            this.disableModButton.visible = false;
        }
        super.drawScreen(p_571_1_, p_571_2_, p_571_3_);
    }
    
    Minecraft getMinecraftInstance() {
        return this.mc;
    }
    
    FontRenderer getFontRenderer() {
        return this.fontRendererObj;
    }
    
    public void selectModIndex(final int var1) {
        this.selected = var1;
        if (var1 >= 0 && var1 <= this.mods.size()) {
            this.selectedMod = this.mods.get(this.selected);
        }
        else {
            this.selectedMod = null;
        }
        this.cachedLogo = null;
    }
    
    public boolean modIndexSelected(final int var1) {
        return var1 == this.selected;
    }
}
