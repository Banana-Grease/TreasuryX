package me.bananagrease.treasuryX.EventListeners;

import me.bananagrease.treasuryX.Utility.CustomItemsUtility;
import org.bukkit.Material;
import org.bukkit.entity.Item;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockDropItemEvent;
import org.bukkit.plugin.Plugin;

public class DropGoldListener implements Listener {

    Plugin PluginInstance;

    CustomItemsUtility CTG = new CustomItemsUtility();

    public DropGoldListener(Plugin PluginInstance) {
        this.PluginInstance = PluginInstance;
    }

    @EventHandler
    public void DropGold(BlockDropItemEvent e) {

        // no checks as none worked ;)

        for (Item I : e.getItems()) {
            if (I.getItemStack().getType().equals(Material.RAW_GOLD)) {
                I.setItemStack(CTG.GetCustomGoldNugget(1));
            } else if (I.getItemStack().getType().equals(Material.GOLD_BLOCK)) {
                I.setItemStack(CTG.GetCustomGoldBlock(1));
            } else if (I.getItemStack().getType().equals(Material.RAW_GOLD_BLOCK)) {
                I.setItemStack(CTG.GetCustomRawGoldBlock(1));
            }
        }
    }
}
