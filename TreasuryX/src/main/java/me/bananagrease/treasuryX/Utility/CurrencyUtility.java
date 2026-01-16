package me.bananagrease.treasuryX.Utility;

import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.Plugin;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class CurrencyUtility {

    Plugin PluginInstance;
    public NamespacedKey CentsKey;

    public final int GOLD_VALUE = 10000;

    public CurrencyUtility(Plugin PluginInstance) {
        this.PluginInstance = PluginInstance;

        CentsKey = new NamespacedKey(PluginInstance, "Cents");
    }

    public long GetPlayerCents(Player Player) {
        if (!Player.getPersistentDataContainer().has(CentsKey)) {
            return 0; // they literally don't have anything.
        }
        return Player.getPersistentDataContainer().get(CentsKey, PersistentDataType.LONG);
    }

    public void SetPlayerCents(Player Player, long Cents) {
        Player.getPersistentDataContainer().set(CentsKey, PersistentDataType.LONG, Cents);
    }

    public double GetGoldKGFromDollars(double MoneyDollars) {
        return (MoneyDollars / 10000d) /10d;
    }

    public double GetDollarsFromCents(long MoneyCents) {
        return MoneyCents/100d;
    }

    public static double RoundDouble(double Double, int DecimalPlaces) {
        if (DecimalPlaces < 0) throw new IllegalArgumentException();

        BigDecimal bd = BigDecimal.valueOf(Double);
        bd = bd.setScale(DecimalPlaces, RoundingMode.HALF_UP);
        return bd.doubleValue();
    }

    // USE WISELY, rounds for you.
    public long GetCentsFromDollars(double MoneyDollars) {
        return (long)(RoundDouble(MoneyDollars, 2) * 100);
    }

}
