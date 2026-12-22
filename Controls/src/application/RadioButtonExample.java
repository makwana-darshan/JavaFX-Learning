package application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class RadioButtonExample extends Application {

	public static void main(String[] args) {
		launch(args);
	}

	@Override
	public void start(Stage stage) throws Exception {

		VBox root = new VBox();

		RadioButton b1 = new RadioButton("pizza");
		RadioButton b2 = new RadioButton("burger");
		RadioButton b3 = new RadioButton("pasta");

		ToggleGroup group = new ToggleGroup();

		b1.setToggleGroup(group);
		b2.setToggleGroup(group);
		b3.setToggleGroup(group);

		Label l1 = new Label("selecet your food :");
		Label l2 = new Label("your selected food :");

		group.selectedToggleProperty().addListener((_, _, newToggle) -> {
			if (newToggle instanceof RadioButton selected) {
				l2.setText("your selected food : " + selected.getText());
			}
		});

		l1.setFont(Font.font(20));
		l2.setFont(Font.font(20));
		b1.setFont(Font.font(20));
		b2.setFont(Font.font(20));
		b3.setFont(Font.font(20));

		root.getChildren().addAll(l1, b1, b2, b3, l2);
		Scene scene = new Scene(root, 400, 400);
		stage.setScene(scene);
		stage.setTitle("RadioButton Example");
		stage.show();
	}

}
