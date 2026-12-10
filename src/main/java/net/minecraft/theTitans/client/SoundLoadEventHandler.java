package net.minecraft.theTitans.client;

import java.lang.reflect.Field;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.client.audio.SoundManager;
import net.minecraftforge.client.event.sound.SoundLoadEvent;
import net.minecraftforge.common.MinecraftForge;

@SideOnly(Side.CLIENT)
public final class SoundLoadEventHandler
{
    private static final Logger LOGGER = LogManager.getLogger("TheTitans");
    private static final long MAX_WAIT_MS = 45000L;
    private static final long SETTLE_MS = 150L;

    private static boolean fieldChecked;
    private static Field loadedField;
    private static boolean registered;

    private SoundLoadEventHandler() {}

    public static void register()
    {
        if (registered)
        {
            return;
        }
        registered = true;
        MinecraftForge.EVENT_BUS.register(new SoundLoadEventHandler());
    }

    @SubscribeEvent
    public void onSoundLoad(SoundLoadEvent event)
    {
        if (event == null || event.manager == null)
        {
            return;
        }

        Field field = getLoadedField();

        if (field == null || isLoaded(field, event.manager))
        {
            return;
        }

        long start = System.currentTimeMillis();
        long deadline = start + MAX_WAIT_MS;

        while (System.currentTimeMillis() < deadline)
        {
            if (isLoaded(field, event.manager))
            {
                sleep(SETTLE_MS);
                long elapsed = System.currentTimeMillis() - start;

                if (elapsed > 1000L)
                {
                    LOGGER.info("[TheTitans] Waited " + elapsed + " ms for the sound engine to finish loading");
                }
                return;
            }

            if (!sleep(10L))
            {
                return;
            }
        }

        LOGGER.warn("[TheTitans] Sound engine did not finish loading within " + MAX_WAIT_MS + " ms, continuing");
    }

    private static boolean isLoaded(Field field, SoundManager manager)
    {
        try
        {
            return field.getBoolean(manager);
        }
        catch (Throwable throwable)
        {
            return false;
        }
    }

    private static boolean sleep(long millis)
    {
        try
        {
            Thread.sleep(millis);
            return true;
        }
        catch (InterruptedException interrupted)
        {
            Thread.currentThread().interrupt();
            return false;
        }
    }

    private static Field getLoadedField()
    {
        if (!fieldChecked)
        {
            fieldChecked = true;
            String[] names = new String[] { "loaded", "field_148617_f" };

            for (int i = 0; i < names.length && loadedField == null; ++i)
            {
                try
                {
                    Field field = SoundManager.class.getDeclaredField(names[i]);
                    field.setAccessible(true);
                    loadedField = field;
                }
                catch (Throwable ignored)
                {
                }
            }

            if (loadedField == null)
            {
                LOGGER.warn("[TheTitans] Could not find SoundManager.loaded; sound reload serialization disabled");
            }
        }
        return loadedField;
    }
}
