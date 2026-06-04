package but.info.sae2_12.javafx;

import but.info.sae2_12.model.Team;
import but.info.sae2_12.model.tokens.Pawn;
import but.info.sae2_12.model.tokens.Ring;
import but.info.sae2_12.model.tokens.Token;
import coordinates.Coordinate;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
/**
 * Permet d'éditer le plateau de toutes les façons possibles et imaginables (mais surtout faisables)
 * https://bit.ly/4atUQWZ
 */
public class EditionMode extends InteractionMode {

    private MainController mainController;

    public EditionMode(MainController mainController) {
        this.mainController = mainController;
    }

    @Override
    public void handleClick(MouseEvent event, HexSquare hexSquare) {
        Coordinate coor = hexSquare.getCoordinate();
        Token token = mainController.getModel().getTokenAt(coor);

        if (event.getButton() == MouseButton.SECONDARY) {
            if (token != null) {
                mainController.getModel().removeToken(coor);
            }
        } else {
            Team equipe = mainController.JeuController.getEquipeSelectionnee();
            Class<?> classe;
            if (mainController.JeuController.isAnneauSelectionne()) {
                classe = Ring.class;
            } else {
                classe = Pawn.class;
            }
            mainController.getModel().toggleToken(coor, classe, equipe);
        }
    }

    @Override
    public void entered(MouseEvent event, HexSquare hexSquare) {

    }

    @Override
    public void exited(MouseEvent event, HexSquare hexSquare) {

    }
}