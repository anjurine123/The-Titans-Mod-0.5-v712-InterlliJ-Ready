// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.blocks;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.material.MapColor;

public class BlockTitanusBlock extends BlockNormalCompressed
{
    public static final SoundType soundTypeVoid;
    
    public BlockTitanusBlock(final String name) {
        super(MapColor.grassColor, name);
        this.setHarvestLevel("pickaxe", 13);
        this.setHardness(2400.0f);
        this.setResistance(1.8E7f);
        this.setStepSound(BlockTitanusBlock.soundTypeVoid);
    }
    
    public boolean canEntityDestroy(final IBlockAccess world, final int x, final int y, final int z, final Entity entity) {
        return false;
    }
    
    public int tickRate(final World p_149738_1_) {
        return 30;
    }
    
    public void updateTick(final World p_149674_1_, final int p_149674_2_, final int p_149674_3_, final int p_149674_4_, final Random p_149674_5_) {
        if (this.getItemDropped(0, p_149674_5_, 0) != null) {
            this.randomDisplayTick(p_149674_1_, p_149674_2_, p_149674_3_, p_149674_4_, p_149674_5_);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void randomDisplayTick(final World p_149734_1_, final int p_149734_2_, final int p_149734_3_, final int p_149734_4_, final Random p_149734_5_) {
        p_149734_1_.playSound(p_149734_2_ + 0.5f, p_149734_3_ + 0.5f, p_149734_4_ + 0.5f, "thetitans:harcadiumHum", 2.0f, 0.8f, false);
    }
    
    static {
        soundTypeVoid = new SoundType("stone", 10.0f, 0.5f);
    }
}
