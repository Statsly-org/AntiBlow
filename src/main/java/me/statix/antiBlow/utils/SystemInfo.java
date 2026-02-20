package me.statix.antiBlow.utils;

public class SystemInfo {

    public static String getFullOsInfo() {
        String os = System.getProperty("os.name", "Unknown");
        String ver = System.getProperty("os.version", "Unknown");
        String arch = System.getProperty("os.arch", "Unknown");
        String type = os;
        if (os.toLowerCase().contains("win")) type = "Windows";
        else if (os.toLowerCase().contains("linux")) type = "Linux";
        else if (os.toLowerCase().contains("mac")) type = "macOS";
        return type + " " + ver + " (" + arch + ")";
    }

    public static String getJavaVersion() {
        return System.getProperty("java.version", "Unknown");
    }
}
