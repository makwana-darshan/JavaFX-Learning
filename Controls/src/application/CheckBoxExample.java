package application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class CheckBoxExample extends Application {
	public static void main(String[] args) {
		launch(args);
	}

	@Override
	public void start(Stage stage) throws Exception {
		VBox root = new VBox();
		Label l1 = new Label("selecet your food :");
		Label l2 = new Label("your selected food :");
		l1.setFont(Font.font(20));
		l2.setFont(Font.font(20));
		CheckBox c1 = new CheckBox("pizza");
		CheckBox c2 = new CheckBox("pasta");
		CheckBox c3 = new CheckBox("burger");
		c1.setFont(Font.font(20));
		c2.setFont(Font.font(20));
		c3.setFont(Font.font(20));
//		c1.setIndeterminate(true);
		
		CheckBox[] boxes = { c1, c2, c3 };

		for (CheckBox cb : boxes) {
			cb.setOnAction(e -> {
				String str = "Your selected food:\n";

				for (CheckBox c : boxes) {
					if (c.isSelected()) {
						str += c.getText() + "\n";
					}
				}

				l2.setText(str);
			});
		}
		root.getChildren().addAll(l1, c1, c2, c3, l2);
		Scene scene = new Scene(root, 400, 400);
		stage.setScene(scene);
		stage.setTitle("Checkbox Example");
		stage.show();
	}
}
