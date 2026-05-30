package controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import javafx.animation.TranslateTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.util.Duration;
import cell.HostCell;
import virus.Virus;
import virus.Attack;
import exception.AttackException;

public class InfectionProcessController {

    // --- DỮ LIỆU LOGIC & ĐỒ HỌA ---
    private Virus virus;
    private HostCell cell;
    private String virusFolderName;
    
    // Biến cờ kiểm soát luồng bấm nút tuần tự Step 1 -> Step 2 -> Step 3
    private boolean isStep1Done = false;
    private boolean isStep2Done = false;
    private boolean isStep3Done = false;
    
    private TranslateTransition virusAnimation;

    // --- THÀNH PHẦN GIAO DIỆN (Cần đặt fx:id trong Scene Builder) ---
    @FXML private Button backToInfoBtn;       // Nút "Back to info" ở góc trên [cite: 19]
    @FXML private Button backToMainMenuBtn;   // Nút "Back to MainScreen" ở dưới cùng [cite: 21]
    @FXML private AnchorPane simulationPane;  // Vùng màu cam dùng để diễn hoạt đồ họa [cite: 22]
    @FXML private Button step1Btn;            // Nút Step 1 [cite: 24]
    @FXML private Button step2Btn;            // Nút Step 2 [cite: 25]
    @FXML private Button step3Btn;            // Nút Step 3 [cite: 26]
    @FXML private TextArea descriptionArea;   // Ô TextArea hiển thị lời thoại từng bước [cite: 29]

    // --- CONSTRUCTOR NHẬN DỮ LIỆU TỪ MÀN HÌNH TRƯỚC ---
    public InfectionProcessController(Virus virus) {
        this.virus = virus;
        this.virusFolderName = virus.getName(); // Dùng tên virus làm tên folder chứa tài nguyên text
    }

    // --- HÀM KHỞI TẠO ĐỒ HỌA MÔ PHỎNG ---
    @FXML
    public void initialize() {
        try {
            // Khởi tạo thực thể tế bào chủ
            cell = HostCell.createCell();
        } catch (Exception e) {
            e.printStackTrace();
        }

        descriptionArea.setEditable(false); // Khóa không cho sửa văn bản [cite: 29]
        descriptionArea.setText("Click 'Step 1' to start the infection simulation process."); // Lời chào đầu [cite: 29]

        // Thiết lập vị trí ban đầu của Virus và Tế bào trên vùng không gian mô phỏng (simulationPane) [cite: 22]
        // (Bạn có thể tinh chỉnh lại tọa độ X, Y này tùy theo kích thước ảnh thực tế của bạn)
        virus.setLayoutX(50);
        virus.setLayoutY(200);
        
        cell.setLayoutX(600);
        cell.setLayoutY(100);

        // Đưa các Node đồ họa vào lòng vùng không gian AnchorPane để hiển thị ra màn hình [cite: 22]
        simulationPane.getChildren().addAll(cell, virus); [cite: 22]

        // Khởi tạo sẵn cấu hình hiệu ứng di chuyển cơ bản cho con Virus
        virusAnimation = new TranslateTransition();
        virusAnimation.setNode(virus);
        virusAnimation.setDuration(Duration.seconds(2.5));
    }

    // --- ĐỌC TẬP TIN VĂN BẢN ĐỘNG TRỢ GIÚP ---
    private String readStepDescription(String stepFileName) {
        try {
            Path filePath = Paths.get("src/Resource/AttackProcess/", virusFolderName, stepFileName);
            if (Files.exists(filePath)) {
                return new String(Files.readAllBytes(filePath));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return "Missing data description for " + stepFileName;
    }

    // --- XỬ LÝ HÀNH ĐỘNG CÁC BƯỚC MÔ PHỎNG ---

    @FXML
    void step1BtnPressed(ActionEvent event) {
        if (!isStep1Done) {
            // Đọc và hiện chữ giải thích cho Bước 1 [cite: 29]
            descriptionArea.setText(readStepDescription("Step1.txt")); [cite: 29]
            
            // Tính toán khoảng cách dịch chuyển: đưa virus tới chạm nhẹ vào rìa tế bào
            double targetX = cell.getLayoutX() - virus.getLayoutX() - 150;
            double targetY = cell.getLayoutY() - virus.getLayoutY() + 50;
            
            virusAnimation.setByX(targetX);
            virusAnimation.setByY(targetY);
            virusAnimation.play();
            
            virusAnimation.setOnFinished(e -> {
                isStep1Done = true; // Khóa và xác nhận hoàn thành Bước 1 khi hiệu ứng chạy xong
            });
        }
    }

    @FXML
    void step2BtnPressed(ActionEvent event) throws AttackException {
        // Chỉ cho phép chạy nếu Bước 1 đã hoàn thành và Bước 2 chưa chạy
        if (isStep1Done && !isStep2Done) {
            if (virus instanceof Attack) {
                descriptionArea.setText(readStepDescription("Step2.txt")); [cite: 29]
                
                // Kích hoạt logic sinh học biến đổi cấu trúc màng tế bào vật lý
                ((Attack) virus).attackMembrane(cell);
                
                isStep2Done = true; // Xác nhận hoàn thành Bước 2
            } else {
                throw new AttackException();
            }
        }
    }

    @FXML
    void step3BtnPressed(ActionEvent event) {
        // Ép luồng tuần tự: Phải hoàn thành Bước 1 và 2 thành công
        if (isStep1Done && isStep2Done && !isStep3Done) {
            descriptionArea.setText(readStepDescription("Step3.txt")); [cite: 29]
            
            // Bạn có thể viết tiếp hiệu ứng phóng thích vật chất di truyền đặc trưng của từng loài tại đây
            // Giống như logic phân rã vỏ capsid của virus Adeno mà bạn đã thiết kế
            
            isStep3Done = true; // Kết thúc toàn bộ mô phỏng
        }
    }

    // --- ĐIỀU HƯỚNG MÀN HÌNH QUAY LẠI ---

    // Quay lại màn hình thông tin chi tiết virus trước đó [cite: 19]
    @FXML
    void backToInfoBtnPressed(ActionEvent event) throws IOException, GetFieldException {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        FXMLLoader loader = new FXMLLoader(getClass().getClassLoader().getResource("fxml/VirusInformation.fxml"));
        
        // Trả lại dữ liệu virus để màn hình thông tin nạp lại từ đầu
        VirusInformationController controller = new VirusInformationController(this.virus);
        loader.setController(controller);
        
        Parent root = loader.load();
        stage.setTitle("VIRUS INFORMATION");
        stage.setScene(new Scene(root));
        stage.show();
    }

    // Quay thẳng về màn hình Menu chính của ứng dụng [cite: 21]
    @FXML
    void backToMainMenuBtnPressed(ActionEvent event) throws IOException {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        FXMLLoader loader = new FXMLLoader(getClass().getClassLoader().getResource("fxml/MainScreen.fxml"));
        
        MainScreenController controller = new MainScreenController();
        loader.setController(controller);
        
        Parent root = loader.load();
        stage.setTitle("VIRUS MAIN MENU");
        stage.setScene(new Scene(root));
        stage.show();
    }
}