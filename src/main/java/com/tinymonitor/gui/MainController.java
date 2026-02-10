package com.tinymonitor.gui;

import com.tinymonitor.model.SystemData;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.VBox;

public class MainController {

    private final Label osLabel;
    private final Label uptimeLabel;

    private final Label cpuValue;
    private final ProgressBar cpuBar;

    private final Label ramValue;
    private final ProgressBar ramBar;

    private final Label diskValue;
    private final ProgressBar diskBar;

    private final Label gpuLabel;
    private final Label localIpLabel;

    private final Label batteryValue;
    private final ProgressBar batteryBar;

    public MainController(Label osLabel, Label uptimeLabel, Label cpuValue, ProgressBar cpuBar,
            Label ramValue, ProgressBar ramBar, Label diskValue, ProgressBar diskBar,
            Label gpuLabel, Label localIpLabel,
            Label batteryValue, ProgressBar batteryBar) {
        this.osLabel = osLabel;
        this.uptimeLabel = uptimeLabel;
        this.cpuValue = cpuValue;
        this.cpuBar = cpuBar;
        this.ramValue = ramValue;
        this.ramBar = ramBar;
        this.diskValue = diskValue;
        this.diskBar = diskBar;
        this.gpuLabel = gpuLabel;
        this.localIpLabel = localIpLabel;
        this.batteryValue = batteryValue;
        this.batteryBar = batteryBar;
    }

    public void updateView(SystemData stats) {
        osLabel.setText(stats.getOsName());
        uptimeLabel.setText("Uptime: " + stats.getUptime());

        double cpuP = Math.max(0, Math.min(1.0, stats.getCpuUsage() / 100.0));
        double ramP = Math.max(0, Math.min(1.0, stats.getRamUsagePercent() / 100.0));
        double diskP = Math.max(0, Math.min(1.0, stats.getDiskUsagePercent() / 100.0));

        cpuValue.setText(String.format("%.1f%%", stats.getCpuUsage()));
        cpuBar.setProgress(cpuP);

        ramValue.setText(String.format("%.1f / %.1f Go", stats.getRamUsedGb(), stats.getRamTotalGb()));
        ramBar.setProgress(ramP);

        diskValue.setText(String.format("%.1f / %.1f Go", stats.getDiskTotalGb() - stats.getDiskFreeGb(),
                stats.getDiskTotalGb()));
        diskBar.setProgress(diskP);

        gpuLabel.setText("GPU: " + stats.getGpuName());
        localIpLabel.setText("Local IP: " + stats.getLocalIp());

        if (stats.getBatteryLevel() >= 0) {
            double battP = Math.max(0, Math.min(1.0, stats.getBatteryLevel() / 100.0));
            batteryValue.setText(String.format("%.0f%%", stats.getBatteryLevel()));
            batteryBar.setProgress(battP);
            setParentVisible(batteryValue, true);
        } else {
            setParentVisible(batteryValue, false);
        }
    }

    private void setParentVisible(Label label, boolean visible) {
        if (label.getParent() != null && label.getParent().getParent() instanceof VBox) {
            VBox box = (VBox) label.getParent().getParent();
            box.setVisible(visible);
            box.setManaged(visible);
        }
    }
}