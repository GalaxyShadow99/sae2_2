package but.info.sae2_12.javafx;

import but.info.sae2_12.model.Team;
import but.info.sae2_12.model.state.IState;
import but.info.sae2_12.model.tokens.Pawn;
import but.info.sae2_12.model.tokens.Ring;
import but.info.sae2_12.model.tokens.Token;
import coordinates.Coordinate;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

/**
 * Contrôleur des actions du menu : boîte de dialogue "À propos"
 * et sauvegarde/chargement des fichiers de partie (.yns).
 */
public class MenuController {
    /** Contrôleur principal de l'application. */
    private MainController mainController;

    /**
     * Relie ce contrôleur au contrôleur principal.
     *
     * @param mainController le contrôleur principal de l'application
     */
    public void setMainController(MainController mainController) {
        this.mainController = mainController;
    }

    /**
     * Affiche une boîte de dialogue d'information "À propos"
     * avec les membres du groupe.
     */
    @FXML
    public void aPropos() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("À propos");
        alert.setHeaderText("Groupe 5");
        alert.setContentText("Membres : CONSTANTIN Thomas, DUMENIL Gaelig, ERNAULT Kevin, POIRIER Nolan \nSAE 2.2 - BUT Informatique 2025-2026");
        alert.showAndWait();
    }

    /**
     * Sauvegarde l'état actuel de la partie dans un fichier .yns.
     * <p>
     * Ouvre un sélecteur de fichier, puis écrit l'état du modèle
     * (tour, jetons et leurs positions) au format texte.
     * </p>
     */
    @FXML
    public void sauveSous() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Sauvegarder la partie");
        fileChooser.getExtensionFilters().add( new FileChooser.ExtensionFilter("Fichier YINSH (*.yns)", "*.yns")
        );
        File fichier = fileChooser.showSaveDialog(new Stage());
        if (fichier == null) return;

        IState state = mainController.getModel().getCurrentState();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fichier))) {

            writer.write("SAE212");
            writer.newLine();

            writer.write(state.turn() == Team.BLACK ? "B" : "W");
            writer.newLine();

            for (Map.Entry<Coordinate, Token> i : state.board().entrySet()) {
                Token token = i.getValue();
                if (token == null) continue;

                String type = (token instanceof Ring) ? "RING" : "PAWN";
                String team = (token.getTeam() == Team.BLACK) ? "BLACK" : "WHITE";
                writer.write(i.getKey().toString() + " " + type + " " + team);
                writer.newLine();
            }

        } catch (IOException e) {
            showErreur("Erreur lors de la sauvegarde : " + e.getMessage());
        }
    }

    /**
     * Charge une partie depuis un fichier .yns.
     * <p>
     * Ouvre un sélecteur de fichier, lit le format SAE212 et reconstitue
     * l'état du plateau (tour, jetons) à partir des données lues.
     * </p>
     */
    @FXML
    public void charge() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Charger une partie");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Fichier YINSH (*.yns)", "*.yns")
        );
        File fichier = fileChooser.showOpenDialog(new Stage());
        if (fichier == null) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(fichier))) {

            String magicNumber = reader.readLine();
            if (!"SAE212".equals(magicNumber)) {
                showErreur("Format de fichier invalide");
                return;
            }
            String tourLigne = reader.readLine();
            Team tour = "B".equals(tourLigne) ? Team.BLACK : Team.WHITE;


            Map<Coordinate, Token> board = new HashMap<>();

            IState etatVide = mainController.getModel().getCurrentState();
            for (Coordinate c : etatVide.board().keySet()) {
                board.put(c, null);
            }
            String ligne;
            while ((ligne = reader.readLine()) != null) {
                if (ligne.isBlank()) continue;

                String[] parties = ligne.split(" ");

                Coordinate coord = trouverCoordonnee(etatVide, parties[0]);
                if (coord == null) continue;

                Team team = "BLACK".equals(parties[2]) ? Team.BLACK : Team.WHITE;
                Token token = "RING".equals(parties[1]) ? new Ring(team) : new Pawn(team);
                board.put(coord, token);
            }
            // A completé

        } catch (IOException e) {
            showErreur("Erreur lors du chargement : " + e.getMessage());
        }
    }
    /**
     * Recherche une coordonnée dans l'état donné à partir de sa
     * représentation textuelle (en ignorant les espaces).
     *
     * @param state l'état contenant les coordonnées du plateau
     * @param repr  la représentation textuelle de la coordonnée recherchée
     * @return la coordonnée trouvée, ou {@code null} si aucune correspondance
     */
    private Coordinate trouverCoordonnee(IState state, String repr) {
        for (Coordinate c : state.board().keySet()) {
            if (c.toString().replace(" ", "").equals(repr.replace(" ", ""))) {
                return c;
            }
        }
        return null;
    }

    /**
     * Affiche une boîte de dialogue d'erreur avec un message donné.
     *
     * @param message le message d'erreur à afficher
     */
    private void showErreur(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Erreur");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
