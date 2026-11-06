package ru.vsu.cs.task1;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Lighthouse extends AbstractEntity {
    private double targetX = 400;
    private double targetY = 300;
    private final double lightOriginX;
    private final double lightOriginY;

    public Lighthouse(double x, double y) {
        super(x, y);
        this.lightOriginX = x + 25;
        this.lightOriginY = y + 10;
    }

    public void updateTarget(double mouseX, double mouseY) {
        this.targetX = mouseX;
        this.targetY = mouseY;
    }

    @Override
    public void draw(GraphicsContext gc) {
        // маяк
        gc.setFill(Color.DARKSLATEGRAY);
        gc.fillRect(x + 10, y + 20, 30, 100);
        gc.setFill(Color.RED);
        gc.fillRect(x + 10, y + 40, 30, 20);
        gc.fillRect(x + 10, y + 80, 30, 20);

        // купол
        gc.setFill(Color.GOLD);
        gc.fillOval(x + 5, y, 40, 20);

        // Ограда на верхушке
        gc.setStroke(Color.BLACK);
        gc.setLineWidth(2);
        gc.strokeLine(x + 5, y + 20, x + 45, y + 20);
        gc.strokeLine(x + 10, y + 15, x + 40, y + 15);

        drawBeam(gc);
    }

    private void drawBeam(GraphicsContext gc) {
        double angle = Math.atan2(targetY - lightOriginY, targetX - lightOriginX);

        //поворот луча
        gc.save();
        gc.translate(lightOriginX, lightOriginY);
        gc.rotate(Math.toDegrees(angle));

        // луч света
        gc.setFill(Color.rgb(255, 255, 100, 0.4));
        gc.fillPolygon(
                new double[]{0, 600, 600},
                new double[]{0, -150, 150},
                3
        );

        gc.restore();
    }
}