package me.bananagrease.treasuryX.EventListeners;

import me.bananagrease.treasuryX.Utility.CurrencyUtility;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;

public class AddCentsPlayerDataContainerOnJoinListener implements Listener {

    Plugin PluginInstance;
    CurrencyUtility CurrencyUtility;

    public AddCentsPlayerDataContainerOnJoinListener(Plugin PluginInstance) {
        this.PluginInstance = PluginInstance;

        CurrencyUtility = new CurrencyUtility(PluginInstance);
    }

    @EventHandler
    public void AddCashPlayerDataContainerOnJoin(PlayerJoinEvent e) {
        Player Player = e.getPlayer();

        if (!Player.getPersistentDataContainer().has(CurrencyUtility.CentsKey)) {
            Player.getPersistentDataContainer().set(CurrencyUtility.CentsKey, PersistentDataType.LONG, 0L);
        }
    }
}
