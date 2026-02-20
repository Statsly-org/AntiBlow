package me.statix.antiBlow;

import me.statix.antiBlow.listener.DamageListener;
import me.statix.antiBlow.startup.StartupHandler;
import org.bukkit.plugin.java.JavaPlugin;

public final class AntiBlow extends JavaPlugin {

    @Override
    public void onEnable() {
        saveDefaultConfig();
        getServer().getPluginManager().registerEvents(new DamageListener(this), this);
        StartupHandler.onEnable(this);
    }

    @Override
    public void onDisable() {
        // TODO: cleanup if we add async stuff later
    }
}
