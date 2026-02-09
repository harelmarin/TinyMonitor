package com.tinymonitor.utils;

public class Convertisseur {

    public static double toGb(long bytes) {
        return bytes / (1024.0 * 1024.0 * 1024.0);
    }

    public static double round(double value, int places) {
        double scale = Math.pow(10, places);
        return Math.round(value * scale) / scale;
    }
}