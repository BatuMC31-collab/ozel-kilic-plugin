package com.ornek.ozelkilinc;

import org.bukkit.NamespacedKey;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.util.Vector;

public class KilincDinleyici implements Listener {

    private final NamespacedKey tipAnahtari;

    public KilincDinleyici(NamespacedKey tipAnahtari) {
        this.tipAnahtari = tipAnahtari;
    }

    @EventHandler
    public void vurusta(EntityDamageByEntityEvent event) {
        if (!(event.getDamager() instanceof Player saldiran)) return;
        if (!(event.getEntity() instanceof LivingEntity hedef)) return;

        ItemStack eldeki = saldiran.getInventory().getItemInMainHand();
        if (!eldeki.hasItemMeta()) return;

        String id = eldeki.getItemMeta()
                .getPersistentDataContainer()
                .get(tipAnahtari, PersistentDataType.STRING);
        if (id == null) return;

        KilincTipi tip = KilincTipi.bul(id);
        if (tip == null) return;

        event.setDamage(event.getDamage() + tip.ekstraHasar());
        etkiUygula(tip, saldiran, hedef);
    }

    private void etkiUygula(KilincTipi tip, Player saldiran, LivingEntity hedef) {
        switch (tip) {
            case FIRTINA -> hedef.getWorld().strikeLightningEffect(hedef.getLocation());
            case ALEV, GUNES -> hedef.setFireTicks(100);
            case BUZ -> hedef.addPotionEffect(new PotionEffect(PotionEffectType.SLOW, 100, 1));
            case ZEHIR, YILAN -> hedef.addPotionEffect(new PotionEffect(PotionEffectType.POISON, 100, 1));
            case KAN, VAMPIR -> {
                double yeniCan = Math.min(saldiran.getMaxHealth(), saldiran.getHealth() + 2.0);
                saldiran.setHealth(yeniCan);
            }
            case GOLGE, HICLIK -> hedef.addPotionEffect(new PotionEffect(PotionEffectType.BLINDNESS, 60, 0));
            case AY -> hedef.addPotionEffect(new PotionEffect(PotionEffectType.GLOWING, 120, 0));
            case DEPREM, RUZGAR -> {
                Vector itme = hedef.getLocation().toVector().subtract(saldiran.getLocation().toVector()).normalize().multiply(1.4);
                itme.setY(0.5);
                hedef.setVelocity(itme);
            }
            case KRISTAL -> hedef.addPotionEffect(new PotionEffect(PotionEffectType.SLOW_DIGGING, 100, 1));
            case ZIRH_KIRAN -> hedef.addPotionEffect(new PotionEffect(PotionEffectType.WEAKNESS, 100, 1));
            case KORUYUCU -> saldiran.addPotionEffect(new PotionEffect(PotionEffectType.ABSORPTION, 120, 0));
            case LANET -> hedef.addPotionEffect(new PotionEffect(PotionEffectType.WITHER, 80, 1));
            case MELEK -> saldiran.addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 80, 0));
            case EJDER -> hedef.getWorld().createExplosion(hedef.getLocation(), 0F, false);
            case KRAL -> {
                hedef.getWorld().strikeLightningEffect(hedef.getLocation());
                saldiran.addPotionEffect(new PotionEffect(PotionEffectType.INCREASE_DAMAGE, 80, 0));
            }
        }
    }
}
