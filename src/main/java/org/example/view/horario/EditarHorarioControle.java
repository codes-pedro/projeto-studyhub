package org.example.view.horario;

import java.util.List;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.api.disciplina.dto.DisciplinaResponse;
import org.example.api.horario.controller.HorarioController;
import org.example.api.horario.dto.HorarioResponse;
import org.example.view.comum.Navegacao;

public class EditarHorarioControle {

    @FXML private ComboBox<HorarioResponse> cbSelecionarAula;
    @FXML private ComboBox<DisciplinaResponse> cbEditarDisciplina;
    @FXML private ComboBox<String> cbEditarDia;
    @FXML private TextField txtEditarHora;
    @FXML private TextField txtEditarObs;

    private HorarioController horarioController;
    private List<DisciplinaResponse> disciplinas;

    @FXML
    public void initialize() {
        cbEditarDia.getItems().addAll(
                "Segunda-feira",
                "Terça-feira",
                "Quarta-feira",
                "Quinta-feira",
                "Sexta-feira"
        );
    }

    public void prepararDados(HorarioController controller, List<HorarioResponse> horarios, List<DisciplinaResponse> disciplinas) {
        this.horarioController = controller;
        this.disciplinas = disciplinas;

        cbEditarDisciplina.getItems().setAll(disciplinas);
        cbSelecionarAula.getItems().setAll(horarios);

        if (!horarios.isEmpty()) {
            cbSelecionarAula.getSelectionModel().selectFirst();
            carregarDadosAula();
        }
    }

    @FXML
    private void carregarDadosAula() {
        HorarioResponse selecionado = cbSelecionarAula.getValue();
        if (selecionado == null) {
            return;
        }
        disciplinas.stream()
                .filter(d -> d.idDisciplina().equals(selecionado.idDisciplina()))
                .findFirst()
                .ifPresent(cbEditarDisciplina::setValue);
        cbEditarDia.setValue(selecionado.diaSemana());
        txtEditarHora.setText(selecionado.horarioFormatado());
        txtEditarObs.setText(selecionado.observacao() != null ? selecionado.observacao() : "");
    }

    @FXML
    private void salvarEdicao(ActionEvent event) {
        HorarioResponse selecionado = cbSelecionarAula.getValue();
        DisciplinaResponse novaDisciplina = cbEditarDisciplina.getValue();
        String novoDia = cbEditarDia.getValue();
        String novaHora = txtEditarHora.getText().trim();
        String novaObs = txtEditarObs.getText().trim();

        if (selecionado == null || novaDisciplina == null || novoDia == null || novaHora.isEmpty()) {
            Navegacao.mostrarAlerta(Alert.AlertType.WARNING, "Campos obrigatórios", null,
                    "Preencha disciplina, dia e horário antes de salvar.");
            return;
        }

        try {
            horarioController.atualizarHorario(selecionado.idHorario(), novaDisciplina.idDisciplina(), novoDia, novaHora, novaObs);
            fechar(event);
        } catch (Exception e) {
            Navegacao.mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Não foi possível atualizar o horário", e.getMessage());
        }
    }

    @FXML
    private void excluirHorario(ActionEvent event) {
        HorarioResponse selecionado = cbSelecionarAula.getValue();
        if (selecionado == null) {
            return;
        }

        Alert confirmacao = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacao.setTitle("Excluir horário");
        confirmacao.setHeaderText("Deseja excluir este horário?");
        confirmacao.setContentText(selecionado.toString());

        confirmacao.showAndWait().ifPresent(resposta -> {
            if (resposta == ButtonType.OK) {
                try {
                    horarioController.deletarHorario(selecionado.idHorario());
                    fechar(event);
                } catch (Exception e) {
                    Navegacao.mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Não foi possível excluir o horário", e.getMessage());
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
