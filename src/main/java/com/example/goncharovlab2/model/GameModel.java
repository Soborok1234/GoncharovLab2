package com.example.goncharovlab2.model;

import javafx.beans.property.*;

public class GameModel {
    private final IntegerProperty score = new SimpleIntegerProperty(0);
    private final BooleanProperty gameActive = new SimpleBooleanProperty(true);
    private final DoubleProperty ballX = new SimpleDoubleProperty();
    private final DoubleProperty ballY = new SimpleDoubleProperty();
    private double speedX = 2.0;
    private double speedY = 2.0;
    private double paneWidth = 800;
    private double paneHeight = 600;
    private final double radius = 30;

    private java.util.Timer timer;
    private final long period = 50;

    public GameModel() {
        ballX.set(paneWidth / 2);
        ballY.set(paneHeight / 2);
    }

    public void startGameLoop() {
        if (timer != null) timer.cancel();
        timer = new java.util.Timer(true);
        timer.schedule(new java.util.TimerTask() {
            @Override
            public void run() {
                if (gameActive.get()) {
                    moveBall();
                }
            }
        }, period, period);
    }

    private void moveBall() {
        double newX = ballX.get() + speedX;
        double newY = ballY.get() + speedY;

        if (newX - radius <= 0 || newX + radius >= paneWidth) {
            speedX = -speedX;
            newX = ballX.get() + speedX;
        }
        if (newY - radius <= 0 || newY + radius >= paneHeight) {
            speedY = -speedY;
            newY = ballY.get() + speedY;
        }

        ballX.set(newX);
        ballY.set(newY);
    }

    public void escapeFromCursor(double cursorX, double cursorY) {
        if (!gameActive.get()) return;
        double dx = ballX.get() - cursorX;
        double dy = ballY.get() - cursorY;
        double dist = Math.hypot(dx, dy);
        if (dist < 100 && dist > 0) {
            speedX += dx / dist * 0.5;
            speedY += dy / dist * 0.5;
            double maxSpeed = 8;
            speedX = Math.min(maxSpeed, Math.max(-maxSpeed, speedX));
            speedY = Math.min(maxSpeed, Math.max(-maxSpeed, speedY));
        }
    }

    public void incrementScore() {
        int newScore = score.get() + 1;
        score.set(newScore);
        System.out.println("Model: счёт обновлён до " + newScore);
    }

    public void togglePause() {
        gameActive.set(!gameActive.get());
    }

    public void setPaneSize(double width, double height) {
        this.paneWidth = width;
        this.paneHeight = height;
    }

    public IntegerProperty scoreProperty() { return score; }
    public BooleanProperty gameActiveProperty() { return gameActive; }
    public DoubleProperty ballXProperty() { return ballX; }
    public DoubleProperty ballYProperty() { return ballY; }
    public double getRadius() { return radius; }
    public void stopGameLoop() { if (timer != null) timer.cancel(); }
}