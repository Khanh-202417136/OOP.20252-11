package virus.nonenvelopedvirus;
import java.util.HashMap;

import virus.Vesicle;
import virus.VirusElement;
public class PolioVirus extends NonEnvelopedVirus implements Vesicle {
    private VirusElement vp1;
    private VirusElement vp2;
    private VirusElement vp3;
    private VirusElement vp4;
    public PolioVirus(String name, String image, VirusElement acidNucleic, VirusElement capsid, 
                      VirusElement vp1, VirusElement vp2, VirusElement vp3, VirusElement vp4) {
        super(name, image, acidNucleic, capsid);
        this.vp1 = vp1;
        this.vp2 = vp2;
        this.vp3 = vp3;
        this.vp4 = vp4;
        this.getChildren().addAll(vp1, vp2, vp3, vp4);
    }
    @Override
    public HashMap<String, VirusElement> getFields() {
        HashMap<String, VirusElement> fieldValues = super.getFields();
        fieldValues.put("vp1", this.vp1);
        fieldValues.put("vp2", this.vp2);
        fieldValues.put("vp3", this.vp3);
        fieldValues.put("vp4", this.vp4);

        return fieldValues;
    }
    public VirusElement getVp1() {
        return vp1;
    }
    public VirusElement getVp2() {
        return vp2;
    }
    public VirusElement getVp3() {
        return vp3;
    }
    public VirusElement getVp4() {
        return vp4;
    }
}