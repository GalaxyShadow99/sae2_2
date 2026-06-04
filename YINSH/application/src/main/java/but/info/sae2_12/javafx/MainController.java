package but.info.sae2_12.javafx;

import but.info.sae2_12.model.Model;
import but.info.sae2_12.model.Team;
import javafx.beans.Observable;
import javafx.beans.binding.Binding;
import javafx.beans.binding.Bindings;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

import java.net.URL;
import java.util.ResourceBundle;

public class MainController implements Initializable {

    @FXML
    private ControllerBas controllerBas;
    @FXML
    private ControllerMenu controllerMenu;
    @FXML
    private ControllerIA controllerIA;
    @FXML
    private ControllerJeu controllerJeu;
    @FXML
    private ControllerCentre controllerCentre;

    private InteractionMode interactionMode;

    private BooleanProperty winner = new SimpleBooleanProperty(false);

    private Model model;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        controllerBas.setMainController(this);
        controllerCentre.setMainController(this);
        controllerIA.setMainController(this);
        controllerJeu.setMainController(this);
        controllerMenu.setMainController(this);

        winner.bind(model.getWinner());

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
            if(model.getCurrentState().winner()== Team.BLACK){
                winnerPopUp.setContentText("Victoire de BLACK");
            }else{
                winnerPopUp.setContentText("Victoire de Blanc");
            }
        }
        return false;
    }

    public Model getModel(){
        return model;
    }
}
