package virus;
import java.util.List;

import hostcell.HostCell;
import simulation.InfectionStep;
import javafx.scene.image.Image;
import javafx.scene.layout.StackPane;

public abstract class Virus {
    private String name;
    private String nucleicAcidType;
    private String capsidDescription;
    private boolean hasEnvelope;
    private List<String> components;

    public Virus(String name, String nucleicAcidType, String capsidDescription,
                 boolean hasEnvelope, List<String> components) {
        this.name = name;
        this.nucleicAcidType = nucleicAcidType;
        this.capsidDescription = capsidDescription;
        this.hasEnvelope = hasEnvelope;
        this.components = components;
    }
    public String getName() { return name; }
    public String getNucleicAcidType() { return nucleicAcidType; }
    public String getCapsidDescription() { return capsidDescription; }
    public boolean hasEnvelope() { return hasEnvelope; }
    public List<String> getComponents() { return components; }

    public String getStructureDescription() {
        return "Capsid: " + capsidDescription + ", Nucleic Acid: " + nucleicAcidType;
    }

    public abstract List<InfectionStep> createInfectionSteps(HostCell host);
    public abstract void infect(HostCell host);
    public abstract String getVirusType();
    @Override
    public String toString() {
        return name;
    }
}