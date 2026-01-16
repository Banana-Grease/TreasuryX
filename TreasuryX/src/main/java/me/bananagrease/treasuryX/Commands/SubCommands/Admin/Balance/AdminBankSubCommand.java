package me.bananagrease.treasuryX.Commands.SubCommands.Admin.Balance;

import me.bananagrease.treasuryX.Commands.SubCommand;

public class AdminBankSubCommand extends SubCommand {

    public AdminBankSubCommand() {
        super.SetName("Bank");
        super.AddAlias("Bal");
        super.AddAlias("Wallet");
        super.AddAlias("Balance");
        super.SetPermissionRequired("TreasuryX.AdminBank");
    }

}
