package but.info.sae2_12.javafx;

import coordinates.Coordinate;
import coordinates.Point;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Shape;

public class HexSquare extends Polygon {

    private static final double LARGEUR = 60.0;
    private static final double HAUTEUR = 60.0;

    private Color couleurDeBase; 
    private Coordinate coor;
    private Shape forme; // represetne Pawn, Ring, ou Circle
    private Label label;
    private MainController mainController;

    public HexSquare(Coordinate coor, Color couleurInitiale, MainController mainController) {
        this.coor = coor;
        this.couleurDeBase = couleurInitiale;
        this.mainController = mainController;

        this.setFill(couleurDeBase);

        Point centre = coor.to2DCoordinate();
        double centerX = centre.x();
        double centerY = centre.y();

        this.getPoints().addAll(
            centerX - LARGEUR / 2, centerY - HAUTEUR / 4, // haut gauche
            centerX,               centerY - HAUTEUR / 2, // haut
            centerX + LARGEUR / 2, centerY - HAUTEUR / 4, // haut droite
            centerX + LARGEUR / 2, centerY + HAUTEUR / 4, // bas droite
            centerX,               centerY + HAUTEUR / 2, // bas
            centerX - LARGEUR / 2, centerY + HAUTEUR / 4  // bas gauche
        );

        this.label = new Label(coor.toString());

        configurerEvenements();
    }

    private void configurerEvenements() {
        this.setOnMouseClicked(event -> {
            InteractionMode modeActuel = mainController.interactionModeProperty().get();
            if (modeActuel != null) {
                modeActuel.handleClick(event, this);
            }
        });

        this.setOnMouseEntered(event -> {
            this.setFill(couleurDeBase.brighter());
            
            InteractionMode modeActuel = mainController.interactionModeProperty().get();
            if (modeActuel != null) {
                modeActuel.entered(event, this);
            }
        });

        this.setOnMouseExited(event -> {
            this.setFill(couleurDeBase);
            
            InteractionMode modeActuel = mainController.interactionModeProperty().get();
            if (modeActuel != null) {
                modeActuel.exited(event, this);
            }
        });
    }

   public Coordinate getCoordinate() {
        return this.coor;
    }

    public Label getLabel() {
        return this.label;
    }

    public Shape getForme() {
        return this.forme;
    }

    public void setForme(Shape nouvelleForme) {
        this.forme = nouvelleForme;
    }

    public void setCouleurDeBase(Color nouvelleCouleur) {
        this.couleurDeBase = nouvelleCouleur;
        this.setFill(nouvelleCouleur);
    }
}