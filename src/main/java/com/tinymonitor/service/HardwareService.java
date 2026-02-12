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

        data.setOsName(os.getFamily() + " " + os.getVersionInfo().getVersion());
        data.setUptime(Convertisseur.formatUptime(os.getSystemUptime()));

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

        List<GraphicsCard> graphicsCards = hal.getGraphicsCards();
        if (!graphicsCards.isEmpty()) {
            data.setGpuName(graphicsCards.getFirst().getName());
        } else {
            data.setGpuName("N/A");
        }

        data.setLocalIp(fetchLocalIp());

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
            java.util.Enumeration<java.net.NetworkInterface> interfaces = java.net.NetworkInterface
                    .getNetworkInterfaces();
            while (interfaces.hasMoreElements()) {
                java.net.NetworkInterface iface = interfaces.nextElement();

                if (iface.isLoopback() || !iface.isUp()) {
                    continue;
                }

                java.util.Enumeration<java.net.InetAddress> addresses = iface.getInetAddresses();
                while (addresses.hasMoreElements()) {
                    java.net.InetAddress addr = addresses.nextElement();

                    if (addr instanceof java.net.Inet4Address && addr.isSiteLocalAddress()) {
                        return addr.getHostAddress();
                    }
                }
            }

            interfaces = java.net.NetworkInterface.getNetworkInterfaces();
            while (interfaces.hasMoreElements()) {
                java.net.NetworkInterface iface = interfaces.nextElement();
                if (iface.isLoopback() || !iface.isUp())
                    continue;

                java.util.Enumeration<java.net.InetAddress> addresses = iface.getInetAddresses();
                while (addresses.hasMoreElements()) {
                    java.net.InetAddress addr = addresses.nextElement();
                    if (addr instanceof java.net.Inet4Address) {
                        return addr.getHostAddress();
                    }
                }
            }

            return InetAddress.getLocalHost().getHostAddress();
        } catch (Exception e) {
            return "N/A";
        }
    }
}