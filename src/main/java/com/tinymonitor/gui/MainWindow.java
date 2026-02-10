package com.tinymonitor.gui;

import com.tinymonitor.service.HardwareService;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.Objects;

public class MainWindow {

    private final HardwareService service = HardwareService.getInstance();
    private MainController controller;

    public void show(Stage stage) {
        VBox root = new VBox(15);
        root.setPadding(new Insets(20));
        root.getStyleClass().add("main-container");
        root.setPrefWidth(240);

        Label titleLabel = new Label("SYSTEM MONITOR");
        titleLabel.getStyleClass().add("header-text");

        Label osLabel = new Label("--");
        Label uptimeLabel = new Label("Uptime: --");
        uptimeLabel.getStyleClass().add("label");

        Label cpuValue = new Label("--%");
        ProgressBar cpuBar = new ProgressBar(0);
        VBox cpuBox = createStatBox("CPU", cpuValue, cpuBar);

        Label ramValue = new Label("--/-- Go");
        ProgressBar ramBar = new ProgressBar(0);
        VBox ramBox = createStatBox("RAM", ramValue, ramBar);

        Label diskValue = new Label("--/-- Go");
        ProgressBar diskBar = new ProgressBar(0);
        VBox diskBox = createStatBox("DISK", diskValue, diskBar);

        Label gpuLabel = new Label("GPU: --");

        Label localIpLabel = new Label("Local IP: --");
        localIpLabel.getStyleClass().add("label");

        Label batteryValue = new Label("--%");
        ProgressBar batteryBar = new ProgressBar(0);
        VBox batteryBox = createStatBox("BATTERY", batteryValue, batteryBar);

        controller = new MainController(osLabel, uptimeLabel, cpuValue, cpuBar, ramValue, ramBar,
                diskValue, diskBar, gpuLabel, localIpLabel,
                batteryValue, batteryBar);

        root.getChildren().addAll(titleLabel, osLabel, uptimeLabel, cpuBox, ramBox, diskBox, gpuLabel, localIpLabel,
                batteryBox);

        Timeline timeline = new Timeline(
                new KeyFrame(Duration.seconds(1), e -> controller.updateView(service.getCurrentStats())));
        timeline.setCycleCount(Animation.INDEFINITE);
        timeline.play();

        Scene scene = new Scene(root);
        scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("/style.css")).toExternalForm());

        stage.setTitle("TinyMonitor");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    private VBox createStatBox(String title, Label valueLabel, ProgressBar bar) {
        VBox box = new VBox(4);
        HBox header = new HBox();
        Label titleLabel = new Label(title);
        titleLabel.getStyleClass().add("label");
        valueLabel.getStyleClass().add("value-label");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        header.getChildren().addAll(titleLabel, spacer, valueLabel);
        bar.setMaxWidth(Double.MAX_VALUE);

        box.getChildren().addAll(header, bar);
        return box;
    }
}