// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import net.minecraft.theTitans.init.TitansAchievments;
import net.minecraft.entity.projectile.EntityHarcadiumArrow;
import net.minecraft.theTitans.init.TitanItems;

public class ItemVoidBow extends ItemTitanBow
{
    public ItemVoidBow(final String materialName, final ToolMaterial material) {
        super(materialName, material, TitanItems.voidArrow, EntityHarcadiumArrow.class, 3.0f, new String[0]);
        this.setAchievement(TitansAchievments.voidBow);
    }
    
    @Override
    public int getMaxItemUseDuration() {
        return 5;
    }
    
    public int getItemEnchantability() {
        return 30;
    }
    
    @Override
    protected float getDamage() {
        return 2.0E8f;
    }
}
