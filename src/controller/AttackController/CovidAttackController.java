package controller.AttackController;

import cell.ReceptorType;
import javafx.animation.FadeTransition;
import javafx.animation.TranslateTransition;
import javafx.application.Platform;
import javafx.util.Duration;
import virus.Virus;
import virus.VirusElement;
import virus.envelopedvirus.Covid19;

public class CovidAttackController extends EnvelopedAttackController {

    private Covid19 covid;

    
    public CovidAttackController(Virus virus, ReceptorType receptor) {
        super(virus, receptor);
        if (virus instanceof Covid19) {
            this.covid = (Covid19) virus;
        }
    }

    @Override

    protected boolean handleStep2Animation() {
        if (covid == null) return false;

       
        cell.ReceptorType currentCellReceptor = getCell().getReceptor();

        
        if (covid.canInfect(currentCellReceptor)) {
            
           
            TranslateTransition moveCloser = new TranslateTransition(Duration.seconds(1.2), covid);
            moveCloser.setByX(0); 
            moveCloser.setByY(0); 
            
            moveCloser.setOnFinished(e -> {
                covid.fusionAttack(getCell());
                descriptionArea.appendText("\n[SUCCESS] Glycoprotein (Spike) đã khớp với thụ thể " 
                                           + currentCellReceptor.getDisplayName() + "!");
            });
            
            moveCloser.play(); 
            return true;
            
        } else {
           
            this.playRejectionAnimation(covid, descriptionArea, currentCellReceptor);
            return false;
        }
    }
    @Override
    protected void handleStep3Animation() {
        if (covid == null) return;
        
        // 
        for (VirusElement component : covid.getFields().values()) {
            if (!component.equals(covid.getAcidNucleic())) {
                FadeTransition fadeOut = new FadeTransition(Duration.seconds(0.5), component);
                fadeOut.setFromValue(1.0); // Chỉnh lại từ 2.0 thành 1.0 cho chuẩn Opacity
                fadeOut.setToValue(0.0);
                fadeOut.play();
                fadeOut.setOnFinished(e -> {
                    Platform.runLater(() -> covid.getChildren().remove(component));
                });
            }
        }

        // 
        TranslateTransition enterNucleus = new TranslateTransition(Duration.seconds(1.5), covid);
        enterNucleus.setByX(200);
        enterNucleus.setDelay(Duration.seconds(1));
    
        enterNucleus.setOnFinished(e -> {
            covid.attackNucleus(getCell(), covid);
            descriptionArea.appendText("\n[COMPLETED] Vật chất di truyền đã xâm nhập thành công vào nhân tế bào.");
        });
    
        enterNucleus.play();
    }
}