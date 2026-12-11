package org.example.view.atividade;

import java.time.LocalDate;
import java.util.List;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.api.atividade.controller.AtividadeController;
import org.example.api.atividade.dto.AtividadeRequest;
import org.example.api.atividade.dto.AtividadeResponse;
import org.example.api.disciplina.dto.DisciplinaResponse;
import org.example.view.comum.Navegacao;

public class NovaAtividadeControle {

    @FXML private Label lblTituloModal;
    @FXML private TextField txtTitulo;
    @FXML private ComboBox<DisciplinaResponse> cbDisciplina;
    @FXML private ComboBox<String> cbTipo;
    @FXML private ComboBox<String> cbPrioridade;
    @FXML private DatePicker dpEntrega;

    private AtividadeController atividadeController;
    private Long idEdicao;

    @FXML
    public void initialize() {
        cbTipo.getItems().addAll("Trabalho", "Prova", "Exercício", "Seminário", "Outro");
        cbPrioridade.getItems().addAll("Baixa", "Normal", "Alta");
        cbPrioridade.setValue("Normal");
    }

    public void prepararParaCriacao(AtividadeController controller, List<DisciplinaResponse> disciplinas) {
        this.atividadeController = controller;
        this.idEdicao = null;
        lblTituloModal.setText("Adicionar atividade");
        cbDisciplina.getItems().setAll(disciplinas);
        if (!disciplinas.isEmpty()) {
            cbDisciplina.setValue(disciplinas.get(0));
        }
    }

    public void prepararParaEdicao(AtividadeController controller, List<DisciplinaResponse> disciplinas, AtividadeResponse atividade) {
        this.atividadeController = controller;
        this.idEdicao = atividade.id();
        lblTituloModal.setText("Editar atividade");
        cbDisciplina.getItems().setAll(disciplinas);

        txtTitulo.setText(atividade.titulo());
        cbTipo.setValue(atividade.tipo());
        cbPrioridade.setValue(atividade.prioridade() != null ? atividade.prioridade() : "Normal");
        dpEntrega.setValue(atividade.dataEntrega());

        if (atividade.idDisciplina() != null) {
            disciplinas.stream()
                    .filter(d -> d.idDisciplina().equals(atividade.idDisciplina()))
                    .findFirst()
                    .ifPresent(cbDisciplina::setValue);
        }
    }

    @FXML
    private void cancelar() {
        fecharJanela();
    }

    @FXML
    private void salvarAtividade() {
        String titulo = txtTitulo.getText().trim();
        DisciplinaResponse disciplina = cbDisciplina.getValue();
        String tipo = cbTipo.getValue();
        String prioridade = cbPrioridade.getValue();
        LocalDate entrega = dpEntrega.getValue();

        if (titulo.isEmpty() || disciplina == null || tipo == null || entrega == null) {
            Navegacao.mostrarAlerta(Alert.AlertType.WARNING, "Campos obrigatórios", "Preencha todos os campos",
                    "Informe título, disciplina, tipo e data de entrega.");
            return;
        }

        try {
            AtividadeRequest req = new AtividadeRequest(titulo, tipo, disciplina.idDisciplina(), entrega, prioridade);
            if (idEdicao == null) {
                atividadeController.criarAtividade(req);
            } else {
                atividadeController.alterarAtividade(idEdicao, req);
            }
            fecharJanela();
        } catch (Exception e) {
            Navegacao.mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Não foi possível salvar a atividade.", e.getMessage());
        }
    }

    private void fecharJanela() {
        Stage janela = (Stage) txtTitulo.getScene().getWindow();
        janela.close();
    }
}
