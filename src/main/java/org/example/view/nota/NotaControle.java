package org.example.view.nota;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;
import javafx.stage.Stage;
import org.example.api.disciplina.controller.DisciplinaController;
import org.example.api.disciplina.dto.DisciplinaResponse;
import org.example.view.comum.Navegacao;

public class NotaControle {

    @FXML private ComboBox<DisciplinaResponse> cbDisciplina;
    @FXML private Label lblPorcentagem;
    @FXML private GridPane gridNotas;
    @FXML private Button btnAdicionarNota;

    private final DisciplinaController disciplinaController = new DisciplinaController();
    private List<DisciplinaResponse> listaDisciplinasBanco = new ArrayList<>();
    private DisciplinaResponse disciplinaSelecionada;

    @FXML
    public void initialize() {
        carregarDisciplinasDoBanco(null);
        cbDisciplina.setOnAction(e -> {
            DisciplinaResponse escolhida = cbDisciplina.getValue();
            if (escolhida != null) {
                disciplinaSelecionada = escolhida;
                atualizarTabelaEMedia();
            }
        });
        atualizarTabelaEMedia();
    }

    private void carregarDisciplinasDoBanco(Long idParaSelecionar) {
        try {
            listaDisciplinasBanco = disciplinaController.listarTodas();
            cbDisciplina.getItems().setAll(listaDisciplinasBanco);

            if (!listaDisciplinasBanco.isEmpty()) {
                disciplinaSelecionada = listaDisciplinasBanco.stream()
                        .filter(d -> idParaSelecionar != null && d.idDisciplina().equals(idParaSelecionar))
                        .findFirst()
                        .orElse(listaDisciplinasBanco.get(0));
                cbDisciplina.setValue(disciplinaSelecionada);
            } else {
                disciplinaSelecionada = null;
                cbDisciplina.setPromptText("Nenhuma disciplina");
            }
        } catch (Exception e) {
            disciplinaSelecionada = null;
            cbDisciplina.setPromptText("Erro ao carregar");
            Navegacao.mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Erro ao carregar disciplinas", e.getMessage());
        }
    }

    @FXML private void abrirInicio(ActionEvent event) { Navegacao.trocarTela("/view/inicio/Inicio.fxml", (Node) event.getSource()); }
    @FXML private void abrirDisciplinas(ActionEvent event) { Navegacao.trocarTela("/view/disciplina/Disciplinas.fxml", (Node) event.getSource()); }
    @FXML private void abrirHorarios(ActionEvent event) { Navegacao.trocarTela("/view/horario/Horarios.fxml", (Node) event.getSource()); }
    @FXML private void abrirNotas(ActionEvent event) { }
    @FXML private void abrirAtividades(ActionEvent event) { Navegacao.trocarTela("/view/atividade/Atividades.fxml", (Node) event.getSource()); }

    @FXML
    private void abrirNovaNota(ActionEvent event) {
        if (disciplinaSelecionada == null) {
            Navegacao.mostrarAlerta(Alert.AlertType.WARNING, "Atenção", null,
                    "Cadastre ou selecione uma disciplina antes de lançar uma nota.");
            return;
        }
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/nota/AdicionarNotas.fxml"));
            Parent root = loader.load();

            AdicionarNotaControle controller = loader.getController();
            controller.prepararDados(disciplinaController, disciplinaSelecionada);

            Stage modal = Navegacao.criarJanelaModal(root, (Node) event.getSource(), true);
            modal.showAndWait();

            carregarDisciplinasDoBanco(disciplinaSelecionada.idDisciplina());
            atualizarTabelaEMedia();
        } catch (IOException e) {
            Navegacao.mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Erro ao abrir janela de nota", e.getMessage());
        }
    }

    private void abrirEditarNota(int unidade) {
        if (disciplinaSelecionada == null) {
            return;
        }
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/nota/EditarNota.fxml"));
            Parent root = loader.load();

            EditarNotaControle controller = loader.getController();
            controller.prepararDados(disciplinaController, disciplinaSelecionada, unidade);

            Stage modal = Navegacao.criarJanelaModal(root, gridNotas, true);
            modal.showAndWait();

            carregarDisciplinasDoBanco(disciplinaSelecionada.idDisciplina());
            atualizarTabelaEMedia();
        } catch (IOException e) {
            Navegacao.mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Erro ao editar nota", e.getMessage());
        }
    }

    private void atualizarTabelaEMedia() {
        if (gridNotas == null) return;

        gridNotas.getChildren().removeIf(node -> {
            Integer row = GridPane.getRowIndex(node);
            return row != null && row > 0;
        });
        while (gridNotas.getRowConstraints().size() > 1) {
            gridNotas.getRowConstraints().remove(1);
        }

        if (disciplinaSelecionada == null) {
            lblPorcentagem.setText("");
            lblPorcentagem.setVisible(false);
            gridNotas.setPrefHeight(55.0);
            if (btnAdicionarNota != null) {
                btnAdicionarNota.setLayoutY(168.0);
            }
            return;
        }

        adicionarLinhaUnidade(1, disciplinaSelecionada.notaPrimeiraUnidade());
        adicionarLinhaUnidade(2, disciplinaSelecionada.notaSegundaUnidade());

        double alturaTabela = 23.0 + (2 * 36.0);
        gridNotas.setPrefHeight(alturaTabela);
        if (btnAdicionarNota != null) {
            btnAdicionarNota.setLayoutY(100.0 + alturaTabela + 14.0);
        }

        Double media = disciplinaSelecionada.media();
        if (media == null) {
            lblPorcentagem.setText("");
            lblPorcentagem.setVisible(false);
        } else {
            lblPorcentagem.setText(formatarNota(media));
            lblPorcentagem.setVisible(true);
        }
    }

    private void adicionarLinhaUnidade(int unidade, Double valor) {
        gridNotas.getRowConstraints().add(new RowConstraints(36.0));
        String textoValor = valor != null ? formatarNota(valor) : "Não lançada";
        Label lblLinha = new Label(unidade + "ª Unidade — Nota: " + textoValor);
        lblLinha.setMaxWidth(Double.MAX_VALUE);
        lblLinha.setAlignment(Pos.CENTER);
        lblLinha.setStyle(valor != null
                ? "-fx-text-fill: #1c1c1e; -fx-font-size: 11px; -fx-font-weight: bold; -fx-cursor: hand;"
                : "-fx-text-fill: #777777; -fx-font-size: 11px; -fx-cursor: hand;");
        lblLinha.setOnMouseClicked(e -> abrirEditarNota(unidade));
        gridNotas.add(lblLinha, 1, unidade);
    }

    private String formatarNota(Double nota) {
        return String.format("%.1f", nota).replace(".", ",");
    }
}
