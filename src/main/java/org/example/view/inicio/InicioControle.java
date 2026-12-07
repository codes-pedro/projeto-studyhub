package org.example.view.inicio;
import org.example.view.comum.Navegacao;

import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.event.ActionEvent;

public class InicioControle {

    @FXML
    private void abrirInicio(ActionEvent event) {
    }

    @FXML
    private void abrirDisciplinas(ActionEvent event) {
        Navegacao.trocarTela("/view/disciplina/Disciplinas.fxml",
                (Node) event.getSource());
    }

    @FXML
    private void abrirHorarios(ActionEvent event) {
        Navegacao.trocarTela("/view/horario/Horarios.fxml",
                (Node) event.getSource());
    }

    @FXML
    private void abrirNotas(ActionEvent event) {
        Navegacao.trocarTela("/view/nota/Notas.fxml",
                (Node) event.getSource());
    }

    @FXML
    private void abrirAtividades(ActionEvent event) {
        Navegacao.trocarTela("/view/atividade/Atividades.fxml",
                (Node) event.getSource());
    }
}
