package but.info.sae2_12.javafx;

import but.info.sae2_12.model.Model;
import but.info.sae2_12.model.Team;
import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class ControllerBas {

    @FXML
    private Label joueurActuel;
    @FXML
    private Label phaseActuelle;
    @FXML
    private Label modeActuel;
    @FXML
    private Label anneauxNoir;
    @FXML
    private Label anneauxBlanc;
    
    private MainController mainController;

    public void setMainController(MainController mainController) {
        this.mainController = mainController;
        configurerBindings();
    }

    private void configurerBindings() {
        Model modele = mainController.getModele();

        // si modèle change d'état alors on cnage tout les Lables, car pas possible de faire des binds
        modele.currentStateProperty().addListener((observable, oldState, newState) -> {
            if (newState != null) {
                joueurActuel.setText(modele.getTurn().toString());
                anneauxNoir.setText(String.valueOf(modele.getRings(Team.BLACK).size()));
                anneauxBlanc.setText(String.valueOf(modele.getRings(Team.WHITE).size()));
            }
        });

        if (modele.getCurrentState() != null) {
            joueurActuel.setText(modele.getTurn().toString());
            anneauxNoir.setText(String.valueOf(modele.getRings(Team.BLACK).size()));
            anneauxBlanc.setText(String.valueOf(modele.getRings(Team.WHITE).size()));
        }
    }
}