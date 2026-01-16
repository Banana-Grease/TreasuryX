package me.bananagrease.treasuryX.Handlers;

import me.bananagrease.treasuryX.Commands.Executors.ParentCommandExecutor;
import me.bananagrease.treasuryX.Commands.SubCommand;
import me.bananagrease.treasuryX.Commands.SubCommands.*;
import me.bananagrease.treasuryX.Commands.SubCommands.Admin.Balance.AdminBankAlterSubCommand;
import me.bananagrease.treasuryX.Commands.SubCommands.Admin.Balance.AdminBankGetSubCommand;
import me.bananagrease.treasuryX.Commands.SubCommands.Admin.Balance.AdminBankSetSubCommand;
import me.bananagrease.treasuryX.Commands.SubCommands.Admin.Balance.AdminBankSubCommand;
import me.bananagrease.treasuryX.Commands.SubCommands.Admin.Give.AdminGiveSubCommand;
import me.bananagrease.treasuryX.Commands.SubCommands.Admin.Give.Item.AdminGiveItemSubCommand;
import me.bananagrease.treasuryX.Commands.SubCommands.Bank.BankStatsSubCommand;
import me.bananagrease.treasuryX.Commands.SubCommands.Bank.BankSubCommand;
import me.bananagrease.treasuryX.Commands.SubCommands.Bank.BankWithdrawSubCommand;
import me.bananagrease.treasuryX.Commands.TabCompleters.ParentCommandTabCompleter;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;

public class CommandHandler {

    Plugin PluginInstance;
    JavaPlugin JPInstance;

    public CommandHandler(JavaPlugin JPInstance) {
        this.JPInstance = JPInstance;
        this.PluginInstance = JPInstance;
    }

    public void RegisterCommands() {

        // =================== TreasuryX Sub Commands ===================

        GetPluginVersionSubCommand GetPluginVersionSubCommand = new GetPluginVersionSubCommand(PluginInstance); // SubCommand Of TreasuryX
        HelpSubCommand HelpSubCommand = new HelpSubCommand(); // SubCommand Of TreasuryX
        AdminSubCommand AdminSubCommand = new AdminSubCommand(); // SubCommand Of TreasuryX
        BankSubCommand BankSubCommand = new BankSubCommand(PluginInstance); // SubCommand Of TreasuryX

        // Sub Commands of AdminSubCommand
        AdminBankSubCommand AdminBankSubCommand = new AdminBankSubCommand();
        AdminSubCommand.AddSubCommand(AdminBankSubCommand);

        AdminGiveSubCommand AdminGiveSubCommand = new AdminGiveSubCommand();
        AdminSubCommand.AddSubCommand(AdminGiveSubCommand);

        // Sub Commands of AdminBankSubCommand
        AdminBankSetSubCommand AdminBankSetSubCommand = new AdminBankSetSubCommand(PluginInstance);
        AdminBankSubCommand.AddSubCommand(AdminBankSetSubCommand);

        AdminBankGetSubCommand AdminBankGetSubCommand = new AdminBankGetSubCommand(PluginInstance);
        AdminBankSubCommand.AddSubCommand(AdminBankGetSubCommand);

        AdminBankAlterSubCommand AdminBankAlterSubCommand = new AdminBankAlterSubCommand(PluginInstance);
        AdminBankSubCommand.AddSubCommand(AdminBankAlterSubCommand);

        // Sub Commands of AdminGiveSubCommand
        AdminGiveItemSubCommand AdminGiveItemSubCommand = new AdminGiveItemSubCommand();
        AdminGiveSubCommand.AddSubCommand(AdminGiveItemSubCommand);

        // Sub Commands of BankSubCommand
        BankWithdrawSubCommand BankWithdrawSubCommand = new BankWithdrawSubCommand(PluginInstance);
        BankSubCommand.AddSubCommand(BankWithdrawSubCommand);

        BankStatsSubCommand BankStatsSubCommand = new BankStatsSubCommand(PluginInstance);
        BankSubCommand.AddSubCommand(BankStatsSubCommand);

        // =================== TreasuryX ===================

        ParentCommandExecutor TreasuryXExecutor = new ParentCommandExecutor(PluginInstance, this);

        TreasuryXExecutor.RegisterSubCommand(GetPluginVersionSubCommand);
        TreasuryXExecutor.RegisterSubCommand(HelpSubCommand);
        TreasuryXExecutor.RegisterSubCommand(AdminSubCommand);
        TreasuryXExecutor.RegisterSubCommand(BankSubCommand);

        JPInstance.getCommand("TreasuryX").setExecutor(TreasuryXExecutor);

        ParentCommandTabCompleter TreasuryXTabCompleter = new ParentCommandTabCompleter(JPInstance, this);
        JPInstance.getCommand("TreasuryX").setTabCompleter(TreasuryXTabCompleter);

    }

    // =================== GENERAL ===================

    public ArrayList<String> RemoveArgumentsFromStart(ArrayList<String> Arguments, int AmountToRemove) {

        ArrayList<String> Args = new ArrayList<>();

        for (int i = AmountToRemove; i < Arguments.size(); i++) {
            Args.add(Arguments.get(i));
        }

        return Args;
    }

    // CHANGE LATER AS IT LIES HAHA
    public String GetSubCommandAliasUsed(SubCommand SubCommand) {
        return SubCommand.GetName();
    }

    // =================== SUBCOMMAND TREE NAVIGATION ===================

    private SubCommand SearchSubCommandMatchingArgumentsRecursive(SubCommand ParentSubCommand, ArrayList<String> Arguments) {

        if (ParentSubCommand.GetSubCommands().isEmpty()) {
            return ParentSubCommand;
        }
        if (Arguments.isEmpty()) {
            return ParentSubCommand;
        }


        String CurrentArg = Arguments.getFirst().toLowerCase();

        for (SubCommand SC : ParentSubCommand.GetSubCommands()) {

            if (SC.GetAllNames().contains(CurrentArg)) {

                // Remove the matched argument
                ArrayList<String> NewArgs = RemoveArgumentsFromStart(Arguments, 1);

                // Recurse into the matching subcommand
                return SearchSubCommandMatchingArgumentsRecursive(SC, NewArgs);
            }

        }

        return ParentSubCommand;
    }

    public SubCommand SearchSubCommandsMatchingArguments(ArrayList<SubCommand> SubCommands, ArrayList<String> Arguments) {

        // Doesn't Contain ParentCommandExecutor's Alias Used
        ArrayList<String> Args = new ArrayList<>(Arguments);

        for (SubCommand SC : SubCommands) {
            if (SC.GetAllNames().contains(Args.getFirst().toLowerCase())) {
                return SearchSubCommandMatchingArgumentsRecursive(SC, RemoveArgumentsFromStart(Args, 1));
            }
        }

        return null; // if no matching sub command was found
    }

    private int GetSubCommandDepthRecursive(SubCommand Current, SubCommand Target, int CurrentDepth) {

        if (Current == Target) {
            return CurrentDepth;
        }

        for (SubCommand SC : Current.GetSubCommands()) {
            int Depth = GetSubCommandDepthRecursive(SC, Target, CurrentDepth + 1);
            if (Depth != -1) {
                return Depth;
            }
        }

        return -1;
    }

    public int GetSubCommandDepth(SubCommand TargetSubCommand, ArrayList<SubCommand> SubCommands) {
        for (SubCommand SC : SubCommands) {
            int Depth = GetSubCommandDepthRecursive(SC, TargetSubCommand, 1);
            if (Depth != -1) {
                return Depth;
            }
        }
        return -1;
    }

}
