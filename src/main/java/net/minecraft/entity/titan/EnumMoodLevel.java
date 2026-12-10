package net.minecraft.entity.titan;


import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.MathHelper;

public enum EnumMoodLevel {
    HOSTILE(-10, -6, "Hostile", EnumChatFormatting.RED),
    UNFRIENDLY(-5, -2, "Unfriendly", EnumChatFormatting.GOLD),
    NEUTRAL(-1, 1, "Neutral", EnumChatFormatting.GRAY),
    FRIENDLY(2, 5, "Friendly", EnumChatFormatting.GREEN),
    ALLY(6, 10, "Ally", EnumChatFormatting.AQUA);

    public final int minValue;
    public final int maxValue;
    public final String displayName;
    public final EnumChatFormatting color;

    EnumMoodLevel(int min, int max, String name, EnumChatFormatting color) {
        this.minValue = min;
        this.maxValue = max;
        this.displayName = name;
        this.color = color;
    }

    public static EnumMoodLevel fromValue(int value) {
        value = MathHelper.clamp_int(value, -10, 10);
        for (EnumMoodLevel level : values()) {
            if (value >= level.minValue && value <= level.maxValue) {
                return level;
            }
        }
        return NEUTRAL;
    }
}