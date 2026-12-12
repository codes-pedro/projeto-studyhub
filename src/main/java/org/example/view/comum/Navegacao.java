package org.example.view.comum;

import java.io.IOException;
import java.net.URL;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonBase;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.Control;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Region;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;
import javafx.scene.transform.Scale;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.stage.Window;

public class Navegacao {

    // 1.0 = original (600x400) | 1.45 = 870x580 | 1.6 = 960x640
    public static final double ESCALA_TELA = 1.45;

    private static boolean modoEscuro = false;
    private static final String CSS_DARK = "/view/dark-theme.css";

    public static Scene criarCenaRedimensionada(Parent root) {
        double larguraBase = 600.0;
        double alturaBase = 400.0;

        if (root instanceof Region regiao) {
            if (regiao.getPrefWidth() > 0) larguraBase = regiao.getPrefWidth();
            if (regiao.getPrefHeight() > 0) alturaBase = regiao.getPrefHeight();
        }

        root.getTransforms().add(new Scale(ESCALA_TELA, ESCALA_TELA, 0, 0));
        return new Scene(root, larguraBase * ESCALA_TELA, alturaBase * ESCALA_TELA);
    }

    public static boolean isModoEscuro() {
        return modoEscuro;
    }

    public static void alternarTema(Scene scene) {
        modoEscuro = !modoEscuro;
        aplicarTema(scene);
    }

    public static void aplicarTema(Scene scene) {
        if (scene == null) return;
        URL recurso = Navegacao.class.getResource(CSS_DARK);
        if (recurso != null) {
            String urlCss = recurso.toExternalForm();
            if (modoEscuro) {
                if (!scene.getStylesheets().contains(urlCss)) {
                    scene.getStylesheets().add(urlCss);
                }
            } else {
                scene.getStylesheets().remove(urlCss);
            }
        }
        if (scene.getRoot() != null) {
            aplicarNosFilhos(scene.getRoot());
        }
        for (Window w : Window.getWindows()) {
            if (w.getScene() != null && w.getScene() != scene && recurso != null) {
                String urlCss = recurso.toExternalForm();
                if (modoEscuro) {
                    if (!w.getScene().getStylesheets().contains(urlCss)) {
                        w.getScene().getStylesheets().add(urlCss);
                    }
                } else {
                    w.getScene().getStylesheets().remove(urlCss);
                }
            }
        }
    }

    private static void aplicarNosFilhos(Node node) {
        if (node instanceof Rectangle rect) {
            if (!rect.getProperties().containsKey("origFill")) {
                rect.getProperties().put("origFill", rect.getFill());
            }
            if (modoEscuro) {
                if (rect.getFill() instanceof Color c && isCorClara(c)) {
                    rect.setFill(Color.web("#27272a"));
                    rect.setStroke(Color.web("#3f3f46"));
                }
            } else {
                Object orig = rect.getProperties().get("origFill");
                if (orig instanceof Paint p) {
                    rect.setFill(p);
                    rect.setStroke(null);
                }
            }
        }

        if (node instanceof Pane || node instanceof ScrollPane) {
            if (!node.getProperties().containsKey("origStyle")) {
                node.getProperties().put("origStyle", node.getStyle() == null ? "" : node.getStyle());
            }
            String origStyle = (String) node.getProperties().get("origStyle");
            if (modoEscuro) {
                if (contemFundoClaro(origStyle)) {
                    node.setStyle(origStyle + "; -fx-background-color: #27272a; -fx-border-color: #3f3f46;");
                }
            } else {
                node.setStyle(origStyle);
            }
        }

        if (node instanceof Control ctrl) {
            if (!ctrl.getProperties().containsKey("origStyle")) {
                ctrl.getProperties().put("origStyle", ctrl.getStyle() == null ? "" : ctrl.getStyle());
            }
            String origStyle = (String) ctrl.getProperties().get("origStyle");
            if (modoEscuro) {
                String novoStyle = origStyle;
                if (ctrl instanceof ButtonBase && contemFundoClaro(origStyle)) {
                    novoStyle += "; -fx-background-color: #27272a; -fx-border-color: #3f3f46; -fx-text-fill: #f4f4f5;";
                } else if (contemTextoEscuro(origStyle)) {
                    novoStyle += "; -fx-text-fill: #f4f4f5;";
                }
                ctrl.setStyle(novoStyle);
            } else {
                ctrl.setStyle(origStyle);
            }

            if (ctrl.getContextMenu() != null) {
                aplicarTemaContextMenu(ctrl.getContextMenu());
            }
        }

        if (node instanceof ScrollPane sp && sp.getContent() != null) {
            aplicarNosFilhos(sp.getContent());
        }
        if (node instanceof Parent parent) {
            for (Node filho : parent.getChildrenUnmodifiable()) {
                aplicarNosFilhos(filho);
            }
        }
    }

