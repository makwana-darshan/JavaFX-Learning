package application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.FlowPane;
import javafx.stage.Stage;

public class FlowPaneExample extends Application{

	@Override
	public void start(Stage stage) throws Exception {
		FlowPane root=new FlowPane();
		
		Button b1=new Button("java");
		Button b2=new Button("C");
		Button b3=new Button("shift");
		Button b4=new Button("python");
		Button b5=new Button("cpp");
		Button b6=new Button("spring");
		Button b7=new Button("kotlin");
		
		root.getChildren().addAll(b1,b2,b3,b4,b5,b6,b7);
		
		Scene scene=new Scene(root,400,400);
		stage.setScene(scene);
		stage.show();
		
	}
		public static void main(String[] args) {
			launch(args);
		}
}
