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
 * <p>
 * Gère la sélection et le déplacement des anneaux : un clic sur un anneau
 * du joueur courant affiche les déplacements possibles, un clic sur une
 * destination valide déplace l'anneau.
 * </p>
 */
public class NormalMode extends InteractionMode {

    /** Contrôleur principal de l'application. */
    private MainController mainController;
    
    /** Coordonnée de l'anneau actuellement sélectionné (null si aucun). */
    private Coordinate anneauSelectionne = null;
    /** Case hexagonale actuellement sélectionnée (null si aucune). */
    private HexSquare caseSelectionnee = null;
    /** Ensemble des coordonnées de déplacement possibles pour l'anneau sélectionné. */
    private Set<Coordinate> deplacementsPossibles = null;

    /**
     * Constructeur du mode de jeu normal.
     *
     * @param mainController le contrôleur principal de l'application
     */
    public NormalMode(MainController mainController) {
        this.mainController = mainController;
    }

    /**
     * Gère un clic de souris sur une case hexagonale.
     * <ul>
     *   <li>Si aucun anneau n'est sélectionné et que la case contient un anneau
     *       du joueur courant, celui-ci est sélectionné et les déplacements
     *       possibles sont affichés.</li>
     *   <li>Si un anneau est sélectionné et que la case cliquée est une
     *       destination valide, l'anneau y est déplacé.</li>
     *   <li>Si la case cliquée est l'anneau déjà sélectionné ou une case
     *       invalide, la sélection est annulée.</li>
     * </ul>
     *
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
     *
     * @param event     l'événement de souris associé à l'entrée
     * @param hexSquare la case hexagonale survolée
     */
    @Override
    public void entered(MouseEvent event, HexSquare hexSquare) {
        hexSquare.setOpacity(0.6);
    }

    /**
     * Rétablit l'opacité normale de la case lorsque la souris la quitte.
     *
     * @param event     l'événement de souris associé à la sortie
     * @param hexSquare la case hexagonale quittée
     */
    @Override
    public void exited(MouseEvent event, HexSquare hexSquare) {
        hexSquare.setOpacity(1.0);
    }
}