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

    public VirusElement getLipidBilayer(){
        return lipidBilayer;
    }
    public VirusElement getGlycoProtein(){
        return glycoProtein;
    }
    public abstract boolean canInfect(cell.ReceptorType targetReceptor);
    public abstract void fusionAttack(HostCell hostCell);
    public abstract cell.ReceptorType getDefaultReceptor();
}