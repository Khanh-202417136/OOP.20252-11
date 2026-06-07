package cell;

import java.net.URL;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class CellElement extends ImageView {
    private final Image uninfectedImg;
    private final Image infectingImg;
    private final Image infectedImg;
    private int infectionState = 0;

    public CellElement(Image uninfectedImg, Image infectingImg, Image infectedImg) {
        this.uninfectedImg = uninfectedImg;
        this.infectingImg = infectingImg;
        this.infectedImg = infectedImg;
        this.setImage(this.uninfectedImg);
    }

    public static CellElement createCellElement(String folderName) {
        // Dùng đường dẫn tương đối từ Classpath (ví dụ: "Cell/Membrane/")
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

    public void setInfectionState(int state) {
        this.infectionState = state;
        switch (state) {
            case 0:
                this.setImage(this.uninfectedImg);
                break;
            case 1:
                this.setImage(this.infectingImg);
                break;
            case 2:
                this.setImage(this.infectedImg);
                break;
            default:
                this.setImage(this.uninfectedImg);
                break;
        }
    }

    public int getInfectionState() {
        return this.infectionState;
    }

    public boolean getIsInfected() {
        return this.infectionState > 0;
    }
}