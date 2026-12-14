package org.example.controleView.ControleNotas;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.infra.modulos.controller.DisciplinaController;
import org.example.infra.modulos.dto.DisciplinaResponse;

public class EditarNotaControle {

    @FXML private TextField txtNomeAvaliacao;
    @FXML private TextField txtValorNota;

    private DisciplinaController disciplinaController;
    private DisciplinaResponse disciplinaAtual;

    public void prepararDados(DisciplinaController disciplinaController, DisciplinaResponse disciplinaAtual) {
        this.disciplinaController = disciplinaController;
        this.disciplinaAtual = disciplinaAtual;

        txtNomeAvaliacao.setText(disciplinaAtual.nomeDisciplina());
        txtNomeAvaliacao.setEditable(false);
        if (disciplinaAtual.nota() != null) {
            txtValorNota.setText(String.valueOf(disciplinaAtual.nota()));
        }
    }

    @FXML
    private void salvarEdicaoNota(ActionEvent event) {
        String novaNotaStr = txtValorNota.getText().trim();

        if (novaNotaStr.isEmpty()) {
            mostrarAviso("Preencha o valor da nota.");
            return;
        }

        try {
            double novaNota = Double.parseDouble(novaNotaStr.replace(",", "."));
            if (novaNota < 0 || novaNota > 10) {
                mostrarAviso("Informe uma nota entre 0 e 10.");
                return;
            }

            disciplinaController.atualizarNota(disciplinaAtual.idDisciplina(), novaNota);
            fechar(event);

        } catch (NumberFormatException e) {
            mostrarAviso("Digite um valor numérico válido para a nota.");
        } catch (Exception e) {
            mostrarAviso("Erro ao atualizar nota: " + e.getMessage());
        }
    }

    @FXML
    private void excluirNota(ActionEvent event) {
        try {
            if (disciplinaController != null && disciplinaAtual != null) {
                disciplinaController.atualizarNota(disciplinaAtual.idDisciplina(), null);
            }
            fechar(event);
        } catch (Exception e) {
            mostrarAviso("Erro ao excluir nota: " + e.getMessage());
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