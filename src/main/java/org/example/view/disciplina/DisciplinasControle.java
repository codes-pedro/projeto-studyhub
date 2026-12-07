package org.example.controleView.DisciplinaControle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import org.example.controleView.ControleNotas.NotaControle;
import org.example.controleView.Navegacao;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class DisciplinasControle {

    @FXML private AnchorPane paneDisciplinas;
    @FXML private TextField txtBuscar;
    @FXML private Label lblSemDisciplinas;
    @FXML private VBox listaDisciplinas;

    // Cada String[] guarda: [0]=Disciplina, [1]=Professor
    private static final List<String[]> disciplinas = new ArrayList<>();

    @FXML
    public void initialize() {
        txtBuscar.setStyle("-fx-background-color: #ffffff; -fx-prompt-text-fill: #888888; -fx-text-fill: #1c1c1e; -fx-background-radius: 5; -fx-font-size: 11px;");
        atualizarLista("");
    }

    // ==========================================
    // NAVEGAÇÃO ENTRE TELAS
    // ==========================================

    @FXML private void abrirInicio(ActionEvent event) { Navegacao.trocarTela("/view/Inicio.fxml", (Node) event.getSource()); }
    @FXML private void abrirDisciplinas(ActionEvent event) { Navegacao.trocarTela("/view/Disciplinas.fxml", (Node) event.getSource()); }
    @FXML private void abrirHorarios(ActionEvent event) { Navegacao.trocarTela("/view/Horarios.fxml", (Node) event.getSource()); }
    @FXML private void abrirNotas(ActionEvent event) { Navegacao.trocarTela("/view/Notas.fxml", (Node) event.getSource()); }
    @FXML private void abrirAtividades(ActionEvent event) { Navegacao.trocarTela("/view/Atividades.fxml", (Node) event.getSource()); }

    // ==========================================
    // BUSCA E CADASTRO
    // ==========================================

    @FXML
    private void pesquisarDisciplina() {
        atualizarLista(txtBuscar.getText().trim().toLowerCase());
    }

    @FXML
    private void abrirCadastro(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Disciplinas/AdicionarDisciplina.fxml"));
            Parent root = loader.load();

            AdicionarDisciplinaControle controller = loader.getController();
            controller.prepararDados(disciplinas);

            Stage modal = criarJanelaModal(root, (Node) event.getSource());
            modal.showAndWait();

            atualizarLista(txtBuscar.getText().trim().toLowerCase());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void abrirEdicao(String[] disciplinaSelecionada, Node origem) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Disciplinas/EditarDisciplina.fxml"));
            Parent root = loader.load();

            EditarDisciplinaControle controller = loader.getController();
            controller.prepararDados(disciplinas, disciplinaSelecionada);

            Stage modal = criarJanelaModal(root, origem);
            modal.showAndWait();

            atualizarLista(txtBuscar.getText().trim().toLowerCase());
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
    // RENDERIZAÇÃO DOS CARDS DE DISCIPLINA
    // ==========================================


    private void atualizarLista(String filtro) {

        if (listaDisciplinas == null) return;

        // Limpa os cartões anteriores
        listaDisciplinas.getChildren().clear();

        List<String[]> filtradas = disciplinas.stream()
                .filter(d -> filtro.isEmpty()
                        || d[0].toLowerCase().contains(filtro)
                        || d[1].toLowerCase().contains(filtro))
                .toList();

        // Mostra ou esconde a mensagem de lista vazia
        if (lblSemDisciplinas != null) {
            lblSemDisciplinas.setVisible(filtradas.isEmpty());
        }

        for (String[] item : filtradas) {

            // Sincroniza com a tela de Notas
            NotaControle.adicionarDisciplina(item[0]);

            try {
                FXMLLoader loader = new FXMLLoader(
                        getClass().getResource("/Disciplinas/DisciplinaAdicionada.fxml")
                );

                Node card = loader.load();

                DisciplinaAdicionadaControle cardController = loader.getController();
                cardController.preencherCard(item, this);

                // Adiciona o cartão dentro do VBox
                listaDisciplinas.getChildren().add(card);

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}