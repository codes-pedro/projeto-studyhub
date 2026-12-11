package org.example.view.atividade;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.Node;
import javafx.scene.control.CheckBox;
import javafx.scene.text.Text;

public class AtividadeAdicionadaControle {

    @FXML
    private Text tituloLabel;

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

    @FXML
    private CheckBox checkConcluida;

    private Runnable aoEditar;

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

    public void setAoEditar(Runnable aoEditar) {
        this.aoEditar = aoEditar;
    }

    @FXML
    private void editarAtividade() {
        if (aoEditar != null) {
            aoEditar.run();
        }
    }

    @FXML
    private void initialize() {
        checkConcluida.setOnAction(event -> {

            boolean concluida = checkConcluida.isSelected();

            tituloLabel.setStrikethrough(concluida);

            if (checkConcluida.isSelected()) {
                tituloLabel.setStyle("-fx-font-size: 16px;" + "-fx-font-weight: bold;" + "-fx-text-fill: #999999;" + "-fx-strikethrough: true;"
                );

            } else {
                tituloLabel.setStyle("-fx-font-size: 16px;" + "-fx-font-weight: bold;" + "-fx-text-fill: #333333;" + "-fx-strikethrough: false;"
                );

            }
        });
    }
}