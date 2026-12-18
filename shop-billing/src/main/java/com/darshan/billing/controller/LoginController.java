package com.darshan.billing.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {
	@FXML
	private TextField usernameField;
	@FXML
	private PasswordField passwordField;
	@FXML
	private Label messageLabel;

	@FXML
	private void handleLogin() {
		String username = usernameField.getText().trim();
		String password = passwordField.getText();

		if (username.isEmpty() || password.isEmpty()) {
			messageLabel.setText("Enter username and password");
		} else if (username.equals("admin") && password.equals("admin123")) {
			messageLabel.setText("Login successful");
		} else {
			messageLabel.setText("Invalid username or password");
		}
	}
}