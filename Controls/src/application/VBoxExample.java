package application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class VBoxExample extends Application {

	@Override
	public void start(Stage stage) throws Exception {
		VBox root = new VBox();

		Button b1 = new Button("Button1");
		Button b2 = new Button("Button2");
		Button b3 = new Button("Button3");
		Button b4 = new Button("Button4");
		Button b5 = new Button("Button5");

		b1.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
		b2.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
		b3.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
		b4.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
		b5.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);

		root.getChildren().addAll(b1, b2, b3, b4, b5);
		VBox.setVgrow(b3, Priority.ALWAYS);
		root.setSpacing(10);
		Scene scene = new Scene(root, 200, 300);
		stage.setScene(scene);
		stage.setTitle("VBox Example");
		stage.show();
	}

	public static void main(String[] args) {
		launch(args);
	}

}
