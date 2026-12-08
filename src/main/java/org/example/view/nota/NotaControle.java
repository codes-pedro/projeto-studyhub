package org.example.view.nota;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.RowConstraints;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import org.example.api.disciplina.controller.DisciplinaController;
import org.example.api.disciplina.dto.DisciplinaResponse;
import org.example.view.comum.Navegacao;

public class NotaControle {
	@FXML private ComboBox<String> cbDisciplina;
	@FXML private Label lblPorcentagem;
	@FXML private GridPane gridNotas;
	@FXML private Button btnAdicionarNota;

	private final DisciplinaController disciplinaController = new DisciplinaController();
	private List<DisciplinaResponse> listaDisciplinasBanco = new ArrayList<>();
	private DisciplinaResponse disciplinaSelecionada;
	private static final List<String[]> notas = new ArrayList<>();

	@FXML
	public void initialize() {
		carregarDisciplinasDoBanco();
		cbDisciplina.setOnMouseClicked(e -> abrirSelecionarDisciplina());
		cbDisciplina.setOnAction(e -> {
			String nomeEscolhido = cbDisciplina.getValue();
			if (nomeEscolhido != null) {
				selecionarDisciplinaPorNome(nomeEscolhido);
				atualizarTabelaEMedia();
			}
		});
		atualizarTabelaEMedia();
	}

	private void carregarDisciplinasDoBanco() {
		try {
			listaDisciplinasBanco = disciplinaController.listarTodas();
			List<String> nomes = listaDisciplinasBanco.stream()
					.map(DisciplinaResponse::nomeDisciplina)
					.toList();
			cbDisciplina.getItems().setAll(nomes);
			if (!listaDisciplinasBanco.isEmpty()) {
				disciplinaSelecionada = listaDisciplinasBanco.get(0);
				cbDisciplina.setValue(disciplinaSelecionada.nomeDisciplina());
			} else {
				disciplinaSelecionada = null;
				cbDisciplina.setPromptText("Nenhuma disciplina");
			}
		} catch (Exception e) {
			cbDisciplina.setPromptText("Erro ao carregar disciplinas");
		}
	}

	private void selecionarDisciplinaPorNome(String nome) {
		disciplinaSelecionada = listaDisciplinasBanco.stream()
				.filter(d -> d.nomeDisciplina().equals(nome))
				.findFirst()
				.orElse(null);
	}

	@FXML private void abrirInicio(ActionEvent event) { Navegacao.trocarTela("/view/inicio/Inicio.fxml", (Node) event.getSource()); }
	@FXML private void abrirDisciplinas(ActionEvent event) { Navegacao.trocarTela("/view/disciplina/Disciplinas.fxml", (Node) event.getSource()); }
	@FXML private void abrirHorarios(ActionEvent event) { Navegacao.trocarTela("/view/horario/Horarios.fxml", (Node) event.getSource()); }
	@FXML private void abrirNotas(ActionEvent event) { }
	@FXML private void abrirAtividades(ActionEvent event) { Navegacao.trocarTela("/view/atividade/Atividades.fxml", (Node) event.getSource()); }

