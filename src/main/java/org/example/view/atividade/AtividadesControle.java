package org.example.view.atividade;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import org.example.view.comum.Navegacao;

public class AtividadesControle {

    @FXML
    private VBox listaAtividades;

    @FXML
    private void abrir() {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/view/atividade/AdicionarAtividade.fxml")
            );

            Parent root = loader.load();

            NovaAtividadeControle controle = loader.getController();
            controle.setAoSalvar(this::adicionarCard);

            Stage janela = new Stage();
            janela.setTitle("Nova atividade");
            janela.initModality(Modality.APPLICATION_MODAL);
            janela.setScene(new Scene(root));
            janela.setResizable(false);
            janela.showAndWait();

        } catch (Exception e) {
            e.printStackTrace();
            mostrarErro("Não foi possível abrir a janela de atividades.");
        }
    }


    private void adicionarCard(String[] dados) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/view/atividade/AtividadeAdicionada.fxml"
                    )
            );

            Node card = loader.load();

            AtividadeAdicionadaControle controle = loader.getController();
            controle.setTelaPrincipal(this);
            controle.setCard(card);

            controle.setAoEditar(() -> abrirEdicao(dados, controle));

            controle.preencherAtividade(
                    dados[0],
                    "Atividade acadêmica",
                    dados[1],
                    dados[2],
                    dados[3],
                    "Normal",
                    "Pendente"
            );

            listaAtividades.getChildren().add(card);

        } catch (Exception e) {
            e.printStackTrace();
            mostrarErro("Não foi possível adicionar o card.");
        }
    }

    private void abrirEdicao(
            String[] dados,
            AtividadeAdicionadaControle cardControle) {

        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(
                            "/view/atividade/AdicionarAtividade.fxml"
                    )
            );

            Parent root = loader.load();
            NovaAtividadeControle controle = loader.getController();
            controle.preencherCampos(dados);
            controle.setAoSalvar(novosDados -> {

                cardControle.preencherAtividade(
                        novosDados[0],
                        "Atividade acadêmica",
                        novosDados[1],
                        novosDados[2],
                        novosDados[3],
                        "Normal",
                        "Pendente"
                );

            });

            Stage janela = new Stage();
            janela.setTitle("Editar atividade");
            janela.initModality(Modality.APPLICATION_MODAL);
            janela.setScene(new Scene(root));
            janela.setResizable(false);
            janela.showAndWait();

        } catch (Exception e) {
            e.printStackTrace();
            mostrarErro("Não foi possível editar a atividade.");
        }
    }

    @FXML
    private void abrirInicio() {
        navegar("/view/inicio/Inicio.fxml");
    }

    @FXML
    private void abrirDisciplinas() {
        navegar("/view/disciplina/Disciplinas.fxml");
    }

    @FXML
    private void abrirHorarios() {
        navegar("/view/horario/Horarios.fxml");
    }

    @FXML
    private void abrirNotas() {
        navegar("/view/nota/Notas.fxml");
    }

    @FXML
    private void abrirAtividades() {
        navegar("/view/atividade/Atividades.fxml");
    }


    private void navegar(String caminho) {

        Navegacao.trocarTela(caminho, listaAtividades);
    }

    private void mostrarErro(String mensagem) {

        Alert alerta = new Alert(Alert.AlertType.ERROR);

        alerta.setTitle("Erro");
        alerta.setHeaderText("Problema ao executar operação");
        alerta.setContentText(mensagem);

        alerta.showAndWait();
    }

    public void removerCard(Node card) {
        listaAtividades.getChildren().remove(card);
    }
}
