// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.common.events;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.theTitans.client.api.userInterface.GuiDialogueTip;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.theTitans.common.api.SoundHandler;
import net.minecraft.theTitans.items.ItemTitanArmor;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.theTitans.common.configs.TitanConfig;
import net.minecraft.theTitans.TheTitans;
import cpw.mods.fml.client.event.ConfigChangedEvent;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.common.gameevent.TickEvent;
import net.minecraft.client.Minecraft;

public class TickHandler
{
    private static Minecraft mc;
    private int clientTicks;
    private int serverTicks;
    
    public TickHandler(final Minecraft minecraft) {
        TickHandler.mc = minecraft;
    }

    @SubscribeEvent
    public void onServerTick(final TickEvent.ServerTickEvent event) {
        for (int i = 0; i < EventObject.instances.size(); ++i) {
            EventObject.instances.get(i).onUpdate(event.side);
        }
        if (EventData.deleteWorld != null) {
            EventData.queueDeleteWorld("thetitans.retry.b");
        }
        ++this.serverTicks;
    }

    @SubscribeEvent
    public void onWorldTick(final TickEvent.WorldTickEvent event) {
        for (int i = 0; i < GuiDialogueTip.instances.size(); ++i) {
            GuiDialogueTip.instances.get(i).handleEventTick();
        }
    }
    
    @SubscribeEvent
    public void onConfigurationChangedEvent(final ConfigChangedEvent.OnConfigChangedEvent event) {
        if (event.modID.equalsIgnoreCase(TheTitans.MODID)) {
            TheTitans.config.save();
            TitanConfig.load();
        }
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void onClientTick(final TickEvent.ClientTickEvent event) {
        for (int i = 0; i < EventObject.instances.size(); ++i) {
            EventObject.instances.get(i).onUpdate(event.side);
        }
        if (TickHandler.mc.theWorld != null && !TickHandler.mc.isGamePaused()) {
            for (final Object object : TickHandler.mc.theWorld.loadedEntityList) {
                if (object instanceof EntityLivingBase) {
                    final EntityLivingBase entity = (EntityLivingBase)object;
                    for (int j = 1; j < 5; ++j) {
                        if (entity.getEquipmentInSlot(j) != null && entity.getEquipmentInSlot(j).getItem() instanceof ItemTitanArmor) {
                            ((ItemTitanArmor)entity.getEquipmentInSlot(j).getItem()).onSoundTick(TickHandler.mc.theWorld, entity, entity.getEquipmentInSlot(j));
                            break;
                        }
                    }
                }
            }
        }
        if (!TickHandler.mc.isGamePaused()) {
            for (int i = 0; i < SoundHandler.sounds.size(); ++i) {
                SoundHandler.sounds.get(i).update();
                if (SoundHandler.sounds.get(i).isDonePlaying()) {
                    SoundHandler.sounds.remove(i);
                    --i;
                }
            }
        }
        if (!TickHandler.mc.isIntegratedServerRunning() && EventData.deleteWorld != null) {
            MinecraftForge.EVENT_BUS.post(new WorldEvent.Unload(EventData.deleteWorld));
        }
        ++this.clientTicks;
    }
}
