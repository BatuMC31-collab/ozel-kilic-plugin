package com.ornek.ozelkilinc;

import org.bukkit.NamespacedKey;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Arrays;

public class OzelKilincPlugin extends JavaPlugin {

    private NamespacedKey tipAnahtari;

    @Override
    public void onEnable() {
        this.tipAnahtari = new NamespacedKey(this, "kilinc_tipi");
        getServer().getPluginManager().registerEvents(new KilincDinleyici(tipAnahtari), this);
    }

    public ItemStack kilincOlustur(KilincTipi tip) {
        ItemStack item = new ItemStack(tip.materyal());
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.setDisplayName("§6" + tip.ad());
            meta.setLore(Arrays.asList(
                    "§7Özel Kılıç ID: §e" + tip.id(),
                    "§cEkstra Hasar: §f+" + tip.ekstraHasar()
            ));
            meta.addEnchant(tip.buyu(), 5, true);
            meta.getPersistentDataContainer().set(tipAnahtari, PersistentDataType.STRING, tip.id());
            item.setItemMeta(meta);
        }
        return item;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage("Bu komut sadece oyuncular içindir.");
            return true;
        }

        if (args.length == 0 || args[0].equalsIgnoreCase("liste")) {
            player.sendMessage("§e20 Özel Kılıç:");
            for (KilincTipi tip : KilincTipi.values()) {
                player.sendMessage("§7- §f" + tip.id() + " §8(" + tip.ad() + ")");
            }
            return true;
        }

        if (args[0].equalsIgnoreCase("hepsi")) {
            for (KilincTipi tip : KilincTipi.values()) {
                player.getInventory().addItem(kilincOlustur(tip));
            }
            player.sendMessage("§a20 özel kılıcın tamamı envanterine eklendi.");
            return true;
        }

        KilincTipi secilen = KilincTipi.bul(args[0]);
        if (secilen == null) {
            player.sendMessage("§cBilinmeyen kılıç. Listeyi görmek için: §f/ozelkilinc liste");
            return true;
        }

        player.getInventory().addItem(kilincOlustur(secilen));
        player.sendMessage("§a" + secilen.ad() + " envanterine eklendi.");
        return true;
    }
}
