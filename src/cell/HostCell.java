package cell;

import javafx.scene.layout.StackPane;

public class HostCell extends StackPane {
    private final CellElement nucleus; // Đã đổi tên biến cho chuẩn
    private final CellElement membrane;

    public HostCell(CellElement nucleus, CellElement membrane) {
        super();
        this.nucleus = nucleus;
        this.membrane = membrane;
        
        // Nới rộng cái khung chứa tổng lên 490 để không bị kích ứng tràn viền
        this.setPrefSize(490, 490);
        this.setMinSize(490, 490);
        this.setMaxSize(490, 490);
        
        membrane.setScaleX(1.4);
        membrane.setScaleY(1.4);
        
        this.getChildren().addAll(membrane, nucleus);
    }
    public static HostCell createCell() {
        // SỬA TÊN TỪ "Cell/..." THÀNH "HostCell/..."
        CellElement nucleus = CellElement.createCellElement("HostCell/Nucleus");
        CellElement membrane = CellElement.createCellElement("HostCell/Membrane");
        return new HostCell(nucleus, membrane);
    }

    public CellElement getNucleus() {
        return nucleus;
    }

    public CellElement getMembrane() {
        return membrane;
    }
}