package org.example.view.disciplina;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import org.example.api.disciplina.dto.DisciplinaRequest;
import org.example.api.disciplina.service.DisciplinaService;

public class AdicionarDisciplinaControle {

    @FXML private TextField txtDisciplina;
    @FXML private TextField txtProfessor;

    private DisciplinaService disciplinaService;

    public void prepararDados(DisciplinaService service) {
        this.disciplinaService = service;
    }

    @FXML
    private void salvarDisciplina(ActionEvent event) {

        String nome = txtDisciplina.getText().trim();
        String professor = txtProfessor.getText().trim();

        if (nome.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Campo Obrigatório", "Informe o nome da disciplina");
        return;
        }

        try {
            DisciplinaRequest request = new DisciplinaRequest(
                    nome,
                    professor.isEmpty() ? null : professor,
                    null
            );

            disciplinaService.cadastrarDisciplina(request);

            fecharJanela(event);

        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Não foi possível cadastrar a disciplina", e.getMessage());
        }
    }

    @FXML
    public void fecharJanela(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

        stage.close();
    }

    private void mostrarAlerta(
            Alert.AlertType tipo,
            String titulo,
            String mensagem) {

        Alert alerta = new Alert(tipo);

        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensagem);

        alerta.showAndWait();
    }
}