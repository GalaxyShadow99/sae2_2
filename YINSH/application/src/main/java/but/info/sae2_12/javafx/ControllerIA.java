package but.info.sae2_12.javafx;

import but.info.sae2_12.AI.MiniMax;
import but.info.sae2_12.AI.MinimaxAI;
import but.info.sae2_12.model.Team;
import but.info.sae2_12.model.actions.Action;
import but.info.sae2_12.model.state.IState;
import javafx.application.Platform;
import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class ControllerIA {

    @FXML private TextField Anneau;
    @FXML private TextField Victoire;
    @FXML private TextField LigneDe4;
    @FXML private TextField AnneauRetire;
    @FXML private TextField Pion;
    @FXML private ProgressBar progressBarEval;
    @FXML private Button MeilleurCoup;

    private MainController mainController;
    private final MiniMax miniMax = new MiniMax();

    private MinimaxAI ai = new MinimaxAI(Team.WHITE,3);

    public void setMainController(MainController mainController) {
        this.mainController = mainController;
    }
    @FXML
    public void initialize() {

        Anneau.setText("5");
        Victoire.setText("100000");
        LigneDe4.setText("50");
        AnneauRetire.setText("1000");
        Pion.setText("10");

    }

    private void applyWeights() {
        try {
            MiniMax.INITIAL_RINGS.set(parseOrDefault(Anneau,5));
            MiniMax.WIN_SCORE.set(parseOrDefault(Victoire, 100000));
            MiniMax.NEAR_LINE_WEIGHT.set(parseOrDefault(LigneDe4, 50));
            MiniMax.RING_REMOVED_WEIGHT.set(parseOrDefault(AnneauRetire, 1000));
            MiniMax.PAWN_WEIGHT.set(parseOrDefault(Pion, 10));
            //System.out.println(MiniMax.WIN_SCORE);
        } catch (NumberFormatException e) {
            showAlert("Valeur invalide");
        }
    }

    private double parseOrDefault(TextField tf, double defaultValue) {
        try {
            return Double.parseDouble(tf.getText().trim());
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
    public void updateProgressBar(IState state) {
        double aiScore = miniMax.evaluate(state, ai.getAiTeam());
        double opponentScore = miniMax.evaluate(state, ai.getAiTeam().other());
        double total = Math.abs(aiScore) + Math.abs(opponentScore);
        double moy = ((total / 2) % 10) / 10;
        moy = Math.max(0.0, Math.min(1.0, moy));

        progressBarEval.setProgress(moy);
    }
    
    @FXML
    private void onMeilleurCoup() {
        applyWeights();
        IState state = mainController.getModel().getCurrentState();
        if (state == null) return;

        MeilleurCoup.setDisable(true);
        String texteOriginal = MeilleurCoup.getText();
        MeilleurCoup.setText("Calcul en cours...");

        // processus en arrière plan acr calcul très très lourd 
        new Thread(() -> {
            
            Action bestMove = ai.chooseMove(state);

            Platform.runLater(() -> {
                
                MeilleurCoup.setDisable(false);
                MeilleurCoup.setText(texteOriginal);

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Meilleur coup");
                alert.setHeaderText("Coup recommande par l'IA");
                alert.setContentText(bestMove != null ? bestMove.toString() : "Aucun coup disponible.");
                alert.showAndWait();
            });
            
        }).start();
    }

    private void showAlert(String title) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setContentText("Veuillez entrer des nombres valides.");
        alert.showAndWait();
    }
}
