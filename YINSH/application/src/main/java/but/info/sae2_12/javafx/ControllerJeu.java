package but.info.sae2_12.javafx;

import but.info.sae2_12.model.Model;
import but.info.sae2_12.model.Team;
import but.info.sae2_12.model.factory.FactoryCube;
import but.info.sae2_12.model.factory.FactoryDoubled;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.ListView;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Slider;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

/**
 * Contrôleur du panneau des paramètres de jeu (côté droit).
 * <p>
 * Gère le chargement d'états du plateau, les options d'affichage
 * (couleurs, coordonnées, épaisseur des bordures, mode d'affichage)
 * et l'activation du mode édition.
 * </p>
 */
public class ControllerJeu {

    @FXML
    private Button btnPartieAleatoire;
    @FXML
    private Button doubleLineState;
    @FXML
    private Button btnChargerEtatDoubled;
    @FXML
    private Button btnChargerEtatDefaut;
    @FXML
    private CheckBox cbModeEdition;
    @FXML
    private VBox zoneEdition;
    @FXML
    private RadioButton rbNoir;
    @FXML
    private ToggleGroup groupeEquipe;
    @FXML
    private RadioButton rbBlanc;
    @FXML
    private RadioButton rbAnneau;
    @FXML
    private ToggleGroup groupeElement;
    @FXML
    private RadioButton rbPion;
    @FXML
    private ColorPicker cpCaseType1;
    @FXML
    private ColorPicker cpCaseType2;
    @FXML
    private ColorPicker cpCaseType3;
    @FXML
    private CheckBox cbAfficherCoordonnees;
    @FXML
    private ListView<String> lvModeAffichage;
    @FXML
    private Slider sliderBordures;

    /** Contrôleur principal de l'application. */
    private MainController mainController;
    
    /**
     * Relie ce contrôleur au contrôleur principal et configure
     * toutes les actions (boutons, couleurs, coordonnées, slider).
     *
     * @param mainController le contrôleur principal de l'application
     */
    public void setMainController(MainController mainController) {
        this.mainController = mainController;
        configurerActionsBoutons();
        configurerActionsCouleurs();
        configurerActionsCoordonnees();
        configurerActionsSlider();
    }
    
    /**
     * Configure le slider d'épaisseur des bordures des cases.
     * Les valeurs sont comprises entre 1 et 5.
     */
    private void configurerActionsSlider() {
    	sliderBordures.setMin(1);
        sliderBordures.setMax(5);
        sliderBordures.setValue(1);
        
        sliderBordures.valueProperty().addListener((observable, oldValue, newValue) -> {
            mainController.epaisseurBorduresProperty().set(newValue.doubleValue());
        });
    }
    	
    /**
     * Configure les actions des boutons de chargement d'états
     * (partie aléatoire, états de test avec lignes).
     */
    private void configurerActionsBoutons() {
        Model modele = mainController.getModel();

        
        // if(lvModeAffichage.getSelectionModel().getSelectedItem().toString().toLowerCase() != null) {
        //	System.out.println(lvModeAffichage.getSelectionModel().getSelectedItem().toString().toLowerCase());
        // };

        
        btnPartieAleatoire.setOnAction(event -> {
        	FactoryDoubled factory = new FactoryDoubled();
            modele.currentStateProperty().set(factory.randomGame()); 
        });

        doubleLineState.setOnAction(event -> {
        	FactoryDoubled factory = new FactoryDoubled();
            modele.currentStateProperty().set(factory.stateForBlackLineTest());
        });

        btnChargerEtatDoubled.setOnAction(event -> {
            FactoryDoubled factory = new FactoryDoubled();
            modele.currentStateProperty().set(factory.stateForWhiteLineTest());
        });

        btnChargerEtatDefaut.setOnAction(event -> {
        	FactoryDoubled factory = new FactoryDoubled();
            modele.currentStateProperty().set(factory.testState()); 
        });
    }

    /**
     * Configure les actions des sélecteurs de couleur pour les trois
     * types de cases du plateau.
     */
    private void configurerActionsCouleurs() {
        cpCaseType1.setOnAction(event -> mainController.couleurType1Property().set(cpCaseType1.getValue()));
        cpCaseType2.setOnAction(event -> mainController.couleurType2Property().set(cpCaseType2.getValue()));
        cpCaseType3.setOnAction(event -> mainController.couleurType3Property().set(cpCaseType3.getValue()));

        mainController.couleurType1Property().set(cpCaseType1.getValue());
        mainController.couleurType2Property().set(cpCaseType2.getValue());
        mainController.couleurType3Property().set(cpCaseType3.getValue());
    }

    /**
     * Configure les actions liées à l'affichage des coordonnées
     * (visibilité et choix du système d'affichage : cubique ou 2D).
     */
    private void configurerActionsCoordonnees() {
        cbAfficherCoordonnees.selectedProperty().addListener((observable, oldValue, newValue) -> {
            mainController.changerVisibiliteCoordonnees(newValue);
        });

        lvModeAffichage.getSelectionModel().selectedItemProperty().addListener((observable, oldMode, newMode) -> {
            if (newMode != null) {
                if (newMode.equals("Cubique")) {
                    mainController.passerAffichageEnCubique();
                } else if (newMode.equals("2D")) {
                    mainController.passerAffichageEn2D();
                }
            }
        });
        
        mainController.changerVisibiliteCoordonnees(cbAfficherCoordonnees.isSelected());
    }

    /**
     * Indique si le mode édition est activé.
     *
     * @return {@code true} si le mode édition est sélectionné, {@code false} sinon
     */
    public boolean getEdition() {
        return cbModeEdition.isSelected();
    }

    /**
     * Retourne la propriété observable liée à l'activation du mode édition.
     *
     * @return la propriété sélectionnée de la case à cocher d'édition
     */
    public ObservableValue<Boolean> editionProperty() {
        return cbModeEdition.selectedProperty();
    }   

    /**
     * Retourne l'équipe sélectionnée dans les boutons radio.
     *
     * @return {@link Team#BLACK} si le noir est sélectionné, {@link Team#WHITE} sinon
     */
    public Team getEquipeSelectionnee() {
        if (rbNoir.isSelected()) {
            return Team.BLACK;
        }
        return Team.WHITE;
    }

    /**
     * Indique si le bouton radio "Anneau" est sélectionné.
     *
     * @return {@code true} si l'anneau est sélectionné, {@code false} pour le pion
     */
    public boolean isAnneauSelectionne() {
        return rbAnneau.isSelected();
    }

    /**
     * Initialise le contrôleur du panneau de jeu.
     * <p>
     * Désactive la zone d'édition lorsque le mode édition est désactivé,
     * définit les couleurs par défaut et remplit la liste des modes
     * d'affichage des coordonnées.
     * </p>
     */
    @FXML
    public void initialize() {
        zoneEdition.disableProperty().bind(cbModeEdition.selectedProperty().not()); // pour désactiver la zone complète en fct de l'état de la checkbox
        
        cpCaseType1.setValue(Color.GREY);
        cpCaseType2.setValue(Color.DARKGREY);
        cpCaseType3.setValue(Color.LIGHTGREY);

        lvModeAffichage.getItems().addAll("Cubique", "2D");
        lvModeAffichage.getSelectionModel().select(1); 
    }

}