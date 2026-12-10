// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.blocks;

import java.util.Random;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.stats.StatList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.Potion;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.misc.EntityVoidGolem;
import net.minecraft.entity.Entity;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.world.World;
import net.minecraft.block.material.MapColor;

public class BlockAdamantiumBlock extends BlockNormalCompressed
{
    public static final SoundType soundTypeVoid;
    
    public BlockAdamantiumBlock(final String name) {
        super(MapColor.blackColor, name);
        this.setHarvestLevel("pickaxe", 1000);
        this.setHardness(2400.0f);
        this.setResistance(1.8E7f);
        this.setStepSound(BlockAdamantiumBlock.soundTypeVoid);
    }
    
    public AxisAlignedBB getCollisionBoundingBoxFromPool(final World p_149668_1_, final int p_149668_2_, final int p_149668_3_, final int p_149668_4_) {
        final float f = 0.01f;
        return AxisAlignedBB.getBoundingBox(p_149668_2_ + f, p_149668_3_, p_149668_4_ + f, p_149668_2_ + 1 - f, p_149668_3_ + 1 - f, p_149668_4_ + 1 - f);
    }
    
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB getSelectedBoundingBoxFromPool(final World p_149633_1_, final int p_149633_2_, final int p_149633_3_, final int p_149633_4_) {
        final float f = 0.01f;
        return AxisAlignedBB.getBoundingBox(p_149633_2_ + f, p_149633_3_, p_149633_4_ + f, p_149633_2_ + 1 - f, p_149633_3_ + 1, p_149633_4_ + 1 - f);
    }
    
    public void onEntityCollidedWithBlock(final World p_149670_1_, final int p_149670_2_, final int p_149670_3_, final int p_149670_4_, final Entity p_149670_5_) {
        if (!(p_149670_5_ instanceof EntityVoidGolem)) {
            p_149670_5_.attackEntityFrom(DamageSource.outOfWorld, 36.0f);
            if (!p_149670_5_.worldObj.isRemote) {
                p_149670_5_.worldObj.newExplosion(null, p_149670_5_.posX, p_149670_5_.posY, p_149670_5_.posZ, 3.0f, false, p_149670_5_.worldObj.getGameRules().getGameRuleBooleanValue("doTileDrops"));
            }
            p_149670_5_.motionX *= 0.2;
            p_149670_5_.motionZ *= 0.2;
            if (p_149670_5_ instanceof EntityLivingBase) {
                ++p_149670_5_.motionY;
            }
            if (p_149670_5_ instanceof EntityLivingBase && ((EntityLivingBase)p_149670_5_).getRNG().nextInt(10) == 0) {
                p_149670_5_.setFire(40);
            }
            if (p_149670_5_ instanceof EntityLivingBase && ((EntityLivingBase)p_149670_5_).getRNG().nextInt(60) == 0) {
                ((EntityLivingBase)p_149670_5_).addPotionEffect(new PotionEffect(Potion.wither.id, 160, 1));
            }
        }
        if (p_149670_5_ instanceof EntityPlayer) {
            ((EntityPlayer)p_149670_5_).addExhaustion(0.2f);
        }
    }
    
