package me.statix.antiBlow.config;

import org.bukkit.Material;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.event.entity.EntityDamageEvent;

import java.util.HashMap;
import java.util.Map;

public class ProtectionConfig {

    private static final String BLOW = "Blow";
    private static final String FIRE = "Fire";
    private static final String CACTUS = "Cactus";
    private static final String INCLUDE_LAVA = "IncludeLava";
    private static final String ARMOUR = "Armour.";
    private static final String TOOLS = "Tools.";
    private static final String CPVP = "cpvp.";

    private static final Map<Material, String> ARMOR_TO_CONFIG = new HashMap<>();
    private static final Map<Material, String> TOOL_TO_CONFIG = new HashMap<>();
    private static final Map<Material, String> CPVP_TO_CONFIG = new HashMap<>();

    static {
        ARMOR_TO_CONFIG.put(Material.NETHERITE_HELMET, "Netherite");
        ARMOR_TO_CONFIG.put(Material.NETHERITE_CHESTPLATE, "Netherite");
        ARMOR_TO_CONFIG.put(Material.NETHERITE_LEGGINGS, "Netherite");
        ARMOR_TO_CONFIG.put(Material.NETHERITE_BOOTS, "Netherite");
        ARMOR_TO_CONFIG.put(Material.DIAMOND_HELMET, "Diamond");
        ARMOR_TO_CONFIG.put(Material.DIAMOND_CHESTPLATE, "Diamond");
        ARMOR_TO_CONFIG.put(Material.DIAMOND_LEGGINGS, "Diamond");
        ARMOR_TO_CONFIG.put(Material.DIAMOND_BOOTS, "Diamond");
        ARMOR_TO_CONFIG.put(Material.GOLDEN_HELMET, "Gold");
        ARMOR_TO_CONFIG.put(Material.GOLDEN_CHESTPLATE, "Gold");
        ARMOR_TO_CONFIG.put(Material.GOLDEN_LEGGINGS, "Gold");
        ARMOR_TO_CONFIG.put(Material.GOLDEN_BOOTS, "Gold");
        ARMOR_TO_CONFIG.put(Material.IRON_HELMET, "Iron");
        ARMOR_TO_CONFIG.put(Material.IRON_CHESTPLATE, "Iron");
        ARMOR_TO_CONFIG.put(Material.IRON_LEGGINGS, "Iron");
        ARMOR_TO_CONFIG.put(Material.IRON_BOOTS, "Iron");
        ARMOR_TO_CONFIG.put(Material.LEATHER_HELMET, "Leather");
        ARMOR_TO_CONFIG.put(Material.LEATHER_CHESTPLATE, "Leather");
        ARMOR_TO_CONFIG.put(Material.LEATHER_LEGGINGS, "Leather");
        ARMOR_TO_CONFIG.put(Material.LEATHER_BOOTS, "Leather");
        ARMOR_TO_CONFIG.put(Material.CHAINMAIL_HELMET, "Chainmail");
        ARMOR_TO_CONFIG.put(Material.CHAINMAIL_CHESTPLATE, "Chainmail");
        ARMOR_TO_CONFIG.put(Material.CHAINMAIL_LEGGINGS, "Chainmail");
        ARMOR_TO_CONFIG.put(Material.CHAINMAIL_BOOTS, "Chainmail");

        for (Material m : Material.values()) {
            String n = m.name();
            if (n.endsWith("_PICKAXE")) TOOL_TO_CONFIG.put(m, "Pickaxe");
            else if (n.endsWith("_SHOVEL")) TOOL_TO_CONFIG.put(m, "Shovel");
            else if (n.endsWith("_HOE")) TOOL_TO_CONFIG.put(m, "Hoe");
            else if (n.endsWith("_SWORD")) TOOL_TO_CONFIG.put(m, "Sword");
            else if (n.endsWith("_AXE")) TOOL_TO_CONFIG.put(m, "Axe");
        }

        CPVP_TO_CONFIG.put(Material.END_CRYSTAL, "EndCrystal");
        CPVP_TO_CONFIG.put(Material.OBSIDIAN, "Obsidian");
        CPVP_TO_CONFIG.put(Material.GLOWSTONE, "Glowstone");
        CPVP_TO_CONFIG.put(Material.GLOWSTONE_DUST, "Glowstone");
        CPVP_TO_CONFIG.put(Material.RESPAWN_ANCHOR, "RespawnAnchor");
    }

    private final FileConfiguration cfg;

    public ProtectionConfig(FileConfiguration cfg) {
        this.cfg = cfg;
    }

    public boolean causeEnabled(EntityDamageEvent.DamageCause cause) {
        if (cause == EntityDamageEvent.DamageCause.ENTITY_EXPLOSION || cause == EntityDamageEvent.DamageCause.BLOCK_EXPLOSION)
            return cfg.getBoolean(BLOW, true);
        if (cause == EntityDamageEvent.DamageCause.FIRE || cause == EntityDamageEvent.DamageCause.FIRE_TICK)
            return cfg.getBoolean(FIRE, true);
        if (cause == EntityDamageEvent.DamageCause.LAVA)
            return cfg.getBoolean(INCLUDE_LAVA, false);
        if (cause == EntityDamageEvent.DamageCause.CONTACT)
            return cfg.getBoolean(CACTUS, true);
        return false;
    }

    private boolean isProtected(Material m) {
        String key = ARMOR_TO_CONFIG.get(m);
        if (key != null) return cfg.getBoolean(ARMOUR + key, true);
        key = TOOL_TO_CONFIG.get(m);
        if (key != null) return cfg.getBoolean(TOOLS + key, true);
        key = CPVP_TO_CONFIG.get(m);
        if (key != null) return cfg.getBoolean(CPVP + key, true);
        return false;
    }

    public boolean prot(EntityDamageEvent.DamageCause cause, Material m) {
        boolean ok = causeEnabled(cause);
        if (ok) ok = isProtected(m);
        return ok;
    }

    public boolean armorProt(EntityDamageEvent.DamageCause cause, Material m) {
        String key = ARMOR_TO_CONFIG.get(m);
        boolean ok = key != null && cfg.getBoolean(ARMOUR + key, true);
        if (ok) ok = causeEnabled(cause);
        return ok;
    }

    public boolean fireOrLava(Material m) {
        boolean fireOn = cfg.getBoolean(FIRE, true) || cfg.getBoolean(INCLUDE_LAVA, false);
        return fireOn && isProtected(m);
    }
    // TODO: add config reload hook so DamageListener gets fresh cfg
}
