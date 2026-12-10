// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import net.minecraft.item.EnumRarity;
import net.minecraft.entity.Entity;
import java.util.Random;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.misc.EntityWitherTurretGround;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.Block;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.item.ItemSword;

public class ItemGoodTurretGround extends ItemSword
{
    public ItemGoodTurretGround(final String unlocalizedName, final ToolMaterial material) {
        super(material);
        this.setUnlocalizedName(unlocalizedName);
        this.setCreativeTab(TheTitans.titansTab);
        this.setTextureName(TheTitans.getTextures("machine_gun_good"));
    }
    
    public boolean isItemTool(final ItemStack p_77616_1_) {
        return true;
    }
    
    public boolean isDamageable() {
        return false;
    }
    
    public boolean onBlockDestroyed(final ItemStack p_150894_1_, final World p_150894_2_, final Block p_150894_3_, final int p_150894_4_, final int p_150894_5_, final int p_150894_6_, final EntityLivingBase p_150894_7_) {
        return true;
    }
    
    public boolean onItemUse(final ItemStack stack, final EntityPlayer playerIn, final World worldIn, final int p_77648_4_, final int p_77648_5_, final int p_77648_6_, final int p_77648_7_, final float p_77648_8_, final float p_77648_9_, final float p_77648_10_) {
        final EntityWitherTurretGround entity = new EntityWitherTurretGround(worldIn);
        worldIn.getBlock(p_77648_4_, p_77648_5_, p_77648_6_);
        final double d0 = 1.0;
        final int a = EnchantmentHelper.getEnchantmentLevel(TheTitans.turretEnchant1.effectId, stack);
        final int b = EnchantmentHelper.getEnchantmentLevel(TheTitans.turretEnchant2.effectId, stack);
        final int c = EnchantmentHelper.getEnchantmentLevel(TheTitans.turretEnchant3.effectId, stack);
        final int d2 = EnchantmentHelper.getEnchantmentLevel(TheTitans.turretEnchant4.effectId, stack);
        final int e = EnchantmentHelper.getEnchantmentLevel(TheTitans.turretEnchant5.effectId, stack);
        final int f = EnchantmentHelper.getEnchantmentLevel(Enchantment.unbreaking.effectId, stack);
        entity.setPlayerCreated(true);
        entity.onSpawnWithEgg(null);
        entity.worldObj.playBroadcastSound(1013, p_77648_4_, p_77648_5_, p_77648_6_, 0);
        final Random rand = new Random();
        if (a > 0) {
            entity.setDurability(a);
        }
        if (b > 0) {
            entity.setFerocity(b);
        }
        if (c > 0) {
            entity.setManic(c);
        }
        if (d2 > 0) {
            entity.setUnstability(d2);
        }
        if (e > 0) {
            entity.setShurakin(e);
        }
        if (f > 0) {
            entity.setUnbreaking(f);
        }
        entity.setLocationAndAngles(p_77648_4_ + 0.5, p_77648_5_ + d0, p_77648_6_ + 0.5, 0.0f, 0.0f);
        for (int i = 0; i < 500; ++i) {
            entity.worldObj.spawnParticle("largesmoke", entity.posX + (rand.nextDouble() - 0.5) * (entity.width * 3.0), entity.posY + rand.nextDouble() * (entity.height + 1.0), entity.posZ + (rand.nextDouble() - 0.5) * (entity.width * 3.0), 0.0, 0.0, 0.0);
        }
        if (!worldIn.isRemote) {
            worldIn.spawnEntityInWorld(entity);
        }
        if (!playerIn.capabilities.isCreativeMode) {
            --stack.stackSize;
        }
        return true;
    }
    
    public EnumRarity getRarity(final ItemStack stack) {
        return EnumRarity.rare;
    }
}
