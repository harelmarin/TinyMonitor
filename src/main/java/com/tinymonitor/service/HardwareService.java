package com.tinymonitor.service;

import com.tinymonitor.model.SystemData;
import com.tinymonitor.utils.Convertisseur; // On importe ton utilitaire
import oshi.SystemInfo;
import oshi.hardware.CentralProcessor;
import oshi.hardware.GlobalMemory;
import oshi.hardware.HardwareAbstractionLayer;
import oshi.software.os.FileSystem;
import oshi.software.os.OSFileStore;

import java.util.List;

public class HardwareService {

    private static HardwareService instance;

    public static HardwareService getInstance() {
        if (instance == null) {
            instance = new HardwareService();
        }
        return instance;
    }

    private final SystemInfo si = new SystemInfo();
    private final HardwareAbstractionLayer hal = si.getHardware();
    private final CentralProcessor cpu = hal.getProcessor();
    private long[] prevTicks = new long[CentralProcessor.TickType.values().length];

    private HardwareService() {}

    public SystemData getCurrentStats() {
        SystemData data = new SystemData();

        data.setCpuName(cpu.getProcessorIdentifier().getName());
        double cpuLoad = cpu.getSystemCpuLoadBetweenTicks(prevTicks) * 100;
        prevTicks = cpu.getSystemCpuLoadTicks();
        data.setCpuUsage(cpuLoad);

        GlobalMemory memory = hal.getMemory();
        long totalRam = memory.getTotal();
        long usedRam = totalRam - memory.getAvailable();

        data.setRamTotalGb(Convertisseur.toGb(totalRam));
        data.setRamUsedGb(Convertisseur.toGb(usedRam));
        data.setRamUsagePercent(((double) usedRam / totalRam) * 100);

        FileSystem fs = si.getOperatingSystem().getFileSystem();
        List<OSFileStore> drives = fs.getFileStores();
        if (!drives.isEmpty()) {
            OSFileStore mainDrive = drives.getFirst();
            data.setDiskTotalGb(Convertisseur.toGb(mainDrive.getTotalSpace()));
            data.setDiskFreeGb(Convertisseur.toGb(mainDrive.getUsableSpace()));
        }

        return data;
    }
}