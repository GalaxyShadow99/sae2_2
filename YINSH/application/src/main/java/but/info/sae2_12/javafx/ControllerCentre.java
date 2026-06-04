package but.info.sae2_12.javafx;

import but.info.sae2_12.model.Team;
import but.info.sae2_12.model.state.IState;
import but.info.sae2_12.model.tokens.Pawn;
import but.info.sae2_12.model.tokens.Ring;
import but.info.sae2_12.model.tokens.Token;
import coordinates.Coordinate;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

import java.util.HashMap;
import java.util.Map;

/**
 * Contrôleur de la zone centrale du plateau de jeu.
 * <p>
 * Crée les cases hexagonales, affiche les jetons (anneaux et pions)
 * et écoute les changements d'état du modèle pour mettre à jour
 * l'affichage.
 * </p>
 */
public class ControllerCentre {
    /** Panneau contenant le plateau de jeu. */
    @FXML
    private Pane terrain;
    /** Contrôleur principal de l'application. */
    private MainController mainController;
    /** Association entre les coordonnées et leurs cases hexagonales. */
    private Map<Coordinate, HexSquare> hexSquares = new HashMap<>();
    /** Couleur des cases de type 1 (par défaut). */
    private static final Color COULEUR_1 = Color.GRAY;
    /** Couleur des cases de type 2 (par défaut). */
    private static final Color COULEUR_2 = Color.DARKGRAY;
    /** Couleur des cases de type 3 (par défaut). */
    private static final Color COULEUR_3 = Color.LIGHTGRAY;
    
    /**
     * Relie ce contrôleur au contrôleur principal.
     * <p>
     * Crée le terrain, affiche les jetons initiaux et enregistre un
     * écouteur pour mettre à jour l'affichage à chaque changement d'état.
     * </p>
     *
     * @param mainController le contrôleur principal de l'application
     */
    public void setMainController(MainController mainController){
        this.mainController=mainController;
        
        creerTerrain();
        
        mettreAJourJetons(mainController.getModel().getCurrentState());

        mainController.getModel().currentStateProperty().addListener((obs, oldState, newState) -> {
            if (newState != null) {
                mettreAJourJetons(newState);
            }
        });
    }

    /**
     * Crée l'ensemble des cases hexagonales du plateau à partir
     * de l'état actuel du modèle et les ajoute au panneau.
     */
    private void creerTerrain(){
        terrain.getChildren().clear();
        hexSquares.clear();
        Map<Coordinate, ?> plateau = mainController.getModel().getBoard();

        for (Coordinate coor : plateau.keySet()){
            int px = (int) coor.to2DCoordinate().x();
            int py = (int) coor.to2DCoordinate().y();
            int type = (px % 3 + 3) % 3;
            if (type < 0) type += 3;

            Color couleurInitiale = switch (type) {
                case 0 -> mainController.couleurType1Property().get();
                case 1 -> mainController.couleurType2Property().get();
                default -> mainController.couleurType3Property().get();
            };

            HexSquare hex = new HexSquare(coor, couleurInitiale, mainController);
            hexSquares.put(coor, hex);
            terrain.getChildren().add(hex);

            if (type == 0) {
                mainController.couleurType1Property().addListener((obs, oldColor, newColor) -> {
                    hex.setCouleurDeBase(newColor);
                });
            } else if (type == 1) {
                mainController.couleurType2Property().addListener((obs, oldColor, newColor) -> {
                    hex.setCouleurDeBase(newColor);
                });
            } else {
                mainController.couleurType3Property().addListener((obs, oldColor, newColor) -> {
                    hex.setCouleurDeBase(newColor);
                });
            }

            Label label = hex.getLabel();
            label.setLayoutX(hex.getPoints().get(0));
            label.setLayoutY(hex.getPoints().get(1));
            terrain.getChildren().add(label);
        }
    }
    /**
     * Met à jour l'affichage des jetons (anneaux et pions) sur le plateau
     * en fonction d'un état donné.
     *
     * @param state l'état du modèle contenant les jetons à afficher
     */
    private void mettreAJourJetons(IState state) {
        for (HexSquare hex : hexSquares.values()) {
            if (hex.getForme() != null) {
                terrain.getChildren().remove(hex.getForme());
                hex.setForme(null);
            }
        }

        double espacementX = 60.0 / 2.0; 
        double espacementY = 60.0 * 0.75;  // valeur manuelle pour essayer de centrer plateau !
        double offsetX = 70.0;
        double offsetY = 100.0;
        
        Map<Coordinate, Token> board = state.board();
        for (Map.Entry<Coordinate, Token> entry : board.entrySet()) {
            Coordinate coor = entry.getKey();
            Token token = entry.getValue();
            HexSquare hex = hexSquares.get(coor);

            if (hex != null && token != null) {
                double centerX = (coor.to2DCoordinate().x() * espacementX) + offsetX;
                double centerY = (coor.to2DCoordinate().y() * espacementY) + offsetY;
                
                Circle nouvelleForme = null;

                if (token instanceof Ring) {
                    nouvelleForme = new Circle(centerX, centerY, 22);
                    nouvelleForme.setFill(Color.TRANSPARENT);
                    nouvelleForme.setStroke(token.getTeam() == Team.BLACK ? Color.BLACK : Color.WHITE);
                    nouvelleForme.setStrokeWidth(6);
                } else if (token instanceof Pawn) {
                    nouvelleForme = new Circle(centerX, centerY, 15);
                    nouvelleForme.setFill(token.getTeam() == Team.BLACK ? Color.BLACK : Color.WHITE);
                }

                if (nouvelleForme != null) {
                    nouvelleForme.setMouseTransparent(true);
                    hex.setForme(nouvelleForme);
                    terrain.getChildren().add(nouvelleForme);
                }
            }
        }
    }
    /**
     * Retourne la case hexagonale correspondant à une coordonnée donnée.
     *
     * @param coor la coordonnée de la case recherchée
     * @return la case hexagonale associée, ou {@code null} si aucune
     */
    public HexSquare getHexSquare(Coordinate coor) {
        return hexSquares.get(coor);
    }

    /**
     * Déclenche la mise à jour de la barre de progression de l'IA.
     *
     * @param mouseEvent l'événement de souris à l'origine de la mise à jour
     */
    public void updateProgressBar(MouseEvent mouseEvent) {
        mainController.updateProgressBar();
    }
}