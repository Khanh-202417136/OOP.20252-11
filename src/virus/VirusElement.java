package virus;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class VirusElement extends ImageView {
    private final String name;
    private final String structure;
    private final String function;
    private final Image img;
    private static final String RESOURCE_BASE_PATH = "src/Resource/";
    public VirusElement(String name, String structure, String function, String imagePath){
        super(new Image(imagePath));
        this.name = name;
        this.structure = structure;
        this.function = function;
        this.img = this.getImage();
        this.setFitWidth(300);
        this.setFitHeight(200);
    }
    public static VirusElement createVirusComponent(String folderName) throws IOException{
        Path folderPath = Paths.get(RESOURCE_BASE_PATH, folderName);
        Path namePath = folderPath.resolve("name.txt");
        Path structurePath = folderPath.resolve("structure.txt");
        Path functionPath = folderPath.resolve("function.txt");
        Path imgPath = folderPath.resolve("image.png");

        String nameData = Files.exists(namePath) ? Files.readString(namePath) : null;
        String structureData = Files.exists(structurePath) ? Files.readString(structurePath) : null;
        String functionData = Files.exists(functionPath) ? Files.readString(functionPath) : null;
        String imgUri = imgPath.toUri().toString();
        return new VirusElement(nameData, structureData, functionData, imgUri);
    }
    public Image getImg(){
        return this.img;
    }
    public String getName(){
        return this.name;
    }
    public String toString(){
        return String.format("Name: %s\nStructure: %s\nFunction: %s\n",this.name,this.structure, this.function);
    }
}
