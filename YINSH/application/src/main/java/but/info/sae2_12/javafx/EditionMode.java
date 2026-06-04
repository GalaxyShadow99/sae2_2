package but.info.sae2_12.javafx;

import javafx.beans.InvalidationListener;
import javafx.scene.input.MouseEvent;

/**
 * Mode d'interaction pour l'édition du plateau (squelette).
 * <p>
 * Destiné à permettre le placement et le retrait manuels des pions
 * et des anneaux sur le plateau, en dehors du déroulement normal
 * d'une partie.
 * </p>
 */
public class EditionMode extends InteractionMode{

    /**
     * Gère un clic de souris en mode édition (non implémenté).
     *
     * @param event     l'événement de souris associé au clic
     * @param hexSquare la case hexagonale cliquée
     */
    @Override
    public void handleClick(MouseEvent event, HexSquare hexSquare) {

    }

    /**
     * Action déclenchée lors de l'entrée de la souris en mode édition
     * (non implémenté).
     *
     * @param event     l'événement de souris associé à l'entrée
     * @param hexSquare la case hexagonale survolée
     */
    @Override
    public void entered(MouseEvent event, HexSquare hexSquare) {

    }

    /**
     * Action déclenchée lors de la sortie de la souris en mode édition
     * (non implémenté).
     *
     * @param event     l'événement de souris associé à la sortie
     * @param hexSquare la case hexagonale quittée
     */
    @Override
    public void exited(MouseEvent event, HexSquare hexSquare) {

    }

}
