package controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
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
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import virus.Virus;
import virus.VirusElement;

public class VirusInformationController {

    private Virus virus;
    private HashMap<String, VirusElement> virusElementMap;

    @FXML private Button backBtn;          
    @FXML private Label virusTypeLabel;    
    @FXML private Label virusNameLabel;    
    @FXML private TextArea nameArea;       
    @FXML private TextArea structureArea;  
    @FXML private TextArea functionArea;   
    @FXML private ImageView imgView;       
    @FXML private HBox componentButtonBox; 
    @FXML private Button showInfectionBtn; 

    public VirusInformationController(Virus virus) {
        this.virus = virus;
        this.virusElementMap = virus.getFields(); 
    }

    @FXML
    public void initialize() {
        virusNameLabel.setText(virus.getName());
        componentButtonBox.getChildren().clear();

        // --- 1. NÚT TỔNG QUAN (OVERVIEW) ---
        Button defaultBtn = new Button("Overview");
        defaultBtn.setStyle("-fx-background-color: #7C3AED; -fx-text-fill: white; -fx-background-radius: 10;");
        
        defaultBtn.setOnAction(e -> {
            imgView.setImage(virus.getImg());
            
            // Xử lý tự tạo chuỗi liệt kê các Element của con Virus
            String componentNames = String.join(", ", virusElementMap.keySet());
            
            // Đổ text tự định nghĩa (Không load file)
            nameArea.setText(virus.getName());
            structureArea.setText("Overview structure of " + virus.getName() + " includes:\n" + componentNames); 
            functionArea.setText(""); // Để trống theo yêu cầu
        });
        
        componentButtonBox.getChildren().add(defaultBtn);

        // --- 2. CÁC NÚT BỘ PHẬN (COMPONENTS) ---
        for (String componentName : virusElementMap.keySet()) {
            Button compBtn = new Button(componentName);
            compBtn.setStyle("-fx-background-radius: 10;");
            
            compBtn.setOnAction(e -> {
                VirusElement compData = virusElementMap.get(componentName);
                
                if (compData != null) {
                    imgView.setImage(compData.getImg());
                    
                    // Gọi hàm load file trực tiếp theo cấu trúc thư mục
                    nameArea.setText(readComponentFile(componentName, "name.txt"));
                    structureArea.setText(readComponentFile(componentName, "structure.txt"));
                    functionArea.setText(readComponentFile(componentName, "function.txt"));
                }
            });
            
            componentButtonBox.getChildren().add(compBtn);
        }

        // Tự động giả lập bấm nút Overview khi vừa mở màn hình để nạp thông tin tổng quan
        defaultBtn.fire(); 
    }

    // --- HÀM HỖ TRỢ: ĐỌC FILE THEO ĐƯỜNG DẪN ĐỘNG ---
    private String readComponentFile(String componentName, String fileName) {
        try {
            // Lấy loại virus (vd: EnvelopeVirus) từ tên Class cha
            String virusType = virus.getClass().getSuperclass().getSimpleName(); 
            // Lấy tên virus (vd: Chikungunya)
            String virusName = virus.getName(); 

            // Lắp ráp đường dẫn: src/Resource/EnvelopeVirus/Chikungunya/AcidNucleic/name.txt
            Path filePath = Paths.get("src/Resource", virusType, virusName, componentName, fileName);
            
            if (Files.exists(filePath)) {
                return new String(Files.readAllBytes(filePath));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return "File not found: " + fileName;
    }

    // --- ĐIỀU HƯỚNG MÀN HÌNH QUAY LẠI ---
    @FXML
    void backBtnPressed(ActionEvent event) throws IOException {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        FXMLLoader loader = new FXMLLoader(getClass().getClassLoader().getResource("fxml/MainScreen.fxml"));
        
        MainScreenController controller = new MainScreenController();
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
        
        InfectionProcessController controller = new InfectionProcessController(this.virus);
        loader.setController(controller);
        
        Parent root = loader.load();
        stage.setTitle("INFECTION PROCESS SIMULATION");
        stage.setScene(new Scene(root));
        stage.show();
    }
}