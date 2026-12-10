// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.blocks;

import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.theTitans.common.events.EventData;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.MathHelper;
import net.minecraft.world.IBlockAccess;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.theTitans.init.TitanRenders;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.util.StatCollector;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.init.Blocks;
import java.util.Random;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import net.minecraft.util.IIcon;
import net.minecraft.theTitans.common.api.interfaces.IReloadable;
import net.minecraft.block.BlockOre;

public class BlockNormalOre extends BlockOre implements IReloadable
{
    private final boolean greaterOre;
    protected IIcon ore;
    protected final String materialName;
    protected String oreName;
    public final Block baseBlock;
    private Item item;
    private int amount;
    private final int[] experience;
    public boolean renderItem;
    private final Random rand;
    
    public BlockNormalOre(final String name, final int harvestLevel, final float hardness, final float resistance) {
        this(null, name, harvestLevel, hardness, resistance);
    }
    
    public BlockNormalOre(final Block base, final String name, final int harvestLevel, final float hardness, final float resistance) {
        this.amount = 1;
        this.experience = new int[2];
        this.rand = new Random();
        String textureName = "stone";
        String unlocalizedName = name + "_ore";
        if (base != null && !base.equals(Blocks.stone)) {
            this.baseBlock = base;
            textureName = (String)TheTitans.reflect.get(Block.class, this.baseBlock, "textureName", "field_149768_d");
            unlocalizedName = unlocalizedName + "." + this.baseBlock.getUnlocalizedName().substring(5);
        }
        else {
            this.baseBlock = Blocks.stone;
        }
        this.setHarvestLevel("pickaxe", Math.max(harvestLevel, this.baseBlock.getHarvestLevel(0)));
        this.setHardness(Math.max(hardness, (float)TheTitans.reflect.get(Block.class, this.baseBlock, "blockHardness", "field_149782_v")));
        this.setResistance(Math.max(resistance, (float)TheTitans.reflect.get(Block.class, this.baseBlock, "blockResistance", "field_149781_w")));
        this.materialName = name;
        this.setBlockTextureName(textureName, TheTitans.getTextures(name));
        this.setCreativeTab(TheTitans.titanBlocksTab);
        this.setBlockName(unlocalizedName);
        this.setStepSound(BlockNormalOre.soundTypePiston);
        this.greaterOre = (harvestLevel >= 8);
    }
    
    public String getLocalizedName() {
        return StatCollector.translateToLocal("tile." + this.materialName + ".name");
    }
    
    public Block setBlockTextureName(final String base) {
        this.setBlockTextureName(base, null);
        return this;
    }
    
    public Block setBlockTextureName(final String base, final String ore) {
        this.textureName = base;
        this.oreName = ore;
        return this;
    }
    
    public IIcon getTexture(final int index) {
        switch (index) {
            case 1: {
                return this.ore;
            }
            default: {
                return this.blockIcon;
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public int getRenderBlockPass() {
        return this.renderItem ? 1 : 0;
    }
    
    public boolean renderAsNormalBlock() {
        return false;
    }
    
    public int getRenderType() {
        return TitanRenders.RENDERBLOCKOREID;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerBlockIcons(final IIconRegister p_149651_1_) {
        this.blockIcon = p_149651_1_.registerIcon(this.textureName);
        this.ore = p_149651_1_.registerIcon(this.oreName);
    }
    
    public int quantityDropped(final Random p_149745_1_) {
        return this.amount;
    }
    
    public BlockNormalOre setAmountDrop(final int amount) {
        this.amount = amount;
        return this;
    }
    
    public int getExpDrop(final IBlockAccess p_149690_1_, final int p_149690_5_, final int p_149690_7_) {
        return (this.experience[0] + this.experience[1] == 0) ? 0 : MathHelper.getRandomIntegerInRange(this.rand, this.experience[0], this.experience[1]);
    }
    
    public BlockNormalOre setExpDrop(final int experience) {
        this.setExpDrop(0, experience);
        return this;
    }
    
    public void setExpDrop(final int expMin, final int expMax) {
        this.experience[0] = expMin;
        this.experience[1] = expMax;
    }
    
    public Item getItemDropped(final int p_149650_1_, final Random p_149650_2_, final int p_149650_3_) {
        return (this.greaterOre && !EventData.getBool(MinecraftServer.getServer().getEntityWorld(), "PostWither") && !EventData.getBool(MinecraftServer.getServer().getEntityWorld(), "PostDragon")) ? null : ((this.item == null) ? super.getItemDropped(p_149650_1_, p_149650_2_, p_149650_3_) : this.item);
    }
    
    public boolean canHarvestBlock(final EntityPlayer player, final int meta) {
        return (!this.greaterOre || EventData.getBool(player.worldObj, "PostWither") || EventData.getBool(player.worldObj, "PostDragon")) && super.canHarvestBlock(player, meta);
    }
    
    public BlockNormalOre setItemDropped(final Item item) {
        this.item = item;
        return this;
    }
    
    public void refreshTextures() {
        TheTitans.debug(TheTitans.getTextures(this.getUnlocalizedName().substring(5)));
        this.setBlockTextureName(TheTitans.getTextures(this.getUnlocalizedName().substring(5)), TheTitans.getTextures(this.materialName));
    }
    
    public void breakBlock(final World world, final int x, final int y, final int z, final Block p_149749_5_, final int p_149749_6_) {
        final EntityPlayer player = world.getClosestPlayer(x, y, z, 10.0);
        if (this.greaterOre && !EventData.getBool(world, "PostWither") && !EventData.getBool(world, "PostDragon")) {
            if (player != null && player.capabilities.isCreativeMode) {
                super.breakBlock(world, x, y, z, p_149749_5_, p_149749_6_);
            }
            else if (player != null) {
                EventData.sendMessage(world, TheTitans.translate("event", "pretitan.mineorefail", new Object[0]), player);
                if (!world.isRemote) {
                    world.setBlock(x, y, z, p_149749_5_);
                }
            }
        }
        else {
            super.breakBlock(world, x, y, z, p_149749_5_, p_149749_6_);
        }
    }
}
