package me.bananagrease.treasuryX.Handlers;

import me.bananagrease.treasuryX.EventListeners.AddCentsPlayerDataContainerOnJoinListener;
import me.bananagrease.treasuryX.EventListeners.Compatability.ConvertCashToCentsListener;
import me.bananagrease.treasuryX.EventListeners.DropGoldListener;
import me.bananagrease.treasuryX.EventListeners.RedeemCashOnRightClickListener;
import org.bukkit.plugin.Plugin;

public class EventHandler {

    Plugin PluginInstance;
    int GOLD_VALUE;

    public EventHandler(Plugin PluginInstance, int GOLD_VALUE) {
        this.PluginInstance = PluginInstance;
        this.GOLD_VALUE = GOLD_VALUE;
    }

    public void RegisterEvents() {

        // =================== BLOCK BREAK EVENTS ===================

        PluginInstance.getServer().getPluginManager().registerEvents(new DropGoldListener(PluginInstance), PluginInstance);

        // =================== PLAYER JOIN EVENTS ===================

        PluginInstance.getServer().getPluginManager().registerEvents(new ConvertCashToCentsListener(PluginInstance), PluginInstance);
        PluginInstance.getServer().getPluginManager().registerEvents(new AddCentsPlayerDataContainerOnJoinListener(PluginInstance), PluginInstance);

        // =================== PLAYER INTERACT EVENTS ===================

        PluginInstance.getServer().getPluginManager().registerEvents(new RedeemCashOnRightClickListener(PluginInstance, GOLD_VALUE), PluginInstance);

    }
}
