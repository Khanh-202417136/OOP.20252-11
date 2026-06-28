package virus.envelopedvirus;

import java.util.HashMap;
import cell.CellElement;
import cell.HostCell;
import virus.Vesicle;
import virus.VirusElement;

public class HivVirus extends EnvelopedVirus implements Vesicle {
    private VirusElement tat;
    private VirusElement integrase;
    private VirusElement reverseTranscriptase;
    private VirusElement proteinMatrix;
    public HivVirus(String name, String image, VirusElement acidNucleic, VirusElement capsid, 
                    VirusElement lipidBilayer, VirusElement glycoProtein, 
                    VirusElement tat, VirusElement integrase, 
                    VirusElement reverseTranscriptase, VirusElement proteinMatrix) {
        super(name, image, acidNucleic, capsid, lipidBilayer, glycoProtein);
        this.tat = tat;
        this.integrase = integrase;
        this.reverseTranscriptase = reverseTranscriptase;
        this.proteinMatrix = proteinMatrix;
        this.getChildren().addAll(tat, integrase, reverseTranscriptase, proteinMatrix);
    }
    @Override
    public void fusionAttack(HostCell cell) {
        CellElement nucleus = cell.getNucleus();
        nucleus.setInfectionState(CellElement.InfectionState.INFECTING);
    }
    @Override
    public HashMap<String, VirusElement> getFields() {
        HashMap<String, VirusElement> fieldValues = super.getFields();

        fieldValues.put("tat", this.tat);
        fieldValues.put("integrase", this.integrase);
        fieldValues.put("reverseTranscriptase", this.reverseTranscriptase);
        fieldValues.put("proteinMatrix", this.proteinMatrix);

        return fieldValues;
    }
    public VirusElement getTat() {
        return tat;
    }
    public VirusElement getIntegrase() {
        return integrase;
    }
    public VirusElement getReverse() {
        return reverseTranscriptase;
    }
    public VirusElement getProteinMatrix() {
        return proteinMatrix;
    }
    public boolean canInfect(cell.ReceptorType targetReceptor) {
        return targetReceptor == cell.ReceptorType.CD4 || targetReceptor == cell.ReceptorType.CXCR4;
    }
    @Override
    public cell.ReceptorType getDefaultReceptor() {
        return cell.ReceptorType.CD4;
    }
    
}