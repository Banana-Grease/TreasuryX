package me.bananagrease.treasuryX.EventListeners.Compatability;

import me.bananagrease.treasuryX.Utility.CurrencyUtility;
import org.bukkit.NamespacedKey;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;

public class ConvertCashToCentsListener implements Listener {

    Plugin PluginInstance;
    CurrencyUtility CurrencyUtility;

    NamespacedKey CashKey;

    public ConvertCashToCentsListener(Plugin PluginInstance) {
        this.PluginInstance = PluginInstance;

        CurrencyUtility = new CurrencyUtility(PluginInstance);
        CashKey = new NamespacedKey(PluginInstance, "Cash");
    }

    @EventHandler (priority = EventPriority.LOWEST) // runs first
    public void ConvertCashToCents(PlayerJoinEvent e) {
        if (!e.getPlayer().getPersistentDataContainer().has(CashKey)) {
            return;
        }

        e.getPlayer().getPersistentDataContainer().set(CurrencyUtility.CentsKey, PersistentDataType.LONG, CurrencyUtility.GetCentsFromDollars(e.getPlayer().getPersistentDataContainer().get(CashKey, PersistentDataType.DOUBLE)));

        e.getPlayer().getPersistentDataContainer().remove(CashKey);

    }

}
