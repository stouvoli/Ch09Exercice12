package ci.pigier;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

public class PremierPasFXMLApp extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        // 1. Instanciation du chargeur avec l'emplacement du fichier FXML
        FXMLLoader loader = new FXMLLoader(getClass().getResource("interface.fxml"));

        // 2. Chargement du fichier et récupération du nœud racine (VBox)
        VBox root = loader.load();

        // 3. Configuration de la scène
        Scene scene = new Scene(root);
        stage.setTitle("Exercice : Premier pas avec FXML");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}