// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.init;

import net.minecraft.theTitans.TheTitans;
import net.minecraft.theTitans.blocks.BlockPleasantBladeCrop;
import net.minecraft.theTitans.blocks.BlockMalgrumCrop;
import net.minecraft.theTitans.blocks.BlockMagicPumpkin;
import net.minecraft.theTitans.blocks.BlockAdamantiumBlock;
import net.minecraft.theTitans.blocks.BlockVoidBlock;
import net.minecraft.theTitans.blocks.BlockTitanusBlock;
import net.minecraft.theTitans.blocks.BlockWithreniumBlock;
import net.minecraft.theTitans.blocks.BlockHarcadiumBlock;
import net.minecraft.theTitans.blocks.BlockDemontiumBlock;
import net.minecraft.block.material.MapColor;
import net.minecraft.init.Items;
import net.minecraft.theTitans.blocks.BlockCorminium;
import net.minecraft.theTitans.blocks.BlockCompactBedrock;
import net.minecraft.block.material.Material;
import net.minecraft.theTitans.blocks.BlockNormal;
import net.minecraft.theTitans.blocks.BlockPerch;
import java.util.HashMap;
import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.theTitans.common.configs.TitanConfig;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.theTitans.blocks.BlockNormalOre;
import net.minecraft.theTitans.blocks.BlockAdamantiumOre;
import net.minecraft.theTitans.blocks.BlockVoidOre;
import net.minecraft.theTitans.blocks.BlockTitanusOre;
import net.minecraft.theTitans.blocks.BlockWithreniumOre;
import net.minecraft.theTitans.blocks.BlockHarcadiumOre;
import net.minecraft.theTitans.blocks.BlockDemontiumOre;
import net.minecraft.item.Item;
import net.minecraft.theTitans.blocks.BlockOreEgg;
import cpw.mods.fml.common.Loader;
import net.minecraft.init.Blocks;
import net.minecraft.theTitans.blocks.BlockNormalCompressed;
import java.util.Map;
import net.minecraft.block.Block;
import net.mrbt0907.utils.RegistryHelper;

public class TitanBlocks
{
    public static final RegistryHelper.Registry<Block, Boolean> blockRegistry;
    private static Map<Block, String> queuedDicts;
    public static final Block stoneperch;
    public static final Block sandstoneperch;
    public static final Block obsidianperch;
    public static final Block goldperch;
    public static final Block ironperch;
    public static final Block endstoneperch;
    public static final Block netherbrickperch;
    public static final Block netherite;
    public static final Block bedrock_block;
    public static final Block corminium;
    private static final Block[] baseBlocks;
    public static final Block[] jadeite_ore;
    public static final Block[] molten_fuel_ore;
    public static final Block[] pig_iron_ore;
    public static final Block[] ruby_ore;
    public static final Block[] onyx_ore;
    public static final Block[] sapphire_ore;
    public static final Block[] copper_ore;
    public static final Block[] tin_ore;
    public static final Block[] chromium_ore;
    public static final Block[] nickel_ore;
    public static final Block[] lead_ore;
    public static final Block[] silver_ore;
    public static final Block[] platinum_ore;
    public static final Block[] titanium_ore;
    public static final Block[] coal_ore;
    public static final Block[] iron_ore;
    public static final Block[] lapis_ore;
    public static final Block[] redstone_ore;
    public static final Block[] gold_ore;
    public static final Block[] diamond_ore;
    public static final Block[] emerald_ore;
    public static final Block copper_block;
    public static final Block tin_block;
    public static final Block bronze_block;
    public static final Block chromium_block;
    public static final Block nickel_block;
    public static final Block steel_block;
    public static final Block lead_block;
    public static final Block silver_block;
    public static final Block platinum_block;
    public static final Block titanium_block;
    public static final Block jadeite_block;
    public static final BlockNormalCompressed molten_fuel_block;
    public static final Block pig_iron_block;
    public static final Block onyx_block;
    public static final Block ruby_block;
    public static final Block sapphire_block;
    public static final Block[] demontium_ore;
    public static final Block[] harcadium_ore;
    public static final Block[] withrenium_ore;
    public static final Block[] titanus_ore;
    public static final Block[] void_ore;
    public static final Block[] adamantium_ore;
    public static final Block demontium_block;
    public static final Block harcadium_block;
    public static final Block withrenium_block;
    public static final Block titanus_block;
    public static final Block void_block;
    public static final Block adamantium_block;
    public static final Block magic_pumpkin;
    public static final Block malgrumCrop;
    public static final Block pleasantBladeCrop;
    public static Block MyOverlordScorpionPartSpawnBlock;
    public static Block MyOverlordScorpionSpawnBlock;
    public static Block MyMethuselahKrakenPartSpawnBlock;
    public static Block MyMethuselahKrakenSpawnBlock;
    public static Block MyBurningMobzillaPartSpawnBlock;
    public static Block MyBurningMobzillaSpawnBlock;
    
