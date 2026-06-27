package cell;

import javafx.scene.layout.StackPane;

public class HostCell extends StackPane {
    private final CellElement nucleus;
    private final CellElement membrane;
    private final ReceptorType receptor; 
    public HostCell(CellElement nucleus, CellElement membrane, ReceptorType receptor) {
        super();
        this.nucleus = nucleus;
        this.membrane = membrane;
        this.receptor = receptor;
        this.setPrefSize(170, 120);

        membrane.setScaleX(1.2);
        membrane.setScaleY(1.2);
        nucleus.setScaleX(0.2);
        nucleus.setScaleY(0.2);
        this.setPickOnBounds(false);
        membrane.setMouseTransparent(true);
        nucleus.setMouseTransparent(true);
        this.getChildren().addAll(membrane, nucleus);
    }
    public ReceptorType getReceptor() {
        return receptor;
    }

    public CellElement getNucleus() {
        return nucleus;
    }

    public CellElement getMembrane() {
        return membrane;
    }
}