package virus;

import cell.CellElement;

public interface Vesicle {
    default CellElement setVesicle(Virus virus, double width, double height) {
        try {
            CellElement vesicle = CellElement.createCellElement("Cell/Membrane");
            vesicle.setFitWidth(width);
            vesicle.setFitHeight(height);
            virus.getChildren().add(vesicle);
            return vesicle;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}