// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.item.Item;

public class ItemSpawnEggTitans extends Item
{
    public final String monstername;
    
    public ItemSpawnEggTitans(final String unlocalizedName, final String mobname) {
        this.monstername = mobname;
        this.maxStackSize = 64;
        this.setTextureName(TheTitans.getTextures(unlocalizedName));
        this.setUnlocalizedName(unlocalizedName);
        this.setCreativeTab(TheTitans.titanSpawnEggsTab);
    }
    
    public boolean onItemUse(final ItemStack par1ItemStack, final EntityPlayer par2EntityPlayer, final World par3World, final int par4, final int par5, final int par6, final int par7, final float par8, final float par9, final float par10) {
        if (par3World.isRemote) {
            return true;
        }
        final Entity ent = spawn_something(this.monstername, par3World, par4 + 0.5, par5 + 1.01, par6 + 0.5);
        if (ent != null && ent instanceof EntityLiving && par1ItemStack.hasDisplayName()) {
            ((EntityLiving)ent).setCustomNameTag(par1ItemStack.getDisplayName());
        }
        if (!par2EntityPlayer.capabilities.isCreativeMode) {
            --par1ItemStack.stackSize;
        }
        return true;
    }
    
    public static Entity spawn_something(final String id, final World world, final double d0, final double d1, final double d2) {
        return spawnCreature(world, "thetitans." + id, d0, d1, d2);
    }
    
    public static Entity spawnCreature(final World par0World, final String name, final double par2, final double par4, final double par6) {
        final Entity var8 = EntityList.createEntityByName(name, par0World);
        if (var8 != null) {
            var8.setLocationAndAngles(par2, par4, par6, par0World.rand.nextFloat() * 360.0f, 0.0f);
            par0World.spawnEntityInWorld(var8);
            ((EntityLiving)var8).onSpawnWithEgg(null);
            ((EntityLiving)var8).playLivingSound();
        }
        return var8;
    }
}
