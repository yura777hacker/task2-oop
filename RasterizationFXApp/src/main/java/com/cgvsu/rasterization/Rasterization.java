package com.cgvsu.rasterization;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.PixelWriter;
import javafx.scene.paint.Color;

import java.util.List;

public class Rasterization {

    public static void drawAll(PixelWriter pixelWriter, List<Rasterizable> shapes) {
        for (Rasterizable shape : shapes) {
            shape.draw(pixelWriter);
        }
    }

    public static void drawRectangle(
            final GraphicsContext graphicsContext,
            final int x, final int y,
            final int width, final int height,
            final Color color) {
        new RectangleShape(x, y, width, height, color).draw(graphicsContext.getPixelWriter());
    }

    public static void drawDDALineWithInterpolation(
            PixelWriter pixelWriter,
            int x0, int y0, int x1, int y1,
            Color color0, Color color1) {
        new DDALine(x0, y0, x1, y1, color0, color1).draw(pixelWriter);
    }
}
