package com.tinymonitor.utils;

public class Convertisseur {

    public static double toGb(long bytes) {
        return bytes / (1024.0 * 1024.0 * 1024.0);
    }

    public static double round(double value, int places) {
        double scale = Math.pow(10, places);
        return Math.round(value * scale) / scale;
    }

    public static String formatUptime(long seconds) {
        long days = seconds / 86400;
        long hours = (seconds % 86400) / 3600;
        long minutes = (seconds % 3600) / 60;
        if (days > 0)
            return String.format("%dj %dh %dm", days, hours, minutes);
        return String.format("%dh %dm", hours, minutes);
    }

    public static String formatSpeed(long bytesPerSec) {
        if (bytesPerSec <= 0)
            return "0 B/s";
        if (bytesPerSec < 1024)
            return bytesPerSec + " B/s";
        int exp = (int) (Math.log(bytesPerSec) / Math.log(1024));
        char pre = "KMGTPE".charAt(exp - 1);
        return String.format("%.1f %cB/s", bytesPerSec / Math.pow(1024, exp), pre);
    }
}