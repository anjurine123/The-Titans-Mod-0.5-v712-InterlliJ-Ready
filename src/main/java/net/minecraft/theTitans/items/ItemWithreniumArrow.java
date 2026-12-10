// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import net.minecraft.theTitans.TheTitans;
import net.minecraft.theTitans.init.TitansAchievments;

public class ItemWithreniumArrow extends ItemBase
{
    public ItemWithreniumArrow(final String materialName) {
        super(materialName + "_arrow");
        this.setCreativeTab(TheTitans.titanWeaponsTab);
        this.setAchievement(TitansAchievments.withireniumArrow);
    }
}