    public static void setup() {
        Blocks.bedrock.setCreativeTab(TheTitans.titanBlocksTab).setHardness(10000.0f).setHarvestLevel("pickaxe", 15);
        register(TitanBlocks.bedrock_block);
        register(TitanBlocks.corminium);
        register(TitanBlocks.stoneperch);
        register(TitanBlocks.sandstoneperch);
        register(TitanBlocks.obsidianperch);
        register(TitanBlocks.goldperch);
        register(TitanBlocks.ironperch);
        register(TitanBlocks.endstoneperch);
        register(TitanBlocks.netherbrickperch);
        register(TitanBlocks.magic_pumpkin);
        register(TitanBlocks.malgrumCrop);
        register(TitanBlocks.pleasantBladeCrop);
        register("netherite", TitanBlocks.netherite);
        register("oreCoal", TitanBlocks.coal_ore);
        register("oreMoltenFuel", TitanBlocks.molten_fuel_ore);
        register("oreTin", TitanBlocks.tin_ore);
        register("oreCopper", TitanBlocks.copper_ore);
        register("oreLapisLazuli", TitanBlocks.lapis_ore);
        register("oreRedstone", TitanBlocks.redstone_ore);
        register("oreIron", TitanBlocks.iron_ore);
        register("oreLead", TitanBlocks.lead_ore);
        register("orePigIron", TitanBlocks.pig_iron_ore);
        register("oreSilver", TitanBlocks.silver_ore);
        register("oreGold", TitanBlocks.gold_ore);
        register("oreChromium", TitanBlocks.chromium_ore);
        register("oreNickel", TitanBlocks.nickel_ore);
        register("oreDiamond", TitanBlocks.diamond_ore);
        register("oreEmerald", TitanBlocks.emerald_ore);
        register("oreSapphire", TitanBlocks.sapphire_ore);
        register("oreRuby", TitanBlocks.ruby_ore);
        register("oreOnyx", TitanBlocks.onyx_ore);
        register("orePlatinum", TitanBlocks.platinum_ore);
        register("oreTitanium", TitanBlocks.titanium_ore);
        register("oreJadeite", TitanBlocks.jadeite_ore);
        register("oreDemontium", TitanBlocks.demontium_ore);
        register("oreHarcadium", TitanBlocks.harcadium_ore);
        register("oreWithrenium", TitanBlocks.withrenium_ore);
        register("oreTitanus", TitanBlocks.titanus_ore);
        register("oreVoid", TitanBlocks.void_ore);
        register("oreAdamantium", TitanBlocks.adamantium_ore);
        register("blockMoltenFuel", TitanBlocks.molten_fuel_block);
        register("blockTin", TitanBlocks.tin_block);
        register("blockCopper", TitanBlocks.copper_block);
        register("blockBronze", TitanBlocks.bronze_block);
        register("blockChromium", TitanBlocks.chromium_block);
        register("blockMagnesium", TitanBlocks.nickel_block);
        register("blockLead", TitanBlocks.lead_block);
        register("blockPigIron", TitanBlocks.pig_iron_block);
        register("blockSilver", TitanBlocks.silver_block);
        register("blockSteel", TitanBlocks.steel_block);
        register("blockSapphire", TitanBlocks.sapphire_block);
        register("blockOnyx", TitanBlocks.onyx_block);
        register("blockRuby", TitanBlocks.ruby_block);
        register("blockPlatinum", TitanBlocks.platinum_block);
        register("blockTitanium", TitanBlocks.titanium_block);
        register("blockJadeite", TitanBlocks.jadeite_block);
        register("blockDemontium", TitanBlocks.demontium_block);
        register("blockHarcadium", TitanBlocks.harcadium_block);
        register("blockWithirenium", TitanBlocks.withrenium_block);
        register("blockTitanus", TitanBlocks.titanus_block);
        register("blockVoid", TitanBlocks.void_block);
        register("blockAdamantium", TitanBlocks.adamantium_block);
        if (Loader.isModLoaded("OreSpawn")) {
            TitanBlocks.MyOverlordScorpionPartSpawnBlock = new BlockOreEgg("oreoverlordscorpionpart");
            TitanBlocks.MyOverlordScorpionSpawnBlock = new BlockOreEgg("oreoverlordscorpion");
            TitanBlocks.MyMethuselahKrakenPartSpawnBlock = new BlockOreEgg("oreelderkrakenpart");
            TitanBlocks.MyMethuselahKrakenSpawnBlock = new BlockOreEgg("oreelderkraken");
            TitanBlocks.MyBurningMobzillaPartSpawnBlock = new BlockOreEgg("oregodzillaburningpart");
            TitanBlocks.MyBurningMobzillaSpawnBlock = new BlockOreEgg("oregodzillaburning");
            register(TitanBlocks.MyOverlordScorpionPartSpawnBlock);
            register(TitanBlocks.MyOverlordScorpionSpawnBlock);
            register(TitanBlocks.MyMethuselahKrakenPartSpawnBlock);
            register(TitanBlocks.MyMethuselahKrakenSpawnBlock);
            register(TitanBlocks.MyBurningMobzillaPartSpawnBlock);
            register(TitanBlocks.MyBurningMobzillaSpawnBlock);
        }
    }
    
