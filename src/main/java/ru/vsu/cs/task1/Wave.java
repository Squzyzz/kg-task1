package ru.vsu.cs.task1;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.shape.ArcType;

public class Wave extends AbstractEntity {
    private final double waveWidth = 40;

    public Wave(double x, double y, double speedX) {
        super(x, y);
        this.speedX = speedX;
    }

    @Override
    public void draw(GraphicsContext gc) {
        gc.setStroke(Color.rgb(0, 105, 148, 0.6));
        gc.setLineWidth(2);

        for (int i = -100; i < screenWidth + 100; i += waveWidth) {
            gc.strokeArc(x + i, y, waveWidth, 20, 0, 180, ArcType.OPEN);
        }
    }
}