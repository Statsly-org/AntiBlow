package me.statix.antiBlow.startup;

import me.statix.antiBlow.utils.StartupPrinter;
import org.bukkit.plugin.Plugin;

public class StartupHandler {

    public static void onEnable(Plugin plugin) {
        var meta = plugin.getPluginMeta();
        String name = meta.getName();
        String version = meta.getVersion();
        String author = meta.getAuthors().isEmpty()
                ? "Statix"
                : String.join(", ", meta.getAuthors());

        StartupPrinter.print(name, version, author);
    }
}
