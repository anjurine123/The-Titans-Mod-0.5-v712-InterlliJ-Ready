// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import net.minecraft.entity.Entity;
import net.minecraft.entity.misc.EntityChaff;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public class ItemChaff extends ItemBase
{
    public ItemChaff() {
        super("chaff");
        this.maxStackSize = 24;
    }
    
    public boolean onItemUse(final ItemStack stack, final EntityPlayer playerIn, final World worldIn, final int p_77648_4_, final int p_77648_5_, final int p_77648_6_, final int p_77648_7_, final float p_77648_8_, final float p_77648_9_, final float p_77648_10_) {
        final EntityChaff entity1 = new EntityChaff(worldIn);
        final EntityChaff entity2 = new EntityChaff(worldIn);
        if (!worldIn.isRemote) {
            entity1.setLocationAndAngles(playerIn.posX + 6.0, playerIn.posY + 3.0, playerIn.posZ + 6.0, 0.0f, 0.0f);
            entity2.setLocationAndAngles(playerIn.posX - 6.0, playerIn.posY + 3.0, playerIn.posZ - 6.0, 0.0f, 0.0f);
            worldIn.spawnEntityInWorld(entity1);
            worldIn.spawnEntityInWorld(entity2);
        }
        if (!playerIn.capabilities.isCreativeMode) {
            --stack.stackSize;
        }
        return true;
    }
}
