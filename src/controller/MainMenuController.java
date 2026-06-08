package controller;

import java.io.IOException;
import java.net.URL;
import java.util.Arrays;
import java.util.List;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import virus.Virus;
import virus.VirusFactory;

public class MainMenuController {

    // =========================
    // MAIN MENU
    // =========================
    @FXML private StackPane contentArea;
    @FXML private ImageView mainMenuGreetingImage;
    @FXML private ImageView selectTypeImage;
    @FXML private ImageView helpMenuImage;
    @FXML private ImageView quitImage;

    // =========================
    // SHARED PANEL BACKGROUND
    // =========================
    @FXML private ImageView panelBackgroundImage;

    // =========================
    // HELP PANEL
    // =========================
    @FXML private ImageView closeImage;
    @FXML private ImageView prevImage;
    @FXML private ImageView nextImage;
    @FXML private ImageView helpImageView;
    @FXML private Label helpPageLabel;

    // =========================
    // VIRUS TYPE PANEL
    // =========================
    @FXML private ImageView imgEnvelopeType;
    @FXML private ImageView imgNonEnvelopeType;

    // =========================
    // ENVELOPED PANEL
    // =========================
    @FXML private ImageView imgEnvelope1;
    @FXML private ImageView imgEnvelope2;

    // =========================
    // NON-ENVELOPED PANEL
    // =========================
    @FXML private ImageView imgNonEnvelope1;
    @FXML private ImageView imgNonEnvelope2;

    // =========================
    // DATA
    // =========================
    private Image greetingImage;

    private final List<String> helpImages = Arrays.asList(
        "/images/help/help1.png",
        "/images/help/help2.png",
        "/images/help/help3.png",
        "/images/help/help4.png",
        "/images/help/help5.png"
    );

    private int helpIndex = 0;

    // =========================
    // INITIALIZE
    // =========================
    @FXML
    public void initialize() {
        loadGreetingImage();
        loadMainMenuButtonImages();
        loadPanelBackgroundImage();
        loadHelpButtonImages();
    }

    // =========================
    // MAIN MENU BUTTONS
    // =========================
    @FXML
    private void handleSelectType(ActionEvent event) {
        handleSelectTypeLogic();
    }

    @FXML
    private void handleSelectTypeImageClicked(MouseEvent event) {
        handleSelectTypeLogic();
    }