    private static void aplicarTemaContextMenu(ContextMenu menu) {
        URL recurso = Navegacao.class.getResource(CSS_DARK);
        if (recurso == null) return;
        String urlCss = recurso.toExternalForm();

        Runnable atualizar = () -> {
            if (menu.getStyleableNode() != null && menu.getStyleableNode().getScene() != null) {
                var sheets = menu.getStyleableNode().getScene().getStylesheets();
                if (modoEscuro) {
                    if (!sheets.contains(urlCss)) sheets.add(urlCss);
                } else {
                    sheets.remove(urlCss);
                }
            }
        };

        atualizar.run();
        menu.setOnShowing(e -> atualizar.run());
    }

    private static boolean isCorClara(Color c) {
        double brilho = 0.299 * c.getRed() + 0.587 * c.getGreen() + 0.114 * c.getBlue();
        return brilho > 0.65;
    }

    private static boolean contemFundoClaro(String style) {
        if (style == null || style.isEmpty()) return false;
        String s = style.toLowerCase().replace(" ", "");
        return s.contains("-fx-background-color:white")
                || s.contains("-fx-background-color:#fff")
                || s.contains("-fx-background-color:#f")
                || s.contains("-fx-background-color:#e")
                || s.contains("-fx-background-color:#d")
                || s.contains("-fx-background-color:#c");
    }

    private static boolean contemTextoEscuro(String style) {
        if (style == null || style.isEmpty()) return false;
        String s = style.toLowerCase().replace(" ", "");
        return s.contains("-fx-text-fill:black")
                || s.contains("-fx-text-fill:#0")
                || s.contains("-fx-text-fill:#1")
                || s.contains("-fx-text-fill:#2")
                || s.contains("-fx-text-fill:#3")
                || s.contains("-fx-text-fill:#4")
                || s.contains("-fx-text-fill:#5");
    }

    public static void trocarTela(String caminho, Node componente) {
        try {
            URL arquivo = Navegacao.class.getResource(caminho);
            if (arquivo == null) {
                throw new IllegalArgumentException("Tela não encontrada: " + caminho);
            }

            Parent root = FXMLLoader.load(arquivo);
            Stage stage = (Stage) componente.getScene().getWindow();
            Scene scene = criarCenaRedimensionada(root);
            aplicarTema(scene);
            stage.setScene(scene);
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
        Scene scene = criarCenaRedimensionada(root);
        aplicarTema(scene);
        stageModal.setScene(scene);
        return stageModal;
    }

    public static void mostrarAlerta(Alert.AlertType tipo, String titulo, String cabecalho, String mensagem) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(cabecalho);
        alerta.setContentText(mensagem != null && !mensagem.isBlank() ? mensagem : "Erro inesperado.");
        if (alerta.getDialogPane() != null && alerta.getDialogPane().getScene() != null) {
            aplicarTema(alerta.getDialogPane().getScene());
        }
        alerta.showAndWait();
    }
}
