package me.bananagrease.treasuryX.Commands.SubCommands.Admin.Balance;

import me.bananagrease.treasuryX.Commands.SubCommand;
import me.bananagrease.treasuryX.Utility.CurrencyUtility;
import org.bukkit.NamespacedKey;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;

import java.util.ArrayList;

public class AdminBankGetSubCommand extends SubCommand {

    Plugin PluginInstance;
    CurrencyUtility CurrencyUtility;

    public AdminBankGetSubCommand(Plugin PluginInstance) {
        super.SetName("Get");
        super.SetPermissionRequired("TreasuryX.AdminBankGet");

        this.PluginInstance = PluginInstance;
        this.CurrencyUtility = new CurrencyUtility(PluginInstance);
    }

    @Override
    public boolean OnCommand(CommandSender commandSender, String AliasUsed, ArrayList<String> Arguments) {
        if (Arguments.size() != 1) {
            return false;
        }

        Player TargetPlayer = PluginInstance.getServer().getPlayer(Arguments.getFirst());

        if (TargetPlayer == null) {
            commandSender.sendMessage("Not A Player");
            return true;
        }

        commandSender.sendMessage(TargetPlayer.getDisplayName() + "'s Balance is: $" + CurrencyUtility.GetDollarsFromCents(CurrencyUtility.GetPlayerCents(TargetPlayer)));

        return true;
    }


    @Override
    public ArrayList<String> OnTabComplete(CommandSender commandSender, String AliasUsed, ArrayList<String> Arguments) {
        if (Arguments.size() <= 1) {
            ArrayList<String> TabCompletions = new ArrayList<>();

            for (Player P : PluginInstance.getServer().getOnlinePlayers()) {
                TabCompletions.add(P.getName());
            }

            return TabCompletions;
        } else {
            return new ArrayList<>();
        }
    }
}
