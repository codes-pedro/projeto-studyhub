package org.example.controleView.DisciplinaControle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.util.List;

public class EditarDisciplinaControle {

    @FXML private TextField txtRenomearPasta;

    private List<String[]> listaDisciplinas;
    private String[] disciplinaAtual;

    @FXML
    public void initialize() {
        txtRenomearPasta.setStyle("-fx-background-color: #9e9e9e; -fx-text-fill: #1c1c1e; -fx-background-radius: 5;");
    }

    public void prepararDados(List<String[]> listaDisciplinas, String[] disciplinaAtual) {
        this.listaDisciplinas = listaDisciplinas;
        this.disciplinaAtual = disciplinaAtual;
        txtRenomearPasta.setText(disciplinaAtual[0]);
    }

    @FXML
    private void salvarEdicaoPasta(ActionEvent event) {
        String novoNome = txtRenomearPasta.getText().trim();

        if (novoNome.isEmpty()) {
            Alert alerta = new Alert(Alert.AlertType.WARNING);
            alerta.setTitle("Campo obrigatório");
            alerta.setHeaderText(null);
            alerta.setContentText("O nome da disciplina não pode ficar vazio.");
            alerta.showAndWait();
            return;
        }

        disciplinaAtual[0] = novoNome;
        fechar(event);
    }

    @FXML
    private void excluirPasta(ActionEvent event) {
        if (listaDisciplinas != null && disciplinaAtual != null) {
            listaDisciplinas.remove(disciplinaAtual);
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
}
