package controller.AttackController;

import controller.InfectionProcessController;
import javafx.animation.FadeTransition;
import javafx.animation.PauseTransition;
import javafx.animation.SequentialTransition;
import javafx.animation.TranslateTransition;
import javafx.util.Duration;
import virus.Virus;
import virus.VirusElement;
import virus.envelopedvirus.Covid19;

public class CovidAttackController extends InfectionProcessController {

    private Covid19 covid;

    public CovidAttackController(Virus virus) {
        super(virus);
        if (virus instanceof Covid19) {
            this.covid = (Covid19) virus;
        }
    }
    @Override
    protected void handleStep2Animation() {

        if (covid == null) return;
        TranslateTransition moveCloser = new TranslateTransition(Duration.seconds(1.2), covid);
        moveCloser.setByX(80);
        moveCloser.setByY(0);
        moveCloser.setOnFinished(e -> {
            covid.fusionAttack(getCell());
        });

        moveCloser.play();
    }
    @Override
    protected void handleStep3Animation() {
        if (covid == null) return;
        for (VirusElement component : covid.getFields().values()) {
            if (!component.equals(covid.getAcidNucleic())) {
                FadeTransition fadeOut = new FadeTransition(Duration.seconds(0.01), component);
                fadeOut.setFromValue(2);
                fadeOut.setToValue(0.0);
                fadeOut.play();
                fadeOut.setOnFinished(e -> {
                    covid.getChildren().remove(component);
                });
            }
        }
        TranslateTransition enterNucleus = new TranslateTransition(Duration.seconds(1.5), covid);
        enterNucleus.setByX(80);
        enterNucleus.setDelay(Duration.seconds(1));
    
        enterNucleus.setOnFinished(e -> {
            covid.attackNucleus(getCell(), covid);
        });
    
        enterNucleus.play();
    }
}