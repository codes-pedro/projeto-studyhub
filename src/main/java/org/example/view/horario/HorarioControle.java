package org.example.view.horario;

import java.io.IOException;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.api.disciplina.controller.DisciplinaController;
import org.example.api.disciplina.dto.DisciplinaResponse;
import org.example.api.horario.controller.HorarioController;
import org.example.api.horario.dto.HorarioResponse;
import org.example.view.comum.Navegacao;

public class HorarioControle {

    @FXML private Button btnSeg;
    @FXML private Button btnTer;
    @FXML private Button btnQua;
    @FXML private Button btnQui;
    @FXML private Button btnSex;

    @FXML private Label lblDiaSelecionado;
    @FXML private VBox listaAulasDia;

    @FXML private Label lblProximaMateria;
    @FXML private Label lblProximoHorario;
    @FXML private Label lblProximoLocal;

    private final HorarioController horarioController = new HorarioController();
    private final DisciplinaController disciplinaController = new DisciplinaController();
    private String diaSelecionado = "Segunda-feira";

    private static final String ESTILO_SELECIONADO =
            "-fx-background-color: #9364e8;"
            + "-fx-text-fill: #ffffff;"
            + "-fx-font-size: 10px;"
            + "-fx-font-weight: bold;"
            + "-fx-background-radius: 12;";

    private static final String ESTILO_NORMAL =
            "-fx-background-color: #ffffff;"
            + "-fx-text-fill: #29252f;"
            + "-fx-border-color: #c0c0c0;"
            + "-fx-border-radius: 12;"
            + "-fx-background-radius: 12;"
            + "-fx-font-size: 10px;";

    @FXML
    public void initialize() {
        DayOfWeek hoje = LocalDate.now().getDayOfWeek();
        switch (hoje) {
            case TUESDAY -> selecionarDia("Terça-feira");
            case WEDNESDAY -> selecionarDia("Quarta-feira");
            case THURSDAY -> selecionarDia("Quinta-feira");
            case FRIDAY -> selecionarDia("Sexta-feira");
            default -> selecionarDia("Segunda-feira");
        }
        atualizarProximaAula();
    }

    @FXML private void abrirInicio(ActionEvent event) { Navegacao.trocarTela("/view/inicio/Inicio.fxml", (Node) event.getSource()); }
    @FXML private void abrirDisciplinas(ActionEvent event) { Navegacao.trocarTela("/view/disciplina/Disciplinas.fxml", (Node) event.getSource()); }
    @FXML private void abrirHorarios(ActionEvent event) { }
    @FXML private void abrirNotas(ActionEvent event) { Navegacao.trocarTela("/view/nota/Notas.fxml", (Node) event.getSource()); }
    @FXML private void abrirAtividades(ActionEvent event) { Navegacao.trocarTela("/view/atividade/Atividades.fxml", (Node) event.getSource()); }

    @FXML private void selecionarSeg() { selecionarDia("Segunda-feira"); }
    @FXML private void selecionarTer() { selecionarDia("Terça-feira"); }
    @FXML private void selecionarQua() { selecionarDia("Quarta-feira"); }
    @FXML private void selecionarQui() { selecionarDia("Quinta-feira"); }
    @FXML private void selecionarSex() { selecionarDia("Sexta-feira"); }

    private void selecionarDia(String dia) {
        diaSelecionado = dia;
        lblDiaSelecionado.setText(dia);

        btnSeg.setStyle(ESTILO_NORMAL);
        btnTer.setStyle(ESTILO_NORMAL);
        btnQua.setStyle(ESTILO_NORMAL);
        btnQui.setStyle(ESTILO_NORMAL);
        btnSex.setStyle(ESTILO_NORMAL);

        switch (dia) {
            case "Segunda-feira" -> btnSeg.setStyle(ESTILO_SELECIONADO);
            case "Terça-feira" -> btnTer.setStyle(ESTILO_SELECIONADO);
            case "Quarta-feira" -> btnQua.setStyle(ESTILO_SELECIONADO);
            case "Quinta-feira" -> btnQui.setStyle(ESTILO_SELECIONADO);
            case "Sexta-feira" -> btnSex.setStyle(ESTILO_SELECIONADO);
        }

        atualizarAulas();
    }

