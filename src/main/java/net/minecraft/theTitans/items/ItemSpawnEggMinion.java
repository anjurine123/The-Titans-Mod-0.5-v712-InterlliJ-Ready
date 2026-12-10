// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import java.util.List;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.block.Block;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.entity.titan.minion.EnumMinionType;
import net.minecraft.entity.titan.minion.EntitySkeletonMinion;
import net.minecraft.entity.titan.minion.IMinion;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.init.Blocks;
import net.minecraft.util.Facing;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumRarity;
import cpw.mods.fml.common.ModContainer;
import net.minecraft.util.StatCollector;
import cpw.mods.fml.common.registry.EntityRegistry;
import cpw.mods.fml.common.FMLCommonHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.theTitans.TheTitans;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.util.IIcon;

public class ItemSpawnEggMinion extends ItemBase
{
    @SideOnly(Side.CLIENT)
    private IIcon primaryIcon;
    @SideOnly(Side.CLIENT)
    private IIcon secondaryIcon;
    @SideOnly(Side.CLIENT)
    private IIcon band;
    private final int primaryColor;
    private final int secondaryColor;
    private final String mobname;
    private final String fakename;
    
    public ItemSpawnEggMinion(final String realname, final int firstcolor, final int secondcolor, final String name) {
        super("spawn_egg_" + name);
        this.setHasSubtypes(true);
        this.setCreativeTab(TheTitans.titanSpawnEggsTab);
        this.fakename = name;
        this.mobname = realname;
        this.primaryColor = firstcolor;
        this.secondaryColor = secondcolor;
    }
    
    public String getItemStackDisplayName(final ItemStack stack) {
        final ModContainer container = FMLCommonHandler.instance().findContainerFor(TheTitans.modInstance);
        final EntityRegistry.EntityRegistration registration = EntityRegistry.instance().lookupModSpawn(container, stack.getItemDamage());
        return "Spawn " + ((registration == null) ? "Unknown" : (StatCollector.translateToLocal("entity." + this.fakename + ".name") + " " + StatCollector.translateToLocal("rank." + this.getMinionType(stack).getKey())));
    }
    
