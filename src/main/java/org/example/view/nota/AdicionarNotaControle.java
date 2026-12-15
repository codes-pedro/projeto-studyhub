package org.example.view.nota;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.api.disciplina.controller.DisciplinaController;
import org.example.api.disciplina.dto.DisciplinaResponse;
import org.example.view.comum.Navegacao;

public class AdicionarNotaControle {

    @FXML private ComboBox<String> cbUnidade;
    @FXML private TextField txtNovaNota;

    private DisciplinaController disciplinaController;
    private DisciplinaResponse disciplinaAtual;

    @FXML
    public void initialize() {
        cbUnidade.getItems().setAll("1ª Unidade", "2ª Unidade");
    }

    public void prepararDados(DisciplinaController controller, DisciplinaResponse disciplina) {
        this.disciplinaController = controller;
        this.disciplinaAtual = disciplina;

        if (disciplina.notaPrimeiraUnidade() == null) {
            cbUnidade.setValue("1ª Unidade");
        } else if (disciplina.notaSegundaUnidade() == null) {
            cbUnidade.setValue("2ª Unidade");
        } else {
            cbUnidade.setValue("1ª Unidade");
        }
    }

    @FXML
    private void salvarNovaNota(ActionEvent event) {
        String unidadeStr = cbUnidade.getValue();
        String notaStr = txtNovaNota.getText().trim();

        if (unidadeStr == null || notaStr.isEmpty()) {
            Navegacao.mostrarAlerta(Alert.AlertType.WARNING, "Dados inválidos", null,
                    "Selecione a unidade e informe a nota.");
            return;
        }

        int unidade = unidadeStr.startsWith("1") ? 1 : 2;
        try {
            double nota = Double.parseDouble(notaStr.replace(",", "."));
            disciplinaController.atualizarUnidade(disciplinaAtual.idDisciplina(), unidade, nota);
            fechar(event);
        } catch (NumberFormatException e) {
            Navegacao.mostrarAlerta(Alert.AlertType.WARNING, "Dados inválidos", null,
                    "Digite um número válido para a nota (ex: 8.5).");
        } catch (Exception e) {
            Navegacao.mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Não foi possível salvar a nota", e.getMessage());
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
}