    @FXML
    private void adicionarHorario(ActionEvent event) {
        try {
            List<DisciplinaResponse> disciplinas = disciplinaController.listarTodas();
            if (disciplinas.isEmpty()) {
                Navegacao.mostrarAlerta(Alert.AlertType.WARNING, "Atenção", null,
                        "Cadastre pelo menos uma disciplina antes de adicionar um horário.");
                return;
            }

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/horario/AdicionarHorario.fxml"));
            Parent root = loader.load();

            AdicionarHorarioControle controller = loader.getController();
            controller.prepararDados(horarioController, disciplinas, diaSelecionado);

            Stage modal = Navegacao.criarJanelaModal(root, (Node) event.getSource(), true);
            modal.showAndWait();

            atualizarAulas();
            atualizarProximaAula();
        } catch (Exception e) {
            Navegacao.mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Erro ao abrir cadastro de horário", e.getMessage());
        }
    }

    @FXML
    private void gerenciarHorarios(ActionEvent event) {
        try {
            List<HorarioResponse> todos = horarioController.listarTodos();
            if (todos.isEmpty()) {
                Navegacao.mostrarAlerta(Alert.AlertType.INFORMATION, "Editar horários", null,
                        "Você ainda não possui horários cadastrados.");
                return;
            }

            List<DisciplinaResponse> disciplinas = disciplinaController.listarTodas();
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/horario/EditarHorario.fxml"));
            Parent root = loader.load();

            EditarHorarioControle controller = loader.getController();
            controller.prepararDados(horarioController, todos, disciplinas);

            Stage modal = Navegacao.criarJanelaModal(root, (Node) event.getSource(), true);
            modal.showAndWait();

            atualizarAulas();
            atualizarProximaAula();
        } catch (IOException | RuntimeException e) {
            Navegacao.mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Erro ao abrir edição de horários", e.getMessage());
        }
    }

    private void atualizarAulas() {
        listaAulasDia.getChildren().clear();
        try {
            List<HorarioResponse> aulasDoDia = horarioController.listarPorDia(diaSelecionado);
            if (aulasDoDia.isEmpty()) {
                Label vazio = new Label("Nenhuma aula cadastrada para " + diaSelecionado + ".");
                vazio.setStyle("-fx-text-fill: #666666; -fx-font-size: 11px;");
                listaAulasDia.getChildren().add(vazio);
                return;
            }

            for (HorarioResponse aula : aulasDoDia) {
                HBox linha = new HBox(12.0);
                linha.setPadding(new Insets(8, 12, 8, 12));
                linha.setStyle("-fx-background-color: #ffffff; -fx-background-radius: 8;");

                Label lblHora = new Label(aula.horarioFormatado());
                lblHora.setMinWidth(85.0);
                lblHora.setStyle("-fx-text-fill: #7A4CD1; -fx-font-size: 10px; -fx-font-weight: bold;");

                VBox info = new VBox(2.0);
                Label lblNome = new Label(aula.nomeDisciplina());
                lblNome.setStyle("-fx-text-fill: #1c1c1e; -fx-font-size: 11px; -fx-font-weight: bold;");
                String obs = (aula.observacao() != null && !aula.observacao().isBlank())
                        ? aula.observacao()
                        : "Sem observação";
                Label lblObs = new Label(obs);
                lblObs.setStyle("-fx-text-fill: #555555; -fx-font-size: 9px;");

                info.getChildren().addAll(lblNome, lblObs);
                linha.getChildren().addAll(lblHora, info);
                listaAulasDia.getChildren().add(linha);
            }
        } catch (Exception e) {
            Navegacao.mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Não foi possível carregar horários", e.getMessage());
        }
    }

    private void atualizarProximaAula() {
        try {
            HorarioResponse proximaAula = horarioController.buscarProximaAula();
            if (proximaAula != null) {
                lblProximaMateria.setText(proximaAula.nomeDisciplina());
                lblProximoHorario.setText(proximaAula.horarioFormatado());
                String obs = (proximaAula.observacao() != null && !proximaAula.observacao().isBlank())
                        ? " - " + proximaAula.observacao()
                        : "";
                lblProximoLocal.setText(proximaAula.diaSemana() + obs);
            } else {
                lblProximaMateria.setText("Nenhuma próxima aula");
                lblProximoHorario.setText("00:00 – 00:00");
                lblProximoLocal.setText("Não existem aulas cadastradas.");
            }
        } catch (Exception e) {
            lblProximaMateria.setText("Erro ao consultar horários");
            lblProximoHorario.setText("00:00 – 00:00");
            lblProximoLocal.setText("");
        }
    }
}