    public static void preInit() {
        processRegistered();
        TitanBlocks.molten_fuel_block.setBurnTime(18000);
    }
    
    public static void init() {
        processQueued();
        TheTitans.theFuel.add(TitanBlocks.molten_fuel_block);
    }
    
    public static void postInit() {
        for (final Map.Entry<Block, Boolean> entry : TitanBlocks.blockRegistry.keySet()) {
            if (entry.getKey().getLocalizedName().equalsIgnoreCase(entry.getKey().getUnlocalizedName() + ".name")) {
                TheTitans.logger.addError("Localization key returned null: " + entry.getKey().getUnlocalizedName() + ".name=");
            }
        }
    }
    
    private static Block[] generateOres(final String materialName, final int toolMaterial, final float hardness, final float resistance, final Block... bases) {
        return generateOres(materialName, null, 1, toolMaterial, hardness, resistance, bases);
    }
    
    private static Block[] generateOres(final String materialName, final Item item, final int toolMaterial, final float hardness, final float resistance, final Block... bases) {
        return generateOres(materialName, item, 1, toolMaterial, hardness, resistance, bases);
    }
    
    private static Block[] generateOres(final String materialName, final Item item, final int amount, final int toolMaterial, final float hardness, final float resistance, Block... bases) {
        if (bases.length == 0) {
            bases = TitanBlocks.baseBlocks;
        }
        final Block[] ores = new Block[bases.length];
        for (int i = 0; i < bases.length; ++i) {
            ores[i] = newOre(bases[i], materialName, item, amount, toolMaterial, hardness, resistance);
        }
        return ores;
    }
    
