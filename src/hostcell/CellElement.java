package hostcell;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
public class CellElement extends ImageView{
    private final Image uninfectedImg;
    private final Image infectingImg;
    private final Image infectedImg;

    private static final String RESOURCE_BASE_PATH = "src/Resource/";
    private int infectionState =0;
    public CellElement(Image uninfectedImg, Image infectingImg, Image infectedImg){
        this.uninfectedImg = uninfectedImg;
        this.infectingImg = infectingImg;
        this.infectedImg = infectedImg;
        this.setImage(this.uninfectedImg);
    }
    public static CellElement createCellElement(String folderName) throws IOException{
        Path folderPath = Paths.get(RESOURCE_BASE_PATH, folderName);
        Path uninfectedPath = folderPath.resolve("uninfected.png");
        Path infectingPath = folderPath.resolve("infecting.png");
        Path infectedPath = folderPath.resolve("infected.png");
        Image uninfectedImgData = Files.exists(uninfectedPath) ? new Image(uninfectedPath.toUri().toString()) : null;
        Image infectingImgData = Files.exists(infectingPath) ? new Image(infectingPath.toUri().toString()) : null;
        Image infectedImgData = Files.exists(infectedPath) ? new Image(infectedPath.toUri().toString()) : null;

        return new CellElement(uninfectedImgData, infectingImgData,infectedImgData);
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
