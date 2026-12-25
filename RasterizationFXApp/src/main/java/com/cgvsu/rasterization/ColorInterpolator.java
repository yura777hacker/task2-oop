package com.cgvsu.rasterization;

import javafx.scene.paint.Color;

public class ColorInterpolator {
    public static Color interpolate(Color c0, Color c1, double t) {
        double clampedT = Math.max(0.0, Math.min(1.0, t));
        double r = c0.getRed() + clampedT * (c1.getRed() - c0.getRed());
        double g = c0.getGreen() + clampedT * (c1.getGreen() - c0.getGreen());
        double b = c0.getBlue() + clampedT * (c1.getBlue() - c0.getBlue());
        double opacity = c0.getOpacity() + clampedT * (c1.getOpacity() - c0.getOpacity());
        return Color.color(r, g, b, opacity);
    }
}
