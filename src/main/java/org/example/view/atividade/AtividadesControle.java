package org.example.view.atividade;

import java.util.List;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.example.api.atividade.controller.AtividadeController;
import org.example.api.atividade.dto.AtividadeResponse;
import org.example.api.disciplina.controller.DisciplinaController;
import org.example.api.disciplina.dto.DisciplinaResponse;
import org.example.view.comum.Navegacao;

public class AtividadesControle {

    private static final String ESTILO_FILTRO_ATIVO =
            "-fx-background-color: #9364E8; -fx-text-fill: white; -fx-font-size: 12px; -fx-font-weight: bold; -fx-background-radius: 5; -fx-cursor: hand;";
    private static final String ESTILO_FILTRO_INATIVO =
            "-fx-background-color: white; -fx-text-fill: #1c1c1e; -fx-font-size: 12px; -fx-font-weight: bold; -fx-background-radius: 5; -fx-cursor: hand;";

    @FXML private VBox listaAtividades;
    @FXML private Label lblSemAtividades;
    @FXML private Button btnTodas;
    @FXML private Button btnPendentes;
    @FXML private Button btnConcluidas;

    private final AtividadeController atividadeController = new AtividadeController();
    private final DisciplinaController disciplinaController = new DisciplinaController();
    private Boolean filtroAtual = null;

    @FXML
    public void initialize() {
        atualizarBotoesFiltro();
        carregarAtividades();
    }

    @FXML
    private void filtrarTodas() {
        filtroAtual = null;
        atualizarBotoesFiltro();
        carregarAtividades();
    }

    @FXML
    private void filtrarPendentes() {
        filtroAtual = false;
        atualizarBotoesFiltro();
        carregarAtividades();
    }

    @FXML
    private void filtrarConcluidas() {
        filtroAtual = true;
        atualizarBotoesFiltro();
        carregarAtividades();
    }

    private void atualizarBotoesFiltro() {
        btnTodas.setStyle(filtroAtual == null ? ESTILO_FILTRO_ATIVO : ESTILO_FILTRO_INATIVO);
        btnPendentes.setStyle(Boolean.FALSE.equals(filtroAtual) ? ESTILO_FILTRO_ATIVO : ESTILO_FILTRO_INATIVO);
        btnConcluidas.setStyle(Boolean.TRUE.equals(filtroAtual) ? ESTILO_FILTRO_ATIVO : ESTILO_FILTRO_INATIVO);
    }

    @FXML
    private void abrir() {
        try {
            List<DisciplinaResponse> disciplinas = disciplinaController.listarTodas();
            if (disciplinas.isEmpty()) {
                Navegacao.mostrarAlerta(Alert.AlertType.WARNING, "Atenção", null,
                        "Cadastre pelo menos uma disciplina antes de criar uma atividade.");
                return;
            }

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/atividade/AdicionarAtividade.fxml"));
            Parent root = loader.load();

            NovaAtividadeControle controle = loader.getController();
            controle.prepararParaCriacao(atividadeController, disciplinas);

            Stage janela = Navegacao.criarJanelaModal(root, listaAtividades, true);
            janela.setTitle("Nova atividade");
            janela.setResizable(false);
            janela.showAndWait();

            carregarAtividades();
        } catch (Exception e) {
            Navegacao.mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Não foi possível abrir a janela de atividades.", e.getMessage());
        }
    }

    public void abrirEdicao(AtividadeResponse atividade) {
        try {
            List<DisciplinaResponse> disciplinas = disciplinaController.listarTodas();

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/atividade/AdicionarAtividade.fxml"));
            Parent root = loader.load();

            NovaAtividadeControle controle = loader.getController();
            controle.prepararParaEdicao(atividadeController, disciplinas, atividade);

            Stage janela = Navegacao.criarJanelaModal(root, listaAtividades, true);
            janela.setTitle("Editar atividade");
            janela.setResizable(false);
            janela.showAndWait();

            carregarAtividades();
        } catch (Exception e) {
            Navegacao.mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Não foi possível editar a atividade.", e.getMessage());
        }
    }

    public void alterarStatusAtividade(Long id, boolean concluida) {
        try {
            atividadeController.alterarStatus(id, concluida);
            if (filtroAtual != null) {
                carregarAtividades();
            }
        } catch (Exception e) {
            Navegacao.mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Não foi possível atualizar o status.", e.getMessage());
            carregarAtividades();
        }
    }

    public void excluirAtividade(Long id) {
        try {
            atividadeController.excluirAtividade(id);
            carregarAtividades();
        } catch (Exception e) {
            Navegacao.mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Não foi possível excluir a atividade.", e.getMessage());
        }
    }

    private void carregarAtividades() {
        listaAtividades.getChildren().clear();
        try {
            List<AtividadeResponse> atividades;
            if (filtroAtual == null) {
                atividades = atividadeController.mostrarTodas();
            } else if (Boolean.FALSE.equals(filtroAtual)) {
                atividades = atividadeController.mostrarPendentes();
            } else {
                atividades = atividadeController.mostrarConcluidas();
            }

            lblSemAtividades.setVisible(atividades.isEmpty());
            lblSemAtividades.setManaged(atividades.isEmpty());

            for (AtividadeResponse item : atividades) {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/atividade/AtividadeAdicionada.fxml"));
                Node card = loader.load();

                AtividadeAdicionadaControle controle = loader.getController();
                controle.preencherAtividade(item, this);
                listaAtividades.getChildren().add(card);
            }
        } catch (Exception e) {
            lblSemAtividades.setVisible(true);
            lblSemAtividades.setManaged(true);
            Navegacao.mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Não foi possível carregar as atividades.", e.getMessage());
        }
    }

    @FXML private void abrirInicio() { Navegacao.trocarTela("/view/inicio/Inicio.fxml", listaAtividades); }
    @FXML private void abrirDisciplinas() { Navegacao.trocarTela("/view/disciplina/Disciplinas.fxml", listaAtividades); }
    @FXML private void abrirHorarios() { Navegacao.trocarTela("/view/horario/Horarios.fxml", listaAtividades); }
    @FXML private void abrirNotas() { Navegacao.trocarTela("/view/nota/Notas.fxml", listaAtividades); }
    @FXML private void abrirAtividades() { }
}
