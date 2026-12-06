package org.example.controleView.DisciplinaControle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.controleView.ControleNotas.NotaControle;

import java.util.List;

public class AdicionarDisciplinaControle {

    @FXML private TextField txtDisciplina;
    @FXML private TextField txtProfessor;

    private List<String[]> listaDisciplinas;

    public void prepararDados(List<String[]> listaDisciplinas) {
        this.listaDisciplinas = listaDisciplinas;
    }

    @FXML
    private void salvarDisciplina(ActionEvent event) {
        String nome = txtDisciplina.getText().trim();
        String professor = txtProfessor.getText().trim();

        if (nome.isEmpty()) {
            Alert alerta = new Alert(Alert.AlertType.WARNING);
            alerta.setTitle("Campo obrigatório");
            alerta.setHeaderText(null);
            alerta.setContentText("Informe o nome da disciplina.");
            alerta.showAndWait();
            return;
        }

        if (professor.isEmpty()) {
            professor = "Professor não informado";
        }

        listaDisciplinas.add(new String[]{nome, professor});
        NotaControle.adicionarDisciplina(nome);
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
