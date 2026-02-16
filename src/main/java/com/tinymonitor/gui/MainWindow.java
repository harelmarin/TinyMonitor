package com.tinymonitor.gui;

import com.tinymonitor.service.HardwareService;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.util.Duration;

import java.util.Objects;

public class MainWindow {

    private final HardwareService service = HardwareService.getInstance();
    private MainController controller;
    private Stage stage;
    private double xOffset = 0;
    private double yOffset = 0;

    public void show(Stage stage) {
        this.stage = stage;

        stage.initStyle(StageStyle.TRANSPARENT);

        setupNormalMode();
        stage.setTitle("TinyMonitor");

        stage.show();

        Timeline timeline = new Timeline(
                new KeyFrame(Duration.seconds(1), e -> {
                    if (controller != null) {
                        controller.updateView(service.getCurrentStats());
                    }
                }));
        timeline.setCycleCount(Animation.INDEFINITE);
        timeline.play();
    }

    private void makeDraggable(Parent root) {
        root.setOnMousePressed((MouseEvent event) -> {
            xOffset = event.getSceneX();
            yOffset = event.getSceneY();
        });
        root.setOnMouseDragged((MouseEvent event) -> {
            stage.setX(event.getScreenX() - xOffset);
            stage.setY(event.getScreenY() - yOffset);
        });
    }

    private void setupNormalMode() {
        VBox root = new VBox(15);
        root.getStyleClass().add("main-container");
        root.setPrefWidth(300);
        makeDraggable(root);

        HBox headerBox = new HBox(10);
        headerBox.setAlignment(Pos.CENTER_LEFT);

        Button closeButton = new Button("✕");
        closeButton.getStyleClass().add("window-close-button");
        closeButton.setOnAction(e -> System.exit(0));

        Label titleLabel = new Label("SYSTEM MONITOR");
        titleLabel.getStyleClass().add("header-text");

        Region headerSpacer = new Region();
        HBox.setHgrow(headerSpacer, Priority.ALWAYS);

        headerBox.getChildren().addAll(closeButton, titleLabel, headerSpacer);

        Label osLabel = new Label("macOS Sonoma 14.2");
        Label uptimeLabel = new Label("Uptime: 2j 4h 12m");
        uptimeLabel.getStyleClass().add("label");

        Label cpuValue = new Label("15%");
        ProgressBar cpuBar = new ProgressBar(0.15);
        VBox cpuBox = createStatBox("CPU", cpuValue, cpuBar);

        Label ramValue = new Label("8.5 / 16.0 Go");
        ProgressBar ramBar = new ProgressBar(0.53);
        VBox ramBox = createStatBox("RAM", ramValue, ramBar);

        Label diskValue = new Label("245 / 500 Go");
        ProgressBar diskBar = new ProgressBar(0.49);
        VBox diskBox = createStatBox("DISK", diskValue, diskBar);

        Label gpuLabel = new Label("GPU: Apple M3 Pro");

        Label localIpLabel = new Label("Local IP: 192.168.1.42");
        localIpLabel.getStyleClass().add("label");

        Label batteryValue = new Label("84%");
        ProgressBar batteryBar = new ProgressBar(0.84);
        VBox batteryBox = createStatBox("BATTERY", batteryValue, batteryBar);

        // Dev Section
        Label gitLabel = new Label("Git: master");
        gitLabel.getStyleClass().add("label");

        HBox servicesBox = new HBox(15);
        Label dockerStatus = new Label("Docker");
        Label postgresStatus = new Label("Postgres");
        dockerStatus.getStyleClass().add("status-tag");
        postgresStatus.getStyleClass().add("status-tag");
        servicesBox.getChildren().addAll(dockerStatus, postgresStatus);

        Label portsLabel = new Label("Ports Actifs: Scannage...");
        portsLabel.getStyleClass().add("label");
        portsLabel.setStyle("-fx-font-size: 10px; -fx-opacity: 0.8; -fx-font-weight: bold;");

        controller = new MainController(osLabel, uptimeLabel, cpuValue, cpuBar, ramValue, ramBar,
                diskValue, diskBar, gpuLabel, localIpLabel,
                batteryValue, batteryBar, gitLabel, dockerStatus, postgresStatus, portsLabel);

        root.getChildren().addAll(headerBox, osLabel, uptimeLabel, cpuBox, ramBox, diskBox, gpuLabel, localIpLabel,
                batteryBox, gitLabel, servicesBox, portsLabel);

        updateScene(root);
        stage.setAlwaysOnTop(true);
    }

    private void updateScene(Parent root) {
        if (stage.getScene() == null) {
            Scene scene = new Scene(root);
            scene.setFill(Color.TRANSPARENT);
            scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("/style.css")).toExternalForm());
            stage.setScene(scene);
        } else {
            stage.getScene().setRoot(root);
            stage.getScene().setFill(Color.TRANSPARENT);
            stage.sizeToScene();
        }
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