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
            
            // Khởi tạo loader nạp file giao diện
            FXMLLoader loader = new FXMLLoader(getClass().getResource(mainFxmlPath));
            
            // ĐÃ SỬA: Bỏ dấu // ở đầu dòng này để kích hoạt gán bộ điều khiển xử lý sự kiện
            loader.setController(new MainMenuController());
            
            Parent root = loader.load();
            
            // Tạo không gian hiển thị (Scene)
            Scene scene = new Scene(root);
            
            // Cài đặt tiêu đề khung cửa sổ ứng dụng
            primaryStage.setTitle("VIRUS SIMULATION - OOP MINIPROJECT");
            primaryStage.setScene(scene);
            
            // Khóa không cho kéo giãn vỡ giao diện
            primaryStage.setResizable(false); 
            
            // Bật cửa sổ lên
            primaryStage.show();
            
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void main(String[] args) {
        // Khởi động ứng dụng JavaFX
        launch(args);
    }
}