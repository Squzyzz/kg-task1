package ru.vsu.cs.task1;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Star extends AbstractEntity {
    private final double size;

    public Star(double x, double y, double size, double speedX) {
        super(x, y);
        if (size <= 0) {
            throw new IllegalArgumentException("Размер звезды должен быть больше 0");
        }
        this.size = size;
        this.speedX = speedX;
    }

    @Override
    public void draw(GraphicsContext gc) {
        gc.setFill(Color.WHITE);
        if (size > 2) {
            gc.fillOval(x, y, size, size);
        } else {
            gc.fillRect(x, y, size, size);
        }
    }
}