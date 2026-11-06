package ru.vsu.cs.task1;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class ClockWidget extends AbstractEntity {
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
    private String timeString = "";

    public ClockWidget(double x, double y) {
        super(x, y);
    }

    @Override
    public void update(double deltaTime) {
        super.update(deltaTime);
        timeString = LocalTime.now().format(formatter);
    }

    @Override
    public void draw(GraphicsContext gc) {
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font("Arial", FontWeight.BOLD, 24));
        gc.fillText("Port of Java: " + timeString, x, y);
    }
}