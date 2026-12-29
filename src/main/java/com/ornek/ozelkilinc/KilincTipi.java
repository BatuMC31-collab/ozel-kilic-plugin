package com.ornek.ozelkilinc;

import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;

import java.util.Locale;

public enum KilincTipi {
    FIRTINA("Fırtına Kılıcı", Material.NETHERITE_SWORD, 4.0, Enchantment.DAMAGE_ALL),
    ALEV("Alev Kılıcı", Material.NETHERITE_SWORD, 3.5, Enchantment.FIRE_ASPECT),
    BUZ("Buz Kılıcı", Material.DIAMOND_SWORD, 3.0, Enchantment.DAMAGE_ALL),
    ZEHIR("Zehir Kılıcı", Material.DIAMOND_SWORD, 2.5, Enchantment.DAMAGE_ALL),
    KAN("Kan Emici Kılıç", Material.NETHERITE_SWORD, 3.0, Enchantment.DAMAGE_ALL),
    GOLGE("Gölge Kılıcı", Material.NETHERITE_SWORD, 4.5, Enchantment.DAMAGE_ALL),
    GUNES("Güneş Kılıcı", Material.GOLDEN_SWORD, 5.0, Enchantment.FIRE_ASPECT),
    AY("Ay Kılıcı", Material.DIAMOND_SWORD, 3.0, Enchantment.LOOT_BONUS_MOBS),
    DEPREM("Deprem Kılıcı", Material.NETHERITE_SWORD, 5.5, Enchantment.KNOCKBACK),
    RUZGAR("Rüzgar Kılıcı", Material.DIAMOND_SWORD, 2.5, Enchantment.KNOCKBACK),
    HICLIK("Hiçlik Kılıcı", Material.NETHERITE_SWORD, 6.0, Enchantment.DAMAGE_ALL),
    KRISTAL("Kristal Kılıcı", Material.DIAMOND_SWORD, 3.5, Enchantment.DAMAGE_ALL),
    VAMPIR("Vampir Kılıcı", Material.NETHERITE_SWORD, 4.0, Enchantment.DAMAGE_ALL),
    ZIRH_KIRAN("Zırh Kıran Kılıç", Material.NETHERITE_SWORD, 4.5, Enchantment.DAMAGE_ALL),
    KORUYUCU("Koruyucu Kılıç", Material.DIAMOND_SWORD, 2.0, Enchantment.DURABILITY),
    LANET("Lanetli Kılıç", Material.NETHERITE_SWORD, 5.0, Enchantment.DAMAGE_ALL),
    YILAN("Yılan Kılıcı", Material.IRON_SWORD, 3.0, Enchantment.DAMAGE_ALL),
    MELEK("Melek Kılıcı", Material.DIAMOND_SWORD, 4.0, Enchantment.DAMAGE_UNDEAD),
    EJDER("Ejder Kılıcı", Material.NETHERITE_SWORD, 6.5, Enchantment.DAMAGE_ARTHROPODS),
    KRAL("Kral Kılıcı", Material.NETHERITE_SWORD, 7.0, Enchantment.LOOT_BONUS_MOBS);

    private final String ad;
    private final Material materyal;
    private final double ekstraHasar;
    private final Enchantment buyu;

    KilincTipi(String ad, Material materyal, double ekstraHasar, Enchantment buyu) {
        this.ad = ad;
        this.materyal = materyal;
        this.ekstraHasar = ekstraHasar;
        this.buyu = buyu;
    }

    public String id() {
        return name().toLowerCase(Locale.ROOT);
    }

    public String ad() {
        return ad;
    }

    public Material materyal() {
        return materyal;
    }

    public double ekstraHasar() {
        return ekstraHasar;
    }

    public Enchantment buyu() {
        return buyu;
    }

    public static KilincTipi bul(String girdi) {
        if (girdi == null) return null;
        String normalize = girdi.trim().toUpperCase(Locale.ROOT);
        for (KilincTipi tip : values()) {
            if (tip.name().equals(normalize)) {
                return tip;
            }
        }
        return null;
    }
}
