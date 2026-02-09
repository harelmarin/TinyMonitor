package com.tinymonitor.model;

public class SystemData {

    private String cpuName;
    private double cpuUsage; // en %
    private double ramUsedGb;
    private double ramTotalGb;
    private double ramUsagePercent;
    private double diskFreeGb;
    private double diskTotalGb;

    public SystemData() {}

    public String getCpuName() { return cpuName; }
    public void setCpuName(String cpuName) { this.cpuName = cpuName; }

    public double getCpuUsage() { return cpuUsage; }
    public void setCpuUsage(double cpuUsage) { this.cpuUsage = cpuUsage; }

    public double getRamUsedGb() { return ramUsedGb; }
    public void setRamUsedGb(double ramUsedGb) { this.ramUsedGb = ramUsedGb; }

    public double getRamTotalGb() { return ramTotalGb; }
    public void setRamTotalGb(double ramTotalGb) { this.ramTotalGb = ramTotalGb; }

    public double getRamUsagePercent() { return ramUsagePercent; }
    public void setRamUsagePercent(double ramUsagePercent) { this.ramUsagePercent = ramUsagePercent; }
    public double getDiskFreeGb() { return diskFreeGb; }

    public void setDiskFreeGb(double diskFreeGb) { this.diskFreeGb = diskFreeGb; }

    public double getDiskTotalGb() { return diskTotalGb; }
    public void setDiskTotalGb(double diskTotalGb) { this.diskTotalGb = diskTotalGb; }
}