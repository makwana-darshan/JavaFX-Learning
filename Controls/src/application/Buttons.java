package application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class Buttons extends Application {

	@Override
	public void start(Stage stage) throws Exception {
		BorderPane root = new BorderPane();

		ImageView iView = new ImageView(new Image(getClass().getResourceAsStream("save.png")));
		iView.setFitWidth(24);
		iView.setFitHeight(24);
		iView.setPreserveRatio(true);

		Button b1 = new Button("Save", iView);
		b1.setFont(Font.font("Arial", FontWeight.BOLD, 28));
		b1.setDefaultButton(true); // Pressing Enter also triggers this button

		b1.setOnAction(event -> System.out.println("Save button pressed"));
		root.setCenter(b1);

		Scene scene = new Scene(root, 400, 300);
		stage.setTitle("Button Control Demo");
		stage.setScene(scene);

		stage.show();
	}

	public static void main(String[] args) {
		launch(args);
	}

}
