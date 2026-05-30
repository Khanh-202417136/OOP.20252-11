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
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import virus.Virus;
import virus.VirusComponent;
import exception.GetFieldException;
import virus.GetField;

public class VirusInformationController {

    // --- DỮ LIỆU LOGIC ---
    private Virus virus;
    private HashMap<String, VirusComponent> virusComponentMap;
    private Button currentlySelectedComponentBtn = null;

    // --- THÀNH PHẦN GIAO DIỆN (Cần đặt fx:id trong Scene Builder) ---
    @FXML private Button backBtn;          // Nút Back ở góc trên [cite: 3]
    @FXML private Label virusTypeLabel;    // Nhãn hiển thị loại virus (Virus Type) [cite: 6]
    @FXML private Label virusNameLabel;    // Nhãn hiển thị Tên Virus [cite: 7]
    @FXML private TextArea nameArea;       // TextArea "Name:" [cite: 7]
    @FXML private TextArea structureArea;  // TextArea "Structure:" [cite: 8]
    @FXML private TextArea functionArea;   // TextArea "Component(Virus)/Function(Component):" [cite: 8]
    @FXML private ImageView imgView;       // ImageView hiển thị ảnh virus [cite: 9]
    @FXML private HBox componentButtonBox; // HBox bên trong TitledPane dùng để chứa các nút bộ phận sinh tự động [cite: 15]
    @FXML private Button showInfectionBtn; // Nút "Show infection process" ở dưới cùng [cite: 17]

    // --- CONSTRUCTOR TRUYỀN DỮ LIỆU ---
    public VirusInformationController(Virus virus) throws GetFieldException {
        this.virus = virus;
        if (virus instanceof GetField) {
            this.virusComponentMap = ((GetField) virus).getFields();
        } else {
            throw new GetFieldException();
        }
    }

    // --- HÀM KHỞI TẠO GIAO DIỆN TỰ ĐỘNG ---
    @FXML
    public void initialize() {
        // 1. Đổ dữ liệu tổng quan của Virus lên các linh kiện
        virusNameLabel.setText(virus.getName());
        imgView.setImage(virus.getImg());
        
        // Giả định class Virus của bạn có các hàm getter này để lấy thông tin ban đầu
        nameArea.setText("Name: " + virus.getScientificName());
        structureArea.setText("Structure: " + virus.getStructureDescription());
        functionArea.setText("General Function: " + virus.getGeneralFunction());

        // 2. Tự động sinh danh sách các nút bấm bộ phận (Component)
        componentButtonBox.getChildren().clear(); // Xóa nút nháp mặc định [cite: 15]

        // Tạo nút mặc định hiển thị thông tin tổng quan của con Virus
        Button defaultBtn = new Button(virus.getName());
        defaultBtn.setStyle("-fx-background-color: #7C3AED; -fx-text-fill: white; -fx-background-radius: 10;");
        defaultBtn.setOnAction(e -> {
            imgView.setImage(virus.getImg());
            structureArea.setText("Structure: " + virus.getStructureDescription());
            functionArea.setText("General Function: " + virus.getGeneralFunction());
            currentlySelectedComponentBtn = null;
        });
        componentButtonBox.getChildren().add(defaultBtn);

        // Vòng lặp sinh các nút component động từ dữ liệu HashMap
        for (String componentName : virusComponentMap.keySet()) {
            Button compBtn = new Button(componentName);
            compBtn.setStyle("-fx-background-radius: 10;");
            
            // Xử lý sự kiện tương tác bật/tắt hoặc đổi dữ liệu khi bấm nút bộ phận
            compBtn.setOnAction(e -> {
                Button clickedBtn = (Button) e.getSource();
                
                if (clickedBtn.equals(currentlySelectedComponentBtn)) {
                    // Nếu bấm lại chính nút đang chọn -> Trở về tổng quan
                    imgView.setImage(virus.getImg());
                    structureArea.setText("Structure: " + virus.getStructureDescription());
                    functionArea.setText("General Function: " + virus.getGeneralFunction());
                    currentlySelectedComponentBtn = null;
                } else {
                    // Nếu bấm vào bộ phận mới -> Cập nhật ảnh và text chi tiết của bộ phận đó
                    VirusComponent compData = virusComponentMap.get(componentName);
                    imgView.setImage(compData.getImg());
                    structureArea.setText("Component Structure: " + compData.getStructureInfo());
                    functionArea.setText("Component Function: " + compData.toString());
                    currentlySelectedComponentBtn = clickedBtn;
                }
            });
            componentButtonBox.getChildren().add(compBtn);
        }
    }

    // --- ĐIỀU HƯỚNG MÀN HÌNH ---
    
    // Bấm nút Back quay về Main Menu [cite: 3]
    @FXML
    void backBtnPressed(ActionEvent event) throws IOException {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        FXMLLoader loader = new FXMLLoader(getClass().getClassLoader().getResource("fxml/MainScreen.fxml"));
        
        // Bạn có thể tự new Controller và set cố định như cơ chế đổi Scene đã học
        MainScreenController controller = new MainScreenController();
        loader.setController(controller);
        
        Parent root = loader.load();
        stage.setTitle("VIRUS MAIN MENU");
        stage.setScene(new Scene(root));
        stage.show();
    }

    // Bấm nút chuyển sang màn hình Mô phỏng lây nhiễm [cite: 17]
    @FXML
    void showInfectionBtnPressed(ActionEvent event) throws IOException {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        FXMLLoader loader = new FXMLLoader(getClass().getClassLoader().getResource("fxml/InfectionProcess.fxml"));
        
        // Truyền đối tượng virus hiện tại sang màn hình mô phỏng lây nhiễm thông qua Constructor
        InfectionProcessController controller = new InfectionProcessController(this.virus);
        loader.setController(controller);
        
        Parent root = loader.load();
        stage.setTitle("INFECTION PROCESS SIMULATION");
        stage.setScene(new Scene(root));
        stage.show();
    }
}