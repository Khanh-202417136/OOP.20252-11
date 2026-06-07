package virus.nonenvelopedvirus;
import java.util.HashMap;

import virus.Vesicle;
import virus.VirusElement;

public class AdenoVirus extends NonEnvelopedVirus implements Vesicle{
    private VirusElement pentonBase;
    private VirusElement hexon;
    private VirusElement fiber;
    public AdenoVirus(String name, String image, VirusElement acidNucleic, VirusElement capsid, 
                      VirusElement hexon, VirusElement fiber, VirusElement pentonBase) {
        super(name, image, acidNucleic, capsid);
        this.hexon = hexon;
        this.fiber = fiber;
        this.pentonBase = pentonBase;
        this.getChildren().addAll(hexon, fiber, pentonBase);
    }
    @Override
    public HashMap<String, VirusElement> getFields() {
        HashMap<String, VirusElement> fieldValues = super.getFields();

        fieldValues.put("hexon", this.hexon);
        fieldValues.put("fiber", this.fiber);
        fieldValues.put("pentonBase", this.pentonBase);

        return fieldValues;
    }
    public VirusElement getFiber() {
        return fiber;
    }
    public VirusElement getPentonBase() {
        return pentonBase;
    }

    public VirusElement getHexon() {
        return hexon;
    }
}
