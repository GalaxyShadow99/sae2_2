package but.info.sae2_12.javafx;
import but.info.sae2_12.AI.MiniMax;
import but.info.sae2_12.AI.MinimaxAI;
import but.info.sae2_12.model.actions.Action;
import but.info.sae2_12.model.state.IState;
import coordinates.Coordinate;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

import java.util.HashMap;
import java.util.Map;

public class ControllerCentre {
    @FXML
    private Pane terrain;
    private MainController mainController;
    private Map<Coordinate, HexSquare> hexSquares = new HashMap<>();
    private static final Color COULEUR_1 = Color.GRAY;
    private static final Color COULEUR_2 = Color.DARKGRAY;
    private static final Color COULEUR_3 = Color.LIGHTGRAY;
    public void setMainController(MainController mainController){

        this.mainController=mainController;
        creerTerrain();
    }

    private void creerTerrain(){
        Map<Coordinate, ?> plateau = mainController.getModel().getBoard();

        int i=0;
        for (Coordinate coor : plateau.keySet()){
            Color couleur;
            if (i % 3 == 0) {
                couleur = COULEUR_1;
            } else if (i % 3 == 1) {
                couleur = COULEUR_2;
            } else {
                couleur = COULEUR_3;
            }
            i++;

            HexSquare hex = new HexSquare(coor, couleur, mainController);

            hexSquares.put(coor, hex);

            terrain.getChildren().add(hex);

            Label label = hex.getLabel();
            label.setLayoutX(hex.getPoints().get(0));
            label.setLayoutY(hex.getPoints().get(1));
            terrain.getChildren().add(label);
        }
    }

    public HexSquare getHexSquare(Coordinate coor) {
        return hexSquares.get(coor);
    }

}

