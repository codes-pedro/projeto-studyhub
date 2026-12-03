package org.example.controleView.AtividadeControle;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class NovaAtividadeControle {

    @FXML
    private TextField txtTitulo;

    @FXML
    private TextField txtDisciplina;

    @FXML
    private ComboBox<String> cbTipo;

    @FXML
    private DatePicker dpEntrega;

    @FXML
    public void initialize() {
        cbTipo.getItems().addAll(
                "Trabalho",
                "Prova",
                "Exercício",
                "Seminário",
                "Outro"
        );
    }

    @FXML
    private void cancelar() {
        fecharJanela();
    }

    @FXML
    private void salvarAtividade() {
        fecharJanela();
    }

    private void fecharJanela() {
        Stage janela = (Stage) txtTitulo.getScene().getWindow();
        janela.close();
    }
}
