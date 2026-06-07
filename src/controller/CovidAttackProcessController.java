package controller;

import javafx.animation.FadeTransition;
import javafx.animation.PauseTransition;
import javafx.animation.SequentialTransition;
import javafx.animation.TranslateTransition;
import javafx.util.Duration;
import virus.Virus;
import virus.VirusElement;
import virus.envelopedvirus.Covid19;

public class CovidAttackProcessController extends InfectionProcessController {

    private Covid19 covid;

    public CovidAttackProcessController(Virus virus) {
        super(virus);
        if (virus instanceof Covid19) {
            this.covid = (Covid19) virus;
        }
    }

    /**
     * Step 2: Fusion Attack
     * Màng lipid của Covid-19 hợp nhất với màng tế bào chủ.
     */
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
    
        // Bước 1: Xóa tất cả trừ acidNucleic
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
    
        // Bước 2: Di chuyển vào nhân với setByX cố định như code mẫu
        TranslateTransition enterNucleus = new TranslateTransition(Duration.seconds(1.5), covid);
        enterNucleus.setByX(80);
        enterNucleus.setDelay(Duration.seconds(1));
    
        enterNucleus.setOnFinished(e -> {
            covid.attackNucleus(getCell(), covid);
        });
    
        enterNucleus.play();
    }
}