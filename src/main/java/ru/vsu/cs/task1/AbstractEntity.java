package ru.vsu.cs.task1;

import javafx.scene.canvas.GraphicsContext;

public abstract class AbstractEntity implements Drawable {
    protected double x, y;
    protected double speedX, speedY;
    protected double screenWidth = 800;
    protected double screenHeight = 600;

    public AbstractEntity(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void update(double deltaTime) {
        x += speedX * deltaTime;
        y += speedY * deltaTime;

        if (x > screenWidth + 50) {
            x = -50;
        } else if (x < -100) {
            x = screenWidth + 50;
        }
    }

    @Override
    public abstract void draw(GraphicsContext gc);

    public double getX() { return x; }
    public double getY() { return y; }
    public void setX(double x) { this.x = x; }
    public void setSpeedX(double speedX) { this.speedX = speedX; }
}