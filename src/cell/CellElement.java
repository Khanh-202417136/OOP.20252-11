package cell;

import java.net.URL;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class CellElement extends ImageView {
    private final Image uninfectedImg;
    private final Image infectingImg;
    private final Image infectedImg;
    private InfectionState currentState = InfectionState.UNINFECTED;
    public enum InfectionState {
        UNINFECTED, // 
        INFECTING,  // 
        INFECTED    // 
    }
    public CellElement(Image uninfectedImg, Image infectingImg, Image infectedImg) {
        this.uninfectedImg = uninfectedImg;
        this.infectingImg = infectingImg;
        this.infectedImg = infectedImg;
        this.setImage(this.uninfectedImg);
    }
    public static CellElement createCellElement(String folderName) {
        String basePath = folderName + "/";
        ClassLoader loader = CellElement.class.getClassLoader();

        URL uninfectedUrl = loader.getResource(basePath + "uninfected.png");
        URL infectingUrl = loader.getResource(basePath + "infecting.png");
        URL infectedUrl = loader.getResource(basePath + "infected.png");
        
        Image uninfectedImgData = (uninfectedUrl != null) ? new Image(uninfectedUrl.toExternalForm()) : null;
        Image infectingImgData = (infectingUrl != null) ? new Image(infectingUrl.toExternalForm()) : null;
        Image infectedImgData = (infectedUrl != null) ? new Image(infectedUrl.toExternalForm()) : null;

        return new CellElement(uninfectedImgData, infectingImgData, infectedImgData);
    }

    public void setInfectionState(InfectionState state) {
        this.currentState = state;
        
        switch (state) {
            case UNINFECTED:
                this.setImage(this.uninfectedImg);
                break;
            case INFECTING:
                this.setImage(this.infectingImg);
                break;
            case INFECTED:
                this.setImage(this.infectedImg);
                break;
        }
    }

    public InfectionState getInfectionState() {
        return this.currentState;
    }

    public boolean getIsInfected() {
        return this.currentState != InfectionState.UNINFECTED;
    }
}