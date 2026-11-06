package ru.vsu.cs.task1;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main extends Application {
    private final List<AbstractEntity> entities = new ArrayList<>();
    private Lighthouse lighthouse;

    @Override
    public void start(Stage primaryStage) {
        Canvas canvas = new Canvas(800, 600);
        GraphicsContext gc = canvas.getGraphicsContext2D();

        setupScene();

        canvas.setOnMouseMoved(event -> {
            lighthouse.updateTarget(event.getX(), event.getY());
        });

        AnimationTimer timer = new AnimationTimer() {
            private long lastUpdate = 0;

            @Override
            public void handle(long now) {
                if (lastUpdate == 0) {
                    lastUpdate = now;
                    return;
                }
                double deltaTime = (now - lastUpdate) / 1_000_000_000.0;
                lastUpdate = now;

                updateAll(deltaTime);
                drawAll(gc);
            }
        };
        timer.start();

        StackPane root = new StackPane(canvas);
        Scene scene = new Scene(root, 800, 600);
        primaryStage.setTitle("Night Bay - Cs Task 1");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private void setupScene() {
        Random rand = new Random();

        for (int i = 0; i < 50; i++) {
            double speed = 5 + rand.nextDouble() * 10;
            entities.add(new Star(rand.nextDouble() * 800, rand.nextDouble() * 400, rand.nextDouble() * 3 + 1, -speed));
        }

        for (int i = 0; i < 5; i++) {
            double speed = 20 + rand.nextDouble() * 15;
            entities.add(new Wave(rand.nextDouble() * 40, 450 + i * 30, -speed));
        }

        lighthouse = new Lighthouse(600, 330);
        entities.add(lighthouse);

        entities.add(new ClockWidget(20, 40));
    }

    private void updateAll(double deltaTime) {
        for (AbstractEntity entity : entities) {
            entity.update(deltaTime);
        }
    }

    private void drawAll(GraphicsContext gc) {
        gc.setFill(Color.rgb(10, 10, 30));
        gc.fillRect(0, 0, 800, 600);

        gc.setFill(Color.rgb(5, 15, 40));
        gc.fillRect(0, 450, 800, 150);

        for (Drawable entity : entities) {
            gc.save();
            try {
                entity.draw(gc);
            } finally {
                gc.restore();
            }
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}