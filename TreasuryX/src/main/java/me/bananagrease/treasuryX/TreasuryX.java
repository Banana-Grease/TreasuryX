package me.bananagrease.treasuryX;

import me.bananagrease.treasuryX.Handlers.CommandHandler;
import me.bananagrease.treasuryX.Handlers.EventHandler;
import me.bananagrease.treasuryX.Handlers.RecipeHandler;
import me.bananagrease.treasuryX.Utility.CurrencyUtility;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.plugin.Plugin;

public final class TreasuryX extends JavaPlugin {

    // =================== VALUES ===================

    JavaPlugin JPInstance;
    Plugin PluginInstance;

    RecipeHandler RecipeHandler;
    CommandHandler CommandHandler;
    EventHandler EventHandler;

    CurrencyUtility CurrencyUtility;

    public TreasuryX() {
        this.PluginInstance = this; // get plugin instance for future reference
        this.JPInstance = this;

        this.CurrencyUtility = new CurrencyUtility(PluginInstance);

        this.RecipeHandler = new RecipeHandler(PluginInstance);
        this.CommandHandler = new CommandHandler(this);
        this.EventHandler = new EventHandler(PluginInstance, CurrencyUtility.GOLD_VALUE);
    }

    @Override
    public void onEnable() {

        // =================== REGISTER RECIPES ===================

        RecipeHandler.RegisterRecipes();

        // =================== REGISTER EVENT LISTENERS ===================

        EventHandler.RegisterEvents();

        // =================== REGISTER COMMANDS ===================

        CommandHandler.RegisterCommands();

    }

}
