package but.info.sae2_12.javafx;

import but.info.sae2_12.model.Model;
import but.info.sae2_12.model.Team;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;

import java.net.URL;
import java.util.ResourceBundle;

public class MainController implements Initializable {

    private InteractionMode interactionMode;

    private BooleanProperty winner = new SimpleBooleanProperty(false);

    private Model model;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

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
