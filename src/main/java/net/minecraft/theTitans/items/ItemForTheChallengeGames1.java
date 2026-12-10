// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import net.minecraft.item.EnumRarity;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAIAttackOnCollide;
import net.minecraft.init.Items;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.monster.EntitySkeleton;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.item.Item;

public class ItemForTheChallengeGames1 extends Item
{
    public ItemForTheChallengeGames1() {
        this.setUnlocalizedName("witherskeletonspawn");
        this.setCreativeTab(TheTitans.titanSpawnEggsTab);
        this.setTextureName(TheTitans.getTextures("witherskeletonspawn"));
    }
    
    public boolean onItemUse(final ItemStack stack, final EntityPlayer playerIn, final World worldIn, final int p_77648_4_, final int p_77648_5_, final int p_77648_6_, final int p_77648_7_, final float p_77648_8_, final float p_77648_9_, final float p_77648_10_) {
        playerIn.playSound("thetitans:OMG", 10.0f, 0.25f + playerIn.getRNG().nextFloat() * 2.0f);
        for (int i = 0; i <= 9; ++i) {
            new Random();
            final EntitySkeleton entity = new EntitySkeleton(worldIn);
            final Block block = worldIn.getBlock(p_77648_4_, p_77648_5_, p_77648_6_);
            double d0 = 1.0;
            if (p_77648_7_ == 1 && block.getRenderType() == 11) {
                d0 = 1.5;
            }
            entity.motionX = entity.getRNG().nextDouble() * 2.0 - 1.0;
            entity.motionZ = entity.getRNG().nextDouble() * 2.0 - 1.0;
            entity.onSpawnWithEgg(null);
            entity.getEntityAttribute(SharedMonsterAttributes.attackDamage).setBaseValue(4.0);
            entity.setLocationAndAngles(p_77648_4_ + 0.5, p_77648_5_ + d0, p_77648_6_ + 0.5, 0.0f, 0.0f);
            entity.setSkeletonType(1);
            entity.setCurrentItemOrArmor(0, new ItemStack(Items.stone_sword));
            entity.tasks.addTask(4, new EntityAIAttackOnCollide(entity, 1.2, true));
            entity.targetTasks.addTask(2, new EntityAINearestAttackableTarget(entity, EntityIronGolem.class, 0, true));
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
