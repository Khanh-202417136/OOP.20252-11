package virus.nonevelopedvirus;
import java.util.List;

import hostcell.HostCell;
import virus.Virus;

public abstract class NonEnvelopedVirus extends Virus {
    private String releaseMechanism;

    public NonEnvelopedVirus(String name,String nucleicAcidType, String capsidDescription,List<String> components, String releaseMechanism) {
        super(name, nucleicAcidType, capsidDescription, false, components);
        this.releaseMechanism = releaseMechanism;
    }

    public String getReleaseMechanism() {
        return releaseMechanism;
    }

    public void attachToHost(HostCell host) {
        System.out.println(getName() + " attaches to host cell " + host.getCellName() + ".");
    }

    public void dissolveCapsid() {
        System.out.println(getName() + " dissolves its capsid.");
    }

    public void releaseNucleicAcid(HostCell host) {
        System.out.println(getName() + " releases " + getNucleicAcidType() + " directly into host cell " + host.getCellName() + ".");
    }

    @Override
    public String getVirusType() {
        return "Non-enveloped";
    }

    @Override
    public void infect(HostCell host) {
        attachToHost(host);
        dissolveCapsid();
        releaseNucleicAcid(host);
        host.markInfected();
    }
}