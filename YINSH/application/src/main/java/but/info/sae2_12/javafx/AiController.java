package but.info.sae2_12.AI;

import but.info.sae2_12.model.state.IState;
import but.info.sae2_12.model.actions.Action;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;
import but.info.sae2_12.model.Team;

public class IAController {

    @FXML private TextField Anneau;
    @FXML private TextField Victoire;
    @FXML private TextField LigneDe4;
    @FXML private TextField AnneauRetire;
    @FXML private TextField Pion;
    @FXML private ProgressBar progressBarEval;
    @FXML private Button MeilleurCoup;

    private MainController mainController;
    private final MiniMax miniMax = new MiniMax();

    public void setMainController(MainController mainController) {
        this.mainController = mainController;

        // Écoute les changements d'état pour mettre à jour la ProgressBar
        mainController.stateProperty().addListener((obs, oldState, newState) -> {
            if (newState != null) updateProgressBar(newState);
        });
    }
    @FXML
    public void initialize() {
        // Valeurs par défaut tirées de MiniMax
        Anneau.setText("5");
        Victoire.setText("100000");
        LigneDe4.setText("50");
        AnneauRetire.setText("1000");
        Pion.setText("10");

        // Mise à jour des poids quand on change un champ
        Anneau.setOnAction(e -> applyWeights());
        Victoire.setOnAction(e -> applyWeights());
        LigneDe4.setOnAction(e -> applyWeights());
        AnneauRetire.setOnAction(e -> applyWeights());
        Pion.setOnAction(e -> applyWeights());
    }

    /**
     * Applique les poids saisis dans les TextField aux propriétés de MiniMax.
     */
    private void applyWeights() {
        try {
            MiniMax.INITIAL_RINGS.set(parseOrDefault(Anneau, 5));
            MiniMax.WIN_SCORE.set(parseOrDefault(Victoire, 100000));
            MiniMax.NEAR_LINE_WEIGHT.set(parseOrDefault(LigneDe4, 50));
            MiniMax.RING_REMOVED_WEIGHT.set(parseOrDefault(AnneauRetire, 1000));
            MiniMax.PAWN_WEIGHT.set(parseOrDefault(Pion, 10));
        } catch (NumberFormatException e) {
            showAlert("Valeur invalide", "Veuillez entrer des nombres valides.");
        }
    }

    private double parseOrDefault(TextField tf, double defaultValue) {
        try {
            return Double.parseDouble(tf.getText().trim());
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
    /**
     * Met à jour la ProgressBar selon le score de l'état courant.
     */
    private void updateProgressBar(IState state) {
        double aiScore = miniMax.evaluate(state, aiTeam);
        double opponentScore = miniMax.evaluate(state, aiTeam.other());

        double total = Math.abs(aiScore) + Math.abs(opponentScore);
        double normalized = (total == 0) ? 0.5 : (aiScore / total);
        normalized = Math.max(0.0, Math.min(1.0, normalized));

        progressBarEval.setProgress(normalized);
    }
    /**
     * Affiche le meilleur coup dans une PopUp.
     */
    @FXML
    private void onMeilleurCoup() {
        IState state = mainController.stateProperty().get();
        if (state == null) return;

        MinimaxAI ai = new MinimaxAI(mainController.getAiTeam(), 3);
        Action bestMove = ai.chooseMove(state);

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Meilleur coup");
        alert.setHeaderText("Coup recommandé par l'IA");
        alert.setContentText(bestMove != null ? bestMove.toString() : "Aucun coup disponible.");
        alert.showAndWait();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
    }
