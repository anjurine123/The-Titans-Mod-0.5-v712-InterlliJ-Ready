// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.common.configs;

import net.minecraft.theTitans.init.RenderTheTitans;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import net.minecraft.theTitans.init.TitanItems;
import net.minecraft.block.Block;
import java.util.Map;
import net.minecraft.theTitans.init.TitanBlocks;
import net.minecraft.theTitans.TheTitans;

public class TitanConfig
{
    private static int oldTextures;
    public static int debug;
    public static int quality;
    public static int textures;
    public static int barTextures;
    public static boolean isAntiCheat;
    public static int difficulty;
    public static boolean useTitanBar;
    public static boolean useTitanBarPerm;
    public static int spawnProtection;
    public static int spawnSeparation;
    public static int minionLimit;
    public static boolean enableProgression;
    public static boolean unitedMobs;
    public static double witherHealth;
    public static double enderDragonHealth;
    public static int allianceCooldownDuration;
    public static double allianceRejectionChance;
    
    public static void load() {
        TheTitans.config.load();
        TitanConfig.debug = TheTitans.config.get("general", "Debug", 0, TheTitans.translate("config", "integer.debug", new Object[0]), 0, 2).getInt();
        TheTitans.logger.showDebug = TitanConfig.debug;
        TitanConfig.quality = TheTitans.config.get("general", "Quality", 0, TheTitans.translate("config", "integer.quality", new Object[0]), 0, 10).getInt();
        TitanConfig.textures = TheTitans.config.get("general", "Texture Set", 1, TheTitans.translate("config", "integer.textures", new Object[0]), 0, TheTitans.TEXTURES.length - 1).getInt();
        if (TitanConfig.textures != TitanConfig.oldTextures) {
            TheTitans.reloadTextures();
        }
        TitanConfig.oldTextures = TitanConfig.textures;
        TitanConfig.isAntiCheat = TheTitans.config.get("general", "Enable Anti Cheat", true, TheTitans.translate("config", "boolean.anticheat", new Object[0])).getBoolean();
        TitanConfig.enableProgression = TheTitans.config.get("general", "Enable Progression Multiplier", true, TheTitans.translate("config", "boolean.progressionmulti", new Object[0])).getBoolean();
        TitanConfig.unitedMobs = TheTitans.config.get("general", "Enable The United Realms of Minecraftia", false, TheTitans.translate("config", "boolean.urm", new Object[0])).getBoolean();
        TitanConfig.allianceCooldownDuration = TheTitans.config.get("general", "Titan Alliance Cooldown", 100, TheTitans.translate("config", "integer.mob.alliancecooldownduration", new Object[0])).getInt();
        TitanConfig.allianceRejectionChance = TheTitans.config.get("general", "Titan Alliance Rejection Chance", 0.2, TheTitans.translate("config", "double.mob.alliancerejectionchance", new Object[0]), 0.0, 1.0).getDouble();
        TheTitans.config.getCategory("client").setComment(TheTitans.translate("config", "title.client", new Object[0]));
        TheTitans.config.getCategory("blocks").setComment(TheTitans.translate("config", "title.blocks", new Object[0]));
        TheTitans.config.getCategory("items").setComment(TheTitans.translate("config", "title.items", new Object[0]));
        TheTitans.config.getCategory("mobs").setComment(TheTitans.translate("config", "title.mobs", new Object[0]));
        TheTitans.config.getCategory("misc").setShowInGui(TitanConfig.isAntiCheat).setComment(TheTitans.translate("config", "title.misc", new Object[0]));
        TitanConfig.useTitanBar = TheTitans.config.get("client", "Enable Custom Health Bar", true, TheTitans.translate("config", "boolean.client.healthbar", new Object[0])).getBoolean();
        TitanConfig.useTitanBarPerm = TheTitans.config.get("client", "Permanent Custom Health Bar", false, TheTitans.translate("config", "boolean.client.permhealthbar", new Object[0])).setShowInGui(TitanConfig.useTitanBar).getBoolean();
        TitanConfig.barTextures = TheTitans.config.get("client", "Titan Gui Textures", 0, TheTitans.translate("config", "int.client.healthbar", new Object[0]), 0, 2).setShowInGui(TitanConfig.useTitanBar).getInt();
        TitanConfig.spawnProtection = TheTitans.config.get("mobs", "Titan Spawn Range", 1500, TheTitans.translate("config", "integer.mob.spawnprotection", new Object[0])).getInt();
        TitanConfig.spawnSeparation = TheTitans.config.get("mobs", "Titan Spawn Separation", 600, TheTitans.translate("config", "integer.mob.spawnseparation", new Object[0])).getInt();
        TitanConfig.witherHealth = TheTitans.config.get("mobs", "Wither's Health", 3750.0, TheTitans.translate("config", "double.mob.witherhealth", new Object[0])).getDouble();
        TitanConfig.enderDragonHealth = TheTitans.config.get("mobs", "Ender Dragon's Health", 14000.0, TheTitans.translate("config", "double.mob.enderdragonhealth", new Object[0])).getDouble();
        TitanConfig.minionLimit = TheTitans.config.get("mobs", "Minion Limit", -1, TheTitans.translate("config", "integer.mob.minionlimit", new Object[0])).setShowInGui(!TitanConfig.isAntiCheat).getInt();
        TitanConfig.difficulty = TheTitans.config.get("general", "Difficulty", 0, TheTitans.translate("config", "integer.difficulty", new Object[0]), 0, 7).getInt();
        for (final Map.Entry<Block, Boolean> entry : TitanBlocks.blockRegistry.keySet()) {
            TitanBlocks.blockRegistry.set(entry.getKey(), TheTitans.config.get("blocks", "Enable Block " + entry.getKey().getLocalizedName(), true, TheTitans.translate("config", "boolean.blocks.enable", entry.getKey().getLocalizedName())).setRequiresMcRestart(true).getBoolean());
        }
        for (final Map.Entry<Item, Boolean> entry2 : TitanItems.itemRegistry.keySet()) {
            TitanItems.itemRegistry.set(entry2.getKey(), TheTitans.config.get("items", "Enable Item " + entry2.getKey().getItemStackDisplayName(new ItemStack(entry2.getKey())), true, TheTitans.translate("config", "boolean.items.enable", entry2.getKey().getItemStackDisplayName(new ItemStack(entry2.getKey())))).setRequiresMcRestart(true).getBoolean());
        }
        for (int id = 0; id < RenderTheTitans.entityRegistry.size(); ++id) {
            for (final Map.Entry<Object[], Object[]> entry3 : RenderTheTitans.entityRegistry.entrySet()) {
                if (id == (int)entry3.getKey()[0]) {
                    final String name = ((Class<?>)entry3.getKey()[1]).getSimpleName().toLowerCase().substring(6);
                    TheTitans.config.getCategory("mobs." + name).setShowInGui(TitanConfig.isAntiCheat).setComment(TheTitans.translate("config", "enable.mobs", name));
                    final Object[] values = { TheTitans.config.get("mobs." + name, "Max Health", 1.0, TheTitans.translate("config", "double.mob.maxhealth", name)).getDouble(), TheTitans.config.get("mobs." + name, "Damage", 1.0, TheTitans.translate("config", "double.mob.damage", name)).getDouble(), TheTitans.config.get("mobs." + name, "Armor", 1.0, TheTitans.translate("config", "double.mob.armor", name)).getDouble() };
                    RenderTheTitans.entityRegistry.set((int)entry3.getKey()[0], values);
                    break;
                }
            }
        }
        TheTitans.TitansFFAMode = TheTitans.config.get("general", "Enable Free For All Mode", false, TheTitans.translate("config", "boolean.ffa", new Object[0])).getBoolean();
        TheTitans.SnowGolemMinionSpawnrate = TheTitans.config.get("mobs", "Snow Golem Spawnrate", 100, TheTitans.translate("config", "integer.mob.spawnrate.snowgolem", new Object[0])).setShowInGui(!TitanConfig.isAntiCheat).getInt();
        TheTitans.SlimeTitanMinionSpawnrate = TheTitans.config.get("mobs", "Slime Minion Spawnrate", 30, TheTitans.translate("config", "integer.mob.spawnrate.slime", new Object[0])).setShowInGui(!TitanConfig.isAntiCheat).getInt();
        TheTitans.MagmaCubeTitanMinionSpawnrate = TheTitans.config.get("mobs", "Magma Cube Minion Spawnrate", 30, TheTitans.translate("config", "integer.mob.spawnrate.magmacube", new Object[0])).setShowInGui(!TitanConfig.isAntiCheat).getInt();
        TheTitans.OmegafishMinionSpawnrate = TheTitans.config.get("mobs", "Silverfish Minion Spawnrate", 40, TheTitans.translate("config", "integer.mob.spawnrate.silverfish", new Object[0])).setShowInGui(!TitanConfig.isAntiCheat).getInt();
        TheTitans.CaveSpiderTitanMinionSpawnrate = TheTitans.config.get("mobs", "Cave Spider Minion Spawnrate", 60, TheTitans.translate("config", "integer.mob.spawnrate.cavespider", new Object[0])).setShowInGui(!TitanConfig.isAntiCheat).getInt();
        TheTitans.SpiderTitanMinionSpawnrate = TheTitans.config.get("mobs", "Spider Minion Spawnrate", 50, TheTitans.translate("config", "integer.mob.spawnrate.spider", new Object[0])).setShowInGui(!TitanConfig.isAntiCheat).getInt();
        TheTitans.ZombieTitanMinionSpawnrate = TheTitans.config.get("mobs", "Zombie Minion Spawnrate", 20, TheTitans.translate("config", "integer.mob.spawnrate.zombie", new Object[0])).setShowInGui(!TitanConfig.isAntiCheat).getInt();
        TheTitans.SkeletonTitanMinionSpawnrate = TheTitans.config.get("mobs", "Skeleton Minion Spawnrate", 60, TheTitans.translate("config", "integer.mob.spawnrate.skeleton", new Object[0])).setShowInGui(!TitanConfig.isAntiCheat).getInt();
        TheTitans.CreeperTitanMinionSpawnrate = TheTitans.config.get("mobs", "Creeper Minion Spawnrate", 60, TheTitans.translate("config", "integer.mob.spawnrate.creeper", new Object[0])).setShowInGui(!TitanConfig.isAntiCheat).getInt();
        TheTitans.PigZombieTitanMinionSpawnrate = TheTitans.config.get("mobs", "Pig Zombie Minion Spawnrate", 60, TheTitans.translate("config", "integer.mob.spawnrate.pigzombie", new Object[0])).setShowInGui(!TitanConfig.isAntiCheat).getInt();
        TheTitans.BlazeTitanMinionSpawnrate = TheTitans.config.get("mobs", "Blaze Minion Spawnrate", 40, TheTitans.translate("config", "integer.mob.spawnrate.blaze", new Object[0])).setShowInGui(!TitanConfig.isAntiCheat).getInt();
        TheTitans.GargoyleKingMinionSpawnrate = TheTitans.config.get("mobs", "Gargoyle Minion Spawnrate", 100, TheTitans.translate("config", "integer.mob.spawnrate.gargoyle", new Object[0])).setShowInGui(!TitanConfig.isAntiCheat).getInt();
        TheTitans.WitherSkeletonTitanMinionSpawnrate = TheTitans.config.get("mobs", "Wither Skeleton Minion Spawnrate", 40, TheTitans.translate("config", "integer.mob.spawnrate.witherskeleton", new Object[0])).setShowInGui(!TitanConfig.isAntiCheat).getInt();
        TheTitans.GhastTitanMinionSpawnrate = TheTitans.config.get("mobs", "Ghast Minion Spawnrate", 60, TheTitans.translate("config", "integer.mob.spawnrate.ghast", new Object[0])).setShowInGui(!TitanConfig.isAntiCheat).getInt();
        TheTitans.UltimaIronGolemMinionSpawnrate = TheTitans.config.get("mobs", "Iron Golem Minion Spawnrate", 100, TheTitans.translate("config", "integer.mob.spawnrate.irongolem", new Object[0])).setShowInGui(!TitanConfig.isAntiCheat).getInt();
        TheTitans.EnderColossusMinionSpawnrate = TheTitans.config.get("mobs", "Enderman Minion Spawnrate", 40, TheTitans.translate("config", "integer.mob.spawnrate.enderman", new Object[0])).setShowInGui(!TitanConfig.isAntiCheat).getInt();
        TheTitans.WitherzillaMinionSpawnrate = TheTitans.config.get("mobs", "Wither Minion Spawnrate", 20, TheTitans.translate("config", "integer.mob.spawnrate.wither", new Object[0])).setShowInGui(!TitanConfig.isAntiCheat).getInt();
        TheTitans.config.save();
    }
}
