package controller;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import cell.HostCell;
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
import virus.Virus;
import virus.VirusElement;

public class InfectionProcessController {

    protected Virus virus;
    protected HostCell cell;
    protected String virusFolderName;
    
    protected boolean isStep1Done = false;
    protected boolean isStep2Done = false;
    protected boolean isStep3Done = false;
    
    protected TranslateTransition virusAnimation;

    @FXML protected Button backToInfoBtn;        
    @FXML protected Button backToMainMenuBtn;    
    @FXML protected AnchorPane simulationPane;   
    @FXML protected Button step1Btn;             
    @FXML protected Button step2Btn;             
    @FXML protected Button step3Btn;             
    @FXML protected TextArea descriptionArea;    
    protected HostCell getCell() { 
        return this.cell; 
    }


    public InfectionProcessController(Virus virus) {
        this.virus = virus;
        this.virusFolderName = virus.getName(); 
    }

    @FXML
    public void initialize() {
        try {
            cell = HostCell.createCell();
            
            // Thiết lập tế bào ở trạng thái 0 (uninfected)
            cell.getMembrane().setInfectionState(0);
            cell.getNucleus().setInfectionState(0); 
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Bật hiển thị (visible) lại toàn bộ các thành phần của virus
        if (virus != null && virus.getFields() != null) {
            for (VirusElement component : virus.getFields().values()) {
                component.setVisible(true);
            }
        }

        descriptionArea.setEditable(false); 
        descriptionArea.setText("Click 'Step 1' to start the infection simulation process.");
        virus.setLayoutX(50); // Tiến sang phải nhiều hơn
        virus.setLayoutY(200); // Giữ nguyên chiều cao
        
        cell.setLayoutX(500);
        cell.setLayoutY(100);
        simulationPane.getChildren().addAll(cell, virus);

        virusAnimation = new TranslateTransition();
        virusAnimation.setNode(virus);
        virusAnimation.setDuration(Duration.seconds(2.5));
    }

    // --- ĐÃ SỬA: Dùng dấu "/" để vào đúng thư mục AttackProcess ---
    protected String readStepDescription(String stepFileName) {
        String resourcePath = "AttackProcess/" + virusFolderName + "/" + stepFileName;
        try (InputStream is = getClass().getClassLoader().getResourceAsStream(resourcePath)) {
            if (is != null) {
                return new String(is.readAllBytes(), StandardCharsets.UTF_8);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return "Missing data description for " + stepFileName;
    }

    @FXML
    void step1BtnPressed(ActionEvent event) {
        if (!isStep1Done) {
            descriptionArea.setText(readStepDescription("Step1.txt"));
            
            double targetX = cell.getLayoutX() - virus.getLayoutX() - 150;
            double targetY = cell.getLayoutY() - virus.getLayoutY() + 50;
            
            virusAnimation.setByX(targetX);
            virusAnimation.setByY(targetY);
            
          
            
            virusAnimation.play();
            isStep1Done = true;
        }
    }

    @FXML
    void step2BtnPressed(ActionEvent event) {
        if (isStep1Done && !isStep2Done) {      
            descriptionArea.setText(readStepDescription("Step2.txt"));                          
            handleStep2Animation();
            isStep2Done = true; 
        }
    }

    @FXML
    void step3BtnPressed(ActionEvent event) {
        if (isStep1Done && isStep2Done && !isStep3Done) {
            descriptionArea.setText(readStepDescription("Step3.txt")); 
            handleStep3Animation();
            isStep3Done = true; 
        }
    }
    
    protected void handleStep2Animation() { }
    protected void handleStep3Animation() { }

    @FXML
    void backToInfoBtnPressed(ActionEvent event) throws Exception {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        FXMLLoader loader = new FXMLLoader(getClass().getClassLoader().getResource("fxml/VirusInformation.fxml"));
        
        VirusInformationController controller = new VirusInformationController(this.virus);
        loader.setController(controller);
        
        Parent root = loader.load();
        stage.setTitle("VIRUS INFORMATION");
        stage.setScene(new Scene(root));
        stage.show();
    }

    @FXML
    void backToMainMenuBtnPressed(ActionEvent event) throws Exception {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        FXMLLoader loader = new FXMLLoader(getClass().getClassLoader().getResource("fxml/MainMenuFrame.fxml"));
        
        loader.setController(new MainMenuController());
        
        Parent root = loader.load();
        stage.setTitle("VIRUS MAIN MENU");
        stage.setScene(new Scene(root));
        stage.show();
    }
}