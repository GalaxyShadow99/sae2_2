package but.info.sae2_12.javafx;

import coordinates.Coordinate;
import coordinates.Point;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Shape;
/**
 * Permet de simplement afficher le plateau de jeu
 */
public class HexSquare extends Polygon {

    private static final double LARGEUR = 60.0;
    private static final double HAUTEUR = 60.0;

    private Color couleurDeBase; 
    private Coordinate coor;
    private Shape forme; // représente Pawn, Ring, ou Circle
    private Label label;
    private MainController mainController;
    /**
     * Permet de faire un Hexagone     
     * @param coor            la coordonnée de la case sur le plateau
     * @param couleurInitiale la couleur initiale
     * @param mainController  le Controller Main
     */
    public HexSquare(Coordinate coor, Color couleurInitiale, MainController mainController) {
        this.coor = coor;
        this.couleurDeBase = couleurInitiale;
        this.mainController = mainController;

        this.setFill(couleurDeBase);
        this.setStroke(Color.BLACK);
        this.strokeWidthProperty().bind(mainController.epaisseurBorduresProperty());

        Point centre = coor.to2DCoordinate();
        
        double espacementX = LARGEUR / 2.0; 
        double espacementY = HAUTEUR * 0.75; 

        double offsetX = 70.0;
        double offsetY = 100.0;

        double centerX = (centre.x() * espacementX) + offsetX;
        double centerY = (centre.y() * espacementY) + offsetY;
        
        this.getPoints().addAll(
            centerX - LARGEUR / 2, centerY - HAUTEUR / 4, // haut gauche
            centerX,               centerY - HAUTEUR / 2, // haut
            centerX + LARGEUR / 2, centerY - HAUTEUR / 4, // haut droite
            centerX + LARGEUR / 2, centerY + HAUTEUR / 4, // bas droite
            centerX,               centerY + HAUTEUR / 2, // bas
            centerX - LARGEUR / 2, centerY + HAUTEUR / 4  // bas gauche
        );

        this.label = new Label(coor.toString());
        this.label.setStyle("-fx-font-weight: bold; -fx-text-fill: black;"); // en gras
        
        mainController.modeAffichageProperty().addListener((obs, oldMode, newMode) -> {
            if ("Cubique".equals(newMode)) {
                this.label.setText(this.coor.toString()); 
            } else {
                this.label.setText(this.coor.to2DCoordinate().toString());
            }
        });        

        this.label.setLayoutX(centerX); 
        this.label.setLayoutY(centerY);
        // positionner dynamiquement le p'tit Label
        this.label.translateXProperty().bind(this.label.widthProperty().divide(2));
        this.label.translateYProperty().bind(this.label.heightProperty().divide(2));

        this.label.visibleProperty().bind(mainController.afficherCoordonneesProperty());        
        configurerEvenements();
    }
    
    /**
     * Permet de gérer les intéractions possibles
     */
    private void configurerEvenements() {
        this.setOnMouseClicked(event -> {
            InteractionMode modeActuel = mainController.getInteractionMode();
            if (modeActuel != null) {
                modeActuel.handleClick(event, this);
            }
        });

        this.setOnMouseEntered(event -> {
            this.setFill(couleurDeBase.brighter());
            
            InteractionMode modeActuel = mainController.getInteractionMode();
            if (modeActuel != null) {
                modeActuel.entered(event, this);
            }
        });

        this.setOnMouseExited(event -> {
            this.setFill(couleurDeBase);
            
            InteractionMode modeActuel = mainController.getInteractionMode();
            if (modeActuel != null) {
                modeActuel.exited(event, this);
            }
        });
    }
    /**
     * Permet de savoir il y a quelle case ici
     * @return la coordonnée de la case
     */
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
    public MainController getMainController() {
        return mainController;
    }
    /**
     * Modifie et update la couleur de la case
     * @param nouvelleCouleur la nouvelle couleur
     */
    public void setCouleurDeBase(Color nouvelleCouleur) {
        this.couleurDeBase = nouvelleCouleur;
        this.setFill(nouvelleCouleur);
    }
    public Color getCouleurDeBase() {
        return couleurDeBase;
    }
}