package com.cgvsu.rasterizationfxapp;

import com.cgvsu.rasterization.DDALine;
import com.cgvsu.rasterization.Rasterizable;
import com.cgvsu.rasterization.Rasterization;
import com.cgvsu.rasterization.RectangleShape;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RasterizationController {

    @FXML
    AnchorPane anchorPane;
    @FXML
    private Canvas canvas;

    private final List<Rasterizable> shapes = new ArrayList<>();
    private final Random random = new Random();

    @FXML
    private void initialize() {
        anchorPane.prefWidthProperty().addListener((ov, oldValue, newValue) -> {
            canvas.setWidth(newValue.doubleValue());
            redraw();
        });
        anchorPane.prefHeightProperty().addListener((ov, oldValue, newValue) -> {
            canvas.setHeight(newValue.doubleValue());
            redraw();
        });

        setupControls();
        loadDefaultScene();
        redraw();
    }

    private void setupControls() {
        Button addLineBtn = new Button("Добавить линию");
        addLineBtn.setOnAction(e -> {
            shapes.add(new DDALine(
                    random.nextInt(600), random.nextInt(450),
                    random.nextInt(600), random.nextInt(450),
                    randomColor(), randomColor()
            ));
            redraw();
        });

        Button addRectBtn = new Button("Добавить прямоугольник");
        addRectBtn.setOnAction(e -> {
            shapes.add(new RectangleShape(
                    random.nextInt(550), random.nextInt(400),
                    40 + random.nextInt(120), 40 + random.nextInt(120),
                    randomColor()
            ));
            redraw();
        });

        Button clearBtn = new Button("Очистить");
        clearBtn.setOnAction(e -> {
            shapes.clear();
            redraw();
        });

        Button resetBtn = new Button("Сбросить сцену");
        resetBtn.setOnAction(e -> {
            loadDefaultScene();
            redraw();
        });

        HBox controls = new HBox(10, addLineBtn, addRectBtn, clearBtn, resetBtn);
        controls.setPadding(new Insets(10));
        AnchorPane.setTopAnchor(controls, 10.0);
        AnchorPane.setLeftAnchor(controls, 10.0);
        anchorPane.getChildren().add(controls);
    }

    private void loadDefaultScene() {
        shapes.clear();
        shapes.add(new RectangleShape(200, 300, 200, 100, Color.CHOCOLATE));
        shapes.add(new RectangleShape(250, 250, 50, 200, Color.AQUA));
        shapes.add(new DDALine(50, 50, 200, 200, Color.RED, Color.BLUE));
        shapes.add(new DDALine(300, 300, 150, 100, Color.GREEN, Color.YELLOW));
        shapes.add(new DDALine(50, 350, 250, 350, Color.BLACK, Color.WHITE));
        shapes.add(new DDALine(350, 50, 350, 250, Color.MAGENTA, Color.CYAN));
        shapes.add(new DDALine(400, 400, 400, 400, Color.ORANGE, Color.ORANGE));
    }

    private void redraw() {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        Rasterization.drawAll(gc.getPixelWriter(), shapes);
    }

    private Color randomColor() {
        return Color.color(random.nextDouble(), random.nextDouble(), random.nextDouble());
    }
}
