// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import java.util.List;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.titan.EntitySnowGolemTitan;
import net.minecraft.entity.titan.EntitySlimeTitan;
import net.minecraft.entity.titan.EntityMagmaCubeTitan;
import net.minecraft.entity.titan.EntitySilverfishTitan;
import net.minecraft.entity.titan.EntityPigZombieTitan;
import net.minecraft.entity.titan.EntityBlazeTitan;
import net.minecraft.entity.titan.EntityCaveSpiderTitan;
import net.minecraft.entity.titan.EntityZombieTitan;
import net.minecraft.entity.titan.EntityGargoyleTitan;
import net.minecraft.entity.titan.EntityGhastTitan;
import net.minecraft.entity.titan.EntityEnderColossus;
import net.minecraft.entity.titan.EntityIronGolemTitan;
import net.minecraft.entity.titan.EntityWitherzilla;
import net.minecraft.item.EnumRarity;
import net.minecraft.block.Block;
import net.minecraft.entity.titan.EntityTitan;
import net.minecraft.entity.titan.EntitySpiderTitan;
import net.minecraft.entity.titan.EntityCreeperTitan;
import net.minecraft.entity.titan.EntitySkeletonTitan;
import net.minecraft.entity.Entity;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.Facing;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.MathHelper;
import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.item.ItemStack;
import net.minecraft.theTitans.TheTitans;
import net.minecraft.item.Item;

public class ItemTitanSpawnEgg extends Item
{
    public static final String[] omegafishEggsubs;
    public static final String[] cavespidertitanEggsubs;
    public static final String[] spidertitanEggsubs;
    public static final String[] zombietitanEggsubs;
    public static final String[] skeletontitanEggsubs;
    public static final String[] creepertitanEggsubs;
    public static final String[] zombiepigmantitanEggsubs;
    public static final String[] blazetitanEggsubs;
    public static final String[] witherskeletontitanEggsubs;
    public static final String[] ghasttitanEggsubs;
    public static final String[] endercolossusEggsubs;
    
    public ItemTitanSpawnEgg(final String unlocalizedName) {
        this.setUnlocalizedName(unlocalizedName);
        this.setCreativeTab(TheTitans.titanTitanSpawnEggsTab);
        this.setTextureName(TheTitans.getTextures(unlocalizedName));
        this.setHasSubtypes(true);
    }
    
    public String getUnlocalizedName(final ItemStack p_77667_1_) {
        int numb = 1;
        if (this == TitanItems.eggEnderColossus) {
            numb = 3;
        }
        if (this == TitanItems.eggGhastTitan) {
            numb = 3;
        }
        if (this == TitanItems.eggWitherSkeletonTitan) {
            numb = 3;
        }
        if (this == TitanItems.eggBlazeTitan) {
            numb = 5;
        }
        if (this == TitanItems.eggZombiePigmanTitan) {
            numb = 5;
        }
        if (this == TitanItems.eggCreeperTitan || this == TitanItems.eggChargedCreeperTitan) {
            numb = 5;
        }
        if (this == TitanItems.eggSkeletonTitan) {
            numb = 5;
        }
        if (this == TitanItems.eggZombieTitan) {
            numb = 5;
        }
        if (this == TitanItems.eggSpiderTitan) {
            numb = 5;
        }
        if (this == TitanItems.eggCaveSpiderTitan) {
            numb = 6;
        }
        if (this == TitanItems.eggOmegafish) {
            numb = 7;
        }
        final int i = MathHelper.clamp_int(p_77667_1_.getItemDamage(), 0, numb);
        String sub = "";
        if (this == TitanItems.eggEnderColossus) {
            sub = ItemTitanSpawnEgg.endercolossusEggsubs[i];
        }
        if (this == TitanItems.eggGhastTitan) {
            sub = ItemTitanSpawnEgg.ghasttitanEggsubs[i];
        }
        if (this == TitanItems.eggWitherSkeletonTitan) {
            sub = ItemTitanSpawnEgg.witherskeletontitanEggsubs[i];
        }
        if (this == TitanItems.eggBlazeTitan) {
            sub = ItemTitanSpawnEgg.blazetitanEggsubs[i];
        }
        if (this == TitanItems.eggZombiePigmanTitan) {
            sub = ItemTitanSpawnEgg.zombiepigmantitanEggsubs[i];
        }
        if (this == TitanItems.eggCreeperTitan || this == TitanItems.eggChargedCreeperTitan) {
            sub = ItemTitanSpawnEgg.creepertitanEggsubs[i];
        }
        if (this == TitanItems.eggSkeletonTitan) {
            sub = ItemTitanSpawnEgg.skeletontitanEggsubs[i];
        }
        if (this == TitanItems.eggZombieTitan) {
            sub = ItemTitanSpawnEgg.zombietitanEggsubs[i];
        }
        if (this == TitanItems.eggSpiderTitan) {
            sub = ItemTitanSpawnEgg.spidertitanEggsubs[i];
        }
        if (this == TitanItems.eggCaveSpiderTitan) {
            sub = ItemTitanSpawnEgg.cavespidertitanEggsubs[i];
        }
        if (this == TitanItems.eggOmegafish) {
            sub = ItemTitanSpawnEgg.omegafishEggsubs[i];
        }
        return super.getUnlocalizedName() + sub;
    }
    
