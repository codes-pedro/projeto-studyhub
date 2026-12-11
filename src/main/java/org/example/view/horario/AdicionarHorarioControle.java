package org.example.view.horario;

import java.util.List;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.api.disciplina.dto.DisciplinaResponse;
import org.example.api.horario.controller.HorarioController;
import org.example.view.comum.Navegacao;

public class AdicionarHorarioControle {

    @FXML private ComboBox<DisciplinaResponse> cbDisciplina;
    @FXML private ComboBox<String> cbDiaSemana;
    @FXML private TextField txtHorario;
    @FXML private TextField txtObservacao;

    private HorarioController horarioController;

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

    public void prepararDados(HorarioController controller, List<DisciplinaResponse> disciplinas, String diaAtual) {
        this.horarioController = controller;
        cbDisciplina.getItems().setAll(disciplinas);
        if (!disciplinas.isEmpty()) {
            cbDisciplina.setValue(disciplinas.get(0));
        }
        cbDiaSemana.setValue(diaAtual);
    }

    @FXML
    private void salvarHorario(ActionEvent event) {
        DisciplinaResponse disciplina = cbDisciplina.getValue();
        String dia = cbDiaSemana.getValue();
        String horario = txtHorario.getText().trim();
        String obs = txtObservacao.getText().trim();

        if (disciplina == null || dia == null || horario.isEmpty()) {
            Navegacao.mostrarAlerta(Alert.AlertType.WARNING, "Campos obrigatórios", null,
                    "Selecione a disciplina, o dia da semana e informe o horário.");
            return;
        }

        try {
            horarioController.cadastrarHorario(disciplina.idDisciplina(), dia, horario, obs);
            fechar(event);
        } catch (Exception e) {
            Navegacao.mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Não foi possível salvar o horário", e.getMessage());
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
