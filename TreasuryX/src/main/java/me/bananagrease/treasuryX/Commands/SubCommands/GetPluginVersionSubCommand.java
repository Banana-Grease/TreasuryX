package me.bananagrease.treasuryX.Commands.SubCommands;

import me.bananagrease.treasuryX.Commands.SubCommand;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.Plugin;

import java.util.ArrayList;

public class GetPluginVersionSubCommand extends SubCommand {

    Plugin PluginInstance;

    public GetPluginVersionSubCommand(Plugin PluginInstance) {
        this.PluginInstance = PluginInstance;

        super.SetName("Version");
    }

    @Override
    public boolean OnCommand(CommandSender commandSender, String AliasUsed, ArrayList<String> Arguments) {

        if (Arguments.size() > 1) {
            return false;
        }

        commandSender.sendMessage("TreasuryX Version: \"" + PluginInstance.getDescription().getVersion() + "\"");

        return true;
    }
}
