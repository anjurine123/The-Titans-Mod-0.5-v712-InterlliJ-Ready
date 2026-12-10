// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.items;

import net.minecraft.client.renderer.texture.IIconRegister;
import java.util.Iterator;
import java.util.List;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.util.MathHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.util.Facing;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import cpw.mods.fml.common.ModContainer;
import net.minecraft.util.StatCollector;
import cpw.mods.fml.common.registry.EntityRegistry;
import cpw.mods.fml.common.FMLCommonHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.theTitans.TheTitans;
import java.util.HashMap;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import net.minecraft.util.IIcon;

public class ItemSpawnEggRegular extends ItemBase
{
    @SideOnly(Side.CLIENT)
    private IIcon primaryIcon;
    @SideOnly(Side.CLIENT)
    private IIcon secondaryIcon;
    public static HashMap<Integer, EggColors> eggColorsMap;
    
    public ItemSpawnEggRegular() {
        super("spawn_egg");
        this.setHasSubtypes(true);
        this.setCreativeTab(TheTitans.titanSpawnEggsTab);
    }
    
    public String getItemStackDisplayName(final ItemStack stack) {
        final ModContainer container = FMLCommonHandler.instance().findContainerFor(TheTitans.modInstance);
        final EntityRegistry.EntityRegistration registration = EntityRegistry.instance().lookupModSpawn(container, stack.getItemDamage());
        return "Spawn " + ((registration == null) ? "Unknown" : StatCollector.translateToLocal("entity.thetitans." + registration.getEntityName() + ".name"));
    }
    
    @SideOnly(Side.CLIENT)
    public int getColorFromItemStack(final ItemStack stack, final int i) {
        final EggColors colors = ItemSpawnEggRegular.eggColorsMap.get(stack.getItemDamage());
        if (colors == null) {
            return 16777215;
        }
        return (i == 0) ? colors.primaryColor : colors.secondaryColor;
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
            final EntityLiving living1 = spawnMobCreature(world, stack.getItemDamage(), x + 0.5, y + addY, z + 0.5);
            if (living1 != null && stack.hasDisplayName()) {
                living1.setCustomNameTag(stack.getDisplayName());
            }
        }
        if (!player.capabilities.isCreativeMode) {
            --stack.stackSize;
        }
        return true;
    }
    
    public static EntityLiving spawnMobCreature(final World world, final int id, final double x, final double y, final double z) {
        if (world.isRemote) {
            return null;
        }
        final ModContainer container = FMLCommonHandler.instance().findContainerFor(TheTitans.modInstance);
        final EntityRegistry.EntityRegistration registration = EntityRegistry.instance().lookupModSpawn(container, id);
        final Entity entity = createEntity(registration.getEntityClass(), world);
        if (entity != null && entity instanceof EntityLiving) {
            final EntityLiving living = (EntityLiving)entity;
            living.setLocationAndAngles(x, y, z, MathHelper.wrapAngleTo180_float(world.rand.nextFloat() * 360.0f), 0.0f);
            living.rotationYawHead = living.rotationYaw;
            living.renderYawOffset = living.rotationYaw;
            living.onSpawnWithEgg(null);
            world.spawnEntityInWorld(living);
            living.playLivingSound();
            return living;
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
    
    @SideOnly(Side.CLIENT)
    public IIcon getIconFromDamageForRenderPass(final int par1, final int par2) {
        return (par2 > 0) ? this.secondaryIcon : this.primaryIcon;
    }
    
    public void getSubItems(final Item par1, final CreativeTabs creativeTabs, final List list) {
        for (Integer integer : ItemSpawnEggRegular.eggColorsMap.keySet()) {
            list.add(new ItemStack(par1, 1, (int) integer));
        }
    }
    
    public void registerIcons(final IIconRegister iconRegister) {
        super.registerIcons(iconRegister);
        this.primaryIcon = iconRegister.registerIcon("spawn_egg");
        this.secondaryIcon = iconRegister.registerIcon("spawn_egg_overlay");
    }
    
    public static void addEgg(final Class<? extends Entity> clazz, final int color1, final int color2) {
        if (ItemSpawnEggRegular.eggColorsMap.containsKey(clazz)) {
            throw new IllegalArgumentException("Mapping for that entity exists already!");
        }
        final EntityRegistry.EntityRegistration registration = EntityRegistry.instance().lookupModSpawn(clazz, false);
        ItemSpawnEggRegular.eggColorsMap.put(registration.getModEntityId(), new EggColors(color1, color2));
    }
    
    static {
        ItemSpawnEggRegular.eggColorsMap = new HashMap<>();
    }
    
    protected static class EggColors
    {
        private final int primaryColor;
        private final int secondaryColor;
        
        public EggColors(final int color1, final int color2) {
            this.primaryColor = color1;
            this.secondaryColor = color2;
        }
    }
}
