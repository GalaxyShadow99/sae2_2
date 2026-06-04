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
/**
 * Controller de l'IA, permet d'afficher tous les paramètres de l'IA et d'avoir de l'aide
 * si on est nul au jeu (comme moi)
 */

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
    /**
     * Relie le Controller IA avec Main controller
     * @param mainController le Controller des Controller
     */
    public void setMainController(MainController mainController) {
        this.mainController = mainController;
    }
    
    /**
     * Initialise le Controller IA avec le poids par défaut (normalement le programme pèse pas trop lourd :D)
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
     * Permet d'appliquer les poids choisis par le joueur pour ajuster le bot
     */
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
    /**
     * utilisé par applyWeights récupérerval saisies
     * Renvoi la valeur de base si problmeme
     * @param tf le champ de texte à analyser
     * @param defaultValue la valeur par défaut si l'analyse échoue
     * @return la valeur numérique lue, ou la valeur par défaut des poids
     */
    private double parseOrDefault(TextField tf, double defaultValue) {
        try {
            return Double.parseDouble(tf.getText().trim());
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
    /**
     * Update la barre de progression en fonction des valeurs des poids 
     * @param state l'état du jeu à évaluer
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
     * Aide apportée par l'IA pour la combattre, si jamais on est eclaté (comme moi...) au jeu
     */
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

    /**
     * Permet d'afficher des erreurs si le besoin se fait sentir d'mbeter l'utilisateur qui nous donne une note définissant notre année
     * (autant vous dire qu'on en abuse pas)
     * @param title le titre de la pop up
     */
    private void showAlert(String title) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setContentText("Veuillez entrer des nombres valides.");
        alert.showAndWait();
    }
}
