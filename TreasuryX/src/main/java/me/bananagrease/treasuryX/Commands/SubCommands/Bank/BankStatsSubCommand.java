package me.bananagrease.treasuryX.Commands.SubCommands.Bank;

import me.bananagrease.treasuryX.Commands.SubCommand;
import me.bananagrease.treasuryX.Utility.CurrencyUtility;
import org.bukkit.NamespacedKey;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;

import java.util.ArrayList;

public class BankStatsSubCommand extends SubCommand {

    Plugin PluginInstance;
    CurrencyUtility CurrencyUtility;

    public BankStatsSubCommand(Plugin PluginInstance) {
        super.SetName("Stats");
        super.AddAlias("Statistics");
        super.AddAlias("Stat");
        super.AddAlias("Details");
        super.AddAlias("Overview");

        this.PluginInstance = PluginInstance;
        this.CurrencyUtility = new CurrencyUtility(PluginInstance);
    }

    @Override
    public boolean OnCommand(CommandSender commandSender, String AliasUsed, ArrayList<String> Arguments) {
        double TotalCash = 0;
        NamespacedKey CashKey = new NamespacedKey(PluginInstance, "Cash");

        for (Player P : PluginInstance.getServer().getOnlinePlayers()) {
            TotalCash += CurrencyUtility.GetDollarsFromCents(CurrencyUtility.GetPlayerCents(P));
        }

        commandSender.sendMessage("Current Live Bank Stats:");
        commandSender.sendMessage("Current Cash In Circulation: $" + TotalCash);
        commandSender.sendMessage("Current Gold In Circulation:  " + CurrencyUtility.GetGoldKGFromDollars(TotalCash) + " Kilograms");

        return true;
    }
}
