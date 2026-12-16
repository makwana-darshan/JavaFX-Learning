package application;

import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;

public class Main extends Application {

	@Override
	public void start(Stage stage) {
		Group root = new Group();
		Scene scene = new Scene(root, Color.BLACK);
		stage.setScene(scene);
		stage.setTitle("DARSHAN");
		Image image = new Image("Pie.png");
		stage.getIcons().add(image);
		stage.setWidth(700);
		stage.setHeight(500);
//		stage.setResizable(false);
//		stage.setX(100);
//		stage.setY(100);
		stage.setFullScreen(true);
		stage.show();
	}

	public static void main(String[] args) {
		launch(args);
	}
}
