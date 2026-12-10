// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans;

import net.minecraft.entity.titan.*;
import net.minecraft.theTitans.client.api.userInterface.GuiEventPreTitanTip;
import net.minecraft.theTitans.common.CommonProxy;
import net.minecraft.theTitans.common.TitanVars;
import net.minecraft.theTitans.ench.EnchantmentKnockup;
import net.minecraft.theTitans.ench.EnchantmentTitanSlayer;
import net.minecraft.theTitans.ench.EnchantmentShurakin;
import net.minecraft.theTitans.ench.EnchantmentUnstablility;
import net.minecraft.theTitans.ench.EnchantmentManiac;
import net.minecraft.theTitans.ench.EnchantmentFerocity;
import net.minecraft.theTitans.ench.EnchantmentDurability;
import net.minecraft.enchantment.EnumEnchantmentType;
import net.minecraft.stats.StatBasic;
import net.minecraft.theTitans.init.TitanBlocks;
import net.minecraft.theTitans.init.TitanFuels;
import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.titan.minion.EntityGiantZombieBetter;
import net.minecraft.entity.titan.minion.EntityZombieMinion;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.entity.boss.EntityWither;
import net.minecraft.entity.titan.minion.EntityWitherMinion;
import net.minecraft.entity.misc.EntityThinUndeadOther;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.titan.minion.EntityCreeperMinion;
import net.minecraft.entity.monster.EntitySpider;
import net.minecraft.entity.titan.minion.EntitySpiderMinion;
import net.minecraft.entity.monster.EntityGhast;
import net.minecraft.entity.titan.minion.EntityGhastMinion;
import net.minecraft.entity.monster.EntityBlaze;
import net.minecraft.entity.titan.minion.EntityBlazeMinion;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.titan.minion.EntityGhastGuard;
import net.minecraft.entity.misc.EntityUndeadOther;
import net.minecraft.entity.titan.minion.EntityPigZombieMinion;
import net.minecraft.entity.titan.minion.EntityEnderColossusCrystal;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.entity.misc.EntityEvilGolem;
import net.minecraft.entity.titan.minion.EntityDragonMinion;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.titan.minion.EntityEndermanMinion;
import net.minecraft.entity.passive.EntityAmbientCreature;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.EntityCreature;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraftforge.common.ChestGenHooks;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.init.Items;
import net.minecraft.util.WeightedRandomChestContent;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraft.item.ItemDoor;
import java.util.Calendar;
import net.minecraft.init.Blocks;
import net.minecraft.potion.PotionEffect;
import net.minecraft.entity.titan.minion.EntitySkeletonMinion;

import java.util.Objects;
import java.util.Random;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.boss.IBossDisplayData;
import net.minecraft.entity.passive.EntityChicken;
import net.minecraft.entity.titan.minion.EnumMinionType;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.monster.EntityGolem;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.monster.EntitySnowman;
import net.minecraft.entity.misc.EntityWitherTurretMortar;
import net.minecraft.entity.misc.EntityWitherTurretGround;
import net.minecraft.entity.misc.EntityWitherTurret;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.passive.EntityTameable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.effect.EntityWeatherEffect;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.item.EntityPainting;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraft.entity.item.EntityEnderPearl;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.Entity;
import net.mrbt0907.utils.Utils;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;
import java.util.Iterator;
import net.minecraft.theTitans.common.api.interfaces.IReloadable;
import net.minecraft.block.Block;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.titan.minion.IMinion;
import net.minecraft.util.MathHelper;
import net.minecraft.item.Item;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.theTitans.common.events.EventData;
import cpw.mods.fml.common.event.FMLServerStoppedEvent;
import net.minecraft.theTitans.common.commands.CommandDebug;
import net.minecraft.theTitans.common.commands.CommandClearMinions;
import net.minecraft.theTitans.common.commands.CommandEvent;
import net.minecraft.theTitans.common.commands.CommandTitans;
import cpw.mods.fml.common.event.FMLServerStartingEvent;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import net.minecraft.theTitans.world.SpawnEggOreGeneration;
import cpw.mods.fml.common.Loader;
import net.minecraft.theTitans.world.WorldGenMobs;
import net.minecraft.theTitans.world.WorldGenStuffs;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.client.Minecraft;
import net.minecraft.theTitans.common.events.TickHandler;
import cpw.mods.fml.common.FMLCommonHandler;
import net.minecraft.theTitans.common.events.WorldHandler;
import net.minecraftforge.common.MinecraftForge;
import cpw.mods.fml.common.registry.GameRegistry;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import net.minecraft.theTitans.world.WorldProviderNowhere;
import net.minecraftforge.common.DimensionManager;
import net.minecraft.theTitans.world.WorldProviderVoid;
import net.minecraft.theTitans.common.network.NetworkHandler;
import net.mrbt0907.utils.Maths;
import net.minecraft.theTitans.common.configs.TitanConfig;
import java.io.File;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.theTitans.world.BiomeGenNowhere;
import net.minecraft.theTitans.world.BiomeGenVoid;
import net.minecraft.stats.StatBase;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraftforge.common.config.Configuration;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.EnumRarity;
import net.minecraft.util.ResourceLocation;
import cpw.mods.fml.common.ModMetadata;
import cpw.mods.fml.common.SidedProxy;
import net.mrbt0907.utils.ReflectionHelper;
import net.mrbt0907.utils.DebugExtender;
import cpw.mods.fml.common.Mod;

