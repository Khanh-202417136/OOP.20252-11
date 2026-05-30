package virus.envelopedvirus;

import java.util.HashMap;
import cell.CellElement;
import cell.HostCell;
import virus.VirusElement;

public class HivVirus extends EnvelopedVirus {
    // 4 thuộc tính riêng biệt bám sát theo Class Diagram của bạn
    private VirusElement tat;
    private VirusElement integrase;
    private VirusElement reverseTranscriptase;
    private VirusElement proteinMatrix;

    // Constructor nhận đầy đủ các tham số từ cha đến con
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
        CellElement membrane = cell.getMembrane();
        membrane.setInfectionState(1);
    }
    @Override
    public HashMap<String, VirusElement> getFields() {
        // super.getFields() lúc này đã bao gồm: acidNucleic, capsid, lipidBilayer, glycoProtein
        HashMap<String, VirusElement> fieldValues = super.getFields();

        // Bạn CHỈ CẦN ném thêm 4 thuộc tính đặc trưng của riêng con HIV vào đây thôi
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
}