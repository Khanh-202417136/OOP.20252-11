package virus;
import java.util.HashMap;

import cell.CellElement;
import cell.HostCell;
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
    public HashMap<String,VirusElement> getFields(){
        HashMap<String, VirusElement> fieldsMap = new HashMap<>();
        fieldsMap.put("acidNucleic",this.getAcidNucleic());
        fieldsMap.put("capsid",this.getCapsid());
        return fieldsMap;
    }
      public void attackNucleus(HostCell cell, Virus virus){
        cell.getChildren().add(virus);
        cell.getNucleus().setInfectionState(CellElement.InfectionState.INFECTED);
    }
}