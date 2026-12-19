package ru.guu;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class App extends Application {
    private final Label rules = new Label();
    private final Game game = new Game();
    private final Label score = new Label();

    private final Label collisions = new Label();

    @Override
    public void start(Stage stage) {
        Pane field = new Pane();
        field.setPrefSize(Game.WIDTH, Game.HEIGHT);
        field.setStyle("-fx-background-color: #f0f4fb;");
        field.getChildren().addAll(game.getObstacles());
        field.getChildren().add(game.getPlayer());

        Label title = new Label("Манёвр");
        title.setStyle("-fx-font-size: 24px; -fx-text-fill: white;");
        Region gap = new Region();
        HBox.setHgrow(gap, Priority.ALWAYS);
        score.setStyle("-fx-text-fill: white;");
        collisions.setStyle("-fx-text-fill: #ffb6b9;");
        Button restart = new Button("Начать заново");
        restart.setStyle("-fx-background-color: #ffffff; -fx-text-fill: #162846;"
                + "-fx-padding: 8 15; -fx-background-radius: 8; -fx-cursor: hand;");
        restart.setOnAction(event -> {
            game.reset();
            updateScore();
            field.requestFocus();
        });
        HBox bar = new HBox(24, title, gap, score, collisions, restart);
        bar.setAlignment(Pos.CENTER_LEFT);
        bar.setStyle("-fx-background-color: #162846; -fx-padding: 14 20; -fx-font-weight: bold;");
        rules.setMaxWidth(Double.MAX_VALUE);
        rules.setAlignment(Pos.CENTER);
        VBox root = new VBox(bar, field, rules);
        root.setStyle("-fx-font-family: 'SansSerif'; -fx-font-size: 16px; -fx-background-color: white;");
        Scene scene = new Scene(root);
        scene.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
            if (event.getCode().isArrowKey()) {
                game.handleKeyPress(event.getCode());
                updateScore();
                event.consume();
            }
        });
        updateScore();
        stage.setTitle("Манёвр • ЛЗ15");
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
        field.requestFocus();
    }

    private void updateScore() {
        rules.setText(game.hasWon()
                ? "Вы победили! Набрано " + Game.WIN_SCORE + " очков. Нажмите «Начать заново»."
                : "Цель — " + Game.WIN_SCORE + " очков   •   Стрелки — шаг (+1)   •   Стена — 0   •   Красный блок сбрасывает счёт");
        rules.setStyle("-fx-padding: 16; -fx-font-size: 15px;" + (game.hasWon()
                ? "-fx-background-color: #d1fae5; -fx-text-fill: #065f46; -fx-font-weight: bold;"
                : "-fx-text-fill: #334766;"));
        collisions.setText("Столкновения: " + game.getCollisions());
        score.setText("Счёт: " + game.getScore());
    }

    public static void main(String[] args) { launch(args); }
}
