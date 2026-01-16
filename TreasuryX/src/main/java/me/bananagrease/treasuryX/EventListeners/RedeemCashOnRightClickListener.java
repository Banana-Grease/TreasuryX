package me.bananagrease.treasuryX.EventListeners;

import me.bananagrease.treasuryX.Utility.CurrencyUtility;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;

public class RedeemCashOnRightClickListener implements Listener {

    Plugin PluginInstance;
    CurrencyUtility CurrencyUtility;

    public RedeemCashOnRightClickListener(Plugin PluginInstance, int GOLD_VALUE) {
        this.PluginInstance = PluginInstance;
        this.CurrencyUtility = new CurrencyUtility(PluginInstance);
    }

    @EventHandler
    public void RedeemGoldOnRightClick(PlayerInteractEvent e) {
        if (!(e.getAction().equals(Action.RIGHT_CLICK_AIR) || e.getAction().equals(Action.RIGHT_CLICK_BLOCK))) {
            return;
        }
        if (!(e.getMaterial().equals(Material.GOLD_INGOT) || e.getMaterial().equals(Material.RAW_GOLD) || e.getMaterial().equals(Material.GOLD_NUGGET))) {
            return;
        }

        int RemoveAmount = 1;
        double AddAmount = 0;
        if (e.getPlayer().isSneaking()) {
            RemoveAmount = e.getItem().getAmount();
        }

        switch (e.getMaterial()) {
            case GOLD_INGOT:
                AddAmount = CurrencyUtility.GOLD_VALUE * RemoveAmount;
                break;
            case RAW_GOLD:
                AddAmount = (CurrencyUtility.GOLD_VALUE * RemoveAmount * 0.80d) / 9;
                break;
            case GOLD_NUGGET:
                AddAmount = ((CurrencyUtility.GOLD_VALUE * RemoveAmount * 0.60d) / 9) / 9;
                break;
        }

        e.getItem().setAmount(e.getItem().getAmount() - RemoveAmount);
        CurrencyUtility.SetPlayerCents(e.getPlayer(), CurrencyUtility.GetCentsFromDollars(AddAmount) + CurrencyUtility.GetPlayerCents(e.getPlayer()));

        e.getPlayer().sendMessage("Redeemed: $" + AddAmount + " Worth Of Gold");

    }

    @EventHandler
    public void RedeemCashOnRightClick(PlayerInteractEvent e) {
        if (!(e.getAction().equals(Action.RIGHT_CLICK_AIR) || e.getAction().equals(Action.RIGHT_CLICK_BLOCK))) {
            return;
        }
        if (!(e.getMaterial().equals(Material.PAPER) || e.getMaterial().equals(Material.RAW_GOLD) || e.getMaterial().equals(Material.IRON_NUGGET))) {
            return;
        }
        if (e.getItem().getItemMeta().getLore().size() < 2) {
            return;
        }

        double Value = -1;
        int RemoveAmount = 1;
        double AddAmount = 0;
        if (e.getPlayer().isSneaking()) {
            RemoveAmount = e.getItem().getAmount();
        }

        String FirstLoreLine = e.getItem().getItemMeta().getLore().getFirst();

        for (int i = 0; i < FirstLoreLine.getBytes().length; i++) {
            if ((char)FirstLoreLine.getBytes()[i] == '$') {
                try {
                 Value = Double.parseDouble(FirstLoreLine.substring(i+1));
                } catch (NumberFormatException ignore) {
                    return;
                }
            }
        }

        if (Value == -1) {
            return;
        }


        e.getItem().setAmount(e.getItem().getAmount() - RemoveAmount);
        CurrencyUtility.SetPlayerCents(e.getPlayer(), CurrencyUtility.GetPlayerCents(e.getPlayer()) + CurrencyUtility.GetCentsFromDollars(Value * RemoveAmount));

        e.getPlayer().sendMessage("Successfully Redeemed: $" + (Value * RemoveAmount));

    }


}
