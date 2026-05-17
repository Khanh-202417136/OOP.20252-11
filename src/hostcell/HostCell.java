package hostcell;

import java.util.List;

public class HostCell {
    private String cellName;
    private List<String> receptorList;
    private boolean infected;

    public HostCell(String cellName, List<String> receptorList) {
        this.cellName = cellName;
        this.receptorList = receptorList;
        this.infected = false;
    }
    public String getCellName() {
        return cellName;
    }

    public List<String> getReceptorList() {
        return receptorList;
    }

    public boolean hasReceptor(String name) {
        return receptorList != null && receptorList.contains(name);
    }

    public void markInfected() {
        infected = true;
    }

    public boolean isInfected() {
        return infected;
    }
}