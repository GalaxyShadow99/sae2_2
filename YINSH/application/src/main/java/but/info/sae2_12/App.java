package but.info.sae2_12;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

import but.info.sae2_12.javafx.MainController;

/**
 * JavaFX App
 * https://www.redblobgames.com/grids/hexagons/
 */
public class App extends Application {

    private static Scene scene;
    public static String mode;
    @Override
    public void start(Stage stage) throws IOException {
    	FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("Main.fxml"));
    	MainController mc = new MainController();
    	fxmlLoader.setController(mc);
    	
        scene = new Scene(fxmlLoader.load(), 1250,830);
        // scene.getStylesheets().add(getClass().getResource("style.css").toExternalForm());
        stage.setResizable(false);
        stage.setScene(scene);
        stage.setTitle("YINSH Groupe 5 EK-PN-CT-DG");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }

}