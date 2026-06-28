package virus.envelopedvirus;
import java.util.HashMap;

import cell.CellElement;
import cell.HostCell;
import virus.VirusElement;

public class Covid19 extends EnvelopedVirus {
    private VirusElement eProtein;
    private VirusElement mProtein;
    public Covid19(String name, String image, VirusElement acidNucleic, VirusElement capsid, VirusElement lipidBilayer, VirusElement glycoProtein, VirusElement eProtein, VirusElement mProtein) {
        super(name, image, acidNucleic, capsid, lipidBilayer, glycoProtein);
        this.eProtein = eProtein;
        this.mProtein = mProtein;
        this.getChildren().addAll(eProtein, mProtein);
    }
    public void fusionAttack(HostCell cell){
        CellElement membrane = cell.getMembrane();
        membrane.setInfectionState(CellElement.InfectionState.INFECTING);
    }
    public HashMap<String, VirusElement> getFields() {
		HashMap<String, VirusElement> fieldValues = super.getFields();
		fieldValues.put("lipidBilayer", getLipidBilayer());
		fieldValues.put("glycoProtein", getGlycoProtein());

		fieldValues.put("eProtein", eProtein);
		fieldValues.put("mProtein", mProtein);

		return fieldValues;
	}
    public boolean canInfect(cell.ReceptorType targetReceptor) {
        return targetReceptor == cell.ReceptorType.ACE2 || targetReceptor == cell.ReceptorType.NRP1;
    }
    public cell.ReceptorType getDefaultReceptor() {
        return cell.ReceptorType.ACE2;
    }



}
