package me.bananagrease.treasuryX.Commands.SubCommands;

import me.bananagrease.treasuryX.Commands.SubCommand;
import org.bukkit.command.CommandSender;

import java.util.ArrayList;

public class AdminSubCommand extends SubCommand {
    public AdminSubCommand() {
        super.SetName("Admin");
        super.SetPermissionRequired("TreasuryX.Admin");
    }
}
