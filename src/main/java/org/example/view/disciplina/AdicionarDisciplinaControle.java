package org.example.view.disciplina;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.api.disciplina.controller.DisciplinaController;
import org.example.view.comum.Navegacao;

public class AdicionarDisciplinaControle {

    @FXML private TextField txtDisciplina;
    @FXML private TextField txtProfessor;

    private DisciplinaController disciplinaController;

    public void prepararDados(DisciplinaController controller) {
        this.disciplinaController = controller;
    }

    @FXML
    private void salvarDisciplina(ActionEvent event) {
        String nome = txtDisciplina.getText().trim();
        String professor = txtProfessor.getText().trim();

        if (nome.isEmpty()) {
            Navegacao.mostrarAlerta(Alert.AlertType.WARNING, "Campo obrigatório", null, "Informe o nome da disciplina.");
            return;
        }

        try {
            disciplinaController.cadastrarDisciplina(nome, professor.isEmpty() ? null : professor);
            fecharJanela(event);
        } catch (Exception e) {
            Navegacao.mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Não foi possível cadastrar a disciplina", e.getMessage());
        }
    }

    @FXML
    public void fecharJanela(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }
}
