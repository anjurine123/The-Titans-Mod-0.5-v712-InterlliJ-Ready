// 
// Decompiled by Procyon v0.6.0
// 

package net.mrbt0907.util;

import net.minecraft.util.IChatComponent;
import net.minecraft.util.ChatComponentTranslation;
import java.lang.reflect.Modifier;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.theTitans.TheTitans;
import java.lang.reflect.Field;
import cpw.mods.fml.relauncher.ReflectionHelper;
import cpw.mods.fml.common.ObfuscationReflectionHelper;

public class PrivateHelper
{
    public static <T, E> void set(final Class<? super T> classToAccess, final T instance, final E value, final String... fieldNames) {
        final Field field = ReflectionHelper.findField(classToAccess, ObfuscationReflectionHelper.remapFieldNames(classToAccess.getName(), fieldNames));
        try {
            final Field modifiersField = Field.class.getDeclaredField("modifiers");
            modifiersField.setAccessible(true);
            modifiersField.setInt(field, field.getModifiers() & 0xFFFFFFEF);
            field.set(instance, value);
        }
        catch (final Exception e) {
            TheTitans.error("Failed to set field", e);
        }
    }
    
    public static <T> Object get(final Class<? super T> classToAccess, final T instance, final String... fieldNames) {
        final Field field = ReflectionHelper.findField(classToAccess, ObfuscationReflectionHelper.remapFieldNames(classToAccess.getName(), fieldNames));
        try {
            final Field modifiersField = Field.class.getDeclaredField("modifiers");
            modifiersField.setAccessible(true);
            modifiersField.setInt(field, field.getModifiers() & 0xFFFFFFEF);
            return field.get(instance);
        }
        catch (final Exception e) {
            TheTitans.error("Failed to get field", e);
            return null;
        }
    }
    
    public static <T> void view(final EntityPlayerMP player, final String... classes) {
        int index = 0;
        for (String aClass : classes) {
            try {
                final Class<? extends T> clazz = (Class<? extends T>) Class.forName(aClass);
                final Field[] fields = clazz.getDeclaredFields();
                for (Field field : fields) {
                    try {
                        if (player != null) {
                            player.addChatMessage((IChatComponent) new ChatComponentTranslation("command.thetitans.debugger.view.success", new Object[]{EnumChatFormatting.GOLD + Modifier.toString(field.getModifiers()) + " " + EnumChatFormatting.AQUA + field.getType().getSimpleName() + " " + EnumChatFormatting.BOLD + EnumChatFormatting.YELLOW + field.getName()}));
                        }
                        TheTitans.debug("Found variable: [ " + Modifier.toString(field.getModifiers()) + " " + field.getType().getSimpleName() + " " + field.getName() + "; ]");
                        ++index;
                    } catch (final Exception e) {
                        TheTitans.error("Cannot show variable", e);
                    }
                }
            } catch (final Exception e2) {
                TheTitans.error("Failed to find class file", e2);
            }
        }
        if (index < 1 && player != null) {
            player.addChatMessage(new ChatComponentTranslation("command.thetitans.debugger.view.failed", new Object[0]));
        }
    }
}