    private static Block newOre(final Block base, final String materialName, final Item item, final int amount, final int toolMaterial, final float hardness, final float resistance) {
        final String lowerCase = materialName.toLowerCase();
        switch (lowerCase) {
            case "demontium": {
                return (item == null) ? new BlockDemontiumOre(base, materialName) : new BlockDemontiumOre(base, materialName).setItemDropped(item);
            }
            case "harcadium": {
                return (item == null) ? new BlockHarcadiumOre(base, materialName) : new BlockHarcadiumOre(base, materialName).setItemDropped(item);
            }
            case "withrenium": {
                return (item == null) ? new BlockWithreniumOre(base, materialName) : new BlockWithreniumOre(base, materialName).setItemDropped(item);
            }
            case "titanus": {
                return (item == null) ? new BlockTitanusOre(base, materialName) : new BlockTitanusOre(base, materialName).setItemDropped(item);
            }
            case "void": {
                return (item == null) ? new BlockVoidOre(base, materialName) : new BlockVoidOre(base, materialName).setItemDropped(item);
            }
            case "adamantium": {
                return (item == null) ? new BlockAdamantiumOre(base, materialName) : new BlockAdamantiumOre(base, materialName).setItemDropped(item);
            }
            default: {
                return (item == null) ? new BlockNormalOre(base, materialName, toolMaterial, hardness, resistance).setAmountDrop(amount) : new BlockNormalOre(base, materialName, toolMaterial, hardness, resistance).setItemDropped(item).setAmountDrop(amount);
            }
        }
    }
    
    private static void processQueued() {
        for (final Map.Entry<Block, String> entry : TitanBlocks.queuedDicts.entrySet()) {
            OreDictionary.registerOre(entry.getValue(), entry.getKey());
        }
        TitanBlocks.queuedDicts.clear();
    }
    
    private static void processRegistered() {
        TitanConfig.load();
        for (int id = 0; id < TitanBlocks.blockRegistry.size(); ++id) {
            for (final Map.Entry<Object[], Boolean> entry : TitanBlocks.blockRegistry.entrySet()) {
                if (id == (int)entry.getKey()[0]) {
                    if (entry.getValue()) {
                        GameRegistry.registerBlock((Block)entry.getKey()[1], ((Block)entry.getKey()[1]).getUnlocalizedName().substring(5));
                        break;
                    }
                    if (TitanBlocks.queuedDicts.containsKey(entry.getKey()[1])) {
                        TitanBlocks.queuedDicts.remove(entry.getKey()[1]);
                    }
                    break;
                }
            }
        }
    }
    
    private static void oreDict(final String oreDictionary, final Block... blocks) {
        for (final Block block : blocks) {
            if (block != null) {
                OreDictionary.registerOre(oreDictionary, block);
            }
        }
    }
    
    private static void register(final String oreDictionary, final Block... blocks) {
        register(blocks);
        for (final Block block : blocks) {
            if (block != null) {
                TitanBlocks.queuedDicts.put(block, oreDictionary);
            }
        }
    }
    
    private static void register(final Block... blocks) {
        for (final Block block : blocks) {
            if (block != null) {
                TitanBlocks.blockRegistry.add(block);
            }
        }
    }
    
    public static boolean exists(final Block block) {
        return TitanBlocks.blockRegistry.contains(block) || Block.blockRegistry.containsKey("thetitans:" + block.getUnlocalizedName().substring(5));
    }
    
