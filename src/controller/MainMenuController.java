package controller;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import virus.Virus;

public class MainMenuController {

    // Main menu root content area from TestMainMenu.fxml
    @FXML private StackPane contentArea;

    // HelpPanel.fxml controls
    @FXML private ImageView helpImageView;
    @FXML private Label helpPageLabel;

    // Optional image fields from subpanels if you add fx:id in FXML
    @FXML private ImageView imgEnveloped;
    @FXML private ImageView imgNonEnvelope1;
    @FXML private ImageView imgNonEnvelope2;
    @FXML private ImageView imgEnvelope1;
    @FXML private ImageView imgEnvelope2;

    private final List<String> helpImages = Arrays.asList(
        "/images/help/help1.png",
        "/images/help/help2.png",
        "/images/help/help3.png",
        "/images/help/help4.png",
        "/images/help/help5.png"
    );

    private int helpIndex = 0;

    // =========================
    // MAIN MENU BUTTONS
    // =========================

    @FXML
    private void handleSelectType(ActionEvent event) {
        try {
            Parent panel = loadSubview("/fxml/VirusTypePanel.fxml");
            contentArea.getChildren().setAll(panel);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleHelp(ActionEvent event) {
        try {
            Parent panel = loadSubview("/fxml/HelpPanel.fxml");
            contentArea.getChildren().setAll(panel);
            helpIndex = 0;
            updateHelpSlide();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleQuit(ActionEvent event) {
        Platform.exit();
    }

    // =========================
    // VIRUS TYPE PANEL
    // =========================

    @FXML
    private void handleEnvelope(ActionEvent event) {
        try {
            Parent panel = loadSubview("/fxml/VirusEnvelopedPanel.fxml");
            contentArea.getChildren().setAll(panel);
            loadEnvelopedPreviewImages();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleNonEnvelope(ActionEvent event) {
        try {
            Parent panel = loadSubview("/fxml/VirusNonEnvelopedPanel.fxml");
            contentArea.getChildren().setAll(panel);
            loadNonEnvelopedPreviewImages();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // =========================
    // HELP PANEL
    // =========================

    @FXML
    private void handleClose(ActionEvent event) {
        contentArea.getChildren().clear();
    }

    @FXML
    private void handleLeft(ActionEvent event) {
        if (helpIndex > 0) {
            helpIndex--;
            updateHelpSlide();
        }
    }

    @FXML
    private void handleNext(ActionEvent event) {
        if (helpIndex < helpImages.size() - 1) {
            helpIndex++;
            updateHelpSlide();
        }
    }

    private void updateHelpSlide() {
        if (helpImageView != null) {
            helpImageView.setImage(new Image(getClass().getResourceAsStream(helpImages.get(helpIndex))));
        }
        if (helpPageLabel != null) {
            helpPageLabel.setText((helpIndex + 1) + "/" + helpImages.size());
        }
    }

    // =========================
    // ENVELOPED VIRUS PANEL
    // =========================

    @FXML
    private void handleEnvelopeVirus1(ActionEvent event) {
        Virus virus = getEnvelopeVirus1();
        if (virus != null) {
            openVirusInformation(event, virus);
        }
    }

    @FXML
    private void handleEnvelopeVirus2(ActionEvent event) {
        Virus virus = getEnvelopeVirus2();
        if (virus != null) {
            openVirusInformation(event, virus);
        }
    }

    // =========================
    // NON-ENVELOPED VIRUS PANEL
    // =========================

    @FXML
    private void handleNonEnvelopeVirus1(ActionEvent event) {
        Virus virus = getNonEnvelopeVirus1();
        if (virus != null) {
            openVirusInformation(event, virus);
        }
    }

    @FXML
    private void handleNonEnvelopeVirus2(ActionEvent event) {
        Virus virus = getNonEnvelopeVirus2();
        if (virus != null) {
            openVirusInformation(event, virus);
        }
    }

    // =========================
    // NAVIGATION HELPERS
    // =========================

    private Parent loadSubview(String fxmlPath) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
        loader.setController(this);
        return loader.load();
    }

    private void openVirusInformation(ActionEvent event, Virus virus) {
        try {
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

            FXMLLoader loader = new FXMLLoader(getClass().getClassLoader()
                    .getResource("fxml/VirusInformation.fxml"));

            VirusInformationController controller = new VirusInformationController(virus);
            loader.setController(controller);

            Parent root = loader.load();
            stage.setTitle("VIRUS INFORMATION");
            stage.setScene(new Scene(root));
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // =========================
    // PLACEHOLDER IMAGE LOADERS
    // =========================

    private void loadEnvelopedPreviewImages() {
        if (imgEnvelope1 != null) {
            imgEnvelope1.setImage(loadImage("/images/virus/enveloped1.png"));
        }
        if (imgEnvelope2 != null) {
            imgEnvelope2.setImage(loadImage("/images/virus/enveloped2.png"));
        }

        // if your FXML still uses imgEnveloped for the first image
        if (imgEnveloped != null) {
            imgEnveloped.setImage(loadImage("/images/virus/enveloped1.png"));
        }
    }

    private void loadNonEnvelopedPreviewImages() {
        if (imgNonEnvelope1 != null) {
            imgNonEnvelope1.setImage(loadImage("/images/virus/nonenveloped1.png"));
        }
        if (imgNonEnvelope2 != null) {
            imgNonEnvelope2.setImage(loadImage("/images/virus/nonenveloped2.png"));
        }

        // if your FXML still uses imgEnveloped by mistake in the non-enveloped panel
        if (imgEnveloped != null) {
            imgEnveloped.setImage(loadImage("/images/virus/nonenveloped1.png"));
        }
    }

    private Image loadImage(String path) {
        try {
            return new Image(getClass().getResourceAsStream(path));
        } catch (Exception e) {
            return null;
        }
    }

    // =========================
    // MAP BUTTONS TO REAL VIRUS OBJECTS
    // Replace these with your real classes
    // =========================

    private Virus getEnvelopeVirus1() {
        // Example:
        // return new Chikungunya();
        System.out.println("Map EnvelopeVirus1 to a real Virus object.");
        return null;
    }

    private Virus getEnvelopeVirus2() {
        // Example:
        // return new HIV();
        System.out.println("Map EnvelopeVirus2 to a real Virus object.");
        return null;
    }

    private Virus getNonEnvelopeVirus1() {
        // Example:
        // return new Adenovirus();
        System.out.println("Map NonEnvelopeVirus1 to a real Virus object.");
        return null;
    }

    private Virus getNonEnvelopeVirus2() {
        // Example:
        // return new Poliovirus();
        System.out.println("Map NonEnvelopeVirus2 to a real Virus object.");
        return null;
    }
}