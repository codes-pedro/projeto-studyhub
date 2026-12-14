package org.example.controleView.ControleNotas;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import org.example.controleView.Navegacao;
import org.example.infra.modulos.controller.DisciplinaController;
import org.example.infra.modulos.dto.DisciplinaResponse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class NotaControle {

    @FXML
    private ComboBox<String> cbDisciplina;
    @FXML
    private Label lblPorcentagem;
    @FXML
    private GridPane gridNotas;
    @FXML
    private Button btnAdicionarNota;

    private final DisciplinaController disciplinaController = new DisciplinaController();
    private List<DisciplinaResponse> disciplinas = new ArrayList<>();
    private DisciplinaResponse disciplinaAtual = null;

    @FXML
    public void initialize() {
        carregarDisciplinasDoBanco();

        cbDisciplina.setOnMouseClicked(e -> abrirSelecionarDisciplina());
        cbDisciplina.setOnAction(e -> {
            String nomeSelecionado = cbDisciplina.getValue();
            if (nomeSelecionado != null) {
                disciplinaAtual = disciplinas.stream()
                        .filter(d -> d.nomeDisciplina().equals(nomeSelecionado))
                        .findFirst()
                        .orElse(null);
                atualizarTabelaEMedia();
            }
        });

        atualizarTabelaEMedia();
    }

    private void carregarDisciplinasDoBanco() {
        try {
            disciplinas = disciplinaController.listarTodas();
            cbDisciplina.getItems().setAll(
                    disciplinas.stream().map(DisciplinaResponse::nomeDisciplina).toList()
            );

            if (!disciplinas.isEmpty()) {
                if (disciplinaAtual != null) {
                    Long idAnterior = disciplinaAtual.idDisciplina();
                    disciplinaAtual = disciplinas.stream()
                            .filter(d -> d.idDisciplina().equals(idAnterior))
                            .findFirst()
                            .orElse(disciplinas.get(0));
                } else {
                    disciplinaAtual = disciplinas.get(0);
                }
                cbDisciplina.setValue(disciplinaAtual.nomeDisciplina());
            } else {
                disciplinaAtual = null;
                cbDisciplina.setPromptText("Nenhuma disciplina");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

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
        Navegacao.trocarTela("/view/Horarios.fxml", (Node) event.getSource());
    }

    @FXML
    private void abrirNotas(ActionEvent event) { /* Já está nesta tela */ }

    @FXML
    private void abrirAtividades(ActionEvent event) {
        Navegacao.trocarTela("/view/Atividades.fxml", (Node) event.getSource());
    }

    @FXML
    private void abrirSelecionarDisciplina() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Notas/AbaSelecionarDisciplina.fxml"));
            Parent root = loader.load();

            SelecionarDisciplinaControle controller = loader.getController();
            controller.prepararDados(disciplinas, selecionada -> {
                disciplinaAtual = selecionada;
                cbDisciplina.setValue(selecionada.nomeDisciplina());
                atualizarTabelaEMedia();
            });

            Stage modal = criarJanelaModal(root, cbDisciplina);
            modal.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void abrirNovaNota(ActionEvent event) {
        if (disciplinaAtual == null) {
            Alert alerta = new Alert(Alert.AlertType.WARNING);
            alerta.setTitle("Atenção");
            alerta.setHeaderText(null);
            alerta.setContentText("Cadastre ou selecione uma disciplina antes de adicionar uma nota.");
            alerta.showAndWait();
            return;
        }
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Notas/AdicionarNotas.fxml"));
            Parent root = loader.load();

            AdicionarNotaControle controller = loader.getController();
            controller.prepararDados(disciplinaController, disciplinaAtual);

            Stage modal = criarJanelaModal(root, (Node) event.getSource());
            modal.showAndWait();

            carregarDisciplinasDoBanco();
            atualizarTabelaEMedia();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void abrirEditarNota(DisciplinaResponse disciplinaComNota) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Notas/EditarNota.fxml"));
            Parent root = loader.load();

            EditarNotaControle controller = loader.getController();
            controller.prepararDados(disciplinaController, disciplinaComNota);

            Stage modal = criarJanelaModal(root, gridNotas);
            modal.showAndWait();

            carregarDisciplinasDoBanco();
            atualizarTabelaEMedia();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private Stage criarJanelaModal(Parent root, Node origem) {
        Stage stageModal = new Stage();
        stageModal.initStyle(StageStyle.UNDECORATED);
        stageModal.initModality(Modality.APPLICATION_MODAL);
        stageModal.initOwner(origem.getScene().getWindow());
        stageModal.setScene(new Scene(root));
        return stageModal;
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

        int totalItens = 0;
        double media = 0.0;

        if (disciplinaAtual != null && disciplinaAtual.nota() != null) {
            totalItens = 1;
            media = disciplinaAtual.nota();

            gridNotas.getRowConstraints().add(new RowConstraints(32.0));

            Label lblLinha = new Label(disciplinaAtual.nomeDisciplina() + " — Nota: " + String.format("%.1f", media).replace(".", ","));
            lblLinha.setMaxWidth(Double.MAX_VALUE);
            lblLinha.setAlignment(Pos.CENTER);
            lblLinha.setStyle("-fx-text-fill: #1c1c1e; -fx-font-size: 11px; -fx-cursor: hand;");
            lblLinha.setOnMouseClicked(e -> abrirEditarNota(disciplinaAtual));

            gridNotas.add(lblLinha, 1, 1);
        }

        double alturaTabela = 23.0 + (Math.max(1, totalItens) * 32.0);
        gridNotas.setPrefHeight(alturaTabela);

        if (btnAdicionarNota != null) {
            btnAdicionarNota.setLayoutY(Math.min(100.0 + alturaTabela + 12.0, 340.0));
        }

        lblPorcentagem.setText(String.format("%.1f", media).replace(".", ","));
    }

    public static void adicionarDisciplina(String nomeDisciplina) {
        // Mantido apenas para compatibilidade caso alguma tela ainda o chame;
        // o carregamento agora é feito diretamente do banco de dados.
    }
}