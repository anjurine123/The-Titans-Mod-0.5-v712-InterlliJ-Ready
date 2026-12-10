// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.common.api;

import java.util.ArrayList;

import net.minecraft.world.World;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import java.util.List;

public class SoundHandler
{
    public static List<SoundMoving> sounds;
    
    @SideOnly(Side.CLIENT)
    public static void playSoundAttatched(final Entity entity, final String name, final float volume, final float pitch, final int soundLength) {
        final Minecraft mc = Minecraft.getMinecraft();
        final SoundMoving sound = new SoundMoving(entity, name, volume, pitch, soundLength);
        mc.getSoundHandler().playSound(sound);
        SoundHandler.sounds.add(sound);
    }
    
    public static void onEntityPlay(final String name, final World world, final Entity entityName, final float volume, final float pitch) {
        world.playSoundAtEntity(entityName, "thetitans:" + name, volume, pitch);
    }
    
    static {
        SoundHandler.sounds = new ArrayList<>();
    }
}
