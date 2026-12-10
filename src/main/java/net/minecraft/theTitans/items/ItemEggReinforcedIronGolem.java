// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import net.minecraft.item.EnumRarity;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.titan.EntityIronGolemTitan;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.monster.EntityIronGolem;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.theTitans.TheTitans;

public class ItemEggReinforcedIronGolem extends ItemBase
{
    public ItemEggReinforcedIronGolem() {
        super("spawn_egg_iron_golem_better");
        this.setCreativeTab(TheTitans.titanSpawnEggsTab);
        this.setTextureName(TheTitans.getTextures("eggultimairongolemtitan"));
    }
    
    public boolean onItemUse(final ItemStack stack, final EntityPlayer playerIn, final World worldIn, final int p_77648_4_, final int p_77648_5_, final int p_77648_6_, final int p_77648_7_, final float p_77648_8_, final float p_77648_9_, final float p_77648_10_) {
        for (int i = 0; i <= ((playerIn.isSneaking() || !playerIn.capabilities.isCreativeMode) ? 0 : 29); ++i) {
            new Random();
            final EntityIronGolem entity = new EntityIronGolem(worldIn);
            final Block block = worldIn.getBlock(p_77648_4_, p_77648_5_, p_77648_6_);
            double d0 = 1.0;
            if (p_77648_7_ == 1 && block.getRenderType() == 11) {
                d0 = 1.5;
            }
            entity.onSpawnWithEgg(null);
            entity.setLocationAndAngles(p_77648_4_ + 0.5, p_77648_5_ + d0, p_77648_6_ + 0.5, 0.0f, 0.0f);
            entity.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(2000.0 + entity.getRNG().nextDouble() * 2000.0 * 20.0);
            entity.setHealth(entity.getMaxHealth());
            entity.setCustomNameTag("Reinforced Iron Golem");
            EntityIronGolemTitan.addTitanTargetingTaskToEntity(entity);
            entity.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(32.0);
            entity.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(1.0);
            if (!worldIn.isRemote) {
                worldIn.spawnEntityInWorld(entity);
            }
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
