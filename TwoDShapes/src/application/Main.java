package application;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class Main extends Application {

	public static void main(String[] args) {
		launch(args);
	}

	@Override
	public void start(Stage primaryStage) throws Exception {
		Group root=new Group();
		
		Scene scene=new Scene(root,800,600);
		primaryStage.setScene(scene);
		primaryStage.show();
		primaryStage.setTitle("Graphics Programming");
	}
}
