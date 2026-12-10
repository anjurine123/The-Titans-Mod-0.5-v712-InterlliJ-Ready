// 
// Decompiled by Procyon v0.6.0
// 

package net.mrbt0907.utils;

import net.minecraft.util.StatCollector;

public class Utils
{
    public static String translateMult(final String key, final int amount, final Object... values) {
        if (amount > 1) {
            final int index = Maths.random(1, amount);
            if (index > 1) {
                translate(key + "." + index, values);
            }
        }
        return translate(key, values);
    }
    
    public static String translate(final String key, final Object... values) {
        return StatCollector.translateToLocalFormatted(key, values);
    }
}
