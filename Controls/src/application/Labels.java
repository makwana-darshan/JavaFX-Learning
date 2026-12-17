package application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class Labels extends Application {

	@Override
	public void start(Stage stage) throws Exception {
		BorderPane root = new BorderPane();
		Image image = new Image(getClass().getResourceAsStream("photo.jpg"));
		ImageView iv = new ImageView(image);
		iv.setFitWidth(32);
		iv.setPreserveRatio(true);

		Label label = new Label("Hello guys!", iv);
		label.setGraphicTextGap(20);
		label.setFont(Font.font("Roboto", FontWeight.BOLD, 20));
		label.setTextFill(Color.DARKSLATEGRAY);

		root.setCenter(label);
		Scene scene = new Scene(root, 400, 300);
		stage.setTitle("Lable Control");
		stage.setScene(scene);
		stage.show();
	}

	public static void main(String[] args) {
		launch(args);
	}

}
