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
 * Controller de la partie droite du jeu, permet de changer les couleurs et tout ce qui est marqué quand tu lances
 * l'appli, je vais pas non plus tout décrire sachant que les noms sont explicites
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

    private MainController mainController;
    
    /**
     * Permet de relier ce Controller avec le Controller des Controllers
     *
     * @param mainController le Controller principal du jeu
     */
    public void setMainController(MainController mainController) {
        this.mainController = mainController;
        configurerActionsBoutons();
        configurerActionsCouleurs();
        configurerActionsCoordonnees();
        configurerActionsSlider();
    }
    
    /**
     * Configure l'épaisseur des bordures des cases à l'aide d'un slider par valeur entière
     * Les valeurs sont comprises entre 1 et 5
     * oui depuis tout à l'heure je me fais chier à écrire, c'est pas une IA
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
     * Permet de gérer les boutons type Aléatoire et Tests les 4 premiers à droite même si y en a que 4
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
     * Gère la sélection des couleurs, absolument infâme  coder, merci Monsieur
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
     * Permet de gérer comment sont afficher les coordonnées
     * Pourquoi souffir ?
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


    public boolean getEdition() {
        return cbModeEdition.isSelected();
    }


    public ObservableValue<Boolean> editionProperty() {
        return cbModeEdition.selectedProperty();
    }   


    public Team getEquipeSelectionnee() {
        if (rbNoir.isSelected()) {
            return Team.BLACK;
        }
        return Team.WHITE;
    }


    public boolean isAnneauSelectionne() {
        return rbAnneau.isSelected();
    }

    /**
     * Permet d'initialiser le Controller de jeu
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