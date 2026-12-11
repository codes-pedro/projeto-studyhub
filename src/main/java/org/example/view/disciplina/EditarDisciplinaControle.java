package org.example.view.disciplina;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.api.disciplina.controller.DisciplinaController;
import org.example.api.disciplina.dto.DisciplinaResponse;
import org.example.view.comum.Navegacao;

public class EditarDisciplinaControle {

    @FXML private TextField txtRenomearPasta;

    private DisciplinaController disciplinaController;
    private DisciplinaResponse disciplinaAtual;

    @FXML
    public void initialize() {
        txtRenomearPasta.setStyle("-fx-background-color: #e3e3e3; -fx-text-fill: #1c1c1e; -fx-background-radius: 5;");
    }

    public void prepararDados(DisciplinaController controller, DisciplinaResponse disciplina) {
        this.disciplinaController = controller;
        this.disciplinaAtual = disciplina;
        txtRenomearPasta.setText(disciplina.nomeDisciplina());
    }

    @FXML
    private void salvarEdicaoPasta(ActionEvent event) {
        String novoNome = txtRenomearPasta.getText().trim();

        if (novoNome.isEmpty()) {
            Navegacao.mostrarAlerta(Alert.AlertType.WARNING, "Campo obrigatório", null, "O nome da disciplina não pode ficar vazio.");
            return;
        }

        try {
            disciplinaController.atualizarDisciplina(
                    disciplinaAtual.idDisciplina(),
                    novoNome,
                    disciplinaAtual.nomeProfessor()
            );
            fechar(event);
        } catch (Exception e) {
            Navegacao.mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Não foi possível atualizar a disciplina", e.getMessage());
        }
    }

    @FXML
    private void excluirPasta(ActionEvent event) {
        if (disciplinaAtual == null || disciplinaController == null) {
            return;
        }
        Alert confirmacao = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacao.setTitle("Excluir disciplina");
        confirmacao.setHeaderText("Deseja excluir esta disciplina?");
        confirmacao.setContentText(disciplinaAtual.nomeDisciplina());

        confirmacao.showAndWait().ifPresent(resposta -> {
            if (resposta == ButtonType.OK) {
                try {
                    disciplinaController.deletarDisciplina(disciplinaAtual.idDisciplina());
                    fechar(event);
                } catch (Exception e) {
                    Navegacao.mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Não foi possível excluir a disciplina", e.getMessage());
                }
            }
        });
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
