package me.statix.antiBlow.listener;

import me.statix.antiBlow.AntiBlow;
import me.statix.antiBlow.config.ProtectionConfig;
import org.bukkit.Material;
import org.bukkit.entity.Item;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityCombustEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.Damageable;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class DamageListener implements Listener {

    private final AntiBlow plugin;
    private final ProtectionConfig cfg;
    private final Map<UUID, ItemStack[]> armorSnapshots = new HashMap<>();

    public DamageListener(AntiBlow plugin) {
        this.plugin = plugin;
        this.cfg = new ProtectionConfig(plugin.getConfig()); // TODO: reload on config change
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onDamageLowest(EntityDamageEvent event) {
        if (event.getEntity() instanceof Player player && cfg.causeEnabled(event.getCause())) {
            ItemStack[] armor = player.getInventory().getArmorContents();
            ItemStack[] snapshot = new ItemStack[4];
            for (int i = 0; i < 4; i++) {
                if (armor[i] != null && armor[i].getType() != Material.AIR && cfg.armorProt(event.getCause(), armor[i].getType())) {
                    snapshot[i] = armor[i].clone();
                }
            }
            armorSnapshots.put(player.getUniqueId(), snapshot);
        }
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onDamageMonitor(EntityDamageEvent event) {
        if (event.getEntity() instanceof Player player) {
            ItemStack[] snapshot = armorSnapshots.remove(player.getUniqueId());
            if (snapshot != null) {
                plugin.getServer().getScheduler().runTaskLater(plugin, () -> {
                    if (player.isOnline()) restoreArmor(player, snapshot);
                }, 1L);
            }
        }
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onDeath(PlayerDeathEvent event) {
        Player player = event.getEntity();
        ItemStack[] snapshot = armorSnapshots.remove(player.getUniqueId());
        EntityDamageEvent lastDamage = player.getLastDamageCause();
        if (snapshot != null && lastDamage != null && cfg.causeEnabled(lastDamage.getCause())) {
            for (ItemStack drop : event.getDrops()) {
                if (drop != null && drop.getType() != Material.AIR && cfg.armorProt(lastDamage.getCause(), drop.getType())) {
                    for (ItemStack stored : snapshot) {
                        if (stored != null && stored.getType() == drop.getType()) {
                            restoreDurability(drop, stored);
                            break;
                        }
                    }
                }
            }
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onItemDamage(EntityDamageEvent event) {
        if (event.getEntity() instanceof Item itemEntity) {
            ItemStack item = itemEntity.getItemStack();
            if (item.getType() != Material.AIR && cfg.prot(event.getCause(), item.getType())) {
                event.setCancelled(true);
            }
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onEntityCombust(EntityCombustEvent event) {
        if (event.getEntity() instanceof Item itemEntity) {
            ItemStack item = itemEntity.getItemStack();
            if (item.getType() != Material.AIR && cfg.fireOrLava(item.getType())) {
                event.setCancelled(true);
            }
        }
    }

    private void restoreArmor(Player player, ItemStack[] snapshot) {
        ItemStack[] current = player.getInventory().getArmorContents();
        ItemStack[] result = new ItemStack[4];
        for (int i = 0; i < 4; i++) {
            result[i] = snapshot[i] != null ? snapshot[i].clone() : current[i];
        }
        player.getInventory().setArmorContents(result);
    }

    private void restoreDurability(ItemStack target, ItemStack source) {
        ItemMeta targetMeta = target.getItemMeta();
        ItemMeta sourceMeta = source.getItemMeta();
        if (targetMeta instanceof Damageable targetDamage && sourceMeta instanceof Damageable sourceDamage) {
            targetDamage.setDamage(sourceDamage.getDamage());
            target.setItemMeta(targetMeta);
        }
    }
}
