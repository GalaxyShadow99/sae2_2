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
 * Contrôleur central de l'application.
 * <p>
 * Initialise le modèle de jeu, relie les sous-contrôleurs entre eux
 * et gère le mode d'interaction courant (normal, édition, retrait de ligne).
 * </p>
 */
public class MainController implements Initializable {

    /** Contrôleur de la barre d'état inférieure. */
    @FXML public ControllerBas BasController;
    /** Contrôleur des actions du menu. */
    @FXML public MenuController MenuController;
    /** Contrôleur du panneau IA. */
    @FXML public ControllerIA AiController;
    /** Contrôleur du panneau des paramètres de jeu. */
    @FXML public ControllerJeu JeuController;
    /** Contrôleur de la zone centrale du plateau. */
    @FXML public ControllerCentre CentreController;
    
    /** Propriété indiquant si un gagnant a été déterminé. */
    private BooleanProperty winner = new SimpleBooleanProperty(false);
    /** Modèle de jeu principal. */
    private Model model;

    /** Mode d'interaction courant (normal, édition, retrait de ligne). */
    private InteractionMode interactionMode;
    
    /** Épaisseur des bordures des cases hexagonales. */
    private final DoubleProperty epaisseurBordures = new SimpleDoubleProperty(1.0);
    /** Visibilité des coordonnées sur les cases. */
    private final BooleanProperty afficherCoordonnees = new SimpleBooleanProperty(false);
    /** Mode d'affichage des coordonnées ("Cubique" ou "2D"). */
    private final ObjectProperty<String> modeAffichage = new SimpleObjectProperty<>("Cubique");

    /** Couleur des cases de type 1. */
    private final ObjectProperty<Color> couleurType1 = new SimpleObjectProperty<>();
    /** Couleur des cases de type 2. */
    private final ObjectProperty<Color> couleurType2 = new SimpleObjectProperty<>();
    /** Couleur des cases de type 3. */
    private final ObjectProperty<Color> couleurType3 = new SimpleObjectProperty<>();

    /**
     * Retourne la propriété de couleur pour les cases de type 1.
     *
     * @return la propriété de couleur des cases de type 1
     */
    public ObjectProperty<Color> couleurType1Property() { return couleurType1; }
    /**
     * Retourne la propriété de couleur pour les cases de type 2.
     *
     * @return la propriété de couleur des cases de type 2
     */
    public ObjectProperty<Color> couleurType2Property() { return couleurType2; }
    /**
     * Retourne la propriété de couleur pour les cases de type 3.
     *
     * @return la propriété de couleur des cases de type 3
     */
    public ObjectProperty<Color> couleurType3Property() { return couleurType3; }

    /**
     * Initialise le contrôleur principal.
     * <p>
     * Crée le modèle de jeu, relie tous les sous-contrôleurs,
     * configure l'écouteur de victoire et bascule le mode d'interaction
     * en fonction de l'état du jeu.
     * </p>
     *
     * @param url            l'emplacement utilisé pour résoudre les chemins relatifs
     * @param resourceBundle les ressources localisées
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
     * Bascule le mode d'interaction en fonction de l'état du jeu
     * et de la sélection de l'utilisateur.
     * <ul>
     *   <li>Mode édition si la case à cocher est activée.</li>
     *   <li>Mode retrait de ligne si des lignes de pions sont présentes.</li>
     *   <li>Mode normal sinon.</li>
     * </ul>
     *
     * @return {@code null} (utilisé pour les écouteurs {@code ChangeListener})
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
     * Affiche une boîte de dialogue de victoire si un gagnant est détecté.
     *
     * @param winner {@code true} si un gagnant doit être annoncé
     * @return {@code false} après affichage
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
     * Retourne le modèle de jeu.
     *
     * @return le modèle de jeu
     */
    public Model getModel() {
        return model;
    }

    /**
     * Modifie la visibilité des coordonnées sur les cases.
     *
     * @param visible {@code true} pour afficher les coordonnées, {@code false} sinon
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
     * Retourne le mode d'interaction actuel.
     *
     * @return le mode d'interaction courant
     */
    public InteractionMode getInteractionMode() {
        return this.interactionMode;
    }

    /**
     * Retourne la propriété d'épaisseur des bordures.
     *
     * @return la propriété d'épaisseur des bordures
     */
    public DoubleProperty epaisseurBorduresProperty() {
        return this.epaisseurBordures;
    }

    /**
     * Retourne la propriété de visibilité des coordonnées.
     *
     * @return la propriété de visibilité des coordonnées
     */
    public BooleanProperty afficherCoordonneesProperty() {
        return afficherCoordonnees;
    }

    /**
     * Retourne la propriété du mode d'affichage des coordonnées.
     *
     * @return la propriété du mode d'affichage
     */
    public ObjectProperty<String> modeAffichageProperty() {
        return modeAffichage;
    }

    /**
     * Met à jour la barre de progression de l'IA via le contrôleur IA.
     */
    public void updateProgressBar() {
        AiController.updateProgressBar(model.getCurrentState());
    }
}