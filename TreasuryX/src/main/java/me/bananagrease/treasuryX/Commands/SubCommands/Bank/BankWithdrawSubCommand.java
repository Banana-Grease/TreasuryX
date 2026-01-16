package me.bananagrease.treasuryX.Commands.SubCommands.Bank;

import me.bananagrease.treasuryX.Commands.SubCommand;
import me.bananagrease.treasuryX.Utility.CurrencyUtility;
import me.bananagrease.treasuryX.Utility.CustomItemsUtility;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

import java.util.*;

public class BankWithdrawSubCommand extends SubCommand {

    Plugin PluginInstance;
    CurrencyUtility CurrencyUtility;
    CustomItemsUtility CIG = new CustomItemsUtility();

    HashMap<Double, ItemStack> MoneyMap = new HashMap<Double, ItemStack>();

    public BankWithdrawSubCommand(Plugin PluginInstance) {
        super.SetName("Withdraw");
        super.AddAlias("TakeOut");
        super.AddAlias("Out");

        this.PluginInstance = PluginInstance;
        this.CurrencyUtility = new CurrencyUtility(PluginInstance);

        MoneyMap.put(100d, CIG.GetOneHundredDollars(1));
        MoneyMap.put(50d, CIG.GetFiftyDollars(1));
        MoneyMap.put(20d, CIG.GetTwentyDollars(1));
        MoneyMap.put(10d, CIG.GetTenDollars(1));
        MoneyMap.put(5d, CIG.GetFiveDollars(1));
        MoneyMap.put(1d, CIG.GetOneDollar(1));
        MoneyMap.put(.50d, CIG.GetFiftyCents(1));
        MoneyMap.put(.20d, CIG.GetTwentyCents(1));
        MoneyMap.put(.10d, CIG.GetTenCents(1));
        MoneyMap.put(.05d, CIG.GetFiveCents(1));
        MoneyMap.put(.01d, CIG.GetOneCent(1));

    }

    private void GivePlayer(Player Player, ItemStack ItemStack) {
        HashMap<Integer, ItemStack> LeftOvers = Player.getInventory().addItem(ItemStack);
        for (ItemStack LeftoverStack : LeftOvers.values()) {
            Player.getWorld().dropItemNaturally(Player.getLocation(), LeftoverStack);
        }
    }

    @Override
    public boolean OnCommand(CommandSender commandSender, String AliasUsed, ArrayList<String> Arguments) {
        if (!(commandSender instanceof Player)) {
            return false;
        }
        if (Arguments.size() != 1) {
            return false;
        }
        if (Arguments.getFirst().contains("-")) {
            commandSender.sendMessage("Can't Withdraw Negative Money");
            return true;
        }

        Player Player = (Player)commandSender;
        Double AmountArgument = -1d;

        try {
            AmountArgument = Double.parseDouble(Arguments.getFirst());
        } catch (NumberFormatException ignore) {
            return false;
        }
        if (AmountArgument == -1) {
            return false;
        }



        // ============ REMOVE ISRAEL-GPT CODE ===============

        // Convert to cents
        double cents = AmountArgument * 100.0;

        // Snap to nearest integer
        long roundedCents = Math.round(cents);

        // Check if close enough
        if (Math.abs(cents - roundedCents) > 1e-6) {
            commandSender.sendMessage("Can't Withdraw An Amount That Is Not Dividable By 1 Cent");
            return true;
        }

        // ============ END ISRAEL-GPT CODE ===============

        List<Double> Denominations = new ArrayList<>(MoneyMap.keySet());
        Denominations.sort(Collections.reverseOrder());


        for (Double Denomination : Denominations) {

            while ((AmountArgument - Denomination) >= 0d) {

                AmountArgument -= Denomination;
                GivePlayer(Player, MoneyMap.get(Denomination));
                CurrencyUtility.SetPlayerCents((Player)commandSender, CurrencyUtility.GetPlayerCents((Player)commandSender) - CurrencyUtility.GetCentsFromDollars(Denomination));

            }

        }

        return true;

    }

    @Override
    public ArrayList<String> OnTabComplete(CommandSender commandSender, String AliasUsed, ArrayList<String> Arguments) {
        ArrayList<String> TabCompletions = new ArrayList<>();
        if (Arguments.size() != 1) {
            return TabCompletions;
        }

        TabCompletions.add("<DOUBLE>");

        return TabCompletions;
    }
}
