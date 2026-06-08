package controller;

import java.io.IOException;
import java.net.URL;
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
import virus.VirusElement;
import virus.envelopedvirus.Covid19;
import virus.envelopedvirus.HivVirus;
import virus.nonenvelopedvirus.AdenoVirus;
import virus.nonenvelopedvirus.PolioVirus;

public class MainMenuController {

    // =========================
    // MAIN MENU
    // =========================
    @FXML private StackPane contentArea;
    @FXML private ImageView mainMenuGreetingImage;

    // =========================
    // HELP PANEL
    // =========================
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
    }

    // =========================
    // MAIN MENU BUTTONS
    // =========================
    @FXML
    private void handleSelectType(ActionEvent event) {
        try {
            Parent panel = loadSubview("/fxml/VirusTypePanel.fxml");
            contentArea.getChildren().setAll(panel);
            loadVirusTypeImages();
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
    // VIRUS TYPE PANEL BUTTONS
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
    // HELP PANEL BUTTONS
    // =========================
    @FXML
    private void handleClose(ActionEvent event) {
        showGreetingImage();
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
            helpImageView.setImage(loadImage(helpImages.get(helpIndex)));
        }
        if (helpPageLabel != null) {
            helpPageLabel.setText((helpIndex + 1) + "/" + helpImages.size());
        }
    }

    // =========================
    // ENVELOPED VIRUS BUTTONS
    // =========================
    @FXML
    private void handleCovid(ActionEvent event) {
        Virus virus = createCovidVirus();
        if (virus != null) {
            openVirusInformation(event, virus);
        }
    }

    @FXML
    private void handleHIV(ActionEvent event) {
        Virus virus = createHivVirus();
        if (virus != null) {
            openVirusInformation(event, virus);
        }
    }

    // =========================
    // NON-ENVELOPED VIRUS BUTTONS
    // =========================
    @FXML
    private void handleNonAdeno(ActionEvent event) {
        Virus virus = createAdenoVirus();
        if (virus != null) {
            openVirusInformation(event, virus);
        }
    }

    @FXML
    private void handlePolio(ActionEvent event) {
        Virus virus = createPolioVirus();
        if (virus != null) {
            openVirusInformation(event, virus);
        }
    }

    // =========================
    // GREETING IMAGE
    // =========================
    private void loadGreetingImage() {
        greetingImage = loadImage("/images/mainmenu/greeting.png");

        if (mainMenuGreetingImage != null && greetingImage != null) {
            mainMenuGreetingImage.setImage(greetingImage);
        }
    }

    private void showGreetingImage() {
        if (mainMenuGreetingImage != null) {
            if (greetingImage != null) {
                mainMenuGreetingImage.setImage(greetingImage);
            }
            contentArea.getChildren().setAll(mainMenuGreetingImage);
        }
    }

    // =========================
    // VIRUS TYPE PANEL IMAGES
    // =========================
    private void loadVirusTypeImages() {
        if (imgEnvelopeType != null) {
            imgEnvelopeType.setImage(loadImage("/virus_preview_images/preview_envelope.png"));
        }
        if (imgNonEnvelopeType != null) {
            imgNonEnvelopeType.setImage(loadImage("/virus_preview_images/preview_nonenvelope.png"));
        }
    }

    // =========================
    // SPECIFIC VIRUS PANEL IMAGES
    // =========================
    private void loadEnvelopedPreviewImages() {
        if (imgEnvelope1 != null) {
            imgEnvelope1.setImage(loadImage("/virus_preview_images/preview_covid19.png"));
        }
        if (imgEnvelope2 != null) {
            imgEnvelope2.setImage(loadImage("/virus_preview_images/preview_hiv.png"));
        }
    }

    private void loadNonEnvelopedPreviewImages() {
        if (imgNonEnvelope1 != null) {
            imgNonEnvelope1.setImage(loadImage("/virus_preview_images/preview_adeno.png"));
        }
        if (imgNonEnvelope2 != null) {
            imgNonEnvelope2.setImage(loadImage("/virus_preview_images/preview_polio.png"));
        }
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
    private void openVirusInformation(ActionEvent event, Virus virus) {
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
            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // =========================
    // IMAGE LOADER
    // =========================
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

    // =========================
    // VIRUS FACTORY METHODS
    // =========================
    private Virus createCovidVirus() {
        VirusElement acidNucleic = VirusElement.createVirusComponent("Covid/acidNucleic");
        VirusElement capsid = VirusElement.createVirusComponent("Covid/capsid");
        VirusElement eProtein = VirusElement.createVirusComponent("Covid/eProtein");
        VirusElement glycoProtein = VirusElement.createVirusComponent("Covid/glycoProtein");
        VirusElement lipidBilayer = VirusElement.createVirusComponent("Covid/lipidBilayer");
        VirusElement mProtein = VirusElement.createVirusComponent("Covid/mProtein");

        URL url = getClass().getResource("/virus_preview_images/preview_covid19.png");
        String covidPath = (url != null) ? url.toExternalForm() : null;

        return new Covid19("Covid",covidPath,acidNucleic,capsid,lipidBilayer,glycoProtein,eProtein,mProtein);
    }

    private Virus createHivVirus() {
        VirusElement acidNucleic = VirusElement.createVirusComponent("HIV/acidNucleic");
        VirusElement capsid = VirusElement.createVirusComponent("HIV/capsid");
        VirusElement glycoProtein = VirusElement.createVirusComponent("HIV/glycoProtein");
        VirusElement integrase = VirusElement.createVirusComponent("HIV/integrase");
        VirusElement lipidBilayer = VirusElement.createVirusComponent("HIV/lipidBilayer");
        VirusElement proteinMatrix = VirusElement.createVirusComponent("HIV/proteinMatrix");
        VirusElement reverseTranscriptase = VirusElement.createVirusComponent("HIV/reverseTranscriptase");
        VirusElement tat = VirusElement.createVirusComponent("HIV/tat");

        URL url = getClass().getResource("/virus_preview_images/preview_hiv.png");
        String hivPath = (url != null) ? url.toExternalForm() : null;

        return new HivVirus("HIV",hivPath,acidNucleic,capsid,lipidBilayer,glycoProtein,tat,integrase,reverseTranscriptase,proteinMatrix);
    }

    private Virus createAdenoVirus() {
        VirusElement acidNucleic = VirusElement.createVirusComponent("Adeno/acidNucleic");
        VirusElement capsid = VirusElement.createVirusComponent("Adeno/capsid");
        VirusElement hexon = VirusElement.createVirusComponent("Adeno/hexon");
        VirusElement fiber = VirusElement.createVirusComponent("Adeno/fiber");
        VirusElement pentonBase = VirusElement.createVirusComponent("Adeno/pentonBase");

        URL url = getClass().getResource("/virus_preview_images/preview_adeno.png");
        String adenoPath = (url != null) ? url.toExternalForm() : null;

        return new AdenoVirus("Adeno",adenoPath,acidNucleic,capsid,hexon,fiber,pentonBase);
    }

    private Virus createPolioVirus() {
        VirusElement acidNucleic = VirusElement.createVirusComponent("Polio/acidNucleic");
        VirusElement capsid = VirusElement.createVirusComponent("Polio/capsid");
        VirusElement vp1 = VirusElement.createVirusComponent("Polio/vp1");
        VirusElement vp2 = VirusElement.createVirusComponent("Polio/vp2");
        VirusElement vp3 = VirusElement.createVirusComponent("Polio/vp3");
        VirusElement vp4 = VirusElement.createVirusComponent("Polio/vp4");

        URL url = getClass().getResource("/virus_preview_images/preview_polio.png");
        String polioPath = (url != null) ? url.toExternalForm() : null;

        return new PolioVirus("Polio",polioPath,acidNucleic,capsid,vp1,vp2,vp3,vp4);
    }
}