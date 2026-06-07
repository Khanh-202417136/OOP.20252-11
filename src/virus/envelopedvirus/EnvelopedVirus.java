package virus.envelopedvirus;

import cell.HostCell;
import virus.Virus;
import virus.VirusElement;

public abstract class EnvelopedVirus extends Virus {
    private VirusElement lipidBilayer;
    private VirusElement glycoProtein;
    public EnvelopedVirus(String name, String image, VirusElement acidNucleic, VirusElement capsid, VirusElement lipidBilayer, VirusElement glycoProtein) {
        super(name, image, acidNucleic, capsid); 
        this.lipidBilayer = lipidBilayer;
        this.glycoProtein = glycoProtein;
    }
    public void attackNucleus(HostCell cell, Virus virus){
        cell.getChildren().add(virus);
        cell.getNucleus().setInfectionState(2);
    }
    public VirusElement getLipidBilayer(){
        return lipidBilayer;
    }
    public VirusElement getGlycoProtein(){
        return glycoProtein;
    }
    public abstract void fusionAttack(HostCell hostCell);
}