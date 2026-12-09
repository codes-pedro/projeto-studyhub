package org.example.view.atividade;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.Node;

public class AtividadeAdicionadaControle {

    @FXML
    private Label tituloLabel;

    @FXML
    private Label descricaoLabel;

    @FXML
    private Label disciplinaLabel;

    @FXML
    private Label tipoLabel;

    @FXML
    private Label dataLabel;

    private Node card;

    private AtividadesControle telaPrincipal;

    public void preencherAtividade(
            String titulo,
            String descricao,
            String disciplina,
            String tipo,
            String data,
            String prioridade,
            String status) {

        tituloLabel.setText(titulo);
        descricaoLabel.setText(descricao);
        disciplinaLabel.setText("Disciplina: " + disciplina);
        tipoLabel.setText("Tipo: " + tipo);
        dataLabel.setText("Entrega: " + data);
    }

    public void setTelaPrincipal(AtividadesControle telaPrincipal) {
        this.telaPrincipal = telaPrincipal;
    }

    public void setCard(Node card) {
        this.card = card;
    }

    @FXML
    private void excluirAtividade() {
        Alert confirmacao = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacao.setTitle("Excluir atividade");
        confirmacao.setHeaderText("Deseja excluir esta atividade?");
        confirmacao.setContentText("A atividade será removida da tela.");

        confirmacao.showAndWait().ifPresent(resposta -> {
            if (resposta == ButtonType.OK) {
                telaPrincipal.removerCard(card);
            }
        });
    }
}