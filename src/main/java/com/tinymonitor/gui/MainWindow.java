package com.tinymonitor.gui;

import com.tinymonitor.service.HardwareService;
import javafx.animation.Animation; // Import pour l'accès statique
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.Objects;

public class MainWindow {

    private final HardwareService service = HardwareService.getInstance();
    private MainController controller;

    public void show(Stage stage) {
        Label titleLabel = new Label("TINY MONITOR");
        titleLabel.getStyleClass().add("header-text");

        Label cpuLabel = new Label("CPU: --%");
        ProgressBar cpuBar = new ProgressBar(0);
        Label ramLabel = new Label("RAM: --/-- Go");
        ProgressBar ramBar = new ProgressBar(0);

        cpuBar.setMaxWidth(Double.MAX_VALUE);
        ramBar.setMaxWidth(Double.MAX_VALUE);

        controller = new MainController(cpuLabel, cpuBar, ramLabel, ramBar);

        VBox root = new VBox(15, titleLabel, cpuLabel, cpuBar, ramLabel, ramBar);
        root.setPadding(new Insets(25));
        root.getStyleClass().add("main-container");

        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> controller.updateView(service.getCurrentStats())));
        timeline.setCycleCount(Animation.INDEFINITE);
        timeline.play();

        Scene scene = new Scene(root, 350, 300);

        scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("/style.css")).toExternalForm());

        stage.setTitle("TinyMonitor");
        stage.setScene(scene);
        stage.show();
    }
}