	@FXML
	private void abrirSelecionarDisciplina() {
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/nota/AbaSelecionarDisciplina.fxml"));
			Parent root = loader.load();
			List<String> nomes = listaDisciplinasBanco.stream()
					.map(DisciplinaResponse::nomeDisciplina)
					.toList();
			SelecionarDisciplinaControle controller = loader.getController();
			controller.prepararDados(nomes, selecionada -> {
				selecionarDisciplinaPorNome(selecionada);
				cbDisciplina.setValue(selecionada);
				atualizarTabelaEMedia();
			});
			Stage modal = criarJanelaModal(root, cbDisciplina);
			modal.showAndWait();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@FXML
	private void abrirNovaNota(ActionEvent event) {
		if (disciplinaSelecionada == null) {
			Alert alerta = new Alert(Alert.AlertType.WARNING);
			alerta.setTitle("Atenção");
			alerta.setHeaderText(null);
			alerta.setContentText("Cadastre ou selecione uma disciplina antes de adicionar uma nota.");
			alerta.showAndWait();
			return;
		}
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/nota/AdicionarNotas.fxml"));
			Parent root = loader.load();
			AdicionarNotaControle controller = loader.getController();
			controller.prepararDados(notas, disciplinaSelecionada.nomeDisciplina());
			Stage modal = criarJanelaModal(root, (Node) event.getSource());
			modal.showAndWait();
			atualizarTabelaEMedia();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	private void abrirEditarNota(String[] notaSelecionada) {
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/nota/EditarNota.fxml"));
			Parent root = loader.load();
			EditarNotaControle controller = loader.getController();
			controller.prepararDados(notas, notaSelecionada);
			Stage modal = criarJanelaModal(root, gridNotas);
			modal.showAndWait();
			atualizarTabelaEMedia();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	private Stage criarJanelaModal(Parent root, Node origem) {
		Stage stageModal = new Stage();
		stageModal.initStyle(StageStyle.UNDECORATED);
		stageModal.initModality(Modality.APPLICATION_MODAL);
		stageModal.initOwner(origem.getScene().getWindow());
		stageModal.setScene(new Scene(root));
		return stageModal;
	}

	private void atualizarTabelaEMedia() {
		if (gridNotas == null) return;
		gridNotas.getChildren().removeIf(node -> {
			Integer row = GridPane.getRowIndex(node);
			return row != null && row > 0;
		});
		while (gridNotas.getRowConstraints().size() > 1) {
			gridNotas.getRowConstraints().remove(1);
		}
		if (disciplinaSelecionada == null) {
			lblPorcentagem.setText("0,0");
			return;
		}
		String nomeAtual = disciplinaSelecionada.nomeDisciplina();
		List<String[]> notasDaDisciplina = notas.stream()
				.filter(n -> n[0].equals(nomeAtual))
				.toList();
		List<Double> valoresNotas = new ArrayList<>();
		List<Double> valoresPesos = new ArrayList<>();
		int linha = 1;
		for (String[] item : notasDaDisciplina) {
			gridNotas.getRowConstraints().add(new RowConstraints(32.0));
			Label lblLinha = new Label(item[1] + " — Nota: " + item[2] + " (Peso: " + item[3] + ")");
			lblLinha.setMaxWidth(Double.MAX_VALUE);
			lblLinha.setAlignment(Pos.CENTER);
			lblLinha.setStyle("-fx-text-fill: #1c1c1e; -fx-font-size: 11px; -fx-cursor: hand;");
			lblLinha.setOnMouseClicked(e -> abrirEditarNota(item));
			gridNotas.add(lblLinha, 1, linha);
			linha++;
			valoresNotas.add(Double.parseDouble(item[2].replace(",", ".")));
			valoresPesos.add(Double.parseDouble(item[3].replace(",", ".")));
		}
		double alturaTabela = 23.0 + (Math.max(1, notasDaDisciplina.size()) * 32.0);
		gridNotas.setPrefHeight(alturaTabela);
		if (btnAdicionarNota != null) {
			btnAdicionarNota.setLayoutY(Math.min(100.0 + alturaTabela + 12.0, 340.0));
		}
		if (!valoresNotas.isEmpty()) {
			DisciplinaResponse atualizada = disciplinaController.calcularESalvarMediaPonderada(
					disciplinaSelecionada.idDisciplina(), valoresNotas, valoresPesos);
			disciplinaSelecionada = atualizada;
			lblPorcentagem.setText(String.format("%.1f", atualizada.nota()).replace(".", ","));
		} else {
			double notaBanco = disciplinaSelecionada.nota() != null ? disciplinaSelecionada.nota() : 0.0;
			lblPorcentagem.setText(String.format("%.1f", notaBanco).replace(".", ","));
		}
	}

	public static void adicionarDisciplina(String nomeDisciplina) {
	}
}
