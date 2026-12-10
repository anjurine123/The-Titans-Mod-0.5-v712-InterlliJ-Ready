// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.common;

import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import net.minecraft.theTitans.effects.*;
import net.minecraft.theTitans.init.*;
import net.minecraft.util.WeightedRandomChestContent;
import net.minecraftforge.common.ChestGenHooks;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import net.minecraft.potion.Potion;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class CommonProxy
{
    public static final ExecutorService THREAD_POOL = Executors.newFixedThreadPool(
            Runtime.getRuntime().availableProcessors()
    );
    public static final Potion electricJudgment;
    public static final Potion creeperTitanRadiation;
    public static final Potion advancedWither;
    public static final Potion death;
    public static final Potion bleeding;
    
    public void registerRenders() {
    }
    
    public void preInit(final FMLPreInitializationEvent e) {
        ChunkLoadingEvent.init();
        TitanItems.setup();
        TitanBlocks.setup();
        TitanItems.preInit();
        TitanBlocks.preInit();
        RenderTheTitans.setup();
        RenderTheTitans.preInit();
        this.registerItemRenderers();
        this.registerRenderThings();
        TitansAchievments.addAchievments();
        TitanItems.setItemAchievements();
        CraftingRecipes.initCrafting();
        ChestGenHooks.getInfo("bonusChest").addItem(new WeightedRandomChestContent(TitanItems.bonePickaxe, 0, 1, 1, 10));
        ChestGenHooks.getInfo("bonusChest").addItem(new WeightedRandomChestContent(TitanItems.boneAxe, 0, 1, 1, 10));
        ChestGenHooks.getInfo("bonusChest").addItem(new WeightedRandomChestContent(TitanItems.boneSpade, 0, 1, 1, 10));
        ChestGenHooks.getInfo("bonusChest").addItem(new WeightedRandomChestContent(TitanItems.tinPickaxe, 0, 1, 1, 10));
        ChestGenHooks.getInfo("bonusChest").addItem(new WeightedRandomChestContent(TitanItems.tinAxe, 0, 1, 1, 10));
        ChestGenHooks.getInfo("bonusChest").addItem(new WeightedRandomChestContent(TitanItems.tinSpade, 0, 1, 1, 10));
        ChestGenHooks.getInfo("bonusChest").addItem(new WeightedRandomChestContent(TitanItems.copperPickaxe, 0, 1, 1, 10));
        ChestGenHooks.getInfo("bonusChest").addItem(new WeightedRandomChestContent(TitanItems.copperAxe, 0, 1, 1, 10));
        ChestGenHooks.getInfo("bonusChest").addItem(new WeightedRandomChestContent(TitanItems.copperSpade, 0, 1, 1, 10));
        ChestGenHooks.getInfo("mineshaftCorridor").addItem(new WeightedRandomChestContent(TitanItems.pleasantBladeSeed, 0, 2, 4, 10));
        ChestGenHooks.getInfo("mineshaftCorridor").addItem(new WeightedRandomChestContent(TitanItems.malgrumSeeds, 0, 1, 1, 1));
        ChestGenHooks.getInfo("strongholdCrossing").addItem(new WeightedRandomChestContent(TitanItems.pleasantBladeSeed, 0, 1, 4, 10));
        ChestGenHooks.getInfo("strongholdCorridor").addItem(new WeightedRandomChestContent(TitanItems.pleasantBladeSeed, 0, 1, 4, 10));
        ChestGenHooks.getInfo("strongholdCrossing").addItem(new WeightedRandomChestContent(TitanItems.malgrumSeeds, 0, 1, 1, 1));
        ChestGenHooks.getInfo("strongholdCorridor").addItem(new WeightedRandomChestContent(TitanItems.malgrumSeeds, 0, 1, 1, 1));
        ChestGenHooks.getInfo("dungeonChest").addItem(new WeightedRandomChestContent(TitanItems.pleasantBladeSeed, 0, 1, 4, 10));
        ChestGenHooks.getInfo("pyramidDesertyChest").addItem(new WeightedRandomChestContent(TitanItems.pleasantBladeSeed, 0, 1, 4, 10));
        ChestGenHooks.getInfo("villageBlacksmith").addItem(new WeightedRandomChestContent(TitanItems.pleasantBladeSeed, 0, 2, 4, 10));
        ChestGenHooks.getInfo("villageBlacksmith").addItem(new WeightedRandomChestContent(TitanItems.pleasantBladeLeaf, 0, 2, 4, 10));
        ChestGenHooks.getInfo("villageBlacksmith").addItem(new WeightedRandomChestContent(TitanItems.pleasantBladeFlower, 0, 1, 1, 2));
        ChestGenHooks.getInfo("villageBlacksmith").addItem(new WeightedRandomChestContent(TitanItems.pleasantBladeBrew, 0, 1, 1, 2));
    }
    
    public void init(final FMLInitializationEvent e) {
        TitanItems.init();
        TitanBlocks.init();
    }
    
    public void postInit(final FMLPostInitializationEvent e) {
        TitanItems.setProjectEValues();
        TitanItems.postInit();
        TitanBlocks.postInit();
    }
    
    public void registerItemRenderers() {
    }
    
    public void registerRenderThings() {
    }
    
    static {
        electricJudgment = new PotionElectricJudgement(31, true, 14270531).setIconIndex(2, 0).setPotionName("potion.electricJudgment");
        creeperTitanRadiation = new PotionRadiation(30, true, 28165).setIconIndex(1, 0).setPotionName("potion.radiation");
        advancedWither = new PotionAdvancedWither(29, true, 0).setIconIndex(0, 0).setPotionName("potion.advancedWither");
        death = new PotionDeath(28, true, 0).setIconIndex(0, 0).setPotionName("potion.death");
        bleeding = new PotionBleeding(27, true, 16722217).setIconIndex(3, 0).setPotionName("potion.bleeding");
    }
}
