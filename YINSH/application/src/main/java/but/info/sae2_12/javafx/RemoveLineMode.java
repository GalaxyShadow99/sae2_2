package but.info.sae2_12.javafx;

import javafx.beans.InvalidationListener;
import javafx.scene.input.MouseEvent;

/**
 * Mode d'interaction pour le retrait d'une ligne de pions (squelette).
 * <p>
 * Destiné à permettre au joueur de sélectionner une ligne de pions
 * à retirer du plateau après avoir marqué des points.
 * </p>
 */
public class RemoveLineMode extends InteractionMode{
    /**
     * Gère un clic de souris en mode retrait de ligne (non implémenté).
     *
     * @param event     l'événement de souris associé au clic
     * @param hexSquare la case hexagonale cliquée
     */
    @Override
    public void handleClick(MouseEvent event, HexSquare hexSquare) {

    }

    /**
     * Action déclenchée lors de l'entrée de la souris en mode retrait
     * de ligne (non implémenté).
     *
     * @param event     l'événement de souris associé à l'entrée
     * @param hexSquare la case hexagonale survolée
     */
    @Override
    public void entered(MouseEvent event, HexSquare hexSquare) {

    }

    /**
     * Action déclenchée lors de la sortie de la souris en mode retrait
     * de ligne (non implémenté).
     *
     * @param event     l'événement de souris associé à la sortie
     * @param hexSquare la case hexagonale quittée
     */
    @Override
    public void exited(MouseEvent event, HexSquare hexSquare) {

    }
}
