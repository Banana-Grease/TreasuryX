package me.bananagrease.treasuryX.Commands.SubCommands;

import me.bananagrease.treasuryX.Commands.SubCommand;
import org.bukkit.command.CommandSender;

import java.util.ArrayList;

public class HelpSubCommand extends SubCommand {

    public HelpSubCommand() {
        super.SetName("Help");
    }

    @Override
    public boolean OnCommand(CommandSender commandSender, String AliasUsed, ArrayList<String> Arguments) {

        if (Arguments.size() > 1) {
            return false;
        }

        commandSender.sendMessage("Type \"/TreasuryX \" And View Possible Tab Completions");

        return true;
    }
}
