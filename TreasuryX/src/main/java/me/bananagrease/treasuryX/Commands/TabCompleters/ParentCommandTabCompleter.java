package me.bananagrease.treasuryX.Commands.TabCompleters;

import me.bananagrease.treasuryX.Commands.Executors.ParentCommandExecutor;
import me.bananagrease.treasuryX.Commands.SubCommand;
import me.bananagrease.treasuryX.Handlers.CommandHandler;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.util.StringUtil;

import java.util.*;

public class ParentCommandTabCompleter implements TabCompleter {

    JavaPlugin JPInstance;
    Plugin PluginInstance;
    CommandHandler CommandHandler;

    ParentCommandExecutor ParentCommandExecutor;

    public ParentCommandTabCompleter(JavaPlugin JPInstance, CommandHandler CommandHandler) {
        this.JPInstance = JPInstance;
        this.PluginInstance = JPInstance;
        this.CommandHandler = CommandHandler;

        ParentCommandExecutor = (ParentCommandExecutor) JPInstance.getCommand("TreasuryX").getExecutor();
    }

    @Override
    public List<String> onTabComplete(CommandSender commandSender, Command command, String s, String[] strings) {

        ArrayList<String> TabCompletions = new ArrayList<>();
        ArrayList<String> Arguments = new ArrayList<>(Arrays.asList(strings));

        SubCommand SubCommandToTabComplete = CommandHandler.SearchSubCommandsMatchingArguments(ParentCommandExecutor.GetSubCommands(), Arguments);

        if (strings.length <= 1) {
            for (SubCommand SC : ParentCommandExecutor.GetSubCommands()) {
                if (commandSender.hasPermission(SC.GetPermissionRequired()) || SC.GetPermissionRequired().isEmpty()) {
                    TabCompletions.add(SC.GetName(false));
                }

            }
            return TabCompletions;
        }

        // =================== DEFER TO SUBCOMMAND TAB COMPLETER ===================

        if (SubCommandToTabComplete == null) {
            return new ArrayList<>();
        }

        int SubCommandDepth = CommandHandler.GetSubCommandDepth(SubCommandToTabComplete, ParentCommandExecutor.GetSubCommands());
        if (SubCommandDepth == -1) {
            return new ArrayList<>();
        }

        ArrayList<String> SubCommandArguments = CommandHandler.RemoveArgumentsFromStart(Arguments, SubCommandDepth);


        TabCompletions = SubCommandToTabComplete.OnTabComplete(commandSender, s, SubCommandArguments);

        ArrayList<String> SortedTabCompletions = new ArrayList<>();
        StringUtil.copyPartialMatches(Arguments.getLast(), TabCompletions, SortedTabCompletions);

        return SortedTabCompletions;

    }

}
