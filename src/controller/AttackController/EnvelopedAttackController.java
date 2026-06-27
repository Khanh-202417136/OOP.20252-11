package controller.AttackController;

import cell.CellElement;
import cell.HostCell;
import cell.ReceptorType;
import javafx.animation.TranslateTransition;
import javafx.scene.control.TextArea;
import javafx.util.Duration;
import virus.Virus;

public abstract class EnvelopedAttackController extends InfectionProcessController  {

    protected ReceptorType selectedReceptor;

    public EnvelopedAttackController(Virus virus, ReceptorType receptor) {
        super(virus); 
        this.selectedReceptor = receptor; 
    }

    @Override
    protected HostCell initHostCell() {
        return new HostCell(
            CellElement.createCellElement("HostCell/Nucleus"),
            CellElement.createCellElement("HostCell/Membrane"),
            this.selectedReceptor
        );
    }
    public void playRejectionAnimation(Virus virus, TextArea descriptionArea, ReceptorType cellReceptor) {
        TranslateTransition shake = new TranslateTransition(Duration.millis(100), virus);
        shake.setByX(-15);
        shake.setCycleCount(6);
        shake.setAutoReverse(true);
        shake.setOnFinished(e -> {
            descriptionArea.setText("[FAILED] Infection failed! Glycoprotein does not match the " 
                        + cellReceptor.getDisplayName() + " receptor. The virus was rejected.");
        });
        shake.play();
    }

}