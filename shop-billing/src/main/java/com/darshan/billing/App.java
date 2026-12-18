package com.darshan.billing;

import java.io.IOException;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class App extends Application {
	@Override
	public void start(Stage stage) throws IOException {
		FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/darshan/billing/fxml/login.fxml"));
		stage.setScene(new Scene(loader.load(), 800, 500));
		stage.setTitle("Shop Billing");
		stage.show();
	}

	public static void main(String[] args) {
		launch(args);
	}
}