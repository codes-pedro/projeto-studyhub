package org.example.view.nota;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.util.List;

public class AdicionarNotaControle {

    @FXML private TextField txtNovaAvaliacao;
    @FXML private TextField txtNovaNota;

    private List<String[]> listaNotas;
    private String disciplinaAtual;

    public void prepararDados(List<String[]> listaNotas, String disciplinaAtual) {
        this.listaNotas = listaNotas;
        this.disciplinaAtual = disciplinaAtual;
    }

    @FXML
    private void salvarNovaNota(ActionEvent event) {
        String avaliacao = txtNovaAvaliacao.getText().trim();
        String notaStr = txtNovaNota.getText().trim();

        if (avaliacao.isEmpty() || notaStr.isEmpty()) {
            mostrarAviso("Preencha o nome da avaliação e a nota.");
            return;
        }

        try {
            double nota = Double.parseDouble(notaStr.replace(",", "."));

            listaNotas.add(new String[]{disciplinaAtual, avaliacao, String.valueOf(nota)});
            fechar(event);

        } catch (NumberFormatException e) {
            mostrarAviso("Digite apenas números válidos para nota e peso (ex: 8.5).");
        }
    }

    @FXML
    private void fecharJanela(ActionEvent event) {
        fechar(event);
    }

    private void fechar(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }

    private void mostrarAviso(String mensagem) {
        Alert alerta = new Alert(Alert.AlertType.WARNING);
        alerta.setTitle("Dados inválidos");
        alerta.setHeaderText(null);
        alerta.setContentText(mensagem);
        alerta.showAndWait();
    }
}