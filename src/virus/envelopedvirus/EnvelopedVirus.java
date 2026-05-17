package virus.envelopedvirus;
import java.util.List;

import hostcell.HostCell;
import virus.Virus;

public abstract class EnvelopedVirus extends Virus {
    private String envelopeDescription;
    private List<String> glycoproteins;
    private String receptorName;

    public EnvelopedVirus(String name,
                          String nucleicAcidType,
                          String capsidDescription,
                          List<String> components,
                          String envelopeDescription,
                          List<String> glycoproteins,
                          String receptorName) {
        super(name, nucleicAcidType, capsidDescription, true, components);
        this.envelopeDescription = envelopeDescription;
        this.glycoproteins = glycoproteins;
        this.receptorName = receptorName;
    }

    public String getEnvelopeDescription() {
        return envelopeDescription;
    }

    public List<String> getGlycoproteins() {
        return glycoproteins;
    }

    public String getReceptorName() {
        return receptorName;
    }

    public void bindToReceptor(HostCell host) {
        System.out.println(getName() + " binds to receptor " + receptorName +
                           " on host cell " + host.getCellName() + ".");
    }

    public void fuseOrEnter(HostCell host) {
        System.out.println(getName() + " fuses with or enters host cell " +
                           host.getCellName() + ".");
    }

    public void injectNucleicAcid(HostCell host) {
        System.out.println(getName() + " injects " + getNucleicAcidType() +
                           " into host cell " + host.getCellName() + ".");
    }

    @Override
    public String getVirusType() {
        return "Enveloped";
    }

    @Override
    public void infect(HostCell host) {
        bindToReceptor(host);
        fuseOrEnter(host);
        injectNucleicAcid(host);
        host.markInfected();
    }
}