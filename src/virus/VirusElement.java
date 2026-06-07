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
   
    // ĐÃ SỬA: Đổi "Virus/" thành "VirusData/" để khớp hoàn toàn với thư mục mới
    private static final String RESOURCE_BASE_PATH = "VirusData/";
    
    public VirusElement(String name, String structure, String function, String imagePath) {
        // Kiểm tra null an toàn trước khi nạp ảnh
        super(imagePath != null ? new Image(imagePath) : null);
        this.name = name;
        this.structure = structure;
        this.function = function;
        this.img = this.getImage();
        
        // Setup kích thước mặc định cho ảnh bộ phận
        this.setFitWidth(300);
        this.setFitHeight(200);
    }
    
    public static VirusElement createVirusComponent(String folderName) {
        // Tự động nối đường dẫn: "VirusData/" + "Covid/acidNucleic" + "/"
        String basePath = RESOURCE_BASE_PATH + folderName + "/";

        // Lấy dữ liệu Text bằng Stream
        String nameData = readTextResource(basePath + "name.txt");
        String structureData = readTextResource(basePath + "structure.txt");
        String functionData = readTextResource(basePath + "function.txt");

        // Lấy URL của hình ảnh
        URL imgUrl = VirusElement.class.getClassLoader().getResource(basePath + "image.png");
        String imgUri = (imgUrl != null) ? imgUrl.toExternalForm() : null;
        
        // Báo lỗi ra Console nếu bị thiếu ảnh để dễ debug
        if (imgUri == null) {
            System.out.println("CẢNH BÁO [VirusElement]: Không tìm thấy ảnh tại đường dẫn -> " + basePath + "image.png");
        }

        return new VirusElement(nameData, structureData, functionData, imgUri);
    }
    
    // Hàm hỗ trợ đọc file text từ Classpath, ép kiểu UTF_8 để không bị lỗi font Tiếng Việt / Ký tự lạ
    private static String readTextResource(String filePath) {
        try (InputStream is = VirusElement.class.getClassLoader().getResourceAsStream(filePath)) {
            if (is != null) {
                return new String(is.readAllBytes(), StandardCharsets.UTF_8);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null; // Trả về null nếu không tìm thấy file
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