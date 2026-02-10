package com.tinymonitor.service;

import com.tinymonitor.model.SystemData;
import com.tinymonitor.utils.Convertisseur;
import oshi.SystemInfo;
import oshi.hardware.*;
import oshi.software.os.FileSystem;
import oshi.software.os.OSFileStore;
import oshi.software.os.OperatingSystem;

import java.net.InetAddress;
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
    private final OperatingSystem os = si.getOperatingSystem();
    private final CentralProcessor cpu = hal.getProcessor();
    private long[] prevTicks = new long[CentralProcessor.TickType.values().length];

    private HardwareService() {
    }

    public SystemData getCurrentStats() {
        SystemData data = new SystemData();

        // OS & Uptime
        data.setOsName(os.getFamily() + " " + os.getVersionInfo().getVersion());
        data.setUptime(Convertisseur.formatUptime(os.getSystemUptime()));

        // CPU
        data.setCpuName(cpu.getProcessorIdentifier().getName());
        double cpuLoad = cpu.getSystemCpuLoadBetweenTicks(prevTicks) * 100;
        prevTicks = cpu.getSystemCpuLoadTicks();
        data.setCpuUsage(cpuLoad);

        // RAM
        GlobalMemory memory = hal.getMemory();
        long totalRam = memory.getTotal();
        long usedRam = totalRam - memory.getAvailable();
        data.setRamTotalGb(Convertisseur.toGb(totalRam));
        data.setRamUsedGb(Convertisseur.toGb(usedRam));
        data.setRamUsagePercent(((double) usedRam / totalRam) * 100);

        // Disk
        FileSystem fs = os.getFileSystem();
        List<OSFileStore> drives = fs.getFileStores();
        if (!drives.isEmpty()) {
            OSFileStore mainDrive = drives.stream()
                    .filter(store -> store.getMount().equals("/"))
                    .findFirst()
                    .orElse(drives.get(0));

            long totalSpace = mainDrive.getTotalSpace();
            long usableSpace = mainDrive.getUsableSpace();
            long usedSpace = totalSpace - usableSpace;

            data.setDiskTotalGb(Convertisseur.toGb(totalSpace));
            data.setDiskFreeGb(Convertisseur.toGb(usableSpace));
            data.setDiskUsagePercent(((double) usedSpace / totalSpace) * 100);
        }

        // GPU
        List<GraphicsCard> graphicsCards = hal.getGraphicsCards();
        if (!graphicsCards.isEmpty()) {
            data.setGpuName(graphicsCards.getFirst().getName());
        } else {
            data.setGpuName("N/A");
        }

        // IP Address (Local only)
        data.setLocalIp(fetchLocalIp());

        // Battery
        List<PowerSource> powerSources = hal.getPowerSources();
        if (!powerSources.isEmpty()) {
            data.setBatteryLevel(powerSources.getFirst().getRemainingCapacityPercent() * 100);
        } else {
            data.setBatteryLevel(-1);
        }

        return data;
    }

    private String fetchLocalIp() {
        try {
            return InetAddress.getLocalHost().getHostAddress();
        } catch (Exception e) {
            return "N/A";
        }
    }
}