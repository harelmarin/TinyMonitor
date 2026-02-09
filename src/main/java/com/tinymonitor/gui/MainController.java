package com.tinymonitor.gui;

import com.tinymonitor.model.SystemData;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;

public class MainController {

    private final Label cpuLabel;
    private final ProgressBar cpuBar;
    private final Label ramLabel;
    private final ProgressBar ramBar;

    public MainController(Label cpuLabel, ProgressBar cpuBar, Label ramLabel, ProgressBar ramBar) {
        this.cpuLabel = cpuLabel;
        this.cpuBar = cpuBar;
        this.ramLabel = ramLabel;
        this.ramBar = ramBar;
    }

    public void updateView(SystemData stats) {
        cpuLabel.setText(String.format("CPU: %.1f%%", stats.getCpuUsage()));
        cpuBar.setProgress(stats.getCpuUsage() / 100.0);

        ramLabel.setText(String.format("RAM: %.2f / %.2f Go", stats.getRamUsedGb(), stats.getRamTotalGb()));
        ramBar.setProgress(stats.getRamUsagePercent() / 100.0);
    }
}