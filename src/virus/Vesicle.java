package virus;


public interface Vesicle {
    default VirusElement setVesicle(Virus virus, double width, double height) {
        try {
            VirusElement vesicle = VirusElement.createVirusComponent("Vesicle");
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