// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.init;

import java.util.List;
import java.util.ArrayList;
import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.block.Block;
import cpw.mods.fml.common.Loader;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.theTitans.TheTitans;

public final class CraftingRecipes
{
    private static String[] recipePatterns;
    private static Item[] obsidianStuff;
    private static Item[] onyxStuff;
    private static Item[] sapphireStuff;
    private static Item[] boneStuff;
    private static Item[] copperStuff;
    private static Item[] tinStuff;
    private static Item[] bronzeStuff;
    private static Item[] silverStuff;
    private static Item[] leadStuff;
    private static Item[] steelStuff;
    private static Item[] platinumStuff;
    private static Item[] titaniumStuff;
    private static Item[] pigIronStuff;
    private static Item[] rubyStuff;
    private static Item[] demontiumStuff;
    private static Item[] harcadiumStuff;
    private static Item[] withreniumStuff;
    private static Item[] titanusStuff;
    private static Item[] voidStuff;
    
    public static void initCrafting() {
        smeltOre(TitanBlocks.copper_ore, TitanItems.copperIngot, 2);
        smeltOre(TitanBlocks.tin_ore, TitanItems.tinIngot, 2);
        smeltOre(TitanBlocks.chromium_ore, TitanItems.chromiumIngot, 3);
        smeltOre(TitanBlocks.nickel_ore, TitanItems.nickelIngot, 3);
        smeltOre(TitanBlocks.lead_ore, TitanItems.leadIngot, 3);
        smeltOre(TitanBlocks.silver_ore, TitanItems.silverIngot, 5);
        smeltOre(TitanBlocks.platinum_ore, TitanItems.platinumIngot, 10);
        smeltOre(TitanBlocks.titanium_ore, TitanItems.titanium_ingot, 10);
        smeltOre(TitanBlocks.coal_ore, Items.coal, 2);
        smeltOre(TitanBlocks.iron_ore, Items.iron_ingot, 2);
        smeltOre(TitanBlocks.gold_ore, Items.gold_ingot, 2);
        smeltOre(TitanBlocks.redstone_ore, Items.redstone, 3);
        smeltOre(TitanBlocks.diamond_ore, Items.diamond, 5);
        smeltOre(TitanBlocks.emerald_ore, Items.emerald, 5);
        smeltOre(TitanBlocks.jadeite_ore, TitanItems.jadeite, 5);
        smeltOre(TitanBlocks.molten_fuel_ore, TitanItems.moltenFuel, 2);
        smeltOre(TitanBlocks.pig_iron_ore, TitanItems.pigIronIngot, 2);
        smeltOre(TitanBlocks.ruby_ore, TitanItems.ruby, 5);
        smeltOre(TitanBlocks.sapphire_ore, TitanItems.sapphire, 5);
        smeltOre(TitanBlocks.onyx_ore, TitanItems.onyx, 5);
        smeltOre(TitanBlocks.demontium_ore, TitanItems.demontiumIngot, 50);
        smeltOre(TitanBlocks.titanus_ore, TitanItems.titanusIngot, 12000);
        craftingShaped(TitanBlocks.magic_pumpkin, " R ,RPR, R ", 'P', Blocks.pumpkin, 'R', Items.redstone);
        craftingShaped(TitanItems.sacredBow, "GDS,RDS,GAS", 'G', Items.gold_ingot, 'S', TitanItems.diamondString, 'D', Items.diamond, 'R', TitanItems.ruby, 'A', TitanItems.sapphire);
        craftingShaped(TitanItems.sacredSword, "GLG,LSL,DRA", 'G', Items.gold_ingot, 'L', TitanItems.steelIngot, 'S', TitanItems.titaniumSword, 'D', Items.diamond, 'R', TitanItems.ruby, 'A', TitanItems.sapphire);
        craftingShaped(TitanItems.eggIronGolemBetter, " P ,III, I ", 'P', TitanBlocks.magic_pumpkin, 'I', TitanBlocks.steel_block);
        craftingShaped(Blocks.torch, 6, "#,X", '#', TitanItems.moltenFuel, 'X', Items.stick);
        craftingShaped(Items.ender_pearl, 64, "HHH,H H,HHH", 'H', TitanItems.harcadiumWaflet);
        craftingShaped(TitanItems.goldenCookie, 1, 0, "GGG,GPG,GGG", 'G', Items.gold_ingot, 'P', Items.cookie);
        craftingShaped(TitanItems.goldenCookie, 1, 1, "GGG,GPG,GGG", 'G', Blocks.gold_block, 'P', Items.cookie);
        craftingShaped(TitanItems.goldenBread, 1, 0, "GGG,GPG,GGG", 'G', Items.gold_ingot, 'P', Items.bread);
        craftingShaped(TitanItems.goldenBread, 1, 1, "GGG,GPG,GGG", 'G', Blocks.gold_block, 'P', Items.bread);
        craftingShaped(TitanItems.goldenPotatoe, 1, 0, "GGG,GPG,GGG", 'G', Items.gold_ingot, 'P', Items.baked_potato);
        craftingShaped(TitanItems.goldenPotatoe, 1, 1, "GGG,GPG,GGG", 'G', Blocks.gold_block, 'P', Items.baked_potato);
        craftingShaped(TitanItems.goldenMelon, 1, 0, "GGG,GPG,GGG", 'G', Items.gold_ingot, 'P', Items.melon);
        craftingShaped(TitanItems.goldenMelon, 1, 1, "GGG,GPG,GGG", 'G', Blocks.gold_block, 'P', Items.melon);
        craftingShaped(TitanItems.goldenPumpkinPie, 1, 0, "GGG,GPG,GGG", 'G', Items.gold_ingot, 'P', Items.pumpkin_pie);
        craftingShaped(TitanItems.goldenPumpkinPie, 1, 1, "GGG,GPG,GGG", 'G', Blocks.gold_block, 'P', Items.pumpkin_pie);
        craftingShaped(TitanItems.diamondApple, 1, 0, "GGG,GPG,GGG", 'G', Items.diamond, 'P', Items.apple);
        craftingShaped(TitanItems.diamondApple, 1, 1, "GGG,GPG,GGG", 'G', Blocks.diamond_block, 'P', Items.apple);
        craftingShaped(TitanItems.diamondCookie, 1, 0, "GGG,GPG,GGG", 'G', Items.diamond, 'P', Items.cookie);
        craftingShaped(TitanItems.diamondCookie, 1, 1, "GGG,GPG,GGG", 'G', Blocks.diamond_block, 'P', Items.cookie);
        craftingShaped(TitanItems.diamondBread, 1, 0, "GGG,GPG,GGG", 'G', Items.diamond, 'P', Items.bread);
        craftingShaped(TitanItems.diamondBread, 1, 1, "GGG,GPG,GGG", 'G', Blocks.diamond_block, 'P', Items.bread);
        craftingShaped(TitanItems.diamondPotatoe, 1, 0, "GGG,GPG,GGG", 'G', Items.diamond, 'P', Items.baked_potato);
        craftingShaped(TitanItems.diamondPotatoe, 1, 1, "GGG,GPG,GGG", 'G', Blocks.diamond_block, 'P', Items.baked_potato);
        craftingShaped(TitanItems.diamondMelon, 1, 0, "GGG,GPG,GGG", 'G', Items.diamond, 'P', Items.melon);
        craftingShaped(TitanItems.diamondMelon, 1, 1, "GGG,GPG,GGG", 'G', Blocks.diamond_block, 'P', Items.melon);
        craftingShaped(TitanItems.diamondPumpkinPie, 1, 0, "GGG,GPG,GGG", 'G', Items.diamond, 'P', Items.pumpkin_pie);
        craftingShaped(TitanItems.diamondPumpkinPie, 1, 1, "GGG,GPG,GGG", 'G', Blocks.diamond_block, 'P', Items.pumpkin_pie);
        craftingShaped(TitanItems.jadeiteApple, 1, 0, "GGG,GPG,GGG", 'G', TitanItems.jadeite, 'P', Items.apple);
        craftingShaped(TitanItems.jadeiteApple, 1, 1, "GGG,GPG,GGG", 'G', TitanBlocks.jadeite_block, 'P', Items.apple);
        craftingShaped(TitanItems.jadeiteCookie, 1, 0, "GGG,GPG,GGG", 'G', TitanItems.jadeite, 'P', Items.cookie);
        craftingShaped(TitanItems.jadeiteCookie, 1, 1, "GGG,GPG,GGG", 'G', TitanBlocks.jadeite_block, 'P', Items.cookie);
        craftingShaped(TitanItems.jadeiteBread, 1, 0, "GGG,GPG,GGG", 'G', TitanItems.jadeite, 'P', Items.bread);
        craftingShaped(TitanItems.jadeiteBread, 1, 1, "GGG,GPG,GGG", 'G', TitanBlocks.jadeite_block, 'P', Items.bread);
        craftingShaped(TitanItems.jadeitePotato, 1, 0, "GGG,GPG,GGG", 'G', TitanItems.jadeite, 'P', Items.baked_potato);
        craftingShaped(TitanItems.jadeitePotato, 1, 1, "GGG,GPG,GGG", 'G', TitanBlocks.jadeite_block, 'P', Items.baked_potato);
        craftingShaped(TitanItems.jadeiteMelon, 1, 0, "GGG,GPG,GGG", 'G', TitanItems.jadeite, 'P', Items.melon);
        craftingShaped(TitanItems.jadeiteMelon, 1, 1, "GGG,GPG,GGG", 'G', TitanBlocks.jadeite_block, 'P', Items.melon);
        craftingShaped(TitanItems.jadeitePumpkinPie, 1, 0, "GGG,GPG,GGG", 'G', TitanItems.jadeite, 'P', Items.pumpkin_pie);
        craftingShaped(TitanItems.jadeitePumpkinPie, 1, 1, "GGG,GPG,GGG", 'G', TitanBlocks.jadeite_block, 'P', Items.pumpkin_pie);
        craftingShaped(TitanItems.growthSerum, 4, "RNR,FBF,GRG", 'R', Items.rotten_flesh, 'N', Items.nether_star, 'F', Items.fire_charge, 'B', Items.glass_bottle, 'G', Items.ghast_tear);
        craftingShaped(TitanItems.teleporter, "WWW,SSS, S ", 'W', new ItemStack(Items.skull, 1, 1), 'S', Blocks.soul_sand);
        craftingShaped(TitanItems.teleporter2, "GOG,ONO,GOG", 'G', Blocks.gold_block, 'O', Blocks.obsidian, 'N', Items.nether_star);
        craftingShaped(TitanItems.goodTurret, "S,O,B", 'S', new ItemStack(Items.skull, 1, 1), 'O', Blocks.obsidian, 'B', Blocks.bedrock);
        craftingShaped(TitanItems.goodTurret2, "SOS, B ", 'S', new ItemStack(Items.skull, 1, 1), 'O', Blocks.obsidian, 'B', Blocks.bedrock);
        craftingShaped(TitanItems.goodTurret3, " A ,NBN, G ", 'A', TitanItems.goodTurret, 'G', TitanItems.goodTurret2, 'B', Blocks.beacon, 'N', Items.nether_star);
        craftingShaped(TitanItems.chaff, 24, "PWP,WPW,PWP", 'P', Items.paper, 'W', Items.wheat);
        craftingShaped(TitanItems.harcadiumBow, " HS,H S, HS", 'S', 'H', TitanItems.diamondString, TitanItems.harcadium);
        craftingShaped(TitanItems.harcadiumArrow, 16, "H,D,F", 'H', TitanItems.harcadium, 'D', Items.diamond, 'F', Items.feather);
        craftingShaped(TitanItems.withreniumBow, " HS,H S, HS", 'S', 'H', TitanItems.diamondString, TitanItems.withrenium);
        craftingShaped(TitanItems.withreniumArrow, 16, "H,D,F", 'H', TitanItems.withrenium, 'D', Items.diamond, 'F', Items.feather);
        craftingShaped(TitanItems.voidBow, " HS,H S, HS", 'S', TitanItems.harcadiumWaflet, 'H', TitanItems.voidItem);
        craftingShaped(TitanItems.voidArrow, 16, "H,D,F", 'H', TitanItems.voidItem, 'D', TitanItems.harcadium, 'F', Items.feather);
        craftingShaped(TitanItems.adminiumAxe, "HH ,HD , D ", 'D', Blocks.bedrock, 'H', TitanBlocks.bedrock_block);
        craftingShaped(TitanItems.adminiumPickaxe, "HHH, D , D ", 'D', Blocks.bedrock, 'H', TitanBlocks.bedrock_block);
        craftingShaped(TitanItems.adminiumSpade, " H , D , D ", 'D', Blocks.bedrock, 'H', TitanBlocks.bedrock_block);
        craftingShaped(TitanItems.adminiumHoe, "HH , D , D ", 'D', Blocks.bedrock, 'H', TitanBlocks.bedrock_block);
        craftingShaped(TitanItems.adminiumSword, " H , H , D ", 'D', Blocks.bedrock, 'H', TitanBlocks.bedrock_block);
        craftingShaped(TitanItems.adminiumHelmet, "BBB,B B", 'B', TitanBlocks.bedrock_block);
        craftingShaped(TitanItems.adminiumChestplate, "H H,BVB,BBB", 'B', TitanBlocks.bedrock_block, 'V', TitanBlocks.void_block, 'H', TitanBlocks.harcadium_block);
        craftingShaped(TitanItems.adminiumLeggings, "BHB,B B,B B", 'B', TitanBlocks.bedrock_block, 'H', TitanBlocks.harcadium_block);
        craftingShaped(TitanItems.adminiumBoots, "B B,B B", 'B', TitanBlocks.bedrock_block);
        craftToolArmorSet(Items.bone, Items.stick, CraftingRecipes.boneStuff);
        craftToolArmorSet(TitanItems.copperIngot, Items.stick, CraftingRecipes.copperStuff);
        craftToolArmorSet(TitanItems.tinIngot, Items.stick, CraftingRecipes.tinStuff);
        craftToolArmorSet(TitanItems.bronzeIngot, Items.stick, CraftingRecipes.bronzeStuff);
        craftToolArmorSet(TitanItems.leadIngot, Items.stick, CraftingRecipes.leadStuff);
        craftToolArmorSet(TitanItems.silverIngot, Items.stick, CraftingRecipes.silverStuff);
        craftToolArmorSet(TitanItems.steelIngot, Items.stick, CraftingRecipes.steelStuff);
        craftToolArmorSet(TitanItems.sapphire, Items.stick, CraftingRecipes.sapphireStuff);
        craftToolArmorSet(TitanItems.onyx, Items.stick, CraftingRecipes.onyxStuff);
        craftToolArmorSet(Item.getItemFromBlock(Blocks.obsidian), Items.stick, CraftingRecipes.obsidianStuff);
        craftToolArmorSet(TitanItems.platinumIngot, Items.stick, CraftingRecipes.platinumStuff);
        craftToolArmorSet(TitanItems.titanium_ingot, Items.stick, CraftingRecipes.titaniumStuff);
        craftToolArmorSet(TitanItems.pigIronIngot, Items.stick, CraftingRecipes.pigIronStuff);
        craftToolArmorSet(TitanItems.ruby, Items.stick, CraftingRecipes.rubyStuff);
        craftToolArmorSet(TitanItems.demontiumIngot, Items.diamond, CraftingRecipes.demontiumStuff);
        craftToolArmorSet(Item.getItemFromBlock(TitanBlocks.harcadium_block), Items.diamond, CraftingRecipes.harcadiumStuff);
        craftToolArmorSet(Item.getItemFromBlock(TitanBlocks.withrenium_block), Items.diamond, CraftingRecipes.withreniumStuff);
        craftToolArmorSet(Item.getItemFromBlock(TitanBlocks.titanus_block), TitanItems.harcadium, CraftingRecipes.titanusStuff);
        craftToolArmorSet(Item.getItemFromBlock(TitanBlocks.void_block), TitanItems.harcadium, CraftingRecipes.voidStuff);
        if (Loader.isModLoaded("OreSpawn")) {
            craftingShapeless(TitanItems.OverlordScorpionEgg, 1, TitanBlocks.MyOverlordScorpionSpawnBlock, Items.water_bucket);
            craftingShapeless(TitanItems.MethuselahKrakenEgg, 1, TitanBlocks.MyMethuselahKrakenSpawnBlock, Items.water_bucket);
            craftingShapeless(TitanItems.BurningMobzillaEgg, 1, TitanBlocks.MyBurningMobzillaSpawnBlock, Items.water_bucket);
            craftingShaped(TitanBlocks.MyMethuselahKrakenSpawnBlock, "HHH,HHH,HHH", 'H', TitanBlocks.MyMethuselahKrakenPartSpawnBlock);
            craftingShaped(TitanBlocks.MyOverlordScorpionSpawnBlock, "HHH,HHH,HHH", 'H', TitanBlocks.MyOverlordScorpionPartSpawnBlock);
            craftingShaped(TitanBlocks.MyBurningMobzillaSpawnBlock, "HHH,HHH,HHH", 'H', TitanBlocks.MyBurningMobzillaPartSpawnBlock);
        }
        craftingShapeless(TitanItems.pleasantBladeBrew, 1, TitanItems.pleasantBladeLeaf, Items.glass_bottle, Items.carrot, Items.fermented_spider_eye);
        craftingShapeless(TitanItems.steelIngot, 3, TitanItems.chromiumIngot, TitanItems.nickelIngot, Items.iron_ingot, Items.coal);
        craftingShapeless(TitanItems.bronzeIngot, 10, TitanBlocks.copper_block, TitanItems.tinIngot);
        craftingShapeless(TitanItems.diamondString, 6, Items.string, Items.diamond);
        craftCompressedBlock(TitanBlocks.bedrock_block, Blocks.bedrock);
        craftCompressedBlock(TitanBlocks.void_block, TitanItems.voidItem);
        craftCompressedBlock(TitanBlocks.titanus_block, TitanItems.titanusIngot);
        craftCompressedBlock(TitanBlocks.withrenium_block, TitanItems.withrenium);
        craftCompressedBlock(TitanBlocks.harcadium_block, TitanItems.harcadium);
        craftCompressedBlock(TitanItems.harcadium, TitanItems.harcadiumNugget);
        craftCompressedBlock(TitanItems.harcadiumNugget, TitanItems.harcadiumWafer);
        craftCompressedBlock(TitanItems.harcadiumWafer, TitanItems.harcadiumWaflet);
        craftCompressedBlock(TitanBlocks.demontium_block, TitanItems.demontiumIngot);
        craftCompressedBlock(TitanBlocks.jadeite_block, TitanItems.jadeite);
        craftCompressedBlock(TitanBlocks.copper_block, TitanItems.copperIngot);
        craftCompressedBlock(TitanBlocks.tin_block, TitanItems.tinIngot);
        craftCompressedBlock(TitanBlocks.bronze_block, TitanItems.bronzeIngot);
        craftCompressedBlock(TitanBlocks.silver_block, TitanItems.silverIngot);
        craftCompressedBlock(TitanBlocks.lead_block, TitanItems.leadIngot);
        craftCompressedBlock(TitanBlocks.steel_block, TitanItems.steelIngot);
        craftCompressedBlock(TitanBlocks.chromium_block, TitanItems.chromiumIngot);
        craftCompressedBlock(TitanBlocks.nickel_block, TitanItems.nickelIngot);
        craftCompressedBlock(TitanBlocks.platinum_block, TitanItems.platinumIngot);
        craftCompressedBlock(TitanBlocks.titanium_block, TitanItems.titanium_ingot);
        craftCompressedBlock(TitanBlocks.molten_fuel_block, TitanItems.moltenFuel);
        craftCompressedBlock(TitanBlocks.pig_iron_block, TitanItems.pigIronIngot);
        craftCompressedBlock(TitanBlocks.ruby_block, TitanItems.ruby);
        craftCompressedBlock(TitanBlocks.sapphire_block, TitanItems.sapphire);
        craftCompressedBlock(TitanBlocks.onyx_block, TitanItems.onyx);
    }
    
