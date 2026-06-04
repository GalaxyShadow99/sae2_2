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

    public abstract void handleClick(MouseEvent event, HexSquare hexSquare);

    public abstract void entered(MouseEvent event, HexSquare hexSquare);

    public abstract void exited(MouseEvent event, HexSquare hexSquare);

    @Override
    public void addListener(InvalidationListener listener) {
        listeners.add(listener);
    }

    @Override
    public void removeListener(InvalidationListener listener) {
        listeners.remove(listener);
    }

    protected void notifyListeners() {
        for (InvalidationListener l : listeners) {
            l.invalidated(this);
        }
    }
}