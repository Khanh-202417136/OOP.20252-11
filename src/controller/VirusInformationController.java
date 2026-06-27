package controller;

import java.io.IOException;
import java.net.URL;
import java.util.HashMap;

import cell.ReceptorType;
import controller.AttackController.AdenoAttackController;
import controller.AttackController.CovidAttackController;
import controller.AttackController.HIVAttackController;
import controller.AttackController.InfectionProcessController;
import controller.AttackController.PolioAttackController;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import cell.ReceptorType;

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
    @FXML private ImageView infoBackgroundImage;
    @FXML private ImageView backImage;
    @FXML private ImageView showInfectionImage;
    @FXML private HBox componentButtonBox;
    @FXML private ComboBox<ReceptorType> receptorComboBox;
    @FXML private HBox receptorRow;

    public VirusInformationController(Virus virus) {
        this.virus = virus;
        this.virusElementMap = virus.getFields();
    }

    @FXML
    public void initialize() {
        loadScreenImages();

        virusTypeLabel.setText(virus.getClass().getSuperclass().getSimpleName());
        virusNameLabel.setText(virus.getName());
        // thêm mới
        if (receptorComboBox != null && receptorRow != null) {
            if (virus instanceof virus.envelopedvirus.EnvelopedVirus) {
                receptorRow.setVisible(true);
                receptorRow.setManaged(true);
                virus.envelopedvirus.EnvelopedVirus envVirus = (virus.envelopedvirus.EnvelopedVirus) virus;
                receptorComboBox.setItems(javafx.collections.FXCollections.observableArrayList(cell.ReceptorType.values()));
                receptorComboBox.setValue(envVirus.getDefaultReceptor());
                
            } else {
                // Nếu là virus trần (Adeno, Polio): Xóa sổ hoàn toàn để tránh rác
                receptorRow.setVisible(false);  
                receptorRow.setManaged(false);  
            }
        }
        // thêm mới
        componentButtonBox.getChildren().clear();
        Button defaultBtn = new Button("Overview");
        defaultBtn.setStyle("-fx-background-color: #7C3AED; -fx-text-fill: white; -fx-background-radius: 10;");

        defaultBtn.setOnAction(e -> {
            imgView.setImage(readOverviewImage());

            String componentNames = String.join(", ", virusElementMap.keySet());
            nameArea.setText(virus.getName());
            structureArea.setText("Overview structure of " + virus.getName() + " includes:\n" + componentNames);
            functionArea.setText("");
        });

        componentButtonBox.getChildren().add(defaultBtn);

        for (String componentName : virusElementMap.keySet()) {
            Button compBtn = new Button(componentName);
            compBtn.setStyle("-fx-background-radius: 10;");

            compBtn.setOnAction(e -> {
                VirusElement compData = virusElementMap.get(componentName);
                if (compData != null) {
                    imgView.setImage(readComponentImage(componentName));
                    nameArea.setText(readComponentFile(componentName, "name.txt"));
                    structureArea.setText(readComponentFile(componentName, "structure.txt"));
                    functionArea.setText(readComponentFile(componentName, "function.txt"));
                }
            });

            componentButtonBox.getChildren().add(compBtn);
        }

        defaultBtn.fire();
    }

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

    private Image readComponentImage(String componentName) {
        try {
            String virusName = virus.getName();
            String resourcePath = "VirusData/" + virusName + "/" + componentName + "/image.png";

            java.io.InputStream is = getClass().getClassLoader().getResourceAsStream(resourcePath);
            if (is != null) {
                return new Image(is);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    private Image readOverviewImage() {
        if (virus.getImg() != null) {
            return virus.getImg();
        }
        try {
            String name = virus.getName().toLowerCase();
            if (name.equals("covid")) name = "covid19";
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

    @FXML
    void backBtnPressed(ActionEvent event) throws IOException {
        showMainMenu(event);
    }

    @FXML
    private void backImageClicked(MouseEvent event) throws IOException {
        showMainMenu(event);
    }

    private void showMainMenu(Event event) throws IOException {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        FXMLLoader loader = new FXMLLoader(getClass().getClassLoader().getResource("fxml/MainMenuFrame.fxml"));

        MainMenuController controller = new MainMenuController();
        loader.setController(controller);

        Parent root = loader.load();
        stage.setTitle("VIRUS MAIN MENU");
        stage.setScene(new Scene(root));
        stage.sizeToScene();
        stage.centerOnScreen();
        stage.show();
    }

    @FXML
    void showInfectionBtnPressed(ActionEvent event) throws IOException {
        showInfectionProcess(event);
    }

    @FXML
    private void showInfectionImageClicked(MouseEvent event) throws IOException {
        showInfectionProcess(event);
    }

    private void showInfectionProcess(Event event) throws IOException {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        FXMLLoader loader = new FXMLLoader(getClass().getClassLoader().getResource("fxml/InfectionProcess.fxml"));
        cell.ReceptorType userSelectedReceptor = receptorComboBox.getValue();
        InfectionProcessController controller = createAttackController(this.virus,userSelectedReceptor);
        loader.setController(controller);

        Parent root = loader.load();
        stage.setTitle("INFECTION PROCESS SIMULATION");
        stage.setScene(new Scene(root));
        stage.sizeToScene();
        stage.centerOnScreen();
        stage.show();
    }
// Review lại đoạn này
    private InfectionProcessController createAttackController(Virus virus,cell.ReceptorType receptor) {
        switch (virus.getName()) {
            case "Covid": return new CovidAttackController(virus,receptor);
            case "HIV": return new HIVAttackController(virus,receptor);
            case "Adeno": return new AdenoAttackController(virus);
            case "Polio": return new PolioAttackController(virus);
            default: 
            throw new IllegalArgumentException("Unknown virus type for simulation.");
        }
    }
// Review lại đoạn này

    private void loadScreenImages() {
        setImage(infoBackgroundImage, "/images/backgrounds/panel_background.png");
        setImage(backImage, "/images/buttons/nav_back.png");
        setImage(showInfectionImage, "/images/buttons/show_infection.png");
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
