package org.example.view.atividade;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.time.format.DateTimeFormatter;
import java.util.function.Consumer;

public class NovaAtividadeControle {

    @FXML
    private TextField txtTitulo;

    @FXML
    private TextField txtDisciplina;

    @FXML
    private ComboBox<String> cbTipo;

    @FXML
    private DatePicker dpEntrega;

    private Consumer<String[]> aoSalvar;

    public void setAoSalvar(Consumer<String[]> aoSalvar) {
        this.aoSalvar = aoSalvar;
    }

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

        String titulo = txtTitulo.getText().trim();
        String disciplina = txtDisciplina.getText().trim();
        String tipo = cbTipo.getValue();

        if (titulo.isEmpty() || disciplina.isEmpty()
                || tipo == null || dpEntrega.getValue() == null) {

            Alert alerta = new Alert(Alert.AlertType.WARNING);
            alerta.setTitle("Campos obrigatórios");
            alerta.setHeaderText("Preencha todos os campos");
            alerta.setContentText("Informe título, disciplina, tipo e data de entrega.");
            alerta.showAndWait();
            return;
        }

        String data = dpEntrega.getValue()
                .format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));

        String[] dados = {
                titulo,
                disciplina,
                tipo,
                data
        };

        if (aoSalvar != null) {
            aoSalvar.accept(dados);
        }

        fecharJanela();
    }

    private void fecharJanela() {
        Stage janela = (Stage) txtTitulo.getScene().getWindow();
        janela.close();
    }

    public void preencherCampos(String[] dados) {
        txtTitulo.setText(dados[0]);
        txtDisciplina.setText(dados[1]);
        cbTipo.setValue(dados[2]);

        dpEntrega.setValue(
                java.time.LocalDate.parse(
                        dados[3],
                        DateTimeFormatter.ofPattern("dd/MM/yyyy")
                )
        );
    }
}
