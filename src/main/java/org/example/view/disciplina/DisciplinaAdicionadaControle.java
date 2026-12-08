package org.example.view.disciplina;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Label;
import org.example.api.disciplina.dto.DisciplinaResponse;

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
        abrirEdicao(event);
    }
}
