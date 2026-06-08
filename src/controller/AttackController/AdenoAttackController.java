package controller.AttackController;

import controller.InfectionProcessController;
import javafx.animation.FadeTransition;
import javafx.animation.PauseTransition;
import javafx.animation.TranslateTransition;
import javafx.application.Platform;
import javafx.util.Duration;
import virus.Virus;
import virus.VirusElement;
import virus.nonenvelopedvirus.AdenoVirus;

public class AdenoAttackController extends InfectionProcessController {

    private AdenoVirus adeno;
    private VirusElement vesicle;

    public AdenoAttackController(Virus virus) {
        super(virus);
        if (virus instanceof AdenoVirus) {
            this.adeno = (AdenoVirus) virus;
        }
    }

    @Override
    protected void handleStep2Animation() {
        if (adeno == null) return;

        for (VirusElement component : adeno.getFields().values()) {
            if (!component.equals(adeno.getAcidNucleic())) {
                FadeTransition fadeOut = new FadeTransition(Duration.seconds(0.5), component);
                fadeOut.setFromValue(1.0);
                fadeOut.setToValue(0.0);
                fadeOut.play();
                fadeOut.setOnFinished(e -> {
                    Platform.runLater(() -> adeno.getChildren().remove(component));
                });
            }
        }

        PauseTransition makeVesicle = new PauseTransition(Duration.seconds(0.6));
        makeVesicle.setOnFinished(e -> {
            vesicle = adeno.setVesicle(adeno, 150, 120);
            if (vesicle != null) {
                vesicle.setVisible(true);
                vesicle.setOpacity(1.0);
            }

            TranslateTransition movePartial = new TranslateTransition(Duration.seconds(1.5), adeno);
            movePartial.setByX(getCell().getLayoutX() - adeno.getLayoutX() - 150);
            movePartial.setByY(getCell().getLayoutY() - adeno.getLayoutY() + 100);
            adeno.penetrationAttack(getCell());

            movePartial.play();
        });
        makeVesicle.play();
    }

    @Override
    protected void handleStep3Animation() {
        if (adeno == null) return;

        if (vesicle != null) {
            FadeTransition fadeVesicle = new FadeTransition(Duration.seconds(0.5), vesicle);
            fadeVesicle.setFromValue(1.0);
            fadeVesicle.setToValue(0.0);
            fadeVesicle.play();
            fadeVesicle.setOnFinished(e -> {
                Platform.runLater(() -> adeno.getChildren().remove(vesicle));
            });
        }

        PauseTransition waitFade = new PauseTransition(Duration.seconds(0.6));
        waitFade.setOnFinished(e -> {

            TranslateTransition moveToCellMembrane = new TranslateTransition(Duration.seconds(1.5), adeno);
            moveToCellMembrane.setByX(80);

            moveToCellMembrane.setOnFinished(ev -> {

                PauseTransition waitAttack = new PauseTransition(Duration.seconds(1.5));
                waitAttack.setOnFinished(ev2 -> {
                    adeno.attackNucleus(getCell(), adeno);
                    getCell().setMouseTransparent(true);
                     adeno.setMouseTransparent(true);
                });
                waitAttack.play();
            });
            moveToCellMembrane.play();
        });
        waitFade.play();
    }
}