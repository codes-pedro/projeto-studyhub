package org.example.controleView.DisciplinaControle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Label;

public class DisciplinaAdicionadaControle {

    @FXML private Label lblNomeDisciplina;
    @FXML private Label lblNomeProfessor;

    private String[] dadosDisciplina;
    private DisciplinasControle telaPrincipal;

    public void preencherCard(String[] dadosDisciplina, DisciplinasControle telaPrincipal) {
        this.dadosDisciplina = dadosDisciplina;
        this.telaPrincipal = telaPrincipal;

        if (lblNomeDisciplina != null) {
            lblNomeDisciplina.setText(dadosDisciplina[0]);
        }
        if (lblNomeProfessor != null) {
            lblNomeProfessor.setText(dadosDisciplina[1]);
        }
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