    private static void smeltOre(final Block[] ores, final Item item) {
        smeltOre(ores, item, 1, 0);
    }
    
    private static void smeltOre(final Block[] ores, final Item item, final int exp) {
        smeltOre(ores, item, 1, exp);
    }
    
    private static void smeltOre(final Block[] ores, final Item item, final int amount, final int exp) {
        for (Block ore : ores) {
            if (ore != null) {
                GameRegistry.addSmelting(ore, new ItemStack(item, amount), (float) exp);
            }
        }
    }
    
    private static void craftingShapeless(final Object output, final int amount, final Object... input) {
        craftingShapeless(output, amount, 0, input);
    }
    
    private static void craftingShapeless(final Object output, final int amount, final int meta, final Object... input) {
        if (output == null) {
            TheTitans.warn("Recipe output is null. Skipping shaped recipe...");
            return;
        }
        if (!(output instanceof Item) && !(output instanceof Block)) {
            TheTitans.warn("Recipe output of " + output.getClass().getSimpleName() + " is not an instance of Item or Block. Skipping shaped recipe...");
            return;
        }
        if (output instanceof Item) {
            if (TitanItems.exists((Item) output)) {
                return;
            }
            for (final Object entry : input) {
                if (entry == null) {
                    return;
                }
                if (entry instanceof Item && TitanItems.exists((Item) entry)) {
                    return;
                }
                if (entry instanceof Block && !TitanBlocks.exists((Block)entry)) {
                    return;
                }
            }
            TheTitans.debug("Registering shapeless recipe for: " + ((Item)output).getUnlocalizedName() + ":" + meta);
            GameRegistry.addShapelessRecipe(new ItemStack((Item)output, amount, meta), input);
        }
        else {
            if (!TitanBlocks.exists((Block)output)) {
                return;
            }
            for (final Object entry : input) {
                if (entry != null) {
                    if (entry instanceof Item && TitanItems.exists((Item) entry)) {
                        return;
                    }
                    if (entry instanceof Block && !TitanBlocks.exists((Block)entry)) {
                        return;
                    }
                }
            }
            TheTitans.debug("Registering shapeless recipe for: " + ((Block)output).getUnlocalizedName() + ":" + meta);
            GameRegistry.addShapelessRecipe(new ItemStack((Block)output, amount, meta), input);
        }
    }
    
