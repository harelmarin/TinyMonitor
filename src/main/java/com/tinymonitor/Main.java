package com.tinymonitor;

import oshi.SystemInfo;
import oshi.hardware.CentralProcessor;
import oshi.hardware.HardwareAbstractionLayer;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- TinyMonitor : Scan en cours ---");

        SystemInfo si = new SystemInfo();
        HardwareAbstractionLayer hal = si.getHardware();
        CentralProcessor cpu = hal.getProcessor();

        String modele = cpu.getProcessorIdentifier().getName();
        int cœurs = cpu.getPhysicalProcessorCount();

        System.out.println("Processeur : " + modele);
        System.out.println("Cœurs physiques : " + cœurs);

        long memoireTotale = hal.getMemory().getTotal();
        System.out.println("RAM Totale : " + (memoireTotale / 1024 / 1024 / 1024) + " Go");
    }
}