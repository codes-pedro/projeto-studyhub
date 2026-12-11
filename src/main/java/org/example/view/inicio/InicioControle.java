package org.example.view.inicio;

import java.time.format.DateTimeFormatter;
import java.util.List;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import org.example.api.atividade.controller.AtividadeController;
import org.example.api.atividade.dto.AtividadeResponse;
import org.example.api.disciplina.controller.DisciplinaController;
import org.example.api.horario.controller.HorarioController;
import org.example.api.horario.dto.HorarioResponse;
import org.example.view.comum.Navegacao;

public class InicioControle {

    private static final DateTimeFormatter DATA_FMT = DateTimeFormatter.ofPattern("dd/MM");

    @FXML private Label lblSaudacao;
    @FXML private Label lblQtdDisciplinas;
    @FXML private Label lblQtdPendentes;
    @FXML private Label lblMediaGeral;

    @FXML private Label lblCard1Titulo;
    @FXML private Label lblCard1Subtitulo;
    @FXML private Label lblCard2Titulo;
    @FXML private Label lblCard2Subtitulo;
    @FXML private VBox boxProximasAtividades;

    private final DisciplinaController disciplinaController = new DisciplinaController();
    private final AtividadeController atividadeController = new AtividadeController();
    private final HorarioController horarioController = new HorarioController();

    @FXML
    public void initialize() {
        carregarResumo();
    }

    private void carregarResumo() {
        try {
            int qtdDisciplinas = disciplinaController.listarTodas().size();
            lblQtdDisciplinas.setText(String.valueOf(qtdDisciplinas));

            Double mediaGeral = disciplinaController.calcularMediaGeral();
            if (mediaGeral == null) {
                lblMediaGeral.setText("");
                lblMediaGeral.setVisible(false);
            } else {
                lblMediaGeral.setText(String.format("%.1f", mediaGeral).replace(".", ","));
                lblMediaGeral.setVisible(true);
            }

            List<AtividadeResponse> pendentes = atividadeController.mostrarPendentes();
            lblQtdPendentes.setText(String.valueOf(pendentes.size()));

            HorarioResponse proximaAula = horarioController.buscarProximaAula();
            if (proximaAula != null) {
                lblCard1Titulo.setText("Próxima aula: " + proximaAula.nomeDisciplina());
                lblCard1Subtitulo.setText(proximaAula.diaSemana() + " • " + proximaAula.horarioFormatado());
            } else {
                lblCard1Titulo.setText("Próxima aula");
                lblCard1Subtitulo.setText("Nenhuma aula cadastrada.");
            }

            if (!pendentes.isEmpty()) {
                AtividadeResponse primeira = pendentes.get(0);
                lblCard2Titulo.setText(primeira.titulo());
                String disc = primeira.nomeDisciplina() != null ? primeira.nomeDisciplina() : "Atividade";
                String prazo = primeira.dataEntrega() != null ? " • Entrega " + primeira.dataEntrega().format(DATA_FMT) : "";
                lblCard2Subtitulo.setText(disc + prazo);
            } else {
                lblCard2Titulo.setText("Atividades pendentes");
                lblCard2Subtitulo.setText("Nenhuma atividade pendente.");
            }

            boxProximasAtividades.getChildren().clear();
            List<AtividadeResponse> proximas = atividadeController.listarProximasSemana();
            if (proximas.isEmpty()) {
                Label vazio = new Label("Nenhuma atividade para\na próxima semana!");
                vazio.setStyle("-fx-text-fill: #1c1c1e; -fx-font-size: 9px;");
                boxProximasAtividades.getChildren().add(vazio);
            } else {
                int limite = Math.min(3, proximas.size());
                for (int i = 0; i < limite; i++) {
                    AtividadeResponse a = proximas.get(i);
                    String data = a.dataEntrega() != null ? a.dataEntrega().format(DATA_FMT) : "";
                    Label item = new Label("• " + a.titulo() + (data.isEmpty() ? "" : " (" + data + ")"));
                    item.setStyle("-fx-text-fill: #1c1c1e; -fx-font-size: 9px; -fx-font-weight: bold;");
                    item.setWrapText(true);
                    boxProximasAtividades.getChildren().add(item);
                }
            }
        } catch (Exception e) {
            lblMediaGeral.setText("");
            lblMediaGeral.setVisible(false);
            lblCard1Subtitulo.setText("Banco de dados indisponível.");
            lblCard2Subtitulo.setText("Verifique a conexão com o PostgreSQL.");
        }
    }

    @FXML private void abrirInicio(ActionEvent event) { }
    @FXML private void abrirDisciplinas(ActionEvent event) { Navegacao.trocarTela("/view/disciplina/Disciplinas.fxml", (Node) event.getSource()); }
    @FXML private void abrirHorarios(ActionEvent event) { Navegacao.trocarTela("/view/horario/Horarios.fxml", (Node) event.getSource()); }
    @FXML private void abrirNotas(ActionEvent event) { Navegacao.trocarTela("/view/nota/Notas.fxml", (Node) event.getSource()); }
    @FXML private void abrirAtividades(ActionEvent event) { Navegacao.trocarTela("/view/atividade/Atividades.fxml", (Node) event.getSource()); }
}