    public EnumRarity getRarity(final ItemStack stack) {
        switch (this.getMinionTypeInt(stack)) {
            case 1: {
                return EnumRarity.uncommon;
            }
            case 2: {
                return EnumRarity.rare;
            }
            case 3: {
                return EnumRarity.epic;
            }
            case 4: {
                return EnumRarity.epic;
            }
            case 5: {
                return TheTitans.super_epic;
            }
            case 6: {
                return TheTitans.ultra_epic;
            }
            case 7: {
                return TheTitans.godly;
            }
            case 8: {
                return TheTitans.beyond_godly;
            }
            default: {
                return EnumRarity.common;
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public boolean hasEffect(final ItemStack stack) {
        return this.getMinionTypeInt(stack) > 4 || stack.isItemEnchanted();
    }
    
    @SideOnly(Side.CLIENT)
    public int getColorFromItemStack(final ItemStack stack, final int i) {
        return (i == 0) ? this.primaryColor : ((i == 1) ? this.secondaryColor : TheTitans.getMinionColors(this.getMinionTypeInt(stack)));
    }
    
    public boolean onItemUse(final ItemStack stack, final EntityPlayer player, final World world, int x, int y, int z, final int side, final float par8, final float par9, final float par10) {
        if (world.isRemote) {
            return true;
        }
        final Block block = world.getBlock(x, y, z);
        x += Facing.offsetsXForSide[side];
        y += Facing.offsetsYForSide[side];
        z += Facing.offsetsZForSide[side];
        double addY = 0.0;
        if (side == 1 && block != Blocks.air && block.getRenderType() == 11) {
            addY = 0.5;
        }
        for (int i = 0; i < (player.isSneaking() ? 9 : 1); ++i) {
            final EntityLiving living = spawnMobCreature("thetitans." + ((this.mobname.equals("WitherSkeletonMinion")) ? "SkeletonMinion" : this.mobname), world, stack.getItemDamage(), x + 0.5, y + addY, z + 0.5);
            if (living != null) {
                if (stack.hasDisplayName()) {
                    living.setCustomNameTag(stack.getDisplayName());
                }
                living.onSpawnWithEgg(null);
                if (living instanceof IMinion) {
                    if (living instanceof EntitySkeletonMinion && this.mobname.equals("WitherSkeletonMinion")) {
                        ((EntitySkeletonMinion)living).setSkeletonType(1);
                    }
                    ((IMinion)living).setMinionType(this.getMinionTypeInt(stack));
                    if (TheTitans.isHeraldLevel(this.getMinionType(stack))) {
                        TheTitans.conjureMinion(this.mobname, world, x, y, z, EnumMinionType.GUARDIAN.getID(), 0, living.getRNG());
                        TheTitans.conjureMinion(this.mobname, world, x, y, z, EnumMinionType.GUARDIAN.getID(), 0, living.getRNG());
                    }
                }
                living.playLivingSound();
            }
        }
        if (!player.capabilities.isCreativeMode && world.difficultySetting != EnumDifficulty.PEACEFUL) {
            --stack.stackSize;
        }
        return true;
    }
    
    public static EntityLiving spawnMobCreature(final String name, final World world, final int id, final double x, final double y, final double z) {
        if (world.isRemote) {
            return null;
        }
        final Entity var8 = EntityList.createEntityByName(name, world);
        if (var8 != null) {
            var8.setLocationAndAngles(x, y, z, world.rand.nextFloat() * 360.0f, 0.0f);
            world.spawnEntityInWorld(var8);
            return (EntityLiving)var8;
        }
        return null;
    }
    
    public static Entity createEntity(final Class<? extends Entity> clazz, final World world) {
        if (clazz == null) {
            return null;
        }
        Entity entity = null;
        try {
            entity = clazz.getConstructor(World.class).newInstance(world);
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return entity;
    }
    
    @SideOnly(Side.CLIENT)
    public boolean requiresMultipleRenderPasses() {
        return true;
    }
    
    public int getRenderPasses(final int metadata) {
        return (metadata > 0) ? 3 : 2;
    }
    
    @SideOnly(Side.CLIENT)
    public IIcon getIconFromDamageForRenderPass(final int par1, final int par2) {
        return (par1 > 0 && par2 >= 2) ? this.band : ((par2 > 0) ? this.secondaryIcon : this.primaryIcon);
    }
    
    public void registerIcons(final IIconRegister iconRegister) {
        super.registerIcons(iconRegister);
        this.primaryIcon = iconRegister.registerIcon("spawn_egg");
        this.secondaryIcon = iconRegister.registerIcon("spawn_egg_overlay");
        this.band = iconRegister.registerIcon(TheTitans.getTextures("spawn_egg_band"));
    }
    
    @SideOnly(Side.CLIENT)
    public void getSubItems(final Item p_150895_1_, final CreativeTabs p_150895_2_, final List p_150895_3_) {
        for (int i = 0; i <= 8; ++i) {
            p_150895_3_.add(new ItemStack(p_150895_1_, 1, i));
        }
    }
    
    public EnumMinionType getMinionType(final ItemStack stack) {
        switch (this.getMinionTypeInt(stack)) {
            case 1: {
                return EnumMinionType.PRIEST;
            }
            case 2: {
                return EnumMinionType.ZEALOT;
            }
            case 3: {
                return EnumMinionType.BISHOP;
            }
            case 4: {
                return EnumMinionType.GUARDIAN;
            }
            case 5: {
                return EnumMinionType.TEMPLAR;
            }
            case 6: {
                return EnumMinionType.ARBITRATOR;
            }
            case 7: {
                return EnumMinionType.GRANDMASTER;
            }
            case 8: {
                return EnumMinionType.LORD;
            }
            default: {
                return EnumMinionType.LOYALIST;
            }
        }
    }
    
    public int getMinionTypeInt(final ItemStack stack) {
        return stack.getItemDamage();
    }
}
