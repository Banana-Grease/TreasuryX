package me.bananagrease.treasuryX.Commands.SubCommands.Bank;

import me.bananagrease.treasuryX.Commands.SubCommand;
import me.bananagrease.treasuryX.Utility.CurrencyUtility;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

import java.util.ArrayList;

public class BankSubCommand extends SubCommand {

    Plugin PluginInstance;
    CurrencyUtility CurrencyUtility;

    public BankSubCommand(Plugin PluginInstance) {
        super.SetName("Bank");
        super.AddAlias("Bal");
        super.AddAlias("Wallet");
        super.AddAlias("Balance");

        this.PluginInstance = PluginInstance;
        this.CurrencyUtility = new CurrencyUtility(PluginInstance);
    }

    @Override
    public boolean OnCommand(CommandSender commandSender, String AliasUsed, ArrayList<String> Arguments) {
        if (!(commandSender instanceof Player)) {
            return false;
        }
        if (Arguments.size() != 0) {
            return false;
        }

        commandSender.sendMessage("Your Bank Is As Follows:");
        commandSender.sendMessage("Cash: $" + CurrencyUtility.GetDollarsFromCents(CurrencyUtility.GetPlayerCents((Player)commandSender)));
        commandSender.sendMessage("Gold: " + CurrencyUtility.GetGoldKGFromDollars(CurrencyUtility.GetDollarsFromCents(CurrencyUtility.GetPlayerCents((Player)commandSender))));

        return true;
    }
}
