package controller.AttackController;

import cell.CellElement;
import controller.InfectionProcessController;
import javafx.animation.FadeTransition;
import javafx.animation.PauseTransition;
import javafx.animation.TranslateTransition;
import javafx.util.Duration;
import virus.Virus;
import virus.VirusElement;
import virus.envelopedvirus.HivVirus;
public class HIVAttackController extends InfectionProcessController {
    private HivVirus hiv;
    private VirusElement vesicle;

    public HIVAttackController(Virus virus) {
        super(virus);
        if (virus instanceof HivVirus) {
            this.hiv = (HivVirus) virus;
        }
    }

    @Override
    protected void handleStep2Animation() {
    if (hiv == null) return;
    for (VirusElement component : hiv.getFields().values()) {
        if (!component.equals(hiv.getAcidNucleic())) {
            FadeTransition fadeOut = new FadeTransition(Duration.seconds(0.5), component);
            fadeOut.setFromValue(1.0);
            fadeOut.setToValue(0.0);
            fadeOut.play();
            fadeOut.setOnFinished(e -> {
                javafx.application.Platform.runLater(() -> {
                    hiv.getChildren().remove(component);
                });
            });
        }
    }

    PauseTransition makeVesicle = new PauseTransition(Duration.seconds(0.6));
    makeVesicle.setOnFinished(e -> {
        vesicle = hiv.setVesicle(hiv, 150, 120);
        if (vesicle != null) {
            vesicle.setVisible(true);
            vesicle.setOpacity(1.0);
        }
        TranslateTransition movePartial = new TranslateTransition(Duration.seconds(1.5), hiv);
        movePartial.setByX(getCell().getLayoutX() - hiv.getLayoutX() - 250); // dừng trước nucleus
        movePartial.setByY(getCell().getLayoutY() - hiv.getLayoutY() +100);
        movePartial.play();
    });
    makeVesicle.play();
}
    @Override
    protected void handleStep3Animation() {
        if (hiv == null) return;

        if (vesicle != null) {
            FadeTransition fadeVesicle = new FadeTransition(Duration.seconds(0.5), vesicle);
            fadeVesicle.setFromValue(1.0);
            fadeVesicle.setToValue(0.0);
            fadeVesicle.play();
            fadeVesicle.setOnFinished(e -> {
                hiv.getChildren().remove(vesicle);
            });
        }

        PauseTransition waitFade = new PauseTransition(Duration.seconds(0.6));
        waitFade.setOnFinished(e -> {
            TranslateTransition enterNucleus = new TranslateTransition(Duration.seconds(1.5), hiv);
            enterNucleus.setByX(80);
            enterNucleus.setOnFinished(ev -> {
                hiv.fusionAttack(getCell());
                PauseTransition waitAttack = new PauseTransition(Duration.seconds(1.5));
                waitAttack.setOnFinished(ev2 -> {
                    hiv.attackNucleus(getCell(), hiv);
                });
                waitAttack.play();
            });

            enterNucleus.play();
        });
        waitFade.play();
    }
}