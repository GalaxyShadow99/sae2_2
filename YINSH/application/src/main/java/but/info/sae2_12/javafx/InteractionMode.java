package but.info.sae2_12.javafx;

import javafx.beans.InvalidationListener;
import javafx.beans.Observable;
import javafx.beans.property.ObjectPropertyBase;
import javafx.beans.property.Property;
import javafx.scene.input.MouseEvent;

import java.util.ArrayList;
import java.util.List;

/**
 * Mode d'interaction abstrait définissant les gestionnaires d'événements
 * de souris pour les cases hexagonales du plateau.
 * <p>
 * Les sous-classes implémentent le comportement spécifique au clic,
 * à l'entrée et à la sortie de la souris en fonction de la phase
 * courante du jeu (jeu normal, édition, retrait de ligne).
 * </p>
 */
public abstract class InteractionMode implements Observable {

    private final List<InvalidationListener> listeners = new ArrayList<>();

    /**
     * Gère un clic de souris sur une case hexagonale.
     *
     * @param event     l'événement de souris associé au clic
     * @param hexSquare la case hexagonale cliquée
     */
    public abstract void handleClick(MouseEvent event, HexSquare hexSquare);

    /**
     * Action déclenchée lorsque la souris entre dans une case hexagonale.
     *
     * @param event     l'événement de souris associé à l'entrée
     * @param hexSquare la case hexagonale survolée
     */
    public abstract void entered(MouseEvent event, HexSquare hexSquare);

    /**
     * Action déclenchée lorsque la souris sort d'une case hexagonale.
     *
     * @param event     l'événement de souris associé à la sortie
     * @param hexSquare la case hexagonale quittée
     */
    public abstract void exited(MouseEvent event, HexSquare hexSquare);

    /**
     * Ajoute un écouteur d'invalidation à ce mode.
     *
     * @param listener l'écouteur à ajouter
     */
    @Override
    public void addListener(InvalidationListener listener) {
        listeners.add(listener);
    }

    /**
     * Supprime un écouteur d'invalidation de ce mode.
     *
     * @param listener l'écouteur à supprimer
     */
    @Override
    public void removeListener(InvalidationListener listener) {
        listeners.remove(listener);
    }

    /**
     * Notifie l'ensemble des écouteurs que ce mode a été invalidé.
     */
    protected void notifyListeners() {
        for (InvalidationListener l : listeners) {
            l.invalidated(this);
        }
    }
}