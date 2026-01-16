package me.bananagrease.treasuryX.Commands.SubCommands.Admin.Give;

import me.bananagrease.treasuryX.Commands.SubCommand;

public class AdminGiveSubCommand extends SubCommand {

    public AdminGiveSubCommand() {
        super.SetName("Give");
        super.SetPermissionRequired("TreasuryX.Give");
    }

}
