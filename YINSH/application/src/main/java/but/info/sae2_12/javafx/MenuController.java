package but.info.sae2_12.javafx;

import but.info.sae2_12.model.Team;
import but.info.sae2_12.model.state.IState;
import but.info.sae2_12.model.state.State;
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
 * Controller du Menu
 */
public class MenuController {
    private MainController mainController;
    /**
     * Permet de lier ce Controller au Controller des Controller (j'adore dire ça)
     * @param mainController le Controller des Controller
     */
    public void setMainController(MainController mainController) {
        this.mainController = mainController;
    }
    /**
     * Affiche une Pop Up d'information "À propos"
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
     * Permet de sauvegarder le jeu
     */
    @FXML
    public void sauveSous() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Sauvegarder la partie");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Fichier YINSH (*.yns)", "*.yns"));
        
        File fichier = fileChooser.showSaveDialog(new Stage());
        if (fichier == null) return;

        if (!fichier.getName().toLowerCase().endsWith(".yns")) {
            fichier = new File(fichier.getAbsolutePath() + ".yns");
        }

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

    /* ce fut sacrément long ça */
    /**
     * Permet de charger le jeu
     */
    @FXML
    public void charge() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Charger une partie");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Fichier YINSH (*.yns)", "*.yns"));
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

                int indexCrochet = ligne.indexOf(']');
                if (indexCrochet == -1) continue;

                String coordStr = ligne.substring(0, indexCrochet + 1); // Ex: "[2, 3]"
                String[] parties = ligne.substring(indexCrochet + 2).trim().split(" "); // Ex: ["RING", "BLACK"]

                Coordinate coord = trouverCoordonnee(etatVide, coordStr);
                if (coord == null) continue;

                Team team = "BLACK".equals(parties[1]) ? Team.BLACK : Team.WHITE;
                Token token = "RING".equals(parties[0]) ? new Ring(team) : new Pawn(team);
                board.put(coord, token);
            }
            
            State nouvelEtat = new State(
                board, 
                tour, 
                but.info.sae2_12.model.state.IState.getPawnsLines(board)
            );
            
            mainController.getModel().currentStateProperty().set(nouvelEtat);

        } catch (IOException e) {
            showErreur("Erreur lors du chargement : " + e.getMessage());
        }
    }
    /**
     * Cherche une case pour trouver ses coordonnées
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