    public void harvestBlock(final World p_149636_1_, final EntityPlayer p_149636_2_, final int p_149636_3_, final int p_149636_4_, final int p_149636_5_, final int p_149636_6_) {
        p_149636_2_.addStat(StatList.mineBlockStatArray[getIdFromBlock(this)], 1);
        p_149636_2_.addExhaustion(100.0f);
        if (this.canSilkHarvest(p_149636_1_, p_149636_2_, p_149636_3_, p_149636_4_, p_149636_5_, p_149636_6_) && EnchantmentHelper.getSilkTouchModifier(p_149636_2_)) {
            final ArrayList<ItemStack> items = new ArrayList<>();
            final ItemStack itemstack = this.createStackedBlock(p_149636_6_);
            if (itemstack != null) {
                items.add(itemstack);
            }
            ForgeEventFactory.fireBlockHarvesting(items, p_149636_1_, this, p_149636_3_, p_149636_4_, p_149636_5_, p_149636_6_, 0, 1.0f, true, p_149636_2_);
            for (final ItemStack is : items) {
                this.dropBlockAsItem(p_149636_1_, p_149636_3_, p_149636_4_, p_149636_5_, is);
            }
        }
        else {
            this.harvesters.set(p_149636_2_);
            this.dropBlockAsItem(p_149636_1_, p_149636_3_, p_149636_4_, p_149636_5_, p_149636_6_, 0);
            this.harvesters.remove();
            p_149636_2_.worldObj.newExplosion(null, p_149636_2_.posX, p_149636_2_.posY, p_149636_2_.posZ, 1.0f, false, p_149636_2_.worldObj.getGameRules().getGameRuleBooleanValue("doTileDrops"));
            p_149636_2_.worldObj.newExplosion(null, p_149636_2_.posX, p_149636_2_.posY, p_149636_2_.posZ, 1.0f, false, p_149636_2_.worldObj.getGameRules().getGameRuleBooleanValue("doTileDrops"));
            p_149636_2_.worldObj.newExplosion(null, p_149636_2_.posX, p_149636_2_.posY, p_149636_2_.posZ, 1.0f, false, p_149636_2_.worldObj.getGameRules().getGameRuleBooleanValue("doTileDrops"));
            p_149636_2_.worldObj.newExplosion(null, p_149636_2_.posX, p_149636_2_.posY, p_149636_2_.posZ, 1.0f, false, p_149636_2_.worldObj.getGameRules().getGameRuleBooleanValue("doTileDrops"));
            p_149636_2_.worldObj.newExplosion(null, p_149636_2_.posX, p_149636_2_.posY, p_149636_2_.posZ, 1.0f, false, p_149636_2_.worldObj.getGameRules().getGameRuleBooleanValue("doTileDrops"));
            p_149636_2_.worldObj.newExplosion(null, p_149636_2_.posX, p_149636_2_.posY, p_149636_2_.posZ, 1.0f, false, p_149636_2_.worldObj.getGameRules().getGameRuleBooleanValue("doTileDrops"));
            p_149636_2_.worldObj.newExplosion(null, p_149636_2_.posX, p_149636_2_.posY, p_149636_2_.posZ, 1.0f, false, p_149636_2_.worldObj.getGameRules().getGameRuleBooleanValue("doTileDrops"));
            p_149636_2_.worldObj.newExplosion(null, p_149636_2_.posX, p_149636_2_.posY, p_149636_2_.posZ, 1.0f, false, p_149636_2_.worldObj.getGameRules().getGameRuleBooleanValue("doTileDrops"));
            p_149636_2_.worldObj.newExplosion(null, p_149636_2_.posX, p_149636_2_.posY, p_149636_2_.posZ, 1.0f, false, p_149636_2_.worldObj.getGameRules().getGameRuleBooleanValue("doTileDrops"));
        }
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
        this.func_150186_m(p_149734_1_, p_149734_2_, p_149734_3_, p_149734_4_);
        p_149734_1_.playSound(p_149734_2_ + 0.5f, p_149734_3_ + 0.5f, p_149734_4_ + 0.5f, "thetitans:harcadiumBlockHum", 2.0f, 0.75f, false);
    }
    
    private void func_150186_m(final World p_150186_1_, final int p_150186_2_, final int p_150186_3_, final int p_150186_4_) {
        final Random random = p_150186_1_.rand;
        final double d0 = 0.0625;
        for (int l = 0; l < 6; ++l) {
            double d2 = p_150186_2_ + random.nextFloat();
            double d3 = p_150186_3_ + random.nextFloat();
            double d4 = p_150186_4_ + random.nextFloat();
            if (l == 0 && !p_150186_1_.getBlock(p_150186_2_, p_150186_3_ + 1, p_150186_4_).isOpaqueCube()) {
                d3 = p_150186_3_ + 1 + d0;
            }
            if (l == 1 && !p_150186_1_.getBlock(p_150186_2_, p_150186_3_ - 1, p_150186_4_).isOpaqueCube()) {
                d3 = p_150186_3_ - d0;
            }
            if (l == 2 && !p_150186_1_.getBlock(p_150186_2_, p_150186_3_, p_150186_4_ + 1).isOpaqueCube()) {
                d4 = p_150186_4_ + 1 + d0;
            }
            if (l == 3 && !p_150186_1_.getBlock(p_150186_2_, p_150186_3_, p_150186_4_ - 1).isOpaqueCube()) {
                d4 = p_150186_4_ - d0;
            }
            if (l == 4 && !p_150186_1_.getBlock(p_150186_2_ + 1, p_150186_3_, p_150186_4_).isOpaqueCube()) {
                d2 = p_150186_2_ + 1 + d0;
            }
            if (l == 5 && !p_150186_1_.getBlock(p_150186_2_ - 1, p_150186_3_, p_150186_4_).isOpaqueCube()) {
                d2 = p_150186_2_ - d0;
            }
            if (d2 < p_150186_2_ || d2 > p_150186_2_ + 1 || d3 < 0.0 || d3 > p_150186_3_ + 1 || d4 < p_150186_4_ || d4 > p_150186_4_ + 1) {
                p_150186_1_.spawnParticle("smoke", d2, d3, d4, 0.0, 0.0, 0.0);
                p_150186_1_.spawnParticle("largesmoke", d2, d3, d4, 0.0, 0.0, 0.0);
                p_150186_1_.spawnParticle("depthsuspend", d2, d3, d4, 0.0, 0.0, 0.0);
                p_150186_1_.spawnParticle("depthsuspend", d2, d3, d4, 0.0, 0.0, 0.0);
                p_150186_1_.spawnParticle("depthsuspend", d2, d3, d4, 0.0, 0.0, 0.0);
                p_150186_1_.spawnParticle("depthsuspend", d2, d3, d4, 0.0, 0.0, 0.0);
            }
        }
    }
    
    static {
        soundTypeVoid = new SoundType("stone", 10.0f, 0.5f);
    }
}
