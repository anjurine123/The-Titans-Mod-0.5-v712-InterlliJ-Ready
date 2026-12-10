// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import net.mrbt0907.utils.Maths;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public class ItemPigIronArmor extends ItemNormalArmor
{
    private int ticks;
    
    public ItemPigIronArmor(final String materialName, final ArmorMaterial material, final int type) {
        super(materialName, material, type);
    }
    
    @Override
    public void onArmorTick(final World world, final EntityPlayer player, final ItemStack itemStack) {
        if (this.ticks >= 80 + player.getRNG().nextInt(1000)) {
            world.playSound(player.posX, player.posY, player.posZ, "mob.pig.say", 1.0f, Maths.random(0.8f, 1.2f), false);
            this.ticks = 0;
        }
        ++this.ticks;
    }
}
