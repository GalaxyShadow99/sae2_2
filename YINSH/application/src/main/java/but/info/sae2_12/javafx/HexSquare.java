package but.info.sae2_12.javafx;

import coordinates.Coordinate;
import coordinates.Point;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Shape;

/**
 * Case hexagonale du plateau de jeu.
 * <p>
 * Dessine un hexagone régulier à la position définie par ses coordonnées,
 * affiche un libellé optionnel (coordonnées cubiques ou 2D) et délègue
 * les événements de souris au mode d'interaction courant.
 * </p>
 */
public class HexSquare extends Polygon {

    /** Largeur de l'hexagone. */
    private static final double LARGEUR = 60.0;
    /** Hauteur de l'hexagone. */
    private static final double HAUTEUR = 60.0;

    /** Couleur de remplissage par défaut de la case. */
    private Color couleurDeBase; 
    /** Coordonnée de la case sur le plateau. */
    private Coordinate coor;
    /** Forme affichée sur la case (pion, anneau ou cercle). */
    private Shape forme;
    /** Libellé affichant les coordonnées de la case. */
    private Label label;
    /** Contrôleur principal de l'application. */
    private MainController mainController;

    /**
     * Construit une case hexagonale à une coordonnée donnée.
     *
     * @param coor            la coordonnée de la case sur le plateau
     * @param couleurInitiale la couleur de remplissage initiale
     * @param mainController  le contrôleur principal de l'application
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
     * Configure les écouteurs d'événements de souris :
     * clic, entrée et sortie, en les déléguant au mode d'interaction courant.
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
     * Retourne la coordonnée de cette case sur le plateau.
     *
     * @return la coordonnée de la case
     */
    public Coordinate getCoordinate() {
        return this.coor;
    }

    /**
     * Retourne le libellé affichant les coordonnées de cette case.
     *
     * @return le libellé de la case
     */
    public Label getLabel() {
        return this.label;
    }

    /**
     * Retourne la forme (pion, anneau ou cercle) affichée sur cette case.
     *
     * @return la forme affichée, ou {@code null} si aucune
     */
    public Shape getForme() {
        return this.forme;
    }

    /**
     * Définit la forme à afficher sur cette case.
     *
     * @param nouvelleForme la nouvelle forme (pion, anneau ou cercle)
     */
    public void setForme(Shape nouvelleForme) {
        this.forme = nouvelleForme;
    }

    /**
     * Modifie la couleur de base de cette case et met à jour son affichage.
     *
     * @param nouvelleCouleur la nouvelle couleur de remplissage
     */
    public void setCouleurDeBase(Color nouvelleCouleur) {
        this.couleurDeBase = nouvelleCouleur;
        this.setFill(nouvelleCouleur);
    }
}