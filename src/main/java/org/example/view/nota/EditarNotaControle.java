package org.example.view.nota;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.api.disciplina.controller.DisciplinaController;
import org.example.api.disciplina.dto.DisciplinaResponse;
import org.example.view.comum.Navegacao;

public class EditarNotaControle {

    @FXML private TextField txtNomeAvaliacao;
    @FXML private TextField txtValorNota;

    private DisciplinaController disciplinaController;
    private DisciplinaResponse disciplinaAtual;
    private int unidade;

    public void prepararDados(DisciplinaController controller, DisciplinaResponse disciplina, int unidade) {
        this.disciplinaController = controller;
        this.disciplinaAtual = disciplina;
        this.unidade = unidade;

        txtNomeAvaliacao.setText(unidade + "ª Unidade");
        txtNomeAvaliacao.setEditable(false);

        Double notaExistente = (unidade == 1)
                ? disciplina.notaPrimeiraUnidade()
                : disciplina.notaSegundaUnidade();
        txtValorNota.setText(notaExistente != null ? String.valueOf(notaExistente) : "");
    }

    @FXML
    private void salvarEdicaoNota(ActionEvent event) {
        String novaNotaStr = txtValorNota.getText().trim();
        if (novaNotaStr.isEmpty()) {
            Navegacao.mostrarAlerta(Alert.AlertType.WARNING, "Dados inválidos", null, "Informe a nota.");
            return;
        }

        try {
            double novaNota = Double.parseDouble(novaNotaStr.replace(",", "."));
            disciplinaController.atualizarUnidade(disciplinaAtual.idDisciplina(), unidade, novaNota);
            fechar(event);
        } catch (NumberFormatException e) {
            Navegacao.mostrarAlerta(Alert.AlertType.WARNING, "Dados inválidos", null,
                    "Digite um valor numérico válido para a nota.");
        } catch (Exception e) {
            Navegacao.mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Não foi possível atualizar a nota", e.getMessage());
        }
    }

    @FXML
    private void excluirNota(ActionEvent event) {
        try {
            disciplinaController.atualizarUnidade(disciplinaAtual.idDisciplina(), unidade, null);
            fechar(event);
        } catch (Exception e) {
            Navegacao.mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Não foi possível remover a nota", e.getMessage());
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
