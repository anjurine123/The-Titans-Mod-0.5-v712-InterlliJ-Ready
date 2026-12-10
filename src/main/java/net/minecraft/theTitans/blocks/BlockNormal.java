// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.blocks;

import net.minecraft.util.MathHelper;
import net.minecraft.world.IBlockAccess;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.block.material.Material;
import java.util.Random;
import net.minecraft.item.Item;
import net.minecraft.theTitans.common.api.interfaces.IBurnable;
import net.minecraft.theTitans.common.api.interfaces.IReloadable;
import net.minecraft.block.Block;

public class BlockNormal extends Block implements IReloadable, IBurnable
{
    private Item item;
    private int amount;
    private final int[] experience;
    private int burnTime;
    private final Random rand;
    
    public BlockNormal(final String name, final int harvestLevel, final float hardness, final float resistance) {
        super(Material.rock);
        this.amount = 1;
        this.experience = new int[2];
        this.rand = new Random();
        this.setHarvestLevel("pickaxe", harvestLevel);
        this.setCreativeTab(TheTitans.titanBlocksTab);
        this.setBlockName(name);
        this.setBlockTextureName(TheTitans.getTextures(name));
        this.setStepSound(BlockNormal.soundTypePiston);
        this.setHardness(hardness);
        this.setResistance(resistance);
    }
    
    public int quantityDropped(final Random p_149745_1_) {
        return this.amount;
    }
    
    public void setAmountDrop(final int amount) {
        this.amount = amount;
    }
    
    public int getExpDrop(final IBlockAccess p_149690_1_, final int p_149690_5_, final int p_149690_7_) {
        return (this.experience[0] + this.experience[1] == 0) ? 0 : MathHelper.getRandomIntegerInRange(this.rand, this.experience[0], this.experience[1]);
    }
    
    public void setExpDrop(final int experience) {
        this.setExpDrop(0, experience);
    }
    
    public void setExpDrop(final int expMin, final int expMax) {
        this.experience[0] = expMin;
        this.experience[1] = expMax;
    }
    
    public Item getItemDropped(final int p_149650_1_, final Random p_149650_2_, final int p_149650_3_) {
        return (this.item == null) ? super.getItemDropped(p_149650_1_, p_149650_2_, p_149650_3_) : this.item;
    }
    
    public void setItemDropped(final Item item) {
        this.item = item;
    }
    
    public void refreshTextures() {
        this.setBlockTextureName(TheTitans.getTextures(this.getUnlocalizedName().substring(5)));
    }
    
    public void setBurnTime(final int burnTime) {
        this.burnTime = burnTime;
    }
    
    public int getBurnTime() {
        return this.burnTime;
    }
}
