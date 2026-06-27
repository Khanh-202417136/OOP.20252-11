package controller.AttackController;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.charset.StandardCharsets;

import cell.HostCell;
import controller.MainMenuController;
import controller.VirusInformationController;
import javafx.animation.TranslateTransition;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import javafx.util.Duration;
import virus.Virus;
import virus.VirusElement;
import virus.VirusFactory;

public abstract class InfectionProcessController {

    protected Virus virus;
    protected HostCell cell;
    protected String virusFolderName;

    protected boolean isStep1Done = false;
    protected boolean isStep2Done = false;
    protected boolean isStep3Done = false;

    protected TranslateTransition virusAnimation;

    @FXML protected ImageView processBackgroundImage;
    @FXML protected ImageView backToInfoImage;
    @FXML protected ImageView backToMainMenuImage;
    @FXML protected ImageView step1Image;
    @FXML protected ImageView step2Image;
    @FXML protected ImageView step3Image;
    @FXML protected AnchorPane simulationPane;
    @FXML protected TextArea descriptionArea;

    protected HostCell getCell() {
        return this.cell;
    }

    public InfectionProcessController(Virus virus) {
        this.virus = virus;
        this.virusFolderName = virus.getName();
    }

    protected abstract HostCell initHostCell();

    @FXML
    public void initialize() {
        loadControlImages();

        try {
            // 
            cell = initHostCell();
            
            cell.getMembrane().setInfectionState(0);
            cell.getNucleus().setInfectionState(0);
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        if (virus != null && virus.getFields() != null) {
            for (VirusElement component : virus.getFields().values()) {
                component.setVisible(true);
            }
        }

        descriptionArea.setEditable(false);
        descriptionArea.setText("Click 'Step 1' to start the infection simulation process.");
        virus.setLayoutX(50);
        virus.setLayoutY(120);

        cell.setLayoutX(400);
        cell.setLayoutY(20);
        simulationPane.getChildren().addAll(cell, virus);

        virusAnimation = new TranslateTransition();
        virusAnimation.setNode(virus);
        virusAnimation.setDuration(Duration.seconds(2.5));
    }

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
    void step1BtnPressed(ActionEvent event) { handleStep1Logic(); }

    @FXML
    private void step1ImageClicked(MouseEvent event) { handleStep1Logic(); }

    private void handleStep1Logic() {
        if (!isStep1Done) {
            descriptionArea.setText(readStepDescription("Step1.txt"));
            double targetX = cell.getLayoutX() - virus.getLayoutX() - 80;
            double targetY = cell.getLayoutY() - virus.getLayoutY() + 200;
            virusAnimation.setByX(targetX);
            virusAnimation.setByY(targetY);
            virusAnimation.play();
            isStep1Done = true;
        }
    }

    @FXML
    void step2BtnPressed(ActionEvent event) { handleStep2Logic(); }

    @FXML
    private void step2ImageClicked(MouseEvent event) { handleStep2Logic(); }

    private void handleStep2Logic() {
        if (isStep1Done && !isStep2Done) { 
            descriptionArea.setText(readStepDescription("Step2.txt"));
            
            // Sửa đoạn này: Lớp con trả về true thì mới tính là hoàn thành Step 2
            boolean isSuccess = handleStep2Animation(); 
            
            if (isSuccess) {
                isStep2Done = true; 
            } else {
                isStep2Done = false; // Thất bại thì không cho bật cờ xong Step 2
            }
        }
    }
    
    // Thay đổi định nghĩa hàm hook ở lớp cha thành kiểu boolean, mặc định trả về true
    
    @FXML
    void step3BtnPressed(ActionEvent event) { handleStep3Logic(); }

    @FXML
    private void step3ImageClicked(MouseEvent event) { handleStep3Logic(); }

    private void handleStep3Logic() {
        if (isStep1Done && isStep2Done && !isStep3Done) {
            descriptionArea.setText(readStepDescription("Step3.txt"));
            handleStep3Animation();
            isStep3Done = true;
        }
    }

    protected boolean handleStep2Animation() { 
        return true; 
    }
    protected void handleStep3Animation() { }

    @FXML
    void backToInfoBtnPressed(ActionEvent event) throws Exception { showVirusInformation(event); }

    @FXML
    private void backToInfoImageClicked(MouseEvent event) throws Exception { showVirusInformation(event); }

    private void showVirusInformation(Event event) throws Exception {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        FXMLLoader loader = new FXMLLoader(getClass().getClassLoader().getResource("fxml/VirusInformation.fxml"));

        Virus freshVirus = VirusFactory.create(this.virus.getName());
        VirusInformationController controller = new VirusInformationController(freshVirus);
        loader.setController(controller);
        Parent root = loader.load();
        stage.setTitle("VIRUS INFORMATION");
        stage.setScene(new Scene(root));
        stage.sizeToScene();
        stage.centerOnScreen();
        stage.show();
    }

    @FXML
    void backToMainMenuBtnPressed(ActionEvent event) throws Exception { showMainMenu(event); }

    @FXML
    private void backToMainMenuImageClicked(MouseEvent event) throws Exception { showMainMenu(event); }

    private void showMainMenu(Event event) throws Exception {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        FXMLLoader loader = new FXMLLoader(getClass().getClassLoader().getResource("fxml/MainMenuFrame.fxml"));
        loader.setController(new MainMenuController());
        Parent root = loader.load();
        stage.setTitle("VIRUS MAIN MENU");
        stage.setScene(new Scene(root));
        stage.sizeToScene();
        stage.centerOnScreen();
        stage.show();
    }

    private void loadControlImages() {
        setImage(processBackgroundImage, "/images/backgrounds/panel_background.png");
        setImage(backToInfoImage, "/images/buttons/nav_back_info.png");
        setImage(backToMainMenuImage, "/images/buttons/nav_back_main.png");
        setImage(step1Image, "/images/buttons/step_1.png");
        setImage(step2Image, "/images/buttons/step_2.png");
        setImage(step3Image, "/images/buttons/step_3.png");
    }

    private void setImage(ImageView imageView, String path) {
        if (imageView != null) {
            imageView.setImage(loadImage(path));
        }
    }

    private Image loadImage(String path) {
        try {
            URL resource = getClass().getResource(path);
            if (resource != null) {
                return new Image(resource.toExternalForm());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}