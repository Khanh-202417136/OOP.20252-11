package cell;

import java.io.IOException;
import java.util.List;
import javafx.scene.layout.StackPane;
public class HostCell extends StackPane{
    private final CellElement spikes;
    private final CellElement membrane;
    public HostCell(CellElement spikes, CellElement membrane){
        super();
        this.spikes = spikes;
        this.membrane = membrane;
        this.setPrefSize(170, 120);
        this.getChildren().addAll(membrane, spikes);
    }
    public static HostCell createCell() throws IOException{
        CellElement spikes = CellElement.createCellElement("Cell/Spikes");
        CellElement membrane = CellElement.createCellElement("Cell/Membrane");
        return new HostCell(spikes, membrane);
    }
    public CellElement getSpikes(){
        return spikes;
    }
    public CellElement getMembrane(){
        return membrane;
    }

}