// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.entity.deity;

import net.minecraft.entity.god.EnumGodStatus;
import net.minecraft.world.World;

public class EntityGod extends EntityDeity
{
    public EntityGod(final World p_i1602_1_) {
        super(p_i1602_1_);
    }
    
    @Override
    public boolean shouldCrush() {
        return false;
    }
    
    @Override
    public EnumDeityType getDeityType() {
        return EnumDeityType.God;
    }
    
    @Override
    public EnumGodStatus getGodStatus() {
        return EnumGodStatus.LESSER;
    }
}
