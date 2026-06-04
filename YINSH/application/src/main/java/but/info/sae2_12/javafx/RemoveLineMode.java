package but.info.sae2_12.javafx;
// Déclaration du package

import but.info.sae2_12.model.Team;
import but.info.sae2_12.model.tokens.Ring;
import but.info.sae2_12.model.tokens.Token;
import coordinates.Coordinate;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import java.util.Set;
/**
 * Mode d'interaction pour le retrait d'une ligne de pions (squelette).
 * Destiné à permettre au joueur de sélectionner une ligne de pions
 * à retirer du plateau après avoir marqué des points.
 */
public class RemoveLineMode extends InteractionMode {

    private MainController mainController;

    private Set<Coordinate> ligneSelectionnee = null;

    public RemoveLineMode(MainController mainController) {
        this.mainController = mainController;
    }

    @Override
    public void handleClick(MouseEvent event, HexSquare hexSquare) {
        Coordinate coor = hexSquare.getCoordinate();

        if (ligneSelectionnee == null) {

            for (Set<Coordinate> ligne : mainController.getModel().getPawnsLines()) {

                if (ligne.contains(coor)) {

                    ligneSelectionnee = ligne;

                    for (Coordinate c : ligneSelectionnee) {
                        HexSquare hex = mainController.CentreController.getHexSquare(c);
                        if (hex != null) {
                            hex.setCouleurDeBase(Color.YELLOW);
                        }
                    }
                    break;
                }
            }

        } else {

            Token token = mainController.getModel().getTokenAt(coor);

            if (token instanceof Ring) {

                Coordinate premierPion = ligneSelectionnee.iterator().next();
                Team couleurLigne = mainController.getModel().getTokenAt(premierPion).getTeam();

                if (token.getTeam() == couleurLigne) {

                    for (Coordinate c : ligneSelectionnee) {
                        HexSquare hex = mainController.CentreController.getHexSquare(c);
                        if (hex != null) {
                            hex.setCouleurDeBase(hex.getCouleurDeBase() == Color.YELLOW ? Color.GRAY : hex.getCouleurDeBase());
                        }
                    }

                    mainController.getModel().removeLine(ligneSelectionnee, coor);

                    ligneSelectionnee = null;
                }
            }
        }
    }

    @Override
    public void entered(MouseEvent event, HexSquare hexSquare) {
        if (ligneSelectionnee == null) {

            Coordinate coor = hexSquare.getCoordinate();
            for (Set<Coordinate> ligne : mainController.getModel().getPawnsLines()) {
                if (ligne.contains(coor)) {


                    for (Coordinate c : ligne) {
                        HexSquare hex = mainController.CentreController.getHexSquare(c);
                        if (hex != null) {
                            hex.setFill(Color.YELLOW);
                        }
                    }
                    break;
                }
            }
        }
    }

    @Override
    public void exited(MouseEvent event, HexSquare hexSquare) {
        if (ligneSelectionnee == null) {

            Coordinate coor = hexSquare.getCoordinate();
            for (Set<Coordinate> ligne : mainController.getModel().getPawnsLines()) {
                if (ligne.contains(coor)) {

                    for (Coordinate c : ligne) {
                        HexSquare hex = mainController.CentreController.getHexSquare(c);
                        if (hex != null) {
                            hex.setFill(hex.getCouleurDeBase());
                        }
                    }
                }
            }
        }
    }
}