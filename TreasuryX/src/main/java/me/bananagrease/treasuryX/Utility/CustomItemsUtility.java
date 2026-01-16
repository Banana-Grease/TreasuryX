package me.bananagrease.treasuryX.Utility;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;

public class CustomItemsUtility {

    // =================== PRIVATE FUNCTIONS ===================

    private double GetDollarsFromWeight(double GOLD_VALUE, double Grams) {
        return (GOLD_VALUE/100) * Grams;
    }
    private double GetGoldWeightFromDollars(double GOLD_VALUE, double DollarAmount) {
        return (100d / GOLD_VALUE) * DollarAmount;
    }

    // =================== GOLD STUFF ===================

    public ItemStack GetCustomGoldBlock(int Amount) {
        ItemStack CustomItem = new ItemStack(Material.GOLD_INGOT, Amount);
        ItemMeta CustomMeta = CustomItem.getItemMeta();

        ArrayList<String> CustomLore = new ArrayList<>();

        CustomLore.add("");
        CustomLore.add("Weight: " + 100f + " Grams");
        CustomLore.add("Value: $" + (10000f/9f)/9f);

        CustomMeta.setLore(CustomLore);
        CustomItem.setItemMeta(CustomMeta);

        return CustomItem;
    }

    public ItemStack GetCustomGoldIngot(int Amount) {
        ItemStack CustomItem = new ItemStack(Material.GOLD_INGOT, Amount);
        ItemMeta CustomMeta = CustomItem.getItemMeta();

        ArrayList<String> CustomLore = new ArrayList<>();

        CustomLore.add("");
        CustomLore.add("Weight: " + 100f + " Grams");
        CustomLore.add("Value: $" + (10000f/9f)/9f);

        CustomMeta.setLore(CustomLore);
        CustomItem.setItemMeta(CustomMeta);

        return CustomItem;
    }

    public ItemStack GetCustomRawGoldBlock(int Amount) {
        ItemStack CustomItem = new ItemStack(Material.RAW_GOLD_BLOCK, Amount);
        ItemMeta CustomMeta = CustomItem.getItemMeta();

        ArrayList<String> CustomLore = new ArrayList<>();

        CustomLore.add("");
        CustomLore.add("Weight: " + (100f) + " Grams");
        CustomLore.add("Value: $" + (10000f));

        CustomMeta.setLore(CustomLore);
        CustomItem.setItemMeta(CustomMeta);

        return CustomItem;
    }

    public ItemStack GetCustomRawGold(int Amount) {
        ItemStack CustomItem = new ItemStack(Material.RAW_GOLD, Amount);
        ItemMeta CustomMeta = CustomItem.getItemMeta();

        ArrayList<String> CustomLore = new ArrayList<>();

        CustomLore.add("");
        CustomLore.add("Weight: " + (100f/9f) + " Grams");
        CustomLore.add("Value: $" + (10000f/9f));

        CustomMeta.setLore(CustomLore);
        CustomItem.setItemMeta(CustomMeta);

        return CustomItem;
    }

    public ItemStack GetCustomGoldNugget(int Amount) {
        ItemStack CustomItem = new ItemStack(Material.GOLD_NUGGET, Amount);
        ItemMeta CustomMeta = CustomItem.getItemMeta();

        ArrayList<String> CustomLore = new ArrayList<>();

        CustomLore.add("");
        CustomLore.add("Weight: " + ((100f/9f)/9f) + " Grams");
        CustomLore.add("Value: $" + (10000f/9f)/9f);

        CustomMeta.setLore(CustomLore);
        CustomItem.setItemMeta(CustomMeta);

        return CustomItem;
    }

    // =================== PAPER MONEY ===================

    public ItemStack GetOneHundredDollars (int Amount) {
        ItemStack CustomItem = new ItemStack(Material.PAPER, Amount);
        ItemMeta CustomMeta = CustomItem.getItemMeta();

        ArrayList<String> CustomLore = new ArrayList<>();

        CustomLore.add("Value: $100");
        CustomLore.add("Gold:  " + GetGoldWeightFromDollars(10000, 100) + " Grams");

        CustomMeta.setItemName("$100");

        CustomMeta.setLore(CustomLore);
        CustomItem.setItemMeta(CustomMeta);

        return CustomItem;
    }

    public ItemStack GetFiftyDollars (int Amount) {
        ItemStack CustomItem = new ItemStack(Material.PAPER, Amount);
        ItemMeta CustomMeta = CustomItem.getItemMeta();

        ArrayList<String> CustomLore = new ArrayList<>();

        CustomLore.add("Value: $50");
        CustomLore.add("Gold:  " + GetGoldWeightFromDollars(10000, 50) + " Grams");

        CustomMeta.setItemName("$50");

        CustomMeta.setLore(CustomLore);
        CustomItem.setItemMeta(CustomMeta);

        return CustomItem;
    }

    public ItemStack GetTwentyDollars (int Amount) {
        ItemStack CustomItem = new ItemStack(Material.PAPER, Amount);
        ItemMeta CustomMeta = CustomItem.getItemMeta();

        ArrayList<String> CustomLore = new ArrayList<>();

        CustomLore.add("Value: $20");
        CustomLore.add("Gold:  " + GetGoldWeightFromDollars(10000, 20) + " Grams");

        CustomMeta.setItemName("$20");

        CustomMeta.setLore(CustomLore);
        CustomItem.setItemMeta(CustomMeta);

        return CustomItem;
    }

