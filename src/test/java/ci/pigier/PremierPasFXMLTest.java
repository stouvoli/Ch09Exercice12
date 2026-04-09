package ci.pigier;

import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;

import static org.junit.jupiter.api.Assertions.*;

class PremierPasFXMLTest extends ApplicationTest {

    @Override
    public void start(Stage stageRecycleParTestFX) throws Exception {
        // Utilisation d'un nouveau Stage pour isoler chaque test
        Stage nouveauStage = new Stage();
        new PremierPasFXMLApp().start(nouveauStage);
    }

    @Test
    @DisplayName("1. Vérification du chargement de la racine VBox")
    void testRacineDepuisFXML() {
        // Recherche la racine de la scène
        VBox root = lookup(".root").queryAs(VBox.class);

        assertNotNull(root, "Le fichier FXML n'a pas été chargé ou la racine n'est pas une VBox.");
    }

    @Test
    @DisplayName("2. Vérification de la présence du bouton défini dans le FXML")
    void testPresenceBouton() {
        // Recherche du bouton par son texte défini dans le XML
        Button bouton = lookup("Valider").queryAs(Button.class);

        assertNotNull(bouton, "Le bouton avec le texte 'Valider' est introuvable. Vérifiez votre fichier interface.fxml.");
    }

    @Test
    @DisplayName("3. Vérification de la hiérarchie FXML")
    void testHierarchie() {
        VBox root = lookup(".root").queryAs(VBox.class);
        Button bouton = lookup("Valider").queryAs(Button.class);

        assertTrue(root.getChildren().contains(bouton),
                "Le bouton doit être un enfant direct de la VBox selon la structure FXML.");
    }
}