    private static void craftingShaped(final Object output, final String pattern, final Object... input) {
        craftingShaped(output, 1, 0, pattern, input);
    }
    
    private static void craftingShaped(final Object output, final int amount, final String pattern, final Object... input) {
        craftingShaped(output, amount, 0, pattern, input);
    }
    
    private static void craftingShaped(final Object output, final int amount, final int meta, final String pattern, final Object... input) {
        if (output == null) {
            TheTitans.warn("Recipe output is null. Skipping shaped recipe...");
            return;
        }
        if (!(output instanceof Item) && !(output instanceof Block)) {
            TheTitans.warn("Recipe output of " + output.getClass().getSimpleName() + " is not an instance of Item or Block. Skipping shaped recipe...");
            return;
        }
        if (output instanceof Item) {
            if (TitanItems.exists((Item) output)) {
                return;
            }
            TheTitans.debug("Registering shaped recipe for: " + ((Item)output).getUnlocalizedName() + ":" + meta);
        }
        else {
            if (!TitanBlocks.exists((Block)output)) {
                return;
            }
            TheTitans.debug("Registering shaped recipe for: " + ((Block)output).getUnlocalizedName() + ":" + meta);
        }
        String[] patterns = new String[3];
        final List<Character> indexes = new ArrayList<>();
        final List<Object> inputs = new ArrayList<>();
        final List<Object> recipe = new ArrayList<>();
        if (pattern == null) {
            TheTitans.warn("Pattern failed. Skipping shaped recipe for " + ((Item)output).getUnlocalizedName() + "...");
            return;
        }
        patterns = pattern.split(",");
        if (patterns.length == 0) {
            TheTitans.warn("Pattern failed. Skipping shaped recipe for " + ((Item)output).getUnlocalizedName() + "...");
            return;
        }
        recipe.add(patterns[0]);
        if (patterns.length > 1) {
            recipe.add(patterns[1]);
        }
        if (patterns.length > 2) {
            recipe.add(patterns[2]);
        }
        for (Object o : input) {
            if (o instanceof Character) {
                indexes.add((char) o);
            } else if (o instanceof ItemStack) {
                inputs.add(o);
            } else if (o instanceof Item) {
                inputs.add(o);
            } else if (o instanceof Block) {
                inputs.add(o);
            }
        }
        for (int i = 0; i < inputs.size(); ++i) {
            if (inputs.get(i) == null) {
                return;
            }
            if (inputs.get(i) instanceof Item && TitanItems.exists((Item) inputs.get(i))) {
                TheTitans.debug(((Item) inputs.get(i)).getUnlocalizedName() + " returned null. Skipping to registry of recipe...");
                return;
            }
            if (inputs.get(i) instanceof Block && !TitanBlocks.exists((Block) inputs.get(i))) {
                TheTitans.debug(((Block) inputs.get(i)).getUnlocalizedName() + " returned null. Skipping to registry of recipe...");
                return;
            }
            recipe.add(indexes.get(i));
            recipe.add(inputs.get(i));
        }
        if (!recipe.isEmpty()) {
            if (output instanceof Item) {
                GameRegistry.addShapedRecipe(new ItemStack((Item)output, amount, meta), recipe.toArray());
            }
            else if (output instanceof Block) {
                GameRegistry.addShapedRecipe(new ItemStack((Block)output, amount, meta), recipe.toArray());
            }
            else {
                TheTitans.warn("Recipe has failed to finalize. Skipping shaped recipe...");
            }
        }
    }
    
