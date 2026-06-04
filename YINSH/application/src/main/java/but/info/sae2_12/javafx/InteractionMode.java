package but.info.sae2_12.javafx;

import javafx.scene.input.MouseEvent;

public abstract class InteractionMode {

    protected MainController mainController;

    public InteractionMode(MainController mainController) {
        this.mainController = mainController;
    }

    public abstract void handleClick(MouseEvent event, HexSquare hexSquare);

    public abstract void entered(MouseEvent event, HexSquare hexSquare);

    public abstract void exited(MouseEvent event, HexSquare hexSquare);
}