    static {
        blockRegistry = new RegistryHelper.Registry<>(true);
        TitanBlocks.queuedDicts = new HashMap<>();
        stoneperch = new BlockPerch("stoneperch", "cobblestone", 1.5f, 10.0f);
        sandstoneperch = new BlockPerch("sandstoneperch", "sandstone_bottom", 0.8f, 5.0f);
        obsidianperch = new BlockPerch("obsidianperch", "obsidian", 50.0f, 2000.0f);
        goldperch = new BlockPerch("goldperch", "gold_block", 3.0f, 10.0f);
        ironperch = new BlockPerch("ironperch", "iron_block", 5.0f, 10.0f);
        endstoneperch = new BlockPerch("endstoneperch", "end_stone", 3.0f, 15.0f);
        netherbrickperch = new BlockPerch("netherbrickperch", "nether_brick", 2.0f, 10.0f);
        netherite = new BlockNormal("netherite", 0, 1.5f, 10.0f);
        bedrock_block = new BlockCompactBedrock(Material.rock, "bedrock_compact");
        corminium = new BlockCorminium(Material.rock, "corminium");
        baseBlocks = new Block[] { Blocks.stone, Blocks.end_stone, Blocks.netherrack, Blocks.obsidian, Blocks.bedrock, TitanBlocks.netherite, TitanBlocks.bedrock_block };
        jadeite_ore = generateOres("jadeite", TitanItems.jadeite, 8, 4.0f, 3500.0f, new Block[0]);
        molten_fuel_ore = generateOres("molten_fuel", TitanItems.moltenFuel, 0, 3.0f, 5.0f, new Block[0]);
        pig_iron_ore = generateOres("pig_iron", 1, 3.0f, 5.0f, new Block[0]);
        ruby_ore = generateOres("ruby", TitanItems.ruby, 2, 3.0f, 5.0f, new Block[0]);
        onyx_ore = generateOres("onyx", TitanItems.onyx, 2, 3.0f, 5.0f, new Block[0]);
        sapphire_ore = generateOres("sapphire", TitanItems.sapphire, 2, 3.0f, 5.0f, new Block[0]);
        copper_ore = generateOres("copper", 0, 3.0f, 5.0f, new Block[0]);
        tin_ore = generateOres("tin", 0, 3.0f, 5.0f, new Block[0]);
        chromium_ore = generateOres("chromium", 1, 3.0f, 5.0f, new Block[0]);
        nickel_ore = generateOres("nickel", 1, 3.0f, 5.0f, new Block[0]);
        lead_ore = generateOres("lead", 2, 5.0f, 5.0f, new Block[0]);
        silver_ore = generateOres("silver", 2, 5.0f, 10.0f, new Block[0]);
        platinum_ore = generateOres("platinum", 3, 5.0f, 15.0f, new Block[0]);
        titanium_ore = generateOres("titanium", 4, 5.0f, 20.0f, new Block[0]);
        coal_ore = generateOres("coal", Items.coal, 0, 3.0f, 5.0f, Blocks.end_stone, Blocks.netherrack, Blocks.obsidian, Blocks.bedrock, TitanBlocks.netherite, TitanBlocks.bedrock_block);
        iron_ore = generateOres("iron", 1, 3.0f, 5.0f, Blocks.end_stone, Blocks.netherrack, Blocks.obsidian, Blocks.bedrock, TitanBlocks.netherite, TitanBlocks.bedrock_block);
        lapis_ore = generateOres("lapis", 1, 3.0f, 5.0f, Blocks.end_stone, Blocks.netherrack, Blocks.obsidian, Blocks.bedrock, TitanBlocks.netherite, TitanBlocks.bedrock_block);
        redstone_ore = generateOres("redstone", Items.redstone, 5, 2, 3.0f, 5.0f, Blocks.end_stone, Blocks.netherrack, Blocks.obsidian, Blocks.bedrock, TitanBlocks.netherite, TitanBlocks.bedrock_block);
        gold_ore = generateOres("gold", 2, 3.0f, 5.0f, Blocks.end_stone, Blocks.netherrack, Blocks.obsidian, Blocks.bedrock, TitanBlocks.netherite, TitanBlocks.bedrock_block);
        diamond_ore = generateOres("diamond", Items.diamond, 2, 3.0f, 5.0f, Blocks.end_stone, Blocks.netherrack, Blocks.obsidian, Blocks.bedrock, TitanBlocks.netherite, TitanBlocks.bedrock_block);
        emerald_ore = generateOres("emerald", Items.emerald, 2, 3.0f, 5.0f, Blocks.end_stone, Blocks.netherrack, Blocks.obsidian, Blocks.bedrock, TitanBlocks.netherite, TitanBlocks.bedrock_block);
        copper_block = new BlockNormalCompressed(MapColor.redColor, "copper_block");
        tin_block = new BlockNormalCompressed(MapColor.grayColor, "tin_block");
        bronze_block = new BlockNormalCompressed(MapColor.brownColor, "bronze_block");
        chromium_block = new BlockNormalCompressed(MapColor.grayColor, "chromium_block");
        nickel_block = new BlockNormalCompressed(MapColor.grayColor, "nickel_block");
        steel_block = new BlockNormalCompressed(MapColor.grayColor, "steel_block");
        lead_block = new BlockNormalCompressed(MapColor.grayColor, "lead_block");
        silver_block = new BlockNormalCompressed(MapColor.silverColor, "silver_block");
        platinum_block = new BlockNormalCompressed(MapColor.silverColor, "platinum_block");
        titanium_block = new BlockNormalCompressed(MapColor.silverColor, "titanium_block");
        jadeite_block = new BlockNormalCompressed(MapColor.greenColor, "jadeite_block");
        molten_fuel_block = new BlockNormalCompressed(MapColor.redColor, "molten_fuel_block");
        pig_iron_block = new BlockNormalCompressed(MapColor.pinkColor, "pig_iron_block");
        onyx_block = new BlockNormalCompressed(MapColor.blackColor, "onyx_block");
        ruby_block = new BlockNormalCompressed(MapColor.redColor, "ruby_block");
        sapphire_block = new BlockNormalCompressed(MapColor.blueColor, "sapphire_block");
        demontium_ore = generateOres("demontium", 8, 20.0f, 2000.0f, Blocks.stone, Blocks.end_stone, Blocks.netherrack, Blocks.obsidian, Blocks.bedrock, TitanBlocks.netherite, TitanBlocks.bedrock_block);
        harcadium_ore = generateOres("harcadium", 0, 0.0f, 0.0f, Blocks.stone, Blocks.end_stone, Blocks.netherrack, Blocks.obsidian, Blocks.bedrock, TitanBlocks.netherite, TitanBlocks.bedrock_block);
        withrenium_ore = generateOres("withrenium", 0, 0.0f, 0.0f, Blocks.stone, Blocks.end_stone, Blocks.netherrack, Blocks.obsidian, Blocks.bedrock, TitanBlocks.netherite, TitanBlocks.bedrock_block);
        titanus_ore = generateOres("titanus", 0, 0.0f, 0.0f, Blocks.stone, Blocks.end_stone, Blocks.netherrack, Blocks.obsidian, Blocks.bedrock, TitanBlocks.netherite, TitanBlocks.bedrock_block);
        void_ore = generateOres("void", 0, 0.0f, 0.0f, Blocks.stone, Blocks.end_stone, Blocks.netherrack, Blocks.obsidian, Blocks.bedrock, TitanBlocks.netherite, TitanBlocks.bedrock_block);
        adamantium_ore = generateOres("adamantium", 0, 0.0f, 0.0f, Blocks.stone, Blocks.end_stone, Blocks.netherrack, Blocks.obsidian, Blocks.bedrock, TitanBlocks.netherite, TitanBlocks.bedrock_block);
        demontium_block = new BlockDemontiumBlock("demontium_block");
        harcadium_block = new BlockHarcadiumBlock("harcadium_block");
        withrenium_block = new BlockWithreniumBlock("withrenium_block");
        titanus_block = new BlockTitanusBlock("titanus_block");
        void_block = new BlockVoidBlock("void_block");
        adamantium_block = new BlockAdamantiumBlock("adamantium_block");
        magic_pumpkin = new BlockMagicPumpkin(false);
        malgrumCrop = new BlockMalgrumCrop();
        pleasantBladeCrop = new BlockPleasantBladeCrop();
    }
}
