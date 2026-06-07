package cell;

import javafx.scene.layout.StackPane;

public class HostCell extends StackPane {
    private final CellElement nucleus; // Đã đổi tên biến cho chuẩn
    private final CellElement membrane;

    public HostCell(CellElement nucleus, CellElement membrane) {
        super();
        this.nucleus = nucleus;
        this.membrane = membrane;
        this.setPrefSize(170, 120);
        // Add màng trước (nằm dưới), nhân sau (nằm trên)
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