    public boolean onItemUse(final ItemStack stack, final EntityPlayer playerIn, final World worldIn, int p_77648_4_, int p_77648_5_, int p_77648_6_, final int p_77648_7_, final float p_77648_8_, final float p_77648_9_, final float p_77648_10_) {
        final EntityTitan titan = this.getTitanToSpawn(worldIn);
        final Block block = worldIn.getBlock(p_77648_4_, p_77648_5_, p_77648_6_);
        p_77648_4_ += Facing.offsetsXForSide[p_77648_7_];
        p_77648_5_ += Facing.offsetsYForSide[p_77648_7_];
        p_77648_6_ += Facing.offsetsZForSide[p_77648_7_];
        double d0 = 0.0;
        if (p_77648_7_ == 1 && block.getRenderType() == 11) {
            d0 = 0.5;
        }
        titan.worldObj = worldIn;
        titan.onSpawnWithEgg(null);
        titan.setLocationAndAngles(p_77648_4_ + 0.5, p_77648_5_ + d0, p_77648_6_ + 0.5, 0.0f, 0.0f);
        if (!worldIn.isRemote) {
            if (titan instanceof EntityWitherzilla) {
                if (EntityWitherzilla.theGod != null) {
                    playerIn.addChatComponentMessage(new ChatComponentText("Witherzilla: There can only be one me in this world!"));
                    return false;
                } else EntityWitherzilla.theGod = (EntityWitherzilla) titan;
            }
            worldIn.spawnEntityInWorld(titan);
        }
        if (this == TitanItems.eggWitherSkeletonTitan || this == TitanItems.eggWitherJockeyTitan) {
            ((EntitySkeletonTitan) titan).setSkeletonType(1);
        }
        if (this == TitanItems.eggChargedCreeperTitan) {
            if (titan instanceof EntityCreeperTitan) {
                ((EntityCreeperTitan)titan).setPowered(true);
            }
        }
        if (this == TitanItems.eggSpiderJockeyTitan || this == TitanItems.eggWitherJockeyTitan) {
            final EntitySpiderTitan entity = new EntitySpiderTitan(worldIn);
            entity.onSpawnWithEgg(null);
            entity.setLocationAndAngles(p_77648_4_ + 0.5, p_77648_5_ + d0, p_77648_6_ + 0.5, 0.0f, 0.0f);
            worldIn.spawnEntityInWorld((Entity)entity);
            titan.mountEntity((Entity)entity);
        }
        titan.playLivingSound();
        titan.setTitanVariant(this.getDamage(stack));
        titan.playSound("random.break", 10000.0f, 0.5f);
        if (!playerIn.capabilities.isCreativeMode) {
            --stack.stackSize;
        }
        return true;
    }
    
    public EnumRarity getRarity(final ItemStack stack) {
        return TheTitans.titan;
    }
    
