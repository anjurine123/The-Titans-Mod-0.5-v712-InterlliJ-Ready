// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraft.theTitans.init;

import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraftforge.common.AchievementPage;
import cpw.mods.fml.common.Loader;
import net.minecraft.stats.Achievement;

public class TitansAchievments
{
    public static Achievement operationOverlord;
    public static Achievement oldestOfAll;
    public static Achievement tomoyuki1994Revenge;
    public static Achievement welcome;
    public static Achievement slaysilverfish;
    public static Achievement slayotherzombie;
    public static Achievement slayotherskeleton;
    public static Achievement slaygoldguard;
    public static Achievement slayghoul;
    public static Achievement slaywight;
    public static Achievement slaywraith;
    public static Achievement makebronze;
    public static Achievement makesteel;
    public static Achievement heavilyarmored;
    public static Achievement fullyarmored;
    public static Achievement killZombieBrute;
    public static Achievement killStrongSpider;
    public static Achievement killGoldenGuardian;
    public static Achievement killWitheredGoliath;
    public static Achievement killBruterman;
    public static Achievement harcadium;
    public static Achievement harcadiumArmor;
    public static Achievement harcadiumSword;
    public static Achievement harcadiumBow;
    public static Achievement harcadiumArrows;
    public static Achievement locateTitan;
    public static Achievement withirenium;
    public static Achievement withireniumArrow;
    public static Achievement withireniumBow;
    public static Achievement withireniumArmor;
    public static Achievement voidEssence;
    public static Achievement voidArmor;
    public static Achievement voidSword;
    public static Achievement voidBow;
    public static Achievement voidArrows;
    public static Achievement omegafish;
    public static Achievement cavespidertitan;
    public static Achievement slimetitan;
    public static Achievement magmacubetitan;
    public static Achievement spidertitan;
    public static Achievement spiderjockeytitan;
    public static Achievement zombietitan;
    public static Achievement skeletontitan;
    public static Achievement creepertitan;
    public static Achievement pigzombietitan;
    public static Achievement blazetitan;
    public static Achievement witherskeletontitan;
    public static Achievement ghasttitan;
    public static Achievement endercolossus;
    public static Achievement adminiumArmor;
    public static Achievement adamantium;
    public static Achievement adamantiumSword;
    public static Achievement voidTime;
    public static Achievement witherzilla;
    public static Achievement witherzilla2;
    public static Achievement nowhereTime;
    public static Achievement executorDragon;
    public static Achievement executorDragon2;
    public static Achievement ultimaBlade;
    public static Achievement optimaAxe;
    public static Achievement[] titansAchievements;
    public static Achievement[] superbosses;
    
    public static void addAchievments() {
        if (Loader.isModLoaded("OreSpawn")) {
            TitansAchievments.operationOverlord = new Achievement("achievement.operation_overlord", "operation_overlord", -2, 0, TitanItems.OverlordScorpionEgg, null).initIndependentStat().registerStat().setSpecial();
            TitansAchievments.oldestOfAll = new Achievement("achievement.oldest", "oldest", 0, 0, TitanItems.MethuselahKrakenEgg, null).initIndependentStat().registerStat().setSpecial();
            TitansAchievments.tomoyuki1994Revenge = new Achievement("achievement.1994", "1994", 2, 0, TitanItems.BurningMobzillaEgg, null).initIndependentStat().registerStat().setSpecial();
            TitansAchievments.superbosses = new Achievement[] { TitansAchievments.operationOverlord, TitansAchievments.oldestOfAll, TitansAchievments.tomoyuki1994Revenge };
            AchievementPage.registerAchievementPage(new AchievementPage("OreSpawn Superbosses", TitansAchievments.superbosses));
        }
        TitansAchievments.welcome = new Achievement("achievement.welcome", "welcome", 0, 0, TitanItems.malgrum, null).initIndependentStat().registerStat();
        TitansAchievments.makebronze = new Achievement("achievement.bronze", "bronze", 0, 2, TitanItems.bronzeIngot, TitansAchievments.welcome).registerStat();
        TitansAchievments.makesteel = new Achievement("achievement.steel", "steel", 2, 3, TitanItems.steelIngot, TitansAchievments.makebronze).registerStat();
        TitansAchievments.heavilyarmored = new Achievement("achievement.diamondarmor", "diamondarmor", -2, 3, Items.diamond_chestplate, TitansAchievments.makebronze).registerStat();
        TitansAchievments.fullyarmored = new Achievement("achievement.fullarmor", "fullarmor", -3, 5, TitanItems.titaniumChestplate, TitansAchievments.heavilyarmored).registerStat().setSpecial();
        TitansAchievments.slaysilverfish = new Achievement("achievement.silverfish", "silverfish", -2, 0, Item.getItemFromBlock(Blocks.monster_egg), TitansAchievments.welcome).registerStat();
        TitansAchievments.slayotherzombie = new Achievement("achievement.zombie", "zombie", -4, 0, Items.rotten_flesh, TitansAchievments.slaysilverfish).registerStat();
        TitansAchievments.slaygoldguard = new Achievement("achievement.goldguard", "goldguard", -5, -2, Items.gold_ingot, TitansAchievments.slayotherzombie).registerStat();
        TitansAchievments.slayghoul = new Achievement("achievement.ghoul", "ghoul", -5, 2, Items.iron_sword, TitansAchievments.slayotherzombie).registerStat();
        TitansAchievments.slaywight = new Achievement("achievement.wight", "wight", -6, 0, Items.snowball, TitansAchievments.slayotherzombie).registerStat();
        TitansAchievments.slaywraith = new Achievement("achievement.wraith", "wraith", -8, 0, Items.blaze_powder, TitansAchievments.slaywight).registerStat();
        TitansAchievments.killZombieBrute = new Achievement("achievement.evilgolem1", "evilgolem1", -3, 2, new ItemStack(Items.skull, 1, 2), TitansAchievments.slayotherzombie).registerStat();
        TitansAchievments.killStrongSpider = new Achievement("achievement.evilgolem2", "evilgolem2", -3, -2, Item.getItemFromBlock(Blocks.web), TitansAchievments.slayotherzombie).registerStat();
        TitansAchievments.killGoldenGuardian = new Achievement("achievement.evilgolem3", "evilgolem3", -6, -3, Item.getItemFromBlock(Blocks.gold_block), TitansAchievments.slaygoldguard).registerStat();
        TitansAchievments.killWitheredGoliath = new Achievement("achievement.evilgolem4", "evilgolem4", -4, -3, Item.getItemFromBlock(Blocks.coal_block), TitansAchievments.slayotherzombie).registerStat();
        TitansAchievments.killBruterman = new Achievement("achievement.evilgolem5", "evilgolem5", -4, 4, Items.ender_pearl, TitansAchievments.killZombieBrute).registerStat().setSpecial();
        TitansAchievments.titansAchievements = new Achievement[] { TitansAchievments.welcome, TitansAchievments.makebronze, TitansAchievments.makesteel, TitansAchievments.heavilyarmored, TitansAchievments.fullyarmored, TitansAchievments.slaysilverfish, TitansAchievments.slayotherzombie, TitansAchievments.slaygoldguard, TitansAchievments.slayghoul, TitansAchievments.slaywight, TitansAchievments.slaywraith, TitansAchievments.killZombieBrute, TitansAchievments.killStrongSpider, TitansAchievments.killGoldenGuardian, TitansAchievments.killWitheredGoliath, TitansAchievments.killBruterman };
        AchievementPage.registerAchievementPage(new AchievementPage("The Titans", TitansAchievments.titansAchievements));
    }
}
