// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.blocks;

import java.util.ArrayList;

import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.world.IBlockAccess;
import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.item.Item;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.block.BlockCrops;

public class BlockPleasantBladeCrop extends BlockCrops
{
    public BlockPleasantBladeCrop() {
        this.setBlockBounds(0.375f, 0.0f, 0.375f, 0.625f, 1.0f, 0.625f);
        this.setBlockName("pleasant_blade");
        this.setBlockTextureName(TheTitans.getTextures("pleasant_blade"));
    }
    
    protected Item func_149866_i() {
        return TitanItems.pleasantBladeSeed;
    }
    
    protected Item func_149865_P() {
        return TitanItems.pleasantBladeFlower;
    }
    
    public int getRenderType() {
        return 1;
    }
    
    public void setBlockBoundsBasedOnState(final IBlockAccess p_149719_1_, final int p_149719_2_, final int p_149719_3_, final int p_149719_4_) {
        final int l = p_149719_1_.getBlockMetadata(p_149719_2_, p_149719_3_, p_149719_4_);
        switch (l) {
            case 0: {
                this.setBlockBounds(0.375f, 0.0f, 0.375f, 0.625f, 0.125f, 0.625f);
                break;
            }
            case 1: {
                this.setBlockBounds(0.375f, 0.0f, 0.375f, 0.625f, 0.3125f, 0.625f);
                break;
            }
            case 2: {
                this.setBlockBounds(0.375f, 0.0f, 0.375f, 0.625f, 0.5f, 0.625f);
                break;
            }
            case 3: {
                this.setBlockBounds(0.375f, 0.0f, 0.375f, 0.625f, 0.75f, 0.625f);
                break;
            }
            case 4: {
                this.setBlockBounds(0.375f, 0.0f, 0.375f, 0.625f, 0.825f, 0.625f);
                break;
            }
            case 5: {
                this.setBlockBounds(0.375f, 0.0f, 0.375f, 0.625f, 0.875f, 0.625f);
                break;
            }
            default: {
                this.setBlockBounds(0.375f, 0.0f, 0.375f, 0.625f, 1.0f, 0.625f);
                break;
            }
        }
    }
    
    public void updateTick(final World p_149674_1_, final int p_149674_2_, final int p_149674_3_, final int p_149674_4_, final Random p_149674_5_) {
        int l = p_149674_1_.getBlockMetadata(p_149674_2_, p_149674_3_, p_149674_4_);
        if (l >= 7 && p_149674_1_.getBlockLightValue(p_149674_2_, p_149674_3_ + 1, p_149674_4_) <= 7) {
            --l;
            p_149674_1_.setBlockMetadataWithNotify(p_149674_2_, p_149674_3_, p_149674_4_, l, 3);
            this.checkAndDropBlock(p_149674_1_, p_149674_2_, p_149674_3_, p_149674_4_);
        }
        else {
            super.updateTick(p_149674_1_, p_149674_2_, p_149674_3_, p_149674_4_, p_149674_5_);
        }
    }
    
    public boolean onBlockActivated(final World p_149727_1_, final int p_149727_2_, final int p_149727_3_, final int p_149727_4_, final EntityPlayer p_149727_5_, final int p_149727_6_, final float p_149727_7_, final float p_149727_8_, final float p_149727_9_) {
        this.func_150036_b(p_149727_1_, p_149727_2_, p_149727_3_, p_149727_4_, p_149727_5_);
        return super.onBlockActivated(p_149727_1_, p_149727_2_, p_149727_3_, p_149727_4_, p_149727_5_, p_149727_6_, p_149727_7_, p_149727_8_, p_149727_9_);
    }
    
    public void onBlockClicked(final World p_149699_1_, final int p_149699_2_, final int p_149699_3_, final int p_149699_4_, final EntityPlayer p_149699_5_) {
        this.func_150036_b(p_149699_1_, p_149699_2_, p_149699_3_, p_149699_4_, p_149699_5_);
        super.onBlockClicked(p_149699_1_, p_149699_2_, p_149699_3_, p_149699_4_, p_149699_5_);
    }
    
    private void func_150036_b(final World p_150036_1_, final int p_150036_2_, final int p_150036_3_, final int p_150036_4_, final EntityPlayer p_150036_5_) {
        final int l = p_150036_1_.getBlockMetadata(p_150036_2_, p_150036_3_, p_150036_4_);
        if (l >= 7) {
            p_150036_5_.swingItem();
            if (!p_150036_1_.isRemote) {
                final EntityItem entityitem = new EntityItem(p_150036_1_, p_150036_5_.posX, p_150036_5_.posY + 1.0, p_150036_5_.posZ, new ItemStack(this.func_149865_P()));
                p_150036_1_.spawnEntityInWorld(entityitem);
                p_150036_1_.setBlockMetadataWithNotify(p_150036_2_, p_150036_3_, p_150036_4_, 6, 2);
            }
        }
    }
    
    public ArrayList<ItemStack> getDrops(final World world, final int x, final int y, final int z, final int metadata, final int fortune) {
        final ArrayList<ItemStack> ret = super.getDrops(world, x, y, z, metadata, fortune);
        if (metadata >= 6) {
            for (int i = 0; i < 1 + world.rand.nextInt(3) + fortune; ++i) {
                ret.add(new ItemStack(TitanItems.pleasantBladeLeaf, 1, 0));
            }
        }
        if (metadata >= 7) {
            for (int i = 0; i < 1 + world.rand.nextInt(3) + fortune; ++i) {
                ret.add(new ItemStack(TitanItems.pleasantBladeSeed, 1, 0));
            }
        }
        return ret;
    }
}
