// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.common.api;

import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.Entity;
import java.util.Comparator;

public class TargetingSorter implements Comparator<Object>
{
    private final Entity theEntity;
    
    public TargetingSorter(final Entity par2Entity) {
        this.theEntity = par2Entity;
    }
    
    public int compareDistanceSq(final Entity par1Entity, final Entity par2Entity) {
        double weight = 0.0;
        double var3 = this.theEntity.getDistanceSqToEntity(par1Entity);
        if (par1Entity instanceof EntityCreeper) {
            var3 /= 2.0;
        }
        weight = par1Entity.height * par1Entity.width;
        if (weight > 1.0) {
            var3 /= weight;
        }
        double var4 = this.theEntity.getDistanceSqToEntity(par2Entity);
        if (par2Entity instanceof EntityCreeper) {
            var4 /= 2.0;
        }
        weight = par2Entity.height * par2Entity.width;
        if (weight > 1.0) {
            var4 /= weight;
        }
        return Double.compare(var3, var4);
    }
    
    @Override
    public int compare(final Object par1Obj, final Object par2Obj) {
        return this.compareDistanceSq((Entity)par1Obj, (Entity)par2Obj);
    }
}
