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
 *Contrôle la zone central de l'application, permet d'afficher quelques trucs comme des Hello World
 * ou juste une photo assez bizarre mais seulement au milieu
 */
public class ControllerCentre {
    @FXML
    private Pane terrain;
    private MainController mainController;
    private Map<Coordinate, HexSquare> hexSquares = new HashMap<>();
    private static final Color COULEUR_1 = Color.GRAY;
    private static final Color COULEUR_2 = Color.DARKGRAY;
    private static final Color COULEUR_3 = Color.LIGHTGRAY;
    
    /**
     * Permet de lier ce Controller au Controller des Controller
     * @param mainController le Controller des Controller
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
     * Crée l'ensemble des cases hexagonales du plateau à partir de l'état actuel du jeu et les ajoute au jeu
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
     * Met à jour l'affichage des anneaux et des pions sur le plateau
     * en fonction de l'état actuel des choses
     *
     * @param state l'état du jeu contenant les trucs, anneaux et pions, à afficher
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
     * Retourne la case hexagonale correspondant à une coordonnée
     *
     * @param coor la coordonnée de la case
     * @return la case hexagonale associée, ou {@code null} si aucune case existe
     */
    public HexSquare getHexSquare(Coordinate coor) {
        return hexSquares.get(coor);
    }

    /**
     * Déclenche l'update de la barre de progression de la Domination Humain Machine (DHM)
     *
     * @param mouseEvent l'événement permettant de trigger cet update
     */
    public void updateProgressBar(MouseEvent mouseEvent) {
        mainController.updateProgressBar();
    }
}