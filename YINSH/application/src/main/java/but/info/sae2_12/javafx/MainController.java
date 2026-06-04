package but.info.sae2_12.javafx;

import but.info.sae2_12.model.Model;
import but.info.sae2_12.model.Team;
import but.info.sae2_12.model.factory.FactoryDoubled;
import but.info.sae2_12.model.state.IState;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.fxml.Initializable;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.paint.Color;
import java.net.URL;
import java.util.ResourceBundle;

/**
 * Controller des Controller
 * Gère tout, c'est aussi simple XD
 */
public class MainController implements Initializable {

    @FXML public ControllerBas BasController;
    @FXML public MenuController MenuController;
    @FXML public ControllerIA AiController;
    @FXML public ControllerJeu JeuController;
    @FXML public ControllerCentre CentreController;

    private BooleanProperty winner = new SimpleBooleanProperty(false);
    private Model model;

    private InteractionMode interactionMode;

    private final DoubleProperty epaisseurBordures = new SimpleDoubleProperty(1.0);
    private final BooleanProperty afficherCoordonnees = new SimpleBooleanProperty(false);
    private final ObjectProperty<String> modeAffichage = new SimpleObjectProperty<>("Cubique");

    private final ObjectProperty<Color> couleurType1 = new SimpleObjectProperty<>();
    private final ObjectProperty<Color> couleurType2 = new SimpleObjectProperty<>();
    private final ObjectProperty<Color> couleurType3 = new SimpleObjectProperty<>();

    /**
     * Renvoi la couleur en type 1
     *
     * @return la COULEUR en 1
     */
    public ObjectProperty<Color> couleurType1Property() { return couleurType1; }
    /**
     * Renvoi la couleur en type 2 (j'espère que c'est pas le diabète)
     *
     * @return la COULEUR en 2
     */
    public ObjectProperty<Color> couleurType2Property() { return couleurType2; }
    /**
     * Renvoi la couleur en type 3 (bon... C'est le diabète)
     *
     * @return la COULEUR en 3
     */
    public ObjectProperty<Color> couleurType3Property() { return couleurType3; }

    /**
     * Initialisation DU Controller des Controller
     *
     * @param url l'emplacement utilisé pour les chemins relatifs
     * @param resourceBundle les ressources
     */
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        FactoryDoubled f = new FactoryDoubled();
        IState etatInitial = f.doubleLineStateTest();
        this.model = new Model(etatInitial);

        BasController.setMainController(this);
        CentreController.setMainController(this);
        AiController.setMainController(this);
        JeuController.setMainController(this);
        MenuController.setMainController(this);

        winner.bind(model.getWinner());
        winner.addListener((observable, oldValue, newValue) -> {
            if (newValue) {
                winnerPopUp(true);
            }
        });
        
        model.currentStateProperty().addListener((obs, oldState, newState) -> changeModeInteraction());
        JeuController.editionProperty().addListener((obs, oldVal, newVal) -> changeModeInteraction());
        
        changeModeInteraction();
    }


    /**
     * Bascule le mode d'interaction en fonction de l'état du jeu et de la sélection du joueur
     *
     * @return  null, pourquoi faire un return dans la Javadoc à ce point ?
     */
    private Object changeModeInteraction() {
        if(JeuController.getEdition()){
            interactionMode = new EditionMode();	
            BasController.changeLabelMode("Edition");
        }else if(!model.getPawnsLines().isEmpty()){
            interactionMode = new RemoveLineMode();
            BasController.changeLabelMode("Retirer ligne");
        }else {
            interactionMode = new NormalMode(this);
            BasController.changeLabelMode("Normal");
        }
        return null;
    }

    /**
     * Affiche une Pop up de victoire si un winner est détecté.
     *
     * @param winner true si un gagnant doit être annoncé
     * @return false après affichage
     */
    public boolean winnerPopUp(Boolean winner) {
        if (winner) {
            Alert winnerPopUp = new Alert(Alert.AlertType.INFORMATION, "Winner", ButtonType.OK);
            winnerPopUp.setTitle("Gagnant de la partie");
            if (model.getCurrentState().winner() == Team.BLACK) {
                winnerPopUp.setContentText("Victoire de BLACK");
            } else {
                winnerPopUp.setContentText("Victoire de Blanc");
            }
            winnerPopUp.showAndWait();
        }
        return false;
    }

    /**
     * Renvoi le jeu
     *
     * @return le jeu
     */
    public Model getModel() {
        return model;
    }

    /**
     * Modifie la visibilité des coordonnées sur les cases.
     *
     * @param visible true pour afficher les coordonnées, false sinon
     */
    public void changerVisibiliteCoordonnees(boolean visible) {
        this.afficherCoordonnees.set(visible);
    }

    /**
     * Passe l'affichage des coordonnées en mode cubique.
     */
    public void passerAffichageEnCubique() {
        this.modeAffichage.set("Cubique");
    }

    /**
     * Passe l'affichage des coordonnées en mode 2D.
     */
    public void passerAffichageEn2D() {
        this.modeAffichage.set("2D");
    }

    /**
     * Renvoi l'intéraction actuel des choses
     *
     * @return le mode d'interaction courant
     */
    public InteractionMode getInteractionMode() {
        return this.interactionMode;
    }

    /**
     * Renvoi l'épaisseur des bordures
     *
     * @return l'épaisseur des bordures
     */
    public DoubleProperty epaisseurBorduresProperty() {
        return this.epaisseurBordures;
    }

    /**
     * Renvoi la visibilité des coordonnées.
     *
     * @return la visibilité des coordonnées
     */
    public BooleanProperty afficherCoordonneesProperty() {
        return afficherCoordonnees;
    }

    /**
     * Renvoi du mode d'affichage des coordonnées.
     *
     * @return le mode d'affichage
     */
    public ObjectProperty<String> modeAffichageProperty() {
        return modeAffichage;
    }

    /**
     * Permet d'update la barre de progression de la Domination Humain Machine (DHM), oui, encore
     */
    public void updateProgressBar() {
        AiController.updateProgressBar(model.getCurrentState());
    }
}