package me.bananagrease.treasuryX.Commands.Executors;

import me.bananagrease.treasuryX.Commands.SubCommand;
import me.bananagrease.treasuryX.Handlers.CommandHandler;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.Plugin;

import java.util.ArrayList;
import java.util.Arrays;

public class ParentCommandExecutor implements CommandExecutor{

    Plugin PluginInstance;
    CommandHandler CommandHandler;

    private ArrayList<SubCommand> SubCommands = new ArrayList<>();
    public void RegisterSubCommand(SubCommand SubCommand) {
        this.SubCommands.add(SubCommand);
    }
    public ArrayList<SubCommand> GetSubCommands() {
        return this.SubCommands;
    }

    public ParentCommandExecutor(Plugin PluginInstance, CommandHandler CommandHandler) {
        this.PluginInstance = PluginInstance;
        this.CommandHandler = CommandHandler;
    }

    // =================== Command Executor ===================

    @Override // 'strings' Doesn't Include Alias Used
    public boolean onCommand(CommandSender commandSender, Command command, String s, String[] strings) {

        if (strings.length < 1) {
            return false;
        }

        ArrayList<String> Arguments = new ArrayList<>(Arrays.asList(strings));

        SubCommand SubCommandToExecute = CommandHandler.SearchSubCommandsMatchingArguments(SubCommands, Arguments);

        if (SubCommandToExecute == null) {
            return false;
        } else if (!commandSender.hasPermission(SubCommandToExecute.GetPermissionRequired()) && !SubCommandToExecute.GetPermissionRequired().isEmpty()) {
            commandSender.sendMessage("You Do Not Have Permission To Execute This Command");
            commandSender.sendMessage("Permission Required: " + SubCommandToExecute.GetPermissionRequired());
            return true;
        } else {
            // REMOVE GET NAME LATER, NOT INTENDED BEHAVIOUR
            return SubCommandToExecute.OnCommand(commandSender, SubCommandToExecute.GetName(), CommandHandler.RemoveArgumentsFromStart(Arguments, CommandHandler.GetSubCommandDepth(SubCommandToExecute, SubCommands)));
        }

    }

}
