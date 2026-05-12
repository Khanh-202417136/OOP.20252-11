import java.util.ArrayList;
import java.util.List;

public class VirusRepository {
    private List<Virus> envelopedViruses;
    private List<Virus> nonEnvelopedViruses;

    public VirusRepository() {
        envelopedViruses = new ArrayList<>();
        nonEnvelopedViruses = new ArrayList<>();
    }

    public List<Virus> getVirusesByCategory(String category) {
        if (category == null) {
            return new ArrayList<>();
        }

        if (category.equalsIgnoreCase("enveloped")) {
            return new ArrayList<>(envelopedViruses);
        } else if (category.equalsIgnoreCase("non-enveloped")
                || category.equalsIgnoreCase("non enveloped")) {
            return new ArrayList<>(nonEnvelopedViruses);
        }

        return new ArrayList<>();
    }

    public List<Virus> getAllViruses() {
        List<Virus> allViruses = new ArrayList<>();
        allViruses.addAll(envelopedViruses);
        allViruses.addAll(nonEnvelopedViruses);
        return allViruses;
    }
}