package org.example.view.disciplina;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Label;
import org.example.api.disciplina.dto.DisciplinaResponse;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.MenuItem;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Alert;
import javafx.geometry.Side;

public class DisciplinaAdicionadaControle {

    @FXML private Label lblNomeDisciplina;
    @FXML private Label lblNomeProfessor;

    private DisciplinaResponse dadosDisciplina;
    private DisciplinasControle telaPrincipal;

    public void preencherCard(DisciplinaResponse dadosDisciplina, DisciplinasControle telaPrincipal) {
        this.dadosDisciplina = dadosDisciplina;
        this.telaPrincipal = telaPrincipal;

        lblNomeDisciplina.setText(dadosDisciplina.nomeDisciplina());

        lblNomeProfessor.setText(dadosDisciplina.nomeProfessor() != null && !dadosDisciplina.nomeProfessor().isBlank() ? dadosDisciplina.nomeProfessor() : "Professor não informado");
    }

    @FXML
    private void abrirEdicao(ActionEvent event) {
        if (telaPrincipal != null && dadosDisciplina != null) {
            telaPrincipal.abrirEdicao(dadosDisciplina, (Node) event.getSource());
        }
    }

    @FXML
    private void fecharJanela(ActionEvent event) {
        if (telaPrincipal == null || dadosDisciplina == null) return;

        Node origem = (Node) event.getSource();

        ContextMenu menu = new ContextMenu();

        MenuItem editar = new MenuItem("Editar");
        MenuItem excluir = new MenuItem("Excluir");

        editar.setOnAction(e ->
                telaPrincipal.abrirEdicao(dadosDisciplina, origem)
        );

        excluir.setOnAction(e -> {
            Alert confirmacao = new Alert(Alert.AlertType.CONFIRMATION);
            confirmacao.setTitle("Excluir disciplina");
            confirmacao.setHeaderText("Deseja excluir esta disciplina?");
            confirmacao.setContentText(dadosDisciplina.nomeDisciplina());

            confirmacao.showAndWait().ifPresent(resposta -> {
                if (resposta == ButtonType.OK) {
                    telaPrincipal.excluirDisciplina(dadosDisciplina.idDisciplina());
                }
            });
        });

        menu.getItems().addAll(editar, excluir);
        menu.show(origem, Side.BOTTOM, 0, 0);
    }
}