    private static void craftToolArmorSet(final Item ingot, final Item handle, final Item... list) {
        for (int i = 0; i < list.length; ++i) {
            craftingShaped(list[i], CraftingRecipes.recipePatterns[i], '#', handle, 'X', ingot);
        }
    }
    
    private static void craftCompressedBlock(final Object parentItem, final Object childItem) {
        final Item itemA = (parentItem instanceof Block) ? Item.getItemFromBlock((Block)parentItem) : ((parentItem instanceof Item) ? ((Item)parentItem) : null);
        final Item itemB = (childItem instanceof Block) ? Item.getItemFromBlock((Block)childItem) : ((childItem instanceof Item) ? ((Item)childItem) : null);
        if (itemA == null) {
            TheTitans.warn("Compressed recipe parentItem is not an item or block. Skipping shaped recipe...");
        }
        else if (itemB == null) {
            TheTitans.warn("Compressed recipe childItem is not an item or block. Skipping shaped recipe...");
        }
        craftingShapeless(itemA, 1, itemB, itemB, itemB, itemB, itemB, itemB, itemB, itemB, itemB);
        craftingShapeless(itemB, 9, itemA);
    }
    
    static {
        CraftingRecipes.recipePatterns = new String[] { "X,X,#", "XXX, # , # ", "X,#,#", "XX,X#, #", "XX, #, #", "XXX,X X", "X X,XXX,XXX", "XXX,X X,X X", "X X,X X" };
        CraftingRecipes.obsidianStuff = new Item[] { TitanItems.obsidianSword, TitanItems.obsidianPickaxe, TitanItems.obsidianSpade, TitanItems.obsidianAxe, TitanItems.obsidianHoe, TitanItems.obsidianHelmet, TitanItems.obsidianChestplate, TitanItems.obsidianLeggings, TitanItems.obsidianBoots };
        CraftingRecipes.onyxStuff = new Item[] { TitanItems.onyxSword, TitanItems.onyxPickaxe, TitanItems.onyxSpade, TitanItems.onyxAxe, TitanItems.onyxHoe, TitanItems.onyxHelmet, TitanItems.onyxChestplate, TitanItems.onyxLeggings, TitanItems.onyxBoots };
        CraftingRecipes.sapphireStuff = new Item[] { TitanItems.sapphireSword, TitanItems.sapphirePickaxe, TitanItems.sapphireSpade, TitanItems.sapphireAxe, TitanItems.sapphireHoe, TitanItems.sapphireHelmet, TitanItems.sapphireChestplate, TitanItems.sapphireLeggings, TitanItems.sapphireBoots };
        CraftingRecipes.boneStuff = new Item[] { TitanItems.boneSword, TitanItems.bonePickaxe, TitanItems.boneSpade, TitanItems.boneAxe, TitanItems.boneHoe, TitanItems.boneHelmet, TitanItems.boneChestplate, TitanItems.boneLeggings, TitanItems.boneBoots };
        CraftingRecipes.copperStuff = new Item[] { TitanItems.copperSword, TitanItems.copperPickaxe, TitanItems.copperSpade, TitanItems.copperAxe, TitanItems.copperHoe, TitanItems.copperHelmet, TitanItems.copperChestplate, TitanItems.copperLeggings, TitanItems.copperBoots };
        CraftingRecipes.tinStuff = new Item[] { TitanItems.tinSword, TitanItems.tinPickaxe, TitanItems.tinSpade, TitanItems.tinAxe, TitanItems.tinHoe, TitanItems.tinHelmet, TitanItems.tinChestplate, TitanItems.tinLeggings, TitanItems.tinBoots };
        CraftingRecipes.bronzeStuff = new Item[] { TitanItems.bronzeSword, TitanItems.bronzePickaxe, TitanItems.bronzeSpade, TitanItems.bronzeAxe, TitanItems.bronzeHoe, TitanItems.bronzeHelmet, TitanItems.bronzeChestplate, TitanItems.bronzeLeggings, TitanItems.bronzeBoots };
        CraftingRecipes.silverStuff = new Item[] { TitanItems.silverSword, TitanItems.silverPickaxe, TitanItems.silverSpade, TitanItems.silverAxe, TitanItems.silverHoe, TitanItems.silverHelmet, TitanItems.silverChestplate, TitanItems.silverLeggings, TitanItems.silverBoots };
        CraftingRecipes.leadStuff = new Item[] { TitanItems.leadSword, TitanItems.leadPickaxe, TitanItems.leadSpade, TitanItems.leadAxe, TitanItems.leadHoe, TitanItems.leadHelmet, TitanItems.leadChestplate, TitanItems.leadLeggings, TitanItems.leadBoots };
        CraftingRecipes.steelStuff = new Item[] { TitanItems.steelSword, TitanItems.steelPickaxe, TitanItems.steelSpade, TitanItems.steelAxe, TitanItems.steelHoe, TitanItems.steelHelmet, TitanItems.steelChestplate, TitanItems.steelLeggings, TitanItems.steelBoots };
        CraftingRecipes.platinumStuff = new Item[] { TitanItems.platinumSword, TitanItems.platinumPickaxe, TitanItems.platinumSpade, TitanItems.platinumAxe, TitanItems.platinumHoe, TitanItems.platinumHelmet, TitanItems.platinumChestplate, TitanItems.platinumLeggings, TitanItems.platinumBoots };
        CraftingRecipes.titaniumStuff = new Item[] { TitanItems.titaniumSword, TitanItems.titaniumPickaxe, TitanItems.titaniumSpade, TitanItems.titaniumAxe, TitanItems.titaniumHoe, TitanItems.titaniumHelmet, TitanItems.titaniumChestplate, TitanItems.titaniumLeggings, TitanItems.titaniumBoots };
        CraftingRecipes.pigIronStuff = new Item[] { TitanItems.pigIronSword, TitanItems.pigIronPickaxe, TitanItems.pigIronSpade, TitanItems.pigIronAxe, TitanItems.pigIronHoe, TitanItems.pigIronHelmet, TitanItems.pigIronChestplate, TitanItems.pigIronLeggings, TitanItems.pigIronBoots };
        CraftingRecipes.rubyStuff = new Item[] { TitanItems.rubySword, TitanItems.rubyPickaxe, TitanItems.rubySpade, TitanItems.rubyAxe, TitanItems.rubyHoe, TitanItems.rubyHelmet, TitanItems.rubyChestplate, TitanItems.rubyLeggings, TitanItems.rubyBoots };
        CraftingRecipes.demontiumStuff = new Item[] { TitanItems.demontiumSword, TitanItems.demontiumPickaxe, TitanItems.demontiumSpade, TitanItems.demontiumAxe, TitanItems.demontiumHoe, TitanItems.demontiumHelmet, TitanItems.demontiumChestplate, TitanItems.demontiumLeggings, TitanItems.demontiumBoots };
        CraftingRecipes.harcadiumStuff = new Item[] {TitanItems.harcadiumSword, TitanItems.harcadiumPickaxe, TitanItems.harcadiumSpade, TitanItems.harcadiumAxe, TitanItems.harcadiumHoe, TitanItems.harcadiumHelmet, TitanItems.harcadiumChestplate, TitanItems.harcadiumLeggings, TitanItems.harcadiumBoots };
        CraftingRecipes.withreniumStuff = new Item[] { TitanItems.withreniumSword, TitanItems.withreniumPickaxe, TitanItems.withreniumSpade, TitanItems.withreniumAxe, TitanItems.withreniumHoe, TitanItems.withreniumHelmet, TitanItems.withreniumChestplate, TitanItems.withreniumLeggings, TitanItems.withreniumBoots };
        CraftingRecipes.titanusStuff = new Item[] { TitanItems.titanusSword, TitanItems.titanusPickaxe, TitanItems.titanusSpade, TitanItems.titanusAxe, TitanItems.titanusHoe, TitanItems.titanusHelmet, TitanItems.titanusChestplate, TitanItems.titanusLeggings, TitanItems.titanusBoots };
        CraftingRecipes.voidStuff = new Item[] {TitanItems.voidSword, TitanItems.voidPickaxe, TitanItems.voidSpade, TitanItems.voidAxe, TitanItems.voidHoe, TitanItems.voidHelmet, TitanItems.voidChestplate, TitanItems.voidLeggings, TitanItems.voidBoots };
    }
}
