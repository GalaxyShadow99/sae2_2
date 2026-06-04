package but.info.sae2_12.javafx;

import but.info.sae2_12.model.Model;
import but.info.sae2_12.model.Team;
import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
/**
 * Contrôleur de la barre inférieure, avec équipe et nb Pawn par équipe
 */

public class ControllerBas {

    @FXML
    private Label joueurActuel;
    @FXML
    private Label modeActuel;
    @FXML
    private Label anneauxNoir;
    @FXML
    private Label anneauxBlanc;
    
    /** Contrôleur principal de l'application. */
    private MainController mainController;
    /**
     * Relie ce contrôleur au Main contrôleur  
     * @param mainController le contrôleur principal de l'application
     */
    public void setMainController(MainController mainController) {
        this.mainController = mainController;
        configurerBindings();
    }

    /**
     * Configure les listeners et l'affichage initial des infos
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
     * Modifie le texte affiché sur l'UI.
     *
     * @param mode le nom du mode à afficher
     */
    public void changeLabelMode(String string){
        modeActuel.setText(string);
    }
}