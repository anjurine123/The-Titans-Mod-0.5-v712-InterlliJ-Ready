// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import net.minecraft.block.Block;
import net.minecraftforge.common.EnumPlantType;
import net.minecraft.theTitans.init.TitanBlocks;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.common.util.ForgeDirection;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.theTitans.TheTitans;
import net.minecraftforge.common.IPlantable;
import net.minecraft.item.Item;

public class ItemPleasantBladeSeed extends Item implements IPlantable
{
    public ItemPleasantBladeSeed() {
        this.setUnlocalizedName("pleasant_blade_seed");
        this.setTextureName(TheTitans.getTextures("pleasant_blade_seed"));
        this.setCreativeTab(TheTitans.titansTab);
    }
    
    public boolean onItemUse(final ItemStack p_77648_1_, final EntityPlayer p_77648_2_, final World p_77648_3_, final int p_77648_4_, final int p_77648_5_, final int p_77648_6_, final int p_77648_7_, final float p_77648_8_, final float p_77648_9_, final float p_77648_10_) {
        if (p_77648_7_ != 1) {
            return false;
        }
        if (!p_77648_2_.canPlayerEdit(p_77648_4_, p_77648_5_, p_77648_6_, p_77648_7_, p_77648_1_) || !p_77648_2_.canPlayerEdit(p_77648_4_, p_77648_5_ + 1, p_77648_6_, p_77648_7_, p_77648_1_)) {
            return false;
        }
        if (p_77648_3_.getBlock(p_77648_4_, p_77648_5_, p_77648_6_).canSustainPlant(p_77648_3_, p_77648_4_, p_77648_5_, p_77648_6_, ForgeDirection.UP, this) && p_77648_3_.isAirBlock(p_77648_4_, p_77648_5_ + 1, p_77648_6_)) {
            p_77648_3_.setBlock(p_77648_4_, p_77648_5_ + 1, p_77648_6_, TitanBlocks.pleasantBladeCrop, 0, 3);
            --p_77648_1_.stackSize;
            return true;
        }
        return false;
    }
    
    public EnumPlantType getPlantType(final IBlockAccess world, final int x, final int y, final int z) {
        return EnumPlantType.Crop;
    }
    
    public Block getPlant(final IBlockAccess world, final int x, final int y, final int z) {
        return TitanBlocks.pleasantBladeCrop;
    }
    
    public int getPlantMetadata(final IBlockAccess world, final int x, final int y, final int z) {
        return 0;
    }
}
