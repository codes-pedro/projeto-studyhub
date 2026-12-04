package org.example.controleView.HorariosControle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.util.List;

public class EditarHorarioControle {

    @FXML private ComboBox<String> cbSelecionarAula;
    @FXML private TextField txtEditarTitulo;
    @FXML private ComboBox<String> cbEditarDia;
    @FXML private TextField txtEditarHora;
    @FXML private TextField txtEditarObs;

    private List<String[]> listaHorarios;

    @FXML
    public void initialize() {
        cbEditarDia.getItems().addAll(
                "Segunda-feira",
                "Terça-feira",
                "Quarta-feira",
                "Quinta-feira",
                "Sexta-feira"
        );
    }

    public void prepararDados(List<String[]> listaHorarios) {
        this.listaHorarios = listaHorarios;

        cbSelecionarAula.getItems().clear();
        for (String[] h : listaHorarios) {
            cbSelecionarAula.getItems().add(h[1] + " | " + h[2] + " - " + h[0]);
        }

        if (!listaHorarios.isEmpty()) {
            cbSelecionarAula.getSelectionModel().selectFirst();
            carregarDadosAula();
        }
    }

    @FXML
    private void carregarDadosAula() {
        int indice = cbSelecionarAula.getSelectionModel().getSelectedIndex();
        if (indice >= 0 && indice < listaHorarios.size()) {
            String[] selecionado = listaHorarios.get(indice);
            txtEditarTitulo.setText(selecionado[0]);
            cbEditarDia.setValue(selecionado[1]);
            txtEditarHora.setText(selecionado[2]);
            txtEditarObs.setText(selecionado[3]);
        }
    }

    @FXML
    private void salvarEdicao(ActionEvent event) {
        int indice = cbSelecionarAula.getSelectionModel().getSelectedIndex();
        if (indice < 0) return;

        String novoTitulo = txtEditarTitulo.getText().trim();
        String novoDia = cbEditarDia.getValue();
        String novaHora = txtEditarHora.getText().trim();
        String novaObs = txtEditarObs.getText().trim();

        if (novoTitulo.isEmpty() || novoDia == null || novaHora.isEmpty()) {
            Alert alerta = new Alert(Alert.AlertType.WARNING);
            alerta.setTitle("Campos obrigatórios");
            alerta.setHeaderText(null);
            alerta.setContentText("Preencha o título, o dia e o horário antes de salvar.");
            alerta.showAndWait();
            return;
        }

        String[] selecionado = listaHorarios.get(indice);
        selecionado[0] = novoTitulo;
        selecionado[1] = novoDia;
        selecionado[2] = novaHora;
        selecionado[3] = novaObs;

        fechar(event);
    }

    @FXML
    private void excluirHorario(ActionEvent event) {
        int indice = cbSelecionarAula.getSelectionModel().getSelectedIndex();
        if (indice >= 0 && indice < listaHorarios.size()) {
            listaHorarios.remove(indice);
            fechar(event);
        }
    }

    @FXML
    private void fecharJanela(ActionEvent event) {
        fechar(event);
    }

    private void fechar(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }
}