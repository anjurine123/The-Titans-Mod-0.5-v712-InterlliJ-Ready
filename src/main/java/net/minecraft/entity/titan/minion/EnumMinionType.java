// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.titan.minion;

import net.minecraft.client.resources.I18n;

public enum EnumMinionType
{
    LOYALIST(0, "loyalist"), 
    PRIEST(1, "priest"), 
    ZEALOT(2, "zealot"), 
    BISHOP(3, "bishop"), 
    GUARDIAN(4, "guardian"), 
    TEMPLAR(5, "templar"), 
    ARBITRATOR(6, "arbitrator"), 
    GRANDMASTER(7, "grandmaster"), 
    LORD(8, "lord"), 
    SPECIAL(9, ""), 
    DEMITITAN(10, "");
    
    private final int id;
    private final String localizationKey;
    
    EnumMinionType(final int id, final String localizationKey) {
        this.id = id;
        this.localizationKey = localizationKey;
    }
    
    public int getID() {
        return this.id;
    }
    
    public String getKey() {
        return this.localizationKey;
    }
    
    public String getName() {
        return I18n.format(this.localizationKey, new Object[0]);
    }
    
    public String getName(final int localizationKeySuffix) {
        if (localizationKeySuffix != 0) {
            return I18n.format(this.localizationKey + "." + localizationKeySuffix, new Object[0]);
        }
        return I18n.format(this.localizationKey, new Object[0]);
    }
}
