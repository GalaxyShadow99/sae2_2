package but.info.sae2_12.javafx;

import but.info.sae2_12.model.Model;
import but.info.sae2_12.model.Team;
import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

/**
 * Contrôleur de la barre d'état inférieure.
 * <p>
 * Affiche le joueur courant, le nombre d'anneaux restants par équipe
 * et le nom du mode d'interaction actif.
 * </p>
 */
public class ControllerBas {

    /** Libellé du joueur actuel. */
    @FXML
    private Label joueurActuel;
    /** Libellé du mode d'interaction actif. */
    @FXML
    private Label modeActuel;
    /** Libellé du nombre d'anneaux restants pour l'équipe noire. */
    @FXML
    private Label anneauxNoir;
    /** Libellé du nombre d'anneaux restants pour l'équipe blanche. */
    @FXML
    private Label anneauxBlanc;
    
    /** Contrôleur principal de l'application. */
    private MainController mainController;

    /**
     * Relie ce contrôleur au contrôleur principal et configure les
     * liaisons avec le modèle de jeu.
     *
     * @param mainController le contrôleur principal de l'application
     */
    public void setMainController(MainController mainController) {
        this.mainController = mainController;
        configurerBindings();
    }

    /**
     * Configure les écouteurs et l'affichage initial des informations
     * de la barre d'état (joueur courant, nombre d'anneaux).
     */
    private void configurerBindings() {
        Model modele = mainController.getModel();

        // Écouteur changements état modèle
        modele.currentStateProperty().addListener((observable, oldState, newState) -> {
            if (newState != null) {
                joueurActuel.setText(modele.getTurn().toString());
                anneauxNoir.setText(String.valueOf(modele.getRings(Team.BLACK).size()));
                anneauxBlanc.setText(String.valueOf(modele.getRings(Team.WHITE).size()));
            }
        });

        // initialisations des val
        if (modele.getCurrentState() != null) {
            joueurActuel.setText(modele.getTurn().toString());
            anneauxNoir.setText(String.valueOf(modele.getRings(Team.BLACK).size()));
            anneauxBlanc.setText(String.valueOf(modele.getRings(Team.WHITE).size()));
        }
    }

    /**
     * Modifie le texte affiché pour le mode d'interaction actif.
     *
     * @param mode le nom du mode à afficher
     */
    public void changeLabelMode(String mode){
        modeActuel.setText(mode);
    }
}