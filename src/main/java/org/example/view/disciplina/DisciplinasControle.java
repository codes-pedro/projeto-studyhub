package org.example.view.disciplina;

import java.io.IOException;
import java.util.List;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.api.disciplina.controller.DisciplinaController;
import org.example.api.disciplina.dto.DisciplinaResponse;
import org.example.view.comum.Navegacao;

public class DisciplinasControle {

    @FXML private AnchorPane paneDisciplinas;
    @FXML private TextField txtBuscar;
    @FXML private Label lblSemDisciplinas;
    @FXML private VBox listaDisciplinas;

    private final DisciplinaController disciplinaController = new DisciplinaController();

    @FXML
    public void initialize() {
        txtBuscar.setStyle("-fx-background-color: #ffffff; -fx-prompt-text-fill: #888888; -fx-text-fill: #1c1c1e; -fx-background-radius: 5; -fx-font-size: 11px;");
        atualizarLista("");
    }

    @FXML private void abrirInicio(ActionEvent event) { Navegacao.trocarTela("/view/inicio/Inicio.fxml", (Node) event.getSource()); }
    @FXML private void abrirDisciplinas(ActionEvent event) { Navegacao.trocarTela("/view/disciplina/Disciplinas.fxml", (Node) event.getSource()); }
    @FXML private void abrirHorarios(ActionEvent event) { Navegacao.trocarTela("/view/horario/Horarios.fxml", (Node) event.getSource()); }
    @FXML private void abrirNotas(ActionEvent event) { Navegacao.trocarTela("/view/nota/Notas.fxml", (Node) event.getSource()); }
    @FXML private void abrirAtividades(ActionEvent event) { Navegacao.trocarTela("/view/atividade/Atividades.fxml", (Node) event.getSource()); }

    @FXML
    private void pesquisarDisciplina() {
        atualizarLista(txtBuscar.getText().trim());
    }

    @FXML
    private void abrirCadastro(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/disciplina/AdicionarDisciplina.fxml"));
            Parent root = loader.load();

            AdicionarDisciplinaControle controller = loader.getController();
            controller.prepararDados(disciplinaController);

            Stage modal = Navegacao.criarJanelaModal(root, (Node) event.getSource(), true);
            modal.showAndWait();

            atualizarLista(txtBuscar.getText().trim());
        } catch (IOException e) {
            Navegacao.mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Erro ao abrir cadastro", e.getMessage());
        }
    }

    public void abrirEdicao(DisciplinaResponse disciplinaSelecionada, Node origem) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/disciplina/EditarDisciplina.fxml"));
            Parent root = loader.load();

            EditarDisciplinaControle controller = loader.getController();
            controller.prepararDados(disciplinaController, disciplinaSelecionada);

            Stage modal = Navegacao.criarJanelaModal(root, origem, true);
            modal.showAndWait();

            atualizarLista(txtBuscar.getText().trim());
        } catch (IOException e) {
            Navegacao.mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Erro ao abrir edição", e.getMessage());
        }
    }

    public void excluirDisciplina(Long idDisciplina) {
        try {
            disciplinaController.deletarDisciplina(idDisciplina);
            atualizarLista(txtBuscar.getText().trim());
        } catch (Exception e) {
            Navegacao.mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Não foi possível excluir a disciplina.", e.getMessage());
        }
    }

    private void atualizarLista(String filtro) {
        listaDisciplinas.getChildren().clear();
        try {
            List<DisciplinaResponse> disciplinas = (filtro == null || filtro.isBlank())
                    ? disciplinaController.listarTodas()
                    : disciplinaController.buscarPorNome(filtro);

            lblSemDisciplinas.setVisible(disciplinas.isEmpty());
            lblSemDisciplinas.setManaged(disciplinas.isEmpty());

            for (DisciplinaResponse item : disciplinas) {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/disciplina/DisciplinaAdicionada.fxml"));
                Node card = loader.load();
                DisciplinaAdicionadaControle cardController = loader.getController();
                cardController.preencherCard(item, this);
                listaDisciplinas.getChildren().add(card);
            }
        } catch (Exception e) {
            lblSemDisciplinas.setVisible(true);
            lblSemDisciplinas.setManaged(true);
            Navegacao.mostrarAlerta(
                    Alert.AlertType.ERROR,
                    "Erro",
                    "Não foi possível carregar as disciplinas. Verifique a conexão com o banco de dados.",
                    e.getMessage()
            );
        }
    }
}