    public EntityTitan getTitanToSpawn(final World world) {
        if (this == TitanItems.eggWitherzilla) {
            return new EntityWitherzilla(world);
        }
        if (this == TitanItems.eggUltimaIronGolemTitan) {
            return new EntityIronGolemTitan(world);
        }
        if (this == TitanItems.eggEnderColossus) {
            return new EntityEnderColossus(world);
        }
        if (this == TitanItems.eggGhastTitan) {
            return new EntityGhastTitan(world);
        }
        if (this == TitanItems.eggGargoyleKing) {
            return new EntityGargoyleTitan(world);
        }
        if (this == TitanItems.eggWitherSkeletonTitan || this == TitanItems.eggWitherJockeyTitan || this == TitanItems.eggSkeletonTitan || this == TitanItems.eggSpiderJockeyTitan) {
            return new EntitySkeletonTitan(world);
        }
        if (this == TitanItems.eggCreeperTitan || this == TitanItems.eggChargedCreeperTitan) {
            return new EntityCreeperTitan(world);
        }
        if (this == TitanItems.eggZombieTitan) {
            return new EntityZombieTitan(world);
        }
        if (this == TitanItems.eggSpiderTitan) {
            return new EntitySpiderTitan(world);
        }
        if (this == TitanItems.eggCaveSpiderTitan) {
            return new EntityCaveSpiderTitan(world);
        }
        if (this == TitanItems.eggBlazeTitan) {
            return new EntityBlazeTitan(world);
        }
        if (this == TitanItems.eggZombiePigmanTitan) {
            return new EntityPigZombieTitan(world);
        }
        if (this == TitanItems.eggOmegafish) {
            return new EntitySilverfishTitan(world);
        }
        if (this == TitanItems.eggMagmaCubeTitan) {
            return new EntityMagmaCubeTitan(world);
        }
        if (this == TitanItems.eggSlimeTitan) {
            return new EntitySlimeTitan(world);
        }
        if (this == TitanItems.eggSnowGolemTitan) {
            return new EntitySnowGolemTitan(world);
        }
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    public void getSubItems(final Item p_150895_1_, final CreativeTabs p_150895_2_, final List p_150895_3_) {
        int numb = 1;
        if (this == TitanItems.eggEnderColossus) {
            numb = 3;
        }
        if (this == TitanItems.eggGhastTitan) {
            numb = 3;
        }
        if (this == TitanItems.eggWitherSkeletonTitan) {
            numb = 3;
        }
        if (this == TitanItems.eggSkeletonTitan) {
            numb = 5;
        }
        if (this == TitanItems.eggCreeperTitan || this == TitanItems.eggChargedCreeperTitan) {
            numb = 5;
        }
        if (this == TitanItems.eggZombieTitan) {
            numb = 5;
        }
        if (this == TitanItems.eggSpiderTitan) {
            numb = 5;
        }
        if (this == TitanItems.eggCaveSpiderTitan) {
            numb = 6;
        }
        if (this == TitanItems.eggBlazeTitan) {
            numb = 5;
        }
        if (this == TitanItems.eggZombiePigmanTitan) {
            numb = 5;
        }
        if (this == TitanItems.eggOmegafish) {
            numb = 7;
        }
        for (int i = 0; i < numb; ++i) {
            p_150895_3_.add(new ItemStack(p_150895_1_, 1, i));
        }
    }
    
    static {
        omegafishEggsubs = new String[] { "", ".desert", ".frost", ".sea", ".poison", ".magma", ".void" };
        cavespidertitanEggsubs = new String[] { "", ".jesus", ".ore", ".venom", ".ice", ".void" };
        spidertitanEggsubs = new String[] { "", ".test", ".mycelium", ".lunar", ".void" };
        zombietitanEggsubs = new String[] { "", ".jungle", ".blood", ".radioactive", ".void" };
        skeletontitanEggsubs = new String[] { "", ".sand", ".guitar", ".sleep", ".void" };
        creepertitanEggsubs = new String[] { "", ".hell", ".ghost", ".ender", ".void" };
        zombiepigmantitanEggsubs = new String[] { "", ".king", ".wither", ".count", ".void" };
        blazetitanEggsubs = new String[] { "", ".blizzard", ".acid", ".dirt", ".void" };
        witherskeletontitanEggsubs = new String[] { "", ".solar", ".reaper" };
        ghasttitanEggsubs = new String[] { "", ".lightning", ".obsidian" };
        endercolossusEggsubs = new String[] { "", ".holy", ".icey" };
    }
}
