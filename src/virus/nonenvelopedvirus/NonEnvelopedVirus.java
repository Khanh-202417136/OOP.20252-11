package virus.nonenvelopedvirus;

import cell.CellElement;
import cell.HostCell;
import virus.Virus;
import virus.VirusElement;


public abstract class NonEnvelopedVirus extends Virus {
    public NonEnvelopedVirus(String name, String image, VirusElement acidNucleic, VirusElement capsid) {
        super(name, image, acidNucleic, capsid); 
    }
    public void penetrationAttack(HostCell hostCell){
        CellElement cellMembrane = hostCell.getMembrane();
        cellMembrane.setInfectionState(2);
    }
    public void attackNucleus(HostCell cell, Virus virus){
        cell.getChildren().add(virus);
        cell.getNucleus().setInfectionState(2);

    }
}