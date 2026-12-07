package org.example.controleView.ControleNotas;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.util.List;

public class AdicionarNotaControle {

    @FXML private TextField txtNovaAvaliacao;
    @FXML private TextField txtNovaNota;
    @FXML private TextField txtNovoPeso;

    private List<String[]> listaNotas;
    private String disciplinaAtual;

    public void prepararDados(List<String[]> listaNotas, String disciplinaAtual) {
        this.listaNotas = listaNotas;
        this.disciplinaAtual = disciplinaAtual;
    }

    @FXML
    private void salvarNovaNota(ActionEvent event) {
        String avaliacao = txtNovaAvaliacao.getText().trim();
        String notaStr = txtNovaNota.getText().trim();
        String pesoStr = txtNovoPeso.getText().trim();

        if (avaliacao.isEmpty() || notaStr.isEmpty()) {
            mostrarAviso("Preencha o nome da avaliação e a nota.");
            return;
        }

        if (pesoStr.isEmpty()) {
            pesoStr = "1.0";
        }

        try {
            double nota = Double.parseDouble(notaStr.replace(",", "."));
            double peso = Double.parseDouble(pesoStr.replace(",", "."));

            if (nota < 0 || nota > 10 || peso <= 0) {
                mostrarAviso("Informe uma nota entre 0 e 10 e um peso maior que 0.");
                return;
            }

            // Salva: [0]=Disciplina, [1]=Avaliação, [2]=Nota, [3]=Peso
            listaNotas.add(new String[]{disciplinaAtual, avaliacao, String.valueOf(nota), String.valueOf(peso)});
            fechar(event);

        } catch (NumberFormatException e) {
            mostrarAviso("Digite apenas números válidos para nota e peso (ex: 8.5).");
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

    private void mostrarAviso(String mensagem) {
        Alert alerta = new Alert(Alert.AlertType.WARNING);
        alerta.setTitle("Dados inválidos");
        alerta.setHeaderText(null);
        alerta.setContentText(mensagem);
        alerta.showAndWait();
    }
}