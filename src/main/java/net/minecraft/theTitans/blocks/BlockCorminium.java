// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.blocks;

import net.minecraft.entity.player.EntityPlayer;
import java.util.List;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.world.World;
import net.minecraft.item.Item;
import java.util.Random;
import net.minecraft.entity.Entity;
import net.minecraft.world.IBlockAccess;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.block.material.Material;
import net.minecraft.block.Block;

public class BlockCorminium extends Block
{
    private boolean broke;
    
    public BlockCorminium(final Material materialIn, final String name) {
        super(materialIn);
        this.broke = false;
        this.setHarvestLevel("pickaxe", 2147483646);
        this.setBlockUnbreakable();
        this.setResistance(Float.MAX_VALUE);
        this.setCreativeTab(TheTitans.titanBlocksTab);
        this.setBlockName(name);
        this.setBlockTextureName(TheTitans.getTextures(name));
        this.setStepSound(BlockCorminium.soundTypeStone);
    }
    
    public boolean canEntityDestroy(final IBlockAccess world, final int x, final int y, final int z, final Entity entity) {
        return false;
    }
    
    public Item getItemDropped(final int p_149650_1_, final Random p_149650_2_, final int p_149650_3_) {
        return null;
    }
    
    public void breakBlock(final World world, final int x, final int y, final int z, final Block p_149749_5_, final int p_149749_6_) {
        if (!this.broke) {
            world.setBlock(x, y, z, p_149749_5_);
            final List<?> list = world.loadedEntityList;
            if (list != null && !list.isEmpty()) {
                for (Object o : list) {
                    if (o instanceof EntityItem) {
                        final EntityItem entity = (EntityItem) o;
                        if (entity.getEntityItem() != null && entity.getEntityItem().getItem() != null && entity.getEntityItem().getItem() == Item.getItemFromBlock(this)) {
                            entity.isDead = true;
                        }
                    }
                }
            }
        }
        else {
            this.broke = false;
        }
    }
    
    public void onBlockDestroyedByPlayer(final World p_149664_1_, final int p_149664_2_, final int p_149664_3_, final int p_149664_4_, final int p_149664_5_) {
        final EntityPlayer player = p_149664_1_.getClosestPlayer(p_149664_2_, p_149664_3_, p_149664_4_, 10.0);
        this.broke = player != null && player.capabilities.isCreativeMode;
    }
    
    public boolean canHarvestBlock(final EntityPlayer player, final int meta) {
        return false;
    }
}