    public ItemStack GetTenDollars (int Amount) {
        ItemStack CustomItem = new ItemStack(Material.PAPER, Amount);
        ItemMeta CustomMeta = CustomItem.getItemMeta();

        ArrayList<String> CustomLore = new ArrayList<>();

        CustomLore.add("Value: $10");
        CustomLore.add("Gold:  " + GetGoldWeightFromDollars(10000, 10) + " Grams");

        CustomMeta.setItemName("$10");

        CustomMeta.setLore(CustomLore);
        CustomItem.setItemMeta(CustomMeta);

        return CustomItem;
    }

    public ItemStack GetFiveDollars (int Amount) {
        ItemStack CustomItem = new ItemStack(Material.PAPER, Amount);
        ItemMeta CustomMeta = CustomItem.getItemMeta();

        ArrayList<String> CustomLore = new ArrayList<>();

        CustomLore.add("Value: $5");
        CustomLore.add("Gold:  " + GetGoldWeightFromDollars(10000, 5) + " Grams");

        CustomMeta.setItemName("$5");

        CustomMeta.setLore(CustomLore);
        CustomItem.setItemMeta(CustomMeta);

        return CustomItem;
    }

    public ItemStack GetOneDollar (int Amount) {
        ItemStack CustomItem = new ItemStack(Material.PAPER, Amount);
        ItemMeta CustomMeta = CustomItem.getItemMeta();

        ArrayList<String> CustomLore = new ArrayList<>();

        CustomLore.add("Value: $1");
        CustomLore.add("Gold:  " + GetGoldWeightFromDollars(10000, 1) + " Grams");

        CustomMeta.setItemName("$1");

        CustomMeta.setLore(CustomLore);
        CustomItem.setItemMeta(CustomMeta);

        return CustomItem;
    }

    public ItemStack GetFiftyCents (int Amount) {
        ItemStack CustomItem = new ItemStack(Material.IRON_NUGGET, Amount);
        ItemMeta CustomMeta = CustomItem.getItemMeta();

        ArrayList<String> CustomLore = new ArrayList<>();

        CustomLore.add("Value: $0.50");
        CustomLore.add("Gold:  " + GetGoldWeightFromDollars(10000, 0.5) + " Grams");

        CustomMeta.setItemName("$0.50");

        CustomMeta.setLore(CustomLore);
        CustomItem.setItemMeta(CustomMeta);

        return CustomItem;
    }

    public ItemStack GetTwentyCents (int Amount) {
        ItemStack CustomItem = new ItemStack(Material.IRON_NUGGET, Amount);
        ItemMeta CustomMeta = CustomItem.getItemMeta();

        ArrayList<String> CustomLore = new ArrayList<>();

        CustomLore.add("Value: $0.20");
        CustomLore.add("Gold:  " + GetGoldWeightFromDollars(10000, 0.2) + " Grams");

        CustomMeta.setItemName("$0.20");

        CustomMeta.setLore(CustomLore);
        CustomItem.setItemMeta(CustomMeta);

        return CustomItem;
    }

    public ItemStack GetTenCents (int Amount) {
        ItemStack CustomItem = new ItemStack(Material.IRON_NUGGET, Amount);
        ItemMeta CustomMeta = CustomItem.getItemMeta();

        ArrayList<String> CustomLore = new ArrayList<>();

        CustomLore.add("Value: $0.10");
        CustomLore.add("Gold:  " + GetGoldWeightFromDollars(10000, 0.1) + " Grams");

        CustomMeta.setItemName("$0.10");

        CustomMeta.setLore(CustomLore);
        CustomItem.setItemMeta(CustomMeta);

        return CustomItem;
    }

    public ItemStack GetFiveCents (int Amount) {
        ItemStack CustomItem = new ItemStack(Material.IRON_NUGGET, Amount);
        ItemMeta CustomMeta = CustomItem.getItemMeta();

        ArrayList<String> CustomLore = new ArrayList<>();

        CustomLore.add("Value: $0.05");
        CustomLore.add("Gold:  " + GetGoldWeightFromDollars(10000, 0.05) + " Grams");

        CustomMeta.setItemName("$0.05");

        CustomMeta.setLore(CustomLore);
        CustomItem.setItemMeta(CustomMeta);

        return CustomItem;
    }

    public ItemStack GetOneCent (int Amount) {
        ItemStack CustomItem = new ItemStack(Material.IRON_NUGGET, Amount);
        ItemMeta CustomMeta = CustomItem.getItemMeta();

        ArrayList<String> CustomLore = new ArrayList<>();

        CustomLore.add("Value: $0.01");
        CustomLore.add("Gold:  " + GetGoldWeightFromDollars(10000, 0.01) + " Grams");

        CustomMeta.setItemName("$0.01");

        CustomMeta.setLore(CustomLore);
        CustomItem.setItemMeta(CustomMeta);

        return CustomItem;
    }
}
