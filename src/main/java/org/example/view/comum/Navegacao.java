package org.example.view.comum;

import java.io.IOException;
import java.net.URL;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class Navegacao {

    public static void trocarTela(String caminho, Node componente) {
        try {
            URL arquivo = Navegacao.class.getResource(caminho);
            if (arquivo == null) {
                throw new IllegalArgumentException("Tela não encontrada: " + caminho);
            }

            Parent root = FXMLLoader.load(arquivo);
            Stage stage = (Stage) componente.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException("Erro ao carregar a tela: " + caminho, e);
        }
    }

    public static Stage criarJanelaModal(Parent root, Node origem, boolean semDecoracao) {
        Stage stageModal = new Stage();
        if (semDecoracao) {
            stageModal.initStyle(StageStyle.UNDECORATED);
        }
        stageModal.initModality(Modality.APPLICATION_MODAL);
        if (origem != null && origem.getScene() != null) {
            stageModal.initOwner(origem.getScene().getWindow());
        }
        stageModal.setScene(new Scene(root));
        return stageModal;
    }

    public static void mostrarAlerta(Alert.AlertType tipo, String titulo, String cabecalho, String mensagem) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(cabecalho);
        alerta.setContentText(mensagem != null && !mensagem.isBlank() ? mensagem : "Erro inesperado.");
        alerta.showAndWait();
    }
}
