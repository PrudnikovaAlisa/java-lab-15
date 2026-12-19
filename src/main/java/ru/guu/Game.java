package ru.guu;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import javafx.scene.input.KeyCode;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class Game {
    public static final int WIN_SCORE = 100;

    public boolean hasWon() { return score >= WIN_SCORE; }

    public static final int WIDTH = 800, HEIGHT = 600;
    private static final int RECT_SIZE = 30, STEP = 5;
    private static final int START_X = (WIDTH - RECT_SIZE) / 2;
    private static final int START_Y = (HEIGHT - RECT_SIZE) / 2;
    private final Rectangle player = new Rectangle(RECT_SIZE, RECT_SIZE, Color.web("#2455ed"));
    private final List<Rectangle> obstacles = new ArrayList<>();
    private int score;
    private int collisions;

    public int getCollisions() { return collisions; }

    public Game() {
        reset();
        Random random = new Random();
        for (int attempt = 0; attempt < 500 && obstacles.size() < 10; attempt++) {
            Rectangle block = new Rectangle(60, 40, Color.web("#e43e4d"));
            block.setX(random.nextInt(WIDTH - 60 + 1));
            block.setY(random.nextInt(HEIGHT - 40 + 1));
            block.setArcWidth(8);
            block.setArcHeight(8);
            // Оставляем свободную зону вокруг старта и проходы между блоками.
            if (block.getBoundsInParent().intersects(START_X - 60, START_Y - 60,
                    RECT_SIZE + 120, RECT_SIZE + 120)) continue;
            boolean tooClose = obstacles.stream().anyMatch(other ->
                    other.getBoundsInParent().intersects(block.getX() - 40,
                            block.getY() - 40, 140, 120));
            if (!tooClose) obstacles.add(block);
        }
    }

    public void handleKeyPress(KeyCode key) {
        if (hasWon()) return;
        double x = player.getX(), y = player.getY();
        switch (key) {
            case LEFT -> x = Math.max(0, x - STEP);
            case RIGHT -> x = Math.min(WIDTH - RECT_SIZE, x + STEP);
            case UP -> y = Math.max(0, y - STEP);
            case DOWN -> y = Math.min(HEIGHT - RECT_SIZE, y + STEP);
            default -> { return; }
        }
        if (x == player.getX() && y == player.getY()) return;
        player.setX(x);
        player.setY(y);
        for (Rectangle block : obstacles) {
            if (player.getBoundsInParent().intersects(block.getBoundsInParent())) {
                collisions++;
                reset();
                return;
            }
        }
        score++;
    }

    public void reset() {
        player.setX(START_X);
        player.setY(START_Y);
        score = 0;
    }

    public Rectangle getPlayer() { return player; }
    public List<Rectangle> getObstacles() { return List.copyOf(obstacles); }
    public int getScore() { return score; }
}
