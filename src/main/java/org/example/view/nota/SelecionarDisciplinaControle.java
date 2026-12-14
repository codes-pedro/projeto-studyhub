package org.example.controleView.ControleNotas;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import org.example.infra.modulos.dto.DisciplinaResponse;

import java.util.List;
import java.util.function.Consumer;

public class SelecionarDisciplinaControle {

    @FXML private AnchorPane paneDropdown;

    public void prepararDados(List<DisciplinaResponse> disciplinas, Consumer<DisciplinaResponse> aoSelecionar) {
        double y = 12.0;

        for (DisciplinaResponse disc : disciplinas) {
            Button btn = new Button(disc.nomeDisciplina());
            btn.setLayoutX(14.0);
            btn.setLayoutY(y);
            btn.setPrefWidth(152.0);
            btn.setPrefHeight(30.0);
            btn.setStyle("-fx-background-color: transparent; -fx-text-fill: #1c1c1e; -fx-font-size: 12px; -fx-font-weight: bold; -fx-cursor: hand;");

            btn.setOnAction(e -> {
                aoSelecionar.accept(disc);
                Stage stage = (Stage) paneDropdown.getScene().getWindow();
                stage.close();
            });

            paneDropdown.getChildren().add(btn);
            y += 50.0;
        }
    }
}