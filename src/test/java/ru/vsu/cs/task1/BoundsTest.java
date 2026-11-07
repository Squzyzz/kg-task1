package ru.vsu.cs.task1;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BoundsTest {
    private static class TestEntity extends AbstractEntity {
        public TestEntity(double x, double y) {
            super(x, y);
        }
        @Override
        public void draw(javafx.scene.canvas.GraphicsContext gc) {
            // Графика не нужна
        }
    }

    @Test
    public void testEntityWrapsWhenGoingBeyondRightEdge() {
        TestEntity entity = new TestEntity(840, 0);
        entity.setSpeedX(50);

        entity.update(1.0);

        assertEquals(-50, entity.getX(), 0.001, "Объект должен перескочить за левый край");
    }

    @Test
    public void testEntityWrapsWhenGoingBeyondLeftEdge() {
        TestEntity entity = new TestEntity(-90, 0);
        entity.setSpeedX(-50);

        entity.update(1.0);

        assertEquals(850, entity.getX(), 0.001, "Объект должен перескочить за правый край");
    }

    @Test
    public void testStarRejectsNonPositiveSize() {
        assertThrows(IllegalArgumentException.class, () -> new Star(10, 20, 0, -5));
        assertThrows(IllegalArgumentException.class, () -> new Star(10, 20, -2, -5));
    }

    @Test
    public void testStarMovesLeftAndImplementsDrawable() {
        Star star = new Star(100, 50, 3, -20);
        Drawable drawable = star;
        assertNotNull(drawable);

        star.update(0.5);

        assertEquals(90, star.getX(), 0.001);
        assertEquals(50, star.getY(), 0.001);
    }
}