package me.bananagrease.treasuryX.Handlers;

import me.bananagrease.treasuryX.Utility.CustomItemsUtility;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.*;
import org.bukkit.plugin.Plugin;

public class RecipeHandler {

    Plugin PluginInstance;
    CustomItemsUtility CIG = new CustomItemsUtility();

    public RecipeHandler(Plugin PluginInstance) {
        this.PluginInstance = PluginInstance;
    }

    public void RegisterRecipes() {

        // =================== REMOVE RECIPES ===================

        PluginInstance.getServer().removeRecipe(
                new NamespacedKey("minecraft", "gold_ingot_from_smelting_raw_gold")
        );
        PluginInstance.getServer().removeRecipe(
                new NamespacedKey("minecraft", "gold_ingot_from_blasting_raw_gold")
        );

        PluginInstance.getServer().removeRecipe(
                new NamespacedKey("minecraft", "gold_ingot_from_smelting_gold_ore")
        );
        PluginInstance.getServer().removeRecipe(
                new NamespacedKey("minecraft", "gold_ingot_from_blasting_gold_ore")
        );
        PluginInstance.getServer().removeRecipe(
                new NamespacedKey("minecraft", "gold_ingot_from_smelting_deepslate_gold_ore")
        );
        PluginInstance.getServer().removeRecipe(
                new NamespacedKey("minecraft", "gold_ingot_from_blasting_deepslate_gold_ore")
        );

        PluginInstance.getServer().removeRecipe(
                new NamespacedKey("minecraft", "gold_ingot_from_nuggets")
        );
        PluginInstance.getServer().removeRecipe(
                new NamespacedKey("minecraft", "gold_nugget") // not from ingot? ima kms
        );
        PluginInstance.getServer().removeRecipe(
                new NamespacedKey("minecraft", "raw_gold_block")
        );
        PluginInstance.getServer().removeRecipe(
                new NamespacedKey("minecraft", "gold_block")
        );
        PluginInstance.getServer().removeRecipe(
                new NamespacedKey("minecraft", "gold_ingot_from_gold_block")
        );
        PluginInstance.getServer().removeRecipe(
                new NamespacedKey("minecraft", "raw_gold")
        );

        // =================== SHAPED RECIPES ===================

        ShapedRecipe RawGoldCraft = new ShapedRecipe(
                new NamespacedKey(PluginInstance, "raw_gold_from_gold_nuggets"),
                CIG.GetCustomRawGold(1));
        RawGoldCraft.shape("aaa", "aaa", "aaa");
        RawGoldCraft.setIngredient('a', Material.GOLD_NUGGET);
        PluginInstance.getServer().addRecipe(RawGoldCraft);

        ShapedRecipe RawGoldBlockCraft = new ShapedRecipe(
                new NamespacedKey(PluginInstance, "raw_gold_block_from_raw_gold"),
                CIG.GetCustomRawGoldBlock(1));
        RawGoldBlockCraft.shape("aaa", "aaa", "aaa");
        RawGoldBlockCraft.setIngredient('a', Material.RAW_GOLD);
        PluginInstance.getServer().addRecipe(RawGoldBlockCraft);

        ShapedRecipe GoldBlockCraft = new ShapedRecipe(
                new NamespacedKey(PluginInstance, "gold_block_from_gold_ingots"),
                CIG.GetCustomGoldBlock(1));
        GoldBlockCraft.shape("aaa", "aaa", "aaa");
        GoldBlockCraft.setIngredient('a', Material.GOLD_BLOCK);
        PluginInstance.getServer().addRecipe(GoldBlockCraft);

        ShapedRecipe NotchAppleCraft = new ShapedRecipe(
                new NamespacedKey(PluginInstance, "notch_apple"),
                new ItemStack(Material.ENCHANTED_GOLDEN_APPLE, 1));
        NotchAppleCraft.shape("aaa", "aba", "aaa");
        NotchAppleCraft.setIngredient('a', Material.GOLD_BLOCK);
        NotchAppleCraft.setIngredient('b', Material.APPLE);
        PluginInstance.getServer().addRecipe(NotchAppleCraft);

        // =================== SHAPELESS RECIPES ===================

        ShapelessRecipe GoldIngotCraft = new ShapelessRecipe(
                new NamespacedKey(PluginInstance, "gold_ingot_from_gold_block"),
                CIG.GetCustomGoldIngot(9));
        GoldIngotCraft.addIngredient(Material.GOLD_BLOCK);
        PluginInstance.getServer().addRecipe(GoldIngotCraft);

        ShapelessRecipe RawGoldFromBlockCraft = new ShapelessRecipe(
                new NamespacedKey(PluginInstance, "raw_gold_from_raw_gold_block"),
                CIG.GetCustomRawGold(9));
        RawGoldFromBlockCraft.addIngredient(Material.RAW_GOLD_BLOCK);
        PluginInstance.getServer().addRecipe(RawGoldFromBlockCraft);

        // =================== SMELTING RECIPES ===================

        BlastingRecipe BlastRawGoldBlock = new BlastingRecipe(
                new NamespacedKey(PluginInstance, "gold_ingot_from_smelting_raw_gold_block"),
                CIG.GetCustomGoldIngot(1),
                Material.RAW_GOLD_BLOCK,
                20,
                20*20);
        PluginInstance.getServer().addRecipe(BlastRawGoldBlock);

        FurnaceRecipe SmeltRawGoldBlock = new FurnaceRecipe(
                new NamespacedKey(PluginInstance, "gold_ingot_from_blasting_raw_gold_block"),
                CIG.GetCustomGoldIngot(1),
                Material.RAW_GOLD_BLOCK,
                10,
                35*20);
        PluginInstance.getServer().addRecipe(SmeltRawGoldBlock);


        BlastingRecipe BlastGoldOre = new BlastingRecipe(
                new NamespacedKey(PluginInstance, "gold_nugget_from_blasting_gold_ore"),
                CIG.GetCustomGoldNugget(2),
                Material.GOLD_ORE,
                20,
                20*20);
        PluginInstance.getServer().addRecipe(BlastGoldOre);

        FurnaceRecipe SmeltGoldOre = new FurnaceRecipe(
                new NamespacedKey(PluginInstance, "gold_nugget_from_smelting_gold_ore"),
                CIG.GetCustomGoldNugget(2),
                Material.GOLD_ORE,
                10,
                35*20);
        PluginInstance.getServer().addRecipe(SmeltGoldOre);

        BlastingRecipe BlastDeepslateGoldOre = new BlastingRecipe(
                new NamespacedKey(PluginInstance, "gold_nugget_from_blasting_deepslate_gold_ore"),
                CIG.GetCustomGoldNugget(2),
                Material.DEEPSLATE_GOLD_ORE,
                20,
                20*20);
        PluginInstance.getServer().addRecipe(BlastDeepslateGoldOre);

        FurnaceRecipe SmeltDeeplsateGoldOre = new FurnaceRecipe(
                new NamespacedKey(PluginInstance, "gold_nugget_from_smelting_deepslate_gold_ore"),
                CIG.GetCustomGoldNugget(2),
                Material.DEEPSLATE_GOLD_ORE,
                10,
                35*20);
        PluginInstance.getServer().addRecipe(SmeltDeeplsateGoldOre);
    }


}
