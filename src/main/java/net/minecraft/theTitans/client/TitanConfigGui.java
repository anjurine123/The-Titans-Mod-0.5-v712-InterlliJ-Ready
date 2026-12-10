// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.client;

import net.minecraftforge.common.config.ConfigElement;
import net.minecraft.theTitans.TheTitans;
import net.minecraftforge.common.config.ConfigCategory;
import java.util.ArrayList;
import cpw.mods.fml.client.config.IConfigElement;
import net.minecraft.client.resources.I18n;
import cpw.mods.fml.client.config.GuiConfig;
import com.google.common.collect.ImmutableSet;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.Gui;
import java.util.List;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.Minecraft;
import java.util.Set;
import cpw.mods.fml.client.IModGuiFactory;

public class TitanConfigGui implements IModGuiFactory
{
    private static String id;
    private static final Set<RuntimeOptionCategoryElement> fmlCategories;
    
    public void initialize(final Minecraft minecraftInstance) {
    }
    
    public Class<? extends GuiScreen> mainConfigGuiClass() {
        return TitanGui.class;
    }
    
    public Set<RuntimeOptionCategoryElement> runtimeGuiCategories() {
        return TitanConfigGui.fmlCategories;
    }
    
    public RuntimeOptionGuiHandler getHandlerFor(final RuntimeOptionCategoryElement element) {
        return new RuntimeOptionGuiHandler() {
            public void paint(final int x, final int y, final int w, final int h) {
            }
            
            public void close() {
            }
            
            public void addWidgets(final List<Gui> widgets, final int x, final int y, final int w, final int h) {
                widgets.add(new GuiButton(100, x + 10, y + 10, "HELLO"));
            }
            
            public void actionCallback(final int actionId) {
            }
        };
    }
    
    static {
        TitanConfigGui.id = "thetitans.config.";
        fmlCategories = (Set)ImmutableSet.of((Object)new RuntimeOptionCategoryElement("HELP", "FML"));
    }
    
    protected static class TitanGui extends GuiConfig
    {
        public TitanGui(final GuiScreen parent) {
            super(parent, getConfigElements(), TheTitans.MODID, false, false, I18n.format(TitanConfigGui.id + "title", new Object[0]));
        }
        
        private static List<IConfigElement> getConfigElements() {
            final List<IConfigElement> config = new ArrayList<>();
            final List<ConfigCategory> categories = new ArrayList<>();
            categories.add(TheTitans.config.getCategory("general"));
            categories.add(TheTitans.config.getCategory("client"));
            categories.add(TheTitans.config.getCategory("core"));
            categories.add(TheTitans.config.getCategory("blocks"));
            categories.add(TheTitans.config.getCategory("items"));
            categories.add(TheTitans.config.getCategory("mobs"));
            categories.add(TheTitans.config.getCategory("misc"));
            for (ConfigCategory category : categories) {
                if (category.getName().equals("general")) {
                    config.addAll(new ConfigElement((ConfigCategory) category).getChildElements());
                } else {
                    config.add((IConfigElement) new ConfigElement((ConfigCategory) category));
                }
            }
            return config;
        }
    }
}
