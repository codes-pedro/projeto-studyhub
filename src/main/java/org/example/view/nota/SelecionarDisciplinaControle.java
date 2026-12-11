package org.example.view.nota;

import java.util.List;
import java.util.function.Consumer;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class SelecionarDisciplinaControle {

    @FXML private VBox vboxDisciplinas;

    public void prepararDados(List<String> disciplinas, Consumer<String> aoSelecionar) {
        vboxDisciplinas.getChildren().clear();
        for (String disc : disciplinas) {
            Button btn = new Button(disc);
            btn.setMaxWidth(Double.MAX_VALUE);
            btn.setPrefHeight(32.0);
            btn.setStyle("-fx-background-color: transparent; -fx-text-fill: #1c1c1e; -fx-font-size: 12px; -fx-font-weight: bold; -fx-cursor: hand;");

            btn.setOnAction(e -> {
                aoSelecionar.accept(disc);
                Stage stage = (Stage) vboxDisciplinas.getScene().getWindow();
                stage.close();
            });
            vboxDisciplinas.getChildren().add(btn);
        }
    }
}
