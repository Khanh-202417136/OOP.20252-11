package cell;

import javafx.scene.layout.StackPane;

public class HostCell extends StackPane {
    private final CellElement nucleus;
    private final CellElement membrane;
    public HostCell(CellElement nucleus, CellElement membrane) {
        super();
        this.nucleus = nucleus;
        this.membrane = membrane;
        this.setPrefSize(170, 120);

        membrane.setScaleX(1.2);
        membrane.setScaleY(1.2);
        nucleus.setScaleX(0.2);
        nucleus.setScaleY(0.2);
        this.setPickOnBounds(false);//
        membrane.setMouseTransparent(true);//
        nucleus.setMouseTransparent(true);//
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