package controller;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        try {
            String mainFxmlPath = "/fxml/MainMenuFrame.fxml"; 
            FXMLLoader loader = new FXMLLoader(getClass().getResource(mainFxmlPath));
            
            loader.setController(new MainMenuController());
            
            Parent root = loader.load();
            
            Scene scene = new Scene(root);
            primaryStage.setTitle("VIRUS SIMULATION - OOP MINIPROJECT");
            primaryStage.setScene(scene);
            primaryStage.setResizable(false); 
            
            primaryStage.show();
            
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}