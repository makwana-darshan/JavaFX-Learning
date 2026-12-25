package application;

import javafx.application.Application;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ToggleButton;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class ComboBoxExample extends Application {
	public static void main(String[] args) {
		launch(args);
	}

	@Override
	public void start(Stage stage) throws Exception {
		BorderPane root = new BorderPane();

		ComboBox<String> combo = new ComboBox<String>();
		ObservableList<String> list = combo.getItems();
		list.addAll("c", "c++", "java", "python", "php", "html", "css");

		combo.setEditable(true);
		combo.setPromptText("type here");
		combo.setFocusTraversable(false);
		combo.setVisibleRowCount(4);
		
		
		combo.setOnAction(_->{
			System.out.println(combo.getValue());
		});

		root.setCenter(combo);

		Scene scene = new Scene(root, 300, 300);
		stage.setScene(scene);
		stage.setTitle("Combo Box Example");
		stage.show();
	}
}
