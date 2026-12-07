package org.example.controleView.ControleNotas;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.util.List;

public class EditarNotaControle {

    @FXML private TextField txtNomeAvaliacao;
    @FXML private TextField txtValorNota;

    private List<String[]> listaNotas;
    private String[] notaAtual;

    public void prepararDados(List<String[]> listaNotas, String[] notaAtual) {
        this.listaNotas = listaNotas;
        this.notaAtual = notaAtual;

        txtNomeAvaliacao.setText(notaAtual[1]);
        txtValorNota.setText(notaAtual[2]);
    }

    @FXML
    private void salvarEdicaoNota(ActionEvent event) {
        String novoNome = txtNomeAvaliacao.getText().trim();
        String novaNotaStr = txtValorNota.getText().trim();

        if (novoNome.isEmpty() || novaNotaStr.isEmpty()) {
            mostrarAviso("Preencha o nome da avaliação e a nota.");
            return;
        }

        try {
            double novaNota = Double.parseDouble(novaNotaStr.replace(",", "."));
            if (novaNota < 0 || novaNota > 10) {
                mostrarAviso("Informe uma nota entre 0 e 10.");
                return;
            }

            notaAtual[1] = novoNome;
            notaAtual[2] = String.valueOf(novaNota);
            fechar(event);

        } catch (NumberFormatException e) {
            mostrarAviso("Digite um valor numérico válido para a nota.");
        }
    }

    @FXML
    private void excluirNota(ActionEvent event) {
        if (listaNotas != null && notaAtual != null) {
            listaNotas.remove(notaAtual);
        }
        fechar(event);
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