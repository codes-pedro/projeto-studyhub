package org.example.view.disciplina;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.api.disciplina.dto.DisciplinaRequest;
import org.example.api.disciplina.dto.DisciplinaResponse;
import org.example.api.disciplina.service.DisciplinaService;

public class EditarDisciplinaControle {

    @FXML private TextField txtRenomearPasta;

    private DisciplinaService disciplinaService;
    private DisciplinaResponse disciplinaAtual;

    @FXML
    public void initialize() {
        txtRenomearPasta.setStyle("-fx-background-color: #9e9e9e; -fx-text-fill: #1c1c1e; -fx-background-radius: 5;");
    }

    public void prepararDados(DisciplinaService service, DisciplinaResponse disciplina) {
        this.disciplinaService = service;
        this.disciplinaAtual = disciplina;
        txtRenomearPasta.setText(disciplina.nomeDisciplina());
    }

    @FXML
    private void salvarEdicaoPasta(ActionEvent event) {
        String novoNome = txtRenomearPasta.getText().trim();

        if (novoNome.isEmpty()) {
            mostrarAlerta(Alert.AlertType.WARNING, "Campo obrigatório", "O nome da disciplina não pode ficar vazio.");
            return;
        }

        try {
            DisciplinaRequest request = new DisciplinaRequest(novoNome, disciplinaAtual.nomeProfessor(), disciplinaAtual.nota());
            disciplinaService.atualizarDisciplina(disciplinaAtual.idDisciplina(), request);
            fechar(event);
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Não foi possível atualizar a disciplina", e.getMessage()
            );
        }
    }

    @FXML
    private void excluirPasta(ActionEvent event) {
        if (disciplinaAtual == null || disciplinaService != null) {
            return;
        }
        fechar(event);
    }

    @FXML
    private void fecharJanela(ActionEvent event) {
        fechar(event);
    }

    private void fechar(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();stage.close();
    }
    private void mostrarAlerta(
            Alert.AlertType tipo,
            String titulo,
            String mensagem) {

        Alert alerta = new Alert(tipo);

        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(
                mensagem != null ? mensagem : "Erro desconhecido."
        );

        alerta.showAndWait();
    }
}
