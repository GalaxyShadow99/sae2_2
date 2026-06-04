package but.info.sae2_12.javafx;

import but.info.sae2_12.model.Model;
import but.info.sae2_12.model.Team;
import but.info.sae2_12.model.tokens.Ring;
import coordinates.Coordinate;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

import java.util.HashSet;
import java.util.Set;
/**
 * Mode d'interaction pour le jeu normal.
 */
public class NormalMode extends InteractionMode {


    private MainController mainController;
    
    private Coordinate anneauSelectionne = null;
    private HexSquare caseSelectionnee = null;
    private Set<Coordinate> deplacementsPossibles = null;

    public NormalMode(MainController mainController) {
        this.mainController = mainController;
    }

    @Override
    public void handleClick(MouseEvent event, HexSquare hexSquare) {
        try{
        Model model = mainController.getModel();
        Coordinate clicCoord = hexSquare.getCoordinate();
        Team joueurCourant = model.getTurn();

        if (anneauSelectionne == null) {
            var token = model.getTokenAt(clicCoord);
            
            if (token instanceof Ring && token.getTeam() == joueurCourant) {
                anneauSelectionne = clicCoord;
                deplacementsPossibles = model.movesFrom(clicCoord);
                mainController.CentreController.formMoveAvailable(deplacementsPossibles);
                caseSelectionnee = hexSquare;
                caseSelectionnee.setStroke(Color.RED);
                caseSelectionnee.setStrokeWidth(3);
            }
        } 
        else {
            if (clicCoord.equals(anneauSelectionne)) {
                annulerSelection();
            }
            else if (deplacementsPossibles != null && deplacementsPossibles.contains(clicCoord)) {
                try {
                    model.moveRing(anneauSelectionne, clicCoord);
                    annulerSelection();
                } catch (Exception e) {
                    annulerSelection();
                }
            }
            else {
                var token = model.getTokenAt(clicCoord);
                if (token instanceof Ring && token.getTeam() == joueurCourant) {
                    annulerSelection();                     
                    anneauSelectionne = clicCoord;
                    deplacementsPossibles = model.movesFrom(clicCoord);
                    caseSelectionnee = hexSquare;
                    caseSelectionnee.setStroke(Color.RED);
                    caseSelectionnee.setStrokeWidth(3);
                } else {
                    // Clic dans vide : on annule tout
                    annulerSelection(); 
                }
            }
        }}
        catch (RuntimeException e){
            Alert alert= new Alert(Alert.AlertType.INFORMATION,"pas possible", ButtonType.OK);
            alert.setContentText("Move not possible");
        }
    }

    private void annulerSelection() {
        if (caseSelectionnee != null) {
            caseSelectionnee.setStroke(Color.BLACK);
            caseSelectionnee.setStrokeWidth(mainController.epaisseurBorduresProperty().get());
        }
        anneauSelectionne = null;
        caseSelectionnee = null;
        deplacementsPossibles = null;
    }

    @Override
    public void entered(MouseEvent event, HexSquare hexSquare) {
        hexSquare.setOpacity(0.6);
    }

    @Override
    public void exited(MouseEvent event, HexSquare hexSquare) {
        hexSquare.setOpacity(1.0);
    }
}