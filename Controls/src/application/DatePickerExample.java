package application;

import java.time.LocalDate;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class DatePickerExample extends Application {
	public static void main(String[] args) {
		launch(args);
	}

	@Override
	public void start(Stage stage) throws Exception {
		VBox root = new VBox(10);
		Label label = new Label("Value : ");
		label.setFont(Font.font(20));
		DatePicker date = new DatePicker();
		date.setValue(LocalDate.now());

		date.setOnAction(_->{
			label.setText("Value : "+date.getValue().toString());
		});
		
		root.getChildren().addAll(label, date);
		Scene scene = new Scene(root, 300, 300);
		stage.setScene(scene);
		stage.setTitle("Datepecker Example");
		stage.show();
	}
}
