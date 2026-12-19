package application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class TextFieldExample extends Application {

	public static void main(String[] args) {
		launch(args);
	}

	@Override
	public void start(Stage stage) throws Exception {
		HBox root = new HBox();

		TextField textField = new TextField();
		textField.setPromptText("Enter your name ");
		textField.setFocusTraversable(false);

		textField.setOnAction(_ -> {
			String str = textField.getText();
			System.out.println(str);
			textField.clear();
		});

		root.getChildren().add(textField);
		Scene scene = new Scene(root, 300, 300);
		stage.setScene(scene);
		stage.setTitle("Textfield Example");
		stage.show();
	}
}
