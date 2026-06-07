package virus;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.charset.StandardCharsets;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class VirusElement extends ImageView {
    private final String name;
    private final String structure;
    private final String function;
    private final Image img;
   
    private static final String RESOURCE_BASE_PATH = "VirusData/";
    
    public VirusElement(String name, String structure, String function, String imagePath) {
        super(imagePath != null ? new Image(imagePath) : null);
        this.name = name;
        this.structure = structure;
        this.function = function;
        this.img = this.getImage();
        
        this.setFitWidth(170);
        this.setFitHeight(120);
    }
    
    public static VirusElement createVirusComponent(String folderName) {
        String basePath = RESOURCE_BASE_PATH + folderName + "/";

        String nameData = readTextResource(basePath + "name.txt");
        String structureData = readTextResource(basePath + "structure.txt");
        String functionData = readTextResource(basePath + "function.txt");

        URL imgUrl = VirusElement.class.getClassLoader().getResource(basePath + "image.png");
        String imgUri = (imgUrl != null) ? imgUrl.toExternalForm() : null;
        
        if (imgUri == null) {
            System.out.println("CẢNH BÁO [VirusElement]: Không tìm thấy ảnh tại đường dẫn -> " + basePath + "image.png");
        }

        return new VirusElement(nameData, structureData, functionData, imgUri);
    }
    
    private static String readTextResource(String filePath) {
        try (InputStream is = VirusElement.class.getClassLoader().getResourceAsStream(filePath)) {
            if (is != null) {
                return new String(is.readAllBytes(), StandardCharsets.UTF_8);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null; 
    }
    
    public Image getImg() {
        return this.img;
    }
    
    public String getName() {
        return this.name;
    }
    
    @Override
    public String toString() {
        return String.format("Name: %s\nStructure: %s\nFunction: %s\n", this.name, this.structure, this.function);
    }
}