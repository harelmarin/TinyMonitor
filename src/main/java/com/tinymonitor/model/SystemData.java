package com.tinymonitor.model;

public class SystemData {
    private String osName;
    private String uptime;
    private String cpuName;
    private double cpuUsage;
    private double ramUsedGb;
    private double ramTotalGb;
    private double ramUsagePercent;
    private double diskFreeGb;
    private double diskTotalGb;
    private double diskUsagePercent;
    private String gpuName;
    private String localIp;
    private double batteryLevel;
    private String gitBranch;
    private boolean dockerRunning;
    private boolean postgresRunning;
    private String listeningPorts;

    public SystemData() {
    }

    public String getOsName() {
        return osName;
    }

    public void setOsName(String osName) {
        this.osName = osName;
    }

    public String getUptime() {
        return uptime;
    }

    public void setUptime(String uptime) {
        this.uptime = uptime;
    }

    public String getCpuName() {
        return cpuName;
    }

    public void setCpuName(String cpuName) {
        this.cpuName = cpuName;
    }

    public double getCpuUsage() {
        return cpuUsage;
    }

    public void setCpuUsage(double cpuUsage) {
        this.cpuUsage = cpuUsage;
    }

    public double getRamUsedGb() {
        return ramUsedGb;
    }

    public void setRamUsedGb(double ramUsedGb) {
        this.ramUsedGb = ramUsedGb;
    }

    public double getRamTotalGb() {
        return ramTotalGb;
    }

    public void setRamTotalGb(double ramTotalGb) {
        this.ramTotalGb = ramTotalGb;
    }

    public double getRamUsagePercent() {
        return ramUsagePercent;
    }

    public void setRamUsagePercent(double ramUsagePercent) {
        this.ramUsagePercent = ramUsagePercent;
    }

    public double getDiskFreeGb() {
        return diskFreeGb;
    }

    public void setDiskFreeGb(double diskFreeGb) {
        this.diskFreeGb = diskFreeGb;
    }

    public double getDiskTotalGb() {
        return diskTotalGb;
    }

    public void setDiskTotalGb(double diskTotalGb) {
        this.diskTotalGb = diskTotalGb;
    }

    public double getDiskUsagePercent() {
        return diskUsagePercent;
    }

    public void setDiskUsagePercent(double diskUsagePercent) {
        this.diskUsagePercent = diskUsagePercent;
    }

    public String getGpuName() {
        return gpuName;
    }

    public void setGpuName(String gpuName) {
        this.gpuName = gpuName;
    }

    public String getLocalIp() {
        return localIp;
    }

    public void setLocalIp(String localIp) {
        this.localIp = localIp;
    }

    public double getBatteryLevel() {
        return batteryLevel;
    }

    public void setBatteryLevel(double batteryLevel) {
        this.batteryLevel = batteryLevel;
    }

    public String getGitBranch() {
        return gitBranch;
    }

    public void setGitBranch(String gitBranch) {
        this.gitBranch = gitBranch;
    }

    public boolean isDockerRunning() {
        return dockerRunning;
    }

    public void setDockerRunning(boolean dockerRunning) {
        this.dockerRunning = dockerRunning;
    }

    public boolean isPostgresRunning() {
        return postgresRunning;
    }

    public void setPostgresRunning(boolean postgresRunning) {
        this.postgresRunning = postgresRunning;
    }

    public String getListeningPorts() {
        return listeningPorts;
    }

    public void setListeningPorts(String listeningPorts) {
        this.listeningPorts = listeningPorts;
    }
}