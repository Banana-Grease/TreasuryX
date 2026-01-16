package me.bananagrease.treasuryX.Commands.SubCommands.Admin.Balance;

import me.bananagrease.treasuryX.Commands.SubCommand;
import me.bananagrease.treasuryX.Utility.CurrencyUtility;
import org.bukkit.NamespacedKey;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;

import java.util.ArrayList;

public class AdminBankSetSubCommand extends SubCommand {

    Plugin PluginInstance;
    CurrencyUtility CurrencyUtility;

    public AdminBankSetSubCommand(Plugin PluginInstance) {
        super.SetName("Set");
        super.SetPermissionRequired("TreasuryX.AdminBankSet");

        this.PluginInstance = PluginInstance;
        this.CurrencyUtility = new CurrencyUtility(PluginInstance);
    }


    @Override
    public boolean OnCommand(CommandSender commandSender, String AliasUsed, ArrayList<String> Arguments) {
        if (Arguments.size() != 2) {
            return false;
        }

        Player TargetPlayer = PluginInstance.getServer().getPlayer(Arguments.getFirst());
        double NewAmount = 0;

        if (TargetPlayer == null) {
            commandSender.sendMessage("Not A Player");
            return true;
        }

        try {
            NewAmount = Double.parseDouble(Arguments.get(1));
        } catch (NumberFormatException ignored) {
            commandSender.sendMessage("Not A DOUBLE");
            return true;
        }

        CurrencyUtility.SetPlayerCents(TargetPlayer, CurrencyUtility.GetCentsFromDollars(NewAmount));
        commandSender.sendMessage(TargetPlayer.getDisplayName() + "'s Balance is: $" + NewAmount);

        return true;
    }

    @Override
    public ArrayList<String> OnTabComplete(CommandSender commandSender, String AliasUsed, ArrayList<String> Arguments) {
        ArrayList<String> TabCompletions = new ArrayList<>();

        switch (Arguments.size()) {
            case 1:
                for (Player P : PluginInstance.getServer().getOnlinePlayers()) {
                    TabCompletions.add(P.getDisplayName());
                }
                break;
            case 2:
                TabCompletions.add("<DOUBLE>");
                break;
        }

        return TabCompletions;
    }
}
