package me.bananagrease.treasuryX.Commands.SubCommands.Admin.Balance;

import me.bananagrease.treasuryX.Commands.SubCommand;
import me.bananagrease.treasuryX.Utility.CurrencyUtility;
import org.bukkit.NamespacedKey;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;

import java.util.ArrayList;

public class AdminBankAlterSubCommand extends SubCommand {

    Plugin PluginInstance;

    CurrencyUtility CurrencyUtility;

    public AdminBankAlterSubCommand(Plugin PluginInstance) {
        super.SetName("Alter");
        super.SetPermissionRequired("TreasuryX.AdminBankAlter");

        this.PluginInstance = PluginInstance;
        this.CurrencyUtility = new CurrencyUtility(PluginInstance);
    }

    @Override
    public boolean OnCommand(CommandSender commandSender, String AliasUsed, ArrayList<String> Arguments) {
        if (Arguments.size() != 2) {
            return false;
        }

        double AlterAmount = 0;
        Player TargetPlayer = commandSender.getServer().getPlayer(Arguments.getFirst());
        if (TargetPlayer == null) {
            commandSender.sendMessage("No Player Found");
            return true;
        }

        try {
            AlterAmount = Double.parseDouble(Arguments.get(1));
        } catch (NumberFormatException ignore) {
            commandSender.sendMessage("NOT A DOUBLE");
            return true;
        }

        CurrencyUtility.SetPlayerCents(TargetPlayer, (CurrencyUtility.GetCentsFromDollars(AlterAmount) + CurrencyUtility.GetPlayerCents(TargetPlayer)));
        commandSender.sendMessage("Successfully Altered \"" + TargetPlayer.getDisplayName() + "\"'s Bank By: " + AlterAmount);

        return true;
    }

    @Override
    public ArrayList<String> OnTabComplete(CommandSender commandSender, String AliasUsed, ArrayList<String> Arguments) {
        ArrayList<String> TabCompletions = new ArrayList<>();

        if (Arguments.size() == 1) {
            for (Player P : commandSender.getServer().getOnlinePlayers()) {
                TabCompletions.add(P.getDisplayName());
            }
        } else if (Arguments.size() == 2) {
            TabCompletions.add("<+/-DOUBLE>");
        }

        return TabCompletions;
    }
}
