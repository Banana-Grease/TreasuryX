package me.bananagrease.treasuryX.Commands.SubCommands.Admin.Give.Item;

import me.bananagrease.treasuryX.Commands.SubCommand;
import me.bananagrease.treasuryX.Utility.CustomItemsUtility;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.HashMap;

public class AdminGiveItemSubCommand extends SubCommand {

    CustomItemsUtility CIG = new CustomItemsUtility();

    public AdminGiveItemSubCommand() {
        super.SetName("Item");
        super.SetPermissionRequired("TreasuryX.GiveItem");
    }

    @Override
    public boolean OnCommand(CommandSender commandSender, String AliasUsed, ArrayList<String> Arguments) {
        if (!(commandSender instanceof Player)) {
            return false;
        }

        if (Arguments.size() < 1 || Arguments.size() > 3) {
            return false;
        }

        Player TargetPlayer = null;
        if (Arguments.size() == 3) {
            TargetPlayer = (Player)commandSender.getServer().getPlayer(Arguments.get(2));
        } else {
            TargetPlayer = (Player)commandSender;
        }

        if (TargetPlayer == null) {
            ((Player)commandSender).sendMessage("No Player Found");
            return true;
        }

        ItemStack ItemStack;
        int ItemAmount = 1;

        if (Arguments.size() > 1) {
            try {
                ItemAmount = Integer.parseInt(Arguments.get(1));
            } catch (NumberFormatException ignore) {}
        }


        switch(Arguments.getFirst()) {
            case "Gold_Ingot":
                ItemStack = CIG.GetCustomGoldIngot(ItemAmount);
                break;
            case "Raw_Gold_Block":
                ItemStack = CIG.GetCustomRawGoldBlock(ItemAmount);
                break;
            case "Raw_Gold":
                ItemStack = CIG.GetCustomRawGold(ItemAmount);
                break;
            case "Gold_Nugget":
                ItemStack = CIG.GetCustomGoldNugget(ItemAmount);
                break;

            case "One_Hundred_Dollars":
                ItemStack = CIG.GetOneHundredDollars(ItemAmount);
                break;
            case "Fifty_Dollars":
                ItemStack = CIG.GetFiftyDollars(ItemAmount);
                break;
            case "Twenty_Dollars":
                ItemStack = CIG.GetTwentyDollars(ItemAmount);
                break;
            case "Ten_Dollars":
                ItemStack = CIG.GetTenDollars(ItemAmount);
                break;
            case "Five_Dollars":
                ItemStack = CIG.GetFiveDollars(ItemAmount);
                break;
            case "One_Dollar":
                ItemStack = CIG.GetOneDollar(ItemAmount);
                break;
            case "Fifty_Cents":
                ItemStack = CIG.GetFiftyCents(ItemAmount);
                break;
            case "Twenty_Cents":
                ItemStack = CIG.GetTwentyCents(ItemAmount);
                break;
            case "Ten_Cents":
                ItemStack = CIG.GetTenCents(ItemAmount);
                break;
            case "Five_Cents":
                ItemStack = CIG.GetFiveCents(ItemAmount);
                break;
            case "One_Cent":
                ItemStack = CIG.GetOneCent(ItemAmount);
                break;

            default:
                commandSender.sendMessage("Invalid Argument");
                return true;
        }

        HashMap<Integer, ItemStack> LeftOvers = TargetPlayer.getInventory().addItem(ItemStack);
        for (ItemStack LeftoverStack : LeftOvers.values()) {
            TargetPlayer.getWorld().dropItemNaturally(TargetPlayer.getLocation(), LeftoverStack);
        }

        return true;
    }

    @Override
    public ArrayList<String> OnTabComplete(CommandSender commandSender, String AliasUsed, ArrayList<String> Arguments) {
        ArrayList<String> TabCompletions = new ArrayList<>();

        if (Arguments.size() > 3) {
            return new ArrayList<>();
        }

        switch (Arguments.size()) {
            case 1:
                TabCompletions.add("Gold_Ingot");
                TabCompletions.add("Raw_Gold_Block");
                TabCompletions.add("Raw_Gold");
                TabCompletions.add("Gold_Nugget");

                TabCompletions.add("One_Hundred_Dollars");
                TabCompletions.add("Fifty_Dollars");
                TabCompletions.add("Twenty_Dollars");
                TabCompletions.add("Ten_Dollars");
                TabCompletions.add("Five_Dollars");
                TabCompletions.add("One_Dollar");
                TabCompletions.add("Fifty_Cents");
                TabCompletions.add("Twenty_Cents");
                TabCompletions.add("Ten_Cents");
                TabCompletions.add("Five_Cents");
                TabCompletions.add("One_Cent");
                break;
            case 2:
                TabCompletions.add("<Amount>");
                break;
            case 3:
                for (Player P : ((Player)commandSender).getServer().getOnlinePlayers()) {
                    TabCompletions.add(P.getDisplayName());
                }
                break;
        }



        return TabCompletions;
    }
}
