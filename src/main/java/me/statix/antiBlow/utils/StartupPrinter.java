package me.statix.antiBlow.utils;

import org.bukkit.Bukkit;

import static me.statix.antiBlow.utils.AnsiColors.*;

public class StartupPrinter {

    private static final int BOX_WIDTH = 48;

    public static void print(String pluginName, String version, String author) {
        var console = Bukkit.getConsoleSender();
        String top = "╔" + "═".repeat(BOX_WIDTH - 2) + "╗";
        String bottom = "╚" + "═".repeat(BOX_WIDTH - 2) + "╝";

        console.sendMessage("");
        console.sendMessage(colorize(top, BRIGHT_CYAN));
        console.sendMessage(colorize("║", BRIGHT_CYAN) + center(bold(colorize(pluginName, BRIGHT_MAGENTA)) + " " + colorize("v" + version, BRIGHT_YELLOW), BOX_WIDTH - 2) + colorize("║", BRIGHT_CYAN));
        console.sendMessage(colorize("║", BRIGHT_CYAN) + " ".repeat(BOX_WIDTH - 2) + colorize("║", BRIGHT_CYAN));
        console.sendMessage(colorize("║", BRIGHT_CYAN) + "  " + colorize("Author: ", BRIGHT_WHITE) + colorize(author, BRIGHT_GREEN) + " ".repeat(Math.max(0, BOX_WIDTH - 12 - author.length())) + colorize("║", BRIGHT_CYAN));
        console.sendMessage(colorize("║", BRIGHT_CYAN) + "  " + colorize("System: ", BRIGHT_WHITE) + colorize(SystemInfo.getFullOsInfo(), BRIGHT_BLUE) + " ".repeat(Math.max(0, BOX_WIDTH - 12 - SystemInfo.getFullOsInfo().length())) + colorize("║", BRIGHT_CYAN));
        console.sendMessage(colorize("║", BRIGHT_CYAN) + "  " + colorize("Java: ", BRIGHT_WHITE) + colorize(SystemInfo.getJavaVersion(), BRIGHT_CYAN) + " ".repeat(Math.max(0, BOX_WIDTH - 10 - SystemInfo.getJavaVersion().length())) + colorize("║", BRIGHT_CYAN));
        console.sendMessage(colorize("║", BRIGHT_CYAN) + " ".repeat(BOX_WIDTH - 2) + colorize("║", BRIGHT_CYAN));
        console.sendMessage(colorize(bottom, BRIGHT_CYAN));
        console.sendMessage("");
    }

    private static String center(String text, int width) {
        String plain = stripAnsi(text);
        int padding = width - plain.length();
        if (padding <= 0) return text;
        // TODO: handle unicode width properly (some chars are 2 cols)
        return " ".repeat(padding / 2) + text + " ".repeat((padding + 1) / 2);
    }

    private static String stripAnsi(String text) {
        return text.replaceAll("\u001B\\[[;\\d]*m", "");
    }
}
