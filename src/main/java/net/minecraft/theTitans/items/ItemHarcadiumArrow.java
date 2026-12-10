// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import net.minecraft.theTitans.init.TitansAchievments;
import net.minecraft.theTitans.TheTitans;

public class ItemHarcadiumArrow extends ItemBase
{
    public ItemHarcadiumArrow(final String materialName) {
        super(materialName + "_arrow");
        this.setCreativeTab(TheTitans.titanWeaponsTab);
        this.setAchievement(TitansAchievments.harcadiumArrows);
    }
}
