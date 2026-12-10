// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client.gui;

import cpw.mods.fml.common.LoaderState;
import cpw.mods.fml.common.Loader;
import net.minecraft.client.renderer.Tessellator;
import cpw.mods.fml.common.ModContainer;
import java.util.ArrayList;
import cpw.mods.fml.client.GuiScrollingList;

public class GuiNewSlotModList extends GuiScrollingList
{
    private final GuiNewModList parent;
    private final ArrayList<ModContainer> mods;
    
    public GuiNewSlotModList(final GuiNewModList parent, final ArrayList<ModContainer> mods, final int listWidth) {
        super(parent.getMinecraftInstance(), listWidth, parent.height, 32, parent.height - 66 + 4, 10, 35);
        this.parent = parent;
        this.mods = mods;
    }
    
    protected int getSize() {
        return this.mods.size();
    }
    
    protected void elementClicked(final int var1, final boolean var2) {
        this.parent.selectModIndex(var1);
    }
    
    protected boolean isSelected(final int var1) {
        return this.parent.modIndexSelected(var1);
    }
    
    protected void drawBackground() {
        this.parent.drawDefaultBackground();
    }
    
    protected int getContentHeight() {
        return this.getSize() * 35 + 1;
    }
    
    protected void drawSlot(final int listIndex, final int var2, final int var3, final int var4, final Tessellator var5) {
        final ModContainer mc = this.mods.get(listIndex);
        if (Loader.instance().getModState(mc) == LoaderState.ModState.DISABLED) {
            this.parent.getFontRenderer().drawString(this.parent.getFontRenderer().trimStringToWidth(mc.getName(), this.listWidth - 10), this.left + 3, var3 + 2, 16720418);
            this.parent.getFontRenderer().drawString(this.parent.getFontRenderer().trimStringToWidth(mc.getDisplayVersion(), this.listWidth - 10), this.left + 3, var3 + 12, 16720418);
            this.parent.getFontRenderer().drawString(this.parent.getFontRenderer().trimStringToWidth("DISABLED", this.listWidth - 10), this.left + 3, var3 + 22, 16720418);
        }
        else {
            this.parent.getFontRenderer().drawString(this.parent.getFontRenderer().trimStringToWidth(mc.getName(), this.listWidth - 10), this.left + 3, var3 + 2, 16777215);
            this.parent.getFontRenderer().drawString(this.parent.getFontRenderer().trimStringToWidth(mc.getDisplayVersion(), this.listWidth - 10), this.left + 3, var3 + 12, 13421772);
            this.parent.getFontRenderer().drawString(this.parent.getFontRenderer().trimStringToWidth((mc.getMetadata() != null) ? mc.getMetadata().getChildModCountString() : "Metadata not found", this.listWidth - 10), this.left + 3, var3 + 22, 13421772);
        }
    }
}
