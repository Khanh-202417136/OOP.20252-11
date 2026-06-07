package controller;

import java.io.IOException;
import java.util.HashMap;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import virus.Virus;
import virus.VirusElement;

public class VirusInformationController {

    private Virus virus;
    private HashMap<String, VirusElement> virusElementMap;

    @FXML private Label virusTypeLabel;    
    @FXML private Label virusNameLabel;    
    @FXML private TextArea nameArea;       
    @FXML private TextArea structureArea;  
    @FXML private TextArea functionArea;   
    @FXML private ImageView imgView;       
    @FXML private HBox componentButtonBox; 

    public VirusInformationController(Virus virus) {
        this.virus = virus;
        this.virusElementMap = virus.getFields(); 
    }

    @FXML
    public void initialize() {
        virusTypeLabel.setText(virus.getClass().getSuperclass().getSimpleName());
        virusNameLabel.setText(virus.getName());
        componentButtonBox.getChildren().clear();

        // --- 1. NÚT OVERVIEW (TỔNG QUAN) ---
        Button defaultBtn = new Button("Overview");
        defaultBtn.setStyle("-fx-background-color: #7C3AED; -fx-text-fill: white; -fx-background-radius: 10;");
        
        defaultBtn.setOnAction(e -> {
            // Nạp ảnh tổng quan an toàn qua hàm hỗ trợ chống lỗi đường dẫn
            imgView.setImage(readOverviewImage());
            
            String componentNames = String.join(", ", virusElementMap.keySet());
            nameArea.setText(virus.getName());
            structureArea.setText("Overview structure of " + virus.getName() + " includes:\n" + componentNames); 
            functionArea.setText(""); 
        });
        
        componentButtonBox.getChildren().add(defaultBtn);

        // --- 2. CÁC NÚT BỘ PHẬN (COMPONENTS) ---
        for (String componentName : virusElementMap.keySet()) {
            Button compBtn = new Button(componentName);
            compBtn.setStyle("-fx-background-radius: 10;");
            
            compBtn.setOnAction(e -> {
                VirusElement compData = virusElementMap.get(componentName);
                if (compData != null) {
                    // ĐÃ CẬP NHẬT: Tự động nạp ảnh động bằng ClassLoader Stream từ thư mục VirusData mới
                    imgView.setImage(readComponentImage(componentName));
                    
                    nameArea.setText(readComponentFile(componentName, "name.txt"));
                    structureArea.setText(readComponentFile(componentName, "structure.txt"));
                    functionArea.setText(readComponentFile(componentName, "function.txt"));
                }
            });
            
            componentButtonBox.getChildren().add(compBtn);
        }

        // Tự động kích hoạt nút Overview khi mở màn hình
        defaultBtn.fire(); 
    }

    // --- HÀM HỖ TRỢ: ĐỌC FILE VĂN BẢN ĐỘNG ---
    private String readComponentFile(String componentName, String fileName) {
        try {
            String virusName = virus.getName(); 
            String resourcePath = "VirusData/" + virusName + "/" + componentName + "/" + fileName;
            
            try (java.io.InputStream is = getClass().getClassLoader().getResourceAsStream(resourcePath)) {
                if (is != null) {
                    return new String(is.readAllBytes(), java.nio.charset.StandardCharsets.UTF_8);
                }
            }
        } catch (java.io.IOException e) {
            e.printStackTrace();
        }
        return "File not found: " + fileName;
    }

    // --- HÀM HỖ TRỢ ĐẮC LỰC: NẠP ẢNH BỘ PHẬN TỪ VIRUSDATA ---
    private Image readComponentImage(String componentName) {
        try {
            String virusName = virus.getName();
            // Xây dựng đường dẫn ảnh chuẩn đến thư mục VirusData mới đổi tên
            String resourcePath = "VirusData/" + virusName + "/" + componentName + "/image.png";
            
            java.io.InputStream is = getClass().getClassLoader().getResourceAsStream(resourcePath);
            if (is != null) {
                return new Image(is);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null; // Trả về null nếu không thấy ảnh để tránh sập app
    }

    // --- HÀM HỖ TRỢ: NẠP ẢNH TỔNG QUAN VIRUS AN TOÀN ---
    private Image readOverviewImage() {
        if (virus.getImg() != null) {
            return virus.getImg();
        }
        // Phương án dự phòng nếu hàm getImg() gốc bị lỗi định dạng URL trên một số máy
        try {
            String name = virus.getName().toLowerCase();
            if (name.equals("covid")) name = "covid19"; // Đồng bộ với preview_covid19.png
            String resourcePath = "virus_preview_images/preview_" + name + ".png";
            
            java.io.InputStream is = getClass().getClassLoader().getResourceAsStream(resourcePath);
            if (is != null) {
                return new Image(is);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // --- ĐIỀU HƯỚNG MÀN HÌNH QUAY LẠI ---
    @FXML
    void backBtnPressed(ActionEvent event) throws IOException {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        FXMLLoader loader = new FXMLLoader(getClass().getClassLoader().getResource("fxml/MainMenuFrame.fxml"));
        
        MainMenuController controller = new MainMenuController();
        loader.setController(controller);
        
        Parent root = loader.load();
        stage.setTitle("VIRUS MAIN MENU");
        stage.setScene(new Scene(root));
        stage.show();
    }

    @FXML
    void showInfectionBtnPressed(ActionEvent event) throws IOException {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        FXMLLoader loader = new FXMLLoader(getClass().getClassLoader().getResource("fxml/InfectionProcess.fxml"));
        
        // Factory: chọn đúng controller theo tên virus
        InfectionProcessController controller = createAttackController(this.virus);
        loader.setController(controller);
        
        Parent root = loader.load();
        stage.setTitle("INFECTION PROCESS SIMULATION");
        stage.setScene(new Scene(root));
        stage.show();
    }

    private InfectionProcessController createAttackController(Virus virus) {
        switch (virus.getName()) {
            case "Covid":   return new CovidAttackProcessController(virus);
         
            default:        return new InfectionProcessController(virus);
        }
    }
}

