// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import net.minecraft.theTitans.init.TitansAchievments;
import net.minecraft.entity.projectile.EntityHarcadiumArrow;
import net.minecraft.theTitans.init.TitanItems;

public class ItemHarcadiumBow extends ItemTitanBow
{
    public ItemHarcadiumBow(final String materialName, final ToolMaterial material) {
        super(materialName, material, TitanItems.harcadiumArrow, EntityHarcadiumArrow.class, 2.0f, new String[0]);
        this.setAchievement(TitansAchievments.harcadiumBow);
    }
    
    @Override
    public int getMaxItemUseDuration() {
        return 10;
    }
    
    public int getItemEnchantability() {
        return 30;
    }
    
    @Override
    protected float getDamage() {
        return 1.0E6f;
    }
}
