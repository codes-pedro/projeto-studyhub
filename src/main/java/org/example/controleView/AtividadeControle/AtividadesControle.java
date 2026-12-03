package org.example.controleView.AtividadeControle;

import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.event.ActionEvent;
import org.example.controleView.Navegacao;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;
import java.io.IOException;

public class AtividadesControle {

    @FXML
    private void abrir() {
        System.out.println("Botao adicionar clicado");
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/view/componentesView/AdicionarAtividade.fxml")
            );

            Parent root = loader.load();

            Stage janela = new Stage();
            janela.setTitle("Adicionar atividade");
            janela.initModality(Modality.APPLICATION_MODAL);
            janela.setScene(new Scene(root));
            janela.setResizable(false);
            janela.showAndWait();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void abrirInicio(ActionEvent event) {
        Navegacao.trocarTela("/view/Inicio.fxml",
                (Node) event.getSource());
    }

    @FXML
    private void abrirDisciplinas(ActionEvent event) {
        Navegacao.trocarTela("/view/Disciplinas.fxml",
                (Node) event.getSource());
    }

    @FXML
    private void abrirHorarios(ActionEvent event) {
        Navegacao.trocarTela("/view/Horarios.fxml",
                (Node) event.getSource());
    }

    @FXML
    private void abrirNotas(ActionEvent event) {
        Navegacao.trocarTela("/view/Notas.fxml",
                (Node) event.getSource());
    }

    @FXML
    private void abrirAtividades(ActionEvent event) {
    }

    @FXML
    private void abrirPerfil(ActionEvent event) {
        Navegacao.trocarTela("/view/MeuPerfil.fxml",
                (Node) event.getSource());
    }

    public void adicionarCard(String titulo, String disciplina, String tipo, String data) {
    }
}