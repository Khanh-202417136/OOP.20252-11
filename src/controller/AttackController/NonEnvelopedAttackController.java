package controller.AttackController;

import cell.CellElement;
import cell.HostCell;
import cell.ReceptorType;
import virus.Virus;

public abstract class NonEnvelopedAttackController extends InfectionProcessController {

    public NonEnvelopedAttackController(Virus virus) {
        super(virus); // 
    }

    @Override
    protected HostCell initHostCell() {
        // 
        return new HostCell(
            CellElement.createCellElement("HostCell/Nucleus"),
            CellElement.createCellElement("HostCell/Membrane"),
            ReceptorType.NONE
        );
    }
}