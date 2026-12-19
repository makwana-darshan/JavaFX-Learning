package application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class GridPaneExample extends Application {

	@Override
	public void start(Stage stage) throws Exception {
		GridPane root = new GridPane();

		Button b1 = new Button("Button1");
		Button b2 = new Button("Button2");
		Button b3 = new Button("Button3");
		Button b4 = new Button("Button4");
		Button b5 = new Button("Button5");
		Button b6 = new Button("Button6");

		root.add(b1, 0, 0, 1, 1);
		root.add(b2, 1, 0, 1, 1);
		root.add(b3, 2, 0, 1, 1);
		root.add(b4, 0, 1, 1, 1);
		root.add(b5, 1, 1, 1, 1);
		root.add(b6, 2, 1, 1, 1);

		Scene scene = new Scene(root, 400, 300);
		stage.setScene(scene);
		stage.setTitle("Gridpane Example");
		stage.show();
	}

	public static void main(String[] args) {
		launch(args);
	}

}
