package but.info.sae2_12.javafx;

import but.info.sae2_12.AI.MiniMax;
import but.info.sae2_12.AI.MinimaxAI;
import but.info.sae2_12.model.Team;
import but.info.sae2_12.model.actions.Action;
import but.info.sae2_12.model.state.IState;
import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.scene.control.*;

/**
 * Contrôleur du panneau de l'intelligence artificielle.
 * <p>
 * Fournit des champs de configuration des poids d'évaluation,
 * une barre de progression pour l'évaluation et un bouton pour
 * demander le meilleur coup à l'IA.
 * </p>
 */
public class ControllerIA {

    @FXML private TextField Anneau;
    @FXML private TextField Victoire;
    @FXML private TextField LigneDe4;
    @FXML private TextField AnneauRetire;
    @FXML private TextField Pion;
    @FXML private ProgressBar progressBarEval;
    @FXML private Button MeilleurCoup;

    /** Contrôleur principal de l'application. */
    private MainController mainController;
    /** Moteur d'évaluation MiniMax. */
    private final MiniMax miniMax = new MiniMax();

    /** IA utilisant l'algorithme Minimax avec une profondeur de 3. */
    private MinimaxAI ai = new MinimaxAI(Team.WHITE,3);

    /**
     * Relie ce contrôleur au contrôleur principal.
     *
     * @param mainController le contrôleur principal de l'application
     */
    public void setMainController(MainController mainController) {
        this.mainController = mainController;
    }
    /**
     * Initialise le contrôleur IA avec les valeurs de poids par défaut.
     */
    @FXML
    public void initialize() {

        Anneau.setText("5");
        Victoire.setText("100000");
        LigneDe4.setText("50");
        AnneauRetire.setText("1000");
        Pion.setText("10");

    }

    /**
     * Applique les poids saisis par l'utilisateur aux constantes
     * d'évaluation du MiniMax.
     */
    private void applyWeights() {
        try {
            MiniMax.INITIAL_RINGS.set(parseOrDefault(Anneau,5));
            MiniMax.WIN_SCORE.set(parseOrDefault(Victoire, 100000));
            MiniMax.NEAR_LINE_WEIGHT.set(parseOrDefault(LigneDe4, 50));
            MiniMax.RING_REMOVED_WEIGHT.set(parseOrDefault(AnneauRetire, 1000));
            MiniMax.PAWN_WEIGHT.set(parseOrDefault(Pion, 10));
            System.out.println(MiniMax.WIN_SCORE);
        } catch (NumberFormatException e) {
            showAlert("Valeur invalide");
        }
    }

    /**
     * Analyse le texte d'un champ de saisie en valeur numérique.
     * Retourne une valeur par défaut en cas d'échec.
     *
     * @param tf           le champ de texte à analyser
     * @param defaultValue la valeur par défaut si l'analyse échoue
     * @return la valeur numérique lue, ou {@code defaultValue}
     */
    private double parseOrDefault(TextField tf, double defaultValue) {
        try {
            return Double.parseDouble(tf.getText().trim());
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
    /**
     * Met à jour la barre de progression en fonction du score d'évaluation
     * de l'IA par rapport à l'état donné.
     *
     * @param state l'état du modèle à évaluer
     */
    public void updateProgressBar(IState state) {
        double aiScore = miniMax.evaluate(state, ai.getAiTeam());
        double opponentScore = miniMax.evaluate(state, ai.getAiTeam().other());
        double total = Math.abs(aiScore) + Math.abs(opponentScore);
        double moy = ((total / 2) % 10) / 10;
        moy = Math.max(0.0, Math.min(1.0, moy));

        progressBarEval.setProgress(moy);
    }
    /**
     * Action déclenchée par le bouton "Meilleur coup".
     * <p>
     * Applique les poids actuels, calcule le meilleur coup via l'IA
     * et affiche le résultat dans une boîte de dialogue.
     * </p>
     */
    @FXML
    private void onMeilleurCoup() {
        applyWeights();
        IState state = mainController.getModel().getCurrentState();
        if (state == null) return;

        Action bestMove = ai.chooseMove(state);

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Meilleur coup");
        alert.setHeaderText("Coup recommandé par l'IA");
        alert.setContentText(bestMove != null ? bestMove.toString() : "Aucun coup disponible.");
        alert.showAndWait();
    }

    /**
     * Affiche une boîte de dialogue d'erreur.
     *
     * @param title le titre de la boîte de dialogue
     */
    private void showAlert(String title) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setContentText("Veuillez entrer des nombres valides.");
        alert.showAndWait();
    }
}
