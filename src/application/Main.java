package application;
	

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;


public class Main extends Application {
	@Override
	public void start(Stage Stage) {
		try {
			Parent root = FXMLLoader.load(getClass().getResource("Main.fxml"));
			Scene scene = new Scene(root,Color.web("e4d2f7"));//Lavender background
			
			
			Image icon = new Image("bt21.jpg");
			Stage.getIcons().add(icon);
			
			scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
			 
			Stage.setHeight(500);
			Stage.setWidth(550);
			Stage.setResizable(false);
			Stage.setScene(scene);
			Stage.show();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}
