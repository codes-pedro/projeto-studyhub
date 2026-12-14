package org.example.controleView.ControleNotas;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.infra.modulos.controller.DisciplinaController;
import org.example.infra.modulos.dto.DisciplinaResponse;

public class AdicionarNotaControle {

    @FXML private TextField txtNovaAvaliacao;
    @FXML private TextField txtNovaNota;
    @FXML private TextField txtNovoPeso;

    private DisciplinaController disciplinaController;
    private DisciplinaResponse disciplinaAtual;

    public void prepararDados(DisciplinaController disciplinaController, DisciplinaResponse disciplinaAtual) {
        this.disciplinaController = disciplinaController;
        this.disciplinaAtual = disciplinaAtual;

        if (txtNovaAvaliacao != null && disciplinaAtual != null) {
            txtNovaAvaliacao.setText(disciplinaAtual.nomeDisciplina());
        }
    }

    @FXML
    private void salvarNovaNota(ActionEvent event) {
        String notaStr = txtNovaNota.getText().trim();

        if (notaStr.isEmpty()) {
            mostrarAviso("Preencha o valor da nota.");
            return;
        }

        try {
            double nota = Double.parseDouble(notaStr.replace(",", "."));

            if (nota < 0 || nota > 10) {
                mostrarAviso("Informe uma nota entre 0 e 10.");
                return;
            }

            disciplinaController.atualizarNota(disciplinaAtual.idDisciplina(), nota);
            fechar(event);

        } catch (NumberFormatException e) {
            mostrarAviso("Digite apenas números válidos para a nota (ex: 8.5).");
        } catch (Exception e) {
            mostrarAviso("Erro ao salvar nota: " + e.getMessage());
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