package org.example.controleView.HorariosControle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.util.List;

public class AdicionarHorarioControle {

    @FXML private TextField txtTitulo;
    @FXML private ComboBox<String> cbDiaSemana;
    @FXML private TextField txtHorario;
    @FXML private TextField txtObservacao;

    private List<String[]> listaHorarios;

    @FXML
    public void initialize() {
        cbDiaSemana.getItems().addAll(
                "Segunda-feira",
                "Terça-feira",
                "Quarta-feira",
                "Quinta-feira",
                "Sexta-feira"
        );
    }

    public void prepararDados(List<String[]> listaHorarios, String diaAtual) {
        this.listaHorarios = listaHorarios;
        cbDiaSemana.setValue(diaAtual);
    }

    @FXML
    private void salvarHorario(ActionEvent event) {
        String titulo = txtTitulo.getText().trim();
        String dia = cbDiaSemana.getValue();
        String horario = txtHorario.getText().trim();
        String obs = txtObservacao.getText().trim();

        if (titulo.isEmpty() || dia == null || horario.isEmpty()) {
            Alert alerta = new Alert(Alert.AlertType.WARNING);
            alerta.setTitle("Campos obrigatórios");
            alerta.setHeaderText(null);
            alerta.setContentText("Preencha o título, o dia da semana e o horário.");
            alerta.showAndWait();
            return;
        }

        // Salva como vetor simples: [0]=Título, [1]=Dia, [2]=Horário, [3]=Observação
        listaHorarios.add(new String[]{titulo, dia, horario, obs});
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