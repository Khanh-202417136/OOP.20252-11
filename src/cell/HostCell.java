package cell;

import javafx.scene.layout.StackPane;

public class HostCell extends StackPane {
    private final CellElement nucleus;
    private final CellElement membrane;
    public HostCell(CellElement nucleus, CellElement membrane) {
        super();
        this.nucleus = nucleus;
        this.membrane = membrane;
        this.setPrefSize(490, 490);
        this.setMinSize(490, 490);
        this.setMaxSize(490, 490);
        membrane.setScaleX(1.6);
        membrane.setScaleY(1.6);
        nucleus.setScaleX(0.5);
        nucleus.setScaleY(0.5);
        this.getChildren().addAll(membrane, nucleus);
    }
    public static HostCell createCell() {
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