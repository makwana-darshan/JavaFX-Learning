package application;


import java.lang.annotation.ElementType;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;
import javafx.scene.shape.Arc;
import javafx.scene.shape.ArcType;
import javafx.scene.shape.Circle;
import javafx.scene.shape.CubicCurve;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Polyline;
import javafx.scene.shape.QuadCurve;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Main extends Application {

	public static void main(String[] args) {
		launch(args);
	}

	@Override
	public void start(Stage primaryStage) throws Exception {
		Group root = new Group();

//		Text text = new Text();
//		text.setText("Welcome");
//		text.setX(50);
//		text.setY(50);
//		text.setFont(Font.font("Times New Roman", 40));
//		text.setFill(Color.BLUE);
//		text.setStroke(Color.BLACK);
//		text.setStrokeWidth(.5);
//		root.getChildren().add(text);

//		
//		Line line = new Line();
//		line.setStartX(100);
//		line.setStartY(100);
//		line.setEndX(200);
//		line.setEndY(200);
//		line.setStroke(Color.RED);
//		line.setStrokeWidth(5);
//		line.setOpacity(0.5);
//		root.getChildren().add(line);

//	
//		Rectangle rectangle=new Rectangle();
//		rectangle.setX(100);
//		rectangle.setY(100);
//		rectangle.setWidth(200);
//		rectangle.setHeight(100);
//		rectangle.setFill(Color.YELLOW);
//		rectangle.setStroke(Color.RED);
//		rectangle.setStrokeWidth(4);
//		rectangle.setArcWidth(15);
//		rectangle.setArcHeight(15);		
//		root.getChildren().add(rectangle);
		
//		Polygon polygon=new Polygon(100,200,300,200,200,100);
//		polygon.setFill(Color.YELLOW);
//		polygon.setStroke(Color.RED);
//		polygon.setStrokeWidth(5);
//		
//		root.getChildren().add(polygon);
//		
//		Polyline polyline=new Polyline(100,400,500,400,400,100);
//		polyline.setFill(Color.YELLOW);
//		polyline.setStroke(Color.RED);
//		polyline.setStrokeWidth(5);
//		
//		root.getChildren().add(polyline);
		
//		Circle circle=new Circle();
//		circle.setCenterX(200);
//		circle.setCenterY(200);
//		circle.setRadius(100);
//		circle.setFill(Color.YELLOW);
//		circle.setStroke(Color.RED);
//		circle.setStrokeWidth(3);
//		
//		root.getChildren().add(circle);
//		
//		Ellipse ellipse=new Ellipse();
//		ellipse.setCenterX(200);
//		ellipse.setCenterY(200);
//		ellipse.setRadiusX(100);
//		ellipse.setRadiusY(50);
//		ellipse.setFill(Color.YELLOW);
//		ellipse.setStroke(Color.RED);
//		ellipse.setStrokeWidth(3);
//		
//		root.getChildren().add(ellipse);
//
//		Arc arc=new Arc();
//		arc.setCenterX(200);
//		arc.setCenterY(200);
//		arc.setRadiusX(200);
//		arc.setRadiusY(200);
//		arc.setStartAngle(0);
//		arc.setLength(60);
//		arc.setType(ArcType.ROUND);
//		
//		root.getChildren().add(arc);
		
//		Image image=new Image(getClass().getResourceAsStream("photo.jpg"));
//		ImageView imageView=new ImageView(image);
//		imageView.setX(100);
//		imageView.setY(100);
//		
//		root.getChildren().add(imageView);
		
//		QuadCurve quadCurve=new QuadCurve(100,220,250,0,500,220);
//		
//		root.getChildren().add(quadCurve);
//		
		
		CubicCurve curve=new CubicCurve(100,150,400,40,175,250,500,150);
		
		root.getChildren().add(curve);
		
		
		Scene scene = new Scene(root, 800, 600);
		primaryStage.setScene(scene);
		primaryStage.show();
		primaryStage.setTitle("Graphics Programming");
	}
}
