package org.example.controleView.AtividadeControle;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class AtividadeAdicionadaControle {

    @FXML
    private Label tituloLabel;

    @FXML
    private Label descricaoLabel;

    @FXML
    private Label disciplinaLabel;

    @FXML
    private Label tipoLabel;

    @FXML
    private Label dataLabel;

    public void preencherAtividade(
            String titulo,
            String descricao,
            String disciplina,
            String tipo,
            String data,
            String prioridade,
            String status) {

        tituloLabel.setText(titulo);
        descricaoLabel.setText(descricao);
        disciplinaLabel.setText("Disciplina: " + disciplina);
        tipoLabel.setText("Tipo: " + tipo);
        dataLabel.setText("Entrega: " + data);
    }
}