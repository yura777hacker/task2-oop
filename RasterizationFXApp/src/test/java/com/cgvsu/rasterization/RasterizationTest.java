package com.cgvsu.rasterization;

import javafx.scene.image.PixelFormat;
import javafx.scene.image.PixelReader;
import javafx.scene.image.PixelWriter;
import javafx.scene.paint.Color;
import org.junit.jupiter.api.Test;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class RasterizationTest {

    private static class FakePixelWriter implements PixelWriter {
        final Map<String, Color> pixels = new HashMap<>();

        @Override
        public void setColor(int x, int y, Color c) {
            pixels.put(x + "," + y, c);
        }

        @Override public PixelFormat getPixelFormat() { return null; }
        @Override public int getArgb(int x, int y) { return 0; }
        @Override public void setArgb(int x, int y, int argb) {}
        @Override public <T extends Buffer> void setPixels(int x, int y, int w, int h, PixelFormat<T> pixelformat, T buffer, int scanlineStride) {}
        @Override public void setPixels(int x, int y, int w, int h, PixelFormat<ByteBuffer> pixelformat, byte[] buffer, int offset, int scanlineStride) {}
        @Override public void setPixels(int x, int y, int w, int h, PixelFormat<IntBuffer> pixelformat, int[] buffer, int offset, int scanlineStride) {}
        @Override public void setPixels(int dstx, int dsty, int w, int h, PixelReader reader, int srcx, int srcy) {}
    }

    @Test
    void interpolatesColorCorrectly() {
        Color mid = ColorInterpolator.interpolate(Color.BLACK, Color.WHITE, 0.5);
        assertEquals(0.5, mid.getRed(), 0.001);
        assertEquals(0.5, mid.getGreen(), 0.001);
        assertEquals(0.5, mid.getBlue(), 0.001);
    }

    @Test
    void rectangleDrawsExactPixelCount() {
        FakePixelWriter writer = new FakePixelWriter();
        new RectangleShape(10, 20, 4, 3, Color.RED).draw(writer);

        assertEquals(12, writer.pixels.size());
        assertEquals(Color.RED, writer.pixels.get("10,20"));
        assertEquals(Color.RED, writer.pixels.get("13,22"));
    }

    @Test
    void ddaSinglePointLineDrawsOnePixel() {
        FakePixelWriter writer = new FakePixelWriter();
        new DDALine(5, 5, 5, 5, Color.ORANGE, Color.BLUE).draw(writer);

        assertEquals(1, writer.pixels.size());
        assertEquals(Color.ORANGE, writer.pixels.get("5,5"));
    }

    @Test
    void drawAllCallsShapesPolymorphically() {
        FakePixelWriter writer = new FakePixelWriter();
        List<Rasterizable> shapes = List.of(
                new RectangleShape(0, 0, 2, 2, Color.GREEN),
                new DDALine(10, 10, 12, 10, Color.RED, Color.BLUE)
        );

        Rasterization.drawAll(writer, shapes);
        assertEquals(7, writer.pixels.size());
    }
}
