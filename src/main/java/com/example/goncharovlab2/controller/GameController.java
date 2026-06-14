package com.example.goncharovlab2.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;
import com.example.goncharovlab2.model.GameModel;

public class GameController {
    @FXML private Pane gamePane;
    @FXML private Circle ball;
    @FXML private Label scoreLabel;
    @FXML private Label statusLabel;

    private GameModel model;

    @FXML
    public void initialize() {
        System.out.println("=== ИНИЦИАЛИЗАЦИЯ КОНТРОЛЛЕРА ===");

        model = new GameModel();
        model.setPaneSize(gamePane.getWidth(), gamePane.getHeight());

        // Привязка позиции шарика
        ball.centerXProperty().bind(model.ballXProperty());
        ball.centerYProperty().bind(model.ballYProperty());

        // Привязка счёта
        scoreLabel.textProperty().bind(model.scoreProperty().asString("Счёт: %d"));

        // Привязка статуса
        statusLabel.textProperty().bind(model.gameActiveProperty().map(active ->
                active ? "🎮 Игра активна" : "Пауза"
        ));

        // Убегание от курсора
        gamePane.setOnMouseMoved(event -> {
            model.escapeFromCursor(event.getX(), event.getY());
        });

        // Запускаем игровой цикл
        model.startGameLoop();

        // Обновляем размеры при изменении окна
        gamePane.widthProperty().addListener((obs, old, newVal) ->
                model.setPaneSize(newVal.doubleValue(), gamePane.getHeight()));
        gamePane.heightProperty().addListener((obs, old, newVal) ->
                model.setPaneSize(gamePane.getWidth(), newVal.doubleValue()));

        System.out.println("=== ИНИЦИАЛИЗАЦИЯ ЗАВЕРШЕНА ===");
    }

    @FXML
    private void handleBallClick(MouseEvent event) {
        System.out.println("handleBallClick ВЫЗВАН!");
        System.out.println("Количество кликов: " + event.getClickCount());
        System.out.println("Игра активна: " + model.gameActiveProperty().get());

        if (event.getClickCount() == 2) {
            model.togglePause();
            System.out.println("Пауза переключена. Теперь активна: " + model.gameActiveProperty().get());
        } else {
            if (model.gameActiveProperty().get()) {
                model.incrementScore();
                System.out.println("ПОПАДАНИЕ! Счёт: " + model.scoreProperty().get());
            } else {
                System.out.println("Игра на паузе, клик не засчитан");
            }
        }
    }
}