@Mod(modid = TheTitans.MODID, name = TheTitans.MODNAME, version = TheTitans.VERSION, guiFactory = "net.minecraft.theTitans.client.TitanConfigGui")
public class TheTitans
{
    public static final String MODNAME = "The Titans Mod";
    public static final String MODID = "thetitans";
    public static final String VERSION = "indev-0.5";
    public static final String CLIENT = "net.minecraft.theTitans.client.ClientProxy";
    public static final String SERVER = "net.minecraft.theTitans.common.CommonProxy";
    public static final String[] TEXTURES;
    public static final TitanFuels theFuel;
    public static DebugExtender logger;
    public static ReflectionHelper reflect;
    @SidedProxy(clientSide = CLIENT, serverSide = SERVER)
    public static CommonProxy proxy;
    @Mod.Instance(MODID)
    public static TheTitans modInstance;
    @Mod.Metadata
    public static ModMetadata meta;
    public static final ResourceLocation genericTitanWhiteTexture32x64;
    public static final ResourceLocation genericTitanWhiteTexture64x64;
    public static final EnumRarity super_epic;
    public static final EnumRarity ultra_epic;
    public static final EnumRarity godly;
    public static final EnumRarity beyond_godly;
    public static final EnumRarity titan;
    public static final CreativeTabs titansTab;
    public static final CreativeTabs titanMaterialsTab;
    public static final CreativeTabs titanWeaponsTab;
    public static final CreativeTabs titanArmorsTab;
    public static final CreativeTabs titanToolsTab;
    public static final CreativeTabs titanBlocksTab;
    public static final CreativeTabs titanSpawnEggsTab;
    public static final CreativeTabs titanTitanSpawnEggsTab;
    public static Configuration config;
    public static final EnumCreatureAttribute GOD;
    public static final EnumCreatureAttribute TITAN;
    public static StatBase titansDefeatedStat;
    public static StatBase deathsTitansStat;
    public static final BiomeGenVoid voidland;
    public static final BiomeGenNowhere nowhere;
    public static final int VOID_DIMENSION_ID = 200;
    public static final int NOWHERE_DIMENSION_ID = 201;
    public static final Enchantment turretEnchant1;
    public static final Enchantment turretEnchant2;
    public static final Enchantment turretEnchant3;
    public static final Enchantment turretEnchant4;
    public static final Enchantment turretEnchant5;
    public static final Enchantment titanSlaying;
    public static final Enchantment hammer;
    public static int OmegafishMinionSpawnrate;
    public static int SpiderTitanMinionSpawnrate;
    public static int CaveSpiderTitanMinionSpawnrate;
    public static int SlimeTitanMinionSpawnrate;
    public static int MagmaCubeTitanMinionSpawnrate;
    public static int ZombieTitanMinionSpawnrate;
    public static int PigZombieTitanMinionSpawnrate;
    public static int SkeletonTitanMinionSpawnrate;
    public static int CreeperTitanMinionSpawnrate;
    public static int BlazeTitanMinionSpawnrate;
    public static int WitherSkeletonTitanMinionSpawnrate;
    public static int EnderColossusMinionSpawnrate;
    public static int GhastTitanMinionSpawnrate;
    public static int WitherzillaMinionSpawnrate;
    public static int UltimaIronGolemMinionSpawnrate;
    public static int GargoyleKingMinionSpawnrate;
    public static int SnowGolemMinionSpawnrate;
    public static boolean TitansFFAMode;
    public static final int woodColor = 16760906;
    public static final int boneColor = 14932681;
    public static final int copperColor = 16752711;
    public static final int tinColor = 15859711;
    public static final int bronzeColor = 16755043;
    public static final int silverColor = 16252927;
    public static final int leadColor = 8421504;
    public static final int ironColor = 16777215;
    public static final int pigironColor = 16748174;
    public static final int chromiumColor = 14475007;
    public static final int nickelColor = 15794140;
    public static final int steelColor = 13421772;
    public static final int diamondColor = 65521;
    public static final int emeraldColor = 65348;
    public static final int platinumColor = 14737663;
    public static final int sapphireColor = 40191;
    public static final int titaniumColor = 3739555;
    public static final int onyxColor = 1710618;
    public static final int rubyColor = 16722217;
    public static final int obsidianColor = 3944534;
    public static final int dragonColor = 1381407;
    public static final int demontiumColor = 204;
    public static final int harcadiumColor = 11796735;
    public static final int withreniumColor = 16776960;
    public static final int titanusColor = 8454018;
    public static final int voidColor = 0;

