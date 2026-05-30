package virus;
import java.util.List;

import cell.HostCell;
import simulation.InfectionStep;
import javafx.scene.image.Image;
import javafx.scene.layout.StackPane;

public abstract class Virus extends StackPane {
    private VirusElement acidNucleic;
    private VirusElement capsid;
    private Image img;
    private String name;
    public Virus(String name, String image, VirusElement acidNucleic, VirusElement capsid){
        super();
        this.name = name;
        this.acidNucleic = acidNucleic;
        this.capsid = capsid;
        this.img = new Image(image);
        this.getChildren().add(acidNucleic);
        this.getChildren().add(capsid);
    }
    public Image getImg() {
		return img;
	}

	public VirusElement getAcidNucleic() {
		return acidNucleic;
	}

	public VirusElement getCapsid() {
		return capsid;
	}

	public String getName() {
		return name;
	}
	
	
}