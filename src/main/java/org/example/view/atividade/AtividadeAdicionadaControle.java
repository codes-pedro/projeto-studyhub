package org.example.view.atividade;

import java.time.format.DateTimeFormatter;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.text.Text;
import org.example.api.atividade.dto.AtividadeResponse;

public class AtividadeAdicionadaControle {

    private static final DateTimeFormatter DATA_FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    @FXML private Text tituloLabel;
    @FXML private Label disciplinaLabel;
    @FXML private Label tipoLabel;
    @FXML private Label prioridadeLabel;
    @FXML private Label dataLabel;
    @FXML private CheckBox checkConcluida;

    private AtividadeResponse atividade;
    private AtividadesControle telaPrincipal;

    public void preencherAtividade(AtividadeResponse atividade, AtividadesControle telaPrincipal) {
        this.atividade = atividade;
        this.telaPrincipal = telaPrincipal;

        tituloLabel.setText(atividade.titulo());
        String nomeDisc = (atividade.nomeDisciplina() != null && !atividade.nomeDisciplina().isBlank())
                ? atividade.nomeDisciplina()
                : "Sem disciplina";
        disciplinaLabel.setText("Disciplina: " + nomeDisc);
        tipoLabel.setText("Tipo: " + atividade.tipo());
        prioridadeLabel.setText("Prioridade: " + (atividade.prioridade() != null ? atividade.prioridade() : "Normal"));
        dataLabel.setText(atividade.dataEntrega() != null
                ? "Entrega: " + atividade.dataEntrega().format(DATA_FMT)
                : "Sem prazo");

        checkConcluida.setOnAction(null);
        checkConcluida.setSelected(atividade.status());
        aplicarEstiloStatus(atividade.status());

        checkConcluida.setOnAction(event -> {
            boolean concluida = checkConcluida.isSelected();
            aplicarEstiloStatus(concluida);
            if (telaPrincipal != null) {
                telaPrincipal.alterarStatusAtividade(atividade.id(), concluida);
            }
        });
    }

    private void aplicarEstiloStatus(boolean concluida) {
        tituloLabel.setStrikethrough(concluida);
        tituloLabel.setStyle(concluida
                ? "-fx-font-size: 15px; -fx-font-weight: bold; -fx-fill: #999999;"
                : "-fx-font-size: 15px; -fx-font-weight: bold; -fx-fill: #333333;");
    }

    @FXML
    private void editarAtividade() {
        if (telaPrincipal != null && atividade != null) {
            telaPrincipal.abrirEdicao(atividade);
        }
    }

    @FXML
    private void excluirAtividade() {
        if (telaPrincipal == null || atividade == null) {
            return;
        }
        Alert confirmacao = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacao.setTitle("Excluir atividade");
        confirmacao.setHeaderText("Deseja excluir esta atividade?");
        confirmacao.setContentText(atividade.titulo());

        confirmacao.showAndWait().ifPresent(resposta -> {
            if (resposta == ButtonType.OK) {
                telaPrincipal.excluirAtividade(atividade.id());
            }
        });
    }
}