    public TheTitans() {
        if (FMLCommonHandler.instance().getSide().isClient()) {
            try {
                Class.forName("net.minecraft.theTitans.client.SoundLoadEventHandler").getMethod("register").invoke(null);
            }
            catch (Throwable throwable) {
                cpw.mods.fml.common.FMLLog.log(org.apache.logging.log4j.Level.WARN, throwable, "[TheTitans] Failed to register the sound reload handler");
            }
        }
    }
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        TheTitans.logger = new DebugExtender(event.getModLog(), (event.getSide() == Side.SERVER) ? null : MODID);
        TheTitans.reflect = new ReflectionHelper(TheTitans.logger);
        TheTitans.config = new Configuration(new File(event.getModConfigurationDirectory(), "titans/general.cfg"));
        TitanConfig.load();
        GuiEventPreTitanTip.init();
        info(TitanVars.preInit[Maths.random(9)]);
        debug("Pre Initialization started!");
        NetworkHandler.preInit();
        DimensionManager.registerProviderType(VOID_DIMENSION_ID, WorldProviderVoid.class, false);
        DimensionManager.registerDimension(VOID_DIMENSION_ID, VOID_DIMENSION_ID);
        DimensionManager.registerProviderType(NOWHERE_DIMENSION_ID, WorldProviderNowhere.class, false);
        DimensionManager.registerDimension(NOWHERE_DIMENSION_ID, NOWHERE_DIMENSION_ID);
        TheTitans.proxy.preInit(event);
        debug("Finished pre-init for The Titans!");
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        debug("Initialization started!");
        TheTitans.proxy.init(event);
        GameRegistry.registerFuelHandler(TheTitans.theFuel);
        MinecraftForge.EVENT_BUS.register(this);
        MinecraftForge.EVENT_BUS.register(new WorldHandler());
        if (event.getSide() == Side.SERVER) {
            FMLCommonHandler.instance().bus().register(new TickHandler(null));
        }
        else {
            FMLCommonHandler.instance().bus().register(new TickHandler(Minecraft.getMinecraft()));
        }
        TheTitans.proxy.registerRenders();
        Enchantment.addToBookList(TheTitans.turretEnchant1);
        Enchantment.addToBookList(TheTitans.turretEnchant2);
        Enchantment.addToBookList(TheTitans.turretEnchant3);
        Enchantment.addToBookList(TheTitans.turretEnchant4);
        Enchantment.addToBookList(TheTitans.turretEnchant5);
        Enchantment.addToBookList(TheTitans.titanSlaying);
        Enchantment.addToBookList(TheTitans.hammer);
        BiomeGenBase.explorationBiomesList.remove(TheTitans.voidland);
        BiomeGenBase.explorationBiomesList.remove(TheTitans.nowhere);
        GameRegistry.registerWorldGenerator(new WorldGenStuffs(), 100);
        GameRegistry.registerWorldGenerator(new WorldGenMobs(), 10000);
        if (Loader.isModLoaded("OreSpawn")) {
            GameRegistry.registerWorldGenerator(new SpawnEggOreGeneration(), 100);
        }
        debug("Finished init for The Titans!");
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        debug("Post Initialization started!");
        TheTitans.proxy.registerRenderThings();
        TheTitans.proxy.registerItemRenderers();
        TheTitans.proxy.postInit(event);
        debug("Finished post-init for The Titans!");
        info(TitanVars.postInit[Maths.random(9)]);
    }
    
    @Mod.EventHandler
    public void serverLoad(final FMLServerStartingEvent event) {
        event.registerServerCommand(new CommandTitans());
        event.registerServerCommand(new CommandEvent());
        event.registerServerCommand(new CommandClearMinions());
        event.registerServerCommand(new CommandDebug());
    }
    
    @Mod.EventHandler
    public void serverStop(final FMLServerStoppedEvent event) {
        EventData.saveInstance = null;
    }
    
    public static boolean equipped(final EntityLivingBase entity, final Item item, int slot) {
        slot = MathHelper.clamp_int(slot, 0, 4);
        final int fixedSlot = (slot == 0) ? 0 : (5 - slot);
        return entity != null && item != null && entity.getEquipmentInSlot(fixedSlot) != null && entity.getEquipmentInSlot(fixedSlot).getItem().getUnlocalizedName().equals(item.getUnlocalizedName());
    }
    
    public static boolean equippedAll(final EntityLivingBase entity, final Item... items) {
        return equippedAll(entity, false, items);
    }
    
    public static boolean equippedAll(final EntityLivingBase entity, final boolean countHeld, final Item... items) {
        if (entity != null) {
            for (int i = countHeld ? 0 : 1; i < items.length && i < 5; ++i) {
                final int fixedSlot = countHeld ? ((i == 0) ? 0 : (5 - i)) : (4 - i);
                if (entity.getEquipmentInSlot(fixedSlot) == null || !entity.getEquipmentInSlot(fixedSlot).getItem().getUnlocalizedName().equals(items[i].getUnlocalizedName())) {
                    return false;
                }
            }
        }
        return true;
    }
    
    public static String getTextures() {
        return getTextures(null, null);
    }
    
    public static String getTextures(final String path) {
        return getTextures(null, path);
    }
    
    public static String getTextures(final String prefixPath, final String path) {
        return (path == null) ? TheTitans.TEXTURES[MathHelper.clamp_int(TitanConfig.textures, 0, TheTitans.TEXTURES.length - 1)] : ((prefixPath == null) ? (MODID + ":" + TheTitans.TEXTURES[MathHelper.clamp_int(TitanConfig.textures, 0, TheTitans.TEXTURES.length - 1)] + "/" + path) : (MODID + ":" + prefixPath + "/" + TheTitans.TEXTURES[MathHelper.clamp_int(TitanConfig.textures, 0, TheTitans.TEXTURES.length - 1)] + "/" + path));
    }
    
    public static void applyMinionColoringRobes(final IMinion minion) {
        switch (minion.getMinionType()) {
            case PRIEST: {
                GL11.glColor4f(0.654902f, 0.34509805f, 0.7019608f, 1.0f);
                break;
            }
            case ZEALOT: {
                GL11.glColor4f(0.007843138f, 0.85490197f, 0.85490197f, 1.0f);
                break;
            }
            case BISHOP: {
                GL11.glColor4f(0.007843138f, 0.85882354f, 0.007843138f, 1.0f);
                break;
            }
            case GUARDIAN: {
                GL11.glColor4f(1.0f, 1.0f, 0.007843138f, 1.0f);
                break;
            }
            case TEMPLAR: {
                GL11.glColor4f(1.0f, 0.007843138f, 0.007843138f, 1.0f);
                break;
            }
            case ARBITRATOR: {
                GL11.glColor4f(0.007843138f, 0.007843138f, 1.0f, 1.0f);
                break;
            }
            case GRANDMASTER: {
                GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
                break;
            }
            case LORD: {
                GL11.glColor4f(0.21568628f, 0.21568628f, 0.21568628f, 1.0f);
                break;
            }
            default: {
                GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
                break;
            }
        }
    }
    
    public static void applyMinionColoringShoes(final IMinion minion) {
        switch (minion.getMinionType()) {
            case TEMPLAR: {
                GL11.glColor4f(0.0f, 0.047058824f, 1.0f, 1.0f);
                break;
            }
            case ARBITRATOR: {
                GL11.glColor4f(1.0f, 0.0f, 0.0f, 1.0f);
                break;
            }
            case GRANDMASTER: {
                GL11.glColor4f(0.63529414f, 0.63529414f, 0.63529414f, 1.0f);
                break;
            }
            case LORD: {
                GL11.glColor4f(0.0f, 0.0f, 0.0f, 1.0f);
                break;
            }
            default: {
                GL11.glColor4f(0.41960785f, 0.41960785f, 0.41960785f, 1.0f);
                break;
            }
        }
    }
    
    public static void reloadTextures() {
        info("Reloading resource locations...");
        final Iterator<?> registryItems = Item.itemRegistry.iterator();
        final Iterator<?> registryBlocks = Block.blockRegistry.iterator();
        while (registryItems.hasNext()) {
            final Object i = registryItems.next();
            if (i != null && IReloadable.class.isAssignableFrom(i.getClass())) {
                debug("Found reloadable Item " + ((Item)i).getUnlocalizedName().substring(5) + ". Reloading texture...");
                ((IReloadable)i).refreshTextures();
            }
        }
        while (registryBlocks.hasNext()) {
            final Object i = registryBlocks.next();
            if (i != null && IReloadable.class.isAssignableFrom(i.getClass())) {
                debug("Found reloadable Block " + ((Block)i).getUnlocalizedName().substring(5) + ". Reloading texture...");
                ((IReloadable)i).refreshTextures();
            }
        }
    }
    
    public static boolean isDifficulty(final World worldObj, final EnumDifficulty difficulty) {
        return isDifficulty(worldObj, difficulty, null);
    }
    
    public static boolean isDifficulty(final World worldObj, final EnumDifficulty difficultyMin, final EnumDifficulty difficultyMax) {
        final int min = (difficultyMin == null) ? 0 : difficultyMin.getDifficultyId();
        final int max = (difficultyMax == null) ? 3 : difficultyMax.getDifficultyId();
        return isDifficulty(getDifficulty(worldObj), min, max);
    }
    
    public static boolean isDifficulty(final int difficultyCur, final int difficultyMin, final int difficultyMax) {
        return difficultyMin <= difficultyMax && difficultyCur >= difficultyMin && difficultyCur <= difficultyMax;
    }
    
    public static int getMinionColors(final int type) {
        switch (type) {
            case 1: {
                return 10967219;
            }
            case 2: {
                return 187098;
            }
            case 3: {
                return 187138;
            }
            case 4: {
                return 16776962;
            }
            case 5: {
                return 16712194;
            }
            case 6: {
                return 1176;
            }
            case 7: {
                return 16777215;
            }
            case 8: {
                return 3618615;
            }
            default: {
                return 0;
            }
        }
    }
    
    public static int getMaxDifficulty() {
        return 3;
    }
    
    public static int getDifficulty(final World worldObj) {
        int difficulty = 0;
        if (worldObj.difficultySetting != null) {
            difficulty = worldObj.difficultySetting.getDifficultyId();
        }
        return (TitanConfig.difficulty > difficulty) ? TitanConfig.difficulty : difficulty;
    }
    
    public static EnumDifficulty getEnumDifficulty(final World worldObj) {
        return worldObj.difficultySetting;
    }
    
    public static String translate(final String category, final String key, final Object... variables) {
        final String value = Utils.translate((category + "." + MODID + "." + key).toLowerCase(), variables);
        if (value.equalsIgnoreCase(category + "." + MODID + "." + key)) {
            TheTitans.logger.addError("Localization key returned null: " + value + "=");
        }
        return value;
    }
    
    public static String translateMult(final String category, final String key, final int amount, final Object... variables) {
        final String value = Utils.translate((category + "." + MODID + "." + key).toLowerCase(), amount, variables);
        if (value.contains(category + "." + MODID + "." + key)) {
            TheTitans.logger.addError("Localization key returned null: " + value + "=");
        }
        return value;
    }
    
    public static boolean checkEntityBlacklist(final Entity entity, final boolean refinedCheck) {
        if (refinedCheck) {
            return entity != null && (entity instanceof EntityItem || entity instanceof EntityEnderPearl || entity instanceof EntityFallingBlock || entity instanceof EntityMinecart || entity instanceof EntityItemFrame || entity instanceof EntityPainting || entity instanceof EntityXPOrb || entity instanceof EntityWeatherEffect);
        }
        return entity != null && !(entity instanceof EntityLivingBase);
    }
    
    public static boolean checkFriendlyFire(final EntityPlayer player, final Entity entity, final boolean refinedCheck) {
        if (refinedCheck) {
            return entity != null && player != null && entity instanceof EntityLivingBase && player.ridingEntity != entity && player.riddenByEntity != entity && (player.isOnSameTeam((EntityLivingBase)entity) || (entity instanceof EntityTameable && ((((EntityTameable)entity).getOwner() != null && (((EntityTameable)entity).getOwner().isEntityEqual(player) || player.isOnSameTeam(((EntityTameable)entity).getOwner()))) || ((EntityTameable)entity).isTamed())) || (entity instanceof EntityIronGolem && ((EntityIronGolem)entity).isPlayerCreated()) || (entity instanceof EntityWitherTurret && ((EntityWitherTurret)entity).isPlayerCreated()) || (entity instanceof EntityWitherTurretGround && ((EntityWitherTurretGround)entity).isPlayerCreated()) || (entity instanceof EntityWitherTurretMortar && ((EntityWitherTurretMortar)entity).isPlayerCreated()) || (entity instanceof EntityGargoyle && ((EntityGargoyle)entity).isPlayerCreated()) || entity instanceof EntitySnowman || entity instanceof EntityVillager || (entity instanceof EntityHorse && ((EntityHorse)entity).isTame()));
        }
        return entity != null && player != null && entity instanceof EntityLivingBase && player.ridingEntity != entity && player.riddenByEntity != entity && (player.isOnSameTeam((EntityLivingBase)entity) || entity instanceof EntityTameable || entity instanceof EntityGolem || entity instanceof EntityVillager || entity instanceof EntityHorse || entity instanceof EntityAnimal);
    }
    
    public static boolean isHeraldLevel(final EnumMinionType minion) {
        return minion == EnumMinionType.TEMPLAR || minion == EnumMinionType.ARBITRATOR || minion == EnumMinionType.GRANDMASTER || minion == EnumMinionType.LORD || minion == EnumMinionType.DEMITITAN;
    }
    
    public static boolean isQuackos(final Entity duck) {
        return duck instanceof EntityChicken && duck instanceof IBossDisplayData;
    }
    
    public static EntityLiving spawnMobCreature(final String name, final World world, final double x, final double y, final double z) {
        if (world.isRemote) {
            return null;
        }
        final Entity var8 = EntityList.createEntityByName(name, world);
        if (!world.isRemote && var8 != null) {
            var8.setLocationAndAngles(x, y, z, world.rand.nextFloat() * 360.0f, 0.0f);
            world.spawnEntityInWorld(var8);
            return (EntityLiving)var8;
        }
        return null;
    }
    
    public static void conjureMinion(final String name, final World world, final double x, final double y, final double z, int type, int randomnumber, final Random random) {
        if (type <= 0) {
            type = 0;
        }
        if (randomnumber > 1) {
            randomnumber *= 1 + type * 2;
        }
        if ((randomnumber == 0 || random.nextInt(randomnumber) == 0) && !world.isRemote && world.difficultySetting != EnumDifficulty.PEACEFUL) {
            final EntityLiving living = spawnMobCreature("thetitans." + ((name.equals("WitherSkeletonMinion")) ? "SkeletonMinion" : name), world, x, y, z);
            if (name.equals("WitherSkeletonMinion") && living instanceof EntitySkeletonMinion) {
                ((EntitySkeletonMinion)living).setSkeletonType(1);
            }
            Objects.requireNonNull(living).onSpawnWithEgg(null);
            if (living instanceof IMinion) {
                ((IMinion)living).setMinionType(type);
            }
        }
    }
    
    public static void inflictPotionEffect(final EntityLivingBase target, final World world, final int potionid, int time, final int strength) {
        time *= 1 + world.difficultySetting.getDifficultyId();
        time *= 1 + strength;
        target.addPotionEffect(new PotionEffect(potionid, time * 20, strength));
    }
    
    public static void setLayer(final World world, final Block newblock, final int x, final int y, final int z, final int area) {
        for (int l1 = -area; l1 <= area; ++l1) {
            for (int i2 = -area; i2 <= area; ++i2) {
                final int j2 = x + l1;
                final int k = z + i2;
                final Block block = world.getBlock(j2, y, k);
                if (block != newblock && !world.isAirBlock(j2, y, k) && block != Blocks.end_stone) {
                    world.setBlock(j2, y, k, newblock);
                }
            }
        }
    }
    
    public static double adjustValueToProgressionSystem(final World world, final double value) {
        double postmps = 1.0;
        if (EventData.getBool(world, "PostWither")) {
            postmps += 0.25;
        }
        if (EventData.getBool(world, "PostDragon")) {
            postmps += 0.25;
        }
        if (EventData.getBool(world, "TemplarKilled")) {
            postmps += 0.5;
        }
        if (EventData.getBool(world, "ArbitratorKilled")) {
            postmps += 0.75;
        }
        if (EventData.getBool(world, "GrandmasterKilled")) {
            postmps += 1.25;
        }
        if (EventData.getBool(world, "PostLord")) {
            postmps += 2.0;
        }
        if (EventData.getBool(world, "PostOGTitan")) {
            postmps += 5.0;
        }
        if (EventData.getBool(world, "PostFirstTitan")) {
            postmps += 5.0;
        }
        if (EventData.getBool(world, "FirstLesserTitanDefeated")) {
            postmps += 5.0;
        }
        if (EventData.getBool(world, "FirstAverageTitanDefeated")) {
            postmps += 5.0;
        }
        if (EventData.getBool(world, "FirstGreaterTitanDefeated")) {
            postmps += 10.0;
        }
        if (EventData.getBool(world, "PostWitherzilla")) {
            postmps += 20.0;
        }
        if (EventData.getBool(world, "PostWitherzillaOmega")) {
            postmps += 40.0;
        }
        if (EventData.getBool(world, "PostExecutorDragon")) {
            postmps += 20.0;
        }
        if (EventData.getBool(world, "PostExecutorDragonOmega")) {
            postmps += 40.0;
        }
        switch (getDifficulty(world)) {
            case 0: {
                postmps *= 0.1;
                break;
            }
            case 1: {
                postmps *= 0.75;
                break;
            }
            case 3: {
                postmps *= 1.5;
                break;
            }
            case 4: {
                postmps *= 3.0;
                break;
            }
            case 5: {
                postmps *= 4.5;
                break;
            }
            case 6: {
                postmps *= 6.0;
                break;
            }
            case 7: {
                postmps *= 10.0;
                break;
            }
            default: {
                postmps *= 1.0;
                break;
            }
        }
        if (!TitanConfig.enableProgression) {
            postmps = 1.0;
        }
        return postmps * value;
    }
    
    public static void info(final String message) {
        TheTitans.logger.info(message);
    }
    
    public static void debug(final String message) {
        TheTitans.logger.debug(message);
    }
    
    public static void warn(final String message) {
        TheTitans.logger.warn(message);
    }
    
    public static void error(final String message, final Throwable e) {
        TheTitans.logger.error(message, e);
    }
    
    public static void fatal(final String message, final Throwable e) {
        TheTitans.logger.fatal(message, e);
    }
    
    public static boolean isApril1st(final World world) {
        final Calendar calendar = world.getCurrentDate();
        return calendar.get(Calendar.MONTH) + 1 == 4 && calendar.get(Calendar.DATE) == 1;
    }
    
    public static float getBonusDamageVSGiantMobs(final boolean isTitan) {
        return isTitan ? 9.9999998E10f : 100.0f;
    }
    
    public static void generateDoor(final World world, final Block door, final int x, final int y, final int z, final int facing) {
        ItemDoor.placeDoorBlock(world, x, y, z, facing, door);
    }
    
    public static void generateFurnace(final World world, final int x, final int y, final int z, final int facing) {
        final Random rand = new Random();
        world.setBlock(x, y, z, Blocks.furnace, facing, 2);
        world.setBlockMetadataWithNotify(x, y, z, facing, 2);
        final TileEntityFurnace tileentitychest = (TileEntityFurnace)world.getTileEntity(x, y, z);
        final WeightedRandomChestContent[] furnaceCoal = { new WeightedRandomChestContent(Items.coal, 0, 8, 16, 100) };
        final WeightedRandomChestContent[] furnaceCoalBlock = { new WeightedRandomChestContent(Item.getItemFromBlock(Blocks.coal_block), 0, 4, 8, 100) };
        final WeightedRandomChestContent[] furnaceMoltenFuel = { new WeightedRandomChestContent(TitanItems.moltenFuel, 0, 6, 12, 100) };
        final WeightedRandomChestContent[] furnaceMoltenFuelBlock = { new WeightedRandomChestContent(Item.getItemFromBlock(TitanBlocks.molten_fuel_block), 0, 2, 4, 100) };
        if (tileentitychest != null) {
            if (rand.nextInt(6) == 0) {
                if (rand.nextInt(2) == 0) {
                    WeightedRandomChestContent.generateChestContents(rand, furnaceMoltenFuelBlock, tileentitychest, 2);
                }
                else {
                    WeightedRandomChestContent.generateChestContents(rand, furnaceCoalBlock, tileentitychest, 2);
                }
            }
            else if (rand.nextInt(2) == 0) {
                WeightedRandomChestContent.generateChestContents(rand, furnaceMoltenFuel, tileentitychest, 2);
            }
            else {
                WeightedRandomChestContent.generateChestContents(rand, furnaceCoal, tileentitychest, 2);
            }
        }
    }
    
    public static void generateChest(final World world, final String chestgen, final int x, final int y, final int z, final int facing) {
        final Random rand = new Random();
        world.setBlock(x, y, z, Blocks.chest, facing, 2);
        world.setBlockMetadataWithNotify(x, y, z, facing, 2);
        final TileEntityChest tileentitychest = (TileEntityChest)world.getTileEntity(x, y, z);
        if (tileentitychest != null) {
            WeightedRandomChestContent.generateChestContents(rand, ChestGenHooks.getItems(chestgen, rand), tileentitychest, ChestGenHooks.getCount(chestgen, rand));
        }
    }
    
    public static void generateMobCage(final World world, final String mob, final int x, final int y, final int z) {
        world.setBlock(x, y, z, Blocks.mob_spawner, 0, 2);
        world.setBlockMetadataWithNotify(x, y, z, 0, 2);
        final TileEntityMobSpawner tileentitymobspawner = (TileEntityMobSpawner)world.getTileEntity(x, y, z);
        if (tileentitymobspawner != null) {
            tileentitymobspawner.func_145881_a().setEntityName(mob);
        }
    }
    
    public static void enactAprilFoolsShenanigans(final World world, final Entity mob) {
        if (isApril1st(world) && !mob.isDead && mob instanceof EntityCreature) {
            if (((EntityCreature)mob).getAttackTarget() == null) {
                ((EntityCreature)mob).setAttackTarget((EntityLivingBase)mob);
            }
            if (((EntityCreature)mob).getAITarget() == null) {
                ((EntityCreature)mob).setTarget(mob);
            }
            if (((EntityCreature)mob).getAttackTarget() != null && ((EntityCreature)mob).getAttackTarget() != mob) {
                ((EntityCreature)mob).setAttackTarget(null);
            }
            if (((EntityCreature)mob).getAITarget() != null && ((EntityCreature)mob).getAITarget() != mob) {
                ((EntityCreature)mob).setTarget(null);
            }
            if (!(mob instanceof IMob)) {
                ((EntityCreature)mob).setHealth(((EntityCreature)mob).getMaxHealth());
            }
        }
    }
    
    public static boolean isAMutant(final Entity entity) {
        return entity instanceof EntityLivingBase && (entity.getClass() == EntityList.stringToClassMapping.get("MutantCreatures.MutantZombie") || entity.getClass() == EntityList.stringToClassMapping.get("MutantCreatures.MutantSkeleton") || entity.getClass() == EntityList.stringToClassMapping.get("MutantCreatures.MutantCreeper") || entity.getClass() == EntityList.stringToClassMapping.get("MutantCreatures.MutantEnderman"));
    }
    
    public static boolean isAnOreSpawnBoss(final Entity entity) {
        return entity instanceof EntityLivingBase && (entity.getClass() == EntityList.stringToClassMapping.get("thetitans.OverlordScorpion") || entity.getClass() == EntityList.stringToClassMapping.get("thetitans.MethuselahKraken") || entity.getClass() == EntityList.stringToClassMapping.get("thetitans.BurningMobzilla") || entity.getClass() == EntityList.stringToClassMapping.get("The Kraken") || (entity.getClass() == EntityList.stringToClassMapping.get("Nightmare") && entity.getDataWatcher().getWatchableObjectInt(22) >= 20) || entity.getClass() == EntityList.stringToClassMapping.get("Mobzilla") || entity.getClass() == EntityList.stringToClassMapping.get("The King") || entity.getClass() == EntityList.stringToClassMapping.get("The Queen") || entity.getClass() == EntityList.stringToClassMapping.get("Basilisk") || entity.getClass() == EntityList.stringToClassMapping.get("CaterKiller") || entity.getClass() == EntityList.stringToClassMapping.get("Cephadrome") || entity.getClass() == EntityList.stringToClassMapping.get("Emperor Scorpion") || entity.getClass() == EntityList.stringToClassMapping.get("Hercules Beetle") || entity.getClass() == EntityList.stringToClassMapping.get("Hammerhead") || entity.getClass() == EntityList.stringToClassMapping.get("Leonopteryx") || entity.getClass() == EntityList.stringToClassMapping.get("Robo-Pounder") || entity.getClass() == EntityList.stringToClassMapping.get("Robo-Warrior") || entity.getClass() == EntityList.stringToClassMapping.get("Jeffery") || entity.getClass() == EntityList.stringToClassMapping.get("Jumpy Bug") || entity.getClass() == EntityList.stringToClassMapping.get("Nastysaurus") || entity.getClass() == EntityList.stringToClassMapping.get("T. Rex") || entity.getClass() == EntityList.stringToClassMapping.get("Triffid") || entity.getClass() == EntityList.stringToClassMapping.get("Molenoid") || entity.getClass() == EntityList.stringToClassMapping.get("Brutalfly") || entity.getClass() == EntityList.stringToClassMapping.get("Vortex") || entity.getClass() == EntityList.stringToClassMapping.get("Sea Viper") || entity.getClass() == EntityList.stringToClassMapping.get("Mantis") || (entity.getClass() == EntityList.stringToClassMapping.get("Crab") && entity.getDataWatcher().getWatchableObjectInt(21) == 100));
    }
    
    public static boolean isMythicalCreaturesBoss(final Entity entity) {
        return entity instanceof EntityLivingBase && (entity.getClass().getCanonicalName().startsWith("twilightsparkle.basic.mob.MyWindigo") || entity.getClass().getCanonicalName().startsWith("twilightsparkle.basic.mob.MyUrsaMAJOR") || entity.getClass().getCanonicalName().startsWith("twilightsparkle.basic.mob.MySpikezilla") || entity.getClass().getCanonicalName().startsWith("twilightsparkle.basic.mob.MyKingbowser") || entity.getClass().getCanonicalName().startsWith("twilightsparkle.basic.mob.MyFlameDragon") || entity.getClass().getCanonicalName().startsWith("twilightsparkle.basic.mob.MyArcticScorpion") || entity.getClass().getCanonicalName().startsWith("twilightsparkle.basic.mob.MyMLPHydra") || entity.getClass().getCanonicalName().startsWith("twilightsparkle.basic.mob.MyRainbowCentipede") || entity.getClass().getCanonicalName().startsWith("twilightsparkle.basic.mob.MyCrabzilla") || entity.getClass().getCanonicalName().startsWith("twilightsparkle.basic.mob.MyCragadile") || entity.getClass().getCanonicalName().startsWith("twilightsparkle.basic.mob.MySkullBoss") || entity.getClass().getCanonicalName().startsWith("twilightsparkle.basic.mob.MyThunderHooves") || entity.getClass().getCanonicalName().startsWith("twilightsparkle.basic.mob.MyIronWill") || entity.getClass().getCanonicalName().startsWith("twilightsparkle.basic.mob.MyYakPrince") || entity.getClass().getCanonicalName().startsWith("twilightsparkle.basic.mob.MyManticore"));
    }
    
    public static boolean isADudEntity(final Entity entity) {
        return !(entity instanceof EntityLivingBase) || isQuackos(entity) || entity instanceof EntityTitanSpirit || entity instanceof EntityAmbientCreature || entity.getClass().getCanonicalName().startsWith("danger.orespawn.GodzillaHead") || entity.getClass().getCanonicalName().startsWith("danger.orespawn.KingHead") || entity.getClass().getCanonicalName().startsWith("danger.orespawn.QueenHead") || entity.getClass().getCanonicalName().startsWith("danger.orespawn.RubberDuckey") || entity.getClass().getCanonicalName().startsWith("danger.orespawn.Cockateil") || entity.getClass().getCanonicalName().startsWith("danger.orespawn.StinkBug") || entity.getClass().getCanonicalName().startsWith("danger.orespawn.RockBase") || entity.getClass().getCanonicalName().startsWith("danger.orespawn.EntityAnt") || entity.getClass().getCanonicalName().startsWith("danger.orespawn.Dragonfly") || entity.getClass().getCanonicalName().startsWith("danger.orespawn.Cricket") || entity.getClass().getCanonicalName().startsWith("danger.orespawn.Cockateil") || entity.getClass().getCanonicalName().startsWith("danger.orespawn.EntityRedAnt") || entity.getClass().getCanonicalName().startsWith("danger.orespawn.EntityRainbowAnt") || entity.getClass().getCanonicalName().startsWith("danger.orespawn.EntityUnstableAnt") || entity.getClass().getCanonicalName().startsWith("danger.orespawn.Termite") || entity.getClass().getCanonicalName().startsWith("danger.orespawn.Ghost") || entity.getClass().getCanonicalName().startsWith("danger.orespawn.GhostSkelly") || entity.getClass().getCanonicalName().startsWith("danger.orespawn.Elevator");
    }
    
    public static boolean isSameFaction(final Entity entity1, final Entity entity2) {
        return (isPlayerFaction(entity1) && isPlayerFaction(entity2)) || (TitanConfig.unitedMobs && entity1 instanceof IMob && entity2 instanceof IMob) || (isEnderFaction(entity1) && isEnderFaction(entity2)) || (isZombieFaction(entity1) && isZombieFaction(entity2)) || (isSkeletonFaction(entity1) && isSkeletonFaction(entity2)) || (isCreeperFaction(entity1) && isCreeperFaction(entity2)) || (isSpiderFaction(entity1) && isSpiderFaction(entity2)) || (isPigZombieFaction(entity1) && isPigZombieFaction(entity2)) || (isGhastFaction(entity1) && isGhastFaction(entity2)) || (isBlazeFaction(entity1) && isBlazeFaction(entity2));
    }
    
    public static boolean isPlayerFaction(final Entity entity) {
        return entity instanceof EntityPlayer || entity instanceof EntityVillager || (entity instanceof EntityTameable && ((EntityTameable)entity).isTamed()) || (entity instanceof EntityHorse && ((EntityHorse)entity).isTame()) || entity instanceof EntityGolem;
    }
    
    public static boolean isEnderFaction(final Entity entity) {
        return entity instanceof EntityEnderColossus || entity instanceof EntityEndermanMinion || entity instanceof EntityDragon || entity instanceof EntityDragonMinion || (entity instanceof EntityEvilGolem && ((EntityEvilGolem) entity).getVarientNames().equals("GolemEnder")) || entity.getClass() == EntityEnderman.class || entity instanceof EntityEnderColossusCrystal || entity.getClass() == EntityList.stringToClassMapping.get("Ender Knight") || entity.getClass() == EntityList.stringToClassMapping.get("Ender Reaper") || entity.getClass() == EntityList.stringToClassMapping.get("Emperor Scorpion") || entity.getClass() == EntityList.stringToClassMapping.get("MutantCreatures.MutantEnderman");
    }
    
    public static boolean isPigZombieFaction(final Entity entity) {
        return entity instanceof EntityPigZombieTitan || entity instanceof EntityPigZombieMinion || (entity instanceof EntityUndeadOther && ((EntityUndeadOther) entity).getVarientNames().equals("GoldenGuard")) || entity instanceof EntityGhastGuard || (entity instanceof EntityEvilGolem && ((EntityEvilGolem) entity).getVarientNames().equals("GoldenGuardian")) || entity.getClass() == EntityPigZombie.class;
    }
    
    public static boolean isBlazeFaction(final Entity entity) {
        return entity instanceof EntityBlazeTitan || entity instanceof EntityBlazeMinion || entity instanceof EntityBlaze;
    }
    
    public static boolean isGhastFaction(final Entity entity) {
        return entity instanceof EntityGhastTitan || entity instanceof EntityGhastMinion || entity instanceof EntityGhast;
    }
    
    public static boolean isSpiderFaction(final Entity entity) {
        return entity instanceof EntitySpiderTitan || entity instanceof EntitySpiderMinion || entity instanceof EntitySpider;
    }
    
    public static boolean isCreeperFaction(final Entity entity) {
        return entity instanceof EntityCreeperTitan || entity instanceof EntityCreeperMinion || entity instanceof EntityCreeper || entity.getClass() == EntityList.stringToClassMapping.get("MutantCreatures.MutantCreeper") || entity.getClass() == EntityList.stringToClassMapping.get("MutantCreatures.CreeperMinion");
    }
    
    public static boolean isSkeletonFaction(final Entity entity) {
        return entity instanceof EntitySkeletonTitan || entity instanceof EntitySkeletonMinion || entity instanceof EntityThinUndeadOther || entity instanceof EntityWitherMinion || (entity instanceof EntityEvilGolem && ((EntityEvilGolem) entity).getVarientNames().equals("GolemSkeletonWither")) || entity.getClass() == EntityWither.class || entity.getClass() == EntitySkeleton.class || entity.getClass() == EntityList.stringToClassMapping.get("MutantCreatures.MutantSkeleton");
    }
    
    public static boolean isZombieFaction(final Entity entity) {
        return entity instanceof EntityZombieTitan || entity instanceof EntityZombieMinion || (entity instanceof EntityUndeadOther && !((EntityUndeadOther) entity).getVarientNames().equals("GoldenGuard")) || entity instanceof EntityGiantZombieBetter || (entity instanceof EntityEvilGolem && ((EntityEvilGolem) entity).getVarientNames().equals("GolemZombie")) || entity.getClass() == EntityZombie.class || entity.getClass() == EntityList.stringToClassMapping.get("MutantCreatures.MutantZombie") || entity.getClass() == EntityList.stringToClassMapping.get("MutantCreatures.ZombieMinion");
    }
    
    static {
        TEXTURES = new String[] { "default", "new" };
        theFuel = new TitanFuels();
        genericTitanWhiteTexture32x64 = new ResourceLocation(MODID, "textures/entities/32x64_disintigration.png");
        genericTitanWhiteTexture64x64 = new ResourceLocation(MODID, "textures/entities/64x64_disintigration.png");
        super_epic = EnumHelper.addRarity("Super Epic", EnumChatFormatting.DARK_PURPLE, "Super Epic");
        ultra_epic = EnumHelper.addRarity("Ultra Epic", EnumChatFormatting.BLUE, "Ultra Epic");
        godly = EnumHelper.addRarity("Divine", EnumChatFormatting.DARK_BLUE, "Divine");
        beyond_godly = EnumHelper.addRarity("Divine+", EnumChatFormatting.DARK_RED, "Divine+");
        titan = EnumHelper.addRarity("Titan", EnumChatFormatting.GOLD, "Titan");
        titansTab = new CreativeTabs("thetitansItems") {
            public Item getTabIconItem() {
                return TitanItems.growthSerum;
            }
        };
        titanMaterialsTab = new CreativeTabs("thetitansMaterials") {
            public Item getTabIconItem() {
                return TitanItems.harcadium;
            }
        };
        titanWeaponsTab = new CreativeTabs("thetitansWeapons") {
            public Item getTabIconItem() {
                return TitanItems.ultimaBlade;
            }
        };
        titanArmorsTab = new CreativeTabs("thetitansArmor") {
            public Item getTabIconItem() {
                return TitanItems.harcadiumChestplate;
            }
        };
        titanToolsTab = new CreativeTabs("thetitansTools") {
            public Item getTabIconItem() {
                return TitanItems.harcadiumPickaxe;
            }
        };
        titanBlocksTab = new CreativeTabs("thetitansBlocks") {
            public Item getTabIconItem() {
                return Item.getItemFromBlock(TitanBlocks.harcadium_block);
            }
        };
        titanSpawnEggsTab = new CreativeTabs("thetitansEggs") {
            public Item getTabIconItem() {
                return TitanItems.eggIronGolemBetter;
            }
        };
        titanTitanSpawnEggsTab = new CreativeTabs("thetitansTitanEggs") {
            public Item getTabIconItem() {
                return TitanItems.eggWitherzilla;
            }
        };
        GOD = EnumHelper.addCreatureAttribute("GOD");
        TITAN = EnumHelper.addCreatureAttribute("TITAN");
        TheTitans.titansDefeatedStat = new StatBasic("stat.titansDefeated", new ChatComponentTranslation("stat.titansDefeated", new Object[0])).registerStat();
        TheTitans.deathsTitansStat = new StatBasic("stat.deathsTitan", new ChatComponentTranslation("stat.deathsTitans", new Object[0])).registerStat();
        voidland = (BiomeGenVoid)new BiomeGenVoid(169).setColor(986895).setBiomeName("Void Island").setDisableRain().setTemperatureRainfall(2.0f, 0.0f);
        nowhere = (BiomeGenNowhere)new BiomeGenNowhere(170).setColor(3278130).setBiomeName("The Nowhere").setDisableRain().setTemperatureRainfall(0.0f, 0.0f);
        turretEnchant1 = new EnchantmentDurability(249, new ResourceLocation("healing"), 10, EnumEnchantmentType.weapon);
        turretEnchant2 = new EnchantmentFerocity(250, new ResourceLocation("damage"), 10, EnumEnchantmentType.weapon);
        turretEnchant3 = new EnchantmentManiac(251, new ResourceLocation("shootingSpeed"), 5, EnumEnchantmentType.weapon);
        turretEnchant4 = new EnchantmentUnstablility(252, new ResourceLocation("explosivePower"), 2, EnumEnchantmentType.weapon);
        turretEnchant5 = new EnchantmentShurakin(253, new ResourceLocation("skullSpeed"), 1, EnumEnchantmentType.weapon);
        titanSlaying = new EnchantmentTitanSlayer(254, new ResourceLocation("titankiller"), 10);
        hammer = new EnchantmentKnockup(255, new ResourceLocation("hammer"), 5);
    }
}
