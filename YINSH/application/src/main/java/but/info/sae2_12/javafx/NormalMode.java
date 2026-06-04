package but.info.sae2_12.javafx;

import but.info.sae2_12.model.Model;
import but.info.sae2_12.model.Team;
import but.info.sae2_12.model.tokens.Ring;
import coordinates.Coordinate;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

import java.util.Set;

/**
 * Mode d'interaction pour le jeu normal.
 */
public class NormalMode extends InteractionMode {

    private MainController mainController;
    private Coordinate anneauSelectionne = null;
    private HexSquare caseSelectionnee = null;
    private Set<Coordinate> deplacementsPossibles = null;

    /**
     * Constructeur du mode de jeu normal.
     * @param mainController le contrôleur principal de l'application
     */
    public NormalMode(MainController mainController) {
        this.mainController = mainController;
    }

    /**
     * Gère un clic de souris sur une case hexagonale.
     * @param event     l'événement de souris associé au clic
     * @param hexSquare la case hexagonale cliquée
     */
    @Override
    public void handleClick(MouseEvent event, HexSquare hexSquare) {
        Model model = mainController.getModel();
        Coordinate clicCoord = hexSquare.getCoordinate();
        Team joueurCourant = model.getTurn();

        if (anneauSelectionne == null) {
            var token = model.getTokenAt(clicCoord);
            
            if (token instanceof Ring && token.getTeam() == joueurCourant) {
                anneauSelectionne = clicCoord;
                deplacementsPossibles = model.movesFrom(clicCoord);
                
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
                    System.err.println("Mouvement invalide : " + e.getMessage());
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
        }
    }

    /**
     * Annule la sélection en cours : réinitialise le style de la case,
     * efface l'anneau sélectionné et les déplacements possibles.
     */
    private void annulerSelection() {
        if (caseSelectionnee != null) {
            caseSelectionnee.setStroke(Color.BLACK);
            caseSelectionnee.setStrokeWidth(mainController.epaisseurBorduresProperty().get());
        }
        anneauSelectionne = null;
        caseSelectionnee = null;
        deplacementsPossibles = null;
    }

    /**
     * Réduit l'opacité de la case survolée pour un effet visuel.
     * @param event     l'événement de souris associé à l'entrée
     * @param hexSquare la case hexagonale survolée
     */
    @Override
    public void entered(MouseEvent event, HexSquare hexSquare) {
        hexSquare.setOpacity(0.6);
    }

    /**
     * Rétablit l'opacité normale de la case lorsque la souris la quitte.
     * @param event     l'événement de souris associé à la sortie
     * @param hexSquare la case hexagonale quittée
     */
    @Override
    public void exited(MouseEvent event, HexSquare hexSquare) {
        hexSquare.setOpacity(1.0);
    }
}