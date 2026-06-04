package but.info.sae2_12.javafx;

import javafx.beans.InvalidationListener;
import javafx.beans.Observable;
import javafx.beans.property.ObjectPropertyBase;
import javafx.beans.property.Property;
import javafx.scene.input.MouseEvent;

import java.util.ArrayList;
import java.util.List;

/**
 * Permet de gérer tout ce qui va être événement divers et variésé
 */
public abstract class InteractionMode implements Observable {

    private final List<InvalidationListener> listeners = new ArrayList<>();

    /**
     * Gère le clic sur les cases du jeu
     *
     * @param event     l'événement du clic
     * @param hexSquare la case hexagonale cliquée
     */
    public abstract void handleClick(MouseEvent event, HexSquare hexSquare);

    /**
     * Quand la souris va sur une case
     *
     * @param event     l'événement de superposition de la souris avec la case
     * @param hexSquare la case hexagonale survolée
     */
    public abstract void entered(MouseEvent event, HexSquare hexSquare);

    /**
     * Quand la souris ne va plus sur la case d'avant
     *
     * @param event     l'événement de non superposition de la souris avec la case
     * @param hexSquare la case hexagonale quittée
     */
    public abstract void exited(MouseEvent event, HexSquare hexSquare);

    /**
     * Ajoute un listener d'invalidation.
     *
     * @param listener à ajouter
     */
    @Override
    public void addListener(InvalidationListener listener) {
        listeners.add(listener);
    }

    /**
     * Supprime un listener d'invalidation.
     *
     * @param listener à supprimer
     */
    @Override
    public void removeListener(InvalidationListener listener) {
        listeners.remove(listener);
    }

    /**
     * Notifie l'ensemble des listener d'invalidation.
     */
    protected void notifyListeners() {
        for (InvalidationListener l : listeners) {
            l.invalidated(this);
        }
    }
}