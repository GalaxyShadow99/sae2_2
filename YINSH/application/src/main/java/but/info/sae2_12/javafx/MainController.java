package but.info.sae2_12.javafx;

import but.info.sae2_12.model.Model;
import but.info.sae2_12.model.Team;
import javafx.beans.binding.Bindings;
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

public class MainController implements Initializable {

    @FXML
    private ControllerBas controllerBas;
    @FXML
    private MenuController controllerMenu;
    @FXML
    private ControllerIA controllerIA;
    @FXML
    private ControllerJeu controllerJeu;
    @FXML
    private ControllerCentre controllerCentre;

    private BooleanProperty winner = new SimpleBooleanProperty(false);
    private Model model;

    private InteractionMode interactionMode;
    
    private final DoubleProperty epaisseurBordures = new SimpleDoubleProperty(1.0);

    private final BooleanProperty afficherCoordonnees = new SimpleBooleanProperty(false);
    private final ObjectProperty<String> modeAffichage = new SimpleObjectProperty<>("Cubique");

    private final ObjectProperty<Color> couleurType1 = new SimpleObjectProperty<>();
    private final ObjectProperty<Color> couleurType2 = new SimpleObjectProperty<>();
    private final ObjectProperty<Color> couleurType3 = new SimpleObjectProperty<>();

    public ObjectProperty<Color> couleurType1Property() { return couleurType1; }
    public ObjectProperty<Color> couleurType2Property() { return couleurType2; }
    public ObjectProperty<Color> couleurType3Property() { return couleurType3; }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        controllerBas.setMainController(this);
        controllerCentre.setMainController(this);
        controllerIA.setMainController(this);
        controllerJeu.setMainController(this);
        controllerMenu.setMainController(this);

        winner.bind(model.getWinner());
        winner.addListener((observable, oldValue, newValue) -> {
            if (newValue) {
                winnerPopUp(newValue);
            }
        });

        Bindings.createObjectBinding(() -> changeModeInteraction(),interactionMode);
    }

    private Object changeModeInteraction() {
        if(controllerJeu.getEdition()){
            interactionMode = new EditionMode();
            controllerBas.changeLabelMode("Edition");
        }else if(!model.getPawnsLines().isEmpty()){
            interactionMode = new RemoveLineMode();
            controllerBas.changeLabelMode("Retirer ligne");
        }else {
            interactionMode = new NormalMode();
            controllerBas.changeLabelMode("Normal");
        }
        return null;
    }

    public boolean winnerPopUp(Boolean winner){
        if(winner){
            Alert winnerPopUp = new Alert(Alert.AlertType.INFORMATION,"Winner", ButtonType.OK);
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

    public Model getModel(){
        return model;
    }

    public void changerVisibiliteCoordonnees(boolean visible) {
        this.afficherCoordonnees.set(visible);
    }

    public void passerAffichageEnCubique() {
        this.modeAffichage.set("Cubique");
    }

    public void passerAffichageEn2D() {
        this.modeAffichage.set("2D");
    }

    public InteractionMode getInteractionMode() {
		return this.interactionMode;
	}

    public DoubleProperty epaisseurBorduresProperty() {
        return this.epaisseurBordures;
    }

    public BooleanProperty afficherCoordonneesProperty() {
    	return afficherCoordonnees;
	}

    public ObjectProperty<String> modeAffichageProperty() {
    	return modeAffichage;
    }

}
