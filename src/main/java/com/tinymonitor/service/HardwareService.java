package com.tinymonitor.service;

import com.tinymonitor.model.SystemData;
import com.tinymonitor.utils.Convertisseur;
import oshi.SystemInfo;
import oshi.hardware.*;
import oshi.software.os.FileSystem;
import oshi.software.os.OSFileStore;
import oshi.software.os.OperatingSystem;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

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

        data.setGitBranch(fetchGitBranch());
        data.setDockerRunning(checkPort(2375) || checkProcess("Docker"));
        data.setPostgresRunning(checkPort(5432));
        data.setListeningPorts(fetchActivePorts());

        return data;
    }

    private String fetchGitBranch() {
        try {
            ProcessBuilder pb = new ProcessBuilder("git", "rev-parse", "--abbrev-ref", "HEAD");
            pb.directory(new File(System.getProperty("user.dir")));
            Process p = pb.start();
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(p.getInputStream()));
            String branch = reader.readLine();
            return (branch != null && !branch.isEmpty()) ? branch : "N/A";
        } catch (Exception e) {
            return "N/A";
        }
    }

    private boolean checkPort(int port) {
        try (Socket socket = new Socket()) {
            socket.connect(new InetSocketAddress("localhost", port), 100);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private boolean checkProcess(String name) {
        return os.getProcesses().stream()
                .anyMatch(p -> p.getName().toLowerCase().contains(name.toLowerCase()));
    }

    private String fetchActivePorts() {
        // Liste des ports typiquement utilisés par les devs
        java.util.Set<Integer> devPorts = java.util.Set.of(
                80, 443, 3000, 3001, 3306, 4000, 4200, 5000, 5173, 5432,
                6379, 7000, 8000, 8080, 8081, 9000, 9090, 9200, 27017);

        if (os.getFamily().toLowerCase().contains("mac")) {
            try {
                ProcessBuilder pb = new ProcessBuilder("sh", "-c",
                        "lsof -iTCP -sTCP:LISTEN -P -n | awk '{print $9}' | cut -d: -f2 | sort -u");
                Process p = pb.start();
                BufferedReader reader = new BufferedReader(new InputStreamReader(p.getInputStream()));
                List<String> activeDevPorts = new ArrayList<>();
                String line;
                while ((line = reader.readLine()) != null) {
                    try {
                        int port = Integer.parseInt(line.trim());
                        if (devPorts.contains(port)) {
                            activeDevPorts.add(String.valueOf(port));
                        }
                    } catch (NumberFormatException ignored) {
                    }
                }
                if (activeDevPorts.isEmpty())
                    return "None";
                return String.join(", ", activeDevPorts);
            } catch (Exception e) {
                // Fallback
            }
        }

        // Fallback or non-mac
        List<String> active = new ArrayList<>();
        for (int port : devPorts) {
            if (checkPort(port)) {
                active.add(String.valueOf(port));
            }
        }
        return active.isEmpty() ? "None" : String.join(", ", active);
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