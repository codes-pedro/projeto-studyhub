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
import org.example.controleView.ControleNotas.EditarNotaControle;
import org.example.controleView.ControleNotas.AdicionarNotaControle;
import org.example.controleView.ControleNotas.SelecionarDisciplinaControle;
import org.example.controleView.Navegacao;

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

    // Cada String[] guarda: [0]=Disciplina, [1]=Avaliação, [2]=Nota, [3]=Peso
    private static final List<String> disciplinas = new ArrayList<>();
    private String disciplinaAtual = "";
    private static final List<String[]> notas = new ArrayList<>();

    @FXML
    public void initialize() {
        cbDisciplina.getItems().setAll(disciplinas);
        if (!disciplinas.isEmpty()) {
            disciplinaAtual = disciplinas.get(0);
            cbDisciplina.setValue(disciplinaAtual);
        } else {
            cbDisciplina.setPromptText("Nenhuma disciplina");
        }

        cbDisciplina.setOnMouseClicked(e -> abrirSelecionarDisciplina());
        cbDisciplina.setOnAction(e -> {
            if (cbDisciplina.getValue() != null) {
                disciplinaAtual = cbDisciplina.getValue();
                atualizarTabelaEMedia();
            }
        });

        atualizarTabelaEMedia();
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
        Navegacao.trocarTela("/view/Horarios.fxml", (Node) event.getSource());
    }

    @FXML
    private void abrirNotas(ActionEvent event) { /* Já está nesta tela */ }

    @FXML
    private void abrirAtividades(ActionEvent event) {
        Navegacao.trocarTela("/view/Atividades.fxml", (Node) event.getSource());
    }

    // ==========================================
    // JANELAS MODAIS
    // ==========================================

    @FXML
    private void abrirSelecionarDisciplina() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Notas/AbaSelecionarDisciplina.fxml"));
            Parent root = loader.load();

            SelecionarDisciplinaControle controller = loader.getController();
            controller.prepararDados(disciplinas, selecionada -> {
                disciplinaAtual = selecionada;
                cbDisciplina.setValue(selecionada);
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
        if (disciplinaAtual == null || disciplinaAtual.isEmpty()) {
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
            controller.prepararDados(notas, disciplinaAtual);

            Stage modal = criarJanelaModal(root, (Node) event.getSource());
            modal.showAndWait();

            atualizarTabelaEMedia();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void abrirEditarNota(String[] notaSelecionada) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Notas/EditarNota.fxml"));
            Parent root = loader.load();

            EditarNotaControle controller = loader.getController();
            controller.prepararDados(notas, notaSelecionada);

            Stage modal = criarJanelaModal(root, gridNotas);
            modal.showAndWait();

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

    // ==========================================
    // ATUALIZAÇÃO DA TABELA E MÉDIA PONDERADA
    // ==========================================

    private void atualizarTabelaEMedia() {

        if (gridNotas == null) return;

        // Mantém apenas o cabeçalho (linha 0)
        gridNotas.getChildren().removeIf(node -> {
            Integer row = GridPane.getRowIndex(node);
            return row != null && row > 0;
        });
        while (gridNotas.getRowConstraints().size() > 1) {
            gridNotas.getRowConstraints().remove(1);
        }

        List<String[]> notasDaDisciplina = notas.stream()
                .filter(n -> n[0].equals(disciplinaAtual))
                .toList();

        double somaNotasPonderadas = 0.0;
        double somaPesos = 0.0;
        int linha = 1;

        for (String[] item : notasDaDisciplina) {
            gridNotas.getRowConstraints().add(new RowConstraints(32.0));

            Label lblLinha = new Label(item[1] + " — Nota: " + item[2] + " (Peso: " + item[3] + ")");
            lblLinha.setMaxWidth(Double.MAX_VALUE);
            lblLinha.setAlignment(Pos.CENTER);
            lblLinha.setStyle("-fx-text-fill: #1c1c1e; -fx-font-size: 11px; -fx-cursor: hand;");
            lblLinha.setOnMouseClicked(e -> abrirEditarNota(item));

            gridNotas.add(lblLinha, 1, linha);
            linha++;

            try {
                double valorNota = Double.parseDouble(item[2].replace(",", "."));
                double peso = Double.parseDouble(item[3].replace(",", "."));
                somaNotasPonderadas += valorNota * peso;
                somaPesos += peso;
            } catch (NumberFormatException ignored) {
            }
        }

        double alturaTabela = 23.0 + (Math.max(1, notasDaDisciplina.size()) * 32.0);
        gridNotas.setPrefHeight(alturaTabela);

        if (btnAdicionarNota != null) {
            btnAdicionarNota.setLayoutY(Math.min(100.0 + alturaTabela + 12.0, 340.0));
        }

        double media = (somaPesos > 0) ? (somaNotasPonderadas / somaPesos) : 0.0;
        lblPorcentagem.setText(String.format("%.1f", media).replace(".", ","));
    }
}