    private void handleSelectTypeLogic() {
        try {
            Parent panel = loadSubview("/fxml/VirusTypePanel.fxml");
            contentArea.getChildren().setAll(panel);
            loadPanelBackgroundImage();
            loadVirusTypeImages();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleHelp(ActionEvent event) {
        handleHelpLogic();
    }

    @FXML
    private void handleHelpImageClicked(MouseEvent event) {
        handleHelpLogic();
    }

    private void handleHelpLogic() {
        try {
            Parent panel = loadSubview("/fxml/HelpPanel.fxml");
            contentArea.getChildren().setAll(panel);
            helpIndex = 0;
            loadPanelBackgroundImage();
            loadHelpButtonImages();
            updateHelpSlide();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleQuit(ActionEvent event) {
        handleQuitLogic();
    }

    @FXML
    private void handleQuitImageClicked(MouseEvent event) {
        handleQuitLogic();
    }

    private void handleQuitLogic() {
        Platform.exit();
    }

    // =========================
    // VIRUS TYPE PANEL BUTTONS
    // =========================
    @FXML
    private void handleEnvelope(ActionEvent event) {
        handleEnvelopeLogic();
    }

    @FXML
    private void handleEnvelopeImageClicked(MouseEvent event) {
        handleEnvelopeLogic();
    }

    private void handleEnvelopeLogic() {
        try {
            Parent panel = loadSubview("/fxml/VirusEnvelopedPanel.fxml");
            contentArea.getChildren().setAll(panel);
            loadPanelBackgroundImage();
            loadEnvelopedPreviewImages();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleNonEnvelope(ActionEvent event) {
        handleNonEnvelopeLogic();
    }

    @FXML
    private void handleNonEnvelopeImageClicked(MouseEvent event) {
        handleNonEnvelopeLogic();
    }

    private void handleNonEnvelopeLogic() {
        try {
            Parent panel = loadSubview("/fxml/VirusNonEnvelopedPanel.fxml");
            contentArea.getChildren().setAll(panel);
            loadPanelBackgroundImage();
            loadNonEnvelopedPreviewImages();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // =========================
    // HELP PANEL BUTTONS
    // =========================
    @FXML
    private void handleClose(ActionEvent event) {
        handleCloseLogic();
    }

    @FXML
    private void handleCloseImageClicked(MouseEvent event) {
        handleCloseLogic();
    }

    private void handleCloseLogic() {
        showGreetingImage();
    }

    @FXML
    private void handleLeft(ActionEvent event) {
        handleLeftLogic();
    }

    @FXML
    private void handleLeftImageClicked(MouseEvent event) {
        handleLeftLogic();
    }

    private void handleLeftLogic() {
        if (helpIndex > 0) {
            helpIndex--;
            updateHelpSlide();
        }
    }

    @FXML
    private void handleNext(ActionEvent event) {
        handleNextLogic();
    }

    @FXML
    private void handleNextImageClicked(MouseEvent event) {
        handleNextLogic();
    }

    private void handleNextLogic() {
        if (helpIndex < helpImages.size() - 1) {
            helpIndex++;
            updateHelpSlide();
        }
    }

    private void updateHelpSlide() {
        setImage(helpImageView, helpImages.get(helpIndex));
        if (helpPageLabel != null) {
            helpPageLabel.setText((helpIndex + 1) + "/" + helpImages.size());
        }
    }

    // =========================
    // ENVELOPED VIRUS BUTTONS
    // =========================
    @FXML
    private void handleCovid(ActionEvent event) {
        handleCovidLogic(event);
    }

    @FXML
    private void handleCovidImageClicked(MouseEvent event) {
        handleCovidLogic(event);
    }

    private void handleCovidLogic(Event event) {
        openVirusInformation(event, VirusFactory.create("Covid"));
    }

    @FXML
    private void handleHIV(ActionEvent event) {
        handleHIVLogic(event);
    }

    @FXML
    private void handleHIVImageClicked(MouseEvent event) {
        handleHIVLogic(event);
    }

    private void handleHIVLogic(Event event) {
        openVirusInformation(event, VirusFactory.create("HIV"));
    }

    // =========================
    // NON-ENVELOPED VIRUS BUTTONS
    // =========================
    @FXML
    private void handleNonAdeno(ActionEvent event) {
        handleNonAdenoLogic(event);
    }

    @FXML
    private void handleNonAdenoImageClicked(MouseEvent event) {
        handleNonAdenoLogic(event);
    }

    private void handleNonAdenoLogic(Event event) {
        openVirusInformation(event, VirusFactory.create("Adeno"));
    }

    @FXML
    private void handlePolio(ActionEvent event) {
        handlePolioLogic(event);
    }

    @FXML
    private void handlePolioImageClicked(MouseEvent event) {
        handlePolioLogic(event);
    }

    private void handlePolioLogic(Event event) {
        openVirusInformation(event, VirusFactory.create("Polio"));
    }

    // =========================
    // GREETING IMAGE
    // =========================
    private void loadGreetingImage() {
        greetingImage = loadImage("/images/mainmenu/greeting.png");
        setImage(mainMenuGreetingImage, greetingImage);
    }

    private void showGreetingImage() {
        if (mainMenuGreetingImage != null) {
            setImage(mainMenuGreetingImage, greetingImage);
            contentArea.getChildren().setAll(mainMenuGreetingImage);
        }
    }

    // =========================
    // IMAGE SETUP
    // =========================
    private void loadMainMenuButtonImages() {
        setImage(selectTypeImage, "/images/buttons/main_select_type.png");
        setImage(helpMenuImage, "/images/buttons/main_help.png");
        setImage(quitImage, "/images/buttons/main_quit.png");
    }

    private void loadPanelBackgroundImage() {
        setImage(panelBackgroundImage, "/images/backgrounds/panel_background.png");
    }

    private void loadHelpButtonImages() {
        setImage(closeImage, "/images/buttons/nav_close.png");
        setImage(prevImage, "/images/buttons/nav_prev.png");
        setImage(nextImage, "/images/buttons/nav_next.png");
    }

    // =========================
    // VIRUS TYPE PANEL IMAGES
    // =========================
    private void loadVirusTypeImages() {
        setImage(imgEnvelopeType, "/virus_preview_images/preview_envelope.png");
        setImage(imgNonEnvelopeType, "/virus_preview_images/preview_nonenvelope.png");
    }

    // =========================
    // SPECIFIC VIRUS PANEL IMAGES
    // =========================
    private void loadEnvelopedPreviewImages() {
        setImage(imgEnvelope1, "/virus_preview_images/preview_covid19.png");
        setImage(imgEnvelope2, "/virus_preview_images/preview_hiv.png");
    }

    private void loadNonEnvelopedPreviewImages() {
        setImage(imgNonEnvelope1, "/virus_preview_images/preview_adeno.png");
        setImage(imgNonEnvelope2, "/virus_preview_images/preview_polio.png");
    }

    // =========================
    // LOADING FXML SUBVIEWS
    // =========================
    private Parent loadSubview(String fxmlPath) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
        loader.setController(this);
        return loader.load();
    }

    // =========================
    // OPEN VIRUS INFORMATION SCREEN
    // =========================
    private void openVirusInformation(Event event, Virus virus) {
        try {
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

            FXMLLoader loader = new FXMLLoader(
                getClass().getClassLoader().getResource("fxml/VirusInformation.fxml")
            );

            VirusInformationController controller = new VirusInformationController(virus);
            loader.setController(controller);

            Parent root = loader.load();
            stage.setTitle("VIRUS INFORMATION");
            stage.setScene(new Scene(root));
            stage.sizeToScene();
            stage.centerOnScreen();
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // =========================
    // IMAGE LOADER
    // =========================
    private void setImage(ImageView imageView, String path) {
        if (imageView != null) {
            imageView.setImage(loadImage(path));
        }
    }

    private void setImage(ImageView imageView, Image image) {
        if (imageView != null && image != null) {
            imageView.setImage(image);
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
