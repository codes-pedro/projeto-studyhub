package org.example.controleView;

import org.example.infra.modulos.controller.AtividadeController;
import org.example.infra.modulos.service.AtividadeService;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.event.ActionEvent;

public class AtividadesControle {
	
	//chamada de método que se relaciona com o atividadecontroller, vai recber os dados dos botoes 
	private final AtividadeController atividadeController = new AtividadeController(new AtividadeService());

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
    
    // métodos que serão usados para pegar os dados de todas as atividades as concluidas e as pendentes 
    // cada método tem que ser ligado a uma ação (onAction) dos botoes de todas, pendentes e concluidas
    
    //ligar esse método a onAction do botao de todas as atividades, só ira funcionar depois de implementar a consulta nos postgre
    public void AtividadesTodas() {
    	atividadeController.mostrarTodas();
    }
    //ligar esse método a onAction do botao das atividades pendentes, só ira funcionar depois de implementar a consulta nos postgre
    public void AtividadesPendentes() {
    	atividadeController.mostrarPendentes();
    }
    //ligar esse método a onAction do botao das atividades concluidas, só ira funcionar depois de implementar a consulta nos postgre
    public void AtividadesConcluidas() {
    	atividadeController.mostrarConcluidas();
    }

}

