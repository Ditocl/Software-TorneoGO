package cl.welli.torneogo.util;

import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Vista {
    public static void cambiarVista(Node nodo, String fxml) throws IOException {
        FXMLLoader loader = new FXMLLoader(Vista.class.getResource("/cl/welli/torneogo/" + fxml));

        Parent root = loader.load();

        Stage stage = (Stage) nodo.getScene().getWindow();

        stage.setScene(new Scene(root));
        stage.show();
    }
}
