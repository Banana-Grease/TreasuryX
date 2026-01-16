package me.bananagrease.treasuryX.Commands;

import me.bananagrease.treasuryX.Commands.Executors.ParentCommandExecutor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;

import java.util.ArrayList;
import java.util.List;


// NOTE NO NESTING REQUIRED FOR NESTED TAB SUBCOMMANDS, JUST MAKE SURE EVERY SUB COMMAND HAS A DIFFERENT NAME AND ALIASES (DUH)
public abstract class SubCommand {

    // =================== SubCommand Variables ===================

    private String Name = "";

    private String PermissionRequired = "";

    private ArrayList<String> Aliases = new ArrayList<>();

    private ArrayList<SubCommand> SubCommands = new ArrayList<>();

    // =================== SubCommand Name ===================

    public final void SetName(String Name) {
        this.Name = Name;
    }
    public final String GetName(boolean SetToLowerCase) {
        if (SetToLowerCase) {
            return this.Name.toLowerCase();
        } else {
            return this.Name;
        }
    }
    public final String GetName() {
        return GetName(true);
    }

    // =================== SubCommand Permission Required ===================

    public final void SetPermissionRequired(String PermissionRequired) {
        this.PermissionRequired = PermissionRequired;
    }
    public final String GetPermissionRequired() {
        return this.PermissionRequired;
    }

    // =================== SubCommand Aliases ===================

    public final void AddAlias(String Alias) {
        this.Aliases.add(Alias.toLowerCase());
    }
    public final void RemoveAlias(String Alias) {
        for (String A : this.Aliases) {
            if (A.equals(Alias.toLowerCase())) {
                this.Aliases.remove(Alias.toLowerCase());
            }
        }
    }
    public final void ClearAliases() {
        this.Aliases.clear();
    }
    public final ArrayList<String> GetAliases() {
        return this.Aliases;
    }

    // =================== SubCommands ===================

    public final void AddSubCommand(SubCommand SubCommand) {
        this.SubCommands.add(SubCommand);
    }
    public final void RemoveSubCommand(SubCommand SubCommand) {
        for (SubCommand SC : this.SubCommands) {
            if (SC.equals(SubCommand)) {
                this.SubCommands.remove(SubCommand);
            }
        }
    }
    public final void ClearSubCommands() {
        this.SubCommands.clear();
    }
    public final ArrayList<SubCommand> GetSubCommands() {
        return this.SubCommands;
    }

    // =================== Utility Functions ===================

    public final ArrayList<String> GetAllNames() {
        ArrayList<String> AllNames = this.Aliases;
        AllNames.addFirst(this.Name.toLowerCase());

        return AllNames;
    }

    // =================== Constructors ===================

    public SubCommand(String Name, ArrayList<String> Aliases, String PermissionRequired) {
        this.Name = Name;
        this.Aliases = Aliases;
        this.PermissionRequired = PermissionRequired;
    }

    public SubCommand(String Name) {
        this.Name = Name;
    }

    public SubCommand(ArrayList<String> Aliases) {
        this.Aliases = Aliases;
    }

    public SubCommand(String Name, String PermissionRequired) {
        this.Name = Name;
        this.PermissionRequired = PermissionRequired;
    }

    public SubCommand(ArrayList<String> Aliases, String PermissionRequired) {
        this.Aliases = Aliases;
        this.PermissionRequired = PermissionRequired;
    }

    public SubCommand() {};

    // =================== Command ===================
    // by default these don't do much, this is because sub commands can only exist to not have functionality, but bridge to other ones.

    // OVERRIDE THIS TO ACTUALLY ADD FUNCTIONALITY TO COMMANDS
    public boolean OnCommand(CommandSender commandSender, String AliasUsed, ArrayList<String> Arguments) {

        commandSender.sendMessage("This Command Has No Function, It Acts Purely To Organise It's Child Commands");

        return true;
    }

    // OVERRIDE TO CHANGE DEFAULT BEHAVIOUR OF RETURN SUB SUB COMMANDS HAHA
    public ArrayList<String> OnTabComplete(CommandSender commandSender, String AliasUsed, ArrayList<String> Arguments) {
        if (this.SubCommands.isEmpty() || Arguments.size() > 1) {
            return new ArrayList<>();
        }
        ArrayList<String> TabCompletions = new ArrayList<>();

        for (SubCommand SC : SubCommands) {
            if (commandSender.hasPermission(SC.GetPermissionRequired()) || SC.GetPermissionRequired().isEmpty()) {
                TabCompletions.add(SC.GetName(false));
            }
        }

        return TabCompletions;
    }
}
