package org.example.controleView;

import org.example.controleView.HorariosControle.AdicionarHorarioControle;
import org.example.controleView.HorariosControle.EditarHorarioControle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.io.IOException;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class HorarioControle {

    @FXML private Button btnSeg;
    @FXML private Button btnTer;
    @FXML private Button btnQua;
    @FXML private Button btnQui;
    @FXML private Button btnSex;

    @FXML private Label lblDiaSelecionado;

    @FXML private Label lblHoraAula1;
    @FXML private Label lblNomeAula1;
    @FXML private Label lblSalaAula1;

    @FXML private Label lblHoraAula2;
    @FXML private Label lblNomeAula2;
    @FXML private Label lblSalaAula2;

    @FXML private Label lblProximaMateria;
    @FXML private Label lblProximoHorario;
    @FXML private Label lblProximoLocal;

    // Cada String[] guarda: [0]=Título, [1]=Dia, [2]=Horário, [3]=Observação
    private static final List<String[]> horarios = new ArrayList<>();
    private String diaSelecionado = "Segunda-feira";

    private static final String ESTILO_SELECIONADO =
            "-fx-background-color: #9364e8;" +
                    "-fx-text-fill: #ffffff;" +
                    "-fx-font-size: 10px;" +
                    "-fx-font-weight: bold;" +
                    "-fx-background-radius: 12;";

    private static final String ESTILO_NORMAL =
            "-fx-background-color: #ffffff;" +
                    "-fx-text-fill: #29252f;" +
                    "-fx-border-color: #c0c0c0;" +
                    "-fx-border-radius: 12;" +
                    "-fx-background-radius: 12;" +
                    "-fx-font-size: 10px;";

    @FXML
    public void initialize() {
        lblDiaSelecionado.setStyle("-fx-text-fill: #1c1c1e; -fx-font-size: 11px; -fx-font-weight: bold;");
        lblProximaMateria.setStyle("-fx-text-fill: #1c1c1e; -fx-font-size: 11px; -fx-font-weight: bold;");
        lblProximoHorario.setStyle("-fx-text-fill: #1c1c1e; -fx-font-size: 10px; -fx-font-weight: bold;");
        lblProximoLocal.setStyle("-fx-text-fill: #3a383e; -fx-font-size: 8.5px;");

        lblHoraAula1.setStyle("-fx-text-fill: #1c1c1e; -fx-font-size: 9.5px; -fx-font-weight: bold;");
        lblNomeAula1.setStyle("-fx-text-fill: #1c1c1e; -fx-font-size: 11px; -fx-font-weight: bold;");
        lblSalaAula1.setStyle("-fx-text-fill: #555555; -fx-font-size: 8.5px;");

        lblHoraAula2.setStyle("-fx-text-fill: #1c1c1e; -fx-font-size: 9.5px; -fx-font-weight: bold;");
        lblNomeAula2.setStyle("-fx-text-fill: #1c1c1e; -fx-font-size: 11px; -fx-font-weight: bold;");
        lblSalaAula2.setStyle("-fx-text-fill: #555555; -fx-font-size: 8.5px;");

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

    // ==========================================
    // NAVEGAÇÃO ENTRE TELAS
    // ==========================================

    @FXML
    private void abrirInicio(ActionEvent event) {
        Navegacao.trocarTela("/view/Inicio.fxml", (Node) event.getSource());
    }

    @FXML
    private void abrirDisciplinas(ActionEvent event) {
        Navegacao.trocarTela("/view/Disciplinas.fxml", (Node) event.getSource());
    }

    @FXML
    private void abrirHorarios(ActionEvent event) {
        // Já estamos na tela de horários.
    }

    @FXML
    private void abrirNotas(ActionEvent event) {
        Navegacao.trocarTela("/view/Notas.fxml", (Node) event.getSource());
    }

    @FXML
    private void abrirAtividades(ActionEvent event) {
        Navegacao.trocarTela("/view/Atividades.fxml", (Node) event.getSource());
    }

    // ==========================================
    // SELEÇÃO DOS DIAS DA SEMANA
    // ==========================================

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

    // ==========================================
    // ABRIR JANELAS MODAIS
    // ==========================================

    @FXML
    private void adicionarHorario(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Horarios/AdicionarHorario.fxml"));
            Parent root = loader.load();

            AdicionarHorarioControle controller = loader.getController();
            controller.prepararDados(horarios, diaSelecionado);

            Stage modal = criarJanelaModal(root, event);
            modal.showAndWait();

            atualizarAulas();
            atualizarProximaAula();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void gerenciarHorarios(ActionEvent event) {
        if (horarios.isEmpty()) {
            Alert alerta = new Alert(Alert.AlertType.INFORMATION);
            alerta.setTitle("Editar horários");
            alerta.setHeaderText(null);
            alerta.setContentText("Você ainda não possui horários cadastrados.");
            alerta.showAndWait();
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Horarios/EditarHorario.fxml"));
            Parent root = loader.load();

            EditarHorarioControle controller = loader.getController();
            controller.prepararDados(horarios);

            Stage modal = criarJanelaModal(root, event);
            modal.showAndWait();

            atualizarAulas();
            atualizarProximaAula();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private Stage criarJanelaModal(Parent root, ActionEvent event) {
        Stage stageModal = new Stage();
        stageModal.initStyle(StageStyle.UNDECORATED);
        stageModal.initModality(Modality.APPLICATION_MODAL);
        stageModal.initOwner(((Node) event.getSource()).getScene().getWindow());
        stageModal.setScene(new Scene(root));
        return stageModal;
    }

    // ==========================================
    // ATUALIZAÇÃO DAS LABELS NA TELA
    // ==========================================

    private void atualizarAulas() {
        List<String[]> aulasDoDia = horarios.stream()
                .filter(h -> h[1].equals(diaSelecionado))
                .sorted(Comparator.comparing(h -> extrairHoraInicio(h[2])))
                .toList();

        if (!aulasDoDia.isEmpty()) {
            String[] aula1 = aulasDoDia.get(0);
            lblHoraAula1.setText(aula1[2]);
            lblNomeAula1.setText(aula1[0]);
            lblSalaAula1.setText(aula1[3]);
        } else {
            lblHoraAula1.setText("00:00 – 00:00");
            lblNomeAula1.setText("Nenhuma aula cadastrada");
            lblSalaAula1.setText("");
        }

        if (aulasDoDia.size() >= 2) {
            String[] aula2 = aulasDoDia.get(1);
            lblHoraAula2.setText(aula2[2]);
            lblNomeAula2.setText(aula2[0]);
            lblSalaAula2.setText(aula2[3]);
        } else {
            lblHoraAula2.setText("00:00 – 00:00");
            lblNomeAula2.setText("Nenhuma outra aula");
            lblSalaAula2.setText("");
        }
    }

    private void atualizarProximaAula() {
        LocalDate hoje = LocalDate.now();
        LocalTime agora = LocalTime.now();
        String[] proximaAula = null;

        for (int i = 0; i < 7; i++) {
            String dia = converterDia(hoje.plusDays(i).getDayOfWeek());
            final int deslocamento = i;

            proximaAula = horarios.stream()
                    .filter(h -> h[1].equals(dia))
                    .filter(h -> deslocamento != 0 || extrairHoraInicio(h[2]).isAfter(agora))
                    .min(Comparator.comparing(h -> extrairHoraInicio(h[2])))
                    .orElse(null);

            if (proximaAula != null) {
                break;
            }
        }

        if (proximaAula != null) {
            lblProximaMateria.setText(proximaAula[0]);
            lblProximoHorario.setText("🕒 " + proximaAula[2]);
            lblProximoLocal.setText(proximaAula[1] + " - " + proximaAula[3]);
        } else {
            lblProximaMateria.setText("Nenhuma próxima aula");
            lblProximoHorario.setText("🕒 00:00 – 00:00");
            lblProximoLocal.setText("Não existem aulas cadastradas.");
        }
    }

    private LocalTime extrairHoraInicio(String horarioTexto) {
        try {
            String inicioStr = horarioTexto.split("[-–]")[0].trim();
            return LocalTime.parse(inicioStr, DateTimeFormatter.ofPattern("HH:mm"));
        } catch (Exception e) {
            return LocalTime.MAX;
        }
    }

    private String converterDia(DayOfWeek dia) {
        return switch (dia) {
            case MONDAY -> "Segunda-feira";
            case TUESDAY -> "Terça-feira";
            case WEDNESDAY -> "Quarta-feira";
            case THURSDAY -> "Quinta-feira";
            case FRIDAY -> "Sexta-feira";
            default -> "";
        };
    }
}