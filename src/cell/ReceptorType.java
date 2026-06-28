package cell;

public enum ReceptorType {
    ACE2("ACE2 (Angiotensin-Converting Enzyme 2)"),
    NRP1("NRP1 (Neuropilin-1)"),
    CD4("CD4 (Cluster of Differentiation 4)"),
    CCR5("CCR5 (Chemokine Receptor)"),
    CXCR4("CXCR4"),
    SIALIC_ACID("Sialic Acid"),
    EGFR("EGFR (Epidermal Growth Factor Receptor)"),
    NONE("None / Generic");

    private final String displayName;

    ReceptorType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    @Override
    public String toString() {
        return displayName; 
    }
}