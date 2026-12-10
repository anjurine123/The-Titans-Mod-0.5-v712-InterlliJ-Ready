// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import net.minecraft.entity.projectile.EntityHarcadiumArrow;
import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.theTitans.init.TitansAchievments;

public class ItemWithreniumBow extends ItemTitanBow
{
    public ItemWithreniumBow(final String materialName, final ToolMaterial material) {
        super(materialName, material, TitanItems.withreniumArrow, EntityHarcadiumArrow.class, 2.5f, new String[0]);
        this.setAchievement(TitansAchievments.withireniumBow);
    }
    
    @Override
    public int getMaxItemUseDuration() {
        return 7;
    }
    
    public int getItemEnchantability() {
        return 30;
    }
    
    @Override
    protected float getDamage() {
        return 1.5E7f;
    }
}
