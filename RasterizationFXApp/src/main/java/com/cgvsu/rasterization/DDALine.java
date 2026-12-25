package com.cgvsu.rasterization;

import javafx.scene.image.PixelWriter;
import javafx.scene.paint.Color;

public class DDALine implements Rasterizable {
    private final int x0;
    private final int y0;
    private final int x1;
    private final int y1;
    private final Color color0;
    private final Color color1;

    public DDALine(int x0, int y0, int x1, int y1, Color color0, Color color1) {
        this.x0 = x0;
        this.y0 = y0;
        this.x1 = x1;
        this.y1 = y1;
        this.color0 = color0;
        this.color1 = color1;
    }

    @Override
    public void draw(PixelWriter pixelWriter) {
        double dx = x1 - x0;
        double dy = y1 - y0;
        int steps = (int) Math.max(Math.abs(dx), Math.abs(dy));

        if (steps == 0) {
            pixelWriter.setColor(x0, y0, color0);
            return;
        }

        double xIncrement = dx / steps;
        double yIncrement = dy / steps;
        double x = x0;
        double y = y0;

        for (int i = 0; i <= steps; i++) {
            int pixelX = (int) Math.round(x);
            int pixelY = (int) Math.round(y);
            double t = (double) i / steps;
            pixelWriter.setColor(pixelX, pixelY, ColorInterpolator.interpolate(color0, color1, t));
            x += xIncrement;
            y += yIncrement;
        }
    }
}
