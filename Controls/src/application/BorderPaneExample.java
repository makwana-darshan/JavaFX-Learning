package application;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class BorderPaneExample extends Application {

	@Override
	public void start(Stage stage) throws Exception {
		BorderPane root = new BorderPane();

		Button top = getButton("top");
		Button bottom = getButton("bottom");
		Button left = getButton("left");
		Button right = getButton("right");
		Button center = getButton("center");

		root.setTop(top);
		root.setBottom(bottom);
		root.setRight(right);
		root.setLeft(left);
		root.setCenter(center);
		root.setPadding(new Insets(10));
		

		Scene scene = new Scene(root, 600, 400);
		stage.setScene(scene);
		stage.setTitle("BorderPane Example");

		stage.show();

	}

	public static void main(String[] args) {
		launch(args);
	}

	private Button getButton(String name) {
		Button button = new Button(name);
		button.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
		BorderPane.setMargin(button, new Insets(5));
		return button;
	}

}
