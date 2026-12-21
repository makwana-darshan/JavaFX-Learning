package application;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class PasswordFieldExample extends Application {

	@Override
	public void start(Stage stage) throws Exception {

		PasswordField pass = new PasswordField();
		Label label = new Label();
		label.setFont(Font.font("Roboto", FontWeight.BOLD, 14));

		pass.setSkin(new MySkin(pass, "*"));

		HBox root = new HBox(10);
		root.setPadding(new Insets(10));
		root.getChildren().add(pass);
		root.getChildren().add(label);

		pass.onKeyReleasedProperty().set(_ -> {
			int len = pass.getText().toString().length();
			if (len == 0) {
				label.setText("Please enter some password");
				label.setTextFill(Color.BLACK);
			} else if (len < 4) {
				label.setText("Weak");
				label.setTextFill(Color.RED);
			} else if (len >= 4 && len <= 8) {
				label.setText("Good");
				label.setTextFill(Color.BLUE);
			} else if (len > 8) {
				label.setText("Strong");
				label.setTextFill(Color.GREEN);
			}
		});

		Scene scene = new Scene(root, 400, 400);
		stage.setScene(scene);
		stage.setTitle("Passwordfield Example");
		stage.show();

	}

	public static void main(String[] args) {
		launch(args);
	}

}
