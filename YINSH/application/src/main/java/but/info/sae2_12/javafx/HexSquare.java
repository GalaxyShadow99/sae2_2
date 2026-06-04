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
    private Shape forme;
    private Label label;
    private MainController mainController;

    /**
     * Permet de faire un Hexagone là-bas, pas n'importe où
     *
     * @param coor            la coordonnée de la case sur le plateau
     * @param couleurInitiale la couleur initiale
     * @param mainController  le Controller des Controller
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
            centerX - LARGEUR / 2, centerY - HAUTEUR / 4,
            centerX,               centerY - HAUTEUR / 2,
            centerX + LARGEUR / 2, centerY - HAUTEUR / 4,
            centerX + LARGEUR / 2, centerY + HAUTEUR / 4,
            centerX,               centerY + HAUTEUR / 2,
            centerX - LARGEUR / 2, centerY + HAUTEUR / 4
        );

        this.label = new Label(coor.toString());
        this.label.setStyle("-fx-font-weight: bold; -fx-text-fill: black;");
        
        mainController.modeAffichageProperty().addListener((obs, oldMode, newMode) -> {
            if ("Cubique".equals(newMode)) {
                this.label.setText(this.coor.toString()); 
            } else {
                this.label.setText(this.coor.to2DCoordinate().toString());
            }
        });        

        this.label.setLayoutX(centerX); 
        this.label.setLayoutY(centerY);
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
     *
     * @return la coordonnée de la case
     */
    public Coordinate getCoordinate() {
        return this.coor;
    }

    /**
     * Renvoi le libellé d'une case précise, pas une autre
     *
     * @return le libellé de la case
     */
    public Label getLabel() {
        return this.label;
    }

    /**
     * Permet de savoir ce qu'il y a sur une case donné, type pion ou anneau
     *
     * @return le type affiché, ou null si aucun
     */
    public Shape getForme() {
        return this.forme;
    }

    /**
     * Définit ce qu'il faut afficher ici, pion ou anneau
     *
     * @param nouvelleForme ce qu'il faut afficher pion ou anneau
     */
    public void setForme(Shape nouvelleForme) {
        this.forme = nouvelleForme;
    }

    /**
     * Modifie et update la couleur de la case
     *
     * @param nouvelleCouleur la nouvelle couleur
     */
    public void setCouleurDeBase(Color nouvelleCouleur) {
        this.couleurDeBase = nouvelleCouleur;
        this.setFill(nouvelleCouleur);
    }
}