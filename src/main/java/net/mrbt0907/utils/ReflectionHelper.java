// 
// Decompiled by Procyon v0.6.0
// 

package net.mrbt0907.utils;

import java.lang.reflect.Modifier;
import java.lang.reflect.Field;
import cpw.mods.fml.common.ObfuscationReflectionHelper;

public class ReflectionHelper
{
    private final DebugExtender debugger;
    
    public ReflectionHelper(final DebugExtender debugger) {
        this.debugger = debugger;
    }
    
    public <T, E> void setAlt(final Class<? extends T> classToAccess, final T instance, final E value, final String... fieldNames) {
        final Field field = cpw.mods.fml.relauncher.ReflectionHelper.findField(classToAccess, ObfuscationReflectionHelper.remapFieldNames(classToAccess.getName(), fieldNames));
        try {
            final Field modifiersField = Field.class.getDeclaredField("modifiers");
            modifiersField.setAccessible(true);
            modifiersField.setInt(field, field.getModifiers() & 0xFFFFFFEF);
            field.set(instance, value);
        }
        catch (final Exception e) {
            this.debugger.error("Failed to set field", e);
        }
    }
    
    public <T, E> void set(final Class<T> classToAccess, final T instance, final E value, final String... fieldNames) {
        final Field field = cpw.mods.fml.relauncher.ReflectionHelper.findField(classToAccess, ObfuscationReflectionHelper.remapFieldNames(classToAccess.getName(), fieldNames));
        try {
            final Field modifiersField = Field.class.getDeclaredField("modifiers");
            modifiersField.setAccessible(true);
            modifiersField.setInt(field, field.getModifiers() & 0xFFFFFFEF);
            field.set(instance, value);
        }
        catch (final Exception e) {
            this.debugger.error("Failed to set field", e);
        }
    }
    
    public <T> Object get(final Class<? super T> classToAccess, final T instance, final String... fieldNames) {
        final Field field = cpw.mods.fml.relauncher.ReflectionHelper.findField(classToAccess, ObfuscationReflectionHelper.remapFieldNames(classToAccess.getName(), fieldNames));
        try {
            final Field modifiersField = Field.class.getDeclaredField("modifiers");
            modifiersField.setAccessible(true);
            modifiersField.setInt(field, field.getModifiers() & 0xFFFFFFEF);
            return field.get(instance);
        }
        catch (final Exception e) {
            this.debugger.error("Failed to get field", e);
            return null;
        }
    }
    
    public <T> void view(final String... classes) {
        for (String aClass : classes) {
            try {
                final Class<? extends T> clazz = (Class<? extends T>) Class.forName(aClass);
                final Field[] fields = clazz.getDeclaredFields();
                for (Field field : fields) {
                    try {
                        this.debugger.debug("Found variable: [ " + Modifier.toString(field.getModifiers()) + " " + field.getType().getSimpleName() + " " + field.getName() + "; ]");
                    } catch (final Exception e) {
                        this.debugger.error("Cannot show variable", e);
                    }
                }
            } catch (final Exception e2) {
                this.debugger.error("Failed to find class file", e2);
            }
        }
    }
}
