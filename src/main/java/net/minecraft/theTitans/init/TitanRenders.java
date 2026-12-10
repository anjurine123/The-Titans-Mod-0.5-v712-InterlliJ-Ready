// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.init;

import cpw.mods.fml.client.registry.RenderingRegistry;
import net.minecraft.theTitans.client.render.blocks.RenderBlockOre;
import net.minecraft.theTitans.client.render.shader.ScreenEffects;
import net.minecraftforge.common.MinecraftForge;

import java.io.IOException;

public class TitanRenders
{
    private static final ScreenEffects renderer = new ScreenEffects();
    public static final int RENDERBLOCKOREID;
    
    public static void init() {
        try {
            renderer.init();
            MinecraftForge.EVENT_BUS.register(renderer);
        } catch (IOException e) {
            e.printStackTrace();
        }
        RenderingRegistry.registerBlockHandler(TitanRenders.RENDERBLOCKOREID, new RenderBlockOre());
    }
    
    static {
        RENDERBLOCKOREID = RenderingRegistry.getNextAvailableRenderId();
    }
}
