package org.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.view.comum.Navegacao;

public class StudyHubApp extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/view/inicio/Inicio.fxml")
        );

        Parent root = loader.load();
        Scene scene = Navegacao.criarCenaRedimensionada(root);
        Navegacao.aplicarTema(scene);

        stage.setTitle("StudyHub");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.centerOnScreen();
        stage.show();
    }
}
